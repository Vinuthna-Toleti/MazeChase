# 🎮 MazeChase – Java Arcade Game

MazeChase is a classic Pac-Man-inspired arcade game developed using Java. The game allows players to control Pac-Man through a maze, collect food items, avoid ghosts, and achieve the highest possible score.

The application includes a start menu, keyboard controls, ghost movement, score tracking, high-score saving, and game-ending options. The project is built using **Core Java, Java Swing, and AWT. Java Swing and AWT **are used to create the graphical user interface, while Java handles the game logic, player movement, and interactions..

## 🚀 Features

### 🎯 Game Menu
- Interactive start menu.
- Play Game option.
- Instructions section.
- Exit option.

### 👾 Gameplay
- Control Pac-Man using keyboard arrow keys.
- Navigate through a maze.
- Collect food items to increase the score.
- Avoid ghosts to protect player lives.
- Three lives available for each game.
- Automatic ghost movement.
- Wall collision detection.

### 🏆 Score Management
- Real-time score tracking.
- High-score tracking.
- High score saved in a local text file (`highscore.txt`).

### 🎮 Game Controls
- UP Arrow – Move upward.
- DOWN Arrow – Move downward.
- LEFT Arrow – Move left.
- RIGHT Arrow – Move right.

### 🏁 Game Completion
- Game Over screen when all lives are lost.
- Win screen when all food items are collected.
- Play Again option.
- Return to Main Menu option.
- Exit Game option.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core game development |
| Java Swing | Graphical user interface |
| Java AWT | Graphics and event handling |
| Object-Oriented Programming | Game structure and logic |
| HashSet | Managing walls, food, and ghosts |
| Timer | Continuous game updates |
| VS Code | Development environment |

## 📂 Project Structure

```text
MazeChase/
│
├── App.java
├── PacMan.java
│
├── wall.png
├── blueGhost.png
├── orangeGhost.png
├── pinkGhost.png
├── redGhost.png
│
├── pacmanUp.png
├── pacmanDown.png
├── pacmanLeft.png
├── pacmanRight.png
│
├── highscore.txt
└── README.md
```

## ⚙️ Prerequisites

Before running the project, install:

- Java JDK 8 or above.
- Visual Studio Code.
- Extension Pack for Java (Microsoft).

## 💻 Installation and Setup

### Step 1: Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/MazeChase.git
```

Navigate to the project folder:

```bash
cd MazeChase
```

### Step 2: Open in Visual Studio Code

1. Open Visual Studio Code.
2. Select File → Open Folder.
3. Choose the MazeChase project folder.
4. Wait for Java extensions to initialize.

### Step 3: Compile the Project

Open the VS Code terminal and execute:

```bash
javac App.java PacMan.java
```

### Step 4: Run the Application

```bash
java App
```

The game window will open with the MazeChase start menu.

## 🧠 Object-Oriented Programming Concepts

The project demonstrates important Java concepts:

- **Classes and Objects:** The `PacMan`, `Block`, and `App` classes organize the game components.
- **Encapsulation:** Game properties and operations are maintained within classes.
- **Inheritance:** The `PacMan` class extends `JPanel`.
- **Polymorphism:** Methods such as `paintComponent()` and `actionPerformed()` are overridden.
- **Abstraction:** Game operations are organized into separate methods.

## 🎨 Game Screenshots

Add your actual project screenshots here after capturing them.

### Start Menu
<img width="782" height="892" alt="image" src="https://github.com/user-attachments/assets/960fd2b8-048a-4832-8e1f-b096d1be8189" />

### Gameplay
<img width="762" height="903" alt="image" src="https://github.com/user-attachments/assets/4a6aecd4-5b84-425a-a4ab-a0d8da57fc6f" />

### Game Over Screen
<img width="777" height="865" alt="image" src="https://github.com/user-attachments/assets/386b3d09-b0e6-4fd5-9d2c-315aac313b01" />


## 🎯 Project Objective

The main objective of MazeChase is to develop an interactive maze-based arcade game using Java Swing. The project provides practical experience in Java programming, object-oriented concepts, GUI development, event handling, collision detection, and game logic.

## 👩‍💻 Author

VINUTHNA TOLETI

GitHub: https://github.com/Vinuthna-Toleti

## 📜 License

This project is developed for educational and learning purposes. It is inspired by the classic Pac-Man game. Original assets and source-code licensing should be acknowledged where applicable.
