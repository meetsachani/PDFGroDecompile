package oOOO0O0O.oO0o0ooo;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

/* renamed from: oOOO0O0O.oO0o0ooo.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C8172HISPj7KHQ7 implements C7800SJowARcXwM, Wja3o2vx62 {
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
        C7880Wja3o2vx62.Wja3o2vx62(dxDJysLV5r, "next is null");
        while (!atomicReference.compareAndSet((Object) null, dxDJysLV5r)) {
            if (atomicReference.get() != null) {
                dxDJysLV5r.cancel();
                if (atomicReference.get() != SubscriptionHelper.CANCELLED) {
                    C5505OooOOO0.o0000O00(cls);
                    return;
                }
                return;
            }
        }
        ((DxDJysLV5r) atomicReference.get()).request(Long.MAX_VALUE);
    }
}
