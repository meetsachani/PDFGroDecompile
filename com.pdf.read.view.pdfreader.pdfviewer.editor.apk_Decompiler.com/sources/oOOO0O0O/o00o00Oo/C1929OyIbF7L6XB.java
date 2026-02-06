package oOOO0O0O.o00O00Oo;

import com.moloco.sdk.internal.MolocoLogger$b$a;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o0OOo0o0.OooO0O0;

/* renamed from: oOOO0O0O.o00O00Oo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C1929OyIbF7L6XB extends Thread {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1929OyIbF7L6XB(Object obj, int i) {
        super("ExoPlayer:SimpleDecoder");
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                C1928OooO00o oooO00o = (C1928OooO00o) this.o0000OO;
                oooO00o.getClass();
                do {
                    try {
                    } catch (InterruptedException e) {
                        throw new IllegalStateException(e);
                    }
                } while (oooO00o.cWbN6pumKk());
                return;
            case 1:
                OooO0O0 oooO0O0 = (OooO0O0) this.o0000OO;
                oooO0O0.getClass();
                do {
                    try {
                    } catch (InterruptedException e2) {
                        throw new IllegalStateException(e2);
                    }
                } while (oooO0O0.eyd3OXAZgV());
                return;
            default:
                ((Function0) this.o0000OO).invoke();
                return;
        }
    }

    public C1929OyIbF7L6XB(MolocoLogger$b$a molocoLogger$b$a) {
        this.o0000OO0 = 2;
        this.o0000OO = molocoLogger$b$a;
    }
}
