package oOOO0O0O.oO0Oo0o0;

import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOo0.C7865OyIbF7L6XB;
import oOOO0O0O.oO0Oo00.C7895DxDJysLV5r;
import oOOO0O0O.oO0Oo00.C7896HISPj7KHQ7;
import oOOO0O0O.oO0Ooo.C7985Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

public final class OooO0o extends C7985Wja3o2vx62 implements C7896HISPj7KHQ7 {
    public final C7865OyIbF7L6XB o0000Oo;

    public OooO0o(eyd3OXAZgV eyd3oxazgv, C7865OyIbF7L6XB oyIbF7L6XB) {
        super(eyd3oxazgv);
        this.o0000Oo = oyIbF7L6XB;
    }

    public final void onNext(Object obj) {
        if (!tryOnNext(obj)) {
            this.o0000OO.request(1);
        }
    }

    public final Object poll() {
        C7895DxDJysLV5r dxDJysLV5r = this.o0000OOO;
        while (true) {
            Object poll = dxDJysLV5r.poll();
            if (poll == null) {
                return null;
            }
            if (this.o0000Oo.test(poll)) {
                return poll;
            }
            if (this.o0000Oo0 == 2) {
                dxDJysLV5r.request(1);
            }
        }
    }

    public final boolean tryOnNext(Object obj) {
        if (this.o0000OOo) {
            return false;
        }
        int i = this.o0000Oo0;
        eyd3OXAZgV eyd3oxazgv = this.o0000OO0;
        if (i != 0) {
            eyd3oxazgv.onNext((Object) null);
            return true;
        }
        try {
            boolean test = this.o0000Oo.test(obj);
            if (test) {
                eyd3oxazgv.onNext(obj);
            }
            return test;
        } catch (Throwable th) {
            DxDJysLV5r.OooOoo0(th);
            this.o0000OO.cancel();
            onError(th);
            return true;
        }
    }
}
