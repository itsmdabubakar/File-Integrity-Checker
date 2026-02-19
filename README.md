# 🛡️ File Integrity Checker

## Overview
The File Integrity Checker is a Java-based security tool designed to detect unauthorized changes to files. It works by generating cryptographic hashes of monitored files and comparing them against a known secure baseline. If a file is modified, corrupted, or tampered with by malicious actors, the tool alerts the user to the discrepancy.

## 🚀 Features
* **Cryptographic Hashing:** Utilizes strong hashing algorithms (e.g., SHA-256) to ensure accurate file verification.
* **Tamper Detection:** Instantly identifies if a file has been altered since the baseline was established.
* **JavaFX GUI:** Includes a user-friendly graphical interface for easy monitoring and hash comparison.

## 🛠️ Built With
* **Language:** Java
* **Build Tool:** Maven
* **UI Framework:** JavaFX

## 💻 How to Run
1. Clone this repository to your local machine:
   `git clone https://github.com/itsmdabubakar/File-Integrity-Checker.git`
2. Open the project in your preferred Java IDE (IntelliJ IDEA, Eclipse, etc.).
3. Ensure Maven dependencies are loaded via the `pom.xml`.
4. Run the `Main.java` file located in `src/main/java/com/example/fileintegritychecker/`.

## 🔒 Security Application
File Integrity Monitoring (FIM) is a critical component of cybersecurity, often required for regulatory compliance (like PCI-DSS). This tool demonstrates the core concepts of detecting unauthorized access, malware infections, and ensuring data integrity.
