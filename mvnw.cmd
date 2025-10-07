@ECHO OFF
setlocal
set WRAPPER_URL="https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.3.2/maven-wrapper-3.3.2.jar"
set WRAPPER_DIR=.mvn\wrapper
if not exist %WRAPPER_DIR% mkdir %WRAPPER_DIR%
curl -L -o %WRAPPER_DIR%\maven-wrapper-3.3.2.jar %WRAPPER_URL%
echo Use 'mvn' if wrapper download is blocked; this stub keeps the project lightweight.
endlocal