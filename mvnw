#!/bin/sh
# ----------------------------------------------------------------------------
# Licensed to the Apache Software Foundation (ASF) under one
# or more contributor license agreements.  See the NOTICE file
# distributed with this work for additional information
# regarding copyright ownership.  The ASF licenses this file
# to you under the Apache License, Version 2.0 (the
# "License"); you may not use this file except in compliance
# with the License.  You may obtain a copy of the License at
#
#    https://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing,
# software distributed under the License is distributed on an
# "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
# KIND, either express or implied.  See the License for the
# specific language governing permissions and limitations
# under the License.
# ----------------------------------------------------------------------------

# Maven Wrapper script for Unix/Linux/macOS

set -e

# Resolve project base directory
if [ -z "$MAVEN_PROJECTBASEDIR" ]; then
  MAVEN_PROJECTBASEDIR=$(cd "$(dirname "$0")" && pwd)
  export MAVEN_PROJECTBASEDIR
fi

WRAPPER_JAR="$MAVEN_PROJECTBASEDIR/.mvn/wrapper/maven-wrapper.jar"
WRAPPER_PROPERTIES="$MAVEN_PROJECTBASEDIR/.mvn/wrapper/maven-wrapper.properties"
MAVEN_CONFIG="$MAVEN_PROJECTBASEDIR/.mvn/maven.config"

# Find Java
if [ -n "$JAVA_HOME" ]; then
  JAVA_EXE="$JAVA_HOME/bin/java"
else
  JAVA_EXE="java"
fi

# Read maven.config if it exists
MAVEN_CONFIG_CONTENTS=""
if [ -f "$MAVEN_CONFIG" ]; then
  MAVEN_CONFIG_CONTENTS=$(cat "$MAVEN_CONFIG" | tr '\n' ' ')
fi

# Download wrapper jar if not present
if [ ! -f "$WRAPPER_JAR" ]; then
  echo "Downloading Maven Wrapper..."
  WRAPPER_URL=$(grep 'wrapperUrl' "$WRAPPER_PROPERTIES" | cut -d'=' -f2-)

  if command -v curl > /dev/null 2>&1; then
    curl -sL -o "$WRAPPER_JAR" "$WRAPPER_URL"
  elif command -v wget > /dev/null 2>&1; then
    wget -q -O "$WRAPPER_JAR" "$WRAPPER_URL"
  else
    echo "ERROR: Cannot download maven-wrapper.jar. Install curl or wget."
    exit 1
  fi
fi

# Use wrapper jar if it exists
if [ -f "$WRAPPER_JAR" ]; then
  exec "$JAVA_EXE" \
    -jar "$WRAPPER_JAR" \
    $MAVEN_CONFIG_CONTENTS \
    "$@"
else
  # Fallback to system Maven
  if command -v mvn > /dev/null 2>&1; then
    exec mvn $MAVEN_CONFIG_CONTENTS "$@"
  else
    echo "ERROR: Maven is not installed and wrapper jar could not be downloaded."
    echo "Please install Maven 3.8+ or ensure internet connectivity."
    exit 1
  fi
fi

