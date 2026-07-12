# 🎲 Mini Dice Game (Roll & Win / Predict & Win)

This project is an interactive multiplayer dice-based Android game designed to combine simplicity, strategy, and engaging visual feedback. The gameplay mechanics revolve around a randomized digital dice system, where each roll generates a number that determines player progress.

From a design perspective, the application adopts a minimalist dark-mode UI, enhancing readability while reducing eye strain. It serves as an excellent demonstration of game logic design, UI/UX principles, and Android application development.


## 🎮 Game Modes & Rules

### 1. Roll & Win (Classic Mode)
**Objective:** Be the first player to fill all the dots in your designated color zone by rolling the dice.
* Supports **2 to 4 players**, each represented by a distinct color (Red, Blue, Green, and Yellow).
* Turns rotate automatically between players.
* Tap the **Roll Dice** button on your turn to get a number from 1 to 6.
* If the rolled number is not already filled on your board, that dot is marked.
* If the dot is already filled, your turn is skipped.
* Each number can be filled only once per player.

### 2. Predict & Win (Odd/Even Game)
**Objective:** The first player to fill all 3 dots matching their chosen parity wins.
* At the start of the game, each player permanently chooses **"Odd" (1, 3, 5)** or **"Even" (2, 4, 6)**.
* On your turn, roll the dice.
* If the rolled number matches your chosen parity and the corresponding dot is empty, fill it with your color.
* If the rolled number does not match your choice, or if the dot is already filled, your turn ends with no action.

## ✨ Key Features

* **Local Multiplayer:** Play with friends on a single device.
* **Dynamic UI Updates:** Real-time visual feedback reflecting game state changes instantly.
* **Engaging Animations:** Includes smooth rolling frame animations and tween animations (rotate, scale, translate) for the dice.
* **Haptic Feedback:** Device vibration integrated for a more tactile gaming experience.
* **Fair Play Mechanics:** A robust turn-based approach ensuring accurate turn handling and win-condition validation.
* **Optimized Performance:** The interface is lightweight and responsive across various Android devices.

## 🛠️ Technical Implementation

Developed exclusively for the Android platform, this project showcases core mobile development concepts:
* **Language:** Java
* **UI Layouts:** XML (ConstraintLayout, LinearLayout, RelativeLayout)
* **State Management:** Logic separation for game state tracking (e.g., boolean arrays for player progress)
* **Event-Driven Updates:** Handling activity lifecycles and UI rendering

## 🚀 Getting Started

To run this project locally:
1. Clone the repository to your local machine.
2. Open the project in **Android Studio**.
3. Sync the project with Gradle files.
4. Build and run the application on an Android Emulator or a physical Android device.

## 👨‍💻 Developers

**Developed By:**
* **Hardik Patel**

*Engineering Students at Uka Tarsadia University*
