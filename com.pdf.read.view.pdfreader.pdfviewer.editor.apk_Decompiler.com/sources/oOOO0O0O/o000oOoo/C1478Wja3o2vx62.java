package oOOO0O0O.o000OoOo;

import java.util.concurrent.Executor;
import oOOO0O0O.OooOO0o.R7N8DF4OVS;
import oOOO0O0O.o000Oo00.cWbN6pumKk;

/* renamed from: oOOO0O0O.o000OoOo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C1478Wja3o2vx62 {
    private final C1470OooO0OO mCallback;
    private final Executor mExecutor;

    public C1478Wja3o2vx62(cWbN6pumKk cwbn6pumkk, C1472OooO0o oooO0o) {
        this.mCallback = cwbn6pumkk;
        this.mExecutor = oooO0o;
    }

    public final void HISPj7KHQ7(C1477SJowARcXwM sJowARcXwM) {
        int i = sJowARcXwM.Wja3o2vx62;
        if (i == 0) {
            this.mExecutor.execute(new R7N8DF4OVS(2, (Object) this.mCallback, (Object) sJowARcXwM.HISPj7KHQ7));
            return;
        }
        this.mExecutor.execute(new C1467HISPj7KHQ7(this.mCallback, i, 0));
    }
}
