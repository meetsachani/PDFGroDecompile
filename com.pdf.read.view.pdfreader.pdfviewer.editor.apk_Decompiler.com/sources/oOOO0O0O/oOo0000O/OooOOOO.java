package oOOO0O0O.oOo0000O;

import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
import oOOO0O0O.oO00ooOo.C7562OooOO0O;
import oOOO0O0O.oO00ooOo.C7564OooOOO;
import oOOO0O0O.oO00ooOo.C7611OyIbF7L6XB;
import oOOO0O0O.oO00ooOo.C7612R7N8DF4OVS;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.o000OOo;
import oOOO0O0O.oO00ooOo.o0OO00O;

public final class OooOOOO extends C9648Ooooooo {
    public final /* synthetic */ C9607OooOOOo HISPj7KHQ7;
    private final C9672o000O0o0 applierListener = new C3471R7N8DF4OVS(this, 18);
    private final String authority;
    private final C9627Oooo0o0 delegate;
    /* access modifiers changed from: private */
    public final AtomicInteger pendingApplier = new AtomicInteger(-2147483647);
    private C7622o0000oO savedShutdownNowStatus;
    private C7622o0000oO savedShutdownStatus;
    private volatile C7622o0000oO shutdownStatus;

    public OooOOOO(C9607OooOOOo oooOOOo, C9627Oooo0o0 oooo0o0, String str) {
        this.HISPj7KHQ7 = oooOOOo;
        C5505OooOOO0.OoooO0O(oooo0o0, "delegate");
        this.delegate = oooo0o0;
        C5505OooOOO0.OoooO0O(str, "authority");
        this.authority = str;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0017, code lost:
        if (r0 == null) goto L_0x001c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0019, code lost:
        super.DxDJysLV5r(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001c, code lost:
        if (r1 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001e, code lost:
        super.BsUTWEAMAI(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void OooO00o(oOOO0O0O.oOo0000O.OooOOOO r3) {
        /*
            monitor-enter(r3)
            java.util.concurrent.atomic.AtomicInteger r0 = r3.pendingApplier     // Catch:{ all -> 0x000b }
            int r0 = r0.get()     // Catch:{ all -> 0x000b }
            if (r0 == 0) goto L_0x000d
            monitor-exit(r3)     // Catch:{ all -> 0x000b }
            goto L_0x0021
        L_0x000b:
            r0 = move-exception
            goto L_0x0022
        L_0x000d:
            oOOO0O0O.oO00ooOo.o0000oO r0 = r3.savedShutdownStatus     // Catch:{ all -> 0x000b }
            oOOO0O0O.oO00ooOo.o0000oO r1 = r3.savedShutdownNowStatus     // Catch:{ all -> 0x000b }
            r2 = 0
            r3.savedShutdownStatus = r2     // Catch:{ all -> 0x000b }
            r3.savedShutdownNowStatus = r2     // Catch:{ all -> 0x000b }
            monitor-exit(r3)     // Catch:{ all -> 0x000b }
            if (r0 == 0) goto L_0x001c
            super.DxDJysLV5r(r0)
        L_0x001c:
            if (r1 == 0) goto L_0x0021
            super.BsUTWEAMAI(r1)
        L_0x0021:
            return
        L_0x0022:
            monitor-exit(r3)     // Catch:{ all -> 0x000b }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOo0000O.OooOOOO.OooO00o(oOOO0O0O.oOo0000O.OooOOOO):void");
    }

    public final void BsUTWEAMAI(C7622o0000oO o0000oo) {
        C5505OooOOO0.OoooO0O(o0000oo, "status");
        synchronized (this) {
            try {
                if (this.pendingApplier.get() < 0) {
                    this.shutdownStatus = o0000oo;
                    this.pendingApplier.addAndGet(Integer.MAX_VALUE);
                } else if (this.savedShutdownNowStatus != null) {
                    return;
                }
                if (this.pendingApplier.get() != 0) {
                    this.savedShutdownNowStatus = o0000oo;
                } else {
                    super.BsUTWEAMAI(o0000oo);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public final void DxDJysLV5r(C7622o0000oO o0000oo) {
        C5505OooOOO0.OoooO0O(o0000oo, "status");
        synchronized (this) {
            try {
                if (this.pendingApplier.get() < 0) {
                    this.shutdownStatus = o0000oo;
                    this.pendingApplier.addAndGet(Integer.MAX_VALUE);
                    if (this.pendingApplier.get() != 0) {
                        this.savedShutdownStatus = o0000oo;
                    } else {
                        super.DxDJysLV5r(o0000oo);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: type inference failed for: r10v5, types: [java.lang.Object, oOOO0O0O.oOo0000O.OooOOO] */
    public final C9619OooOooO R7N8DF4OVS(o000OOo o000ooo, o0OO00O o0oo00o, C7611OyIbF7L6XB oyIbF7L6XB, C7562OooOO0O[] oooOO0OArr) {
        C7612R7N8DF4OVS eyd3OXAZgV = oyIbF7L6XB.eyd3OXAZgV();
        if (eyd3OXAZgV == null) {
            eyd3OXAZgV = this.HISPj7KHQ7.channelCallCredentials;
        } else if (this.HISPj7KHQ7.channelCallCredentials != null) {
            eyd3OXAZgV = new C7564OooOOO(this.HISPj7KHQ7.channelCallCredentials, eyd3OXAZgV);
        }
        if (eyd3OXAZgV == null) {
            return this.pendingApplier.get() >= 0 ? new C9645Oooooo(this.shutdownStatus, oooOO0OArr) : this.delegate.R7N8DF4OVS(o000ooo, o0oo00o, oyIbF7L6XB, oooOO0OArr);
        }
        C9673o000O0oO o000o0oo = new C9673o000O0oO(this.delegate, o000ooo, o0oo00o, oyIbF7L6XB, this.applierListener, oooOO0OArr);
        if (this.pendingApplier.incrementAndGet() > 0) {
            OooOOOO oooOOOO = (OooOOOO) ((C3471R7N8DF4OVS) this.applierListener).o0000OO;
            if (oooOOOO.pendingApplier.decrementAndGet() == 0) {
                OooO00o(oooOOOO);
            }
            return new C9645Oooooo(this.shutdownStatus, oooOO0OArr);
        }
        try {
            eyd3OXAZgV.HISPj7KHQ7(new Object(), this.HISPj7KHQ7.appExecutor, o000o0oo);
        } catch (Throwable th) {
            o000o0oo.HISPj7KHQ7(C7622o0000oO.R7N8DF4OVS.OooO0OO("Credentials should use fail() instead of throwing exceptions").OooO0O0(th));
        }
        return o000o0oo.Wja3o2vx62();
    }

    public final C9627Oooo0o0 SJowARcXwM() {
        return this.delegate;
    }
}
