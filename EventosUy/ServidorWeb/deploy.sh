#!/bin/bash
cd /home/matias/git/tpgr32/EventosUy/ServidorWeb || exit
mvn clean package
cp target/EventosUy-0.0.1-SNAPSHOT.war /home/matias/apache-tomcat-11.0.13/webapps/
echo "Reiniciando Tomcat..."
/home/matias/apache-tomcat-11.0.13/bin/shutdown.sh
sleep 3
/home/matias/apache-tomcat-11.0.13/bin/startup.sh
echo "ServidorWeb desplegado correctamente en Tomcat."
