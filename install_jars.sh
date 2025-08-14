#!/bin/bash

sh mvnw $MAVEN_CLI_OPTS install:install-file \
  -Dfile="jars/utility-ms-1.0.0.jar" \
  -DgroupId=com.utility \
  -DartifactId=utility-ms \
  -Dversion=1.0.0 \
  -Dpackaging=jar \
  -DgeneratePom=true
