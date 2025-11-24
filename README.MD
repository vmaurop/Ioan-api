# Loan Calculator API

A simple Jakarta EE 10 application packaged as a WAR and deployed on WildFly 38.0.1.Final.  
This project demonstrates a modular REST API for loan calculations, built with Java 21.

## 🚀 Features
- Jakarta EE 10 API (provided by WildFly at runtime)
- Packaged as a `.war` for enterprise deployment
- Tested with WildFly 38.0.1.Final
- Clean Maven build workflow

## 🛠️ Requirements
- Java 21
- Maven 3.9+
- WildFly 38.0.1.Final (standalone mode)

## ⚙️ Build & Deploy
1. Build the WAR:
   mvn clean package
   → This generates `loan-calculator-1.0.0.war` in `target/`.

2. Deploy to WildFly:
   The `pom.xml` is configured to output directly into WildFly’s `standalone/deployments` folder.  
   Simply run:
   mvn package
   → WildFly will automatically detect the new WAR and redeploy it.  
   👉 No manual copy‑paste, no admin users, no passwords.

## 📡 Usage
Once deployed, the API is available at:
http://localhost:8080/loan-calculator/api/loan/calculate



Example endpoint (depending on your implementation):
GET http://localhost:8080/loan-calculator/api/loan/calculate?principal=10000&annualInterestRate=5&durationYears=3


## 🧩 Project Structure
- src/main/java → Application source code
- pom.xml → Maven build configuration

## 🔧 Development Workflow
1. Start WildFly:
   standalone.sh   # Linux/macOS
   standalone.bat  # Windows
2. Make code changes in IntelliJ.
3. Run:
   mvn package
   → WAR is rebuilt and redeployed automatically.
4. Test endpoints via browser, curl, or Postman.

## 📖 Notes
- No management user or passwords are required — deployment is handled via filesystem copy.
- If you need hot redeploy, just rebuild with mvn package.
- Adjust pom.xml <outputDirectory> if your WildFly installation path differs.
