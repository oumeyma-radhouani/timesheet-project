#!/bin/bash
# Start SonarQube (creates the container the first time)
if docker ps -a --format '{{.Names}}' | grep -qx sonarqube; then
    docker start sonarqube
else
    echo "######## Running container sonarqube ########"
    docker run -d --name sonarqube -p 9000:9000 -p 9092:9092 sonarqube
fi
echo "Follow logs with: docker logs -f sonarqube"
