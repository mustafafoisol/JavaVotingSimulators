# Project 1 — Election Processing System (IR & OPL)

Phase 1 of the Team 15 election processing system. Supports **Instant Runoff (IR)** and **Open Party List (OPL)** voting, built with Java and Gradle.

## Supported Election Types

| Type | Description |
|---|---|
| **IR** | Instant Runoff — ranked-choice ballots; candidates are eliminated in rounds until one holds a majority |
| **OPL** | Open Party List — voters choose a party; seats are allocated proportionally using the largest-remainder method |

## Prerequisites

- Java 11 or later
- [Gradle](https://gradle.org/) (or use the included `gradlew` wrapper — no separate install required)
- Eclipse IDE (optional, for GUI-based runs)

## Building and Running

### Command Line (Gradle wrapper)

```bash
# Run the application (interactive prompts for file and party count)
./gradlew run

# Run all tests
./gradlew test

# Build the project (runs tests, then assembles the JAR)
./gradlew build
```

### Eclipse IDE

1. Import the project as an existing Gradle project.
2. Run → Java Application to start the program.
3. Run → Run Configurations → Gradle → test to execute the test suite.

## Usage

On launch the program prompts for two inputs:

1. **Ballot CSV file** — path relative to the project root (e.g., `testing/OPLTesting.csv`).
2. **Number of parties** — integer count of parties in the election.

The election type is detected automatically from the first line of the CSV file.

## Project Structure

```
Project1/
├── src/
│   ├── main/java/          # Application source
│   │   ├── main.java       # Entry point
│   │   ├── Election.java   # Abstract election base class
│   │   ├── IRVoting.java   # IR election logic
│   │   ├── OPLVoting.java  # OPL election logic
│   │   ├── Audit.java      # Audit log writer
│   │   ├── Ballot.java / IRBallot.java / OPLBallot.java
│   │   ├── Candidate.java / IRCandidate.java / OPLCandidate.java
│   │   └── Party.java / OPLParty.java
│   └── test/java/          # JUnit 5 test cases
├── testing/                # Sample CSV ballot files
└── documentation/          # Pre-generated Javadoc (open index.html)
```

## Test Data

Sample ballot files are located in `testing/`. Tests reference these files by relative path; if you move them, update the corresponding paths inside the test source files.

```
testing/
├── OPLTesting.csv
├── OPLTest2.csv
├── OPLTesting3.csv
├── IR_10_test.csv
├── IR_100k_test.csv
├── IR_multi_round_input.csv
├── IR_multi_tie.csv
└── IR_redistribution_input.csv
```

## Audit Logs

An audit log is generated in the `/Project1` directory after each run.

**Filename format:** `{ElectionType}-{YYYY-MM-DD}-{HH-mm}.txt`

**Example:** `OPL-2022-10-10-10-30.txt` for an OPL run at 10:30 AM on 2022-10-10.

## Documentation

Pre-generated Javadoc is in `documentation/`. Open `documentation/index.html` in any browser to view the full API reference.
