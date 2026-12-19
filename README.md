# MediTrack

A single-user clinic console built with Core Java 21. Use fictional data only. Local files contain unencrypted personal information.

This is a submission branch

## Run

After cloning, follow the [build instructions](docs/Setup_Instructions.md) to compile and create MediTrack.jar with JDK 21. If using the ZIP distribution, the JAR is included. Run these commands from the project root.

    java -jar MediTrack.jar
    java -cp MediTrack.jar com.airtribe.meditrack.test.TestRunner

See [setup](docs/Setup_Instructions.md) to compile from source.

## Demo with an empty clinic

1. Choose 1 and enter Asha, ENT and 500 at successive prompts.
2. Choose 2 and enter Ravi and 9876543210. Use 3 or 4 with an empty search to see the assigned IDs.
3. Choose 5 and enter doctor 1, patient 1 and 2030-05-01 10:00. Try another booking at 10:15 to see the conflict warning.
4. Choose 8 and enter visit 1 to complete it. Choose 9 and enter 1 to pay. Use 6 to inspect the schedule.
5. Choose 10 to write appointments.csv. Exit with 0 and restart to see the saved visit. To demonstrate cancellation, book another visit and choose 7 with its ID.

Selected output from the demo

    1 | Asha | ENT | INR 500.00
    1 | 2030-05-01 10:00 | Asha / Ravi | BOOKED
    BillSummary[appointmentId=1, total=500.00, balance=500.00, paid=false]
    BillSummary[appointmentId=1, total=500.00, balance=0.00, paid=true]

## Explore

- [Design decisions](docs/Design_Decisions.md)
- [Class diagram](docs/classes.svg)
- [JVM report](docs/JVM_Report.md)
- [Generated JavaDoc](docs/api/index.html)

