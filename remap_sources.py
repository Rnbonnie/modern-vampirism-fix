import os
import re

def load_mappings(file_path):
    mappings = {}
    # replacements list of tuples (pattern, replacement)
    # pattern will be regex for safety, or simple string?
    # Simple string replacement is faster but might be risky if "class_1" is prefix of "class_10".
    # So we should sort keys by length descending.
    
    replacements = {}

    with open(file_path, 'r') as f:
        lines = f.readlines()

    # Minimal Tiny v2 parser
    # We only care about intermediary -> named
    # Structure:
    # c <inter_class> <named_class>
    # \tm <desc> <inter_method> <named_method>
    # \tf <desc> <inter_field> <named_field>
    
    # We need to handle "net/minecraft/class_123" -> "net.minecraft.class_123" (java format)
    
    current_class_inter = None
    current_class_named = None
    
    for line in lines:
        parts = line.strip().split('\t')
        if not parts: continue
        
        type_ = parts[0]
        
        if line.startswith('c\t'): # Class
            # c namespace1 namespace2 ...
            # We assume cols: tiny 2 0 intermediary named
            # So parts[1] is intermediary, parts[2] is named
            if len(parts) >= 3:
                inter = parts[1]
                named = parts[2]
                
                # Java uses dots
                inter_dot = inter.replace('/', '.')
                named_dot = named.replace('/', '.')
                
                # Short name
                inter_short = inter.split('/')[-1]
                named_short = named.split('/')[-1]
                
                # We add full name replacement
                replacements[inter_dot] = named_dot
                # And short name replacement (risky? class_XXXX is unique enough)
                replacements[inter_short] = named_short
                
        elif line.startswith('\tm\t'): # Method
             if len(parts) >= 4:
                # m desc inter named
                inter = parts[2]
                named = parts[3]
                replacements[inter] = named
        
        elif line.startswith('\tf\t'): # Field
             if len(parts) >= 4:
                # f desc inter named
                inter = parts[2]
                named = parts[3]
                replacements[inter] = named

    return replacements

def apply_mappings(src_dir, mappings):
    # Sort keys by length descending to avoid prefix matching issues
    sorted_keys = sorted(mappings.keys(), key=len, reverse=True)
    
    # Pre-compile regex? Too many keys.
    # We will iterate files, read content, then iterate replacements?
    # Replacing 10000+ strings in every file is slow.
    # But files are small.
    
    # Optimization: Check if file contains "class_" or "method_" or "field_"
    
    count = 0
    for root, dirs, files in os.walk(src_dir):
        for file in files:
            if file.endswith(".java"):
                path = os.path.join(root, file)
                with open(path, 'r') as f:
                    content = f.read()
                
                new_content = content
                
                # optimization: only run replacements if content looks like it needs it
                # But we have class_ names, method_ names...
                
                # We can use a regex to find all candidates, then look up in mappings.
                # Candidates: \b[a-zA-Z0-9_]+\b
                # Actually, Intermediary names are specific: class_\d+, method_\d+, field_\d+
                # Also full packages: net\.minecraft\.class_\d+
                
                def replace_match(match):
                    word = match.group(0)
                    return mappings.get(word, word)

                # Regex for words (including dots for full class names?)
                # class names: net.minecraft.class_123 or class_123
                # methods/fields: method_123, field_123
                
                # Pattern: (net\.minecraft\.)?class_\d+|method_\d+|field_\d+
                pattern = re.compile(r'(net\.minecraft\.)?class_\d+|method_\d+|field_\d+')
                
                new_content = pattern.sub(replace_match, content)
                
                if new_content != content:
                    with open(path, 'w') as f:
                        f.write(new_content)
                    print(f"Patched {file}")
                    count += 1
    print(f"Total files patched: {count}")

if __name__ == "__main__":
    print("Loading mappings...")
    mappings = load_mappings("mappings.tiny")
    print(f"Loaded {len(mappings)} mappings.")
    print("Applying mappings to src/...")
    apply_mappings("src", mappings)
