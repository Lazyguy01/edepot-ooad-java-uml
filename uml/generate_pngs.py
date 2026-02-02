import os
import zlib
import urllib.request
import time

def encode_6bit(b):
    """Encode a 6-bit value to PlantUML's custom base64 character."""
    if b < 10:
        return chr(48 + b)  # '0'-'9'
    b -= 10
    if b < 26:
        return chr(65 + b)  # 'A'-'Z'
    b -= 26
    if b < 26:
        return chr(97 + b)  # 'a'-'z'
    b -= 26
    if b == 0:
        return '-'
    if b == 1:
        return '_'
    return '?'

def append3bytes(b1, b2, b3):
    """Encode 3 bytes into 4 PlantUML base64 characters."""
    c1 = b1 >> 2
    c2 = ((b1 & 0x3) << 4) | (b2 >> 4)
    c3 = ((b2 & 0xF) << 2) | (b3 >> 6)
    c4 = b3 & 0x3F
    return (encode_6bit(c1 & 0x3F) + encode_6bit(c2 & 0x3F) +
            encode_6bit(c3 & 0x3F) + encode_6bit(c4 & 0x3F))

def encode_puml(text):
    """Encode PlantUML text using the official encoding scheme."""
    compressed = zlib.compress(text.encode('utf-8'), 9)
    data = compressed[2:-4]  # strip zlib header and checksum

    result = ""
    i = 0
    while i < len(data):
        if i + 2 < len(data):
            result += append3bytes(data[i], data[i+1], data[i+2])
        elif i + 1 < len(data):
            result += append3bytes(data[i], data[i+1], 0)
        else:
            result += append3bytes(data[i], 0, 0)
        i += 3
    return result

def get_png(puml_file, out_png, max_retries=3):
    """Download PNG from PlantUML server for a .puml file with retry logic."""
    for attempt in range(1, max_retries + 1):
        try:
            with open(puml_file, 'r', encoding='utf-8') as f:
                text = f.read()
            encoded = encode_puml(text)
            url = f"http://www.plantuml.com/plantuml/png/{encoded}"
            req = urllib.request.Request(url, headers={'User-Agent': 'Mozilla/5.0'})
            with urllib.request.urlopen(req, timeout=30) as response, open(out_png, 'wb') as out_file:
                out_file.write(response.read())
            print(f"✓ Downloaded {out_png}")
            return
        except Exception as e:
            if attempt < max_retries:
                print(f"⚠ Attempt {attempt} failed for {puml_file}: {e}. Retrying in 2s...")
                time.sleep(2)
            else:
                print(f"✗ Error on {puml_file} after {max_retries} attempts: {e}")

# Ensure output directory exists
os.makedirs("output png", exist_ok=True)

# Process all .puml files
for file in sorted(os.listdir(".")):
    if file.endswith(".puml"):
        out_png = os.path.join("output png", file.replace(".puml", "_corrected.png"))
        get_png(file, out_png)

print("\nDone! Check the 'output png' folder for results.")
