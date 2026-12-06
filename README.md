# Ski-Simulator
A Java console-based downhill skiing game developed as an Advanced
Programming project. Choose a difficulty, ski down a generated mountain,
avoid obstacles, collect bonuses, and try to reach the finish.

Features
- Three difficulty levels: Easy, Medium, and Hard.
- Keyboard-controlled skier movement.
- Randomly generated mountain with trees, rocks, and bonus items.
- Health and collision system.
- Score and distance tracking.
- A guaranteed safe route through the generated mountain.
- Console interface with emoji-based game objects.
  
Technologies
- Java 21
- Maven
- JLine 3.30.6 for keyboard input without pressing Enter
  
How to Run
Requirements
- JDK 21 or later
- IntelliJ IDEA
- Maven (IntelliJ can use the Maven wrapper/integration to import the
  project)
Run in IntelliJ IDEA
1. Clone or download this repository.
2. Open the project in IntelliJ IDEA.
3. Allow IntelliJ to import the Maven project and download its dependencies.
4. Set the project SDK to JDK 21 or later.
5. Open src/main/java/org/example/skiingsimulator/Main.java.
6. Run the main() method.
7. Use the menu to start a game and select a difficulty.
   
Controls
Key   Action
A   Move left
D   Move right
Q   Quit the current game
Difficulty Levels
Difficulty     Skiing speed           Tree           Rock        Bonus points occurance in % 
Easy                20 km/h            10%             5%             30
Medium              40 km/h            15%            10%             35
Hard                60 km/h            20%            15%             45
A tree collision reduces health by 20 points. A rock collision reduces
health by 35 points. Collecting a bonus increases the score according to
the selected difficulty.

Project Structure
The application is organized into separate classes:
- Main --- displays the main menu and handles difficulty selection.
- Game --- manages the game loop, movement timing, collisions, and
  game completion.
- Player --- stores player position, health, and score.
- Mountain --- generates and scrolls the mountain and its objects.
- MountainObject --- abstract base class for objects on the mountain.
- Tree, Rock, Bonus --- implement the specific behaviour of obstacles and collectibles.
- Difficulty --- defines the available difficulty levels and theirsettings.
- Render --- displays the game and results in the console.
- KeyboardEnter --- reads keyboard input through JLine.
