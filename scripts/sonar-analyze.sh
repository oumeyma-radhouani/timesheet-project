#!/bin/bash
# Usage: ./scripts/sonar-analyze.sh <global-analysis-token>
mvn clean verify org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Dsonar.host.url=http://localhost:9000 -Dsonar.token="$1"
