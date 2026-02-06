package kotlinx.coroutines.scheduling;

import kotlin.enums.HISPj7KHQ7;
import oOOO0O0O.oO0oO0o0.C8242HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public enum CoroutineScheduler$WorkerState {
    CPU_ACQUIRED,
    BLOCKING,
    PARKING,
    DORMANT,
    TERMINATED;

    static {
        CoroutineScheduler$WorkerState[] $values;
        $ENTRIES = HISPj7KHQ7.HISPj7KHQ7($values);
    }

    @NotNull
    public static C8242HISPj7KHQ7 getEntries() {
        return $ENTRIES;
    }
}
