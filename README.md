# Early Work Archive (2016–2022)

A chronological archive of my earliest code — from high-school Java/Greenfoot games through
early-college data-structures and systems coursework. Preserved here as a record of how I learned
to program, warts and all.

> 📦 *Archival import (2026): these are old projects pulled together into one repo. Commit dates are
> backdated to roughly when each era's code was originally written, so the git history reads
> chronologically. Code is preserved largely as-was; I stripped compiled artifacts (`.class`, build
> dirs, IDE metadata) and kept the source.*

This is an **archive, not a showcase** — for polished, standalone projects see my other repositories.
The one early piece I pulled out on its own is [`journal-project-2021`](https://github.com/emmett-hannam/journal-project-2021) (my first website).

---

## 🕹️ 2016–2018 — High-school Java (Greenfoot)

My first programming, in a high-school computer-science class using the
[Greenfoot](https://www.greenfoot.org/) educational Java environment. Game/actor logic only — the
Greenfoot engine and image/sound assets are omitted. (`2016-2018-highschool-greenfoot/`)

| Project | What it is |
|---|---|
| **Quidditch** | Most ambitious one — a Quidditch game with Seekers, Beaters, Chasers, Bludgers, a Snitch, goal hoops (11 classes). |
| **Frogger** | Classic dodge-the-traffic Frogger with cars, fast cars, and lanes. |
| **Magic8Ball** | A Magic 8-Ball fortune teller. |
| **DuckTyping** | Duck/water actor simulation. |
| **Catcode** | Cat-and-mouse animation (Cat, Mouse, Furball). |
| **PlayingCard** | Playing-card / hand-of-cards classes. |
| **Herd** | A farmer-and-sheep herding simulation. |

## ☕ 2019–2020 — Early data structures (Java)

First real data-structures work, learning to build collections and OOP models from scratch.
(`2019-2020-early-java/`)

| Project | What it is |
|---|---|
| **LinkedList** | A generic linked-list implementation with a test class. |
| **ArrayList** | A custom dynamic-array (`MyArrayList`) with tests. |
| **MovieScript** | Parsing/representing a movie script with custom structures. |
| **BigBangTheory** | OOP model of a TV show — Episodes and Ratings loaded from JSON. |
| **ComeOn-Cars** | Early car/make modeling exercise (JSON-backed). |
| **IntellijPractice-FloydWarshall** | Graph algorithms practice, incl. a Floyd–Warshall implementation. |

## 🎓 2022 — College CS (UVA, 2nd year)

Data structures & algorithms (CS 2100 / DSA), computer systems (CS 2130), algorithms (CS 3100),
software engineering (SDE), and an intro reinforcement-learning assignment. (`2022-college-cs/`)

| Project | Lang | What it is |
|---|---|---|
| **CS2100-BlackJack** | Java | A Blackjack game with an AI player, dealer, deck, and move logic. |
| **CS2100-Roomba** | Java | A Roomba vacuum simulator with pathfinding over a tiled room. |
| **CS2100-AdvancedSorts** | Java | Merge/quick/heap/insertion sort implementations + tester. |
| **CS3100-Wiring-Prims** | Java | Minimum-spanning-tree "wiring" via Prim's algorithm (custom min-heap, priority queue). |
| **CS2130-ToyISA-Simulator** | Java/Py | A toy instruction-set-architecture simulator (+ sample assembly programs). |
| **SDE-Apportionment** | Java | Congressional apportionment with the Strategy pattern (Jefferson, Huntington-Hill) + tests. |
| **Trading** | Java | Coordinate/sorting-based trading exercise. |
| **Daycare** | Java | Room/baby-management sim with sorting. |
| **APMA-MonteCarlo** | Java | Monte-Carlo probability simulation (call-cycle / random-variable generators). |
| **IntroRL-Bandits** | Python | Multi-armed bandit & ε-greedy reinforcement-learning assignment. |
| **MovingBoxes** | Java | Box-moving sorting simulation. |

---

### Notes

- Some 2022 projects were group/starter-code assignments; the implementations here are my own work
  on top of provided scaffolds. They're archived for personal history, not as original standalone products.
- A few course-provided data/build files (`Makefile`, small input data, ISA sample programs) are kept
  so the projects make sense in context.
