# Student Management System (Java Swing GUI)

A desktop graphical user interface (GUI) application developed in Java Swing for university coursework to manage student registrations, course enrollments, and academic grades.

## Overview

This project implements a multi-tabbed desktop interface using Java Swing components. It organizes administrative workflows across tab panes while dynamically synchronizing student records and dropdown menus across views in real time.

## Key Features

- **Multi-Tabbed Interface:** Uses \JTabbedPane\ to cleanly separate student management, course enrollment, and grading workflows.
- **Dynamic State Synchronization:** Centralized \efreshData()\ helper updates text roster areas and dropdown selectors simultaneously.
- **Input Validation:** Protects against duplicate IDs, non-numeric values, and empty text inputs with \JOptionPane\ alerts.
- **Thread Safety:** Launches the graphical interface on the Swing Event Dispatch Thread via \SwingUtilities.invokeLater\.

## How to Run

1. Open a terminal in the project directory.
2. Compile the application:
   \\\ash
   javac StudentManagementSystem.java
   \\\
3. Run the application:
   \\\ash
   java StudentManagementSystem
   \\\
