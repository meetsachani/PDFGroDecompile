package com.google.android.gms.internal.ads;

public final class zzbap {
    private final zzbae zza;
    private final int zzb;
    private final int zzc;

    public zzbap(int i, int i2, int i3) {
        this.zzb = i;
        i2 = (i2 > 64 || i2 < 0) ? 64 : i2;
        if (i3 <= 0) {
            this.zzc = 1;
        } else {
            this.zzc = i3;
        }
        this.zza = new zzban(i2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00d3, code lost:
        r3.add(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00dc, code lost:
        if (r3.size() >= r1.zzb) goto L_0x00ef;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String zza(java.util.ArrayList r17, java.util.ArrayList r18) {
        /*
            r16 = this;
            r1 = r16
            r0 = r18
            r2 = 1
            com.google.android.gms.internal.ads.zzbao r3 = new com.google.android.gms.internal.ads.zzbao
            r3.<init>(r1)
            java.util.Collections.sort(r0, r3)
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
            r5 = 0
        L_0x0013:
            int r6 = r18.size()
            if (r5 >= r6) goto L_0x00ef
            java.lang.Object r6 = r0.get(r5)
            com.google.android.gms.internal.ads.zzbad r6 = (com.google.android.gms.internal.ads.zzbad) r6
            int r6 = r6.zze()
            r7 = r17
            java.lang.Object r6 = r7.get(r6)
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            java.text.Normalizer$Form r8 = java.text.Normalizer.Form.NFKC
            java.lang.String r6 = java.text.Normalizer.normalize(r6, r8)
            java.util.Locale r8 = java.util.Locale.US
            java.lang.String r6 = r6.toLowerCase(r8)
            java.lang.String r8 = "\n"
            java.lang.String[] r6 = r6.split(r8)
            int r8 = r6.length
            if (r8 != 0) goto L_0x0042
            goto L_0x00ec
        L_0x0042:
            r8 = 0
        L_0x0043:
            int r9 = r6.length
            if (r8 >= r9) goto L_0x00ec
            r9 = r6[r8]
            java.lang.String r10 = "'"
            boolean r10 = r9.contains(r10)
            if (r10 == 0) goto L_0x00a6
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r9)
            r11 = r2
            r12 = 0
        L_0x0057:
            int r13 = r11 + 2
            int r14 = r10.length()
            if (r13 > r14) goto L_0x009a
            char r14 = r10.charAt(r11)
            r15 = 39
            if (r14 != r15) goto L_0x0098
            int r12 = r11 + -1
            char r12 = r10.charAt(r12)
            r14 = 32
            if (r12 == r14) goto L_0x0094
            int r12 = r11 + 1
            char r15 = r10.charAt(r12)
            r4 = 115(0x73, float:1.61E-43)
            if (r15 == r4) goto L_0x0083
            char r4 = r10.charAt(r12)
            r12 = 83
            if (r4 != r12) goto L_0x0094
        L_0x0083:
            int r4 = r10.length()
            if (r13 == r4) goto L_0x008f
            char r4 = r10.charAt(r13)
            if (r4 != r14) goto L_0x0094
        L_0x008f:
            r10.insert(r11, r14)
            r11 = r13
            goto L_0x0097
        L_0x0094:
            r10.setCharAt(r11, r14)
        L_0x0097:
            r12 = r2
        L_0x0098:
            int r11 = r11 + r2
            goto L_0x0057
        L_0x009a:
            if (r12 == 0) goto L_0x00a1
            java.lang.String r4 = r10.toString()
            goto L_0x00a2
        L_0x00a1:
            r4 = 0
        L_0x00a2:
            if (r4 != 0) goto L_0x00a5
            goto L_0x00a6
        L_0x00a5:
            r9 = r4
        L_0x00a6:
            java.lang.String[] r4 = com.google.android.gms.internal.ads.zzbai.zzb(r9, r2)
            int r9 = r4.length
            int r10 = r1.zzc
            if (r9 >= r10) goto L_0x00b0
            goto L_0x00e9
        L_0x00b0:
            r9 = 0
        L_0x00b1:
            int r11 = r4.length
            if (r9 >= r11) goto L_0x00e0
            java.lang.String r11 = ""
            r12 = 0
        L_0x00b7:
            if (r12 >= r10) goto L_0x00d3
            int r13 = r9 + r12
            int r14 = r4.length
            if (r13 < r14) goto L_0x00bf
            goto L_0x00e0
        L_0x00bf:
            if (r12 <= 0) goto L_0x00c7
            java.lang.String r14 = " "
            java.lang.String r11 = r11.concat(r14)
        L_0x00c7:
            r13 = r4[r13]
            java.lang.String r13 = java.lang.String.valueOf(r13)
            java.lang.String r11 = r11.concat(r13)
            int r12 = r12 + r2
            goto L_0x00b7
        L_0x00d3:
            r3.add(r11)
            int r11 = r3.size()
            int r12 = r1.zzb
            if (r11 >= r12) goto L_0x00ef
            int r9 = r9 + r2
            goto L_0x00b1
        L_0x00e0:
            int r4 = r3.size()
            int r9 = r1.zzb
            if (r4 < r9) goto L_0x00e9
            goto L_0x00ef
        L_0x00e9:
            int r8 = r8 + r2
            goto L_0x0043
        L_0x00ec:
            int r5 = r5 + r2
            goto L_0x0013
        L_0x00ef:
            com.google.android.gms.internal.ads.zzbag r2 = new com.google.android.gms.internal.ads.zzbag
            r2.<init>()
            java.util.Iterator r0 = r3.iterator()
        L_0x00f8:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0118
            java.lang.Object r3 = r0.next()
            java.lang.String r3 = (java.lang.String) r3
            com.google.android.gms.internal.ads.zzbae r4 = r1.zza     // Catch:{ IOException -> 0x0110 }
            byte[] r3 = r4.zzb(r3)     // Catch:{ IOException -> 0x0110 }
            android.util.Base64OutputStream r4 = r2.zzb     // Catch:{ IOException -> 0x0110 }
            r4.write(r3)     // Catch:{ IOException -> 0x0110 }
            goto L_0x00f8
        L_0x0110:
            r0 = move-exception
            int r3 = com.google.android.gms.ads.internal.util.zze.zza
            java.lang.String r3 = "Error while writing hash to byteStream"
            com.google.android.gms.ads.internal.util.client.zzo.zzh(r3, r0)
        L_0x0118:
            java.lang.String r0 = r2.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbap.zza(java.util.ArrayList, java.util.ArrayList):java.lang.String");
    }
}
