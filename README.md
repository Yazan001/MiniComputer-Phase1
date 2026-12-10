# MiniComputer - Phase 2

## Group Members
- Yazan Najjar
- Saeed Abu Taha

## University
Palestine Polytechnic University (PPU)

## Course
Object-Oriented Programming (OOP)

## Project Description
A Java-based computer system simulator that extends Phase 1 with hardware upgrades and peripheral devices. HDD and SSD inherit from the abstract Storage class and override its read and write methods. Computer uses a Storage reference, so Java selects the installed drive's implementation at runtime. Printer and Keyboard implement Connectable, allowing Computer to manage both in one list.

## Project Components
- Computer, CPU, and RAM
- Storage, HDD, and SSD
- Connectable, Printer, and Keyboard
- Console Application
- [Phase 2 UML Class Diagram](Phase2-UML.png)

## Development Environment
Java - NetBeans IDE

## Console Demonstration
1. Choose 9 and write 2 GB to the default HDD. Choose 12 to read 2 GB.
2. With the computer off, choose 13, enter a drive name and capacity, and select SSD. Repeat the write and read to see the faster simulated times.
3. Choose 16 twice to connect the printer and keyboard. Choose 18 to list them, then 17 to disconnect one.

## Project Status
Phase 2 - Completed
