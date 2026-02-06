package oOOO0O0O.oO00OOoo;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.ping.comed.util.concurrent.HISPj7KHQ7;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o0oO0Ooo.C4815DxDJysLV5r;

/* renamed from: oOOO0O0O.oO00OOoo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C7320BsUTWEAMAI extends HISPj7KHQ7 implements Runnable {
    private C7322HISPj7KHQ7 function;
    private C7323OooO00o inputFuture;
    private final CountDownLatch outputCreated = new CountDownLatch(1);
    /* access modifiers changed from: private */
    public volatile C7323OooO00o outputFuture;

    public C7320BsUTWEAMAI(C7321DxDJysLV5r dxDJysLV5r, C7323OooO00o oooO00o) {
        this.function = dxDJysLV5r;
        this.inputFuture = oooO00o;
    }

    public final boolean cancel(boolean z) {
        if (!super.cancel(z)) {
            return false;
        }
        C7323OooO00o oooO00o = this.inputFuture;
        if (oooO00o != null) {
            oooO00o.cancel(z);
        }
        C7323OooO00o oooO00o2 = this.outputFuture;
        if (oooO00o2 == null) {
            return true;
        }
        oooO00o2.cancel(z);
        return true;
    }

    public final void run() {
        try {
            try {
                C7323OooO00o apply = this.function.apply(DxDJysLV5r.OooOOO0(this.inputFuture));
                C6887OooO0oo.OooOOO(apply, "AsyncFunction may not return null.");
                this.outputFuture = apply;
                if (isCancelled()) {
                    apply.cancel(DxDJysLV5r());
                    this.outputFuture = null;
                } else {
                    apply.HISPj7KHQ7(new C4815DxDJysLV5r(this, 3, apply, false), new C7325OooO0OO());
                }
            } catch (UndeclaredThrowableException e) {
                th = e.getCause();
            } catch (Throwable th) {
                this.function = null;
                this.inputFuture = null;
                this.outputCreated.countDown();
                throw th;
            }
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e2) {
            eyd3OXAZgV(e2.getCause());
        }
        this.function = null;
        this.inputFuture = null;
        this.outputCreated.countDown();
        eyd3OXAZgV(th);
        this.function = null;
        this.inputFuture = null;
        this.outputCreated.countDown();
    }
}
