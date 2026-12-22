# CodSoft Java Development Internship

Welcome to my repository for the **CodSoft Java Development Internship**. This repository contains the completed tasks demonstrating core Java programming, object-oriented design (OOP), input validation, and clean console-based architecture.

## Prerequisites

* **Java Development Kit (JDK)** 8 or higher installed and added to your system `PATH`.
* Verify installation via terminal:
  ```bash
  java -version
  javac -version
  ```

## Repository Structure

```text
CODSOFT/
├── TASKNO1/
│   └── NumberGame.java
├── TASKNO2/
│   └── GradeCalculator.java
└── TASKNO3/
    ├── Main.java
    ├── ATM.java
    └── BankAccount.java
```

## Tasks Overview & Execution Instructions

### Task 1: Number Game

An interactive guessing game where the computer generates a random number between `1` and `100`. Features include attempt limits, "Too High / Too Low" hints, multi-round replay, dynamic scoring based on remaining attempts, and exception-safe input validation.

#### Why 7 Attempts? (The Binary Search Logic)

The maximum number of attempts is capped at **7** based on the mathematics of **Binary Search**:

$$\log_2(100) \approx 6.64$$

If a player always guesses the exact midpoint of the remaining range ($50 \rightarrow 25 \rightarrow 12 \rightarrow \dots$), they cut the search space in half each turn and are mathematically guaranteed to find any secret number between $1$ and $100$ within **7 guesses**. This makes the game fair and solvable every round with optimal logic, while penalizing random guessing.

#### How to Run

```bash
cd TASKNO1
javac NumberGame.java
java NumberGame
```

### Task 2: Student Grade Calculator

Takes the number of subjects and individual marks (out of `100`) with two-tier input validation (data type + `0–100` domain bounds). It computes the total marks, avoids integer-division truncation by casting to `double`, formats the average percentage to two decimal places, and assigns a grade tier (`A+` to `F`).

#### How to Run

```bash
cd TASKNO2
javac GradeCalculator.java
java GradeCalculator
```

### Task 3: ATM Interface

Demonstrates **Object-Oriented Programming (OOP)** using encapsulation and class composition:

* `BankAccount.java` — Stores the `private double balance` and enforces transaction rules (no negative deposits, no overdrafts) without any UI code.
* `ATM.java` — Receives a `BankAccount` instance, manages the interactive menu, and validates all numeric inputs safely.
* `Main.java` — Entry point that initializes the account (starting balance: `Rs. 5000.00`) and launches the ATM interface.

#### How to Run

Because this task spans **three separate `.java` files**, compile them together using `*.java` before running `Main`:

```bash
cd TASKNO3
javac *.java
java Main
```

*(PowerShell one-liner)*:

```powershell
cd TASKNO3 ; javac *.java ; if ($?) { java Main }
```

## Author

* **Role:** Java Development Intern @ CodSoft
* **Tags:** `#codsoft` `#javadevelopment` `#java` `#internship`
