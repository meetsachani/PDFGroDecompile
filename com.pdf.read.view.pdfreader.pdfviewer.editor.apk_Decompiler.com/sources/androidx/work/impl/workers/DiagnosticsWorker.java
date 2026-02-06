package androidx.work.impl.workers;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o00o0Oo.OooOOO0;
import oOOO0O0O.o00o0Oo0.C2828OooO0o0;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0oO.C2893OooO;
import oOOO0O0O.o00o0oO.C2894OooO00o;
import oOOO0O0O.o00o0oO.C2898OooO0o;
import oOOO0O0O.o00o0oO.C2901OooO0oo;
import oOOO0O0O.o00o0oO.C2908cWbN6pumKk;
import oOOO0O0O.o00o0oo.C2949Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class DiagnosticsWorker extends Worker {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(workerParameters, "parameters");
    }

    public final C2828OooO0o0 doWork() {
        WorkDatabase o00Ooo = OooOOO0.Ooooooo(getApplicationContext()).o00Ooo();
        C8255OooO0o0.OooOO0o(o00Ooo, "workManager.workDatabase");
        C2898OooO0o OooOoo0 = o00Ooo.OooOoo0();
        C2894OooO00o OooOoO = o00Ooo.OooOoO();
        C2893OooO OooOoo = o00Ooo.OooOoo();
        C2908cWbN6pumKk OooOoO0 = o00Ooo.OooOoO0();
        C2901OooO0oo oooO0oo = (C2901OooO0oo) OooOoo0;
        ArrayList BsUTWEAMAI = oooO0oo.BsUTWEAMAI(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1));
        ArrayList R7N8DF4OVS = oooO0oo.R7N8DF4OVS();
        ArrayList Wja3o2vx62 = oooO0oo.Wja3o2vx62();
        if (!BsUTWEAMAI.isEmpty()) {
            C2830OooO0oo.BsUTWEAMAI().R7N8DF4OVS(C2949Wja3o2vx62.TAG, "Recently completed work:\n\n");
            C2830OooO0oo.BsUTWEAMAI().R7N8DF4OVS(C2949Wja3o2vx62.TAG, C2949Wja3o2vx62.Wja3o2vx62(OooOoO, OooOoo, OooOoO0, BsUTWEAMAI));
        }
        if (!R7N8DF4OVS.isEmpty()) {
            C2830OooO0oo.BsUTWEAMAI().R7N8DF4OVS(C2949Wja3o2vx62.TAG, "Running work:\n\n");
            C2830OooO0oo.BsUTWEAMAI().R7N8DF4OVS(C2949Wja3o2vx62.TAG, C2949Wja3o2vx62.Wja3o2vx62(OooOoO, OooOoo, OooOoO0, R7N8DF4OVS));
        }
        if (!Wja3o2vx62.isEmpty()) {
            C2830OooO0oo.BsUTWEAMAI().R7N8DF4OVS(C2949Wja3o2vx62.TAG, "Enqueued work:\n\n");
            C2830OooO0oo.BsUTWEAMAI().R7N8DF4OVS(C2949Wja3o2vx62.TAG, C2949Wja3o2vx62.Wja3o2vx62(OooOoO, OooOoo, OooOoO0, Wja3o2vx62));
        }
        return C2828OooO0o0.HISPj7KHQ7();
    }
}
