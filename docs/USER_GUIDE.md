# User Guide

## Roles and where they live

| Role           | Module              | What they can do |
|----------------|----------------------|-------------------|
| Policy holder  | insurance-portal     | Register, buy a policy, file/track a claim |
| Insurance admin| insurance-portal     | Review policies, approve/reject claims |
| Hospital       | insurance-portal + insurance-service | Register in the portal; manage doctors, appointments, and checkups in insurance-service |
| Doctor         | insurance-service    | View assigned appointments, record checkups/discharge |
| Lab            | insurance-service    | Register, manage patient lab requests |
| Pharmacy       | insurance-service    | Register, manage patient pharmacy (Pharmeasy) requests |
| Ambulance driver | insurance-service  | Register, respond to patient ambulance requests |

## Typical walkthrough

1. **Policy holder** registers and signs in at `insurance-portal`
   (`localhost:8080`), browses available policies, and purchases one.
2. **Hospital** registers via the hospital sign-up flow, then logs into
   `insurance-service` (`localhost:7777`) to manage doctors and appointments.
3. **Patient** books an appointment; the assigned **doctor** records a
   checkup and, if needed, a discharge summary — this triggers a PDF patient
   report (see `PDF_OUTPUT_DIR`).
4. If lab work, medication, or an ambulance is needed, the patient is routed
   through the **lab**, **pharmacy**, or **ambulance** modules respectively.
5. The hospital or policy holder files a **claim** back in `insurance-portal`;
   an **admin** reviews and approves or rejects it.

## Screenshots

See the [screenshots](../screenshots) folder and the README for visuals of
each of these flows (sign-in pages, hospital dashboard, claim flow, etc.).
