# Playwright Java Framework

![tests](https://github.com/venkymutyam/playwright-java-framework/actions/workflows/tests.yml/badge.svg)

UI test framework using Playwright, Java 17, TestNG and Allure, run against saucedemo.com.

## Features
- Page Object Model
- Data-driven tests
- Screenshot and trace on failure
- Config overrides from the command line
- GitHub Actions pipeline

## Run
    mvn test
    mvn test -Dheadless=false

## Report
With the Allure command line installed:

    allure serve target/allure-results
