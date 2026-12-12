#!/bin/bash

set -u

APPDIR="$HOME/.local/share/applications"
DESKTOP="$(xdg-user-dir DESKTOP 2>/dev/null || true)"

[ -n "$DESKTOP" ] || DESKTOP="$HOME/Desktop"

mkdir -p "$APPDIR" "$DESKTOP"

add_app() {
    ID="$1"
    NAME="$2"
    URL="$3"

    FILE="$APPDIR/yousivar-$ID.desktop"

    cat > "$FILE" <<EOL
[Desktop Entry]
Version=1.0
Type=Application
Name=$NAME
Comment=YOUSIVAR AI Studio
Exec=xdg-open $URL
Icon=applications-internet
Terminal=false
Categories=Network;Utility;
StartupNotify=true
EOL

    chmod +x "$FILE"
    cp "$FILE" "$DESKTOP/"

    if command -v gio >/dev/null 2>&1; then
        gio set "$DESKTOP/yousivar-$ID.desktop" metadata::trusted true 2>/dev/null || true
    fi

    echo "[OK] $NAME"
}

echo "=================================="
echo " YOUSIVAR AI DESKTOP INSTALLER"
echo "=================================="

add_app chatgpt "ChatGPT" "https://chatgpt.com/"
add_app gemini "Google Gemini" "https://gemini.google.com/"
add_app copilot "Microsoft Copilot" "https://copilot.microsoft.com/"
add_app claude "Claude AI" "https://claude.ai/"
add_app perplexity "Perplexity AI" "https://www.perplexity.ai/"
add_app canva "Canva" "https://www.canva.com/"
add_app adobe-express "Adobe Express" "https://express.adobe.com/"

update-desktop-database "$APPDIR" 2>/dev/null || true

echo "=================================="
echo " YOUSIVAR INSTALLATION COMPLETE"
echo " Desktop: $DESKTOP"
echo " Applications: $APPDIR"
echo "=================================="

