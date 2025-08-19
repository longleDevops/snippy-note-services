#!/bin/bash

cd ../snippy-note-services-service
mvn clean package
sleep 2

#test jar
PID=$(lsof -ti:8081) # change 8080 if your service uses a different port
if [ -n "$PID" ]; then
    echo "Stopping existing process on port 8081 (PID: $PID)..."
    kill -9 $PID
fi
java -jar target/snippy-note-services-*.jar

