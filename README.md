# 2D Grid-Based Arcade & Spatial Movement Engine

A robust, tutorial-free 2D grid matrix arcade simulation engineered in raw Java. Built entirely from scratch to demonstrate advanced state architecture, decoupled data processing layers, dynamic conditional inputs, and random algorithmic distribution.

## 🛠️ Advanced Architectural Features

*   **Multi-Loop Lifecycle Architecture:** Implements a dual-nested execution system. A master loop controls the application's overall persistence and game state resets, while an inner engine loop governs real-time player movement ticks.
*   **Decoupled Multi-Layer Matrix Design:** Separates the **Presentation Layer** (a $5 \times 5$ visual character array) completely from the hidden **Data Layer** (a $5 \times 5$ boolean grid that dynamically maps active structural threats).
*   **Algorithmic Threat Distribution (Mystery Mode):** Utilizes a dynamic range formula built on top of `Math.random()` to automatically scale spatial hazards between 1 and 23 active nodes, strictly validating positioning tags to prevent overlapping or invalid spawn overrides.
*   **Interactive State Restoration:** Integrates standard console scanners to catch terminal inputs, evaluate game-over boundaries, manage replay operations, and cleanly clear index allocations without performance degradation.

## 🧠 Strategic Development Insights

By shifting from basic conditional tracking to a dual-layered matrix model, this project demonstrates an understanding of scalable data architecture. Managing nested loops to allow endless play sessions—even after game-over conditions are met—shows how to manipulate application thread control flags cleanly without causing runtime memory overhead or buffer leaks.