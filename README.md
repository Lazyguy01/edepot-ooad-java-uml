# eDepot OOAD — PlantUML & Java Implementation

Complete Object-Oriented Analysis, Design, and Java implementation for the **eDepot** depot, driver, vehicle, and work-schedule management system.

## Contents
- `uml/` — PlantUML source diagrams (`usecase_diagram.puml`, `class_diagram.puml`, `sequence_diagram.puml`, `state_diagram.puml`, `activity_diagram.puml`, `communication_diagram.puml`), PNG export helper (`generate_pngs.py`), and OOAD design notes (`eDepot_OOAD_Report.md`)
- `java_app/` — Full OOP Java implementation (`EDepotSystem`, `Depot`, `Depot_Manager`, `Driver`, `User`, `Authenticate`, `Vehicle`, `Truck`, `Tanker`, `Work_Schedule`)

## Architecture Highlights
- Role hierarchy: `User` → `Driver` → `Depot_Manager`
- Vehicle specialization: `Vehicle` → `Truck` / `Tanker`
- Schedule creation, vehicle reassignment, and archiving workflows
