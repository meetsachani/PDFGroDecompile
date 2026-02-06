package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.client.zzf;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;

public final class zzcdt extends zzcdn implements zzhj {
    private static final AtomicInteger zzd = new AtomicInteger(0);
    private String zze;
    private final zzcca zzf;
    private boolean zzg;
    private final zzcds zzh = new zzcds();
    private final zzccx zzi = new zzccx();
    private ByteBuffer zzj;
    private boolean zzk;
    private final Object zzl = new Object();
    private final String zzm;
    private final int zzn;
    private boolean zzo;

    public zzcdt(zzccb zzccb, zzcca zzcca) {
        super(zzccb);
        this.zzf = zzcca;
        this.zzm = (String) zzfvn.zzd(zzccb != null ? zzccb.zzr() : null).zzb("");
        this.zzn = zzccb != null ? zzccb.zzf() : 0;
        zzd.incrementAndGet();
    }

    public static int zzi() {
        return zzd.get();
    }

    public static final String zzv(String str) {
        return "cache:".concat(String.valueOf(zzf.zzk(str)));
    }

    private final void zzx() {
        int zza = (int) this.zzh.zza();
        int zza2 = (int) this.zzi.zza(this.zzj);
        int position = this.zzj.position();
        int round = Math.round((((float) position) / ((float) zza)) * ((float) zza2));
        int zzs = zzcbs.zzs();
        int zzu = zzcbs.zzu();
        String str = this.zze;
        zzn(str, zzv(str), position, zza, (long) round, (long) zza2, round > 0, zzs, zzu);
    }

    public final void release() {
        zzd.decrementAndGet();
    }

    public final void zza(zzgj zzgj, zzgo zzgo, boolean z, int i) {
    }

    public final void zzb(zzgj zzgj, zzgo zzgo, boolean z) {
    }

    public final void zzc(zzgj zzgj, zzgo zzgo, boolean z) {
    }

    public final void zzd(zzgj zzgj, zzgo zzgo, boolean z) {
        if (zzgj instanceof zzgw) {
            this.zzh.zzb((zzgw) zzgj);
        }
    }

    public final void zzf() {
        this.zzg = true;
    }

    public final String zzk() {
        return this.zze;
    }

    public final ByteBuffer zzl() {
        synchronized (this.zzl) {
            try {
                ByteBuffer byteBuffer = this.zzj;
                if (byteBuffer != null && !this.zzk) {
                    byteBuffer.flip();
                    this.zzk = true;
                }
                this.zzg = true;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return this.zzj;
    }

    public final boolean zzm() {
        return this.zzo;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v0, resolved type: com.google.android.gms.internal.ads.zzgw} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v1, resolved type: com.google.android.gms.internal.ads.zzgw} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: com.google.android.gms.internal.ads.zzccv} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v2, resolved type: com.google.android.gms.internal.ads.zzgw} */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00e1, code lost:
        if (r1.zzj.remaining() > 0) goto L_0x00ea;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00e3, code lost:
        zzx();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00e8, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00ed, code lost:
        if (r1.zzg != false) goto L_0x012d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00ef, code lost:
        r5 = r0.currentTimeMillis();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00f7, code lost:
        if ((r5 - r16) < r11) goto L_0x00fe;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00f9, code lost:
        zzx();
        r16 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0105, code lost:
        if ((r5 - r8) > (1000 * r13)) goto L_0x010d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x012a, code lost:
        throw new java.io.IOException("Timeout exceeded. Limit: " + r13 + " sec");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x012b, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x012d, code lost:
        r3 = "externalAbort";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:?, code lost:
        r5 = r1.zzj.limit();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0150, code lost:
        throw new java.io.IOException("Precache abort at " + r5 + " bytes");
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean zzt(java.lang.String r22) {
        /*
            r21 = this;
            r1 = r21
            r2 = r22
            r1.zze = r2
            java.lang.String r3 = "error"
            java.lang.String r4 = zzv(r22)
            r5 = 0
            com.google.android.gms.internal.ads.zzgr r0 = new com.google.android.gms.internal.ads.zzgr     // Catch:{ Exception -> 0x0042 }
            r0.<init>()     // Catch:{ Exception -> 0x0042 }
            java.lang.String r6 = r1.zzb     // Catch:{ Exception -> 0x0042 }
            r0.zzf(r6)     // Catch:{ Exception -> 0x0042 }
            com.google.android.gms.internal.ads.zzcca r6 = r1.zzf     // Catch:{ Exception -> 0x0042 }
            int r7 = r6.zzd     // Catch:{ Exception -> 0x0042 }
            r0.zzc(r7)     // Catch:{ Exception -> 0x0042 }
            int r7 = r6.zze     // Catch:{ Exception -> 0x0042 }
            r0.zzd(r7)     // Catch:{ Exception -> 0x0042 }
            r7 = 1
            r0.zzb(r7)     // Catch:{ Exception -> 0x0042 }
            r0.zze(r1)     // Catch:{ Exception -> 0x0042 }
            com.google.android.gms.internal.ads.zzgw r10 = r0.zza()     // Catch:{ Exception -> 0x0042 }
            boolean r0 = r6.zzi     // Catch:{ Exception -> 0x0042 }
            if (r0 == 0) goto L_0x0047
            com.google.android.gms.internal.ads.zzccv r0 = new com.google.android.gms.internal.ads.zzccv     // Catch:{ Exception -> 0x0042 }
            android.content.Context r9 = r1.zza     // Catch:{ Exception -> 0x0042 }
            java.lang.String r11 = r1.zzm     // Catch:{ Exception -> 0x0042 }
            int r12 = r1.zzn     // Catch:{ Exception -> 0x0042 }
            r13 = 0
            r14 = 0
            r8 = r0
            r8.<init>(r9, r10, r11, r12, r13, r14)     // Catch:{ Exception -> 0x0042 }
            r10 = r0
            goto L_0x0047
        L_0x0042:
            r0 = move-exception
            r18 = r3
            goto L_0x0153
        L_0x0047:
            android.net.Uri r12 = android.net.Uri.parse(r22)     // Catch:{ Exception -> 0x0042 }
            com.google.android.gms.internal.ads.zzgo r0 = new com.google.android.gms.internal.ads.zzgo     // Catch:{ Exception -> 0x0042 }
            r15 = -1
            r17 = 0
            r13 = 0
            r11 = r0
            r11.<init>(r12, r13, r15, r17)     // Catch:{ Exception -> 0x0042 }
            r10.zzb(r0)     // Catch:{ Exception -> 0x0042 }
            java.lang.ref.WeakReference r0 = r1.zzc     // Catch:{ Exception -> 0x0042 }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x0042 }
            com.google.android.gms.internal.ads.zzccb r0 = (com.google.android.gms.internal.ads.zzccb) r0     // Catch:{ Exception -> 0x0042 }
            if (r0 == 0) goto L_0x0067
            r0.zzt(r4, r1)     // Catch:{ Exception -> 0x0042 }
        L_0x0067:
            com.google.android.gms.common.util.Clock r0 = com.google.android.gms.ads.internal.zzv.zzD()     // Catch:{ Exception -> 0x0042 }
            long r8 = r0.currentTimeMillis()     // Catch:{ Exception -> 0x0042 }
            com.google.android.gms.internal.ads.zzbcv r11 = com.google.android.gms.internal.ads.zzbde.zzQ     // Catch:{ Exception -> 0x0042 }
            com.google.android.gms.internal.ads.zzbdc r12 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ Exception -> 0x0042 }
            java.lang.Object r11 = r12.zzb(r11)     // Catch:{ Exception -> 0x0042 }
            java.lang.Long r11 = (java.lang.Long) r11     // Catch:{ Exception -> 0x0042 }
            long r11 = r11.longValue()     // Catch:{ Exception -> 0x0042 }
            com.google.android.gms.internal.ads.zzbcv r13 = com.google.android.gms.internal.ads.zzbde.zzP     // Catch:{ Exception -> 0x0042 }
            com.google.android.gms.internal.ads.zzbdc r14 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ Exception -> 0x0042 }
            java.lang.Object r13 = r14.zzb(r13)     // Catch:{ Exception -> 0x0042 }
            java.lang.Long r13 = (java.lang.Long) r13     // Catch:{ Exception -> 0x0042 }
            long r13 = r13.longValue()     // Catch:{ Exception -> 0x0042 }
            int r6 = r6.zzc     // Catch:{ Exception -> 0x0042 }
            java.nio.ByteBuffer r6 = java.nio.ByteBuffer.allocate(r6)     // Catch:{ Exception -> 0x0042 }
            r1.zzj = r6     // Catch:{ Exception -> 0x0042 }
            r6 = 8192(0x2000, float:1.14794E-41)
            byte[] r15 = new byte[r6]     // Catch:{ Exception -> 0x0042 }
            r16 = r8
        L_0x009d:
            java.nio.ByteBuffer r7 = r1.zzj     // Catch:{ Exception -> 0x0042 }
            int r7 = r7.remaining()     // Catch:{ Exception -> 0x0042 }
            int r7 = java.lang.Math.min(r7, r6)     // Catch:{ Exception -> 0x0042 }
            int r7 = r10.zza(r15, r5, r7)     // Catch:{ Exception -> 0x0042 }
            r6 = -1
            if (r7 != r6) goto L_0x00c0
            r6 = 1
            r1.zzo = r6     // Catch:{ Exception -> 0x0042 }
            com.google.android.gms.internal.ads.zzccx r0 = r1.zzi     // Catch:{ Exception -> 0x0042 }
            java.nio.ByteBuffer r6 = r1.zzj     // Catch:{ Exception -> 0x0042 }
            long r6 = r0.zza(r6)     // Catch:{ Exception -> 0x0042 }
            int r0 = (int) r6     // Catch:{ Exception -> 0x0042 }
            long r6 = (long) r0     // Catch:{ Exception -> 0x0042 }
            r1.zzj(r2, r4, r6)     // Catch:{ Exception -> 0x0042 }
        L_0x00be:
            r3 = 1
            goto L_0x00e7
        L_0x00c0:
            java.lang.Object r6 = r1.zzl     // Catch:{ Exception -> 0x0042 }
            monitor-enter(r6)     // Catch:{ Exception -> 0x0042 }
            boolean r5 = r1.zzg     // Catch:{ all -> 0x00d3 }
            if (r5 != 0) goto L_0x00d8
            java.nio.ByteBuffer r5 = r1.zzj     // Catch:{ all -> 0x00d3 }
            r18 = r3
            r3 = 0
            r5.put(r15, r3, r7)     // Catch:{ all -> 0x00d0 }
            goto L_0x00da
        L_0x00d0:
            r0 = move-exception
            goto L_0x0151
        L_0x00d3:
            r0 = move-exception
            r18 = r3
            goto L_0x0151
        L_0x00d8:
            r18 = r3
        L_0x00da:
            monitor-exit(r6)     // Catch:{ all -> 0x00d0 }
            java.nio.ByteBuffer r3 = r1.zzj     // Catch:{ Exception -> 0x00e8 }
            int r3 = r3.remaining()     // Catch:{ Exception -> 0x00e8 }
            if (r3 > 0) goto L_0x00ea
            r21.zzx()     // Catch:{ Exception -> 0x00e8 }
            goto L_0x00be
        L_0x00e7:
            return r3
        L_0x00e8:
            r0 = move-exception
            goto L_0x0153
        L_0x00ea:
            r3 = 1
            boolean r5 = r1.zzg     // Catch:{ Exception -> 0x00e8 }
            if (r5 != 0) goto L_0x012d
            long r5 = r0.currentTimeMillis()     // Catch:{ Exception -> 0x00e8 }
            long r19 = r5 - r16
            int r7 = (r19 > r11 ? 1 : (r19 == r11 ? 0 : -1))
            if (r7 < 0) goto L_0x00fe
            r21.zzx()     // Catch:{ Exception -> 0x00e8 }
            r16 = r5
        L_0x00fe:
            long r5 = r5 - r8
            r19 = 1000(0x3e8, double:4.94E-321)
            long r19 = r19 * r13
            int r5 = (r5 > r19 ? 1 : (r5 == r19 ? 0 : -1))
            if (r5 > 0) goto L_0x010d
            r3 = r18
            r5 = 0
            r6 = 8192(0x2000, float:1.14794E-41)
            goto L_0x009d
        L_0x010d:
            java.lang.String r3 = "downloadTimeout"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x012b }
            r0.<init>()     // Catch:{ Exception -> 0x012b }
            java.lang.String r5 = "Timeout exceeded. Limit: "
            r0.append(r5)     // Catch:{ Exception -> 0x012b }
            r0.append(r13)     // Catch:{ Exception -> 0x012b }
            java.lang.String r5 = " sec"
            r0.append(r5)     // Catch:{ Exception -> 0x012b }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x012b }
            java.io.IOException r5 = new java.io.IOException     // Catch:{ Exception -> 0x012b }
            r5.<init>(r0)     // Catch:{ Exception -> 0x012b }
            throw r5     // Catch:{ Exception -> 0x012b }
        L_0x012b:
            r0 = move-exception
            goto L_0x0155
        L_0x012d:
            java.lang.String r3 = "externalAbort"
            java.io.IOException r0 = new java.io.IOException     // Catch:{ Exception -> 0x012b }
            java.nio.ByteBuffer r5 = r1.zzj     // Catch:{ Exception -> 0x012b }
            int r5 = r5.limit()     // Catch:{ Exception -> 0x012b }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x012b }
            r6.<init>()     // Catch:{ Exception -> 0x012b }
            java.lang.String r7 = "Precache abort at "
            r6.append(r7)     // Catch:{ Exception -> 0x012b }
            r6.append(r5)     // Catch:{ Exception -> 0x012b }
            java.lang.String r5 = " bytes"
            r6.append(r5)     // Catch:{ Exception -> 0x012b }
            java.lang.String r5 = r6.toString()     // Catch:{ Exception -> 0x012b }
            r0.<init>(r5)     // Catch:{ Exception -> 0x012b }
            throw r0     // Catch:{ Exception -> 0x012b }
        L_0x0151:
            monitor-exit(r6)     // Catch:{ all -> 0x00d0 }
            throw r0     // Catch:{ Exception -> 0x00e8 }
        L_0x0153:
            r3 = r18
        L_0x0155:
            java.lang.Class r5 = r0.getClass()
            java.lang.String r5 = r5.getCanonicalName()
            java.lang.String r0 = r0.getMessage()
            java.lang.String r6 = ":"
            java.lang.String r0 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0oo(r5, r6, r0)
            java.lang.String r5 = "Failed to preload url "
            java.lang.String r6 = " Exception: "
            java.lang.String r5 = oOOO0O0O.o000ooo0.OooOOO0.OooO0O0(r5, r2, r6, r0)
            int r6 = com.google.android.gms.ads.internal.util.zze.zza
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r5)
            r1.zzg(r2, r4, r3, r0)
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcdt.zzt(java.lang.String):boolean");
    }
}
