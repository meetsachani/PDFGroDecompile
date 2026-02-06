package oOOO0O0O.oO0o000O;

import io.reactivex.rxjava3.internal.subscribers.StrictSubscriber;
import java.util.Objects;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

public abstract class DxDJysLV5r implements Wja3o2vx62 {
    public static final int o0000OO0 = Math.max(1, Integer.getInteger("rx3.buffer-size", 128).intValue());

    public final void HISPj7KHQ7(R7N8DF4OVS r7n8df4ovs) {
        Objects.requireNonNull(r7n8df4ovs, "subscriber is null");
        try {
            Wja3o2vx62(r7n8df4ovs);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            C3607eyd3OXAZgV.Oooo0OO(th);
            C8252OooO0OO.OooOo00(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void Wja3o2vx62(eyd3OXAZgV eyd3oxazgv);

    public final void subscribe(eyd3OXAZgV eyd3oxazgv) {
        if (eyd3oxazgv instanceof R7N8DF4OVS) {
            HISPj7KHQ7((R7N8DF4OVS) eyd3oxazgv);
            return;
        }
        Objects.requireNonNull(eyd3oxazgv, "subscriber is null");
        HISPj7KHQ7(new StrictSubscriber(eyd3oxazgv));
    }
}
