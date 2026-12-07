#!/bin/bash
cd "$(dirname "$0")" || exit 1

clear 2>/dev/null || true

# Compile ulang otomatis jika belum ada .class atau file .java lebih baru
if [ ! -f "bin/KrisisRimbaCLI.class" ] || [ "src/KrisisRimbaCLI.java" -nt "bin/KrisisRimbaCLI.class" ]; then
    echo "Meng-compile KrisisRimbaCLI..."
    mkdir -p bin
    javac -d bin -sourcepath src src/KrisisRimbaCLI.java || {
        echo ""
        echo "Compile gagal!"
        printf "\nTekan Enter untuk keluar..."
        read -r _
        exit 1
    }
fi

java -cp bin KrisisRimbaCLI

echo ""
printf "Tekan Enter untuk menutup..."
read -r _
exit 0
