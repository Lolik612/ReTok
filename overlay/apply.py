"""Накладывает меню ReTok на исходники патчей. Запуск: python3 apply.py <папка с патчами>."""
import re
import shutil
import sys
from pathlib import Path

target = Path(sys.argv[1]) / "extensions/tiktok/src/main/java/app/revanced/extension/tiktok/settings"
shutil.copy(Path(__file__).parent / "ReTokMenu.java", target / "ReTokMenu.java")

hook = target / "TikTokActivityHook.java"
code = hook.read_text(encoding="utf-8")
code = code.replace('"ReVanced settings"', '"ReTok"')
start = code.index("        LinearLayout linearLayout = new LinearLayout(base);")
end = code.index("        return true;", start)
code = code[:start] + "        base.setContentView(ReTokMenu.create(base));\n\n" + code[end:]
if code.count('"ReTok"') != 2:
    sys.exit("Исходники изменились: не найдены пункты меню")
hook.write_text(code, encoding="utf-8")
