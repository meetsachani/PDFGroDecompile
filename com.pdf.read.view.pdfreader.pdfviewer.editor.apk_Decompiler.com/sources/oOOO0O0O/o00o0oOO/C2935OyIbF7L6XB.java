package oOOO0O0O.o00o0oOO;

import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.Preference;
import com.facebook.OooO0O0;
import oOOO0O0O.o00o0oO.C2890BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00o0oOO.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C2935OyIbF7L6XB {
    private final WorkDatabase workDatabase;

    public C2935OyIbF7L6XB(WorkDatabase workDatabase2) {
        C8255OooO0o0.OooOOO0(workDatabase2, "workDatabase");
        this.workDatabase = workDatabase2;
    }

    public static Integer HISPj7KHQ7(C2935OyIbF7L6XB oyIbF7L6XB, int i) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "this$0");
        int OooO00o = C8275HISPj7KHQ7.OooO00o(oyIbF7L6XB.workDatabase, "next_job_scheduler_id");
        if (OooO00o < 0 || OooO00o > i) {
            ((C2890BsUTWEAMAI) oyIbF7L6XB.workDatabase.OooOo()).Wja3o2vx62(new Preference("next_job_scheduler_id", Long.valueOf((long) 1)));
            OooO00o = 0;
        }
        return Integer.valueOf(OooO00o);
    }

    public static Integer Wja3o2vx62(C2935OyIbF7L6XB oyIbF7L6XB) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "this$0");
        return Integer.valueOf(C8275HISPj7KHQ7.OooO00o(oyIbF7L6XB.workDatabase, "next_alarm_manager_id"));
    }

    public final int DxDJysLV5r(int i) {
        Object OooOo00 = this.workDatabase.OooOo00(new C2937SJowARcXwM(this, i, 0));
        C8255OooO0o0.OooOO0o(OooOo00, "workDatabase.runInTransa…            id\n        })");
        return ((Number) OooOo00).intValue();
    }

    public final int eyd3OXAZgV() {
        Object OooOo00 = this.workDatabase.OooOo00(new OooO0O0(this, 1));
        C8255OooO0o0.OooOO0o(OooOo00, "workDatabase.runInTransa…ANAGER_ID_KEY)\n        })");
        return ((Number) OooOo00).intValue();
    }
}
