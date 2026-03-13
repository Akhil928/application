import os
import glob

directory = r"app\src\main\java\com\example\cattlebiomarkers\*.java"
files = glob.glob(directory)

for file_path in files:
    with open(file_path, 'r', encoding='utf-8') as file:
        content = file.read()

    # Skip BaseActivity itself
    if "BaseActivity.java" in file_path or "LanguageManager.java" in file_path:
        continue

    if "extends AppCompatActivity" in content:
        new_content = content.replace("extends AppCompatActivity", "extends BaseActivity")
        with open(file_path, 'w', encoding='utf-8') as file:
            file.write(new_content)
        print(f"Updated {file_path}")
