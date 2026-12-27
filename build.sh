#!/data/data/com.termux/files/usr/bin/bash
# Сборка ReTok на телефоне в Termux. Берёт APK TikTok 48.1.3 из "Загрузок".
set -e
[ -d "$HOME/storage/downloads" ] || { termux-setup-storage; sleep 10; }
termux-wake-lock
trap termux-wake-unlock EXIT
pkg install -y openjdk-21 curl

APK=$(ls "$HOME"/storage/downloads/*musically*48.1.3*.apk 2>/dev/null | head -n 1)
[ -n "$APK" ] || { echo "Не найден APK TikTok 48.1.3 в Загрузках"; exit 1; }

mkdir -p "$HOME/retok-build"
cd "$HOME/retok-build"
CLI_URL=$(curl -fsSL https://api.github.com/repos/ReVanced/revanced-cli/releases/latest \
  | grep -o 'https://[^"]*all\.jar' | head -n 1)
[ -n "$CLI_URL" ] || { echo "Не найдена ссылка на ReVanced CLI"; exit 1; }
curl -fL -o cli.jar "$CLI_URL"
curl -fL -o patches.rvp https://github.com/kroune/revanced-tiktok-patches/releases/download/v6.1.13/patches-6.1.13.rvp

java -Xmx3g -jar cli.jar patch -bp patches.rvp -e "SIM spoof (48.1.3)" -o retok.apk "$APK"
cp retok.apk "$HOME/storage/downloads/retok.apk"
echo "ГОТОВО: retok.apk лежит в Загрузках"
