package oOOO0O0O.o0oo0OOO;

import com.inmobi.media.C5810f5;
import com.inmobi.media.C6027u2;
import com.inmobi.media.X1;

/* renamed from: oOOO0O0O.o0oo0OOO.OoooOO0  reason: case insensitive filesystem */
public final /* synthetic */ class C6564OoooOO0 implements Runnable {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ boolean o0000OOO;
    public final /* synthetic */ C5810f5 o0000OOo;
    public final /* synthetic */ X1 o0000Oo0;

    public /* synthetic */ C6564OoooOO0(String str, boolean z, C5810f5 f5Var, X1 x1, int i) {
        this.o0000OO0 = i;
        this.o0000OO = str;
        this.o0000OOO = z;
        this.o0000OOo = f5Var;
        this.o0000Oo0 = x1;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                C6027u2.a(this.o0000OO, this.o0000OOO, this.o0000OOo, this.o0000Oo0);
                return;
            default:
                C6027u2.b(this.o0000OO, this.o0000OOO, this.o0000OOo, this.o0000Oo0);
                return;
        }
    }
}
