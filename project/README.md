# Project: Lynx Software Systems — Exception Handling and Input Validation

**Course:** CS 503 — Southern New Hampshire University
**Author:** Meganoti Quinn

## Overview

Lynx Software Systems is a console-based Java application with a menu-driven
interface. From the main menu, a user can:

1. **Income Calculator** — enter hours worked and hourly pay to compute total pay.
2. **Team Division** — divide 100 employees into a chosen number of groups.
3. **View Employee** — look up an employee record.
0. **Exit** — end the program.

`EmployeeController.java` is the controller for the application. It displays
the menu, reads the user's menu choice, and runs each feature. The controller
receives its data-access object (`EmployeeDao`) through its constructor and
works with the project's `Employee` model class.

## The Work: Validation Through Exception Handling

As originally written, the application crashed with runtime exceptions
whenever a user entered unexpected input. The work in this project was to find
every place a runtime exception could escape, catch it, and replace the crash
with a descriptive message that returns the user to the menu. Each fix is
explained by a comment at the site of the change in `EmployeeController.java`.

| Location | Exception | Cause | User-facing message |
|---|---|---|---|
| Income Calculator — hours worked | `NumberFormatException` | `Integer.parseInt()` receives letters instead of a number | "Hours worked must be a number!" |
| Income Calculator — hourly pay | `InputMismatchException` | `Scanner.nextDouble()` receives letters instead of a number | "Hourly pay must be a number!" |
| Team Division — number of groups | `InputMismatchException` | `Scanner.nextInt()` receives letters instead of a number | "Group must be a number!" |
| Team Division — division | `ArithmeticException` | Dividing 100 by 0 groups | "Cannot divide by zero!" |
| View Employee | `NullPointerException` | A method is called on an `Employee` reference that is `null` | "Please contact customer support for this error!" |

### Approach

- **Validate at the point of input.** Each conversion or read that can fail is
  wrapped in its own `try`/`catch`, so the message can name the exact field
  that was wrong instead of giving a generic error.
- **Fail soft, not hard.** After a caught exception, the method returns and
  the main menu loop continues — one bad entry never ends the session or
  loses the user's place.
- **Match the exception to the message.** `Team Division` catches
  `InputMismatchException` and `ArithmeticException` separately because the
  two failures need different instructions to the user.
- **Comment the reasoning.** Every handler carries a comment explaining what
  throws the exception, why, and what the handler does — so the validation
  logic can be reviewed without reverse-engineering the code.

## Running the Application

The controller compiles as part of the Lynx Software Systems project
(package `com.example`, alongside the `Employee` and `EmployeeDao` classes).
Run the project's main class and choose from the menu; try entering letters
at the hours, pay, or groups prompts, or `0` groups, to see each validation
path respond instead of crashing.
