# CodeTrack

## Personal Coding Practice Analyzer

CodeTrack is a Java-based command-line application designed to help users manage, track, search, and analyze their coding practice problems.

The application allows users to maintain coding problems with information such as question name, topic, difficulty, independent solving status, solving date, time taken, notes, tags, favorite status, and revision status.

CodeTrack also provides reports, statistics, search and filtering features, data export, backup and restore functionality, and configurable data storage.

## Features

### Problem Management
- Add coding problems
- View all coding problems
- Update coding problems
- Delete coding problems
- Mark and view favorite problems
- Mark and view revision problems

### Search & Filter
- Search by topic
- Search by question name
- Search by difficulty
- Search by solved status
- Search by tags
- Search by notes
- Search by favorite status
- Search by revision status
- Search by exact date
- Search by date range
- Advanced filtering
- Sort by question name
- Sort by topic
- Sort by difficulty
- Sort by time taken
- Sort by date solved

### Reports
- Weekly progress report
- Monthly progress report
- Practice dashboard
- Daily coding streak
- Recent solved problems
- Difficulty summary

### Statistics
- Overall success percentage
- Weakest topic
- Strongest topic
- Topic statistics
- Most practiced topic
- Least practiced topic
- Average solving time by topic
- Overall average solving time
- Total coding time
- Total independently solved problems
- Top time-consuming problems
- Most solved difficulty
- Least solved difficulty
- Fastest solved problem
- Slowest solved problem
- Monthly coding hours
- Weekly coding hours
- Average problems per day

### Export & Backup
- Export dashboard report
- Export data to CSV
- Create data backups
- Restore backup data

### Settings
- Version information
- About CodeTrack
- Change data folder
- Reset all coding problem data
- Theme placeholder for a future version

### Data Management
- File-based data storage
- Generic file save/load operations
- Configurable data folder
- Persistent data-folder configuration


## Technologies

- Java
- Java Collections Framework
- Java I/O
- Java Time API
- File-based storage
- Command Line Interface (CLI)

### Java Concepts Used

- Object-Oriented Programming
- Classes and Objects
- Encapsulation
- ArrayList
- HashMap
- Exception Handling
- File Handling
- Generic utility methods
- Sorting and filtering
- Date and time handling


## Project Structure

```text
CodeTrack/
│
├── CodingProblem.java
├── TopicStats.java
├── ProblemManager.java
├── SearchManager.java
├── ReportManager.java
├── Dashboard.java
├── FileManager.java
├── ValidationUtils.java
├── InputUtils.java
├── Main.java
│
├── codetrack_settings.txt
├── README.md
└── screenshots/
```

## How to Run

### Prerequisites

Make sure Java JDK is installed on your system.

Check the Java version:

```bash
java -version
```


### Compile the Project

Open a terminal in the CodeTrack project folder:

```bash
cd CodeTrack
```

Compile all Java files:

```bash
javac *.java
```

If the compilation is successful, no error message will be displayed.

### Run the Application

Start CodeTrack using:

```bash
java Main
```

The CodeTrack main menu will be displayed:

```text
========== CODETRACK ==========
---------------------
1. Problem Management
2. Search & Filter
3. Reports
4. Statistics
5. Export & Backup
6. Settings
7. Exit
---------------------
Enter your choice:

Select the required option from the menu and follow the instructions displayed by the application.

```

## Screenshots

### Main Menu

![CodeTrack Main Menu](screenshots/main-menu.png)

### Problem Management

![Problem Management](screenshots/problem-management.png)

### Search & Filter

![Search and Filter](screenshots/search-filter.png)

### Reports

![Reports](screenshots/reports.png)

### Statistics

![Statistics](screenshots/statistics.png)

### Export & Backup

![Export and Backup](screenshots/export-backup.png)

### Settings

![Settings](screenshots/settings.png)


## Data Storage

CodeTrack uses file-based storage instead of a database.

The application stores coding problem data in:

```text
coding_problems.txt
```

This file contains the saved coding problems managed by CodeTrack.

### Data Folder Configuration

CodeTrack allows the user to change the location where the coding problem data is stored through:

Settings → Change Data Folder

The selected data folder is remembered between application sessions.

The selected folder path is stored in:

codetrack_settings.txt

For example:

CodeTrack/
└── codetrack_settings.txt

Selected Data Folder/
└── coding_problems.txt

If the user changes the data folder to:

C:\Users\HP\Desktop\CodeTrackData

the coding problem data is stored as:

C:\Users\HP\Desktop\CodeTrackData\coding_problems.txt


### Backup and Export

CodeTrack also provides separate functionality for:

Data backup
Backup restoration
CSV export
Dashboard report export



## Future Enhancements

- Graphical User Interface (GUI)
- Theme customization
- Database-based storage
- Cloud synchronization
- User authentication
- More advanced analytics and visualizations
- Additional coding practice metrics
- Automated reminders for revision problems
- Improved dashboard visualization
- Import coding problems from external files



## Author

**Dhanush J**

CodeTrack is a personal Java project created to practice and demonstrate Java programming, Object-Oriented Programming, file handling, collections, problem-solving, and application design.