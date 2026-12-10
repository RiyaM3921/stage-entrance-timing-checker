
# Stage Entrance Timing Checker

## 1. Project Overview

Stage Entrance Timing Checker is a Java-based desktop application developed using Java Swing.

The application helps theatre stage managers monitor performer entrance schedules and compare planned entrance times with actual entrance times.

It identifies whether performers enter the stage early, exactly on time, or late.

## 2. Project Objectives

- Monitor performer entrance schedules.
- Record scheduled entrance times.
- Record actual entrance times.
- Calculate entrance time differences.
- Identify early, on-time and late performers.
- Display entrance statistics.
- Maintain performer entrance records.

## 3. Features

1. Add performer entrance records.
2. Enter performer names.
3. Enter scheduled entrance time.
4. Enter actual entrance time.
5. Calculate time differences automatically.
6. Identify early entrances.
7. Identify on-time entrances.
8. Identify late entrances.
9. Update selected entrance records.
10. Remove selected records.
11. Clear all records.
12. Display total entrance statistics.
13. Handle entrances crossing midnight.
14. Validate user inputs.

## 4. Technologies Used

- Java
- Java Swing
- AWT
- Java Time API
- JTable
- DefaultTableModel
- Object-Oriented Programming

## 5. Project Structure

Stage_Entrance_Timing_Checker/
|
|-- Main.java
|-- README.md
|-- IBMBobUsage.md

## 6. System Requirements

- Java JDK 8 or later
- Visual Studio Code
- Java Extension Pack
- Windows operating system

## 7. Installation and Execution

### Step 1: Install Java

Install the Java Development Kit (JDK).

Verify installation:

```bash
java -version
javac -version
```

### Step 2: Open Project

Open the Stage_Entrance_Timing_Checker folder in Visual Studio Code.

### Step 3: Compile

Open the terminal and execute:

```bash
javac Main.java
```

### Step 4: Run

Execute:

```bash
java Main
```

## 8. How to Use

### Step 1: Enter Performer Details

Enter the performer name.

### Step 2: Enter Scheduled Time

Provide the expected entrance time using HH:mm format.

Example:

09:30

### Step 3: Enter Actual Time

Provide the actual performer entrance time.

Example:

09:35

### Step 4: Add Entrance

Click the ADD ENTRANCE button.

The application automatically calculates the difference and determines the entrance status.

### Step 5: View Results

The application displays:

- Total entrances
- On-time entrances
- Early entrances
- Late entrances
- Time difference
- Entrance status

### Step 6: Update or Remove

Select a record from the table to update or remove it.

## 9. Sample Test Data

| Performer | Scheduled | Actual | Expected Status |
|---|---|---|---|
| Performer 1 | 09:30 | 09:30 | ON TIME |
| Performer 2 | 10:00 | 09:55 | EARLY |
| Performer 3 | 11:00 | 11:10 | LATE |
| Performer 4 | 12:00 | 12:05 | LATE |
| Performer 5 | 13:00 | 12:50 | EARLY |

## 10. Testing Scenarios

| Test Case | Expected Result |
|---|---|
| Add valid performer | Record added |
| Empty performer name | Validation message |
| Invalid scheduled time | Validation message |
| Invalid actual time | Validation message |
| Same scheduled and actual time | ON TIME |
| Actual time is earlier | EARLY |
| Actual time is later | LATE |
| Update selected record | Record updated |
| Remove selected record | Record removed |
| Clear all records | Inventory cleared |
| Entrance crosses midnight | Correct time difference |

## 11. Limitations

- Records are stored in application memory.
- Records are lost when the application closes.
- No database integration is included.
- No real-time stage hardware integration is available.
- Entrance timing depends on manually entered times.

## 12. Future Enhancements

- Integrate MySQL or SQLite database.
- Add automatic real-time clock tracking.
- Generate entrance timing reports.
- Add performer profiles.
- Provide sound notifications for late entrances.
- Export records to Excel or PDF.
- Add login and authentication.

## 13. Conclusion

Stage Entrance Timing Checker is a simple theatre management application developed using Java Swing.

It demonstrates Java GUI development, event handling, table management, input validation, time calculations and object-oriented programming.

The application helps theatre stage managers monitor performer entrance schedules and identify timing differences efficiently.
