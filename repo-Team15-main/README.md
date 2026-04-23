# Election Processing System — Team 15

A Java-based election tabulation system developed for **CSCI 5801** at the University of Minnesota. The system processes ballot CSV files and determines winners for multiple voting methods.

## Team

| Name | GitHub Username |
|---|---|
| Yanting Chi | chi00068 |
| Sheikh Mostofa Amir Foisol | foiso001 |
| Eric Liu | liu00853 |

## Repository Structure

```
repo-Team15/
├── Project1/       # Phase 1 — IR and OPL voting
├── Project2/       # Phase 2 — IR, OPL, and MPO voting
├── SRS/            # Software Requirements Specification
└── SDD/            # Software Design Document (with class, activity, and sequence diagrams)
```

## Projects

### Project 1
Implements **Instant Runoff (IR)** and **Open Party List (OPL)** election processing with a full Gradle build, JUnit 5 test suite, and auto-generated audit logs.

### Project 2
Extends Project 1 with support for **Many Party Open (MPO)** elections. Reads party and seat counts directly from the ballot file header, removing the manual party-count prompt.

## Documentation

Javadoc HTML documentation is pre-generated inside each project's `documentation/` folder. Open `documentation/index.html` in a browser to browse the API.

Design artifacts are in `SDD/`:
- `SDD_Team15.pdf` — Software Design Document
- `ClassDiagram_Team15.pdf`
- `ActivityDiagram_Team15.pdf`
- `SequenceDiagram_Team15.pdf`
