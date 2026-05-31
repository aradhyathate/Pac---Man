# 🟡 Pac-Man Game in Java

A classic **Pac-Man clone** developed using **Java Swing** and **AWT**. This project recreates the iconic arcade experience where players control Pac-Man, collect food pellets, avoid ghosts, and achieve the highest score possible.

## 🎮 Project Overview

This Pac-Man game was built as a beginner-friendly Java game development project to strengthen understanding of:

* Object-Oriented Programming (OOP)
* Java Swing GUI Development
* Event Handling
* Game Loops and Animation
* Collision Detection
* Keyboard Controls
* Data Structures and Collections

The game features a fully playable Pac-Man maze with moving ghosts, score tracking, lives system, and game restart functionality.

---

## ✨ Features

### 🟡 Pac-Man Controls

* Move Pac-Man using Arrow Keys.
* Smooth directional movement.
* Direction-based Pac-Man sprites.

### 👻 Ghost AI

* Multiple ghosts with independent movement.
* Randomized ghost path selection.
* Collision detection with walls and boundaries.

### 🍒 Food Collection System

* Collect food pellets throughout the maze.
* Earn points for each pellet consumed.
* Automatic level reset when all food is collected.

### ❤️ Lives System

* Start with 3 lives.
* Lose a life when colliding with a ghost.
* Game ends when all lives are lost.

### 📊 Score Tracking

* Real-time score display.
* Score increases as food pellets are collected.
* Final score shown on Game Over screen.

### 🔄 Restart Functionality

* Restart the game after Game Over by pressing any key.
* Resets score, lives, player position, and ghost positions.

---

## 🛠️ Technologies Used

* Java
* Java Swing
* Java AWT
* Object-Oriented Programming (OOP)

---

## 📂 Project Structure

```text
PacMan-Game/
│
├── App.java
├── PacMan.java
│
├── wall.png
├── pacmanUp.png
├── pacmanDown.png
├── pacmanLeft.png
├── pacmanRight.png
│
├── blueGhost.png
├── orangeGhost.png
├── pinkGhost.png
├── redGhost.png
│
└── README.md
```

---

## ⚙️ How It Works

### Game Window

The application launches a fixed-size game window using Java Swing's `JFrame`.

### Tile Map System

The maze is created using a custom tile-map representation where:

| Symbol | Meaning       |
| ------ | ------------- |
| X      | Wall          |
| P      | Pac-Man Spawn |
| b      | Blue Ghost    |
| o      | Orange Ghost  |
| p      | Pink Ghost    |
| r      | Red Ghost     |
| Space  | Food Pellet   |
| O      | Empty Space   |

### Collision Detection

The game continuously checks for:

* Pac-Man ↔ Wall collisions
* Pac-Man ↔ Ghost collisions
* Pac-Man ↔ Food collisions
* Ghost ↔ Wall collisions

### Game Loop

A Swing Timer updates the game every 50 milliseconds (~20 FPS) to provide smooth movement and gameplay.

---

## 🎯 Controls

| Key | Action     |
| --- | ---------- |
| ↑   | Move Up    |
| ↓   | Move Down  |
| ←   | Move Left  |
| →   | Move Right |

---

## 🚀 Getting Started

### Prerequisites

* Java JDK 8 or higher
* Any Java IDE (VS Code, IntelliJ IDEA, Eclipse, NetBeans)

### Run the Project

1. Clone the repository

```bash
git clone https://github.com/your-username/pacman-game-java.git
```

2. Navigate to the project folder

```bash
cd pacman-game-java
```

3. Compile the files

```bash
javac App.java PacMan.java
```

4. Run the game

```bash
java App
```

---

## 📚 Concepts Learned

Through this project, I gained practical experience with:

* Java Swing Components
* Event Listeners
* Game Development Fundamentals
* Real-Time Rendering
* Collision Detection Algorithms
* Animation Using Timers
* Java Collections (HashSet)
* Object-Oriented Design

---

## 🔮 Future Improvements

Potential enhancements include:

* Power Pellets
* Ghost Chase & Scatter Modes
* Sound Effects and Background Music
* Multiple Levels
* High Score System
* Pause/Resume Feature
* Better Ghost AI Pathfinding
* Animated Sprites
* Main Menu Screen

---

## 👨‍💻 Author

**Aradhya Thate**

This project was created as part of my journey in learning Java and Game Development. It helped me understand how classic arcade games are structured and implemented using core Java concepts.

---

## ⭐ Support

If you found this project interesting, consider giving it a ⭐ on GitHub!

Contributions, suggestions, and feedback are always welcome.
