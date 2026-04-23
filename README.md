<div align="center">

<img src="https://readme-typing-svg.demolab.com?font=Fira+Code&size=30&pause=1000&color=00C9FF&center=true&vCenter=true&width=600&lines=Campus+Event+Management+System;Built+with+Java+%26+OOP+Principles;Console+App+%7C+Richfield+2025" alt="Typing SVG" />

<br/>

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![OOP](https://img.shields.io/badge/Paradigm-OOP-blueviolet?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Complete-brightgreen?style=for-the-badge)
![Platform](https://img.shields.io/badge/Platform-Console-lightgrey?style=for-the-badge)

<br/>

> 🎓 A Java console application built as part of my **Object-Oriented Programming** module at **Richfield**.  
> This project demonstrates core OOP concepts through a real-world campus event booking system.

</div>

---

## 🧠 OOP Concepts Demonstrated

| Concept | Where It's Used |
|---|---|
| 🏛️ **Classes & Objects** | `Event`, `User`, `StaffUser`, `StudentUser` |
| 🧬 **Inheritance** | `StaffUser` and `StudentUser` both extend `User` |
| 🔒 **Encapsulation** | All fields are `private` with getters and setters |
| 🎭 **Abstraction** | `User` is an abstract base class |
| 📦 **Modularity** | Logic split across `model`, `service`, and `util` packages |
| ⚠️ **Exception Handling** | `try-catch` blocks for invalid input throughout |
| 🧵 **Threads** | Background thread promotes waitlisted students automatically |
| 💾 **File I/O** | Events persist to `.txt` file between sessions |
| 📋 **ArrayLists** | Used to manage events, registered students, and waitlists |

---

## ✨ Features

- 👨‍💼 **Staff** can create, update, cancel, and view events
- 🎓 **Student** can register, cancel, and check their event status
- 📋 **Waitlist system** — when a spot opens, the next student is promoted automatically
- 🔍 **Search** events by name or date
- 🔃 **Sort** events by name or date (bubble sort)
- 💾 **Persistence** — data saves to `data/events-data.txt` and reloads on startup
- ✅ **Input validation** for dates, times, numbers, and empty fields

---

## 🗂️ Project Structure

```
Campus-Event-Management-System/
│
├── src/
│   ├── Main.java                  ← App entry point & menus
│   │
│   ├── model/
│   │   ├── User.java              ← Abstract base class
│   │   ├── StaffUser.java         ← Inherits from User
│   │   ├── StudentUser.java       ← Inherits from User
│   │   └── Event.java             ← Core event model
│   │
│   ├── service/
│   │   ├── EventService.java      ← All event business logic
│   │   └── PersistenceService.java← File save & load
│   │
│   └── util/
│       ├── InputUtil.java         ← Safe Scanner input helpers
│       ├── ValidationUtil.java    ← Input validation methods
│       └── TextCodecUtil.java     ← Encode/decode for file storage
│
├── data/
│   └── events-data.txt            ← Saved event data
│
└── out/                           ← Compiled .class files
```

---

## 🚀 How to Run

**1. Compile**
```bash
javac -d out $(find src -name "*.java")
```

**2. Run**
```bash
java -cp out Main
```

> Make sure you have **Java 17+** installed. Run `java -version` to check.

---

## 🗃️ Demo Data

The project comes with 5 pre-loaded demo events so you can test everything straight away:

| ID | Event | Date | Location | Capacity |
|----|-------|------|----------|----------|
| 1 | Welcome Back Orientation Day | 15/08/2025 | Main Hall Block A | 100 |
| 2 | Java Programming Workshop | 22/08/2025 | Computer Lab 3 | 30 |
| 3 | Career Fair 2025 | 05/09/2025 | Sports Hall | 200 |
| 4 | Math Tutoring Session | 10/09/2025 | Room 204 | 15 |
| 5 | End of Term Braai | 20/11/2025 | Campus Grounds | 80 |

---

## 🧬 Inheritance Diagram

```
         ┌──────────────┐
         │     User     │  ← abstract class
         │  (abstract)  │
         └──────┬───────┘
                │
       ┌────────┴────────┐
       │                 │
┌──────▼──────┐   ┌──────▼──────┐
│  StaffUser  │   │ StudentUser │
│             │   │             │
│ create event│   │  register   │
│ cancel event│   │  for events │
└─────────────┘   └─────────────┘
```

---

## 🔄 Waitlist Promotion Flow

```
Student cancels registration
          │
          ▼
  Spot opens up in event
          │
          ▼
  Background Thread starts  ← 🧵 Thread used here
          │
          ▼
  First student on waitlist
  is moved to registered ✅
          │
          ▼
   Data saved to file 💾
```

---

<div align="center">

Made with ☕ and Java — Richfield 2025

</div>
