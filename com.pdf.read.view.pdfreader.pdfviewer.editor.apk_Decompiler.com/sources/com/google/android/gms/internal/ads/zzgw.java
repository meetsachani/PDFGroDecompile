package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class zzgw extends zzgc implements zzhe {
    private final boolean zza;
    private final int zzb;
    private final int zzc;
    @Nullable
    private final String zzd;
    @Nullable
    private final zzhd zze;
    private final zzhd zzf = new zzhd();
    @Nullable
    private zzgo zzg;
    @Nullable
    private HttpURLConnection zzh;
    @Nullable
    private InputStream zzi;
    private boolean zzj;
    private int zzk;
    private long zzl;
    private long zzm;

    public /* synthetic */ zzgw(String str, int i, int i2, boolean z, boolean z2, zzhd zzhd, zzfvq zzfvq, boolean z3, zzgv zzgv) {
        super(true);
        this.zzd = str;
        this.zzb = i;
        this.zzc = i2;
        this.zza = z;
        this.zze = zzhd;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0088  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.net.HttpURLConnection zzk(java.net.URL r3, int r4, @androidx.annotation.Nullable byte[] r5, long r6, long r8, boolean r10, boolean r11, java.util.Map r12) throws java.io.IOException {
        /*
            r2 = this;
            java.net.URLConnection r3 = r3.openConnection()
            java.net.HttpURLConnection r3 = (java.net.HttpURLConnection) r3
            int r4 = r2.zzb
            r3.setConnectTimeout(r4)
            int r4 = r2.zzc
            r3.setReadTimeout(r4)
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            com.google.android.gms.internal.ads.zzhd r5 = r2.zze
            java.util.Map r5 = r5.zza()
            r4.putAll(r5)
            com.google.android.gms.internal.ads.zzhd r5 = r2.zzf
            java.util.Map r5 = r5.zza()
            r4.putAll(r5)
            r4.putAll(r12)
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L_0x0032:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x004e
            java.lang.Object r5 = r4.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r12 = r5.getKey()
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r5 = r5.getValue()
            java.lang.String r5 = (java.lang.String) r5
            r3.setRequestProperty(r12, r5)
            goto L_0x0032
        L_0x004e:
            r4 = 0
            int r12 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r0 = -1
            if (r12 != 0) goto L_0x005d
            int r6 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r6 != 0) goto L_0x005c
            r4 = 0
            goto L_0x0072
        L_0x005c:
            r6 = r4
        L_0x005d:
            java.lang.String r4 = "bytes="
            java.lang.String r5 = "-"
            java.lang.StringBuilder r4 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOO0o(r4, r5, r6)
            int r5 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r5 == 0) goto L_0x006e
            long r6 = r6 + r8
            long r6 = r6 + r0
            r4.append(r6)
        L_0x006e:
            java.lang.String r4 = r4.toString()
        L_0x0072:
            if (r4 == 0) goto L_0x0079
            java.lang.String r5 = "Range"
            r3.setRequestProperty(r5, r4)
        L_0x0079:
            java.lang.String r4 = r2.zzd
            if (r4 == 0) goto L_0x0082
            java.lang.String r5 = "User-Agent"
            r3.setRequestProperty(r5, r4)
        L_0x0082:
            r4 = 1
            if (r4 == r10) goto L_0x0088
            java.lang.String r4 = "identity"
            goto L_0x008a
        L_0x0088:
            java.lang.String r4 = "gzip"
        L_0x008a:
            java.lang.String r5 = "Accept-Encoding"
            r3.setRequestProperty(r5, r4)
            r3.setInstanceFollowRedirects(r11)
            r4 = 0
            r3.setDoOutput(r4)
            int r4 = com.google.android.gms.internal.ads.zzgo.zzh
            java.lang.String r4 = "GET"
            r3.setRequestMethod(r4)
            r3.connect()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgw.zzk(java.net.URL, int, byte[], long, long, boolean, boolean, java.util.Map):java.net.HttpURLConnection");
    }

    private final URL zzl(URL url, @Nullable String str, zzgo zzgo) throws zzha {
        if (str != null) {
            try {
                URL url2 = new URL(url, str);
                String protocol = url2.getProtocol();
                if (!TournamentShareDialogURIBuilder.scheme.equals(protocol) && !"http".equals(protocol)) {
                    throw new zzha("Unsupported protocol redirect: ".concat(String.valueOf(protocol)), zzgo, 2001, 1);
                } else if (this.zza || protocol.equals(url.getProtocol())) {
                    return url2;
                } else {
                    throw new zzha(C2371HISPj7KHQ7.OooO00o("Disallowed cross-protocol redirect (", url.getProtocol(), " to ", protocol, ")"), zzgo, 2001, 1);
                }
            } catch (MalformedURLException e) {
                throw new zzha((IOException) e, zzgo, 2001, 1);
            }
        } else {
            throw new zzha("Null location redirect", zzgo, 2001, 1);
        }
    }

    private final void zzm() {
        HttpURLConnection httpURLConnection = this.zzh;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                zzea.zzd("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
        }
    }

    public final int zza(byte[] bArr, int i, int i2) throws zzha {
        if (i2 == 0) {
            return 0;
        }
        try {
            long j = this.zzl;
            if (j != -1) {
                long j2 = j - this.zzm;
                if (j2 != 0) {
                    i2 = (int) Math.min((long) i2, j2);
                }
                return -1;
            }
            InputStream inputStream = this.zzi;
            String str = zzex.zza;
            int read = inputStream.read(bArr, i, i2);
            if (read == -1) {
                return -1;
            }
            this.zzm += (long) read;
            zzg(read);
            return read;
        } catch (IOException e) {
            zzgo zzgo = this.zzg;
            String str2 = zzex.zza;
            throw zzha.zza(e, zzgo, 2);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00bd, code lost:
        if (r10 == r19) goto L_0x00bf;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long zzb(com.google.android.gms.internal.ads.zzgo r27) throws com.google.android.gms.internal.ads.zzha {
        /*
            r26 = this;
            r12 = r26
            r13 = r27
            r14 = 1
            r12.zzg = r13
            r10 = 0
            r12.zzm = r10
            r12.zzl = r10
            r26.zzi(r27)
            java.net.URL r2 = new java.net.URL     // Catch:{ IOException -> 0x0043 }
            android.net.Uri r0 = r13.zza     // Catch:{ IOException -> 0x0043 }
            java.lang.String r0 = r0.toString()     // Catch:{ IOException -> 0x0043 }
            r2.<init>(r0)     // Catch:{ IOException -> 0x0043 }
            long r7 = r13.zze     // Catch:{ IOException -> 0x0043 }
            long r5 = r13.zzf     // Catch:{ IOException -> 0x0043 }
            boolean r0 = r13.zzb(r14)     // Catch:{ IOException -> 0x0043 }
            boolean r1 = r12.zza     // Catch:{ IOException -> 0x0043 }
            r15 = 0
            if (r1 != 0) goto L_0x0046
            java.util.Map r9 = r13.zzd     // Catch:{ IOException -> 0x0043 }
            r3 = 1
            r4 = 0
            r16 = 1
            r1 = r26
            r17 = r5
            r5 = r7
            r7 = r17
            r17 = r9
            r9 = r0
            r19 = r10
            r10 = r16
            r11 = r17
            java.net.HttpURLConnection r0 = r1.zzk(r2, r3, r4, r5, r7, r9, r10, r11)     // Catch:{ IOException -> 0x0043 }
            goto L_0x0094
        L_0x0043:
            r0 = move-exception
            goto L_0x01f3
        L_0x0046:
            r17 = r5
            r19 = r10
            r11 = r2
            r1 = r15
        L_0x004c:
            int r10 = r1 + 1
            r2 = 20
            if (r1 > r2) goto L_0x01d1
            java.util.Map r9 = r13.zzd     // Catch:{ IOException -> 0x0043 }
            r3 = 1
            r4 = 0
            r16 = 0
            r1 = r26
            r2 = r11
            r5 = r7
            r21 = r7
            r7 = r17
            r23 = r9
            r9 = r0
            r24 = r10
            r10 = r16
            r25 = r11
            r11 = r23
            java.net.HttpURLConnection r1 = r1.zzk(r2, r3, r4, r5, r7, r9, r10, r11)     // Catch:{ IOException -> 0x0043 }
            int r2 = r1.getResponseCode()     // Catch:{ IOException -> 0x0043 }
            java.lang.String r3 = "Location"
            java.lang.String r3 = r1.getHeaderField(r3)     // Catch:{ IOException -> 0x0043 }
            r4 = 300(0x12c, float:4.2E-43)
            if (r2 == r4) goto L_0x01c2
            r4 = 301(0x12d, float:4.22E-43)
            if (r2 == r4) goto L_0x01c2
            r4 = 302(0x12e, float:4.23E-43)
            if (r2 == r4) goto L_0x01c2
            r4 = 303(0x12f, float:4.25E-43)
            if (r2 == r4) goto L_0x01c2
            r4 = 307(0x133, float:4.3E-43)
            if (r2 == r4) goto L_0x01c2
            r4 = 308(0x134, float:4.32E-43)
            if (r2 != r4) goto L_0x0093
            goto L_0x01c2
        L_0x0093:
            r0 = r1
        L_0x0094:
            r12.zzh = r0     // Catch:{ IOException -> 0x0043 }
            int r1 = r0.getResponseCode()     // Catch:{ IOException -> 0x0043 }
            r12.zzk = r1     // Catch:{ IOException -> 0x0043 }
            java.lang.String r3 = r0.getResponseMessage()     // Catch:{ IOException -> 0x0043 }
            int r1 = r12.zzk
            r2 = 2008(0x7d8, float:2.814E-42)
            java.lang.String r4 = "Content-Range"
            r5 = 200(0xc8, float:2.8E-43)
            r6 = -1
            if (r1 < r5) goto L_0x016c
            r8 = 299(0x12b, float:4.19E-43)
            if (r1 <= r8) goto L_0x00b2
            goto L_0x016c
        L_0x00b2:
            r0.getContentType()
            int r1 = r12.zzk
            if (r1 != r5) goto L_0x00bf
            long r10 = r13.zze
            int r1 = (r10 > r19 ? 1 : (r10 == r19 ? 0 : -1))
            if (r1 != 0) goto L_0x00c1
        L_0x00bf:
            r10 = r19
        L_0x00c1:
            java.lang.String r1 = "Content-Encoding"
            java.lang.String r1 = r0.getHeaderField(r1)
            java.lang.String r3 = "gzip"
            boolean r1 = r3.equalsIgnoreCase(r1)
            if (r1 != 0) goto L_0x00ef
            long r8 = r13.zzf
            int r3 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r3 == 0) goto L_0x00d8
            r12.zzl = r8
            goto L_0x00f3
        L_0x00d8:
            java.lang.String r3 = "Content-Length"
            java.lang.String r3 = r0.getHeaderField(r3)
            java.lang.String r4 = r0.getHeaderField(r4)
            long r3 = com.google.android.gms.internal.ads.zzhf.zza(r3, r4)
            int r5 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r5 == 0) goto L_0x00ec
            long r6 = r3 - r10
        L_0x00ec:
            r12.zzl = r6
            goto L_0x00f3
        L_0x00ef:
            long r3 = r13.zzf
            r12.zzl = r3
        L_0x00f3:
            r3 = 2000(0x7d0, float:2.803E-42)
            java.io.InputStream r0 = r0.getInputStream()     // Catch:{ IOException -> 0x0107 }
            r12.zzi = r0     // Catch:{ IOException -> 0x0107 }
            if (r1 == 0) goto L_0x0109
            java.util.zip.GZIPInputStream r0 = new java.util.zip.GZIPInputStream     // Catch:{ IOException -> 0x0107 }
            java.io.InputStream r1 = r12.zzi     // Catch:{ IOException -> 0x0107 }
            r0.<init>(r1)     // Catch:{ IOException -> 0x0107 }
            r12.zzi = r0     // Catch:{ IOException -> 0x0107 }
            goto L_0x0109
        L_0x0107:
            r0 = move-exception
            goto L_0x0163
        L_0x0109:
            r12.zzj = r14
            r26.zzj(r27)
            int r0 = (r10 > r19 ? 1 : (r10 == r19 ? 0 : -1))
            if (r0 != 0) goto L_0x0113
            goto L_0x0150
        L_0x0113:
            r0 = 4096(0x1000, float:5.74E-42)
            byte[] r0 = new byte[r0]     // Catch:{ IOException -> 0x013d }
        L_0x0117:
            int r1 = (r10 > r19 ? 1 : (r10 == r19 ? 0 : -1))
            if (r1 <= 0) goto L_0x0150
            r4 = 4096(0x1000, double:2.0237E-320)
            long r4 = java.lang.Math.min(r10, r4)     // Catch:{ IOException -> 0x013d }
            int r1 = (int) r4     // Catch:{ IOException -> 0x013d }
            java.io.InputStream r4 = r12.zzi     // Catch:{ IOException -> 0x013d }
            java.lang.String r5 = com.google.android.gms.internal.ads.zzex.zza     // Catch:{ IOException -> 0x013d }
            int r1 = r4.read(r0, r15, r1)     // Catch:{ IOException -> 0x013d }
            java.lang.Thread r4 = java.lang.Thread.currentThread()     // Catch:{ IOException -> 0x013d }
            boolean r4 = r4.isInterrupted()     // Catch:{ IOException -> 0x013d }
            if (r4 != 0) goto L_0x0145
            r4 = -1
            if (r1 == r4) goto L_0x013f
            long r4 = (long) r1     // Catch:{ IOException -> 0x013d }
            long r10 = r10 - r4
            r12.zzg(r1)     // Catch:{ IOException -> 0x013d }
            goto L_0x0117
        L_0x013d:
            r0 = move-exception
            goto L_0x0153
        L_0x013f:
            com.google.android.gms.internal.ads.zzha r0 = new com.google.android.gms.internal.ads.zzha     // Catch:{ IOException -> 0x013d }
            r0.<init>(r13, r2, r14)     // Catch:{ IOException -> 0x013d }
            throw r0     // Catch:{ IOException -> 0x013d }
        L_0x0145:
            com.google.android.gms.internal.ads.zzha r0 = new com.google.android.gms.internal.ads.zzha     // Catch:{ IOException -> 0x013d }
            java.io.InterruptedIOException r1 = new java.io.InterruptedIOException     // Catch:{ IOException -> 0x013d }
            r1.<init>()     // Catch:{ IOException -> 0x013d }
            r0.<init>((java.io.IOException) r1, (com.google.android.gms.internal.ads.zzgo) r13, (int) r3, (int) r14)     // Catch:{ IOException -> 0x013d }
            throw r0     // Catch:{ IOException -> 0x013d }
        L_0x0150:
            long r0 = r12.zzl
            return r0
        L_0x0153:
            r26.zzm()
            boolean r1 = r0 instanceof com.google.android.gms.internal.ads.zzha
            if (r1 == 0) goto L_0x015d
            com.google.android.gms.internal.ads.zzha r0 = (com.google.android.gms.internal.ads.zzha) r0
            throw r0
        L_0x015d:
            com.google.android.gms.internal.ads.zzha r1 = new com.google.android.gms.internal.ads.zzha
            r1.<init>((java.io.IOException) r0, (com.google.android.gms.internal.ads.zzgo) r13, (int) r3, (int) r14)
            throw r1
        L_0x0163:
            r26.zzm()
            com.google.android.gms.internal.ads.zzha r1 = new com.google.android.gms.internal.ads.zzha
            r1.<init>((java.io.IOException) r0, (com.google.android.gms.internal.ads.zzgo) r13, (int) r3, (int) r14)
            throw r1
        L_0x016c:
            java.util.Map r5 = r0.getHeaderFields()
            int r1 = r12.zzk
            r8 = 416(0x1a0, float:5.83E-43)
            if (r1 != r8) goto L_0x0192
            java.lang.String r1 = r0.getHeaderField(r4)
            long r9 = com.google.android.gms.internal.ads.zzhf.zzb(r1)
            r4 = r3
            long r2 = r13.zze
            int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r2 != 0) goto L_0x0193
            r12.zzj = r14
            r26.zzj(r27)
            long r0 = r13.zzf
            int r2 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r2 == 0) goto L_0x0191
            return r0
        L_0x0191:
            return r19
        L_0x0192:
            r4 = r3
        L_0x0193:
            java.io.InputStream r0 = r0.getErrorStream()
            if (r0 == 0) goto L_0x019f
            byte[] r0 = com.google.android.gms.internal.ads.zzgbg.zzb(r0)     // Catch:{ IOException -> 0x01a2 }
        L_0x019d:
            r7 = r0
            goto L_0x01a5
        L_0x019f:
            byte[] r0 = com.google.android.gms.internal.ads.zzex.zzb     // Catch:{ IOException -> 0x01a2 }
            goto L_0x019d
        L_0x01a2:
            byte[] r0 = com.google.android.gms.internal.ads.zzex.zzb
            goto L_0x019d
        L_0x01a5:
            r26.zzm()
            int r0 = r12.zzk
            if (r0 != r8) goto L_0x01b4
            com.google.android.gms.internal.ads.zzgk r0 = new com.google.android.gms.internal.ads.zzgk
            r1 = 2008(0x7d8, float:2.814E-42)
            r0.<init>(r1)
            goto L_0x01b5
        L_0x01b4:
            r0 = 0
        L_0x01b5:
            com.google.android.gms.internal.ads.zzhc r8 = new com.google.android.gms.internal.ads.zzhc
            int r2 = r12.zzk
            r1 = r8
            r3 = r4
            r4 = r0
            r6 = r27
            r1.<init>(r2, r3, r4, r5, r6, r7)
            throw r8
        L_0x01c2:
            r1.disconnect()     // Catch:{ IOException -> 0x0043 }
            r2 = r25
            java.net.URL r11 = r12.zzl(r2, r3, r13)     // Catch:{ IOException -> 0x0043 }
            r7 = r21
            r1 = r24
            goto L_0x004c
        L_0x01d1:
            r24 = r10
            com.google.android.gms.internal.ads.zzha r0 = new com.google.android.gms.internal.ads.zzha     // Catch:{ IOException -> 0x0043 }
            java.net.NoRouteToHostException r1 = new java.net.NoRouteToHostException     // Catch:{ IOException -> 0x0043 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0043 }
            r2.<init>()     // Catch:{ IOException -> 0x0043 }
            java.lang.String r3 = "Too many redirects: "
            r2.append(r3)     // Catch:{ IOException -> 0x0043 }
            r3 = r24
            r2.append(r3)     // Catch:{ IOException -> 0x0043 }
            java.lang.String r2 = r2.toString()     // Catch:{ IOException -> 0x0043 }
            r1.<init>(r2)     // Catch:{ IOException -> 0x0043 }
            r2 = 2001(0x7d1, float:2.804E-42)
            r0.<init>((java.io.IOException) r1, (com.google.android.gms.internal.ads.zzgo) r13, (int) r2, (int) r14)     // Catch:{ IOException -> 0x0043 }
            throw r0     // Catch:{ IOException -> 0x0043 }
        L_0x01f3:
            r26.zzm()
            com.google.android.gms.internal.ads.zzha r0 = com.google.android.gms.internal.ads.zzha.zza(r0, r13, r14)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgw.zzb(com.google.android.gms.internal.ads.zzgo):long");
    }

    @Nullable
    public final Uri zzc() {
        HttpURLConnection httpURLConnection = this.zzh;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        zzgo zzgo = this.zzg;
        if (zzgo != null) {
            return zzgo.zza;
        }
        return null;
    }

    public final void zzd() throws zzha {
        try {
            InputStream inputStream = this.zzi;
            if (inputStream != null) {
                inputStream.close();
            }
            this.zzi = null;
            zzm();
            if (this.zzj) {
                this.zzj = false;
                zzh();
            }
            this.zzh = null;
            this.zzg = null;
        } catch (IOException e) {
            zzgo zzgo = this.zzg;
            String str = zzex.zza;
            throw new zzha(e, zzgo, 2000, 3);
        } catch (Throwable th) {
            this.zzi = null;
            zzm();
            if (this.zzj) {
                this.zzj = false;
                zzh();
            }
            this.zzh = null;
            this.zzg = null;
            throw th;
        }
    }

    public final Map zze() {
        HttpURLConnection httpURLConnection = this.zzh;
        return httpURLConnection == null ? zzfyt.zzd() : new zzgu(httpURLConnection.getHeaderFields());
    }
}
