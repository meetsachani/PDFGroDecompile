package androidx.compose.runtime.snapshots;

import oOOO0O0O.o000000.SJowARcXwM;

public final class SnapshotApplyConflictException extends Exception {
    public static final int $stable = 8;
    private final SJowARcXwM snapshot;

    public SnapshotApplyConflictException(SJowARcXwM sJowARcXwM) {
        this.snapshot = sJowARcXwM;
    }

    public final SJowARcXwM getSnapshot() {
        return this.snapshot;
    }
}
