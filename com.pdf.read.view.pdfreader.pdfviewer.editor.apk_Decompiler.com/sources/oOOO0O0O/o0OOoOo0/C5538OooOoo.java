package oOOO0O0O.o0Ooooo0;

import com.google.common.util.concurrent.Wja3o2vx62;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: oOOO0O0O.o0Ooooo0.OooOoo  reason: case insensitive filesystem */
public final class C5538OooOoo implements Executor {
    public final /* synthetic */ Wja3o2vx62 o0000OO;
    public final /* synthetic */ Executor o0000OO0;

    public C5538OooOoo(Executor executor, C5521OooO0OO oooO0OO) {
        this.o0000OO0 = executor;
        this.o0000OO = oooO0OO;
    }

    public final void execute(Runnable runnable) {
        try {
            this.o0000OO0.execute(runnable);
        } catch (RejectedExecutionException e) {
            this.o0000OO.OooOOO(e);
        }
    }
}
