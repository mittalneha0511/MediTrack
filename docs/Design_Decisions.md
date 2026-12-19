# Design decisions

Main handles prompts. Clinic wires two directories into AppointmentService through constructor injection. A directory owns its records and exposes Searchable. Doctor and Patient extend Person and override details(), so the same search and display code handles both. Java reserves interface, so interfaces holds the contracts.

DataStore<T> uses a LinkedHashMap for ID lookup and stable iteration. Each store owns an IdGenerator. Failed registrations can leave gaps. Search scans records using streams. Schedule sorting takes O(n log n). Booking scans O(n) visits, which suits a small teaching dataset.

Visits use clinic-local time and 30-minute intervals with an exclusive end. Both participants must be free. Cancellation releases a slot. Completion creates exactly one Bill. Both states are final. The console allows historical entry and simulated completion without checking the system clock.

Payable separates settlement from receipt display. Bill uses BigDecimal in INR with two decimal places. Payment settles the full amount once. Zero fees start settled. BillSummary is an immutable record with immutable components.

Object streams preserve references and ID sequences together. Saving writes a temporary file before replacement. CSV is a one-way report using IDs to omit names and phones. The snapshot is build-dependent. There is no authentication, encryption, concurrent access control or clinical audit trail. Use synthetic records only.
