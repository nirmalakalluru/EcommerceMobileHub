EcommerceMobileHub

EcommerceMobileHub is a Java, Appium, Selenium, and TestNG automation project for testing the Android General-Store ecommerce demo application.

Test Coverage

The suite covers:

Launching the application and verifying the home page
Entering a customer name
Selecting a country
Displaying and validating toast messages
Browsing products
Adding a product to the cart
Verifying the selected product
Handling terms-and-conditions behavior
Project Structure

EcommerceMobileHub/
├── pom.xml                 # Maven dependencies and Surefire/TestNG configuration
├── testng.xml              # Test suite and Android device parameters
├── src/test/java/
│   ├── pageObjects/        # Page Object classes
│   ├── testBase/           # Appium driver setup and teardown
│   └── testCases/          # TestNG test classes
└── src/test/resources/
    └── General-Store.apk   # Android application under test
Technologies

Java 17
Maven
Appium Java Client 10.0.0
Selenium Java 4.35.0
TestNG 7.11.0
Android UiAutomator2
Prerequisites

Install and configure:

JDK 17
Maven
Node.js and Appium
Android Studio and Android SDK
One or more Android emulators or devices
The UiAutomator2 Appium driver
Install the Appium UiAutomator2 driver if needed:

npm install -g appium
appium driver install uiautomator2
Start Appium on its default address:

appium
The base URL used by the framework is:

http://127.0.0.1:4723
Android Emulator Setup

Create and start two emulators if running the full suite as configured in testng.xml:

emulator -avd <emulator-name-5556> &
emulator -avd <emulator-name-5554> &
Verify that both devices are visible:

adb devices
The default suite parameters are:

| Test | Device name | Appium system port | |---|---|---| | AndroidDevice1Test | emulator-5556 | 8200 | | AndroidDevice2Test | emulator-5554 | 8201 |

Update testng.xml if your emulator names or system ports are different.

Application Configuration

testBase/BaseClass.java currently specifies the application using an absolute APK path:

options.setApp("/Users/nirmala/Workspaces/Oct2026Batch/AppiumV01/src/test/java/resources/General-Store.apk");
Before running the tests on another machine, update this path to the project APK location, for example:

options.setApp(System.getProperty("user.dir") + "/src/test/resources/General-Store.apk");
Running the Tests

From the project directory:

cd /Users/nirmala/Workspaces/Oct2026Batch/EcommerceMobileHub
mvn clean test
Run the suite explicitly:

mvn test -Dsurefire.suiteXmlFiles=testng.xml
Reports and Artifacts

After execution, Maven and TestNG generate the following project folders:

target/ - Compiled classes and Maven test results
test-output/ - TestNG reports
reports/ - Additional reports, if configured
screenshots/ - Captured screenshots, if configured
logs/ - Execution logs, if configured
Notes

Appium Server must be running before test execution.
Android emulators must be unlocked and fully started.
The package and APK must remain compatible with the installed Android version.
Parallel execution requires enough emulator and Appium resources for all configured devices.
