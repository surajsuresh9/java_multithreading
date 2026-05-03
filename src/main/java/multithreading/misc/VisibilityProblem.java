package multithreading.misc;

public class VisibilityProblem {}


/*
        ------------------------------------------------------------------------
        |   Core-1  |   Core-2  |   Core-3  |   Core-4  |   Core-5  |   Core-6  |
        ------------------------------------------------------------------------
        | Register  | Register  | Register  | Register  | Register  | Register  |
        ------------------------------------------------------------------------
        |    L1     |    L1     |    L1     |    L1     |    L1     |    L1     |
        ------------------------------------------------------------------------
        |           L2          |           L2          |           L2          |
        ------------------------------------------------------------------------
        |               L3                  |               L3                  |
        ------------------------------------------------------------------------
        |                                 RAM                                   |
        ------------------------------------------------------------------------

        Consider a CPU architecture as shown above (multi-core CPU)

        - Each core has its own registers and L1 cache
        - L2/L3 caches may be shared depending on architecture
        - Main memory (RAM) is shared across all cores

        - Threads may cache shared variables in CPU caches (not just registers),
          so updates made by one thread may not be immediately visible to others

        - This can lead to visibility issues (stale reads)

        - Declaring a variable as 'volatile':
            * Ensures visibility (a write by one thread is visible to others)
            * Establishes a happens-before relationship (prevents reordering)

        - Internally, this is achieved via memory barriers and cache coherence
          protocols (not by bypassing caches or forcing storage only in RAM)

        - Note:
            * volatile does NOT guarantee atomicity (e.g., i++ is unsafe)
            * For compound operations, use synchronized or locks
*/