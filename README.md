# Game Library

A text-based digital game library written in Java with BlueJ.
Course: 420-101 Programming 1, Vanier College.
Authors: Firdos Patel and Fatima Mousawi.

## What it does
- Stores games of three types: single-player, multiplayer and online
- Lists all games, filters by genre or platform, and shows top-rated games
- Lets you rate games from 1 to 5 and see the average rating
- Lets you add your own games
- Records play sessions (in minutes) and shows total play time per game

## How to run
1. Download the ZIP from GitHub (Code → Download ZIP) and unzip it.
2. Open BlueJ, then Project → Open Project, and choose the unzipped folder.
3. Click Compile.
4. Right-click the `Main` class, choose `void main(String[] args)`, and click OK
   (leave the box empty).
5. Use the Terminal window that opens to follow the menu.

## How to use the menu
Type the number of an option and press Enter:
- Pick a game from the list by typing its number.
- Rate a game with a number from 1 to 5.
- When you add a game or start a session, answer each question that appears.
- Type 0 to exit.

## Classes
- Game: the parent class (title, genre, platform, age rating, ratings)
- SinglePlayerGame, MultiPlayerGame, OnlineGame: subclasses of Game
- GameSession: one play session (game + minutes)
- GameLibrary: holds the games and sessions and runs the menu
- Main: starts the program

## Tests
Each class has a test class. In BlueJ, click "Test All" or right-click a test class and run it.

## Files
- UML diagram: see the UML file in this repository
- License: MIT (see LICENSE)
