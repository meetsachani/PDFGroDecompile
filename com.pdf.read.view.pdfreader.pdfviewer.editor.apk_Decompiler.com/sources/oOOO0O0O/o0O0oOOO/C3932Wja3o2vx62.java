package oOOO0O0O.o0O0oOOO;

/* renamed from: oOOO0O0O.o0O0oOOO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C3932Wja3o2vx62 {
    public final /* synthetic */ BsUTWEAMAI HISPj7KHQ7;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final C3933eyd3OXAZgV f4129b;
    /* access modifiers changed from: private */
    public final boolean[] c;
    /* access modifiers changed from: private */
    public boolean d;
    private boolean e;

    public C3932Wja3o2vx62(BsUTWEAMAI bsUTWEAMAI, C3933eyd3OXAZgV eyd3oxazgv) {
        this.HISPj7KHQ7 = bsUTWEAMAI;
        this.f4129b = eyd3oxazgv;
        this.c = eyd3oxazgv.d ? null : new boolean[bsUTWEAMAI.i];
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(12:5|(1:7)|10|11|12|13|14|15|16|17|18|19) */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0043, code lost:
        return oOOO0O0O.o0O0oOOO.BsUTWEAMAI.c();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x004b, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001a, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0028 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.io.OutputStream HISPj7KHQ7() {
        /*
            r4 = this;
            oOOO0O0O.o0O0oOOO.BsUTWEAMAI r0 = r4.HISPj7KHQ7
            monitor-enter(r0)
            oOOO0O0O.o0O0oOOO.eyd3OXAZgV r1 = r4.f4129b     // Catch:{ all -> 0x001a }
            oOOO0O0O.o0O0oOOO.Wja3o2vx62 r1 = r1.e     // Catch:{ all -> 0x001a }
            if (r1 != r4) goto L_0x0044
            oOOO0O0O.o0O0oOOO.eyd3OXAZgV r1 = r4.f4129b     // Catch:{ all -> 0x001a }
            boolean r1 = r1.d     // Catch:{ all -> 0x001a }
            r2 = 0
            if (r1 != 0) goto L_0x001c
            boolean[] r1 = r4.c     // Catch:{ all -> 0x001a }
            r3 = 1
            r1[r2] = r3     // Catch:{ all -> 0x001a }
            goto L_0x001c
        L_0x001a:
            r1 = move-exception
            goto L_0x004a
        L_0x001c:
            oOOO0O0O.o0O0oOOO.eyd3OXAZgV r1 = r4.f4129b     // Catch:{ all -> 0x001a }
            java.io.File r1 = r1.SJowARcXwM(r2)     // Catch:{ all -> 0x001a }
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch:{ FileNotFoundException -> 0x0028 }
            r2.<init>(r1)     // Catch:{ FileNotFoundException -> 0x0028 }
            goto L_0x0036
        L_0x0028:
            oOOO0O0O.o0O0oOOO.BsUTWEAMAI r2 = r4.HISPj7KHQ7     // Catch:{ all -> 0x001a }
            java.io.File r2 = r2.c     // Catch:{ all -> 0x001a }
            r2.mkdirs()     // Catch:{ all -> 0x001a }
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch:{ FileNotFoundException -> 0x003e }
            r2.<init>(r1)     // Catch:{ FileNotFoundException -> 0x003e }
        L_0x0036:
            oOOO0O0O.oOOoOOO0.OooO0oO r1 = new oOOO0O0O.oOOoOOO0.OooO0oO     // Catch:{ all -> 0x001a }
            r3 = 2
            r1.<init>(r4, r2, r3)     // Catch:{ all -> 0x001a }
            monitor-exit(r0)     // Catch:{ all -> 0x001a }
            return r1
        L_0x003e:
            java.io.OutputStream r1 = oOOO0O0O.o0O0oOOO.BsUTWEAMAI.p     // Catch:{ all -> 0x001a }
            monitor-exit(r0)     // Catch:{ all -> 0x001a }
            return r1
        L_0x0044:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ all -> 0x001a }
            r1.<init>()     // Catch:{ all -> 0x001a }
            throw r1     // Catch:{ all -> 0x001a }
        L_0x004a:
            monitor-exit(r0)     // Catch:{ all -> 0x001a }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O0oOOO.C3932Wja3o2vx62.HISPj7KHQ7():java.io.OutputStream");
    }

    public final void eyd3OXAZgV() {
        boolean z = this.d;
        BsUTWEAMAI bsUTWEAMAI = this.HISPj7KHQ7;
        if (z) {
            BsUTWEAMAI.OooOOOo(bsUTWEAMAI, this, false);
            bsUTWEAMAI.OooOoOO(this.f4129b.f4130b);
        } else {
            BsUTWEAMAI.OooOOOo(bsUTWEAMAI, this, true);
        }
        this.e = true;
    }
}
