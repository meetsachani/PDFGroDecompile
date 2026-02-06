package oOOO0O0O.o0oo0OOO;

import com.inmobi.media.O0;
import com.inmobi.media.Q0;
import java.lang.ref.WeakReference;

/* renamed from: oOOO0O0O.o0oo0OOO.OooOOO0  reason: case insensitive filesystem */
public final /* synthetic */ class C6532OooOOO0 implements Runnable {
    public final /* synthetic */ Q0 o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ WeakReference o0000OOO;

    public /* synthetic */ C6532OooOOO0(Q0 q0, WeakReference weakReference, int i) {
        this.o0000OO0 = i;
        this.o0000OO = q0;
        this.o0000OOO = weakReference;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                O0.b(this.o0000OO, this.o0000OOO);
                return;
            default:
                O0.a(this.o0000OO, this.o0000OOO);
                return;
        }
    }
}
