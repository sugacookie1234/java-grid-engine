# 2D Grid-Based Spatial Movement Engine

A lightweight, tutorial-free 2D grid matrix simulation engineered in raw Java. Built entirely from scratch to demonstrate low-level state tracking, programmatic boundary gating, and system logic separation without relying on visual game viewports.

## 🛠️ Core Engineering Features

*   **Discrete Matrix State Tracking:** Uses a primitive coordinate tracking architecture (`playerRow`, `playerCol`) mapped dynamically to a data-driven 2D character array matrix.
*   **Bulletproof Boundary Gates:** Implements strict conditional if-statement filters before updating positional values to prevent runtime index memory crashes (`ArrayIndexOutOfBoundsException`).
*   **Infinite Execution Loop:** Utilises a highly optimised continuous loop process to intercept keyboard inputs (`W, A, S, D, Q`), update coordinate states, and trigger real-time screen re-rendering.

## 🧠 What I Learned & AI Co-Piloting

During development, I leveraged AI tools as structural assistants to optimise logic paths. A key engineering challenge occurred when tracking loop operations—navigating the threshold between standard evaluation gates (`if`) and continuous loop blocks (`while`). Managing this boundary helped refine my understanding of sequential thread execution and computer logic limits.
