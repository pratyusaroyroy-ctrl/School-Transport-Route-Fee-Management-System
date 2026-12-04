# School Transport Route and Fee Management System (STRFMS)

## Prerequisites
- Java Development Kit (JDK) 11 or higher installed and added to system PATH.

## Compilation and Execution (Command Line)
1. Open terminal/command prompt inside the `STRFMS_Project` folder.
2. Compile all Java source files:
   ```bash
   mkdir bin
   javac -d bin src/com/strfms/exception/*.java src/com/strfms/model/*.java src/com/strfms/service/*.java src/com/strfms/dao/*.java src/com/strfms/ui/*.java
   ```
3. Run the application:
   ```bash
   java -cp bin com.strfms.ui.MainAppFrame
   ```

## Creating Runnable JAR File
1. Create a manifest file `manifest.txt` containing:
   `Main-Class: com.strfms.ui.MainAppFrame` (with a trailing newline).
2. Package the JAR:
   ```bash
   jar cfm STRFMS.jar manifest.txt -C bin .
   ```
3. Double-click `STRFMS.jar` or run `java -jar STRFMS.jar`.
