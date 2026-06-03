#!/bin/bash

# =========================================================

# Script de compilación e instalación para el proyecto ServidorCentral

# Autor: TPRog grupo 32

# Fecha: 2025-11-06

# Descripción:

# Limpia, compila y realiza la instalación local (mvn install)

# del módulo ServidorCentral. Puede ampliarse luego para copiar

# archivos, levantar Tomcat, etc.

# =========================================================

# Ruta al proyecto (ajustar si es distinta)

PROYECTO="/home/matias/git/tpgr32/EventosUy/ServidorCentral"

echo "---------------------------------------------------------"
echo "🧹 Limpiando y compilando ServidorCentral..."
echo "📂 Proyecto: $PROYECTO"
echo "---------------------------------------------------------"

# Entrar al directorio del proyecto

cd "$PROYECTO" || { echo "❌ No se pudo acceder al directorio $PROYECTO"; exit 1; }

# Ejecutar Maven clean & package

echo "🚧 Ejecutando: mvn clean package -DskipTests"
mvn clean package -DskipTests
if [ $? -ne 0 ]; then
echo "❌ Error durante mvn package."
exit 1
fi

# Ejecutar Maven install

echo "🚀 Ejecutando: mvn install -DskipTests"
mvn install -DskipTests
if [ $? -ne 0 ]; then
echo "❌ Error durante mvn install."
exit 1
fi

# Mostrar ubicación del .jar o .war generado

echo "📦 Archivos generados en:"
find target -type f \( -name "*.war" -o -name "*.jar" \)

echo "---------------------------------------------------------"
echo "✅ Compilación e instalación completadas correctamente."
echo "🏁 Proceso finalizado."
echo "---------------------------------------------------------"
