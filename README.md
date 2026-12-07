# AVL – Gaming Leaderboard

A Java-based backend application that manages gaming player records and leaderboard rankings using an AVL Tree data structure.

## Features

- Player Management – Add, search, update and delete player records.
- AVL Tree Implementation – Maintain a self-balancing Binary Search Tree.
- Leaderboard Rankings – Display players in descending order of points.
- Player Search – Search players using unique Player IDs.
- Score Management – Update player points with validation.
- Duplicate ID Prevention – Prevent duplicate player records.
- Tree Height – Retrieve the current AVL Tree height.
- Clear Leaderboard – Remove all player records.

## Technologies Used

- Java
- Spring Boot
- Maven
- REST APIs
- AVL Tree
- Docker
- Render

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /add | Add a player |
| GET | /search/{id} | Search player by ID |
| GET | /ranks | Get leaderboard rankings |
| GET | /height | Get AVL Tree height |
| PUT | /update/{id}/{points} | Update player points |
| DELETE | /delete/{id} | Delete a player |
| DELETE | /clear | Clear all players |

## Live Deployment

https://avl-backend-pl7a.onrender.com

## GitHub Repository

https://github.com/dharcinim/avl-backend

## Project Objective

The objective of this project is to develop a backend system for managing gaming player information and leaderboard rankings while applying AVL Tree concepts such as insertion, deletion and tree balancing.

## Note

Player records are currently maintained in memory and are not persisted in a database. Data is cleared when the application restarts.

## Developer

**Dharcini**

GitHub: https://github.com/dharcinim
