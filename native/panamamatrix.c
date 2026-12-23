#include <stddef.h>
double pm_sum(const double *values, size_t count) {
    if (values == NULL) return 0.0;
    double total = 0.0;
    for (size_t i = 0; i < count; i++) total += values[i];
    return total;
}
