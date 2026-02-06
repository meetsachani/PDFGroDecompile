package com.google.android.gms.internal.ads;

public final class zzcr extends zzco {
    /* JADX WARNING: Removed duplicated region for block: B:15:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00e3 A[LOOP:6: B:35:0x00e3->B:36:0x00e5, LOOP_START, PHI: r2 
      PHI: (r2v1 int) = (r2v0 int), (r2v2 int) binds: [B:14:0x003c, B:36:0x00e5] A[DONT_GENERATE, DONT_INLINE]] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zze(java.nio.ByteBuffer r12) {
        /*
            r11 = this;
            r0 = 4
            r1 = 3
            int r2 = r12.position()
            int r3 = r12.limit()
            int r4 = r3 - r2
            com.google.android.gms.internal.ads.zzcl r5 = r11.zzb
            int r5 = r5.zzd
            r6 = 1610612736(0x60000000, float:3.6893488E19)
            r7 = 1342177280(0x50000000, float:8.5899346E9)
            r8 = 268435456(0x10000000, float:2.5243549E-29)
            r9 = 22
            r10 = 21
            if (r5 == r1) goto L_0x0030
            if (r5 == r0) goto L_0x0032
            if (r5 == r10) goto L_0x002f
            if (r5 == r9) goto L_0x0032
            if (r5 == r8) goto L_0x0034
            if (r5 == r7) goto L_0x002f
            if (r5 != r6) goto L_0x0029
            goto L_0x0032
        L_0x0029:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            r12.<init>()
            throw r12
        L_0x002f:
            int r4 = r4 / r1
        L_0x0030:
            int r4 = r4 + r4
            goto L_0x0034
        L_0x0032:
            int r4 = r4 / 2
        L_0x0034:
            java.nio.ByteBuffer r4 = r11.zzj(r4)
            com.google.android.gms.internal.ads.zzcl r5 = r11.zzb
            int r5 = r5.zzd
            if (r5 == r1) goto L_0x00e3
            if (r5 == r0) goto L_0x00b9
            if (r5 == r10) goto L_0x00a3
            if (r5 == r9) goto L_0x008d
            if (r5 == r8) goto L_0x0078
            if (r5 == r7) goto L_0x0064
            if (r5 != r6) goto L_0x005e
        L_0x004a:
            if (r2 >= r3) goto L_0x00f8
            int r1 = r2 + 1
            byte r1 = r12.get(r1)
            r4.put(r1)
            byte r1 = r12.get(r2)
            r4.put(r1)
            int r2 = r2 + r0
            goto L_0x004a
        L_0x005e:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            r12.<init>()
            throw r12
        L_0x0064:
            if (r2 >= r3) goto L_0x00f8
            int r0 = r2 + 1
            byte r0 = r12.get(r0)
            r4.put(r0)
            byte r0 = r12.get(r2)
            r4.put(r0)
            int r2 = r2 + r1
            goto L_0x0064
        L_0x0078:
            if (r2 >= r3) goto L_0x00f8
            int r0 = r2 + 1
            byte r0 = r12.get(r0)
            r4.put(r0)
            byte r0 = r12.get(r2)
            r4.put(r0)
            int r2 = r2 + 2
            goto L_0x0078
        L_0x008d:
            if (r2 >= r3) goto L_0x00f8
            int r5 = r2 + 2
            byte r5 = r12.get(r5)
            r4.put(r5)
            int r5 = r2 + 3
            byte r5 = r12.get(r5)
            r4.put(r5)
            int r2 = r2 + r0
            goto L_0x008d
        L_0x00a3:
            if (r2 >= r3) goto L_0x00f8
            int r0 = r2 + 1
            byte r0 = r12.get(r0)
            r4.put(r0)
            int r0 = r2 + 2
            byte r0 = r12.get(r0)
            r4.put(r0)
            int r2 = r2 + r1
            goto L_0x00a3
        L_0x00b9:
            if (r2 >= r3) goto L_0x00f8
            float r1 = r12.getFloat(r2)
            java.lang.String r5 = com.google.android.gms.internal.ads.zzex.zza
            r5 = 1065353216(0x3f800000, float:1.0)
            float r1 = java.lang.Math.min(r1, r5)
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r1 = java.lang.Math.max(r5, r1)
            r5 = 1191181824(0x46fffe00, float:32767.0)
            float r1 = r1 * r5
            int r1 = (int) r1
            short r1 = (short) r1
            r5 = r1 & 255(0xff, float:3.57E-43)
            byte r5 = (byte) r5
            r4.put(r5)
            int r1 = r1 >> 8
            r1 = r1 & 255(0xff, float:3.57E-43)
            byte r1 = (byte) r1
            r4.put(r1)
            int r2 = r2 + r0
            goto L_0x00b9
        L_0x00e3:
            if (r2 >= r3) goto L_0x00f8
            r0 = 0
            r4.put(r0)
            byte r0 = r12.get(r2)
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r0 = r0 + -128
            byte r0 = (byte) r0
            r4.put(r0)
            int r2 = r2 + 1
            goto L_0x00e3
        L_0x00f8:
            int r0 = r12.limit()
            r12.position(r0)
            r4.flip()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcr.zze(java.nio.ByteBuffer):void");
    }

    public final zzcl zzi(zzcl zzcl) throws zzcm {
        int i = zzcl.zzd;
        if (i != 3) {
            if (i == 2) {
                return zzcl.zza;
            }
            if (!(i == 268435456 || i == 21 || i == 1342177280 || i == 22 || i == 1610612736 || i == 4)) {
                throw new zzcm("Unhandled input format:", zzcl);
            }
        }
        return new zzcl(zzcl.zzb, zzcl.zzc, 2);
    }
}
