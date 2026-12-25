# Test scenarios (Assignment 2, Step 10)

| Scenario | Expected result | Verification |
|---|---|---|
| Create patient and doctor | Unique IDs across both subclasses | `Person.idGenerator` is shared and increments for every object |
| Invalid name, age or salary | Safe default or unchanged existing value | Constructors use `Unknown` / `0` / `Not assigned`; setters reject invalid input |
| Charge 2000 to balance 5000 | Balance becomes 7000 | `Patient.addCharge(2000)` returns true |
| Pay 3000 from balance 7000 | Balance becomes 4000 | `Patient.payBill(3000)` returns true |
| Pay 5000 from balance 4000 | Rejected; balance unchanged | `payBill` returns false |
| Zero, negative or nonfinite amount | Rejected; balance unchanged | Both billing methods validate amount |
| Update doctor specialization | Appointment displays updated value | Appointment retains the same Doctor reference |
| Display department / appointment | Correct linked objects and owned details | Menu options 3 and 4 |
| Unknown ID / invalid menu input | Error message; menu continues | Menu input validation and ID lookup |
| Select Exit | Application terminates normally | Menu option 0 |

## Quick automated checks
Compile all source files with `javac -d out src/*.java`. Then run the application and try menu options 1–8 and 0. The project intentionally uses no external libraries or test framework.
