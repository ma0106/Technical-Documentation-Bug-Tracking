# Technical-Documentation-Bug-Tracking
# Java Memory Match Game

## Introduction
This is a lightweight desktop application developed in **Java** using the **Swing** library. The project features a classic memory card game where players match pairs of colors. It demonstrates fundamental concepts of event-oriented programming and GUI management.

## Prerequisites
Before you begin, ensure you have the following installed:
* **Java Development Kit (JDK):** Version 8 or higher.
* An IDE (like IntelliJ IDEA or Eclipse) or a terminal.

## Installation
Follow these steps to **set up** the project locally:

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/ma0106/Technical-Documentation-Bug-Tracking.git](https://github.com/ma0106/Technical-Documentation-Bug-Tracking.git)
2. Navigate to the project folder:
   ```bash
   cd Technical-Documentation-Bug-Tracking
3. Compile the source code:
   ```bash
    javac JuegoMemoria.java
4. To run the application and start playing, execute the following command in your terminal:
   ```bash
   java JuegoMemoria

1. Click on any gray card to reveal its hidden color.
2. Select a second card to find the matching pair.
3. If the colors match, the cards will disappear from the board.
4. If they don't match, they will flip back after a 700ms delay.
5. The game tracks your total attempts at the top of the window.


---
🐞 Bug Report (Jira Ticket Example)
Ticket ID: MEM-01

Summary: UI freezes when clicking cards rapidly during the timer delay.

Description:
While testing the application, I ran into a critical issue. If a user clicks multiple cards before the previous pair validation finishes (during the 700ms pause), the logic breaks down. The system fails to reset the selection variables, preventing further gameplay.

Steps to Reproduce:

Set up the environment and launch the application.

Click the first card to reveal the color.

Click the second card.

Immediately click a third card before the Timer triggers the card reset.

Expected Result:
The application should ignore any clicks while the validation timer is active.

Actual Result:
The internal logic becomes unresponsive, and the user is unable to continue clicking cards.

Severity: Critical

Status: Open
---
