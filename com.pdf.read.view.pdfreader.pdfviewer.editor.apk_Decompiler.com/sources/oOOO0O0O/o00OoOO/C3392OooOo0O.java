package oOOO0O0O.o00ooOO;

import com.applovin.impl.s3;

/* renamed from: oOOO0O0O.o00ooOO.OooOo0O  reason: case insensitive filesystem */
public final /* synthetic */ class C3392OooOo0O implements Runnable {
    public final /* synthetic */ s3 o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C3392OooOo0O(s3 s3Var, int i) {
        this.o0000OO0 = i;
        this.o0000OO = s3Var;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.b();
                return;
            case 1:
                this.o0000OO.d();
                return;
            default:
                this.o0000OO.c();
                return;
        }
    }
}
