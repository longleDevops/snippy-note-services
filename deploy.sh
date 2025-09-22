#!/bin/bash

PID=$(lsof -ti:8081) # change 8080 if your service uses a different port
if [ -n "$PID" ]; then
    echo "Stopping existing process on port 8081 (PID: $PID)..."
    kill -9 $PID
fi

cd snippy-note-services-service
echo "JAVA VERSION" && java -version
mvn spring-boot:run