[README.md](https://github.com/user-attachments/files/35990534/README.md)
# SkyRailers: District Administration

A text-based management simulation written in Java. You are the newly appointed **Deputy Commissioner (DC)** of a struggling district in Pakistan. Build schools, hospitals and tourist sites, win over the public, and keep the budget above zero. If the money runs out, you are transferred to OSD and it is game over.

---

## Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Getting Started](#getting-started)
- [How to Play](#how-to-play)
- [Game Mechanics](#game-mechanics)
- [Random Events](#random-events)
- [Project Structure](#project-structure)
- [OOP Concepts Used](#oop-concepts-used)
- [Possible Improvements](#possible-improvements)
- [Contributors](#contributors)

---

## Overview

You start with a district of **1,200,000 people** and a budget of **Rs. 5,000,000**. Each month you can take any number of actions (build, hold a public hearing, raise taxes) and then end the month to see income, expenses and random events play out. The game continues until you run out of money or choose to resign.

The goal is to survive as many months as possible while keeping the district's education, healthcare and public approval in good shape.

## Features

- Turn-based, month-by-month gameplay in the console
- Five buildable projects: schools, universities, hospitals, tourist sites and parks
- Dynamic monthly income and expense reports
- Public Relations (PR) score that affects tax income
- Random events such as floods, dengue outbreaks, grants and scandals
- A cabinet of district officials who comment on events
- Input validation, so invalid menu input does not crash the game
- Final statistics screen showing how many months you lasted

## Getting Started

### Requirements

- Java Development Kit (JDK) 8 or higher

### Run the game

```bash
# 1. Clone the repository
git clone https://github.com/<your-username>/SkyRailers.git
cd SkyRailers

# 2. Compile
javac DistrictAdministration.java

# 3. Run
java DistrictAdministration
```

> Replace `<your-username>` with your GitHub username.

## How to Play

Enter your name when prompted (leave it blank to be called "Sahab"). Each month you will see this menu:

| Option | Action | Cost |
|:------:|--------|------|
| 1 | Build a School | Rs. 150,000 |
| 2 | Build a University | Rs. 1,500,000 |
| 3 | Build a Hospital | Rs. 1,500,000 |
| 4 | Build a Tourist Site | Rs. 200,000 |
| 5 | Build a Park | Rs. 100,000 |
| 6 | Hold a Khuli Kutchery (open public hearing) | Rs. 50,000 |
| 7 | Raise Taxes | Free (PR penalty) |
| 8 | Show District Stats | none |
| 9 | Show Cabinet Members | none |
| 10 | End Month | none |
| 0 | Resign (Quit) | none |

You can take as many actions as your budget allows before choosing **End Month**.

## Game Mechanics

### Budget
Spending reduces the budget and earning increases it. If it drops to zero or below, the game ends.

### Public Relations (0 to 10)
Your approval rating. It rises when you build things and hold public hearings, and falls when you raise taxes or when problems go unsolved. Higher PR means higher monthly tax income.

| Action | PR change |
|--------|-----------|
| Build a School | +0.3 |
| Build a University | +0.8 |
| Build a Hospital | +0.8 |
| Build a Park | +0.2 |
| Khuli Kutchery | +0.5 to +1.0 (random) |
| Raise Taxes | -1.5 |

### Monthly Income
- **Tax income:** Rs. 300,000 + (PR x Rs. 20,000)
- **Tourism income:** Rs. 30,000 per tourist site

### Monthly Expenses
- **Salaries:** start at Rs. 250,000 and grow 3% every month
- **Schools:** Rs. 10,000 each
- **Universities:** Rs. 50,000 each
- **Hospitals:** Rs. 40,000 each
- **Tourist sites:** Rs. 10,000 each
- **Parks:** Rs. 5,000 each
- **Government institutions:** Rs. 20,000 each

### Education
- Schools add 500 seats and +5% education rate; universities add 2,000 seats and +10%.
- Education rate is capped at 100%.
- If the education rate falls below 50%, PR drops slightly each month.

### Healthcare
- Citizen well-being runs from 0 to 100. Each new hospital adds +8.
- If there are too few hospitals for the population, well-being drops by 2 every month.
- If well-being falls below 40, PR drops slightly each month.

### Population
Grows by 2,000 to 5,000 people every month.

## Random Events

Each month there is a 40% chance that something happens:

| Event | Effect |
|-------|--------|
| Monsoon flooding | -Rs. 300,000 and lower well-being |
| Dengue outbreak | With 5 or more hospitals you handle it and gain PR; otherwise you lose Rs. 200,000, well-being and PR |
| Provincial grant | +Rs. 500,000 |
| Teachers' protest | No effect if education rate is above 70%; otherwise PR -1 |
| Cricket match | Extra income, more with more tourist sites |
| Corruption scandal | -Rs. 250,000 and PR -1.5 |

## Project Structure

```
SkyRailers/
├── DistrictAdministration.java   # All game code
└── README.md
```

`DistrictAdministration.java` contains the following classes:

| Class | Responsibility |
|-------|----------------|
| `DistrictDemographics` | Budget, population, public relations and the cabinet |
| `Education` | Schools, universities, seats and education rate |
| `Healthcare` | Hospitals and citizen well-being |
| `Infrastructure` | Parks, tourist sites and other public buildings |
| `DistrictAdministration` | Main class: game loop, menu, monthly report and random events |

## OOP Concepts Used

- **Encapsulation:** private fields with getters, setters and validation (for example, PR is clamped between 0 and 10).
- **Classes and objects:** each part of the district is modelled as its own class.
- **Composition:** the building methods take a `DistrictDemographics` object so they can charge the shared budget.
- **Constructors:** used to initialise the starting state of Education, Healthcare and Infrastructure.
- **Control flow:** loops and `switch` drive the menu and monthly cycle.

## Possible Improvements

- Save and load game progress
- A win condition or scoring system
- More events and cabinet interactions
- Difficulty levels
- Splitting classes into separate files or packages
- A graphical interface (JavaFX or Swing)

## Contributors

- Add your team members' names and GitHub profiles here

---

*Made with Java. Thanks for playing, and good luck, DC Sahab!*
