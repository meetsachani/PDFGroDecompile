package oOOO0O0O.oO0o0oOo;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0o0oOo.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C8156HISPj7KHQ7 implements R7N8DF4OVS, C9997Wja3o2vx62 {
    public final AtomicReference o0000OO0 = new AtomicReference();

    public final void dispose() {
        SubscriptionHelper.cancel(this.o0000OO0);
    }

    public final boolean isDisposed() {
        return this.o0000OO0.get() == SubscriptionHelper.CANCELLED;
    }

    public final void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        AtomicReference atomicReference = this.o0000OO0;
        Class<?> cls = getClass();
        Objects.requireNonNull(dxDJysLV5r, "next is null");
        while (!atomicReference.compareAndSet((Object) null, dxDJysLV5r)) {
            if (atomicReference.get() != null) {
                dxDJysLV5r.cancel();
                if (atomicReference.get() != SubscriptionHelper.CANCELLED) {
                    C4651Wja3o2vx62.o000oOoO(cls);
                    return;
                }
                return;
            }
        }
        ((DxDJysLV5r) atomicReference.get()).request(Long.MAX_VALUE);
    }
}
