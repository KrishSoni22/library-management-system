# Library Management System

A command-line Library Management System in Java implementing item cataloging, member borrowing limits, loan tracking, simulated time advance, fine calculations, reports, and reservations.

## Design
The UML class diagram submitted for Milestone 1 is included as `BC2025045_UML.pdf`.

## Features
- **Item Hierarchy:** `Book`, `Magazine`, and `ReferenceBook` extending `LibraryItem`. Borrowable items implement the `Borrowable` interface with item-specific daily fine rates (₹2/day for books, ₹1/day for magazines).
- **Member Hierarchy:** `Student` (max 3 items, 14 days), `Staff` (max 4 items, 21 days), and `Faculty` (max 5 items, 30 days) extending `Member`.
- **Core Commands:**
  - `ADD_BOOK`, `ADD_MAGAZINE`, `ADD_REFERENCE`, `ADD_MEMBER`
  - `BORROW` (validates item existence, borrowability, availability, and member borrowing limits)
  - `RETURN` (calculates late fines based on simulated days late and re-issues to waiting reservation queue if present)
  - `ADVANCE` (moves simulated system clock forward)
  - `RESERVE` (places a member in a FIFO reservation queue for items currently on loan)
- **Reports:**
  - `INVENTORY` (lists all items and statuses: `AVAILABLE`, `ON_LOAN|<memberId>`, or `NOT_BORROWABLE`)
  - `LOANS` (lists active loans of a member, sorted by due day, then item ID)
  - `OVERDUE` (lists overdue loans, sorted by most days late first, then item ID)
  - `SEARCH` (case-insensitive substring search in titles, sorted alphabetically by title, then item ID)
- **Exception Handling:** Centralized exception handling in `Main` catching domain exceptions extending `LibraryException`.

## Building and Running

### Compile
```bash
javac *.java
```

### Run
```bash
java Main
```

Or run with standard input redirection:
```bash
# Windows
cmd.exe /c "java Main < sample.txt > out.txt && fc out.txt expected_sample.txt"

# Linux / macOS
java Main < sample.txt > out.txt && diff -u out.txt expected_sample.txt
```

### Automated Tests
Run the test suite covering the sample session, custom error cases, limits for all member types, and reservation workflows:

```cmd
run_tests.bat
```
*(On Linux/macOS: `./run_tests.sh`)*
