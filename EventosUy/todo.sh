#!/bin/bash

# =========================================================

# Script maestro: compila ServidorCentral y ServidorWeb,

# despliega WAR en Tomcat y levanta la GUI de ServidorCentral

# Autor: TPRog grupo 32

# Fecha: 2025-11-06

# =========================================================

set -e  # Termina si cualquier comando falla

# -----------------------------

# Configuración de rutas

# -----------------------------

PROYECTO_SC="/home/matias/git/tpgr32/EventosUy/ServidorCentral"
PROYECTO_SW="/home/matias/git/tpgr32/EventosUy/ServidorWeb"
WAR_NAME="EventosUy-0.0.1-SNAPSHOT.war"
TOMCAT_HOME="/home/matias/apache-tomcat-11.0.13"

# -----------------------------

# 1️⃣ Ejecutar build de ServidorCentral

# -----------------------------

echo "---------------------------------------------------------"
echo "📦 Ejecutando build de ServidorCentral..."
echo "---------------------------------------------------------"
./build-servidorcentral.sh

# Detectar JAR con GUI

JAR_GUI=$(find "$PROYECTO_SC/target" -type f -name "*-jar-with-dependencies.jar" | head -n 1)
if [ -z "$JAR_GUI" ]; then
echo "❌ No se encontró el JAR de ServidorCentral para la GUI."
else
echo "🚀 Levantando GUI de ServidorCentral desde: $JAR_GUI"
java -jar "$JAR_GUI" &
fi

# -----------------------------

# 2️⃣ Ejecutar build de ServidorWeb

# -----------------------------

echo "---------------------------------------------------------"
echo "📦 Ejecutando build de ServidorWeb..."
echo "---------------------------------------------------------"
./build-servidorweb.sh

echo "---------------------------------------------------------"
echo "✅ Todos los builds completados y GUI levantada correctamente."
echo "---------------------------------------------------------"

