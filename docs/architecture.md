# Architecture decisions - Valorant Strategy Planner

## 1. Overview
the Valorant Strategy Planner is a web application disegned for helping players and teams creating, visualizing, and organazing their own strats.

The system will follow a client-server architecture, separating the frontend from the backend.

## 2. Architecture 
the application will be divided into two main components:
### Frontend
- Responsible for the user interface.
- Displays Valorant maps and tactical strategies.
- Allows users to create and edit strategies.
- Communicates with the backend

**Technologies:** HTML, CSS and JavaScript.

### Backend

- Responsible for the application's business logic.
- Manages maps, agents and strategies.
- Processes requests from the frontend.
- Communicates with the database.

**Technology:** Java.

## 3. Database

The database will store information such as:

- Maps
- Agents
- Strategies
- Strategy configurations

**Database:** To be defined.

## 4. Project Structure

```text
Valorant_planner/
│
├── backend/
│   └── src/
│       └── main/
│           └── java/
│
├── frontend/
│
├── docs/
│   ├── requirements.md
│   └── architecture.md
│
├── .gitignore
└── README.md
```

## 5. Architecture Evolution

The architecture may evolve as new requirements and features are introduced.

Initial development will prioritize simplicity, maintainability and a clear separation of responsibilities.