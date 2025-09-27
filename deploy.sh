#!/bin/bash

PORT=8081
DEBUG_PORT=5005

# Kill existing service if it's already running
PID=$(lsof -ti:$PORT)
if [ -n "$PID" ]; then
    echo "Stopping existing process on port $PORT (PID: $PID)..."
    kill -9 $PID
fi

mvn clean install
cd snippy-note-services-service || exit 1

echo "JAVA VERSION" && java -version

if [ "$1" == "debug" ]; then
  echo "Starting in DEBUG mode on port $DEBUG_PORT..."
  mvn spring-boot:run \
    -Dspring-boot.run.jvmArguments="-agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=*:$DEBUG_PORT"
else
  echo "Starting in NORMAL mode..."
  mvn spring-boot:run
fi
