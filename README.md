# 🎮 UnBeaten XO (Tic-Tac-Toe Pro)

A highly polished, modern desktop application of the classic Tic-Tac-Toe game, featuring an **unbeatable AI opponent**, professional UI/UX, and robust database integration for user statistics.

Built entirely in Java with a custom JavaFX GUI.

---

## ✨ Key Features

- 🧠 **Unbeatable AI (Minimax)**: The AI opponent uses an optimized Minimax algorithm with depth-penalization. If you play perfectly, the game will end in a draw. If you make a single mistake, the AI will crush you.
- 🎨 **Modern Aesthetics**: A beautifully designed user interface featuring dark mode, glassmorphism elements, custom fonts, hover animations, and neon accents. Built programmatically without FXML for total reliability.
- 📊 **Dynamic Dashboard**: Register as a player and track your total matches, wins, losses, and draws dynamically.
- 🔌 **Offline-Resilient Database Layer**: Designed to seamlessly connect to a MySQL database to save game history. However, it features an intelligent graceful-degradation fallback: if MySQL is offline or unconfigured, the app bypasses the database and allows you to play using an in-memory session.
- 🚀 **One-Click Startup**: Includes an automated `start.bat` script that downloads a portable instance of Apache Maven, resolves dependencies, initializes the database, and launches the application—meaning zero setup headache for the user.

---

## 🛠️ Tech Stack

- **Language**: Java 17+
- **GUI Framework**: JavaFX
- **Database**: MySQL Server (with JDBC Connector)
- **Build Tool**: Apache Maven (Portable version included via script)

---

## 🚀 Getting Started

### Prerequisites
- **Java JDK 17** (or higher) installed and added to your system `PATH`.
- **MySQL Server** (Optional, but recommended for saving game history).

### Installation & Execution

The absolute easiest way to run the application is to use the provided setup script.

1. **Clone the repository:**
   ```bash
   git clone https://github.com/vishwakarthick1789/UnBeaten_XO.git
   cd UnBeaten_XO
   ```

2. **Database Setup (Optional):**
   If you wish to save your match history permanently, ensure your MySQL server is running. The application defaults to username `root` and password `root`.

3. **Run the Application:**
   Simply double-click the `start.bat` file in your file explorer, or run it via terminal:
   ```bash
   start.bat
   ```
   > **What does this script do?** 
   > It automatically downloads a portable version of Maven (so you don't have to install it globally), attempts to initialize your MySQL database using `schema.sql`, compiles the Java code, downloads JavaFX dependencies, and launches the desktop app.

---

## 🧠 How the AI Works

The AI is powered by the **Minimax Algorithm**, a recursive decision-making algorithm used in game theory. 
- It simulates every possible future move on the board all the way to the end of the game.
- It assigns a score: `+10` if the AI wins, `-10` if the human wins, and `0` for a draw.
- **Depth Penalty**: To ensure the AI plays aggressively, the score is penalized by the depth of the recursive tree (`10 - depth`). This guarantees the AI will always choose the shortest possible path to victory, and the longest possible path to defeat.

---

## 👨‍💻 Author

Built by [Vishwakarthick](https://github.com/vishwakarthick1789).
