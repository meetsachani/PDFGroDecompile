package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.zze;
import java.io.File;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public final class zzcdq extends zzcdn {
    public static final /* synthetic */ int zzd = 0;
    private static final Set zze = Collections.synchronizedSet(new HashSet());
    private static final DecimalFormat zzf = new DecimalFormat("#,###");
    private File zzg;
    private boolean zzh;

    public zzcdq(zzccb zzccb) {
        super(zzccb);
        File cacheDir = this.zza.getCacheDir();
        if (cacheDir == null) {
            int i = zze.zza;
            zzo.zzj("Context.getCacheDir() returned null");
            return;
        }
        File file = new File(zzfqt.zza(zzfqs.zza(), cacheDir, "admobVideoStreams"));
        this.zzg = file;
        if (!file.isDirectory() && !this.zzg.mkdirs()) {
            String valueOf = String.valueOf(this.zzg.getAbsolutePath());
            int i2 = zze.zza;
            zzo.zzj("Could not create preload cache directory at ".concat(valueOf));
            this.zzg = null;
        } else if (!this.zzg.setReadable(true, false) || !this.zzg.setExecutable(true, false)) {
            String valueOf2 = String.valueOf(this.zzg.getAbsolutePath());
            int i3 = zze.zza;
            zzo.zzj("Could not set cache file permissions at ".concat(valueOf2));
            this.zzg = null;
        }
    }

    private final File zza(File file) {
        return new File(zzfqt.zza(zzfqs.zza(), this.zzg, String.valueOf(file.getName()).concat(".done")));
    }

    public final void zzf() {
        this.zzh = true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:?, code lost:
        r1 = new com.google.android.gms.internal.ads.zzcdh(r30, r31, r4, r26, r7, false);
        r15.post(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x02be, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x02bf, code lost:
        r1 = r28;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x02c3, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x02c5, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x02c6, code lost:
        r28 = r14;
        r24 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x02cb, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x02cd, code lost:
        r22 = r0;
        r25 = r2;
        r26 = r3;
        r27 = r4;
        r21 = r5;
        r29 = r7;
        r28 = r14;
        r24 = r15;
        r14 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x02de, code lost:
        r6 = r14;
        r1 = r20;
        r5 = r21;
        r0 = r22;
        r15 = r24;
        r2 = r25;
        r3 = r26;
        r4 = r27;
        r14 = r28;
        r7 = r29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x02f3, code lost:
        r28 = r14;
        r24 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x0300, code lost:
        throw new java.io.IOException("abort requested");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x0301, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x0304, code lost:
        r11 = r19;
        r1 = r28;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x0308, code lost:
        r2 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x030b, code lost:
        r28 = r14;
        r24 = r15;
        r15 = "downloadTimeout";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:?, code lost:
        r11 = "Timeout exceeded. Limit: " + java.lang.Long.toString(r10) + " sec";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x0332, code lost:
        throw new java.io.IOException("stream cache time limit exceeded");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x0333, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x0336, code lost:
        r2 = r11;
        r11 = r19;
        r1 = r28;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x033d, code lost:
        r28 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x0341, code lost:
        r28 = r14;
        r24 = r15;
        r15 = "sizeExceeded";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:?, code lost:
        r11 = "File too big for full file cache. Size: " + java.lang.Integer.toString(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x0365, code lost:
        throw new java.io.IOException("stream cache file size limit exceeded");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x0366, code lost:
        r28 = r14;
        r24 = r15;
        r14 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:?, code lost:
        r19.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x0373, code lost:
        if (com.google.android.gms.ads.internal.util.client.zzo.zzm(3) == false) goto L_0x0396;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x0375, code lost:
        com.google.android.gms.ads.internal.util.client.zzo.zze("Preloaded " + r14.format((long) r3) + " bytes from " + r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x0396, code lost:
        r12.setReadable(true, false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x039f, code lost:
        if (r13.isFile() == false) goto L_0x03a9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x03a1, code lost:
        r13.setLastModified(java.lang.System.currentTimeMillis());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:?, code lost:
        r13.createNewFile();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:?, code lost:
        zzh(r9, r12.getAbsolutePath(), r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x03b5, code lost:
        r1 = r28;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:?, code lost:
        zze.remove(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x03ba, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x03bc, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x03c0, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x03c1, code lost:
        r1 = r14;
        r24 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x03c7, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x03c8, code lost:
        r19 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x03cd, code lost:
        r11 = r19;
        r15 = r24;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x03d3, code lost:
        r15 = r15;
        r2 = null;
        r11 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x03d9, code lost:
        if ((r0 instanceof java.lang.RuntimeException) != false) goto L_0x03db;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x03db, code lost:
        com.google.android.gms.ads.internal.zzv.zzp().zzw(r0, "VideoStreamFullFileCache.preload");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:?, code lost:
        r11.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:163:0x03e9, code lost:
        if (r8.zzh == false) goto L_0x03f9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x03eb, code lost:
        r0 = oOOO0O0O.o000ooo0.OooOOO0.OooO00o("Preload aborted for URL \"", r9, "\"");
        r3 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x03f9, code lost:
        r3 = oOOO0O0O.o000ooo0.OooOOO0.OooO00o("Preload failed for URL \"", r9, "\"");
        r4 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzk(r3, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:170:0x0412, code lost:
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Could not delete partial cache file at ".concat(java.lang.String.valueOf(r12.getAbsolutePath())));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:171:0x0423, code lost:
        zzg(r9, r12.getAbsolutePath(), r15, r2);
        zze.remove(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:199:?, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0113, code lost:
        r15 = "error";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:?, code lost:
        r1 = com.google.android.gms.internal.ads.zzfrf.zza().zzn(new com.google.android.gms.internal.ads.zzcdp(r9), 265, -1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0127, code lost:
        if ((r1 instanceof java.net.HttpURLConnection) == false) goto L_0x017c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0129, code lost:
        r2 = r1.getResponseCode();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x012f, code lost:
        if (r2 >= 400) goto L_0x0132;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0132, code lost:
        r15 = "badUrl";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0167, code lost:
        throw new java.io.IOException("HTTP status code " + r2 + " at " + r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0168, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x016b, code lost:
        r2 = "HTTP request failed. Code: " + java.lang.Integer.toString(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x016c, code lost:
        r1 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x016f, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0172, code lost:
        r2 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0174, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0175, code lost:
        r1 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:?, code lost:
        r7 = r1.getContentLength();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0180, code lost:
        if (r7 >= 0) goto L_0x01a5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0182, code lost:
        r1 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Stream cache aborted, missing content-length header at " + r9);
        zzg(r9, r12.getAbsolutePath(), "contentLengthMissing", (java.lang.String) null);
        r3.remove(r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x01a4, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x01a5, code lost:
        r6 = zzf;
        r2 = r6.format((long) r7);
        r5 = ((java.lang.Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(com.google.android.gms.internal.ads.zzbde.zzt)).intValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x01bc, code lost:
        if (r7 <= r5) goto L_0x01fa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x01be, code lost:
        r1 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Content length " + r2 + " exceeds limit at " + r9);
        zzg(r9, r12.getAbsolutePath(), "sizeExceeded", "File too big for full file cache. Size: " + r2);
        r3.remove(r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x01f9, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x01fa, code lost:
        r3 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zze("Caching " + r2 + " bytes from " + r9);
        r4 = java.nio.channels.Channels.newChannel(r1.getInputStream());
        r3 = new java.io.FileOutputStream(r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:?, code lost:
        r2 = r3.getChannel();
        r1 = java.nio.ByteBuffer.allocate(1048576);
        r16 = com.google.android.gms.ads.internal.zzv.zzD();
        r17 = r16.currentTimeMillis();
        r0 = new com.google.android.gms.ads.internal.util.zzbx(((java.lang.Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(com.google.android.gms.internal.ads.zzbde.zzQ)).longValue());
        r10 = ((java.lang.Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(com.google.android.gms.internal.ads.zzbde.zzP)).longValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x025c, code lost:
        r19 = r3;
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:?, code lost:
        r20 = r4.read(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0263, code lost:
        if (r20 < 0) goto L_0x0366;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0265, code lost:
        r3 = r3 + r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x0267, code lost:
        if (r3 > r5) goto L_0x0341;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:?, code lost:
        r1.flip();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x0270, code lost:
        if (r2.write(r1) > 0) goto L_0x033d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x0272, code lost:
        r1.clear();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x0281, code lost:
        if ((r16.currentTimeMillis() - r17) > (1000 * r10)) goto L_0x030b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x0283, code lost:
        r20 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x0287, code lost:
        if (r8.zzh != false) goto L_0x02f3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x028d, code lost:
        if (r0.zzb() == false) goto L_0x02cd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x028f, code lost:
        r21 = r12.getAbsolutePath();
        r22 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0299, code lost:
        r24 = r15;
        r15 = com.google.android.gms.ads.internal.util.client.zzf.zza;
        r1 = r1;
        r25 = r2;
        r26 = r3;
        r27 = r4;
        r4 = r21;
        r21 = r5;
        r28 = r14;
        r14 = r6;
        r29 = r7;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:143:0x03ac */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x02be A[Catch:{ IOException -> 0x02c3, RuntimeException -> 0x02be }, ExcHandler: RuntimeException (e java.lang.RuntimeException), PHI: r24 r28 
      PHI: (r24v7 java.lang.String) = (r24v4 java.lang.String), (r24v4 java.lang.String), (r24v4 java.lang.String), (r24v4 java.lang.String), (r24v4 java.lang.String), (r24v12 java.lang.String), (r24v14 java.lang.String) binds: [B:134:0x036b, B:143:0x03ac, B:144:?, B:141:0x03a9, B:142:?, B:87:0x0269, B:99:0x02b7] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r28v4 java.lang.String) = (r28v1 java.lang.String), (r28v1 java.lang.String), (r28v1 java.lang.String), (r28v1 java.lang.String), (r28v1 java.lang.String), (r28v11 java.lang.String), (r28v13 java.lang.String) binds: [B:134:0x036b, B:143:0x03ac, B:144:?, B:141:0x03a9, B:142:?, B:87:0x0269, B:99:0x02b7] A[DONT_GENERATE, DONT_INLINE], Splitter:B:99:0x02b7] */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x03db  */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x03eb  */
    /* JADX WARNING: Removed duplicated region for block: B:165:0x03f9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean zzt(java.lang.String r31) {
        /*
            r30 = this;
            r8 = r30
            r9 = r31
            r0 = 1
            java.io.File r1 = r8.zzg
            r10 = 0
            r11 = 0
            if (r1 == 0) goto L_0x0433
        L_0x000b:
            java.io.File r1 = r8.zzg
            if (r1 != 0) goto L_0x0011
            r4 = r10
            goto L_0x002b
        L_0x0011:
            java.io.File[] r1 = r1.listFiles()
            int r2 = r1.length
            r3 = r10
            r4 = r3
        L_0x0018:
            if (r3 >= r2) goto L_0x002b
            r5 = r1[r3]
            java.lang.String r5 = r5.getName()
            java.lang.String r6 = ".done"
            boolean r5 = r5.endsWith(r6)
            if (r5 != 0) goto L_0x0029
            int r4 = r4 + r0
        L_0x0029:
            int r3 = r3 + r0
            goto L_0x0018
        L_0x002b:
            com.google.android.gms.internal.ads.zzbcv r1 = com.google.android.gms.internal.ads.zzbde.zzs
            com.google.android.gms.internal.ads.zzbdc r2 = com.google.android.gms.ads.internal.client.zzbd.zzc()
            java.lang.Object r1 = r2.zzb(r1)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            if (r4 <= r1) goto L_0x0090
            java.io.File r1 = r8.zzg
            if (r1 != 0) goto L_0x0042
            goto L_0x0083
        L_0x0042:
            java.io.File[] r1 = r1.listFiles()
            int r2 = r1.length
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r5 = r10
            r6 = r11
        L_0x004e:
            if (r5 >= r2) goto L_0x006a
            r7 = r1[r5]
            java.lang.String r12 = r7.getName()
            java.lang.String r13 = ".done"
            boolean r12 = r12.endsWith(r13)
            if (r12 != 0) goto L_0x0068
            long r12 = r7.lastModified()
            int r14 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r14 >= 0) goto L_0x0068
            r6 = r7
            r3 = r12
        L_0x0068:
            int r5 = r5 + r0
            goto L_0x004e
        L_0x006a:
            if (r6 == 0) goto L_0x0080
            boolean r1 = r6.delete()
            java.io.File r2 = r8.zza(r6)
            boolean r3 = r2.isFile()
            if (r3 == 0) goto L_0x0081
            boolean r2 = r2.delete()
            r1 = r1 & r2
            goto L_0x0081
        L_0x0080:
            r1 = r10
        L_0x0081:
            if (r1 != 0) goto L_0x000b
        L_0x0083:
            int r0 = com.google.android.gms.ads.internal.util.zze.zza
            java.lang.String r0 = "Unable to expire stream cache"
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r0)
            java.lang.String r0 = "expireFailed"
            r8.zzg(r9, r11, r0, r11)
            return r10
        L_0x0090:
            java.lang.String r1 = com.google.android.gms.ads.internal.util.client.zzf.zzk(r31)
            java.io.File r12 = new java.io.File
            com.google.android.gms.internal.ads.zzfqu r2 = com.google.android.gms.internal.ads.zzfqs.zza()
            java.io.File r3 = r8.zzg
            java.lang.String r1 = com.google.android.gms.internal.ads.zzfqt.zza(r2, r3, r1)
            r12.<init>(r1)
            java.io.File r13 = r8.zza(r12)
            boolean r1 = r12.isFile()
            if (r1 == 0) goto L_0x00d0
            boolean r1 = r13.isFile()
            if (r1 != 0) goto L_0x00b4
            goto L_0x00d0
        L_0x00b4:
            long r1 = r12.length()
            int r1 = (int) r1
            java.lang.String r2 = java.lang.String.valueOf(r31)
            int r3 = com.google.android.gms.ads.internal.util.zze.zza
            java.lang.String r3 = "Stream cache hit at "
            java.lang.String r2 = r3.concat(r2)
            com.google.android.gms.ads.internal.util.client.zzo.zze(r2)
            java.lang.String r2 = r12.getAbsolutePath()
            r8.zzh(r9, r2, r1)
            return r0
        L_0x00d0:
            java.io.File r1 = r8.zzg
            java.lang.String r1 = r1.getAbsolutePath()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = java.lang.String.valueOf(r31)
            java.util.Set r3 = zze
            java.lang.String r14 = r1.concat(r2)
            monitor-enter(r3)
            boolean r1 = r3.contains(r14)     // Catch:{ all -> 0x010c }
            if (r1 == 0) goto L_0x010f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x010c }
            r0.<init>()     // Catch:{ all -> 0x010c }
            java.lang.String r1 = "Stream cache already in progress at "
            r0.append(r1)     // Catch:{ all -> 0x010c }
            r0.append(r9)     // Catch:{ all -> 0x010c }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x010c }
            int r1 = com.google.android.gms.ads.internal.util.zze.zza     // Catch:{ all -> 0x010c }
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r0)     // Catch:{ all -> 0x010c }
            java.lang.String r0 = r12.getAbsolutePath()     // Catch:{ all -> 0x010c }
            java.lang.String r1 = "inProgress"
            r8.zzg(r9, r0, r1, r11)     // Catch:{ all -> 0x010c }
            monitor-exit(r3)     // Catch:{ all -> 0x010c }
            return r10
        L_0x010c:
            r0 = move-exception
            goto L_0x0431
        L_0x010f:
            r3.add(r14)     // Catch:{ all -> 0x010c }
            monitor-exit(r3)     // Catch:{ all -> 0x010c }
            java.lang.String r15 = "error"
            com.google.android.gms.internal.ads.zzfrr r1 = com.google.android.gms.internal.ads.zzfrf.zza()     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            com.google.android.gms.internal.ads.zzcdp r2 = new com.google.android.gms.internal.ads.zzcdp     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            r2.<init>(r9)     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            r4 = 265(0x109, float:3.71E-43)
            r5 = -1
            java.net.HttpURLConnection r1 = r1.zzn(r2, r4, r5)     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            boolean r2 = r1 instanceof java.net.HttpURLConnection     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            if (r2 == 0) goto L_0x017c
            int r2 = r1.getResponseCode()     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            r4 = 400(0x190, float:5.6E-43)
            if (r2 >= r4) goto L_0x0132
            goto L_0x017c
        L_0x0132:
            java.lang.String r15 = "badUrl"
            java.lang.String r0 = java.lang.Integer.toString(r2)     // Catch:{ IOException -> 0x0171, RuntimeException -> 0x016f }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0171, RuntimeException -> 0x016f }
            r1.<init>()     // Catch:{ IOException -> 0x0171, RuntimeException -> 0x016f }
            java.lang.String r3 = "HTTP request failed. Code: "
            r1.append(r3)     // Catch:{ IOException -> 0x0171, RuntimeException -> 0x016f }
            r1.append(r0)     // Catch:{ IOException -> 0x0171, RuntimeException -> 0x016f }
            java.lang.String r1 = r1.toString()     // Catch:{ IOException -> 0x0171, RuntimeException -> 0x016f }
            java.io.IOException r0 = new java.io.IOException     // Catch:{ IOException -> 0x016a, RuntimeException -> 0x0168 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x016a, RuntimeException -> 0x0168 }
            r3.<init>()     // Catch:{ IOException -> 0x016a, RuntimeException -> 0x0168 }
            java.lang.String r4 = "HTTP status code "
            r3.append(r4)     // Catch:{ IOException -> 0x016a, RuntimeException -> 0x0168 }
            r3.append(r2)     // Catch:{ IOException -> 0x016a, RuntimeException -> 0x0168 }
            java.lang.String r2 = " at "
            r3.append(r2)     // Catch:{ IOException -> 0x016a, RuntimeException -> 0x0168 }
            r3.append(r9)     // Catch:{ IOException -> 0x016a, RuntimeException -> 0x0168 }
            java.lang.String r2 = r3.toString()     // Catch:{ IOException -> 0x016a, RuntimeException -> 0x0168 }
            r0.<init>(r2)     // Catch:{ IOException -> 0x016a, RuntimeException -> 0x0168 }
            throw r0     // Catch:{ IOException -> 0x016a, RuntimeException -> 0x0168 }
        L_0x0168:
            r0 = move-exception
            goto L_0x016b
        L_0x016a:
            r0 = move-exception
        L_0x016b:
            r2 = r1
        L_0x016c:
            r1 = r14
            goto L_0x03d7
        L_0x016f:
            r0 = move-exception
            goto L_0x0172
        L_0x0171:
            r0 = move-exception
        L_0x0172:
            r2 = r11
            goto L_0x016c
        L_0x0174:
            r0 = move-exception
        L_0x0175:
            r1 = r14
            r24 = r15
            goto L_0x03d3
        L_0x017a:
            r0 = move-exception
            goto L_0x0175
        L_0x017c:
            int r7 = r1.getContentLength()     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            if (r7 >= 0) goto L_0x01a5
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            r0.<init>()     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            java.lang.String r1 = "Stream cache aborted, missing content-length header at "
            r0.append(r1)     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            r0.append(r9)     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            java.lang.String r0 = r0.toString()     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            int r1 = com.google.android.gms.ads.internal.util.zze.zza     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r0)     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            java.lang.String r0 = r12.getAbsolutePath()     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            java.lang.String r1 = "contentLengthMissing"
            r8.zzg(r9, r0, r1, r11)     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            r3.remove(r14)     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            return r10
        L_0x01a5:
            java.text.DecimalFormat r6 = zzf     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            long r4 = (long) r7     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            java.lang.String r2 = r6.format(r4)     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            com.google.android.gms.internal.ads.zzbcv r4 = com.google.android.gms.internal.ads.zzbde.zzt     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            com.google.android.gms.internal.ads.zzbdc r5 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            java.lang.Object r4 = r5.zzb(r4)     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            int r5 = r4.intValue()     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            if (r7 <= r5) goto L_0x01fa
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            r0.<init>()     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            java.lang.String r1 = "Content length "
            r0.append(r1)     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            r0.append(r2)     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            java.lang.String r1 = " exceeds limit at "
            r0.append(r1)     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            r0.append(r9)     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            java.lang.String r0 = r0.toString()     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            int r1 = com.google.android.gms.ads.internal.util.zze.zza     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r0)     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            r0.<init>()     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            java.lang.String r1 = "File too big for full file cache. Size: "
            r0.append(r1)     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            r0.append(r2)     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            java.lang.String r0 = r0.toString()     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            java.lang.String r1 = r12.getAbsolutePath()     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            java.lang.String r2 = "sizeExceeded"
            r8.zzg(r9, r1, r2, r0)     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            r3.remove(r14)     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            return r10
        L_0x01fa:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            r3.<init>()     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            java.lang.String r4 = "Caching "
            r3.append(r4)     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            r3.append(r2)     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            java.lang.String r2 = " bytes from "
            r3.append(r2)     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            r3.append(r9)     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            java.lang.String r2 = r3.toString()     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            int r3 = com.google.android.gms.ads.internal.util.zze.zza     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            com.google.android.gms.ads.internal.util.client.zzo.zze(r2)     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            java.io.InputStream r1 = r1.getInputStream()     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            java.nio.channels.ReadableByteChannel r4 = java.nio.channels.Channels.newChannel(r1)     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            r3.<init>(r12)     // Catch:{ IOException -> 0x017a, RuntimeException -> 0x0174 }
            java.nio.channels.FileChannel r2 = r3.getChannel()     // Catch:{ IOException -> 0x03cb, RuntimeException -> 0x03c7 }
            r1 = 1048576(0x100000, float:1.469368E-39)
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r1)     // Catch:{ IOException -> 0x03cb, RuntimeException -> 0x03c7 }
            com.google.android.gms.common.util.Clock r16 = com.google.android.gms.ads.internal.zzv.zzD()     // Catch:{ IOException -> 0x03cb, RuntimeException -> 0x03c7 }
            long r17 = r16.currentTimeMillis()     // Catch:{ IOException -> 0x03cb, RuntimeException -> 0x03c7 }
            com.google.android.gms.internal.ads.zzbcv r11 = com.google.android.gms.internal.ads.zzbde.zzQ     // Catch:{ IOException -> 0x03cb, RuntimeException -> 0x03c7 }
            com.google.android.gms.internal.ads.zzbdc r0 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ IOException -> 0x03cb, RuntimeException -> 0x03c7 }
            java.lang.Object r0 = r0.zzb(r11)     // Catch:{ IOException -> 0x03cb, RuntimeException -> 0x03c7 }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ IOException -> 0x03cb, RuntimeException -> 0x03c7 }
            long r10 = r0.longValue()     // Catch:{ IOException -> 0x03cb, RuntimeException -> 0x03c7 }
            com.google.android.gms.ads.internal.util.zzbx r0 = new com.google.android.gms.ads.internal.util.zzbx     // Catch:{ IOException -> 0x03cb, RuntimeException -> 0x03c7 }
            r0.<init>(r10)     // Catch:{ IOException -> 0x03cb, RuntimeException -> 0x03c7 }
            com.google.android.gms.internal.ads.zzbcv r10 = com.google.android.gms.internal.ads.zzbde.zzP     // Catch:{ IOException -> 0x03cb, RuntimeException -> 0x03c7 }
            com.google.android.gms.internal.ads.zzbdc r11 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ IOException -> 0x03cb, RuntimeException -> 0x03c7 }
            java.lang.Object r10 = r11.zzb(r10)     // Catch:{ IOException -> 0x03cb, RuntimeException -> 0x03c7 }
            java.lang.Long r10 = (java.lang.Long) r10     // Catch:{ IOException -> 0x03cb, RuntimeException -> 0x03c7 }
            long r10 = r10.longValue()     // Catch:{ IOException -> 0x03cb, RuntimeException -> 0x03c7 }
            r19 = r3
            r3 = 0
        L_0x025f:
            int r20 = r4.read(r1)     // Catch:{ IOException -> 0x03c5, RuntimeException -> 0x03c0 }
            if (r20 < 0) goto L_0x0366
            int r3 = r3 + r20
            if (r3 > r5) goto L_0x0341
            r1.flip()     // Catch:{ IOException -> 0x02cb, RuntimeException -> 0x02c5 }
        L_0x026c:
            int r20 = r2.write(r1)     // Catch:{ IOException -> 0x02cb, RuntimeException -> 0x02c5 }
            if (r20 > 0) goto L_0x033d
            r1.clear()     // Catch:{ IOException -> 0x02cb, RuntimeException -> 0x02c5 }
            long r20 = r16.currentTimeMillis()     // Catch:{ IOException -> 0x02cb, RuntimeException -> 0x02c5 }
            long r20 = r20 - r17
            r22 = 1000(0x3e8, double:4.94E-321)
            long r22 = r22 * r10
            int r20 = (r20 > r22 ? 1 : (r20 == r22 ? 0 : -1))
            if (r20 > 0) goto L_0x030b
            r20 = r1
            boolean r1 = r8.zzh     // Catch:{ IOException -> 0x02cb, RuntimeException -> 0x02c5 }
            if (r1 != 0) goto L_0x02f3
            boolean r1 = r0.zzb()     // Catch:{ IOException -> 0x02cb, RuntimeException -> 0x02c5 }
            if (r1 == 0) goto L_0x02cd
            java.lang.String r21 = r12.getAbsolutePath()     // Catch:{ IOException -> 0x02cb, RuntimeException -> 0x02c5 }
            android.os.Handler r1 = com.google.android.gms.ads.internal.util.client.zzf.zza     // Catch:{ IOException -> 0x02cb, RuntimeException -> 0x02c5 }
            r22 = r0
            com.google.android.gms.internal.ads.zzcdh r0 = new com.google.android.gms.internal.ads.zzcdh     // Catch:{ IOException -> 0x02cb, RuntimeException -> 0x02c5 }
            r23 = 0
            r24 = r15
            r15 = r1
            r1 = r0
            r25 = r2
            r2 = r30
            r26 = r3
            r3 = r31
            r27 = r4
            r4 = r21
            r21 = r5
            r5 = r26
            r28 = r14
            r14 = r6
            r6 = r7
            r29 = r7
            r7 = r23
            r1.<init>(r2, r3, r4, r5, r6, r7)     // Catch:{ IOException -> 0x02c3, RuntimeException -> 0x02be }
            r15.post(r0)     // Catch:{ IOException -> 0x02c3, RuntimeException -> 0x02be }
            goto L_0x02de
        L_0x02be:
            r0 = move-exception
        L_0x02bf:
            r1 = r28
            goto L_0x03cd
        L_0x02c3:
            r0 = move-exception
            goto L_0x02bf
        L_0x02c5:
            r0 = move-exception
        L_0x02c6:
            r28 = r14
            r24 = r15
            goto L_0x02bf
        L_0x02cb:
            r0 = move-exception
            goto L_0x02c6
        L_0x02cd:
            r22 = r0
            r25 = r2
            r26 = r3
            r27 = r4
            r21 = r5
            r29 = r7
            r28 = r14
            r24 = r15
            r14 = r6
        L_0x02de:
            r6 = r14
            r1 = r20
            r5 = r21
            r0 = r22
            r15 = r24
            r2 = r25
            r3 = r26
            r4 = r27
            r14 = r28
            r7 = r29
            goto L_0x025f
        L_0x02f3:
            r28 = r14
            r24 = r15
            java.lang.String r15 = "externalAbort"
            java.io.IOException r0 = new java.io.IOException     // Catch:{ IOException -> 0x0303, RuntimeException -> 0x0301 }
            java.lang.String r1 = "abort requested"
            r0.<init>(r1)     // Catch:{ IOException -> 0x0303, RuntimeException -> 0x0301 }
            throw r0     // Catch:{ IOException -> 0x0303, RuntimeException -> 0x0301 }
        L_0x0301:
            r0 = move-exception
            goto L_0x0304
        L_0x0303:
            r0 = move-exception
        L_0x0304:
            r11 = r19
            r1 = r28
        L_0x0308:
            r2 = 0
            goto L_0x03d7
        L_0x030b:
            r28 = r14
            r24 = r15
            java.lang.String r15 = "downloadTimeout"
            java.lang.String r0 = java.lang.Long.toString(r10)     // Catch:{ IOException -> 0x0303, RuntimeException -> 0x0301 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0303, RuntimeException -> 0x0301 }
            r1.<init>()     // Catch:{ IOException -> 0x0303, RuntimeException -> 0x0301 }
            java.lang.String r2 = "Timeout exceeded. Limit: "
            r1.append(r2)     // Catch:{ IOException -> 0x0303, RuntimeException -> 0x0301 }
            r1.append(r0)     // Catch:{ IOException -> 0x0303, RuntimeException -> 0x0301 }
            java.lang.String r0 = " sec"
            r1.append(r0)     // Catch:{ IOException -> 0x0303, RuntimeException -> 0x0301 }
            java.lang.String r11 = r1.toString()     // Catch:{ IOException -> 0x0303, RuntimeException -> 0x0301 }
            java.io.IOException r0 = new java.io.IOException     // Catch:{ IOException -> 0x0335, RuntimeException -> 0x0333 }
            java.lang.String r1 = "stream cache time limit exceeded"
            r0.<init>(r1)     // Catch:{ IOException -> 0x0335, RuntimeException -> 0x0333 }
            throw r0     // Catch:{ IOException -> 0x0335, RuntimeException -> 0x0333 }
        L_0x0333:
            r0 = move-exception
            goto L_0x0336
        L_0x0335:
            r0 = move-exception
        L_0x0336:
            r2 = r11
            r11 = r19
            r1 = r28
            goto L_0x03d7
        L_0x033d:
            r28 = r14
            goto L_0x026c
        L_0x0341:
            r26 = r3
            r28 = r14
            r24 = r15
            java.lang.String r15 = "sizeExceeded"
            java.lang.String r0 = java.lang.Integer.toString(r26)     // Catch:{ IOException -> 0x0303, RuntimeException -> 0x0301 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0303, RuntimeException -> 0x0301 }
            r1.<init>()     // Catch:{ IOException -> 0x0303, RuntimeException -> 0x0301 }
            java.lang.String r2 = "File too big for full file cache. Size: "
            r1.append(r2)     // Catch:{ IOException -> 0x0303, RuntimeException -> 0x0301 }
            r1.append(r0)     // Catch:{ IOException -> 0x0303, RuntimeException -> 0x0301 }
            java.lang.String r11 = r1.toString()     // Catch:{ IOException -> 0x0303, RuntimeException -> 0x0301 }
            java.io.IOException r0 = new java.io.IOException     // Catch:{ IOException -> 0x0335, RuntimeException -> 0x0333 }
            java.lang.String r1 = "stream cache file size limit exceeded"
            r0.<init>(r1)     // Catch:{ IOException -> 0x0335, RuntimeException -> 0x0333 }
            throw r0     // Catch:{ IOException -> 0x0335, RuntimeException -> 0x0333 }
        L_0x0366:
            r28 = r14
            r24 = r15
            r14 = r6
            r19.close()     // Catch:{ IOException -> 0x02c3, RuntimeException -> 0x02be }
            r0 = 3
            boolean r0 = com.google.android.gms.ads.internal.util.client.zzo.zzm(r0)     // Catch:{ IOException -> 0x02c3, RuntimeException -> 0x02be }
            if (r0 == 0) goto L_0x0396
            long r0 = (long) r3     // Catch:{ IOException -> 0x02c3, RuntimeException -> 0x02be }
            java.lang.String r0 = r14.format(r0)     // Catch:{ IOException -> 0x02c3, RuntimeException -> 0x02be }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x02c3, RuntimeException -> 0x02be }
            r1.<init>()     // Catch:{ IOException -> 0x02c3, RuntimeException -> 0x02be }
            java.lang.String r2 = "Preloaded "
            r1.append(r2)     // Catch:{ IOException -> 0x02c3, RuntimeException -> 0x02be }
            r1.append(r0)     // Catch:{ IOException -> 0x02c3, RuntimeException -> 0x02be }
            java.lang.String r0 = " bytes from "
            r1.append(r0)     // Catch:{ IOException -> 0x02c3, RuntimeException -> 0x02be }
            r1.append(r9)     // Catch:{ IOException -> 0x02c3, RuntimeException -> 0x02be }
            java.lang.String r0 = r1.toString()     // Catch:{ IOException -> 0x02c3, RuntimeException -> 0x02be }
            com.google.android.gms.ads.internal.util.client.zzo.zze(r0)     // Catch:{ IOException -> 0x02c3, RuntimeException -> 0x02be }
        L_0x0396:
            r0 = 1
            r1 = 0
            r12.setReadable(r0, r1)     // Catch:{ IOException -> 0x02c3, RuntimeException -> 0x02be }
            boolean r0 = r13.isFile()     // Catch:{ IOException -> 0x02c3, RuntimeException -> 0x02be }
            if (r0 == 0) goto L_0x03a9
            long r0 = java.lang.System.currentTimeMillis()     // Catch:{ IOException -> 0x02c3, RuntimeException -> 0x02be }
            r13.setLastModified(r0)     // Catch:{ IOException -> 0x02c3, RuntimeException -> 0x02be }
            goto L_0x03ac
        L_0x03a9:
            r13.createNewFile()     // Catch:{ IOException -> 0x03ac, RuntimeException -> 0x02be }
        L_0x03ac:
            java.lang.String r0 = r12.getAbsolutePath()     // Catch:{ IOException -> 0x02c3, RuntimeException -> 0x02be }
            r8.zzh(r9, r0, r3)     // Catch:{ IOException -> 0x02c3, RuntimeException -> 0x02be }
            java.util.Set r0 = zze     // Catch:{ IOException -> 0x02c3, RuntimeException -> 0x02be }
            r1 = r28
            r0.remove(r1)     // Catch:{ IOException -> 0x03be, RuntimeException -> 0x03bc }
            r0 = 1
            return r0
        L_0x03bc:
            r0 = move-exception
            goto L_0x03cd
        L_0x03be:
            r0 = move-exception
            goto L_0x03cd
        L_0x03c0:
            r0 = move-exception
        L_0x03c1:
            r1 = r14
            r24 = r15
            goto L_0x03cd
        L_0x03c5:
            r0 = move-exception
            goto L_0x03c1
        L_0x03c7:
            r0 = move-exception
        L_0x03c8:
            r19 = r3
            goto L_0x03c1
        L_0x03cb:
            r0 = move-exception
            goto L_0x03c8
        L_0x03cd:
            r11 = r19
            r15 = r24
            goto L_0x0308
        L_0x03d3:
            r15 = r24
            r2 = 0
            r11 = 0
        L_0x03d7:
            boolean r3 = r0 instanceof java.lang.RuntimeException
            if (r3 == 0) goto L_0x03e4
            java.lang.String r3 = "VideoStreamFullFileCache.preload"
            com.google.android.gms.internal.ads.zzbzs r4 = com.google.android.gms.ads.internal.zzv.zzp()
            r4.zzw(r0, r3)
        L_0x03e4:
            r11.close()     // Catch:{ IOException | NullPointerException -> 0x03e7 }
        L_0x03e7:
            boolean r3 = r8.zzh
            if (r3 == 0) goto L_0x03f9
            java.lang.String r0 = "Preload aborted for URL \""
            java.lang.String r3 = "\""
            java.lang.String r0 = oOOO0O0O.o000ooo0.OooOOO0.OooO00o(r0, r9, r3)
            int r3 = com.google.android.gms.ads.internal.util.zze.zza
            com.google.android.gms.ads.internal.util.client.zzo.zzi(r0)
            goto L_0x0406
        L_0x03f9:
            java.lang.String r3 = "Preload failed for URL \""
            java.lang.String r4 = "\""
            java.lang.String r3 = oOOO0O0O.o000ooo0.OooOOO0.OooO00o(r3, r9, r4)
            int r4 = com.google.android.gms.ads.internal.util.zze.zza
            com.google.android.gms.ads.internal.util.client.zzo.zzk(r3, r0)
        L_0x0406:
            boolean r0 = r12.exists()
            if (r0 == 0) goto L_0x0423
            boolean r0 = r12.delete()
            if (r0 != 0) goto L_0x0423
            java.lang.String r0 = r12.getAbsolutePath()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r3 = "Could not delete partial cache file at "
            java.lang.String r0 = r3.concat(r0)
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r0)
        L_0x0423:
            java.lang.String r0 = r12.getAbsolutePath()
            r8.zzg(r9, r0, r15, r2)
            java.util.Set r0 = zze
            r0.remove(r1)
        L_0x042f:
            r1 = 0
            return r1
        L_0x0431:
            monitor-exit(r3)     // Catch:{ all -> 0x010c }
            throw r0
        L_0x0433:
            java.lang.String r0 = "noCacheDir"
            r1 = 0
            r8.zzg(r9, r1, r0, r1)
            goto L_0x042f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcdq.zzt(java.lang.String):boolean");
    }
}
