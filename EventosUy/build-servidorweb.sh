#!/bin/bash

# Script robusto para compilar y desplegar el WAR en Tomcat 11

# + Hardcodea los puertos 9997 en los stubs de WebService

# + Evita URLs con puerto vacío

# -----------------------------

# CONFIGURACIÓN

# -----------------------------

PROYECTO="/home/matias/git/tpgr32/EventosUy/ServidorWeb"
WAR_NAME="EventosUy-0.0.1-SNAPSHOT.war"
TOMCAT_HOME="/home/matias/apache-tomcat-11.0.13"
STUBS_DIR="$PROYECTO/src/main/java/webservice"

# Puertos hardcodeados

WS_PORT_USUARIO=9999
WS_PORT_EVENTO=9999
WS_HOST=127.0.0.1

# -----------------------------

# 0️⃣ Reemplazar puertos hardcodeados en los stubs

# -----------------------------

echo "Hardcodeando puertos en los stubs..."
for file in "$STUBS_DIR"/*.java; do
# Usuario
sed -i "s|[http://127.0.0.1:[0-9]*/usuario|http://$WS_HOST:$WS_PORT_USUARIO/usuario|g](http://127.0.0.1:[0-9]*/usuario|http://$WS_HOST:$WS_PORT_USUARIO/usuario|g)" "$file"
# Evento
sed -i "s|[http://127.0.0.1:[0-9]*/evento|http://$WS_HOST:$WS_PORT_EVENTO/evento|g](http://127.0.0.1:[0-9]*/evento|http://$WS_HOST:$WS_PORT_EVENTO/evento|g)" "$file"
done

# -----------------------------

# 1️⃣ Compilar el proyecto con Maven

# -----------------------------

echo "Compilando el proyecto con Maven..."
cd "$PROYECTO" || exit
mvn clean install

if [ $? -ne 0 ]; then
echo "Error: la compilación falló."
exit 1
fi

# -----------------------------

# 2️⃣ Copiar WAR a Tomcat

# -----------------------------

echo "Eliminando versión anterior del WAR..."
rm -rf "$TOMCAT_HOME/webapps/EventosUy" "$TOMCAT_HOME/webapps/EventosUy.war"

echo "Copiando WAR nuevo a Tomcat..."
cp "target/$WAR_NAME" "$TOMCAT_HOME/webapps/EventosUy.war"

if [ $? -ne 0 ]; then
echo "Error: no se pudo copiar el WAR a Tomcat."
exit 1
fi

# -----------------------------

# 3️⃣ Reiniciar Tomcat

# -----------------------------

echo "Reiniciando Tomcat..."
"$TOMCAT_HOME/bin/shutdown.sh"
sleep 5
"$TOMCAT_HOME/bin/startup.sh"

echo "Despliegue completado. WAR desplegado en http://$WS_HOST:8080/EventosUy ✅"
