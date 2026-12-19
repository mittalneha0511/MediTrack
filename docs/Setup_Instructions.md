# Build and run

Install a full JDK 21 and check both java -version and javac -version. No external dependencies are needed. Work in the extracted project root.

## Linux or macOS

    find src/main/java -name '*.java' > sources.txt
    javac -d build @sources.txt

## Windows PowerShell

    Get-ChildItem src/main/java -Recurse -Filter *.java | ForEach-Object FullName | Set-Content -Encoding ascii sources.txt
    javac -d build '@sources.txt'

## All platforms

    java -cp build com.airtribe.meditrack.test.TestRunner
    java -cp build com.airtribe.meditrack.Main
    jar --create --file MediTrack.jar --main-class com.airtribe.meditrack.Main -C build .
    javadoc -d docs/api -sourcepath src/main/java -subpackages com.airtribe.meditrack

The runner prints 17 checks passed on success. In an IDE, mark src/main/java as the source root and run Main or TestRunner using JDK 21.

Use one running instance per writable working directory. The app saves clinic.ser after successful commands and replaces appointments.csv on export. Only open trusted snapshots produced by this build. To start fresh, close the app and move clinic.ser to a backup folder. If loading fails, preserve the original and check the build version and file permissions.
