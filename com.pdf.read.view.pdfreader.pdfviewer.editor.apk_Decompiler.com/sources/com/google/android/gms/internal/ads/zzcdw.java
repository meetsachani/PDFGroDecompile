package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.google.android.gms.ads.internal.util.client.zzf;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzv;
import com.google.firebase.sessions.settings.RemoteSettings;
import oOOO0O0O.o000ooo0.OooOOO0;

public final class zzcdw extends zzcdn implements zzcbr {
    public static final /* synthetic */ int zzd = 0;
    private zzcbs zze;
    private String zzf;
    private boolean zzg;
    private boolean zzh;
    private zzcdf zzi;
    private long zzj;
    private long zzk;

    public zzcdw(zzccb zzccb, zzcca zzcca) {
        super(zzccb);
        zzceo zzceo = new zzceo(zzccb.getContext(), zzcca, (zzccb) this.zzc.get(), (Integer) null);
        int i = zze.zza;
        zzo.zzi("ExoPlayerAdapter initialized.");
        this.zze = zzceo;
        zzceo.zzL(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v24, resolved type: com.google.android.gms.internal.ads.zzcdw} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v29, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v31, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v32, resolved type: com.google.android.gms.internal.ads.zzcdw} */
    /* JADX WARNING: type inference failed for: r3v11, types: [boolean] */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0059, code lost:
        r3 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0113, code lost:
        r3.zzx(((java.lang.Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(com.google.android.gms.internal.ads.zzbde.zzQ)).longValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0126, code lost:
        return;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ void zzb(com.google.android.gms.internal.ads.zzcdw r31) {
        /*
            r15 = r31
            java.lang.String r0 = "Timeout reached. Limit: "
            java.lang.String r1 = r15.zzf
            java.lang.String r13 = zzc(r1)
            java.lang.String r17 = "error"
            com.google.android.gms.internal.ads.zzbcv r1 = com.google.android.gms.internal.ads.zzbde.zzP     // Catch:{ Exception -> 0x0162 }
            com.google.android.gms.internal.ads.zzbdc r2 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ Exception -> 0x0162 }
            java.lang.Object r1 = r2.zzb(r1)     // Catch:{ Exception -> 0x0162 }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ Exception -> 0x0162 }
            long r1 = r1.longValue()     // Catch:{ Exception -> 0x0162 }
            r3 = 1000(0x3e8, double:4.94E-321)
            long r1 = r1 * r3
            com.google.android.gms.internal.ads.zzbcv r3 = com.google.android.gms.internal.ads.zzbde.zzu     // Catch:{ Exception -> 0x0162 }
            com.google.android.gms.internal.ads.zzbdc r4 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ Exception -> 0x0162 }
            java.lang.Object r3 = r4.zzb(r3)     // Catch:{ Exception -> 0x0162 }
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch:{ Exception -> 0x0162 }
            int r3 = r3.intValue()     // Catch:{ Exception -> 0x0162 }
            long r11 = (long) r3     // Catch:{ Exception -> 0x0162 }
            com.google.android.gms.internal.ads.zzbcv r3 = com.google.android.gms.internal.ads.zzbde.zzcc     // Catch:{ Exception -> 0x0162 }
            com.google.android.gms.internal.ads.zzbdc r4 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ Exception -> 0x0162 }
            java.lang.Object r3 = r4.zzb(r3)     // Catch:{ Exception -> 0x0162 }
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ Exception -> 0x0162 }
            boolean r3 = r3.booleanValue()     // Catch:{ Exception -> 0x0162 }
            monitor-enter(r31)     // Catch:{ Exception -> 0x0162 }
            com.google.android.gms.common.util.Clock r4 = com.google.android.gms.ads.internal.zzv.zzD()     // Catch:{ all -> 0x005c }
            long r4 = r4.currentTimeMillis()     // Catch:{ all -> 0x005c }
            long r6 = r15.zzj     // Catch:{ all -> 0x005c }
            long r4 = r4 - r6
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 > 0) goto L_0x0141
            boolean r0 = r15.zzg     // Catch:{ all -> 0x005c }
            if (r0 != 0) goto L_0x0135
            boolean r0 = r15.zzh     // Catch:{ all -> 0x005c }
            if (r0 == 0) goto L_0x0061
            monitor-exit(r31)     // Catch:{ all -> 0x005c }
            r3 = r15
            goto L_0x018e
        L_0x005c:
            r0 = move-exception
            r6 = r13
            r3 = r15
            goto L_0x015c
        L_0x0061:
            com.google.android.gms.internal.ads.zzcbs r0 = r15.zze     // Catch:{ all -> 0x005c }
            boolean r0 = r0.zzV()     // Catch:{ all -> 0x005c }
            if (r0 == 0) goto L_0x0127
            com.google.android.gms.internal.ads.zzcbs r0 = r15.zze     // Catch:{ all -> 0x005c }
            long r9 = r0.zzz()     // Catch:{ all -> 0x005c }
            r18 = 0
            int r0 = (r9 > r18 ? 1 : (r9 == r18 ? 0 : -1))
            if (r0 <= 0) goto L_0x0110
            com.google.android.gms.internal.ads.zzcbs r0 = r15.zze     // Catch:{ all -> 0x005c }
            long r6 = r0.zzv()     // Catch:{ all -> 0x005c }
            long r0 = r15.zzk     // Catch:{ all -> 0x005c }
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 == 0) goto L_0x00e8
            int r0 = (r6 > r18 ? 1 : (r6 == r18 ? 0 : -1))
            if (r0 <= 0) goto L_0x0088
            r0 = 1
        L_0x0086:
            r8 = r0
            goto L_0x008a
        L_0x0088:
            r0 = 0
            goto L_0x0086
        L_0x008a:
            java.lang.String r2 = r15.zzf     // Catch:{ all -> 0x00e3 }
            r0 = -1
            if (r3 == 0) goto L_0x0099
            com.google.android.gms.internal.ads.zzcbs r4 = r15.zze     // Catch:{ all -> 0x005c }
            long r4 = r4.zzA()     // Catch:{ all -> 0x005c }
            r20 = r4
            goto L_0x009b
        L_0x0099:
            r20 = r0
        L_0x009b:
            if (r3 == 0) goto L_0x00a6
            com.google.android.gms.internal.ads.zzcbs r4 = r15.zze     // Catch:{ all -> 0x005c }
            long r4 = r4.zzx()     // Catch:{ all -> 0x005c }
            r22 = r4
            goto L_0x00a8
        L_0x00a6:
            r22 = r0
        L_0x00a8:
            if (r3 == 0) goto L_0x00b0
            com.google.android.gms.internal.ads.zzcbs r0 = r15.zze     // Catch:{ all -> 0x005c }
            long r0 = r0.zzB()     // Catch:{ all -> 0x005c }
        L_0x00b0:
            r24 = r0
            int r0 = com.google.android.gms.internal.ads.zzcbs.zzs()     // Catch:{ all -> 0x00e3 }
            int r16 = com.google.android.gms.internal.ads.zzcbs.zzu()     // Catch:{ all -> 0x00e3 }
            r1 = r31
            r3 = r13
            r4 = r6
            r26 = r6
            r6 = r9
            r28 = r9
            r9 = r20
            r20 = r11
            r11 = r22
            r30 = r13
            r13 = r24
            r15 = r0
            r1.zzo(r2, r3, r4, r6, r8, r9, r11, r13, r15, r16)     // Catch:{ all -> 0x00df }
            r3 = r31
            r0 = r26
            r3.zzk = r0     // Catch:{ all -> 0x00da }
            r4 = r28
            goto L_0x00ef
        L_0x00da:
            r0 = move-exception
        L_0x00db:
            r6 = r30
            goto L_0x015c
        L_0x00df:
            r0 = move-exception
            r3 = r31
            goto L_0x00db
        L_0x00e3:
            r0 = move-exception
            r30 = r13
            r3 = r15
            goto L_0x00db
        L_0x00e8:
            r0 = r6
            r20 = r11
            r30 = r13
            r3 = r15
            r4 = r9
        L_0x00ef:
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 < 0) goto L_0x00fd
            java.lang.String r0 = r3.zzf     // Catch:{ all -> 0x00da }
            r6 = r30
            r3.zzj(r0, r6, r4)     // Catch:{ all -> 0x0133 }
            monitor-exit(r31)     // Catch:{ all -> 0x0133 }
            goto L_0x018e
        L_0x00fd:
            r6 = r30
            com.google.android.gms.internal.ads.zzcbs r2 = r3.zze     // Catch:{ all -> 0x0133 }
            long r4 = r2.zzw()     // Catch:{ all -> 0x0133 }
            int r2 = (r4 > r20 ? 1 : (r4 == r20 ? 0 : -1))
            if (r2 < 0) goto L_0x0112
            int r0 = (r0 > r18 ? 1 : (r0 == r18 ? 0 : -1))
            if (r0 <= 0) goto L_0x0112
            monitor-exit(r31)     // Catch:{ all -> 0x0133 }
            goto L_0x018e
        L_0x0110:
            r6 = r13
            r3 = r15
        L_0x0112:
            monitor-exit(r31)     // Catch:{ all -> 0x0133 }
            com.google.android.gms.internal.ads.zzbcv r0 = com.google.android.gms.internal.ads.zzbde.zzQ
            com.google.android.gms.internal.ads.zzbdc r1 = com.google.android.gms.ads.internal.client.zzbd.zzc()
            java.lang.Object r0 = r1.zzb(r0)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r3.zzx(r0)
            return
        L_0x0127:
            r6 = r13
            r3 = r15
            java.lang.String r17 = "exoPlayerReleased"
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x0133 }
            java.lang.String r1 = "ExoPlayer was released during preloading."
            r0.<init>(r1)     // Catch:{ all -> 0x0133 }
            throw r0     // Catch:{ all -> 0x0133 }
        L_0x0133:
            r0 = move-exception
            goto L_0x015c
        L_0x0135:
            r6 = r13
            r3 = r15
            java.lang.String r17 = "externalAbort"
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x0133 }
            java.lang.String r1 = "Abort requested before buffering finished. "
            r0.<init>(r1)     // Catch:{ all -> 0x0133 }
            throw r0     // Catch:{ all -> 0x0133 }
        L_0x0141:
            r6 = r13
            r3 = r15
            java.lang.String r17 = "downloadTimeout"
            java.io.IOException r4 = new java.io.IOException     // Catch:{ all -> 0x0133 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x0133 }
            r5.<init>(r0)     // Catch:{ all -> 0x0133 }
            r5.append(r1)     // Catch:{ all -> 0x0133 }
            java.lang.String r0 = " ms"
            r5.append(r0)     // Catch:{ all -> 0x0133 }
            java.lang.String r0 = r5.toString()     // Catch:{ all -> 0x0133 }
            r4.<init>(r0)     // Catch:{ all -> 0x0133 }
            throw r4     // Catch:{ all -> 0x0133 }
        L_0x015c:
            monitor-exit(r31)     // Catch:{ all -> 0x0133 }
            throw r0     // Catch:{ Exception -> 0x015e }
        L_0x015e:
            r0 = move-exception
        L_0x015f:
            r1 = r17
            goto L_0x0166
        L_0x0162:
            r0 = move-exception
            r6 = r13
            r3 = r15
            goto L_0x015f
        L_0x0166:
            java.lang.String r2 = r3.zzf
            java.lang.String r4 = r0.getMessage()
            java.lang.String r5 = "Failed to preload url "
            java.lang.String r7 = " Exception: "
            java.lang.String r2 = oOOO0O0O.o000ooo0.OooOOO0.OooO0O0(r5, r2, r7, r4)
            int r4 = com.google.android.gms.ads.internal.util.zze.zza
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r2)
            java.lang.String r2 = "VideoStreamExoPlayerCache.preload"
            com.google.android.gms.internal.ads.zzbzs r4 = com.google.android.gms.ads.internal.zzv.zzp()
            r4.zzv(r0, r2)
            r31.release()
            java.lang.String r0 = zzd(r1, r0)
            java.lang.String r2 = r3.zzf
            r3.zzg(r2, r6, r1, r0)
        L_0x018e:
            com.google.android.gms.internal.ads.zzcdg r0 = com.google.android.gms.ads.internal.zzv.zzA()
            com.google.android.gms.internal.ads.zzcdf r1 = r3.zzi
            r0.zzc(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcdw.zzb(com.google.android.gms.internal.ads.zzcdw):void");
    }

    public static final String zzc(String str) {
        return "cache:".concat(String.valueOf(zzf.zzk(str)));
    }

    private static String zzd(String str, Exception exc) {
        String canonicalName = exc.getClass().getCanonicalName();
        String message = exc.getMessage();
        return str + RemoteSettings.FORWARD_SLASH_STRING + canonicalName + ":" + message;
    }

    private final void zzx(long j) {
        zzs.zza.postDelayed(new zzcdv(this), j);
    }

    public final void release() {
        zzcbs zzcbs = this.zze;
        if (zzcbs != null) {
            zzcbs.zzL((zzcbr) null);
            this.zze.zzH();
        }
    }

    public final void zzD(int i, int i2) {
    }

    public final zzcbs zza() {
        synchronized (this) {
            this.zzh = true;
            notify();
        }
        this.zze.zzL((zzcbr) null);
        zzcbs zzcbs = this.zze;
        this.zze = null;
        return zzcbs;
    }

    public final void zzf() {
        synchronized (this) {
            this.zzg = true;
            notify();
            release();
        }
        String str = this.zzf;
        if (str != null) {
            zzg(this.zzf, zzc(str), "externalAbort", "Programmatic precache abort.");
        }
    }

    public final void zzi(boolean z, long j) {
        zzccb zzccb = (zzccb) this.zzc.get();
        if (zzccb != null) {
            zzcaf.zzf.execute(new zzcdu(zzccb, z, j));
        }
    }

    public final void zzk(String str, Exception exc) {
        int i = zze.zza;
        zzo.zzk("Precache error", exc);
        zzv.zzp().zzv(exc, "VideoStreamExoPlayerCache.onError");
    }

    public final void zzl(String str, Exception exc) {
        int i = zze.zza;
        zzo.zzk("Precache exception", exc);
        zzv.zzp().zzv(exc, "VideoStreamExoPlayerCache.onException");
    }

    public final void zzm(int i) {
    }

    public final void zzp(int i) {
        this.zze.zzJ(i);
    }

    public final void zzq(int i) {
        this.zze.zzK(i);
    }

    public final void zzr(int i) {
        this.zze.zzM(i);
    }

    public final void zzs(int i) {
        this.zze.zzN(i);
    }

    public final boolean zzt(String str) {
        return zzu(str, new String[]{str});
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x00a4, code lost:
        r5 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0142, code lost:
        r5 = r45;
        r6 = r46;
        r7 = r44;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:?, code lost:
        r5.zzj(r6, r7, r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean zzu(java.lang.String r46, java.lang.String[] r47) {
        /*
            r45 = this;
            r15 = r45
            r13 = r46
            r0 = r47
            r17 = 1
            r15.zzf = r13
            java.lang.String r18 = "error"
            java.lang.String r14 = zzc(r46)
            r19 = 0
            int r1 = r0.length     // Catch:{ Exception -> 0x0025 }
            android.net.Uri[] r1 = new android.net.Uri[r1]     // Catch:{ Exception -> 0x0025 }
            r2 = r19
        L_0x0017:
            int r3 = r0.length     // Catch:{ Exception -> 0x0025 }
            if (r2 >= r3) goto L_0x002b
            r3 = r0[r2]     // Catch:{ Exception -> 0x0025 }
            android.net.Uri r3 = android.net.Uri.parse(r3)     // Catch:{ Exception -> 0x0025 }
            r1[r2] = r3     // Catch:{ Exception -> 0x0025 }
            int r2 = r2 + 1
            goto L_0x0017
        L_0x0025:
            r0 = move-exception
            r6 = r13
            r7 = r14
            r5 = r15
            goto L_0x01ca
        L_0x002b:
            com.google.android.gms.internal.ads.zzcbs r0 = r15.zze     // Catch:{ Exception -> 0x0025 }
            java.lang.String r2 = r15.zzb     // Catch:{ Exception -> 0x0025 }
            r0.zzF(r1, r2)     // Catch:{ Exception -> 0x0025 }
            java.lang.ref.WeakReference r0 = r15.zzc     // Catch:{ Exception -> 0x0025 }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x0025 }
            com.google.android.gms.internal.ads.zzccb r0 = (com.google.android.gms.internal.ads.zzccb) r0     // Catch:{ Exception -> 0x0025 }
            if (r0 == 0) goto L_0x003f
            r0.zzt(r14, r15)     // Catch:{ Exception -> 0x0025 }
        L_0x003f:
            com.google.android.gms.common.util.Clock r0 = com.google.android.gms.ads.internal.zzv.zzD()     // Catch:{ Exception -> 0x0025 }
            long r20 = r0.currentTimeMillis()     // Catch:{ Exception -> 0x0025 }
            com.google.android.gms.internal.ads.zzbcv r1 = com.google.android.gms.internal.ads.zzbde.zzQ     // Catch:{ Exception -> 0x0025 }
            com.google.android.gms.internal.ads.zzbdc r2 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ Exception -> 0x0025 }
            java.lang.Object r1 = r2.zzb(r1)     // Catch:{ Exception -> 0x0025 }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ Exception -> 0x0025 }
            long r11 = r1.longValue()     // Catch:{ Exception -> 0x0025 }
            com.google.android.gms.internal.ads.zzbcv r1 = com.google.android.gms.internal.ads.zzbde.zzP     // Catch:{ Exception -> 0x0025 }
            com.google.android.gms.internal.ads.zzbdc r2 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ Exception -> 0x0025 }
            java.lang.Object r1 = r2.zzb(r1)     // Catch:{ Exception -> 0x0025 }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ Exception -> 0x0025 }
            long r1 = r1.longValue()     // Catch:{ Exception -> 0x0025 }
            r3 = 1000(0x3e8, double:4.94E-321)
            long r9 = r1 * r3
            com.google.android.gms.internal.ads.zzbcv r1 = com.google.android.gms.internal.ads.zzbde.zzu     // Catch:{ Exception -> 0x0025 }
            com.google.android.gms.internal.ads.zzbdc r2 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ Exception -> 0x0025 }
            java.lang.Object r1 = r2.zzb(r1)     // Catch:{ Exception -> 0x0025 }
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ Exception -> 0x0025 }
            int r1 = r1.intValue()     // Catch:{ Exception -> 0x0025 }
            long r6 = (long) r1     // Catch:{ Exception -> 0x0025 }
            com.google.android.gms.internal.ads.zzbcv r1 = com.google.android.gms.internal.ads.zzbde.zzcc     // Catch:{ Exception -> 0x0025 }
            com.google.android.gms.internal.ads.zzbdc r2 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ Exception -> 0x0025 }
            java.lang.Object r1 = r2.zzb(r1)     // Catch:{ Exception -> 0x0025 }
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch:{ Exception -> 0x0025 }
            boolean r22 = r1.booleanValue()     // Catch:{ Exception -> 0x0025 }
            r23 = -1
            r1 = r23
        L_0x0090:
            monitor-enter(r45)     // Catch:{ Exception -> 0x0025 }
            long r3 = r0.currentTimeMillis()     // Catch:{ all -> 0x00a7 }
            long r3 = r3 - r20
            int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r3 > 0) goto L_0x01a2
            boolean r3 = r15.zzg     // Catch:{ all -> 0x00a7 }
            if (r3 != 0) goto L_0x0195
            boolean r3 = r15.zzh     // Catch:{ all -> 0x00a7 }
            if (r3 == 0) goto L_0x00ad
            monitor-exit(r45)     // Catch:{ all -> 0x00a7 }
            r5 = r15
            goto L_0x0162
        L_0x00a7:
            r0 = move-exception
            r6 = r13
            r7 = r14
            r5 = r15
            goto L_0x01c7
        L_0x00ad:
            com.google.android.gms.internal.ads.zzcbs r3 = r15.zze     // Catch:{ all -> 0x00a7 }
            boolean r3 = r3.zzV()     // Catch:{ all -> 0x00a7 }
            if (r3 == 0) goto L_0x0188
            com.google.android.gms.internal.ads.zzcbs r3 = r15.zze     // Catch:{ all -> 0x00a7 }
            long r4 = r3.zzz()     // Catch:{ all -> 0x00a7 }
            r25 = 0
            int r3 = (r4 > r25 ? 1 : (r4 == r25 ? 0 : -1))
            if (r3 <= 0) goto L_0x0166
            com.google.android.gms.internal.ads.zzcbs r3 = r15.zze     // Catch:{ all -> 0x00a7 }
            long r27 = r3.zzv()     // Catch:{ all -> 0x00a7 }
            int r3 = (r27 > r1 ? 1 : (r27 == r1 ? 0 : -1))
            if (r3 == 0) goto L_0x0135
            int r1 = (r27 > r25 ? 1 : (r27 == r25 ? 0 : -1))
            if (r1 <= 0) goto L_0x00d2
            r8 = r17
            goto L_0x00d4
        L_0x00d2:
            r8 = r19
        L_0x00d4:
            if (r22 == 0) goto L_0x00df
            com.google.android.gms.internal.ads.zzcbs r1 = r15.zze     // Catch:{ all -> 0x00a7 }
            long r1 = r1.zzA()     // Catch:{ all -> 0x00a7 }
            r29 = r1
            goto L_0x00e1
        L_0x00df:
            r29 = r23
        L_0x00e1:
            if (r22 == 0) goto L_0x00ec
            com.google.android.gms.internal.ads.zzcbs r1 = r15.zze     // Catch:{ all -> 0x00a7 }
            long r1 = r1.zzx()     // Catch:{ all -> 0x00a7 }
            r31 = r1
            goto L_0x00ee
        L_0x00ec:
            r31 = r23
        L_0x00ee:
            if (r22 == 0) goto L_0x00f9
            com.google.android.gms.internal.ads.zzcbs r1 = r15.zze     // Catch:{ all -> 0x00a7 }
            long r1 = r1.zzB()     // Catch:{ all -> 0x00a7 }
            r33 = r1
            goto L_0x00fb
        L_0x00f9:
            r33 = r23
        L_0x00fb:
            int r16 = com.google.android.gms.internal.ads.zzcbs.zzs()     // Catch:{ all -> 0x0131 }
            int r35 = com.google.android.gms.internal.ads.zzcbs.zzu()     // Catch:{ all -> 0x0131 }
            r1 = r45
            r2 = r46
            r3 = r14
            r36 = r4
            r4 = r27
            r38 = r6
            r6 = r36
            r40 = r9
            r9 = r29
            r42 = r11
            r11 = r31
            r44 = r14
            r13 = r33
            r15 = r16
            r16 = r35
            r1.zzo(r2, r3, r4, r6, r8, r9, r11, r13, r15, r16)     // Catch:{ all -> 0x0128 }
            r1 = r27
            r3 = r36
            goto L_0x013e
        L_0x0128:
            r0 = move-exception
        L_0x0129:
            r5 = r45
            r6 = r46
            r7 = r44
            goto L_0x01c7
        L_0x0131:
            r0 = move-exception
            r44 = r14
            goto L_0x0129
        L_0x0135:
            r38 = r6
            r40 = r9
            r42 = r11
            r44 = r14
            r3 = r4
        L_0x013e:
            int r5 = (r27 > r3 ? 1 : (r27 == r3 ? 0 : -1))
            if (r5 < 0) goto L_0x014d
            r5 = r45
            r6 = r46
            r7 = r44
            r5.zzj(r6, r7, r3)     // Catch:{ all -> 0x0186 }
            monitor-exit(r45)     // Catch:{ all -> 0x0186 }
            goto L_0x0162
        L_0x014d:
            r5 = r45
            r6 = r46
            r7 = r44
            com.google.android.gms.internal.ads.zzcbs r3 = r5.zze     // Catch:{ all -> 0x0186 }
            long r3 = r3.zzw()     // Catch:{ all -> 0x0186 }
            int r3 = (r3 > r38 ? 1 : (r3 == r38 ? 0 : -1))
            if (r3 < 0) goto L_0x0163
            int r3 = (r27 > r25 ? 1 : (r27 == r25 ? 0 : -1))
            if (r3 <= 0) goto L_0x0163
            monitor-exit(r45)     // Catch:{ all -> 0x0186 }
        L_0x0162:
            return r17
        L_0x0163:
            r3 = r42
            goto L_0x016e
        L_0x0166:
            r38 = r6
            r40 = r9
            r6 = r13
            r7 = r14
            r5 = r15
            r3 = r11
        L_0x016e:
            r5.wait(r3)     // Catch:{ InterruptedException -> 0x017c }
            monitor-exit(r45)     // Catch:{ all -> 0x0186 }
            r11 = r3
            r15 = r5
            r13 = r6
            r14 = r7
            r6 = r38
            r9 = r40
            goto L_0x0090
        L_0x017c:
            java.lang.String r18 = "interrupted"
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x0186 }
            java.lang.String r1 = "Wait interrupted."
            r0.<init>(r1)     // Catch:{ all -> 0x0186 }
            throw r0     // Catch:{ all -> 0x0186 }
        L_0x0186:
            r0 = move-exception
            goto L_0x01c7
        L_0x0188:
            r6 = r13
            r7 = r14
            r5 = r15
            java.lang.String r18 = "exoPlayerReleased"
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x0186 }
            java.lang.String r1 = "ExoPlayer was released during preloading."
            r0.<init>(r1)     // Catch:{ all -> 0x0186 }
            throw r0     // Catch:{ all -> 0x0186 }
        L_0x0195:
            r6 = r13
            r7 = r14
            r5 = r15
            java.lang.String r18 = "externalAbort"
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x0186 }
            java.lang.String r1 = "Abort requested before buffering finished. "
            r0.<init>(r1)     // Catch:{ all -> 0x0186 }
            throw r0     // Catch:{ all -> 0x0186 }
        L_0x01a2:
            r40 = r9
            r6 = r13
            r7 = r14
            r5 = r15
            java.lang.String r18 = "downloadTimeout"
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x0186 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0186 }
            r1.<init>()     // Catch:{ all -> 0x0186 }
            java.lang.String r2 = "Timeout reached. Limit: "
            r1.append(r2)     // Catch:{ all -> 0x0186 }
            r2 = r40
            r1.append(r2)     // Catch:{ all -> 0x0186 }
            java.lang.String r2 = " ms"
            r1.append(r2)     // Catch:{ all -> 0x0186 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x0186 }
            r0.<init>(r1)     // Catch:{ all -> 0x0186 }
            throw r0     // Catch:{ all -> 0x0186 }
        L_0x01c7:
            monitor-exit(r45)     // Catch:{ all -> 0x0186 }
            throw r0     // Catch:{ Exception -> 0x01c9 }
        L_0x01c9:
            r0 = move-exception
        L_0x01ca:
            r1 = r18
            java.lang.String r2 = r0.getMessage()
            java.lang.String r3 = "Failed to preload url "
            java.lang.String r4 = " Exception: "
            java.lang.String r2 = oOOO0O0O.o000ooo0.OooOOO0.OooO0O0(r3, r6, r4, r2)
            int r3 = com.google.android.gms.ads.internal.util.zze.zza
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r2)
            java.lang.String r2 = "VideoStreamExoPlayerCache.preload"
            com.google.android.gms.internal.ads.zzbzs r3 = com.google.android.gms.ads.internal.zzv.zzp()
            r3.zzv(r0, r2)
            r45.release()
            java.lang.String r0 = zzd(r1, r0)
            r5.zzg(r6, r7, r1, r0)
            return r19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcdw.zzu(java.lang.String, java.lang.String[]):boolean");
    }

    public final void zzv() {
        int i = zze.zza;
        zzo.zzj("Precache onRenderedFirstFrame");
    }

    public final boolean zzw(String str, String[] strArr, zzcdf zzcdf) {
        this.zzf = str;
        this.zzi = zzcdf;
        String zzc = zzc(str);
        try {
            Uri[] uriArr = new Uri[strArr.length];
            for (int i = 0; i < strArr.length; i++) {
                uriArr[i] = Uri.parse(strArr[i]);
            }
            this.zze.zzF(uriArr, this.zzb);
            zzccb zzccb = (zzccb) this.zzc.get();
            if (zzccb != null) {
                zzccb.zzt(zzc, this);
            }
            this.zzj = zzv.zzD().currentTimeMillis();
            this.zzk = -1;
            zzx(0);
            return true;
        } catch (Exception e) {
            String OooO0O0 = OooOOO0.OooO0O0("Failed to preload url ", str, " Exception: ", e.getMessage());
            int i2 = zze.zza;
            zzo.zzj(OooO0O0);
            zzv.zzp().zzv(e, "VideoStreamExoPlayerCache.preload");
            release();
            zzg(str, zzc, "error", zzd("error", e));
            return false;
        }
    }
}
