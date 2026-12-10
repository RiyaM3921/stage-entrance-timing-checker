
# IBM Bob Usage Documentation

## Project 12: Stage Entrance Timing Checker

### 1. Project Description

Stage Entrance Timing Checker is a Java Swing desktop application designed to manage and monitor theatre performer entrance timings.

It compares scheduled entrance times with actual entrance times and identifies whether performers enter early, on time or late.

### 2. Project Objective

The main objective is to help theatre stage managers coordinate performer entrances, monitor timing differences and maintain accurate entrance records.

### 3. Technology Stack

- Programming Language: Java
- GUI Framework: Java Swing
- Graphics and Components: AWT
- Table Management: JTable
- Data Model: DefaultTableModel
- Time Calculations: Java Time API
- Development Environment: Visual Studio Code

### 4. Application Modules

#### Module 1: Performer Management

- Enter performer names.
- Add performer entrance records.
- Update performer information.
- Remove selected performer records.

#### Module 2: Scheduled Entrance Management

- Enter scheduled entrance times.
- Validate time formats.
- Maintain expected entrance schedules.

#### Module 3: Actual Entrance Tracking

- Record actual entrance times.
- Compare actual and scheduled timings.
- Calculate time differences automatically.

#### Module 4: Entrance Status Detection

The application identifies three entrance statuses:

- ON TIME: Actual entrance matches scheduled entrance.
- EARLY: Performer enters before the scheduled time.
- LATE: Performer enters after the scheduled time.

#### Module 5: Dashboard Statistics

The dashboard displays:

- Total entrances.
- Total on-time entrances.
- Total early entrances.
- Total late entrances.

#### Module 6: Entrance Record Management

- View all entrance records.
- Update selected records.
- Remove selected records.
- Clear all records.
- Reset input fields.

### 5. Application Workflow

1. Launch the Java application.
2. Enter the performer name.
3. Enter the scheduled entrance time.
4. Enter the actual entrance time.
5. Click ADD ENTRANCE.
6. Calculate the time difference.
7. Determine the entrance status.
8. Display the record in the inventory table.
9. Update dashboard statistics.
10. Manage records when necessary.

### 6. Expected Output

The application displays:

- Total performer entrances.
- On-time count.
- Early entrance count.
- Late entrance count.
- Performer names.
- Scheduled entrance times.
- Actual entrance times.
- Time differences.
- Entrance status.

### 7. Input Validation

The application validates:

- Empty performer names.
- Invalid scheduled times.
- Invalid actual times.
- Incorrect time formats.
- Record selection before updating.
- Record selection before removal.

### 8. Testing Scenarios

| Test Scenario | Expected Result |
|---|---|
| Add performer | Record added |
| Enter same scheduled and actual time | ON TIME |
| Enter earlier actual time | EARLY |
| Enter later actual time | LATE |
| Enter invalid time | Validation error |
| Update performer | Record updated |
| Remove performer | Record removed |
| Clear records | All records removed |
| Cross-midnight entrance | Correct time difference |

### 9. Error Handling

The application uses validation checks and JOptionPane messages to handle invalid inputs and missing record selections.

### 10. Limitations

- No permanent database storage.
- No automatic performer tracking.
- Manual time entry is required.
- No external theatre equipment integration.

### 11. Future Enhancements

- Database connectivity.
- Real-time entrance tracking.
- Automated notifications.
- Performer scheduling.
- PDF and Excel report generation.
- Advanced theatre management dashboard.

### 12. Conclusion

Stage Entrance Timing Checker demonstrates Java Swing application development, event-driven programming, time calculations, input validation and data management.

It provides a simple solution for monitoring theatre performer entrances and improving stage coordination.
