package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.zzv;

public final class zzeaf implements zzfge {
    protected final Context zza;
    protected final String zzb;

    public zzeaf(Context context, String str, zzbvy zzbvy, int i) {
        this.zza = context;
        this.zzb = str;
    }

    /* renamed from: zzb */
    public final zzeae zza(zzead zzead) throws zzdwm {
        return zzc(zzead.zza, zzead.zzb, zzead.zzc, zzead.zzd, zzead.zze, zzv.zzD().elapsedRealtime());
    }

    /* JADX WARNING: type inference failed for: r11v11, types: [java.io.OutputStream, java.io.Closeable, java.io.BufferedOutputStream] */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x0229, code lost:
        throw new com.google.android.gms.internal.ads.zzdwm(1, "Received error HTTP response code: " + r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:?, code lost:
        r2 = new java.io.InputStreamReader(r4.getInputStream());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:?, code lost:
        com.google.android.gms.ads.internal.zzv.zzr();
        r0 = new java.lang.StringBuilder(8192);
        r3 = new char[2048];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0137, code lost:
        r5 = r2.read(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x013c, code lost:
        if (r5 == -1) goto L_0x0145;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x013e, code lost:
        r0.append(r3, 0, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0143, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0145, code lost:
        r0 = r0.toString();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:?, code lost:
        com.google.android.gms.common.util.IOUtils.closeQuietly((java.io.Closeable) r2);
        r9.zzg(r0);
        r7.zzc = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0155, code lost:
        if (android.text.TextUtils.isEmpty(r0) == false) goto L_0x0171;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0167, code lost:
        if (((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(com.google.android.gms.internal.ads.zzbde.zzfP)).booleanValue() == false) goto L_0x016a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0170, code lost:
        throw new com.google.android.gms.internal.ads.zzdwm(3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0171, code lost:
        r7.zzd = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - r23;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0185, code lost:
        r10 = r2;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.ads.zzeae zzc(java.lang.String r18, int r19, java.util.Map r20, byte[] r21, java.lang.String r22, long r23) throws com.google.android.gms.internal.ads.zzdwm {
        /*
            r17 = this;
            r1 = r17
            r0 = r18
            r2 = r21
            java.lang.String r3 = "Received error HTTP response code: "
            java.lang.String r4 = "AdRequestServiceImpl: Sending request: "
            java.lang.String r5 = "SDK version: "
            r6 = 1
            com.google.android.gms.internal.ads.zzeae r7 = new com.google.android.gms.internal.ads.zzeae     // Catch:{ IOException -> 0x0182 }
            r7.<init>()     // Catch:{ IOException -> 0x0182 }
            java.lang.String r15 = r1.zzb     // Catch:{ IOException -> 0x0182 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0182 }
            r8.<init>(r5)     // Catch:{ IOException -> 0x0182 }
            r8.append(r15)     // Catch:{ IOException -> 0x0182 }
            java.lang.String r5 = r8.toString()     // Catch:{ IOException -> 0x0182 }
            int r8 = com.google.android.gms.ads.internal.util.zze.zza     // Catch:{ IOException -> 0x0182 }
            com.google.android.gms.ads.internal.util.client.zzo.zzi(r5)     // Catch:{ IOException -> 0x0182 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0182 }
            r5.<init>(r4)     // Catch:{ IOException -> 0x0182 }
            r5.append(r0)     // Catch:{ IOException -> 0x0182 }
            java.lang.String r4 = r5.toString()     // Catch:{ IOException -> 0x0182 }
            com.google.android.gms.ads.internal.util.client.zzo.zze(r4)     // Catch:{ IOException -> 0x0182 }
            java.net.URL r4 = new java.net.URL     // Catch:{ IOException -> 0x0182 }
            r4.<init>(r0)     // Catch:{ IOException -> 0x0182 }
            java.util.HashMap r5 = new java.util.HashMap     // Catch:{ IOException -> 0x0182 }
            r5.<init>()     // Catch:{ IOException -> 0x0182 }
            r14 = 0
            r16 = r14
        L_0x0041:
            java.net.URLConnection r0 = r4.openConnection()     // Catch:{ IOException -> 0x0182 }
            r4 = r0
            java.net.HttpURLConnection r4 = (java.net.HttpURLConnection) r4     // Catch:{ IOException -> 0x0182 }
            com.google.android.gms.ads.internal.util.zzs r8 = com.google.android.gms.ads.internal.zzv.zzr()     // Catch:{ zzdwm -> 0x007e }
            android.content.Context r9 = r1.zza     // Catch:{ zzdwm -> 0x007e }
            r11 = 0
            r13 = 0
            r10 = r15
            r12 = r4
            r14 = r19
            r8.zzg(r9, r10, r11, r12, r13, r14)     // Catch:{ zzdwm -> 0x007e }
            java.util.Set r0 = r20.entrySet()     // Catch:{ zzdwm -> 0x007e }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ zzdwm -> 0x007e }
        L_0x005f:
            boolean r8 = r0.hasNext()     // Catch:{ zzdwm -> 0x007e }
            if (r8 == 0) goto L_0x0081
            java.lang.Object r8 = r0.next()     // Catch:{ zzdwm -> 0x007e }
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8     // Catch:{ zzdwm -> 0x007e }
            java.lang.Object r9 = r8.getKey()     // Catch:{ zzdwm -> 0x007e }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ zzdwm -> 0x007e }
            java.lang.Object r8 = r8.getValue()     // Catch:{ zzdwm -> 0x007e }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ zzdwm -> 0x007e }
            r4.addRequestProperty(r9, r8)     // Catch:{ zzdwm -> 0x007e }
            goto L_0x005f
        L_0x007b:
            r0 = move-exception
            goto L_0x024c
        L_0x007e:
            r0 = move-exception
            goto L_0x022a
        L_0x0081:
            boolean r0 = android.text.TextUtils.isEmpty(r22)     // Catch:{ zzdwm -> 0x007e }
            if (r0 != 0) goto L_0x008f
            java.lang.String r0 = "Content-Type"
            r8 = r22
            r4.setRequestProperty(r0, r8)     // Catch:{ zzdwm -> 0x007e }
            goto L_0x0091
        L_0x008f:
            r8 = r22
        L_0x0091:
            com.google.android.gms.ads.internal.util.client.zzl r9 = new com.google.android.gms.ads.internal.util.client.zzl     // Catch:{ zzdwm -> 0x007e }
            r10 = 0
            r9.<init>(r10)     // Catch:{ zzdwm -> 0x007e }
            r9.zzc(r4, r2)     // Catch:{ all -> 0x009b }
            goto L_0x00ab
        L_0x009b:
            r0 = move-exception
            r11 = r0
            java.lang.String r0 = "Network request logging failed."
            com.google.android.gms.ads.internal.util.client.zzo.zzh(r0, r11)     // Catch:{ zzdwm -> 0x007e }
            com.google.android.gms.internal.ads.zzbzs r0 = com.google.android.gms.ads.internal.zzv.zzp()     // Catch:{ zzdwm -> 0x007e }
            java.lang.String r12 = "HttpRequestFunction.logAdRequest"
            r0.zzv(r11, r12)     // Catch:{ zzdwm -> 0x007e }
        L_0x00ab:
            int r0 = r2.length     // Catch:{ zzdwm -> 0x007e }
            if (r0 <= 0) goto L_0x00cc
            r4.setDoOutput(r6)     // Catch:{ zzdwm -> 0x007e }
            r4.setFixedLengthStreamingMode(r0)     // Catch:{ zzdwm -> 0x007e }
            java.io.BufferedOutputStream r11 = new java.io.BufferedOutputStream     // Catch:{ all -> 0x00c7 }
            java.io.OutputStream r0 = r4.getOutputStream()     // Catch:{ all -> 0x00c7 }
            r11.<init>(r0)     // Catch:{ all -> 0x00c7 }
            r11.write(r2)     // Catch:{ all -> 0x00c4 }
            com.google.android.gms.common.util.IOUtils.closeQuietly((java.io.Closeable) r11)     // Catch:{ zzdwm -> 0x007e }
            goto L_0x00cc
        L_0x00c4:
            r0 = move-exception
            r10 = r11
            goto L_0x00c8
        L_0x00c7:
            r0 = move-exception
        L_0x00c8:
            com.google.android.gms.common.util.IOUtils.closeQuietly((java.io.Closeable) r10)     // Catch:{ zzdwm -> 0x007e }
            throw r0     // Catch:{ zzdwm -> 0x007e }
        L_0x00cc:
            int r0 = r4.getResponseCode()     // Catch:{ zzdwm -> 0x007e }
            java.util.Map r11 = r4.getHeaderFields()     // Catch:{ zzdwm -> 0x007e }
            java.util.Set r11 = r11.entrySet()     // Catch:{ zzdwm -> 0x007e }
            java.util.Iterator r11 = r11.iterator()     // Catch:{ zzdwm -> 0x007e }
        L_0x00dc:
            boolean r12 = r11.hasNext()     // Catch:{ zzdwm -> 0x007e }
            if (r12 == 0) goto L_0x010d
            java.lang.Object r12 = r11.next()     // Catch:{ zzdwm -> 0x007e }
            java.util.Map$Entry r12 = (java.util.Map.Entry) r12     // Catch:{ zzdwm -> 0x007e }
            java.lang.Object r13 = r12.getKey()     // Catch:{ zzdwm -> 0x007e }
            java.lang.String r13 = (java.lang.String) r13     // Catch:{ zzdwm -> 0x007e }
            java.lang.Object r12 = r12.getValue()     // Catch:{ zzdwm -> 0x007e }
            java.util.List r12 = (java.util.List) r12     // Catch:{ zzdwm -> 0x007e }
            boolean r14 = r5.containsKey(r13)     // Catch:{ zzdwm -> 0x007e }
            if (r14 == 0) goto L_0x0104
            java.lang.Object r13 = r5.get(r13)     // Catch:{ zzdwm -> 0x007e }
            java.util.List r13 = (java.util.List) r13     // Catch:{ zzdwm -> 0x007e }
            r13.addAll(r12)     // Catch:{ zzdwm -> 0x007e }
            goto L_0x00dc
        L_0x0104:
            java.util.ArrayList r14 = new java.util.ArrayList     // Catch:{ zzdwm -> 0x007e }
            r14.<init>(r12)     // Catch:{ zzdwm -> 0x007e }
            r5.put(r13, r14)     // Catch:{ zzdwm -> 0x007e }
            goto L_0x00dc
        L_0x010d:
            r9.zze(r4, r0)     // Catch:{ zzdwm -> 0x007e }
            r7.zza = r0     // Catch:{ zzdwm -> 0x007e }
            r7.zzb = r5     // Catch:{ zzdwm -> 0x007e }
            java.lang.String r11 = ""
            r7.zzc = r11     // Catch:{ zzdwm -> 0x007e }
            r11 = 200(0xc8, float:2.8E-43)
            r12 = 300(0x12c, float:4.2E-43)
            if (r0 < r11) goto L_0x018c
            if (r0 >= r12) goto L_0x018c
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch:{ all -> 0x0187 }
            java.io.InputStream r0 = r4.getInputStream()     // Catch:{ all -> 0x0187 }
            r2.<init>(r0)     // Catch:{ all -> 0x0187 }
            com.google.android.gms.ads.internal.zzv.zzr()     // Catch:{ all -> 0x0143 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x0143 }
            r3 = 8192(0x2000, float:1.14794E-41)
            r0.<init>(r3)     // Catch:{ all -> 0x0143 }
            r3 = 2048(0x800, float:2.87E-42)
            char[] r3 = new char[r3]     // Catch:{ all -> 0x0143 }
        L_0x0137:
            int r5 = r2.read(r3)     // Catch:{ all -> 0x0143 }
            r8 = -1
            if (r5 == r8) goto L_0x0145
            r10 = 0
            r0.append(r3, r10, r5)     // Catch:{ all -> 0x0143 }
            goto L_0x0137
        L_0x0143:
            r0 = move-exception
            goto L_0x0185
        L_0x0145:
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0143 }
            com.google.android.gms.common.util.IOUtils.closeQuietly((java.io.Closeable) r2)     // Catch:{ zzdwm -> 0x007e }
            r9.zzg(r0)     // Catch:{ zzdwm -> 0x007e }
            r7.zzc = r0     // Catch:{ zzdwm -> 0x007e }
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch:{ zzdwm -> 0x007e }
            if (r0 == 0) goto L_0x0171
            com.google.android.gms.internal.ads.zzbcv r0 = com.google.android.gms.internal.ads.zzbde.zzfP     // Catch:{ zzdwm -> 0x007e }
            com.google.android.gms.internal.ads.zzbdc r2 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ zzdwm -> 0x007e }
            java.lang.Object r0 = r2.zzb(r0)     // Catch:{ zzdwm -> 0x007e }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ zzdwm -> 0x007e }
            boolean r0 = r0.booleanValue()     // Catch:{ zzdwm -> 0x007e }
            if (r0 == 0) goto L_0x016a
            goto L_0x0171
        L_0x016a:
            com.google.android.gms.internal.ads.zzdwm r0 = new com.google.android.gms.internal.ads.zzdwm     // Catch:{ zzdwm -> 0x007e }
            r2 = 3
            r0.<init>(r2)     // Catch:{ zzdwm -> 0x007e }
            throw r0     // Catch:{ zzdwm -> 0x007e }
        L_0x0171:
            com.google.android.gms.common.util.Clock r0 = com.google.android.gms.ads.internal.zzv.zzD()     // Catch:{ zzdwm -> 0x007e }
            long r2 = r0.elapsedRealtime()     // Catch:{ zzdwm -> 0x007e }
            long r2 = r2 - r23
            r7.zzd = r2     // Catch:{ zzdwm -> 0x007e }
        L_0x017d:
            r4.disconnect()     // Catch:{ IOException -> 0x0182 }
            goto L_0x024a
        L_0x0182:
            r0 = move-exception
            goto L_0x0250
        L_0x0185:
            r10 = r2
            goto L_0x0188
        L_0x0187:
            r0 = move-exception
        L_0x0188:
            com.google.android.gms.common.util.IOUtils.closeQuietly((java.io.Closeable) r10)     // Catch:{ zzdwm -> 0x007e }
            throw r0     // Catch:{ zzdwm -> 0x007e }
        L_0x018c:
            r10 = 0
            if (r0 < r12) goto L_0x0203
            r9 = 400(0x190, float:5.6E-43)
            if (r0 >= r9) goto L_0x0203
            java.lang.String r0 = "Location"
            java.lang.String r0 = r4.getHeaderField(r0)     // Catch:{ zzdwm -> 0x007e }
            boolean r9 = android.text.TextUtils.isEmpty(r0)     // Catch:{ zzdwm -> 0x007e }
            if (r9 != 0) goto L_0x01f6
            com.google.android.gms.internal.ads.zzbcv r9 = com.google.android.gms.internal.ads.zzbde.zzig     // Catch:{ zzdwm -> 0x007e }
            com.google.android.gms.internal.ads.zzbdc r11 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ zzdwm -> 0x007e }
            java.lang.Object r9 = r11.zzb(r9)     // Catch:{ zzdwm -> 0x007e }
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch:{ zzdwm -> 0x007e }
            boolean r9 = r9.booleanValue()     // Catch:{ zzdwm -> 0x007e }
            if (r9 == 0) goto L_0x01c7
            java.net.URI r9 = new java.net.URI     // Catch:{ URISyntaxException -> 0x01bc }
            r9.<init>(r0)     // Catch:{ URISyntaxException -> 0x01bc }
            java.net.URL r0 = r9.toURL()     // Catch:{ URISyntaxException -> 0x01bc }
            r9 = r0
            goto L_0x01cc
        L_0x01bc:
            r0 = move-exception
            com.google.android.gms.internal.ads.zzdwm r2 = new com.google.android.gms.internal.ads.zzdwm     // Catch:{ zzdwm -> 0x007e }
            java.lang.String r3 = r0.getMessage()     // Catch:{ zzdwm -> 0x007e }
            r2.<init>(r6, r3, r0)     // Catch:{ zzdwm -> 0x007e }
            throw r2     // Catch:{ zzdwm -> 0x007e }
        L_0x01c7:
            java.net.URL r9 = new java.net.URL     // Catch:{ zzdwm -> 0x007e }
            r9.<init>(r0)     // Catch:{ zzdwm -> 0x007e }
        L_0x01cc:
            int r0 = r16 + 1
            com.google.android.gms.internal.ads.zzbcv r11 = com.google.android.gms.internal.ads.zzbde.zzfy     // Catch:{ zzdwm -> 0x007e }
            com.google.android.gms.internal.ads.zzbdc r12 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ zzdwm -> 0x007e }
            java.lang.Object r11 = r12.zzb(r11)     // Catch:{ zzdwm -> 0x007e }
            java.lang.Integer r11 = (java.lang.Integer) r11     // Catch:{ zzdwm -> 0x007e }
            int r11 = r11.intValue()     // Catch:{ zzdwm -> 0x007e }
            if (r0 > r11) goto L_0x01e9
            r4.disconnect()     // Catch:{ IOException -> 0x0182 }
            r16 = r0
            r4 = r9
            r14 = r10
            goto L_0x0041
        L_0x01e9:
            java.lang.String r0 = "Too many redirects."
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r0)     // Catch:{ zzdwm -> 0x007e }
            com.google.android.gms.internal.ads.zzdwm r0 = new com.google.android.gms.internal.ads.zzdwm     // Catch:{ zzdwm -> 0x007e }
            java.lang.String r2 = "Too many redirects"
            r0.<init>(r6, r2)     // Catch:{ zzdwm -> 0x007e }
            throw r0     // Catch:{ zzdwm -> 0x007e }
        L_0x01f6:
            java.lang.String r0 = "No location header to follow redirect."
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r0)     // Catch:{ zzdwm -> 0x007e }
            com.google.android.gms.internal.ads.zzdwm r0 = new com.google.android.gms.internal.ads.zzdwm     // Catch:{ zzdwm -> 0x007e }
            java.lang.String r2 = "No location header to follow redirect"
            r0.<init>(r6, r2)     // Catch:{ zzdwm -> 0x007e }
            throw r0     // Catch:{ zzdwm -> 0x007e }
        L_0x0203:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ zzdwm -> 0x007e }
            r2.<init>()     // Catch:{ zzdwm -> 0x007e }
            r2.append(r3)     // Catch:{ zzdwm -> 0x007e }
            r2.append(r0)     // Catch:{ zzdwm -> 0x007e }
            java.lang.String r2 = r2.toString()     // Catch:{ zzdwm -> 0x007e }
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r2)     // Catch:{ zzdwm -> 0x007e }
            com.google.android.gms.internal.ads.zzdwm r2 = new com.google.android.gms.internal.ads.zzdwm     // Catch:{ zzdwm -> 0x007e }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ zzdwm -> 0x007e }
            r5.<init>()     // Catch:{ zzdwm -> 0x007e }
            r5.append(r3)     // Catch:{ zzdwm -> 0x007e }
            r5.append(r0)     // Catch:{ zzdwm -> 0x007e }
            java.lang.String r0 = r5.toString()     // Catch:{ zzdwm -> 0x007e }
            r2.<init>(r6, r0)     // Catch:{ zzdwm -> 0x007e }
            throw r2     // Catch:{ zzdwm -> 0x007e }
        L_0x022a:
            com.google.android.gms.internal.ads.zzbcv r2 = com.google.android.gms.internal.ads.zzbde.zziI     // Catch:{ all -> 0x007b }
            com.google.android.gms.internal.ads.zzbdc r3 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x007b }
            java.lang.Object r2 = r3.zzb(r2)     // Catch:{ all -> 0x007b }
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch:{ all -> 0x007b }
            boolean r2 = r2.booleanValue()     // Catch:{ all -> 0x007b }
            if (r2 == 0) goto L_0x024b
            com.google.android.gms.common.util.Clock r0 = com.google.android.gms.ads.internal.zzv.zzD()     // Catch:{ all -> 0x007b }
            long r2 = r0.elapsedRealtime()     // Catch:{ all -> 0x007b }
            long r2 = r2 - r23
            r7.zzd = r2     // Catch:{ all -> 0x007b }
            goto L_0x017d
        L_0x024a:
            return r7
        L_0x024b:
            throw r0     // Catch:{ all -> 0x007b }
        L_0x024c:
            r4.disconnect()     // Catch:{ IOException -> 0x0182 }
            throw r0     // Catch:{ IOException -> 0x0182 }
        L_0x0250:
            java.lang.String r2 = r0.getMessage()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            int r3 = com.google.android.gms.ads.internal.util.zze.zza
            java.lang.String r3 = "Error while connecting to ad server: "
            java.lang.String r2 = r3.concat(r2)
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r2)
            com.google.android.gms.internal.ads.zzdwm r3 = new com.google.android.gms.internal.ads.zzdwm
            r3.<init>(r6, r2, r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzeaf.zzc(java.lang.String, int, java.util.Map, byte[], java.lang.String, long):com.google.android.gms.internal.ads.zzeae");
    }
}
