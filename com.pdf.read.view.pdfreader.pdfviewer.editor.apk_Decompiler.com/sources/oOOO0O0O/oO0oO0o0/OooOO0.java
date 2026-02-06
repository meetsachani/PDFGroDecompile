package oOOO0O0O.oO0Oo0o0;

import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Ooo.C7985Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

public final class OooOO0 extends C7985Wja3o2vx62 {
    public final C7867SJowARcXwM o0000Oo;

    public OooOO0(eyd3OXAZgV eyd3oxazgv, C7867SJowARcXwM sJowARcXwM) {
        super(eyd3oxazgv);
        this.o0000Oo = sJowARcXwM;
    }

    public final void onNext(Object obj) {
        if (!this.o0000OOo) {
            int i = this.o0000Oo0;
            eyd3OXAZgV eyd3oxazgv = this.o0000OO0;
            if (i != 0) {
                eyd3oxazgv.onNext((Object) null);
                return;
            }
            try {
                Object apply = this.o0000Oo.apply(obj);
                C7880Wja3o2vx62.Wja3o2vx62(apply, "The mapper function returned a null value.");
                eyd3oxazgv.onNext(apply);
            } catch (Throwable th) {
                DxDJysLV5r.OooOoo0(th);
                this.o0000OO.cancel();
                onError(th);
            }
        }
    }

    public final Object poll() {
        Object poll = this.o0000OOO.poll();
        if (poll == null) {
            return null;
        }
        Object apply = this.o0000Oo.apply(poll);
        C7880Wja3o2vx62.Wja3o2vx62(apply, "The mapper function returned a null value.");
        return apply;
    }
}
