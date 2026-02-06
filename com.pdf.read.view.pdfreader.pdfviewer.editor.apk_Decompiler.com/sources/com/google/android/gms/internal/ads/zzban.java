package com.google.android.gms.internal.ads;

import java.security.MessageDigest;

public final class zzban extends zzbae {
    private MessageDigest zzb;
    private final int zzc;
    private final int zzd;

    public zzban(int i) {
        int i2 = i >> 3;
        this.zzc = (i & 7) > 0 ? i2 + 1 : i2;
        this.zzd = i;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x005f, code lost:
        return r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final byte[] zzb(java.lang.String r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.zza
            monitor-enter(r0)
            java.security.MessageDigest r1 = r9.zza()     // Catch:{ all -> 0x0010 }
            r9.zzb = r1     // Catch:{ all -> 0x0010 }
            r2 = 0
            if (r1 != 0) goto L_0x0012
            byte[] r10 = new byte[r2]     // Catch:{ all -> 0x0010 }
            monitor-exit(r0)     // Catch:{ all -> 0x0010 }
            return r10
        L_0x0010:
            r10 = move-exception
            goto L_0x0060
        L_0x0012:
            r1.reset()     // Catch:{ all -> 0x0010 }
            java.security.MessageDigest r1 = r9.zzb     // Catch:{ all -> 0x0010 }
            java.lang.String r3 = "UTF-8"
            java.nio.charset.Charset r3 = java.nio.charset.Charset.forName(r3)     // Catch:{ all -> 0x0010 }
            byte[] r10 = r10.getBytes(r3)     // Catch:{ all -> 0x0010 }
            r1.update(r10)     // Catch:{ all -> 0x0010 }
            java.security.MessageDigest r10 = r9.zzb     // Catch:{ all -> 0x0010 }
            byte[] r10 = r10.digest()     // Catch:{ all -> 0x0010 }
            int r1 = r10.length     // Catch:{ all -> 0x0010 }
            int r3 = r9.zzc     // Catch:{ all -> 0x0010 }
            if (r1 <= r3) goto L_0x0030
            r1 = r3
        L_0x0030:
            byte[] r4 = new byte[r1]     // Catch:{ all -> 0x0010 }
            java.lang.System.arraycopy(r10, r2, r4, r2, r1)     // Catch:{ all -> 0x0010 }
            int r10 = r9.zzd     // Catch:{ all -> 0x0010 }
            r10 = r10 & 7
            if (r10 <= 0) goto L_0x005e
            r5 = 0
        L_0x003d:
            r7 = 8
            if (r2 >= r1) goto L_0x004d
            if (r2 <= 0) goto L_0x0044
            long r5 = r5 << r7
        L_0x0044:
            byte r7 = r4[r2]     // Catch:{ all -> 0x0010 }
            r7 = r7 & 255(0xff, float:3.57E-43)
            long r7 = (long) r7     // Catch:{ all -> 0x0010 }
            long r5 = r5 + r7
            int r2 = r2 + 1
            goto L_0x003d
        L_0x004d:
            int r10 = 8 - r10
            long r1 = r5 >>> r10
        L_0x0051:
            int r3 = r3 + -1
            if (r3 < 0) goto L_0x005e
            r5 = 255(0xff, double:1.26E-321)
            long r5 = r5 & r1
            int r10 = (int) r5     // Catch:{ all -> 0x0010 }
            byte r10 = (byte) r10     // Catch:{ all -> 0x0010 }
            r4[r3] = r10     // Catch:{ all -> 0x0010 }
            long r1 = r1 >>> r7
            goto L_0x0051
        L_0x005e:
            monitor-exit(r0)     // Catch:{ all -> 0x0010 }
            return r4
        L_0x0060:
            monitor-exit(r0)     // Catch:{ all -> 0x0010 }
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzban.zzb(java.lang.String):byte[]");
    }
}
