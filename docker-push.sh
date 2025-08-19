#!/bin/bash
set -e

DOCKER_USERNAME="lelongdinh2015"
IMAGE_NAME="snippy-note-services"
TAG="latest"

echo "Building Spring Boot jar..."
mvn clean package -DskipTests

sleep 2

echo "Building image..."
docker buildx build \
  --platform linux/amd64 \
  -t quay.io/lelongdinh2015/snippy-note-services:$TAG \
  --push .

echo "Pushing image to Docker Hub..."
docker push quay.io/$DOCKER_USERNAME/$IMAGE_NAME:$TAG

echo "✅ Image pushed successfully!"
