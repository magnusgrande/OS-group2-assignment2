# OS-group2-assignment2

A CPU Scheduling implementation in Java for an 'Operating Systems with System Programming'-assignment @ NTNU Ålesund.

Please note that while only one member has contributed to the repo, all members participated in reviewing all code and in writing the report, ensuring an even work distribution.

The resulting `results.txt` file has been included in the repository for ease of access.

## Structure

- **`Process`** — data model: PID, arrival, burst, remaining, CT, TAT, WT; `copy()` for scheduler isolation
- **`Scheduler`** — abstract base; shared `printResults()` table formatter (averages guarded against empty input)
- **`FCFSScheduler`** — non-preemptive; arrival-order, input-stable tie-break
- **`SJFScheduler`** — non-preemptive; selects shortest burst from ready queue each time CPU is free; ties broken by arrival then input order
- **`SRTFScheduler`** — preemptive; unit-by-unit simulation; keeps current process on remaining-time tie to avoid unnecessary preemption
- **`Main`** — runs all 3 predefined test cases + optional custom input; mirrors output to `results.txt`

## Usage

1. Clone the repository to your local machine.

2. Build the app and run it from terminal either locally on your machine or inside your IDE.

```bash
mvn package
echo "0" | java -jar target/cpu-scheduler-1.0-SNAPSHOT.jar
```
Note: `echo "0"` pre-answers the prompt to enter custom processes, as this is not needed for the scope of the assignment.


## Contributors

Ida Soldal - @captnsundy

Magnus Grande - @magnusgrande

Maher Maoued - @mahermx

Mona Amundsen - @lordmanbat

Additionally, AI was used to quickly feature-complete the code, so that the group could focus on the OS-relevant parts of the assignment. All code was manually verified by every group member.
