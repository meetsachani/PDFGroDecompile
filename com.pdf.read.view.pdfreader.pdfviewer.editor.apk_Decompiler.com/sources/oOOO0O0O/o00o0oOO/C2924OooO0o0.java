package oOOO0O0O.o00o0oOO;

import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.Preference;
import oOOO0O0O.o00o0oO.C2890BsUTWEAMAI;

/* renamed from: oOOO0O0O.o00o0oOO.OooO0o0  reason: case insensitive filesystem */
public final class C2924OooO0o0 {
    private static final String KEY_LAST_FORCE_STOP_MS = "last_force_stop_ms";
    private final WorkDatabase mWorkDatabase;

    public C2924OooO0o0(WorkDatabase workDatabase) {
        this.mWorkDatabase = workDatabase;
    }

    public final void DxDJysLV5r() {
        ((C2890BsUTWEAMAI) this.mWorkDatabase.OooOo()).Wja3o2vx62(new Preference("reschedule_needed", 0L));
    }

    public final long HISPj7KHQ7() {
        Long HISPj7KHQ7 = ((C2890BsUTWEAMAI) this.mWorkDatabase.OooOo()).HISPj7KHQ7(KEY_LAST_FORCE_STOP_MS);
        if (HISPj7KHQ7 != null) {
            return HISPj7KHQ7.longValue();
        }
        return 0;
    }

    public final boolean Wja3o2vx62() {
        Long HISPj7KHQ7 = ((C2890BsUTWEAMAI) this.mWorkDatabase.OooOo()).HISPj7KHQ7("reschedule_needed");
        return HISPj7KHQ7 != null && HISPj7KHQ7.longValue() == 1;
    }

    public final void eyd3OXAZgV(long j) {
        ((C2890BsUTWEAMAI) this.mWorkDatabase.OooOo()).Wja3o2vx62(new Preference(KEY_LAST_FORCE_STOP_MS, Long.valueOf(j)));
    }
}
