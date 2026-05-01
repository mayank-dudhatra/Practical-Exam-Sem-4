
---

#  **Q2.md — FCFS Scheduling (Table Format)**

```md
# Q2. FCFS Scheduling

## Given Data

| Process | Arrival Time (AT) | Burst Time (BT) |
|--------|------------------|-----------------|
| P1     | 0                | 2               |
| P2     | 1                | 2               |
| P3     | 5                | 3               |
| P4     | 6                | 4               |

## Calculations

| Process | AT | BT | Start Time | Completion Time (CT) | Turnaround Time (TAT = CT - AT) | Waiting Time (WT = TAT - BT) |
|--------|----|----|------------|----------------------|----------------------------------|------------------------------|
| P1     | 0  | 2  | 0          | 2                    | 2                                | 0                            |
| P2     | 1  | 2  | 2          | 4                    | 3                                | 1                            |
| P3     | 5  | 3  | 5          | 8                    | 3                                | 0                            |
| P4     | 6  | 4  | 8          | 12                   | 6                                | 2                            |

## Formula
- CT = Completion Time
- TAT = CT - AT
- WT = TAT - BT