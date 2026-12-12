# SDK — local toolchains (not a coursework project)

This folder holds the locally installed SDKs used by the Java projects
in this workspace. It is tooling, not an assignment deliverable.

Current contents:

- `temurin-jdk-25.0.5.1+2\` — Eclipse Temurin JDK 25.0.5.1 LTS
  (extracted from the Adoptium zip; replaced the old JDK 8 installer)
- `javafx-sdk-25.0.5.1\` — OpenJFX 25 LTS SDK (replaced JavaFX 11.0.2)

Java projects reference these via `..\SDK\temurin-jdk-25.0.5.1+2\bin\javac.exe`
/ `java.exe` and, for JavaFX, `--module-path ..\SDK\javafx-sdk-25.0.5.1\lib`.

## Example scaffold

`examples/` holds two minimal programs that prove the toolchain in
this folder works. The SDK distributions themselves are not committed
(see `.gitignore`); only the examples are. Run from this folder:

```powershell
.\temurin-jdk-25.0.5.1+2\bin\javac.exe examples\HelloWorld.java
.\temurin-jdk-25.0.5.1+2\bin\java.exe -cp examples HelloWorld

.\temurin-jdk-25.0.5.1+2\bin\javac.exe --module-path .\javafx-sdk-25.0.5.1\lib --add-modules javafx.controls -d examples examples\HelloJavaFX.java
.\temurin-jdk-25.0.5.1+2\bin\java.exe --enable-native-access=ALL-UNNAMED --module-path .\javafx-sdk-25.0.5.1\lib --add-modules javafx.controls -cp examples HelloJavaFX
```
