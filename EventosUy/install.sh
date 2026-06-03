#!/usr/bin/env bash

# Para tener colorcitos lindos
RED='\033[0;31m'
GREEN='\033[0;32m'
BLUE='\033[1;34m'
NC='\033[0m'
read -p "Ingrese la ubicacion donde se publicara" apache
echo -n "Realizando empaquetado de la aplicacion de escritorio"
    cd EventosUy/ServidorCentral
    mvn clean package
    mv target/ServidorCentral.jar ../..
    cd ..
    echo -e "${GREEN}[OK]${NC}"
echo -n "Realizando empaquetado del sitio web"
    cd EventosUy/ServidorWeb
    mvn clean package
    mv target/EventosUyWeb.war $apache
    cd ..
    echo -e "${GREEN}[OK]${NC}"
echo -n "Realizando empaquetado del sitio mobile"
    cd EventosUy/ServidorWeb
    mvn clean package
    mv target/EventosUyMobile.war $apache
    cd ..
    echo -e "${GREEN}[OK]${NC}"
echo -n "Reiniciando el servidor apache ..."
    cd $apache/bin
    ./catalina.sh stop
    ./catalina.sh start
    echo -e "${GREEN}[OK]${NC}"
echo -n "La aplicacion ha sido puesta en produccion con exito. "