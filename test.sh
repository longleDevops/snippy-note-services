#!/bin/bash

oc run test-pod-6 --image=docker.io/longle23432/snippy-note-services:1.0 \
  --restart=Never --rm -it --overrides='
{
  "apiVersion": "v1",
  "spec": {
    "imagePullSecrets": [{"name": "dockerhub-test-secret"}]
  }
}
' -- bash
