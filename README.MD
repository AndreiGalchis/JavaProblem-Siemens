# Java Train Ticketing System

## Overview
This is a pure Java application that demonstrates OOP principles. It is built to manage train routes, prevent overbooking and handle notifications.

## Key technical decisions
* **1-Stop changeover algorithm:** Rather than implementing a graph traversal (like Dijkstra), I implemented an iterative algorithm that finds 1-stop changeover routes. It verifies that the departure time of the second leg occurs chronologically after the arrival of the first leg using the Java `LocalTime` API.
* **Date/time handling:** Utilized `java.time.LocalTime` for scheduling rather than simple Strings.
* **Architecture:** I separated concerns into specific entity models (`Station`, `Train`, `Route`, `Booking`) which are managed by a central `TicketingSystem` controller.

## Features
* Search for direct routes and 1-stop changeovers.
* Book tickets with automatic capacity checking to prevent overbooking.
* Administrator tools to mark a train as delayed.
* Automatic mock email notifications to users if their specific booked train gets delayed.
* Multi-leg support within the `Booking` entity to handle changeovers in future UI iterations.

## How to run
Compile all files and run the `Main.java` class.

**Demo tip:** Try searching for a route from Cluj to Bucuresti. You will see the system return both a Direct Train AND a 1-stop changeover option via Brasov.