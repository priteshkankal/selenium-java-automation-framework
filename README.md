# Selenium Java Professional Automation Framework

A beginner-friendly, portfolio-ready UI automation project for the public SauceDemo demo application.

## Tech stack
- Java 17
- Selenium WebDriver 4.27.0
- TestNG 7.10.2
- Maven
- Page Object Model (POM)
- Selenium Manager for browser-driver management

## Framework structure

```text
selenium-java-professional-framework
├── src
│   ├── main
│   │   ├── java/com/pritesh/automation
│   │   │   ├── config/ConfigReader.java
│   │   │   ├── driver/DriverFactory.java
│   │   │   └── pages
│   │   │       ├── BasePage.java
│   │   │       ├── LoginPage.java
│   │   │       └── InventoryPage.java
│   │   └── resources
│   └── test
│       ├── java/com/pritesh/automation
│       │   ├── base/BaseTest.java
│       │   └── tests
│       │       ├── LoginTests.java
│       │       └── InventoryTests.java
│       └── resources/config.properties
├── testng.xml
├── pom.xml
└── README.md
```

The actual Java package name is `com.pritesh.automation`.

## Prerequisites
1. JDK 17 installed and configured in Eclipse.
2. Maven support in Eclipse (included in most Eclipse IDE for Java Developers packages).
3. Google Chrome installed. Selenium Manager normally obtains the matching driver automatically.
4. Internet access on the first Maven run so dependencies can download.

## Import into Eclipse
1. Extract the ZIP file.
2. In Eclipse, choose **File → Import → Maven → Existing Maven Projects**.
3. Browse to the extracted `selenium-java-professional-framework` folder.
4. Select the detected `pom.xml`, then click **Finish**.
5. Right-click the project → **Maven → Update Project**.

## Run the tests
- In Eclipse: right-click `testng.xml` → **Run As → TestNG Suite**.
- Or right-click a test class → **Run As → TestNG Test**.
- From a terminal opened in the project folder:

```bash
mvn clean test
```

TestNG/Surefire reports are written under `target/surefire-reports/`.
Failure screenshots are saved under `target/screenshots/`.

## Test scenarios
1. Valid login opens the Products page.
2. Invalid password displays an error.
3. Locked-out user displays an error.
4. Inventory displays six products.
5. User can log out.

## Configuration
Edit `src/test/resources/config.properties` to change the base URL, browser, or explicit wait timeout.

Supported browser values in this starter project: `chrome`, `edge`, `firefox`.

## GitHub publishing
Create an empty public GitHub repository, then from this project folder run:

```bash
git init
git add .
git commit -m "Add Selenium Java POM automation framework"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/YOUR_REPOSITORY.git
git push -u origin main
```

Replace the remote URL with your own repository URL. Do not commit passwords, tokens, or other secrets.

## Notes
- This is a learning/portfolio project against SauceDemo, not a production banking application.
- Review each class and understand the flow before presenting it as your own work.
- Browser driver setup is delegated to Selenium Manager; a local driver executable is not required in the normal setup.
