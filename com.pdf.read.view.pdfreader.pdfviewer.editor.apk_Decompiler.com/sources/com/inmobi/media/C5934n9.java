package com.inmobi.media;

/* renamed from: com.inmobi.media.n9  reason: case insensitive filesystem */
public final class C5934n9 {
    private int maxBatchSize;
    private int minBatchSize;
    private long retryInterval;

    public final void a(long j) {
        this.retryInterval = j;
    }

    public final int b() {
        return this.minBatchSize;
    }

    public final long c() {
        return this.retryInterval;
    }

    public final int a() {
        return this.maxBatchSize;
    }

    public final void b(int i) {
        this.maxBatchSize = i;
    }

    public final void c(int i) {
        this.minBatchSize = i;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000e, code lost:
        r6 = r5.minBatchSize;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean a(int r6) {
        /*
            r5 = this;
            int r0 = r5.maxBatchSize
            if (r0 > r6) goto L_0x0016
            long r1 = r5.retryInterval
            r3 = 0
            int r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r6 <= 0) goto L_0x0016
            if (r0 <= 0) goto L_0x0016
            int r6 = r5.minBatchSize
            if (r6 <= 0) goto L_0x0016
            if (r6 > r0) goto L_0x0016
            r6 = 1
            goto L_0x0017
        L_0x0016:
            r6 = 0
        L_0x0017:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5934n9.a(int):boolean");
    }
}
