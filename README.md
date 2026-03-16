# Expense Tracker CLI

Simple CLI application built in Java to track expenses.

## Features
* **Operations** : Add, update, delete, summary and list expenses.
* **Date persistence**: Automatically saves and loads data form 'data.csv' using **OpenCSV**.
* **Summaries**: Can view total expenses or filter by month.

## Tech Stack
* **Java 17**
* **Maven** (Dependency Management)
* **OpenCSV** (CSV Parsing Library)

## Project Structure
The project follows a **Layered Architecture** to ensure the code is maintainable and testable:
* `org.example.Main`: The entry point that initializes the app.
* `org.example.ui`: **UI Layer** – Handles the command loop and translates user input.
* `org.example.service`: **Service Layer** – Contains business logic (sums, filtering).
* `org.example.repository`: **Data Layer** – Manages CSV File I/O operations.
* `org.example.model`: **Model Layer** – Defines the `Expense` data structure.

## Commands Reference
| Command | Usage | Description |
| :--- | :--- | :--- |
| **add** | `add <desc> <amount>` | Adds a new expense with today's date. |
| **list** | `list` | Displays all expenses in a aligned table. |
| **sum** | `sum` | Shows the total sum of all expenses. |
| **sum** | `sum <month>` | Shows total for a month (e.g., `sum 3` or `sum March`). |
| **update** | `update <id> <desc> <amt>` | Modifies an existing record by ID. |
| **delete** | `delete <id>` | Removes a record and re-indexes the list. |
| **exit** | `exit` | Closes the application. |

## How to Run
1. **Clone the project**
2. **Build with Maven**
    ```bash
    mvn install
3. Run the Main class from your IDEA or via terminal:
    ```bash
   mvn exec:java -Dexec.mainClass="org.example.Main"