package oOOO0O0O.o00O00oO;

import android.os.Handler;
import java.util.concurrent.Executor;
import oOOO0O0O.o00O00O.OooO0O0;
import oOOO0O0O.o00O00O.OooOo00;

/* renamed from: oOOO0O0O.o00O00oO.Oooo0OO  reason: case insensitive filesystem */
public final /* synthetic */ class C2045Oooo0OO implements Executor {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C2045Oooo0OO(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final void execute(Runnable runnable) {
        switch (this.o0000OO0) {
            case 0:
                ((Handler) this.o0000OO).post(runnable);
                return;
            default:
                ((OooOo00) ((OooO0O0) this.o0000OO)).SJowARcXwM(runnable);
                return;
        }
    }
}
