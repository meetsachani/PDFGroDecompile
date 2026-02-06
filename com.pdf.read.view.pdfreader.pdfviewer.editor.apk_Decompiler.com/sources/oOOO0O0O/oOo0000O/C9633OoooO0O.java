package oOOO0O0O.oOo0000O;

import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.OooOOoo.OooO00o;
import oOOO0O0O.o0OOO0O0.Wja3o2vx62;
import oOOO0O0O.o0o00oo0.o0O0O00;
import oOOO0O0O.o0oO0Ooo.C4815DxDJysLV5r;
import oOOO0O0O.oO00ooOo.C7556OooO0Oo;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.o0OO00O;

/* renamed from: oOOO0O0O.oOo0000O.OoooO0O  reason: case insensitive filesystem */
public final class C9633OoooO0O extends C7556OooO0Oo {
    private volatile boolean passThrough;
    private List<Runnable> pendingCallbacks = new ArrayList();
    /* access modifiers changed from: private */
    public final C7556OooO0Oo realListener;

    public C9633OoooO0O(C7556OooO0Oo oooO0Oo) {
        this.realListener = oooO0Oo;
    }

    public final void DxDJysLV5r() {
        if (this.passThrough) {
            this.realListener.DxDJysLV5r();
        } else {
            R7N8DF4OVS(new Wja3o2vx62(this, 14));
        }
    }

    public final void HISPj7KHQ7(C7622o0000oO o0000oo, o0OO00O o0oo00o) {
        R7N8DF4OVS(new OooO00o(this, o0000oo, o0oo00o, false, 10));
    }

    public final void R7N8DF4OVS(Runnable runnable) {
        synchronized (this) {
            try {
                if (!this.passThrough) {
                    this.pendingCallbacks.add(runnable);
                } else {
                    runnable.run();
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public final void Wja3o2vx62(o0OO00O o0oo00o) {
        if (this.passThrough) {
            this.realListener.Wja3o2vx62(o0oo00o);
        } else {
            R7N8DF4OVS(new C4815DxDJysLV5r(19, this, o0oo00o));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001d, code lost:
        r0 = r1.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0025, code lost:
        if (r0.hasNext() == false) goto L_0x0031;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0027, code lost:
        ((java.lang.Runnable) r0.next()).run();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void cWbN6pumKk() {
        /*
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L_0x0005:
            monitor-enter(r3)
            java.util.List<java.lang.Runnable> r1 = r3.pendingCallbacks     // Catch:{ all -> 0x0016 }
            boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x0016 }
            if (r1 == 0) goto L_0x0018
            r0 = 0
            r3.pendingCallbacks = r0     // Catch:{ all -> 0x0016 }
            r0 = 1
            r3.passThrough = r0     // Catch:{ all -> 0x0016 }
            monitor-exit(r3)     // Catch:{ all -> 0x0016 }
            return
        L_0x0016:
            r0 = move-exception
            goto L_0x0036
        L_0x0018:
            java.util.List<java.lang.Runnable> r1 = r3.pendingCallbacks     // Catch:{ all -> 0x0016 }
            r3.pendingCallbacks = r0     // Catch:{ all -> 0x0016 }
            monitor-exit(r3)     // Catch:{ all -> 0x0016 }
            java.util.Iterator r0 = r1.iterator()
        L_0x0021:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0031
            java.lang.Object r2 = r0.next()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            r2.run()
            goto L_0x0021
        L_0x0031:
            r1.clear()
            r0 = r1
            goto L_0x0005
        L_0x0036:
            monitor-exit(r3)     // Catch:{ all -> 0x0016 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOo0000O.C9633OoooO0O.cWbN6pumKk():void");
    }

    public final void eyd3OXAZgV(o0O0O00 o0o0o00) {
        if (this.passThrough) {
            this.realListener.eyd3OXAZgV(o0o0o00);
        } else {
            R7N8DF4OVS(new C4815DxDJysLV5r(20, this, o0o0o00));
        }
    }
}
