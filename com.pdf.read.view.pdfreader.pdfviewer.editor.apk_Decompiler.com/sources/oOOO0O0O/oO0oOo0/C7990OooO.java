package oOOO0O0O.oO0Ooo0;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7793OooOOO;
import oOOO0O0O.oO0OOO0.C7794OooOOO0;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0Ooo0.OooO  reason: case insensitive filesystem */
public final class C7990OooO extends C7793OooOOO {
    private static final C7990OooO INSTANCE = new Object();
    public static final /* synthetic */ int o0000OOO = 0;

    public final Wja3o2vx62 DxDJysLV5r(Runnable runnable, long j, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j);
            C7880Wja3o2vx62.Wja3o2vx62(runnable, "run is null");
            runnable.run();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            DxDJysLV5r.OooOOo(e);
        }
        return EmptyDisposable.INSTANCE;
    }

    public final C7794OooOOO0 Wja3o2vx62() {
        return new C7998OooO0oo();
    }

    public final Wja3o2vx62 eyd3OXAZgV(Runnable runnable) {
        C7880Wja3o2vx62.Wja3o2vx62(runnable, "run is null");
        runnable.run();
        return EmptyDisposable.INSTANCE;
    }
}
