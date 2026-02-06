package oOOO0O0O.oO0oOoO0;

import oOOO0O0O.oO0oo00O.C8569OooOOOo;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOoO0.Oooo  reason: case insensitive filesystem */
public abstract class C8376Oooo {
    /* access modifiers changed from: private */
    @NotNull
    public static final C8569OooOOOo CLOSED_EMPTY = new C8569OooOOOo("CLOSED_EMPTY");
    /* access modifiers changed from: private */
    @NotNull
    public static final C8569OooOOOo DISPOSED_TASK = new C8569OooOOOo("REMOVED_TASK");
    private static final long MAX_DELAY_NS = 4611686018427387903L;
    private static final long MAX_MS = 9223372036854L;
    private static final long MS_TO_NS = 1000000;
    private static final int SCHEDULE_COMPLETED = 1;
    private static final int SCHEDULE_DISPOSED = 2;
    private static final int SCHEDULE_OK = 0;

    public static final long eyd3OXAZgV(long j) {
        if (j <= 0) {
            return 0;
        }
        if (j >= MAX_MS) {
            return Long.MAX_VALUE;
        }
        return 1000000 * j;
    }
}
