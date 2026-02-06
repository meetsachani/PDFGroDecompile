package oOOO0O0O.oOo0000O;

import io.grpc.internal.ClientStreamListener$RpcProgress;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.OoooO00.BsUTWEAMAI;
import oOOO0O0O.o0OOO0O0.Wja3o2vx62;
import oOOO0O0O.o0oO0Ooo.C4815DxDJysLV5r;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.o0OO00O;

/* renamed from: oOOO0O0O.oOo0000O.OoooOoO  reason: case insensitive filesystem */
public final class C9638OoooOoO implements C9620OooOooo {
    private volatile boolean passThrough;
    private List<Runnable> pendingCallbacks = new ArrayList();
    /* access modifiers changed from: private */
    public final C9620OooOooo realListener;

    public C9638OoooOoO(C9620OooOooo oooOooo) {
        this.realListener = oooOooo;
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
    public final void BsUTWEAMAI() {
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
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOo0000O.C9638OoooOoO.BsUTWEAMAI():void");
    }

    public final void DxDJysLV5r(Runnable runnable) {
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

    public final void HISPj7KHQ7(C9720o00O0Oo0 o00o0oo0) {
        if (this.passThrough) {
            this.realListener.HISPj7KHQ7(o00o0oo0);
        } else {
            DxDJysLV5r(new C4815DxDJysLV5r(28, this, o00o0oo0));
        }
    }

    public final void OooO0Oo(C7622o0000oO o0000oo, ClientStreamListener$RpcProgress clientStreamListener$RpcProgress, o0OO00O o0oo00o) {
        DxDJysLV5r(new BsUTWEAMAI(this, o0000oo, clientStreamListener$RpcProgress, o0oo00o, 5));
    }

    public final void OooOOO0() {
        if (this.passThrough) {
            this.realListener.OooOOO0();
        } else {
            DxDJysLV5r(new Wja3o2vx62(this, 15));
        }
    }

    public final void Wja3o2vx62(o0OO00O o0oo00o) {
        DxDJysLV5r(new C4815DxDJysLV5r(29, this, o0oo00o));
    }
}
