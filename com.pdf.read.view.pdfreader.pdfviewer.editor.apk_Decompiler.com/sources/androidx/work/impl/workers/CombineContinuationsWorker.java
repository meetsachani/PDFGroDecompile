package androidx.work.impl.workers;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import oOOO0O0O.o00o0Oo0.C2826OooO0Oo;
import oOOO0O0O.o00o0Oo0.C2828OooO0o0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class CombineContinuationsWorker extends Worker {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CombineContinuationsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(workerParameters, "workerParams");
    }

    public final C2828OooO0o0 doWork() {
        return new C2826OooO0Oo(getInputData());
    }
}
