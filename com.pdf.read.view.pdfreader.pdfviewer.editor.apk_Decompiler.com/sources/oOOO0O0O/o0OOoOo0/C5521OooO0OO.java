package oOOO0O0O.o0Ooooo0;

import com.ironsource.d9;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Ooo0oO.C5368OooO0o;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

/* renamed from: oOOO0O0O.o0Ooooo0.OooO0OO  reason: case insensitive filesystem */
public final class C5521OooO0OO extends C5531OooOOoo implements Runnable {
    public C5537OooOoOO o0000OOO;
    public Object o0000OOo;

    public final void OooO0O0() {
        OooOO0(this.o0000OOO);
        this.o0000OOO = null;
        this.o0000OOo = null;
    }

    public final String OooOO0O() {
        String str;
        C5537OooOoOO oooOoOO = this.o0000OOO;
        Object obj = this.o0000OOo;
        String OooOO0O = super.OooOO0O();
        if (oooOoOO != null) {
            str = "inputFuture=[" + oooOoOO + "], ";
        } else {
            str = "";
        }
        if (obj != null) {
            return str + "function=[" + obj + d9.i.e;
        } else if (OooOO0O != null) {
            return C2371HISPj7KHQ7.OyIbF7L6XB(str, OooOO0O);
        } else {
            return null;
        }
    }

    public final void run() {
        C5537OooOoOO oooOoOO = this.o0000OOO;
        Object obj = this.o0000OOo;
        boolean z = true;
        boolean isCancelled = isCancelled() | (oooOoOO == null);
        if (obj != null) {
            z = false;
        }
        if (!isCancelled && !z) {
            this.o0000OOO = null;
            if (oooOoOO.isCancelled()) {
                OooOOOO(oooOoOO);
                return;
            }
            try {
                C5505OooOOO0.OoooOOo(oooOoOO, "Future was expected to be done: %s", oooOoOO.isDone());
                try {
                    Object apply = ((C5368OooO0o) obj).apply(Wja3o2vx62.Oooo000(oooOoOO));
                    this.o0000OOo = null;
                    OooOOO0(apply);
                } catch (Throwable th) {
                    this.o0000OOo = null;
                    throw th;
                }
            } catch (CancellationException unused) {
                cancel(false);
            } catch (ExecutionException e) {
                OooOOO(e.getCause());
            } catch (Exception e2) {
                OooOOO(e2);
            } catch (Error e3) {
                OooOOO(e3);
            }
        }
    }
}
