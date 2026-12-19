# PanamaMatrix — Week 1 Results

## Environment
- Machine:
- Chip / architecture:
- OS version:
- JDK version:
- Maven version:

## Off-heap allocation tests

| Requested allocation | Allocation succeeded? | Pages touched? | Elapsed time | Notes |
|---|---|---|---|---|
| 1 KiB | | | | |
| 1 MiB | | | | |
| 100 MiB | | | | |
| 1 GiB | | | | |
| 2 GiB | | | | |

Do not attempt large allocations if the machine is under memory pressure.

## Monte Carlo baseline
- Option: European call
- S = 100
- K = 105
- r = 0.05
- volatility = 0.20
- T = 1 year
- Simulations:
- Random seed:

| Run | Estimated price | Execution time |
|---|---:|---:|
| 1 | | |
| 2 | | |
| 3 | | |
| 4 | | |
| 5 | | |

- Average execution time:
- Throughput:
- Observations:

## Week 1 acceptance checklist
- [ ] Off-heap allocation works.
- [ ] Float values can be written and read.
- [ ] Invalid indexes are rejected.
- [ ] Arena closes and releases its allocations.
- [ ] Monte Carlo estimator runs and is reproducible for a fixed seed.
- [ ] Actual performance results recorded.
