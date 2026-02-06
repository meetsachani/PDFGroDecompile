package oOOO0O0O.o0000Oo0;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import oOOO0O0O.o0ooOO0.BsUTWEAMAI;

public final class o00oO0O {
    private final ReferenceQueue<Object> referenceQueue = new ReferenceQueue<>();
    private final BsUTWEAMAI values = new BsUTWEAMAI(new Reference[16]);

    /* JADX WARNING: Removed duplicated region for block: B:6:0x0017  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object HISPj7KHQ7() {
        /*
            r2 = this;
        L_0x0000:
            java.lang.ref.ReferenceQueue<java.lang.Object> r0 = r2.referenceQueue
            java.lang.ref.Reference r0 = r0.poll()
            if (r0 == 0) goto L_0x000d
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r1 = r2.values
            r1.OooO(r0)
        L_0x000d:
            if (r0 != 0) goto L_0x0000
        L_0x000f:
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r0 = r2.values
            boolean r0 = r0.OooO0oO()
            if (r0 == 0) goto L_0x002c
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r0 = r2.values
            int r1 = r0.OooO0Oo()
            int r1 = r1 + -1
            java.lang.Object r0 = r0.OooOO0o(r1)
            java.lang.ref.Reference r0 = (java.lang.ref.Reference) r0
            java.lang.Object r0 = r0.get()
            if (r0 == 0) goto L_0x000f
            return r0
        L_0x002c:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0000Oo0.o00oO0O.HISPj7KHQ7():java.lang.Object");
    }

    public final void Wja3o2vx62(Object obj) {
        Reference<? extends Object> poll;
        do {
            poll = this.referenceQueue.poll();
            if (poll != null) {
                this.values.OooO(poll);
                continue;
            }
        } while (poll != null);
        this.values.Wja3o2vx62(new WeakReference(obj, this.referenceQueue));
    }
}
