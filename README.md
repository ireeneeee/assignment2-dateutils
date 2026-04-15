# Assignment 2 - DateUtils Project

## Description
This project is a Java Maven implementation of a utility class called `DateUtils`, developed for a Software Engineering assignment.
The project includes utility methods, JUnit tests, custom exception handling, Mockito-based mocking, and static analysis with PMD.

## Implemented Components
- `DateUtils.java` - utility class
- `CalendarService.java` - helper interface
- `InvalidDateFormatException.java` - custom exception
- `DateUtilsTest.java` - test class

## Implemented Methods
- `isLeapYear(int year)`
- `isValidISODate(String date)`
- `addDays(String isoDate, int days)`
- `isWeekend(String isoDate, CalendarService service)`

## Technologies Used
- Java 17
- Maven
- JUnit 5
- Mockito
- PMD

## How to Run the Tests
Execute the following command in the project root:

```bash
mvn test