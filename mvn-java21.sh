#!/bin/bash
# Script para configurar el entorno Java 21 y ejecutar Maven

# Configurar JAVA_HOME para JDK 21
export JAVA_HOME="/c/openjdk/jdk-21.0.2"
export PATH="$JAVA_HOME/bin:$PATH"

# Verificar la versión de Java
echo "Using Java version:"
java -version
echo ""

# Ejecutar el comando Maven
mvn "$@"