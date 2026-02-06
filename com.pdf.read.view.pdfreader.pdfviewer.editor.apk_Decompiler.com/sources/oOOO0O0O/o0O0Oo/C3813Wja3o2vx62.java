package oOOO0O0O.o0O0Oo;

import oOOO0O0O.oO0Oo0o0.C7931OooOOo;
import oOOO0O0O.oO0OoO0.C7952OooO0oo;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

/* renamed from: oOOO0O0O.o0O0Oo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C3813Wja3o2vx62 implements Runnable {
    public final long o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final Object o0000OOO;

    public /* synthetic */ C3813Wja3o2vx62(long j, Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = j;
        this.o0000OOO = obj;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                C3801BsUTWEAMAI bsUTWEAMAI = (C3801BsUTWEAMAI) this.o0000OOO;
                if (bsUTWEAMAI.YWK != null) {
                    bsUTWEAMAI.YWK.obtainMessage(106, Long.valueOf(this.o0000OO)).sendToTarget();
                    return;
                }
                return;
            case 1:
                ((DxDJysLV5r) this.o0000OOO).request(this.o0000OO);
                return;
            case 2:
                ((C7931OooOOo) this.o0000OOO).onTimeout(this.o0000OO);
                return;
            default:
                ((C7952OooO0oo) this.o0000OOO).onTimeout(this.o0000OO);
                return;
        }
    }

    public /* synthetic */ C3813Wja3o2vx62(Object obj, long j, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = obj;
        this.o0000OO = j;
    }
}
