package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.zze;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.Socket;
import java.net.SocketException;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import javax.net.ssl.SSLSocketFactory;

final class zzcdy extends zzgc implements zzhe {
    private static final Pattern zza = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");
    private static final AtomicReference zzb = new AtomicReference();
    private final SSLSocketFactory zzc = new zzcdx(this);
    private final int zzd;
    private final int zze;
    private final String zzf;
    private final zzhd zzg;
    private zzgo zzh;
    private HttpURLConnection zzi;
    private InputStream zzj;
    private boolean zzk;
    private int zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    /* access modifiers changed from: private */
    public int zzq;
    private final Set zzr = new HashSet();

    public zzcdy(String str, zzhj zzhj, int i, int i2, int i3) {
        super(true);
        zzdd.zzc(str);
        this.zzf = str;
        this.zzg = new zzhd();
        this.zzd = i;
        this.zze = i2;
        this.zzq = i3;
        if (zzhj != null) {
            zzf(zzhj);
        }
    }

    private final void zzn() {
        HttpURLConnection httpURLConnection = this.zzi;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                int i = zze.zza;
                zzo.zzh("Unexpected error while disconnecting", e);
            }
            this.zzi = null;
        }
    }

    public final int zza(byte[] bArr, int i, int i2) throws zzha {
        try {
            if (this.zzo != this.zzm) {
                AtomicReference atomicReference = zzb;
                byte[] bArr2 = (byte[]) atomicReference.getAndSet((Object) null);
                if (bArr2 == null) {
                    bArr2 = new byte[4096];
                }
                while (true) {
                    long j = this.zzo;
                    long j2 = this.zzm;
                    if (j == j2) {
                        atomicReference.set(bArr2);
                        break;
                    }
                    int read = this.zzj.read(bArr2, 0, (int) Math.min(j2 - j, (long) bArr2.length));
                    if (Thread.interrupted()) {
                        throw new InterruptedIOException();
                    } else if (read != -1) {
                        this.zzo += (long) read;
                        zzg(read);
                    } else {
                        throw new EOFException();
                    }
                }
            }
            if (i2 == 0) {
                return 0;
            }
            long j3 = this.zzn;
            if (j3 != -1) {
                long j4 = j3 - this.zzp;
                if (j4 != 0) {
                    i2 = (int) Math.min((long) i2, j4);
                }
                return -1;
            }
            int read2 = this.zzj.read(bArr, i, i2);
            if (read2 != -1) {
                this.zzp += (long) read2;
                zzg(read2);
                return read2;
            } else if (this.zzn == -1) {
                return -1;
            } else {
                throw new EOFException();
            }
        } catch (IOException e) {
            throw new zzha(e, this.zzh, 2000, 2);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0108, code lost:
        if (r2 == 0) goto L_0x010a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x00ee A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00bc A[Catch:{ IOException -> 0x003c }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00e9 A[Catch:{ IOException -> 0x003c }] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x014d  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x01b0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long zzb(com.google.android.gms.internal.ads.zzgo r21) throws com.google.android.gms.internal.ads.zzha {
        /*
            r20 = this;
            r1 = r20
            r7 = r21
            r2 = 1
            java.lang.String r3 = "Unable to connect to "
            r1.zzh = r7
            r4 = 0
            r1.zzp = r4
            r1.zzo = r4
            java.net.URL r0 = new java.net.URL     // Catch:{ IOException -> 0x003c }
            android.net.Uri r6 = r7.zza     // Catch:{ IOException -> 0x003c }
            java.lang.String r6 = r6.toString()     // Catch:{ IOException -> 0x003c }
            r0.<init>(r6)     // Catch:{ IOException -> 0x003c }
            long r8 = r7.zze     // Catch:{ IOException -> 0x003c }
            long r10 = r7.zzf     // Catch:{ IOException -> 0x003c }
            boolean r6 = r7.zzb(r2)     // Catch:{ IOException -> 0x003c }
            r13 = 0
        L_0x0023:
            int r14 = r13 + 1
            r15 = 20
            if (r13 > r15) goto L_0x0267
            java.net.URLConnection r13 = r0.openConnection()     // Catch:{ IOException -> 0x003c }
            java.net.HttpURLConnection r13 = (java.net.HttpURLConnection) r13     // Catch:{ IOException -> 0x003c }
            boolean r15 = r13 instanceof javax.net.ssl.HttpsURLConnection     // Catch:{ IOException -> 0x003c }
            if (r15 == 0) goto L_0x0040
            r15 = r13
            javax.net.ssl.HttpsURLConnection r15 = (javax.net.ssl.HttpsURLConnection) r15     // Catch:{ IOException -> 0x003c }
            javax.net.ssl.SSLSocketFactory r2 = r1.zzc     // Catch:{ IOException -> 0x003c }
            r15.setSSLSocketFactory(r2)     // Catch:{ IOException -> 0x003c }
            goto L_0x0040
        L_0x003c:
            r0 = move-exception
            r4 = r0
            goto L_0x027e
        L_0x0040:
            int r2 = r1.zzd     // Catch:{ IOException -> 0x003c }
            r13.setConnectTimeout(r2)     // Catch:{ IOException -> 0x003c }
            int r2 = r1.zze     // Catch:{ IOException -> 0x003c }
            r13.setReadTimeout(r2)     // Catch:{ IOException -> 0x003c }
            com.google.android.gms.internal.ads.zzhd r2 = r1.zzg     // Catch:{ IOException -> 0x003c }
            java.util.Map r2 = r2.zza()     // Catch:{ IOException -> 0x003c }
            java.util.Set r2 = r2.entrySet()     // Catch:{ IOException -> 0x003c }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ IOException -> 0x003c }
        L_0x0058:
            boolean r15 = r2.hasNext()     // Catch:{ IOException -> 0x003c }
            if (r15 == 0) goto L_0x0076
            java.lang.Object r15 = r2.next()     // Catch:{ IOException -> 0x003c }
            java.util.Map$Entry r15 = (java.util.Map.Entry) r15     // Catch:{ IOException -> 0x003c }
            java.lang.Object r16 = r15.getKey()     // Catch:{ IOException -> 0x003c }
            r12 = r16
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ IOException -> 0x003c }
            java.lang.Object r15 = r15.getValue()     // Catch:{ IOException -> 0x003c }
            java.lang.String r15 = (java.lang.String) r15     // Catch:{ IOException -> 0x003c }
            r13.setRequestProperty(r12, r15)     // Catch:{ IOException -> 0x003c }
            goto L_0x0058
        L_0x0076:
            int r2 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r18 = -1
            if (r2 != 0) goto L_0x0081
            int r2 = (r10 > r18 ? 1 : (r10 == r18 ? 0 : -1))
            if (r2 == 0) goto L_0x00b3
            goto L_0x0082
        L_0x0081:
            r4 = r8
        L_0x0082:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x003c }
            r2.<init>()     // Catch:{ IOException -> 0x003c }
            java.lang.String r12 = "bytes="
            r2.append(r12)     // Catch:{ IOException -> 0x003c }
            r2.append(r4)     // Catch:{ IOException -> 0x003c }
            java.lang.String r12 = "-"
            r2.append(r12)     // Catch:{ IOException -> 0x003c }
            java.lang.String r2 = r2.toString()     // Catch:{ IOException -> 0x003c }
            int r12 = (r10 > r18 ? 1 : (r10 == r18 ? 0 : -1))
            if (r12 == 0) goto L_0x00ae
            long r4 = r4 + r10
            long r4 = r4 + r18
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x003c }
            r12.<init>()     // Catch:{ IOException -> 0x003c }
            r12.append(r2)     // Catch:{ IOException -> 0x003c }
            r12.append(r4)     // Catch:{ IOException -> 0x003c }
            java.lang.String r2 = r12.toString()     // Catch:{ IOException -> 0x003c }
        L_0x00ae:
            java.lang.String r4 = "Range"
            r13.setRequestProperty(r4, r2)     // Catch:{ IOException -> 0x003c }
        L_0x00b3:
            java.lang.String r2 = "User-Agent"
            java.lang.String r4 = r1.zzf     // Catch:{ IOException -> 0x003c }
            r13.setRequestProperty(r2, r4)     // Catch:{ IOException -> 0x003c }
            if (r6 != 0) goto L_0x00c3
            java.lang.String r2 = "Accept-Encoding"
            java.lang.String r4 = "identity"
            r13.setRequestProperty(r2, r4)     // Catch:{ IOException -> 0x003c }
        L_0x00c3:
            r2 = 0
            r13.setInstanceFollowRedirects(r2)     // Catch:{ IOException -> 0x003c }
            r13.setDoOutput(r2)     // Catch:{ IOException -> 0x003c }
            r13.connect()     // Catch:{ IOException -> 0x003c }
            int r4 = r13.getResponseCode()     // Catch:{ IOException -> 0x003c }
            r5 = 300(0x12c, float:4.2E-43)
            if (r4 == r5) goto L_0x00e9
            r5 = 301(0x12d, float:4.22E-43)
            if (r4 == r5) goto L_0x00e9
            r5 = 302(0x12e, float:4.23E-43)
            if (r4 == r5) goto L_0x00e9
            r5 = 303(0x12f, float:4.25E-43)
            if (r4 == r5) goto L_0x00e9
            r5 = 307(0x133, float:4.3E-43)
            if (r4 == r5) goto L_0x00e9
            r5 = 308(0x134, float:4.32E-43)
            if (r4 != r5) goto L_0x00ee
        L_0x00e9:
            r4 = 1
            r16 = 0
            goto L_0x0223
        L_0x00ee:
            r1.zzi = r13     // Catch:{ IOException -> 0x003c }
            int r0 = r13.getResponseCode()     // Catch:{ IOException -> 0x0203 }
            r1.zzl = r0     // Catch:{ IOException -> 0x0203 }
            r2 = 200(0xc8, float:2.8E-43)
            if (r0 < r2) goto L_0x01db
            r3 = 299(0x12b, float:4.19E-43)
            if (r0 <= r3) goto L_0x0100
            goto L_0x01db
        L_0x0100:
            if (r0 != r2) goto L_0x010a
            long r2 = r7.zze
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x010c
        L_0x010a:
            r2 = 0
        L_0x010c:
            r1.zzm = r2
            r2 = 1
            boolean r0 = r7.zzb(r2)
            if (r0 != 0) goto L_0x01b9
            long r2 = r7.zzf
            int r0 = (r2 > r18 ? 1 : (r2 == r18 ? 0 : -1))
            if (r0 == 0) goto L_0x011f
            r1.zzn = r2
            goto L_0x01bd
        L_0x011f:
            java.net.HttpURLConnection r0 = r1.zzi
            java.lang.String r2 = "Content-Length"
            java.lang.String r2 = r0.getHeaderField(r2)
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            java.lang.String r4 = "]"
            if (r3 != 0) goto L_0x013f
            long r5 = java.lang.Long.parseLong(r2)     // Catch:{ NumberFormatException -> 0x0134 }
            goto L_0x0141
        L_0x0134:
            java.lang.String r3 = "Unexpected Content-Length ["
            java.lang.String r3 = oOOO0O0O.o000ooo0.OooOOO0.OooO00o(r3, r2, r4)
            int r5 = com.google.android.gms.ads.internal.util.zze.zza
            com.google.android.gms.ads.internal.util.client.zzo.zzg(r3)
        L_0x013f:
            r5 = r18
        L_0x0141:
            java.lang.String r3 = "Content-Range"
            java.lang.String r0 = r0.getHeaderField(r3)
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            if (r3 != 0) goto L_0x01ac
            java.util.regex.Pattern r3 = zza
            java.util.regex.Matcher r3 = r3.matcher(r0)
            boolean r8 = r3.find()
            if (r8 == 0) goto L_0x01ac
            r8 = 2
            java.lang.String r8 = r3.group(r8)     // Catch:{ NumberFormatException -> 0x01a1 }
            long r8 = java.lang.Long.parseLong(r8)     // Catch:{ NumberFormatException -> 0x01a1 }
            r10 = 1
            java.lang.String r3 = r3.group(r10)     // Catch:{ NumberFormatException -> 0x01a1 }
            long r10 = java.lang.Long.parseLong(r3)     // Catch:{ NumberFormatException -> 0x01a1 }
            long r8 = r8 - r10
            r16 = 0
            int r3 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            r10 = 1
            long r8 = r8 + r10
            if (r3 >= 0) goto L_0x0177
            r5 = r8
            goto L_0x01ac
        L_0x0177:
            int r3 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r3 == 0) goto L_0x01ac
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x01a1 }
            r3.<init>()     // Catch:{ NumberFormatException -> 0x01a1 }
            java.lang.String r10 = "Inconsistent headers ["
            r3.append(r10)     // Catch:{ NumberFormatException -> 0x01a1 }
            r3.append(r2)     // Catch:{ NumberFormatException -> 0x01a1 }
            java.lang.String r2 = "] ["
            r3.append(r2)     // Catch:{ NumberFormatException -> 0x01a1 }
            r3.append(r0)     // Catch:{ NumberFormatException -> 0x01a1 }
            r3.append(r4)     // Catch:{ NumberFormatException -> 0x01a1 }
            java.lang.String r2 = r3.toString()     // Catch:{ NumberFormatException -> 0x01a1 }
            int r3 = com.google.android.gms.ads.internal.util.zze.zza     // Catch:{ NumberFormatException -> 0x01a1 }
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r2)     // Catch:{ NumberFormatException -> 0x01a1 }
            long r5 = java.lang.Math.max(r5, r8)     // Catch:{ NumberFormatException -> 0x01a1 }
            goto L_0x01ac
        L_0x01a1:
            java.lang.String r2 = "Unexpected Content-Range ["
            java.lang.String r0 = oOOO0O0O.o000ooo0.OooOOO0.OooO00o(r2, r0, r4)
            int r2 = com.google.android.gms.ads.internal.util.zze.zza
            com.google.android.gms.ads.internal.util.client.zzo.zzg(r0)
        L_0x01ac:
            int r0 = (r5 > r18 ? 1 : (r5 == r18 ? 0 : -1))
            if (r0 == 0) goto L_0x01b4
            long r2 = r1.zzm
            long r18 = r5 - r2
        L_0x01b4:
            r2 = r18
            r1.zzn = r2
            goto L_0x01bd
        L_0x01b9:
            long r2 = r7.zzf
            r1.zzn = r2
        L_0x01bd:
            java.net.HttpURLConnection r0 = r1.zzi     // Catch:{ IOException -> 0x01ce }
            java.io.InputStream r0 = r0.getInputStream()     // Catch:{ IOException -> 0x01ce }
            r1.zzj = r0     // Catch:{ IOException -> 0x01ce }
            r2 = 1
            r1.zzk = r2
            r20.zzj(r21)
            long r2 = r1.zzn
            return r2
        L_0x01ce:
            r0 = move-exception
            r20.zzn()
            com.google.android.gms.internal.ads.zzha r2 = new com.google.android.gms.internal.ads.zzha
            r3 = 2000(0x7d0, float:2.803E-42)
            r4 = 1
            r2.<init>((java.io.IOException) r0, (com.google.android.gms.internal.ads.zzgo) r7, (int) r3, (int) r4)
            throw r2
        L_0x01db:
            java.net.HttpURLConnection r0 = r1.zzi
            java.util.Map r6 = r0.getHeaderFields()
            r20.zzn()
            com.google.android.gms.internal.ads.zzhc r0 = new com.google.android.gms.internal.ads.zzhc
            int r3 = r1.zzl
            r5 = 0
            byte[] r8 = com.google.android.gms.internal.ads.zzex.zzb
            r4 = 0
            r2 = r0
            r7 = r21
            r2.<init>(r3, r4, r5, r6, r7, r8)
            int r2 = r1.zzl
            r3 = 416(0x1a0, float:5.83E-43)
            if (r2 != r3) goto L_0x0202
            com.google.android.gms.internal.ads.zzgk r2 = new com.google.android.gms.internal.ads.zzgk
            r3 = 2008(0x7d8, float:2.814E-42)
            r2.<init>(r3)
            r0.initCause(r2)
        L_0x0202:
            throw r0
        L_0x0203:
            r0 = move-exception
            r4 = r0
            r20.zzn()
            com.google.android.gms.internal.ads.zzha r0 = new com.google.android.gms.internal.ads.zzha
            android.net.Uri r2 = r7.zza
            java.lang.String r2 = r2.toString()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r3 = r3.concat(r2)
            r6 = 2000(0x7d0, float:2.803E-42)
            r8 = 1
            r2 = r0
            r5 = r21
            r7 = r8
            r2.<init>(r3, r4, r5, r6, r7)
            throw r0
        L_0x0223:
            java.lang.String r5 = "Location"
            java.lang.String r5 = r13.getHeaderField(r5)     // Catch:{ IOException -> 0x003c }
            r13.disconnect()     // Catch:{ IOException -> 0x003c }
            if (r5 == 0) goto L_0x025f
            java.net.URL r12 = new java.net.URL     // Catch:{ IOException -> 0x003c }
            r12.<init>(r0, r5)     // Catch:{ IOException -> 0x003c }
            java.lang.String r0 = r12.getProtocol()     // Catch:{ IOException -> 0x003c }
            java.lang.String r5 = "https"
            boolean r5 = r5.equals(r0)     // Catch:{ IOException -> 0x003c }
            if (r5 != 0) goto L_0x0258
            java.lang.String r5 = "http"
            boolean r5 = r5.equals(r0)     // Catch:{ IOException -> 0x003c }
            if (r5 == 0) goto L_0x0248
            goto L_0x0258
        L_0x0248:
            java.net.ProtocolException r2 = new java.net.ProtocolException     // Catch:{ IOException -> 0x003c }
            java.lang.String r4 = "Unsupported protocol redirect: "
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ IOException -> 0x003c }
            java.lang.String r0 = r4.concat(r0)     // Catch:{ IOException -> 0x003c }
            r2.<init>(r0)     // Catch:{ IOException -> 0x003c }
            throw r2     // Catch:{ IOException -> 0x003c }
        L_0x0258:
            r2 = r4
            r0 = r12
            r13 = r14
            r4 = r16
            goto L_0x0023
        L_0x025f:
            java.net.ProtocolException r0 = new java.net.ProtocolException     // Catch:{ IOException -> 0x003c }
            java.lang.String r2 = "Null location redirect"
            r0.<init>(r2)     // Catch:{ IOException -> 0x003c }
            throw r0     // Catch:{ IOException -> 0x003c }
        L_0x0267:
            java.net.NoRouteToHostException r0 = new java.net.NoRouteToHostException     // Catch:{ IOException -> 0x003c }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x003c }
            r2.<init>()     // Catch:{ IOException -> 0x003c }
            java.lang.String r4 = "Too many redirects: "
            r2.append(r4)     // Catch:{ IOException -> 0x003c }
            r2.append(r14)     // Catch:{ IOException -> 0x003c }
            java.lang.String r2 = r2.toString()     // Catch:{ IOException -> 0x003c }
            r0.<init>(r2)     // Catch:{ IOException -> 0x003c }
            throw r0     // Catch:{ IOException -> 0x003c }
        L_0x027e:
            com.google.android.gms.internal.ads.zzha r0 = new com.google.android.gms.internal.ads.zzha
            android.net.Uri r2 = r7.zza
            java.lang.String r2 = r2.toString()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r3 = r3.concat(r2)
            r6 = 2000(0x7d0, float:2.803E-42)
            r8 = 1
            r2 = r0
            r5 = r21
            r7 = r8
            r2.<init>(r3, r4, r5, r6, r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcdy.zzb(com.google.android.gms.internal.ads.zzgo):long");
    }

    @Nullable
    public final Uri zzc() {
        HttpURLConnection httpURLConnection = this.zzi;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    public final void zzd() throws zzha {
        try {
            InputStream inputStream = this.zzj;
            if (inputStream != null) {
                String str = zzex.zza;
                inputStream.close();
            }
            this.zzj = null;
            zzn();
            if (this.zzk) {
                this.zzk = false;
                zzh();
            }
            this.zzr.clear();
        } catch (IOException e) {
            throw new zzha(e, this.zzh, 2000, 3);
        } catch (Throwable th) {
            this.zzj = null;
            zzn();
            if (this.zzk) {
                this.zzk = false;
                zzh();
            }
            this.zzr.clear();
            throw th;
        }
    }

    @Nullable
    public final Map zze() {
        HttpURLConnection httpURLConnection = this.zzi;
        if (httpURLConnection == null) {
            return null;
        }
        return httpURLConnection.getHeaderFields();
    }

    public final void zzm(int i) {
        this.zzq = i;
        for (Socket socket : this.zzr) {
            if (!socket.isClosed()) {
                try {
                    socket.setReceiveBufferSize(this.zzq);
                } catch (SocketException e) {
                    int i2 = zze.zza;
                    zzo.zzk("Failed to update receive buffer size.", e);
                }
            }
        }
    }
}
