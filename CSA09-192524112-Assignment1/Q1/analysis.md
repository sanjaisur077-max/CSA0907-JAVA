# Q1 - Analyse the Problem and Identify Objects

**Inputs:** patient details, arrival type, doctor details and slots, requested date/time, emergency flag, payment.

**Outputs:** token, allocated slot or "no slot", next patient, bill, daily summary.

**Classes:** Patient, Doctor, Appointment, TokenGenerator, WaitingQueue, Bill, FeePolicy, ClinicService.

**Rules:** emergency > senior (60+) > appointment > walk-in; lower token first; one patient per doctor slot.
