# CSI-2300-Project-Rubik-s-cube-timer
Project Name: Rubik's Cube Scrambler
Team Name: Solo Brew
Team members: Myles Collier

Build Desription: I have built a Rubiks cub scrambler as my final project for CSI 2300. This Scrambler has multiple functionalities that are useful for all cube solvers regardless of skill level or experience. The four main features of this project that a user can take advantage of in their solving of a Rubik's cube are a randomized scramble generator, Stopwatch timer, statistics display, and finally an algorithm list that provides moves to help solve the cube.

See the User Manual file in the Github Repo for more information on how to use the program as well as other helpful Rubiks cube information.

Implementation Manual:



```mermaid
classDiagram
    direction TB

    class Application {
        <<JavaFX>>
    }

    class Window {
        -boolean spaceHeld
        -OLLCases ollCases
        +start(Stage stage) void
        +main(String[] args)$ void
    }

    class OLLCases {
        -String[] caseNames
        -String[] algorithms
        -String[] patternCategories
        -String[] categories
        +getCategories() String[]
        +getCaseNames() String[]
        +getAlgorithms() String[]
        +getPatternCategories() String[]
    }

    class PLLCases {
        -String[] caseNames
        -String[] algorithms
        -String[] patternCategories
        -String[] categories
        +getCategories() String[]
        +getCaseNames() String[]
        +getAlgorithms() String[]
        +getPatternCategories() String[]
    }

    class Scramble {
        -String[] ScrambleMoves$
        ~String[] scramble
        +generateScramble() String
        +getScramble() String
    }

    class Stopwatch {
        -double best
        -double worst
        -double average
        -int solved
        -boolean running
        -long startTime
        -ArrayList~Double~ solveTimes
        +Stopwatch()
        +start() void
        +stop() void
        +calculateAverage() void
        +clear() void
        +getCurrentTime() double
        +getBest() double
        +getWorst() double
        +getAverage() double
        +getSolved() int
        +isRunning() boolean
    }

    class SystemInfo {
        +javaVersion()$ String
        +javafxVersion()$ String
    }

    Application <|-- Window
    Window --> OLLCases : holds reference
    Window ..> PLLCases : creates and uses
    Window ..> Scramble : creates and uses
    Window ..> Stopwatch : creates and uses
```
