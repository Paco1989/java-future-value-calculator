# Acceptance Testing — Future Value Calculator

## Test Environment

- IDE: Eclipse
- Runtime: JavaSE-25
- Application: FutureValueApp
- Exercise: 15-1
- Test method: Manual operational testing

## Test Results

| ID | Test description | Expected result | Actual result | Status |
|---|---|---|---|---|
| TC01 | Class compilation | No errors | As expected | SAT |
| TC02 | Object construction | Object created | As expected | SAT |
| TC03 | Initial calculation | $18,416.57 | As expected | SAT |
| TC04 | Currency formatting | Correct currency | As expected | SAT |
| TC05 | Baseline termination | Normal exit | As expected | SAT |
| TC06 | Console application | Successful launch | As expected | SAT |
| TC07 | Investment input | Parameters accepted | As expected | SAT |
| TC08 | $150 investment | $27,624.85 | As expected | SAT |
| TC09 | $125 investment | $23,020.71 | As expected | SAT |
| TC10 | $100 investment | $18,416.57 | As expected | SAT |
| TC11 | Lowercase y | Continue | As expected | SAT |
| TC12 | Uppercase Y | Continue | As expected | SAT |
| TC13 | Repeated calculations | Independent results | As expected | SAT |
| TC14 | Enter n | Normal termination | As expected | SAT |
| TC15 | LinkedList import | Import resolves | As expected | SAT |
| TC16 | LinkedList compilation | No errors | As expected | SAT |
| TC17 | Calculation accuracy | Correct results | As expected | SAT |
| TC18 | Object storage | Three objects retained | As expected | SAT |
| TC19 | LinkedList execution | Normal termination | As expected | SAT |
| TC20 | History compilation | No errors | As expected | SAT |
| TC21 | Summary heading | ALL CALCULATIONS | As expected | SAT |
| TC22 | List traversal | Three records displayed | As expected | SAT |
| TC23 | Currency formatting | Correct currency | As expected | SAT |
| TC24 | Percentage formatting | 8.0% | As expected | SAT |
| TC25 | Table formatting | Aligned columns | As expected | SAT |
| TC26 | Unsorted history | Insertion order | As expected | SAT |
| TC27 | Summary termination | Normal exit | As expected | SAT |
| TC28 | Comparable interface | Interface implemented | As expected | SAT |
| TC29 | compareTo method | Implemented and documented | As expected | SAT |
| TC30 | Collections import | Import resolves | As expected | SAT |
| TC31 | Final compilation | No errors | As expected | SAT |
| TC32 | Calculation retention | Three objects retained | As expected | SAT |
| TC33 | Sorting | Ascending future value | As expected | SAT |
| TC34 | Textbook benchmark | Matching results | As expected | SAT |
| TC35 | Sorting criteria | Future value, not investment amount | As expected | SAT |
| TC36 | Zero-percent interest | Correct contribution total | As expected | SAT |
| TC37 | Final termination | Normal exit | As expected | SAT |

## Test Summary

- Total tests: 37
- SAT: 37
- UNSAT: 0
- Pass rate: 100%

Results are based on developer-confirmed manual testing.

## Export Acceptance Testing

| ID | Test description | Status |
|---|---|---|
| EXP01 | ZIP archive generated | NOT RUN |
| EXP02 | Required source files included | NOT RUN |
| EXP03 | Eclipse configuration included | NOT RUN |
| EXP04 | Documentation included | NOT RUN |
| EXP05 | Independent workspace import | NOT RUN |
| EXP06 | Successful compilation | NOT RUN |
| EXP07 | Textbook benchmark reproduced | NOT RUN |
| EXP08 | Normal application termination | NOT RUN |

## Functional Readiness

SAT — All functional requirements have been satisfied.

Final submission readiness remains pending independent archive verification.