package oOOO0O0O.oO0oOoO0;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: oOOO0O0O.oO0oOoO0.OooO0Oo  reason: case insensitive filesystem */
public final class C8349OooO0Oo extends C8358OooOOO0 {
    private static final /* synthetic */ AtomicIntegerFieldUpdater _resumed$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(C8349OooO0Oo.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C8349OooO0Oo(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r3, java.lang.Throwable r4, boolean r5) {
        /*
            r2 = this;
            if (r4 != 0) goto L_0x001a
            java.util.concurrent.CancellationException r4 = new java.util.concurrent.CancellationException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Continuation "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = " was cancelled normally"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r4.<init>(r3)
        L_0x001a:
            r2.<init>(r5, r4)
            r3 = 0
            r2._resumed$volatile = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oOoO0.C8349OooO0Oo.<init>(oOOO0O0O.oOo00OoO.eyd3OXAZgV, java.lang.Throwable, boolean):void");
    }

    public final boolean eyd3OXAZgV() {
        return _resumed$volatile$FU.compareAndSet(this, 0, 1);
    }
}
