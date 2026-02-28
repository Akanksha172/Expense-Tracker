@REM ----------------------------------------------------------------------------
@REM Licensed to the Apache Software Foundation (ASF) under one
@REM or more contributor license agreements.  See the NOTICE file
@REM distributed with this work for additional information
@REM regarding copyright ownership.  The ASF licenses this file
@REM to you under the Apache License, Version 2.0 (the
@REM "License"); you may not use this file except in compliance
@REM with the License.  You may obtain a copy of the License at
@REM
@REM    https://www.apache.org/licenses/LICENSE-2.0
@REM
@REM Unless required by applicable law or agreed to in writing,
@REM software distributed under the License is distributed on an
@REM "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
@REM KIND, either express or implied.  See the License for the
@REM specific language governing permissions and limitations
@REM under the License.
@REM ----------------------------------------------------------------------------

@REM Begin all REM://REMs...
@REM Maven Wrapper script for Windows

@echo off
setlocal

set MAVEN_PROJECTBASEDIR=%~dp0
set WRAPPER_JAR="%MAVEN_PROJECTBASEDIR%.mvn\wrapper\maven-wrapper.jar"
set WRAPPER_PROPERTIES="%MAVEN_PROJECTBASEDIR%.mvn\wrapper\maven-wrapper.properties"
set MAVEN_CONFIG="%MAVEN_PROJECTBASEDIR%.mvn\maven.config"

@REM Find java.exe
set JAVA_EXE=java

if defined JAVA_HOME (
    set JAVA_EXE="%JAVA_HOME%\bin\java.exe"
)

@REM Check if wrapper jar exists, if not download it
if not exist %WRAPPER_JAR% (
    echo Downloading Maven Wrapper...

    @REM Parse wrapper properties for download URL
    for /f "tokens=1,2 delims==" %%a in (%WRAPPER_PROPERTIES%) do (
        if "%%a"=="wrapperUrl" set WRAPPER_URL=%%b
    )

    @REM Try PowerShell download
    powershell -Command "& {[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12; Invoke-WebRequest -Uri '%WRAPPER_URL%' -OutFile %WRAPPER_JAR%}" >nul 2>&1
    if errorlevel 1 (
        @REM Try curl
        curl -o %WRAPPER_JAR% "%WRAPPER_URL%" >nul 2>&1
    )
)

@REM If wrapper jar exists, use it; otherwise fall back to mvn on PATH
if exist %WRAPPER_JAR% (
    @REM Read maven.config if present
    set MAVEN_CONFIG_CONTENTS=
    if exist %MAVEN_CONFIG% (
        for /f "usebackq delims=" %%a in (%MAVEN_CONFIG%) do (
            set MAVEN_CONFIG_CONTENTS=%%a
        )
    )

    %JAVA_EXE% ^
        -jar %WRAPPER_JAR% %MAVEN_CONFIG_CONTENTS% %*
) else (
    @REM Fallback: try to use system Maven with distribution download
    echo Maven Wrapper jar not found. Attempting to use system Maven...

    @REM Parse properties for distribution URL
    for /f "tokens=1,2 delims==" %%a in (%WRAPPER_PROPERTIES%) do (
        if "%%a"=="distributionUrl" set DIST_URL=%%b
    )

    @REM Extract Maven version from URL
    set MAVEN_HOME_DIR=%USERPROFILE%\.m2\wrapper\dists

    @REM Use system mvn if available
    where mvn >nul 2>&1
    if not errorlevel 1 (
        @REM Read maven.config if present
        set MVN_CONFIG_ARGS=
        if exist %MAVEN_CONFIG% (
            for /f "usebackq delims=" %%a in (%MAVEN_CONFIG%) do (
                set MVN_CONFIG_ARGS=%%a
            )
        )
        call mvn %MVN_CONFIG_ARGS% %*
    ) else (
        echo ERROR: Maven is not installed and wrapper jar could not be downloaded.
        echo Please install Maven 3.8+ or ensure internet connectivity.
        exit /b 1
    )
)

endlocal

