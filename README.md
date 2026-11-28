# Java Password Generator

A simple password generator developed in Java. Users can customize their passwords by choosing the character types they want to include and specifying the desired password length.

## Features

- **Custom Password Length:** Choose a password length of at least 8 characters.
- **Uppercase Letters:** Optionally include uppercase letters (A–Z).
- **Lowercase Letters:** Optionally include lowercase letters (a–z).
- **Digits:** Optionally include numbers (0–9).
- **Symbols:** Optionally include special characters.
- **Secure Random Generation:** Uses Java's `SecureRandom` class to select random characters.
- **Input Validation:** Checks the password length and validates user choices.
- **Default Character Pool:** If no character type is selected, all available character types are used automatically.

## Technologies Used

- **Java** — Programming language.
- **Scanner** — Reads user input from the console.
- **SecureRandom** — Generates random character selections.

## How to Run

### Requirements

- Java Development Kit (JDK) installed on your computer.
- A Java IDE or terminal.

### Run with a Java IDE

1. Clone or download this repository.
2. Open the project in your preferred Java IDE.
3. Run `PasswordGenerator.java`.
4. Enter a password length of at least 8 characters.
5. Choose whether to include uppercase letters, lowercase letters, digits, and symbols by entering `y` or `n`.
6. View your generated password in the console.

### Run from the Terminal

Navigate to the directory containing `PasswordGenerator.java` and execute:

```bash
javac PasswordGenerator.java
java PasswordGenerator
```

## How It Works

1. The program asks the user to enter the desired password length.
2. It validates the length and requests another value if the length is less than 8.
3. The user chooses which character types to include.
4. The program builds a character pool based on these choices.
5. If no character type is selected, the program uses all available character types.
6. `SecureRandom` selects random characters from the character pool to generate the password.
7. The generated password is displayed in the console.

## Purpose

This project was created to practice Java programming, methods, user input, conditional statements, loops, string manipulation, and random character generation.

## Author

**Serhan Aydul**
