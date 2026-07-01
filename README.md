# Number Guessing Game

A simple command-line Number Guessing Game written in Java.

The program randomly selects a number between `1` and `10`. The user enters one guess, and the program checks whether the guess matches the secret number.

## Features

- Generates a random number from 1 to 10
- Accepts user input from the keyboard
- Checks whether the guess is correct
- Displays the secret number if the guess is wrong
- Beginner-friendly Java console program

## Requirements

- Java JDK installed
- Command Prompt, Terminal, or any Java IDE

## File Name

Since the public class name is:

```java
public class NumberGussingGame
```

the Java file should be saved as:

```text
NumberGussingGame.java
```

> Note: The class name appears to be spelled as `NumberGussingGame`.  
> If you want the correct spelling, you can rename both the class and file to `NumberGuessingGame`.

## How to Compile and Run

### Step 1: Open Terminal or Command Prompt

Go to the folder where the Java file is saved.

### Step 2: Compile the Program

```bash
javac NumberGussingGame.java
```

### Step 3: Run the Program

```bash
java NumberGussingGame
```

## How to Use

When the program starts, it asks the user to guess a number between 1 and 10.

Example:

```text
Guess a number (1-10): Enter a number:
```

The user enters a number.

Example:

```text
5
```

If the guess is correct, the program displays:

```text
You guessed it right
```

If the guess is wrong, the program displays the correct secret number:

```text
Wrong the secret number is 8
```

## Example Output

```text
Guess a number (1-10): Enter a number:
4
Wrong the secret number is 7
```

Another possible output:

```text
Guess a number (1-10): Enter a number:
6
You guessed it right
```

## Program Explanation

The program uses two important Java classes:

| Class | Purpose |
|---|---|
| `Scanner` | Takes input from the user |
| `Random` | Generates a random number |

## Main Logic

The program works like this:

1. Create a `Scanner` object to read user input.
2. Create a `Random` object to generate a random number.
3. Generate a secret number between 1 and 10.
4. Ask the user to enter a guess.
5. Compare the guess with the secret number.
6. Print whether the user guessed correctly or not.

## Code Concepts Used

- Classes and objects
- `main` method
- User input using `Scanner`
- Random number generation using `Random`
- `if-else` condition
- Integer variables

## Notes

- The user gets only one chance to guess the number.
- The secret number changes every time the program runs.
- The number range is from 1 to 10.
- The program is useful for practicing basic Java syntax and conditions.

## Possible Improvements

- Allow the user to guess multiple times
- Add a loop until the correct number is guessed
- Add difficulty levels
- Add input validation
- Count the number of attempts
- Add a replay option
- Fix the class name spelling from `NumberGussingGame` to `NumberGuessingGame`
- Close the `Scanner` properly in all cases

## Author

Created as a beginner-friendly Java command-line project.
