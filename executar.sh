#!/usr/bin/env bash
# Compila e executa o sistema. Uso: ./executar.sh        (menu)
#                                   ./executar.sh --todos (todas as demonstrações)
set -e
cd "$(dirname "$0")"
rm -rf bin && mkdir -p bin
javac -encoding UTF-8 -d bin $(find src -name "*.java")
java -Dstdout.encoding=UTF-8 -cp bin br.edu.ifto.montagem.app.Main "$@"
