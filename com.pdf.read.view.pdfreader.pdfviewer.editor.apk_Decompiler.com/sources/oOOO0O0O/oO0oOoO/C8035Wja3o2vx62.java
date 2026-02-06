package oOOO0O0O.oO0Oooo;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0Oooo.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C8035Wja3o2vx62 implements C7781OooO, Wja3o2vx62 {
    public final AtomicReference o0000OO0 = new AtomicReference();

    public final void dispose() {
        DisposableHelper.dispose(this.o0000OO0);
    }

    public final boolean isDisposed() {
        return this.o0000OO0.get() == DisposableHelper.DISPOSED;
    }

    public final void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        AtomicReference atomicReference = this.o0000OO0;
        Class<?> cls = getClass();
        C7880Wja3o2vx62.Wja3o2vx62(wja3o2vx62, "next is null");
        while (!atomicReference.compareAndSet((Object) null, wja3o2vx62)) {
            if (atomicReference.get() != null) {
                wja3o2vx62.dispose();
                if (atomicReference.get() != DisposableHelper.DISPOSED) {
                    C5505OooOOO0.o0000O00(cls);
                    return;
                }
                return;
            }
        }
    }
}
