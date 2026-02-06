package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.Objects;

final class zzwg implements zzzv, zzuw {
    final /* synthetic */ zzwl zza;
    /* access modifiers changed from: private */
    public final long zzb = zzuy.zza();
    private final Uri zzc;
    /* access modifiers changed from: private */
    public final zzhi zzd;
    private final zzwa zze;
    private final zzady zzf;
    private final zzdm zzg;
    private final zzaer zzh = new zzaer();
    private volatile boolean zzi;
    private boolean zzj = true;
    /* access modifiers changed from: private */
    public long zzk;
    /* access modifiers changed from: private */
    public zzgo zzl = zzi(0);
    @Nullable
    private zzafb zzm;
    private boolean zzn;

    public zzwg(zzwl zzwl, Uri uri, zzgj zzgj, zzwa zzwa, zzady zzady, zzdm zzdm) {
        Objects.requireNonNull(zzwl);
        this.zza = zzwl;
        this.zzc = uri;
        this.zzd = new zzhi(zzgj);
        this.zze = zzwa;
        this.zzf = zzady;
        this.zzg = zzdm;
    }

    public static /* bridge */ /* synthetic */ void zzf(zzwg zzwg, long j, long j2) {
        zzwg.zzh.zza = j;
        zzwg.zzk = j2;
        zzwg.zzj = true;
        zzwg.zzn = false;
    }

    private final zzgo zzi(long j) {
        zzgm zzgm = new zzgm();
        zzgm.zzd(this.zzc);
        zzgm.zzc(j);
        zzgm.zza(6);
        zzgm.zzb(zzwl.zzb);
        return zzgm.zze();
    }

    public final void zza(zzen zzen) {
        long max = !this.zzn ? this.zzk : Math.max(this.zza.zzS(true), this.zzk);
        int zza2 = zzen.zza();
        zzafb zzafb = this.zzm;
        zzafb.getClass();
        zzafb.zzr(zzen, zza2);
        zzafb.zzt(max, 1, zza2, 0, (zzafa) null);
        this.zzn = true;
    }

    public final void zzg() {
        this.zzi = true;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:67|68) */
    /* JADX WARNING: Code restructure failed: missing block: B:68:?, code lost:
        com.google.android.gms.internal.ads.zzea.zzf("IcyHeaders", "Invalid metadata interval: ".concat(java.lang.String.valueOf(r3)));
        r23 = r7;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:67:0x0124 */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x01dc  */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x01de  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x01fb  */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x0215 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x01d9 A[EDGE_INSN: B:131:0x01d9->B:111:0x01d9 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00a0 A[Catch:{ all -> 0x0043 }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00aa A[Catch:{ all -> 0x0043 }] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00b6 A[Catch:{ all -> 0x0043 }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00c0 A[Catch:{ all -> 0x0043 }] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00cc A[Catch:{ all -> 0x0043 }] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00d6 A[Catch:{ all -> 0x0043 }] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00e2 A[Catch:{ all -> 0x0043 }] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00f2 A[Catch:{ all -> 0x0043 }] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00fe A[Catch:{ all -> 0x0043 }] */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0133 A[Catch:{ all -> 0x0043 }] */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x014f A[Catch:{ all -> 0x0043 }] */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0169 A[Catch:{ all -> 0x0043 }] */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0185 A[Catch:{ all -> 0x0189 }] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0191 A[Catch:{ all -> 0x0189 }] */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x019e  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x01a2 A[SYNTHETIC, Splitter:B:95:0x01a2] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzh() throws java.io.IOException {
        /*
            r24 = this;
            r1 = r24
            java.lang.String r0 = "Invalid metadata interval: "
        L_0x0004:
            boolean r2 = r1.zzi
            if (r2 != 0) goto L_0x0215
            r2 = -1
            r5 = 0
            com.google.android.gms.internal.ads.zzaer r6 = r1.zzh     // Catch:{ all -> 0x0043 }
            long r13 = r6.zza     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.zzgo r6 = r1.zzi(r13)     // Catch:{ all -> 0x0043 }
            r1.zzl = r6     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.zzhi r7 = r1.zzd     // Catch:{ all -> 0x0043 }
            long r8 = r7.zzb(r6)     // Catch:{ all -> 0x0043 }
            boolean r6 = r1.zzi     // Catch:{ all -> 0x0043 }
            if (r6 == 0) goto L_0x0037
            com.google.android.gms.internal.ads.zzwa r0 = r1.zze
            long r4 = r0.zzb()
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 == 0) goto L_0x0031
            com.google.android.gms.internal.ads.zzaer r2 = r1.zzh
            long r3 = r0.zzb()
            r2.zza = r3
        L_0x0031:
            com.google.android.gms.internal.ads.zzhi r0 = r1.zzd
            com.google.android.gms.internal.ads.zzgl.zza(r0)
            return
        L_0x0037:
            int r6 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r6 == 0) goto L_0x0041
            long r8 = r8 + r13
            com.google.android.gms.internal.ads.zzwl r6 = r1.zza     // Catch:{ all -> 0x0043 }
            r6.zzq.post(new com.google.android.gms.internal.ads.zzwb(r6))     // Catch:{ all -> 0x0043 }
        L_0x0041:
            r15 = r8
            goto L_0x0047
        L_0x0043:
            r0 = move-exception
            r7 = r5
            goto L_0x01f7
        L_0x0047:
            com.google.android.gms.internal.ads.zzwl r6 = r1.zza     // Catch:{ all -> 0x0043 }
            java.util.Map r7 = r7.zze()     // Catch:{ all -> 0x0043 }
            java.lang.String r8 = "icy-br"
            java.lang.Object r8 = r7.get(r8)     // Catch:{ all -> 0x0043 }
            java.util.List r8 = (java.util.List) r8     // Catch:{ all -> 0x0043 }
            java.lang.String r9 = "IcyHeaders"
            r10 = -1
            if (r8 == 0) goto L_0x0080
            java.lang.Object r8 = r8.get(r5)     // Catch:{ all -> 0x0043 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x0043 }
            int r11 = java.lang.Integer.parseInt(r8)     // Catch:{ NumberFormatException -> 0x0084 }
            int r11 = r11 * 1000
            if (r11 <= 0) goto L_0x006c
            r18 = r11
            r2 = 1
            goto L_0x0095
        L_0x006c:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x0085 }
            r12.<init>()     // Catch:{ NumberFormatException -> 0x0085 }
            java.lang.String r2 = "Invalid bitrate: "
            r12.append(r2)     // Catch:{ NumberFormatException -> 0x0085 }
            r12.append(r8)     // Catch:{ NumberFormatException -> 0x0085 }
            java.lang.String r2 = r12.toString()     // Catch:{ NumberFormatException -> 0x0085 }
            com.google.android.gms.internal.ads.zzea.zzf(r9, r2)     // Catch:{ NumberFormatException -> 0x0085 }
        L_0x0080:
            r2 = r5
            r18 = r10
            goto L_0x0095
        L_0x0084:
            r11 = r10
        L_0x0085:
            java.lang.String r2 = "Invalid bitrate header: "
            java.lang.String r3 = java.lang.String.valueOf(r8)     // Catch:{ all -> 0x0043 }
            java.lang.String r2 = r2.concat(r3)     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.zzea.zzf(r9, r2)     // Catch:{ all -> 0x0043 }
            r2 = r5
            r18 = r11
        L_0x0095:
            java.lang.String r3 = "icy-genre"
            java.lang.Object r3 = r7.get(r3)     // Catch:{ all -> 0x0043 }
            java.util.List r3 = (java.util.List) r3     // Catch:{ all -> 0x0043 }
            r8 = 0
            if (r3 == 0) goto L_0x00aa
            java.lang.Object r2 = r3.get(r5)     // Catch:{ all -> 0x0043 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0043 }
            r19 = r2
            r2 = 1
            goto L_0x00ac
        L_0x00aa:
            r19 = r8
        L_0x00ac:
            java.lang.String r3 = "icy-name"
            java.lang.Object r3 = r7.get(r3)     // Catch:{ all -> 0x0043 }
            java.util.List r3 = (java.util.List) r3     // Catch:{ all -> 0x0043 }
            if (r3 == 0) goto L_0x00c0
            java.lang.Object r2 = r3.get(r5)     // Catch:{ all -> 0x0043 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0043 }
            r20 = r2
            r2 = 1
            goto L_0x00c2
        L_0x00c0:
            r20 = r8
        L_0x00c2:
            java.lang.String r3 = "icy-url"
            java.lang.Object r3 = r7.get(r3)     // Catch:{ all -> 0x0043 }
            java.util.List r3 = (java.util.List) r3     // Catch:{ all -> 0x0043 }
            if (r3 == 0) goto L_0x00d6
            java.lang.Object r2 = r3.get(r5)     // Catch:{ all -> 0x0043 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0043 }
            r21 = r2
            r2 = 1
            goto L_0x00d8
        L_0x00d6:
            r21 = r8
        L_0x00d8:
            java.lang.String r3 = "icy-pub"
            java.lang.Object r3 = r7.get(r3)     // Catch:{ all -> 0x0043 }
            java.util.List r3 = (java.util.List) r3     // Catch:{ all -> 0x0043 }
            if (r3 == 0) goto L_0x00f2
            java.lang.Object r2 = r3.get(r5)     // Catch:{ all -> 0x0043 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0043 }
            java.lang.String r3 = "1"
            boolean r2 = r2.equals(r3)     // Catch:{ all -> 0x0043 }
            r22 = r2
            r2 = 1
            goto L_0x00f4
        L_0x00f2:
            r22 = r5
        L_0x00f4:
            java.lang.String r3 = "icy-metaint"
            java.lang.Object r3 = r7.get(r3)     // Catch:{ all -> 0x0043 }
            java.util.List r3 = (java.util.List) r3     // Catch:{ all -> 0x0043 }
            if (r3 == 0) goto L_0x0120
            java.lang.Object r3 = r3.get(r5)     // Catch:{ all -> 0x0043 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0043 }
            int r7 = java.lang.Integer.parseInt(r3)     // Catch:{ NumberFormatException -> 0x0123 }
            if (r7 <= 0) goto L_0x010e
            r23 = r7
            r2 = 1
            goto L_0x0131
        L_0x010e:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x0124 }
            r11.<init>()     // Catch:{ NumberFormatException -> 0x0124 }
            r11.append(r0)     // Catch:{ NumberFormatException -> 0x0124 }
            r11.append(r3)     // Catch:{ NumberFormatException -> 0x0124 }
            java.lang.String r11 = r11.toString()     // Catch:{ NumberFormatException -> 0x0124 }
            com.google.android.gms.internal.ads.zzea.zzf(r9, r11)     // Catch:{ NumberFormatException -> 0x0124 }
        L_0x0120:
            r23 = r10
            goto L_0x0131
        L_0x0123:
            r7 = r10
        L_0x0124:
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch:{ all -> 0x0043 }
            java.lang.String r3 = r0.concat(r3)     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.zzea.zzf(r9, r3)     // Catch:{ all -> 0x0043 }
            r23 = r7
        L_0x0131:
            if (r2 == 0) goto L_0x013a
            com.google.android.gms.internal.ads.zzagv r8 = new com.google.android.gms.internal.ads.zzagv     // Catch:{ all -> 0x0043 }
            r17 = r8
            r17.<init>(r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x0043 }
        L_0x013a:
            r6.zzs = r8     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.zzhi r2 = r1.zzd     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.zzwl r3 = r1.zza     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.zzagv r6 = r3.zzs     // Catch:{ all -> 0x0043 }
            if (r6 == 0) goto L_0x0169
            com.google.android.gms.internal.ads.zzagv r6 = r3.zzs     // Catch:{ all -> 0x0043 }
            int r6 = r6.zzf     // Catch:{ all -> 0x0043 }
            if (r6 == r10) goto L_0x0169
            com.google.android.gms.internal.ads.zzux r6 = new com.google.android.gms.internal.ads.zzux     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.zzagv r7 = r3.zzs     // Catch:{ all -> 0x0043 }
            int r7 = r7.zzf     // Catch:{ all -> 0x0043 }
            r6.<init>(r2, r7, r1)     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.zzafb r7 = r3.zzv()     // Catch:{ all -> 0x0043 }
            r1.zzm = r7     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.zzz r8 = com.google.android.gms.internal.ads.zzwl.zzc     // Catch:{ all -> 0x0043 }
            r7.zzm(r8)     // Catch:{ all -> 0x0043 }
            r8 = r6
            goto L_0x016a
        L_0x0169:
            r8 = r2
        L_0x016a:
            com.google.android.gms.internal.ads.zzwa r6 = r1.zze     // Catch:{ all -> 0x0043 }
            android.net.Uri r9 = r1.zzc     // Catch:{ all -> 0x0043 }
            java.util.Map r10 = r2.zze()     // Catch:{ all -> 0x0043 }
            com.google.android.gms.internal.ads.zzady r11 = r1.zzf     // Catch:{ all -> 0x0043 }
            r7 = r6
            r17 = r11
            r11 = r13
            r4 = r13
            r13 = r15
            r15 = r17
            r7.zzd(r8, r9, r10, r11, r13, r15)     // Catch:{ all -> 0x0189 }
            com.google.android.gms.internal.ads.zzagv r7 = r3.zzs     // Catch:{ all -> 0x0189 }
            if (r7 == 0) goto L_0x018d
            r6.zzc()     // Catch:{ all -> 0x0189 }
            goto L_0x018d
        L_0x0189:
            r0 = move-exception
            r7 = 0
            goto L_0x01f7
        L_0x018d:
            boolean r7 = r1.zzj     // Catch:{ all -> 0x0189 }
            if (r7 == 0) goto L_0x019e
            long r7 = r1.zzk     // Catch:{ all -> 0x0189 }
            r6.zzf(r4, r7)     // Catch:{ all -> 0x0189 }
            r7 = 0
            r1.zzj = r7     // Catch:{ all -> 0x019c }
        L_0x0199:
            r13 = r4
            r4 = r7
            goto L_0x01a0
        L_0x019c:
            r0 = move-exception
            goto L_0x01f7
        L_0x019e:
            r7 = 0
            goto L_0x0199
        L_0x01a0:
            if (r4 != 0) goto L_0x01d9
            boolean r5 = r1.zzi     // Catch:{ all -> 0x01ce }
            if (r5 != 0) goto L_0x01d8
            com.google.android.gms.internal.ads.zzdm r5 = r1.zzg     // Catch:{ InterruptedException -> 0x01d2 }
            r5.zza()     // Catch:{ InterruptedException -> 0x01d2 }
            com.google.android.gms.internal.ads.zzaer r8 = r1.zzh     // Catch:{ all -> 0x01ce }
            int r4 = r6.zza(r8)     // Catch:{ all -> 0x01ce }
            long r8 = r6.zzb()     // Catch:{ all -> 0x01ce }
            long r10 = r3.zzj     // Catch:{ all -> 0x01ce }
            long r10 = r10 + r13
            int r10 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r10 <= 0) goto L_0x01a0
            r5.zzd()     // Catch:{ all -> 0x01ce }
            android.os.Handler r5 = r3.zzq     // Catch:{ all -> 0x01ce }
            java.lang.Runnable r10 = r3.zzp     // Catch:{ all -> 0x01ce }
            r5.post(r10)     // Catch:{ all -> 0x01ce }
            r13 = r8
            goto L_0x01a0
        L_0x01ce:
            r0 = move-exception
            r5 = r4
        L_0x01d0:
            r2 = 1
            goto L_0x01f9
        L_0x01d2:
            java.io.InterruptedIOException r0 = new java.io.InterruptedIOException     // Catch:{ all -> 0x01ce }
            r0.<init>()     // Catch:{ all -> 0x01ce }
            throw r0     // Catch:{ all -> 0x01ce }
        L_0x01d8:
            r4 = r7
        L_0x01d9:
            r3 = 1
            if (r4 != r3) goto L_0x01de
            r5 = r7
            goto L_0x01f1
        L_0x01de:
            long r7 = r6.zzb()
            r9 = -1
            int r3 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r3 == 0) goto L_0x01f0
            com.google.android.gms.internal.ads.zzaer r3 = r1.zzh
            long r5 = r6.zzb()
            r3.zza = r5
        L_0x01f0:
            r5 = r4
        L_0x01f1:
            com.google.android.gms.internal.ads.zzgl.zza(r2)
            if (r5 == 0) goto L_0x0004
            goto L_0x0215
        L_0x01f7:
            r5 = r7
            goto L_0x01d0
        L_0x01f9:
            if (r5 == r2) goto L_0x020f
            com.google.android.gms.internal.ads.zzwa r2 = r1.zze
            long r3 = r2.zzb()
            r5 = -1
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L_0x020f
            com.google.android.gms.internal.ads.zzaer r3 = r1.zzh
            long r4 = r2.zzb()
            r3.zza = r4
        L_0x020f:
            com.google.android.gms.internal.ads.zzhi r2 = r1.zzd
            com.google.android.gms.internal.ads.zzgl.zza(r2)
            throw r0
        L_0x0215:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzwg.zzh():void");
    }
}
