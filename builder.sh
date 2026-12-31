#!/data/data/com.termux/files/usr/bin/bash

set -e

clear
echo "================================"
echo "       NFXPLOIT BUILDER"
echo "================================"
echo

mkdir -p app/src/main/assets

read -r -p "Masukkan JavaScript: " JS

printf '%s\n' "$JS" > app/src/main/assets/default.js

echo
echo "[OK] JavaScript dimasukkan ke assets/default.js"
echo "[OK] Upload project..."

./upload.sh

echo
echo "[OK] Selesai. Cek GitHub Actions."
