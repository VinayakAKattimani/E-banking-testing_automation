========================================================
 E-BANKING WEB APPLICATION TEST AUTOMATION FRAMEWORK
========================================================

PROJECT OVERVIEW
----------------
This project is an end-to-end test automation framework developed to
validate an E-Banking web application with an unstable and partially
broken backend. The application exhibits real-world production issues
such as broken navigation flows, unexpected alerts, overlapping UI
elements, and inconsistent backend responses.

The purpose of this framework is to demonstrate practical QA automation
skills, scalable framework design, and effective handling of unreliable
systems.

--------------------------------------------------------

TECHNOLOGY STACK
----------------
- Java
- Selenium WebDriver
- TestNG
- Maven
- Page Object Model (POM)
- Jenkins (CI/CD)
- Git & GitHub

Planned Enhancements:
- Extent / Allure Reporting
- TestNG Listeners with Screenshot Capture

--------------------------------------------------------

TEST COVERAGE
-------------
AUTHENTICATION MODULE
- Login with valid credentials
- Login with invalid credentials
- Login with empty fields (alert validation)
- Reset button behavior validation

CUSTOMER MANAGEMENT MODULE
- New Customer creation
- Edit Customer
- Delete Customer (identified as a defect)

ACCOUNT MANAGEMENT MODULE
- New Account creation
- Delete Account
- Mini Statement
- Customised Statement

DASHBOARD & NAVIGATION
- Menu navigation validation
- Handling overlapped and non-interactable elements
- JavaScript-based interactions
- Explicit waits for dynamic UI behavior

--------------------------------------------------------

KNOWN DEFECTS
-------------
- Certain dashboard menu items intermittently become non-clickable
  due to a dynamically moving banner overlapping the elements.
- Submit actions redirect to non-functional pages because of backend
  instability.
- These issues are intentionally logged and validated as defects
  instead of being force-passed.

--------------------------------------------------------

FRAMEWORK HIGHLIGHTS
--------------------
- Modular and scalable Page Object Model architecture
- Reusable utility methods for waits, alerts, scrolling, and JS execution
- SoftAssertions to continue execution while capturing failures
- CI execution through Jenkins
- Designed for easy expansion and maintenance

--------------------------------------------------------

EXECUTION STEPS
---------------
1. Clone the repository
2. Import the project as a Maven project
3. Configure browser and environment settings if required
4. Execute TestNG suites locally or via Jenkins

--------------------------------------------------------

CI/CD INTEGRATION
-----------------
- Automated test execution using Jenkins
- Supports repeated regression runs
- Framework ready for report publishing and artifact storage

--------------------------------------------------------

PURPOSE
-------
This project demonstrates:
- Real-world automation framework design
- Handling defect-prone applications
- Effective synchronization strategies
- Industry-aligned QA automation practices

--------------------------------------------------------

FUTURE ENHANCEMENTS
-------------------
- Payment Gateway module testing
- Logout functionality validation
- Screenshot capture on test failure
- Extent / Allure reporting integration
- Data-driven testing implementation

--------------------------------------------------------

AUTHOR
------
Vinayak Kattimani
QA Automation Engineer
(Selenium | TestNG | CI/CD)

========================================================
