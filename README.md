# Virtual Quiz System

A Java Swing desktop application for creating, administering, and attempting multiple-choice quizzes. The project stores questions and student results in local text files and does not require a database or internet connection.

## Features

### Main menu
- Separate administrator and student entry points.
- Direct navigation back to the main menu.

### Student flow
- Enter a roll number or student name.
- Take a multiple-choice quiz.
- Select one answer per question.
- Prevent submission until an option is selected.
- View the final score and automatically save the attempt.
- Cancel or exit the quiz through the Back control.
- Return to the main menu when no questions are available.

### Administrator flow
- Secure demonstration login with a username and password.
- Add new questions with four options and a correct answer.
- View all questions and their correct answers.
- View all student attempts and timestamps.
- Clear all questions or all student results after confirmation.
- Cancel question creation or log out to the main menu.

## Technology

- Java with standard Java APIs
- Java Swing and AWT
- Text-file storage

## Project structure

```text
virtual-quiz-system/
├── src/gui/
│   ├── Main.java
│   ├── MainWindow.java
│   ├── MainMenuPanel.java
│   ├── AdminLoginPanel.java
│   ├── AdminDashboard.java
│   ├── AddQuestionDialog.java
│   ├── StudentEntryPanel.java
│   ├── QuizPanel.java
│   ├── Question.java
│   ├── FileHandler.java
│   ├── AdminPanel.java
│   └── StudentQuiz.java
├── questions.txt
└── results.txt
```

## Requirements

- Java Development Kit 21 or later
- A Windows, Linux, or macOS desktop environment that supports Swing

## Build and run

Run the following commands from the project root:

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Path src/gui -Filter *.java).FullName
java -cp out gui.Main
```

The same commands work with a JDK on Linux or macOS, replacing the PowerShell compile command with:

```bash
javac -encoding UTF-8 -d out src/gui/*.java
java -cp out gui.Main
```

VS Code users can also open [src/gui/Main.java](src/gui/Main.java) and run its `main` method.

## Administrator login

- Username: `admin`
- Password: `1234`

These credentials are hard-coded for this academic demonstration. Replace them with a secure login mechanism before real deployment.

## Data files

`questions.txt` and `results.txt` are stored in the project working directory.

### Question file format

Each question uses six lines:

```text
Question text
Option A
Option B
Option C
Option D
Correct answer letter (A, B, C, or D)
```

The project includes 10 starter questions in `questions.txt`.

### Result file format

Each saved attempt is written as:

```text
studentName,score,totalQuestions,YYYY-MM-DD HH:mm:ss
```

For example:

```text
Student 101,8,10,2026-12-11 14:30:00
```

## Common actions

- **Student quiz:** Choose Student Quiz, enter a roll number, answer each question, and select Finish.
- **Add a question:** Log in as admin, select Add Question, fill in all fields, choose A-D as the answer, and save.
- **View results:** Log in as admin and select View Results.
- **Reset data:** Log in as admin and use Clear Questions or Clear Results. Both actions require confirmation.

## Limitations

- Data is stored in plain text rather than an encrypted database.
- Administrator credentials are hard-coded.
- The quiz has no countdown timer.
=======