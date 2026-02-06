package oOOO0O0O.oO0o0ooO;

import io.reactivex.internal.util.NotificationLite;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OooO.C8014HISPj7KHQ7;
import oOOO0O0O.oO0OooO.C8015Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0o0ooO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C8169Wja3o2vx62 implements Wja3o2vx62, C8014HISPj7KHQ7 {
    public final C8171eyd3OXAZgV o0000OO;
    public final C7781OooO o0000OO0;
    public boolean o0000OOO;
    public boolean o0000OOo;
    public boolean o0000Oo;
    public C8015Wja3o2vx62 o0000Oo0;
    public volatile boolean o0000OoO;
    public long o0000o0;

    public C8169Wja3o2vx62(C7781OooO oooO, C8171eyd3OXAZgV eyd3oxazgv) {
        this.o0000OO0 = oooO;
        this.o0000OO = eyd3oxazgv;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0032, code lost:
        r2.o0000Oo = true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(java.lang.Object r3, long r4) {
        /*
            r2 = this;
            boolean r0 = r2.o0000OoO
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            boolean r0 = r2.o0000Oo
            if (r0 != 0) goto L_0x0037
            monitor-enter(r2)
            boolean r0 = r2.o0000OoO     // Catch:{ all -> 0x0010 }
            if (r0 == 0) goto L_0x0012
            monitor-exit(r2)     // Catch:{ all -> 0x0010 }
            return
        L_0x0010:
            r3 = move-exception
            goto L_0x0035
        L_0x0012:
            long r0 = r2.o0000o0     // Catch:{ all -> 0x0010 }
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 != 0) goto L_0x001a
            monitor-exit(r2)     // Catch:{ all -> 0x0010 }
            return
        L_0x001a:
            boolean r4 = r2.o0000OOo     // Catch:{ all -> 0x0010 }
            if (r4 == 0) goto L_0x002e
            oOOO0O0O.oO0OooO.Wja3o2vx62 r4 = r2.o0000Oo0     // Catch:{ all -> 0x0010 }
            if (r4 != 0) goto L_0x0029
            oOOO0O0O.oO0OooO.Wja3o2vx62 r4 = new oOOO0O0O.oO0OooO.Wja3o2vx62     // Catch:{ all -> 0x0010 }
            r4.<init>()     // Catch:{ all -> 0x0010 }
            r2.o0000Oo0 = r4     // Catch:{ all -> 0x0010 }
        L_0x0029:
            r4.HISPj7KHQ7(r3)     // Catch:{ all -> 0x0010 }
            monitor-exit(r2)     // Catch:{ all -> 0x0010 }
            return
        L_0x002e:
            r4 = 1
            r2.o0000OOO = r4     // Catch:{ all -> 0x0010 }
            monitor-exit(r2)     // Catch:{ all -> 0x0010 }
            r2.o0000Oo = r4
            goto L_0x0037
        L_0x0035:
            monitor-exit(r2)     // Catch:{ all -> 0x0010 }
            throw r3
        L_0x0037:
            r2.test(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0o0ooO.C8169Wja3o2vx62.HISPj7KHQ7(java.lang.Object, long):void");
    }

    public final void dispose() {
        if (!this.o0000OoO) {
            this.o0000OoO = true;
            this.o0000OO.Wja3o2vx62(this);
        }
    }

    public final boolean isDisposed() {
        return this.o0000OoO;
    }

    public final boolean test(Object obj) {
        return this.o0000OoO || NotificationLite.accept(obj, this.o0000OO0);
    }
}
