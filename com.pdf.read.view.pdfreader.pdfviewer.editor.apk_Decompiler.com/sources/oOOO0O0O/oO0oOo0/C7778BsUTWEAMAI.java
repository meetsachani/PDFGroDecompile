package oOOO0O0O.oO0OOO0;

import io.reactivex.internal.operators.flowable.C7017OooO0o0;
import io.reactivex.internal.operators.flowable.OooO0o;
import io.reactivex.internal.operators.flowable.R7N8DF4OVS;
import io.reactivex.internal.subscribers.StrictSubscriber;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO0OOO0.BsUTWEAMAI  reason: case insensitive filesystem */
public abstract class C7778BsUTWEAMAI implements Wja3o2vx62 {
    public static final int o0000OO0 = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    public abstract void DxDJysLV5r(eyd3OXAZgV eyd3oxazgv);

    public final R7N8DF4OVS HISPj7KHQ7(C7867SJowARcXwM sJowARcXwM) {
        C7880Wja3o2vx62.Wja3o2vx62(sJowARcXwM, "mapper is null");
        C7880Wja3o2vx62.eyd3OXAZgV(Integer.MAX_VALUE, "maxConcurrency");
        return new R7N8DF4OVS(this, sJowARcXwM);
    }

    public final OooO0o Wja3o2vx62() {
        int i = o0000OO0;
        C7880Wja3o2vx62.eyd3OXAZgV(i, "bufferSize");
        AtomicReference atomicReference = new AtomicReference();
        return new OooO0o(new C7017OooO0o0(atomicReference, i), this, atomicReference, i);
    }

    public final void eyd3OXAZgV(C7800SJowARcXwM sJowARcXwM) {
        C7880Wja3o2vx62.Wja3o2vx62(sJowARcXwM, "s is null");
        try {
            DxDJysLV5r(sJowARcXwM);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            DxDJysLV5r.OooOoo0(th);
            DxDJysLV5r.OooOOo(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final void subscribe(eyd3OXAZgV eyd3oxazgv) {
        if (eyd3oxazgv instanceof C7800SJowARcXwM) {
            eyd3OXAZgV((C7800SJowARcXwM) eyd3oxazgv);
            return;
        }
        C7880Wja3o2vx62.Wja3o2vx62(eyd3oxazgv, "s is null");
        eyd3OXAZgV(new StrictSubscriber(eyd3oxazgv));
    }
}
