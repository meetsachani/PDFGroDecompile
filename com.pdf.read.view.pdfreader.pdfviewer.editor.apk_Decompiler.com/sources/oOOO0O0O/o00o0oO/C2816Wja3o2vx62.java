package oOOO0O0O.o00o0Oo;

import com.facebook.appevents.UserDataStore;
import oOOO0O0O.o00OoOO0.C2476OooOo0;
import oOOO0O0O.o00Ooo0o.C2628Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00o0Oo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C2816Wja3o2vx62 extends C2476OooOo0 {
    public static final C2816Wja3o2vx62 HISPj7KHQ7 = new Object();

    public final void HISPj7KHQ7(C2628Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, UserDataStore.DATE_OF_BIRTH);
        wja3o2vx62.cWbN6pumKk();
        try {
            wja3o2vx62.OooO0Oo("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < " + (System.currentTimeMillis() - OooO.PRUNE_THRESHOLD_MILLIS) + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
            wja3o2vx62.OooOo0O();
        } finally {
            wja3o2vx62.OooOooo();
        }
    }
}
