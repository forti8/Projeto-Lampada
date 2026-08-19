#!/bin/bash

# Compila todos os arquivos Java
javac *.java

# Verifica se houve erro na compilação
if [ $? -eq 0 ]; then
    echo "Compilação realizada com sucesso!"
    
    # Volta para a raiz
    cd ../..
    
    # Executa o programa principal
    java avaliacao.lampada.Main
else
    echo "Erro na compilação!"
fi