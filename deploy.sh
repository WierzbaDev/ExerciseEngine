#!/bin/bash

git pull

docker build -t exercise-engine:latest .

docker compose up -d