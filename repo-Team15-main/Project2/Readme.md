# Project 2 — Election Processing System (IR, OPL & MPO)

Phase 2 of the Team 15 election processing system. Extends Project 1 with support for **Many Party Open (MPO)** elections and reads party/seat metadata directly from the ballot file header.

## Supported Election Types

| Type | Description |
|---|---|
| **IR** | Instant Runoff — ranked-choice ballots; candidates are eliminated in rounds until one holds a majority |
| **OPL** | Open Party List — voters choose a party; seats are allocated proportionally |
| **MPO** | Many Party Open — voters rank individual candidates; multiple seats are filled by top vote-getters |

## What Changed from Project 1

- **MPO election support** added (`MPOVoting`, `MPOBallot`, `MPOCandidate`).
- **Removed the party-count prompt** — the number of parties and seats is now read directly from the CSV header, streamlining the user workflow.

## Prerequisites

- Java 11 or later
- [Gradle](https://gradle.org/) (or use the included `gradlew` wrapper)
- Eclipse IDE (optional)

## Building and Running

### Command Line (Gradle wrapper)

```bash
# Run the application
./gradlew run

# Run all tests
./gradlew test

# Build (tests + assemble JAR)
./gradlew build
```

### Eclipse IDE

1. Import as an existing Gradle project.
2. Run → Java Application to start.
3. Run the test suite via Gradle → test.

## Usage

On launch the program prompts for one input:

1. **Ballot CSV file** — path relative to the project root (e.g., `testing/MPOTest1.csv`).

The election type, party count, and seat count are all parsed from the CSV header automatically.

## Project Structure

```
Project2/
├── src/
│   ├── main/java/           # Application source
│   │   ├── main.java        # Entry point
│   │   ├── Election.java    # Abstract election base class
│   │   ├── IRVoting.java    # IR election logic
│   │   ├── OPLVoting.java   # OPL election logic
│   │   ├── MPOVoting.java   # MPO election logic
│   │   ├── Audit.java       # Audit log writer
│   │   ├── Ballot.java / IRBallot.java / OPLBallot.java / MPOBallot.java
│   │   ├── Candidate.java / IRCandidate.java / OPLCandidate.java / MPOCandidate.java
│   │   └── Party.java / OPLParty.java
│   └── test/java/           # JUnit 5 test cases
├── testing/                 # Sample CSV ballot files
└── documentation/           # Pre-generated Javadoc (open index.html)
```

## Test Data

Sample ballot files are in `testing/`. Tests reference these by relative path; move them and you must update the corresponding paths in the test source files.

```
testing/
├── OPLTesting.csv
├── OPLTest2.csv
├── OPLTesting3.csv
├── IR_10_test.csv
├── IR_100k_test.csv
├── IR_multi_round_input.csv
├── IR_multi_tie.csv
├── IR_redistribution_input.csv
├── MPOTest1.csv
├── MPOTest2.csv
├── MPOTest3.csv
├── MPOTest_single_winner.csv
├── MPOTest_single_winner_tie.csv
└── MPOTest_tie_zero_vote_winner.csv
```

## Audit Logs

An audit log is written to the `/Project2` directory after each run.

**Filename format:** `{ElectionType}-{YYYY-MM-DD}-{HH-mm}.txt`

**Example:** `MPO-2022-10-10-10-30.txt` for an MPO run at 10:30 AM on 2022-10-10.

## Documentation

Pre-generated Javadoc is in `documentation/`. Open `documentation/index.html` in any browser to browse the full API reference.
