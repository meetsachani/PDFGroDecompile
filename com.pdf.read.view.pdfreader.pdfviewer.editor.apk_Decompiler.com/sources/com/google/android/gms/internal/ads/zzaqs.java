package com.google.android.gms.internal.ads;

public class zzaqs implements zzapw {
    protected final zzaqu zza;
    private final zzaqr zzb;

    public zzaqs(zzaqr zzaqr) {
        zzaqu zzaqu = new zzaqu(4096);
        this.zzb = zzaqr;
        this.zza = zzaqu;
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:64:0x013b */
    /* JADX WARNING: Missing exception handler attribute for start block: B:71:0x014d */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x01bc  */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x01cb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.android.gms.internal.ads.zzapz zza(com.google.android.gms.internal.ads.zzaqd r19) throws com.google.android.gms.internal.ads.zzaqm {
        /*
            r18 = this;
            r1 = r18
            r2 = r19
            java.lang.String r3 = "]"
            java.lang.String r4 = "Error occurred when closing InputStream"
            long r5 = android.os.SystemClock.elapsedRealtime()
        L_0x000c:
            java.util.Collections.emptyList()
            com.google.android.gms.internal.ads.zzapm r0 = r19.zzd()     // Catch:{ IOException -> 0x001a }
            if (r0 != 0) goto L_0x001d
            java.util.Map r0 = java.util.Collections.emptyMap()     // Catch:{ IOException -> 0x001a }
            goto L_0x003d
        L_0x001a:
            r0 = move-exception
            goto L_0x01b6
        L_0x001d:
            java.util.HashMap r8 = new java.util.HashMap     // Catch:{ IOException -> 0x001a }
            r8.<init>()     // Catch:{ IOException -> 0x001a }
            java.lang.String r9 = r0.zzb     // Catch:{ IOException -> 0x001a }
            if (r9 == 0) goto L_0x002b
            java.lang.String r10 = "If-None-Match"
            r8.put(r10, r9)     // Catch:{ IOException -> 0x001a }
        L_0x002b:
            long r9 = r0.zzd     // Catch:{ IOException -> 0x001a }
            r11 = 0
            int r0 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r0 <= 0) goto L_0x003c
            java.lang.String r0 = "If-Modified-Since"
            java.lang.String r9 = com.google.android.gms.internal.ads.zzara.zzc(r9)     // Catch:{ IOException -> 0x001a }
            r8.put(r0, r9)     // Catch:{ IOException -> 0x001a }
        L_0x003c:
            r0 = r8
        L_0x003d:
            com.google.android.gms.internal.ads.zzaqr r8 = r1.zzb     // Catch:{ IOException -> 0x001a }
            com.google.android.gms.internal.ads.zzarb r8 = r8.zza(r2, r0)     // Catch:{ IOException -> 0x001a }
            int r10 = r8.zzb()     // Catch:{ IOException -> 0x0069 }
            java.util.List r0 = r8.zzd()     // Catch:{ IOException -> 0x0069 }
            r9 = 304(0x130, float:4.26E-43)
            if (r10 != r9) goto L_0x010e
            long r9 = android.os.SystemClock.elapsedRealtime()     // Catch:{ IOException -> 0x0069 }
            long r15 = r9 - r5
            com.google.android.gms.internal.ads.zzapm r9 = r19.zzd()     // Catch:{ IOException -> 0x0069 }
            if (r9 != 0) goto L_0x006c
            com.google.android.gms.internal.ads.zzapz r9 = new com.google.android.gms.internal.ads.zzapz     // Catch:{ IOException -> 0x0069 }
            r13 = 0
            r14 = 1
            r12 = 304(0x130, float:4.26E-43)
            r11 = r9
            r17 = r0
            r11.<init>((int) r12, (byte[]) r13, (boolean) r14, (long) r15, (java.util.List) r17)     // Catch:{ IOException -> 0x0069 }
            goto L_0x010d
        L_0x0069:
            r0 = move-exception
            goto L_0x01b4
        L_0x006c:
            java.util.TreeSet r10 = new java.util.TreeSet     // Catch:{ IOException -> 0x0069 }
            java.util.Comparator r11 = java.lang.String.CASE_INSENSITIVE_ORDER     // Catch:{ IOException -> 0x0069 }
            r10.<init>(r11)     // Catch:{ IOException -> 0x0069 }
            boolean r11 = r0.isEmpty()     // Catch:{ IOException -> 0x0069 }
            if (r11 != 0) goto L_0x0091
            java.util.Iterator r11 = r0.iterator()     // Catch:{ IOException -> 0x0069 }
        L_0x007d:
            boolean r12 = r11.hasNext()     // Catch:{ IOException -> 0x0069 }
            if (r12 == 0) goto L_0x0091
            java.lang.Object r12 = r11.next()     // Catch:{ IOException -> 0x0069 }
            com.google.android.gms.internal.ads.zzapv r12 = (com.google.android.gms.internal.ads.zzapv) r12     // Catch:{ IOException -> 0x0069 }
            java.lang.String r12 = r12.zza()     // Catch:{ IOException -> 0x0069 }
            r10.add(r12)     // Catch:{ IOException -> 0x0069 }
            goto L_0x007d
        L_0x0091:
            java.util.ArrayList r14 = new java.util.ArrayList     // Catch:{ IOException -> 0x0069 }
            r14.<init>(r0)     // Catch:{ IOException -> 0x0069 }
            java.util.List r0 = r9.zzh     // Catch:{ IOException -> 0x0069 }
            if (r0 == 0) goto L_0x00c0
            boolean r0 = r0.isEmpty()     // Catch:{ IOException -> 0x0069 }
            if (r0 != 0) goto L_0x00fd
            java.util.List r0 = r9.zzh     // Catch:{ IOException -> 0x0069 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ IOException -> 0x0069 }
        L_0x00a6:
            boolean r11 = r0.hasNext()     // Catch:{ IOException -> 0x0069 }
            if (r11 == 0) goto L_0x00fd
            java.lang.Object r11 = r0.next()     // Catch:{ IOException -> 0x0069 }
            com.google.android.gms.internal.ads.zzapv r11 = (com.google.android.gms.internal.ads.zzapv) r11     // Catch:{ IOException -> 0x0069 }
            java.lang.String r12 = r11.zza()     // Catch:{ IOException -> 0x0069 }
            boolean r12 = r10.contains(r12)     // Catch:{ IOException -> 0x0069 }
            if (r12 != 0) goto L_0x00a6
            r14.add(r11)     // Catch:{ IOException -> 0x0069 }
            goto L_0x00a6
        L_0x00c0:
            java.util.Map r0 = r9.zzg     // Catch:{ IOException -> 0x0069 }
            boolean r0 = r0.isEmpty()     // Catch:{ IOException -> 0x0069 }
            if (r0 != 0) goto L_0x00fd
            java.util.Map r0 = r9.zzg     // Catch:{ IOException -> 0x0069 }
            java.util.Set r0 = r0.entrySet()     // Catch:{ IOException -> 0x0069 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ IOException -> 0x0069 }
        L_0x00d2:
            boolean r11 = r0.hasNext()     // Catch:{ IOException -> 0x0069 }
            if (r11 == 0) goto L_0x00fd
            java.lang.Object r11 = r0.next()     // Catch:{ IOException -> 0x0069 }
            java.util.Map$Entry r11 = (java.util.Map.Entry) r11     // Catch:{ IOException -> 0x0069 }
            java.lang.Object r12 = r11.getKey()     // Catch:{ IOException -> 0x0069 }
            boolean r12 = r10.contains(r12)     // Catch:{ IOException -> 0x0069 }
            if (r12 != 0) goto L_0x00d2
            com.google.android.gms.internal.ads.zzapv r12 = new com.google.android.gms.internal.ads.zzapv     // Catch:{ IOException -> 0x0069 }
            java.lang.Object r13 = r11.getKey()     // Catch:{ IOException -> 0x0069 }
            java.lang.String r13 = (java.lang.String) r13     // Catch:{ IOException -> 0x0069 }
            java.lang.Object r11 = r11.getValue()     // Catch:{ IOException -> 0x0069 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ IOException -> 0x0069 }
            r12.<init>(r13, r11)     // Catch:{ IOException -> 0x0069 }
            r14.add(r12)     // Catch:{ IOException -> 0x0069 }
            goto L_0x00d2
        L_0x00fd:
            com.google.android.gms.internal.ads.zzapz r0 = new com.google.android.gms.internal.ads.zzapz     // Catch:{ IOException -> 0x0069 }
            byte[] r13 = r9.zza     // Catch:{ IOException -> 0x0069 }
            r9 = 1
            r12 = 304(0x130, float:4.26E-43)
            r11 = r0
            r10 = r14
            r14 = r9
            r17 = r10
            r11.<init>((int) r12, (byte[]) r13, (boolean) r14, (long) r15, (java.util.List) r17)     // Catch:{ IOException -> 0x0069 }
            r9 = r0
        L_0x010d:
            return r9
        L_0x010e:
            java.io.InputStream r9 = r8.zzc()     // Catch:{ IOException -> 0x0069 }
            r11 = 0
            if (r9 == 0) goto L_0x0159
            int r12 = r8.zza()     // Catch:{ IOException -> 0x0069 }
            com.google.android.gms.internal.ads.zzaqu r13 = r1.zza     // Catch:{ IOException -> 0x0069 }
            com.google.android.gms.internal.ads.zzarh r14 = new com.google.android.gms.internal.ads.zzarh     // Catch:{ IOException -> 0x0069 }
            r14.<init>(r13, r12)     // Catch:{ IOException -> 0x0069 }
            r12 = 1024(0x400, float:1.435E-42)
            byte[] r12 = r13.zzb(r12)     // Catch:{ all -> 0x0147 }
        L_0x0126:
            int r15 = r9.read(r12)     // Catch:{ all -> 0x0131 }
            r7 = -1
            if (r15 == r7) goto L_0x0133
            r14.write(r12, r11, r15)     // Catch:{ all -> 0x0131 }
            goto L_0x0126
        L_0x0131:
            r0 = move-exception
            goto L_0x0149
        L_0x0133:
            byte[] r7 = r14.toByteArray()     // Catch:{ all -> 0x0131 }
            r9.close()     // Catch:{ IOException -> 0x013b }
            goto L_0x0140
        L_0x013b:
            java.lang.Object[] r9 = new java.lang.Object[r11]     // Catch:{ IOException -> 0x0069 }
            com.google.android.gms.internal.ads.zzaqp.zzd(r4, r9)     // Catch:{ IOException -> 0x0069 }
        L_0x0140:
            r13.zza(r12)     // Catch:{ IOException -> 0x0069 }
            r14.close()     // Catch:{ IOException -> 0x0069 }
            goto L_0x015b
        L_0x0147:
            r0 = move-exception
            r12 = 0
        L_0x0149:
            r9.close()     // Catch:{ IOException -> 0x014d }
            goto L_0x0152
        L_0x014d:
            java.lang.Object[] r7 = new java.lang.Object[r11]     // Catch:{ IOException -> 0x0069 }
            com.google.android.gms.internal.ads.zzaqp.zzd(r4, r7)     // Catch:{ IOException -> 0x0069 }
        L_0x0152:
            r13.zza(r12)     // Catch:{ IOException -> 0x0069 }
            r14.close()     // Catch:{ IOException -> 0x0069 }
            throw r0     // Catch:{ IOException -> 0x0069 }
        L_0x0159:
            byte[] r7 = new byte[r11]     // Catch:{ IOException -> 0x0069 }
        L_0x015b:
            long r11 = android.os.SystemClock.elapsedRealtime()     // Catch:{ IOException -> 0x0178 }
            long r11 = r11 - r5
            boolean r9 = com.google.android.gms.internal.ads.zzaqp.zzb     // Catch:{ IOException -> 0x0178 }
            if (r9 != 0) goto L_0x016a
            r13 = 3000(0xbb8, double:1.482E-320)
            int r9 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r9 <= 0) goto L_0x0193
        L_0x016a:
            java.lang.String r9 = "HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]"
            java.lang.Long r11 = java.lang.Long.valueOf(r11)     // Catch:{ IOException -> 0x0178 }
            if (r7 == 0) goto L_0x017a
            int r12 = r7.length     // Catch:{ IOException -> 0x0178 }
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)     // Catch:{ IOException -> 0x0178 }
            goto L_0x017c
        L_0x0178:
            r0 = move-exception
            goto L_0x01b2
        L_0x017a:
            java.lang.String r12 = "null"
        L_0x017c:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r10)     // Catch:{ IOException -> 0x0178 }
            com.google.android.gms.internal.ads.zzapr r14 = r19.zzy()     // Catch:{ IOException -> 0x0178 }
            int r14 = r14.zza()     // Catch:{ IOException -> 0x0178 }
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ IOException -> 0x0178 }
            java.lang.Object[] r11 = new java.lang.Object[]{r2, r11, r12, r13, r14}     // Catch:{ IOException -> 0x0178 }
            com.google.android.gms.internal.ads.zzaqp.zza(r9, r11)     // Catch:{ IOException -> 0x0178 }
        L_0x0193:
            r9 = 200(0xc8, float:2.8E-43)
            if (r10 < r9) goto L_0x01ac
            r9 = 299(0x12b, float:4.19E-43)
            if (r10 > r9) goto L_0x01ac
            com.google.android.gms.internal.ads.zzapz r17 = new com.google.android.gms.internal.ads.zzapz     // Catch:{ IOException -> 0x0178 }
            long r11 = android.os.SystemClock.elapsedRealtime()     // Catch:{ IOException -> 0x0178 }
            long r13 = r11 - r5
            r12 = 0
            r9 = r17
            r11 = r7
            r15 = r0
            r9.<init>((int) r10, (byte[]) r11, (boolean) r12, (long) r13, (java.util.List) r15)     // Catch:{ IOException -> 0x0178 }
            return r17
        L_0x01ac:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ IOException -> 0x0178 }
            r0.<init>()     // Catch:{ IOException -> 0x0178 }
            throw r0     // Catch:{ IOException -> 0x0178 }
        L_0x01b2:
            r9 = r7
            goto L_0x01b8
        L_0x01b4:
            r9 = 0
            goto L_0x01b8
        L_0x01b6:
            r8 = 0
            goto L_0x01b4
        L_0x01b8:
            boolean r7 = r0 instanceof java.net.SocketTimeoutException
            if (r7 == 0) goto L_0x01cb
            com.google.android.gms.internal.ads.zzarf r0 = new com.google.android.gms.internal.ads.zzarf
            com.google.android.gms.internal.ads.zzaql r7 = new com.google.android.gms.internal.ads.zzaql
            r7.<init>()
            java.lang.String r8 = "socket"
            r9 = 0
            r0.<init>(r8, r7, r9)
        L_0x01c9:
            r7 = r0
            goto L_0x0233
        L_0x01cb:
            boolean r7 = r0 instanceof java.net.MalformedURLException
            if (r7 != 0) goto L_0x0288
            if (r8 == 0) goto L_0x0282
            int r0 = r8.zzb()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            java.lang.String r10 = r19.zzk()
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r10}
            java.lang.String r10 = "Unexpected response code %d for %s"
            com.google.android.gms.internal.ads.zzaqp.zzb(r10, r7)
            if (r9 == 0) goto L_0x0225
            java.util.List r13 = r8.zzd()
            com.google.android.gms.internal.ads.zzapz r14 = new com.google.android.gms.internal.ads.zzapz
            long r7 = android.os.SystemClock.elapsedRealtime()
            long r11 = r7 - r5
            r10 = 0
            r7 = r14
            r8 = r0
            r7.<init>((int) r8, (byte[]) r9, (boolean) r10, (long) r11, (java.util.List) r13)
            r7 = 401(0x191, float:5.62E-43)
            if (r0 == r7) goto L_0x0217
            r7 = 403(0x193, float:5.65E-43)
            if (r0 != r7) goto L_0x0203
            goto L_0x0217
        L_0x0203:
            r2 = 400(0x190, float:5.6E-43)
            if (r0 < r2) goto L_0x0211
            r2 = 499(0x1f3, float:6.99E-43)
            if (r0 > r2) goto L_0x0211
            com.google.android.gms.internal.ads.zzapq r0 = new com.google.android.gms.internal.ads.zzapq
            r0.<init>(r14)
            throw r0
        L_0x0211:
            com.google.android.gms.internal.ads.zzaqk r0 = new com.google.android.gms.internal.ads.zzaqk
            r0.<init>(r14)
            throw r0
        L_0x0217:
            com.google.android.gms.internal.ads.zzarf r0 = new com.google.android.gms.internal.ads.zzarf
            com.google.android.gms.internal.ads.zzapl r7 = new com.google.android.gms.internal.ads.zzapl
            r7.<init>(r14)
            java.lang.String r8 = "auth"
            r9 = 0
            r0.<init>(r8, r7, r9)
            goto L_0x01c9
        L_0x0225:
            r9 = 0
            com.google.android.gms.internal.ads.zzarf r0 = new com.google.android.gms.internal.ads.zzarf
            com.google.android.gms.internal.ads.zzapy r7 = new com.google.android.gms.internal.ads.zzapy
            r7.<init>()
            java.lang.String r8 = "network"
            r0.<init>(r8, r7, r9)
            goto L_0x01c9
        L_0x0233:
            com.google.android.gms.internal.ads.zzapr r0 = r19.zzy()
            int r8 = r19.zzb()
            com.google.android.gms.internal.ads.zzaqm r9 = r7.zzb     // Catch:{ zzaqm -> 0x0262 }
            r0.zzc(r9)     // Catch:{ zzaqm -> 0x0262 }
            java.lang.String r0 = r7.zza
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r0)
            java.lang.String r0 = "-retry [timeout="
            r7.append(r0)
            r7.append(r8)
            r7.append(r3)
            java.lang.String r0 = r7.toString()
            r2.zzm(r0)
            goto L_0x000c
        L_0x0262:
            r0 = move-exception
            java.lang.String r4 = r7.zza
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r4)
            java.lang.String r4 = "-timeout-giveup [timeout="
            r5.append(r4)
            r5.append(r8)
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            r2.zzm(r3)
            throw r0
        L_0x0282:
            com.google.android.gms.internal.ads.zzaqa r2 = new com.google.android.gms.internal.ads.zzaqa
            r2.<init>(r0)
            throw r2
        L_0x0288:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.String r2 = r19.zzk()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r4 = "Bad URL "
            java.lang.String r2 = r4.concat(r2)
            r3.<init>(r2, r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaqs.zza(com.google.android.gms.internal.ads.zzaqd):com.google.android.gms.internal.ads.zzapz");
    }
}
