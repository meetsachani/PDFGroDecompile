package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

public final class zzafi implements zzadv {
    private static final int[] zza = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    private static final int[] zzb = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    private static final byte[] zzc;
    private static final byte[] zzd;
    private final byte[] zze;
    private final zzafb zzf;
    private boolean zzg;
    private long zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private long zzm;
    private zzady zzn;
    private zzafb zzo;
    private zzafb zzp;
    private zzaeu zzq;
    private long zzr;
    private boolean zzs;

    static {
        String str = zzex.zza;
        Charset charset = StandardCharsets.UTF_8;
        zzc = "#!AMR\n".getBytes(charset);
        zzd = "#!AMR-WB\n".getBytes(charset);
    }

    public zzafi() {
        throw null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0039 A[Catch:{ EOFException -> 0x00ac }] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x003f A[Catch:{ EOFException -> 0x00ac }] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0051  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final int zza(com.google.android.gms.internal.ads.zzadw r14) throws java.io.IOException {
        /*
            r13 = this;
            java.lang.String r0 = "Illegal AMR "
            java.lang.String r1 = "Invalid padding bits for frame header "
            int r2 = r13.zzj
            r3 = -1
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L_0x000c
            goto L_0x0056
        L_0x000c:
            r14.zzj()     // Catch:{ EOFException -> 0x00ac }
            byte[] r2 = r13.zze     // Catch:{ EOFException -> 0x00ac }
            r14.zzh(r2, r5, r4)     // Catch:{ EOFException -> 0x00ac }
            byte r2 = r2[r5]     // Catch:{ EOFException -> 0x00ac }
            r6 = r2 & 131(0x83, float:1.84E-43)
            r7 = 0
            if (r6 > 0) goto L_0x009b
            int r1 = r2 >> 3
            boolean r2 = r13.zzg     // Catch:{ EOFException -> 0x00ac }
            r1 = r1 & 15
            if (r2 == 0) goto L_0x002c
            r6 = 10
            if (r1 < r6) goto L_0x0037
            r6 = 13
            if (r1 <= r6) goto L_0x002c
            goto L_0x0037
        L_0x002c:
            if (r2 != 0) goto L_0x007b
            r6 = 12
            if (r1 < r6) goto L_0x0037
            r6 = 14
            if (r1 > r6) goto L_0x0037
            goto L_0x007b
        L_0x0037:
            if (r2 == 0) goto L_0x003f
            int[] r0 = zzb     // Catch:{ EOFException -> 0x00ac }
            r0 = r0[r1]     // Catch:{ EOFException -> 0x00ac }
        L_0x003d:
            r2 = r0
            goto L_0x0044
        L_0x003f:
            int[] r0 = zza     // Catch:{ EOFException -> 0x00ac }
            r0 = r0[r1]     // Catch:{ EOFException -> 0x00ac }
            goto L_0x003d
        L_0x0044:
            r13.zzi = r2     // Catch:{ EOFException -> 0x00ac }
            r13.zzj = r2
            int r0 = r13.zzk
            if (r0 != r3) goto L_0x004f
            r13.zzk = r2
            r0 = r2
        L_0x004f:
            if (r0 != r2) goto L_0x0056
            int r0 = r13.zzl
            int r0 = r0 + r4
            r13.zzl = r0
        L_0x0056:
            com.google.android.gms.internal.ads.zzafb r0 = r13.zzp
            int r14 = r0.zzf(r14, r2, r4)
            if (r14 != r3) goto L_0x005f
            return r3
        L_0x005f:
            int r0 = r13.zzj
            int r0 = r0 - r14
            r13.zzj = r0
            if (r0 <= 0) goto L_0x0067
            return r5
        L_0x0067:
            com.google.android.gms.internal.ads.zzafb r6 = r13.zzp
            long r7 = r13.zzh
            int r10 = r13.zzi
            r11 = 0
            r12 = 0
            r9 = 1
            r6.zzt(r7, r9, r10, r11, r12)
            long r0 = r13.zzh
            r2 = 20000(0x4e20, double:9.8813E-320)
            long r0 = r0 + r2
            r13.zzh = r0
            return r5
        L_0x007b:
            java.lang.String r14 = "WB"
            java.lang.String r5 = "NB"
            if (r4 == r2) goto L_0x0082
            r14 = r5
        L_0x0082:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ EOFException -> 0x00ac }
            r2.<init>(r0)     // Catch:{ EOFException -> 0x00ac }
            r2.append(r14)     // Catch:{ EOFException -> 0x00ac }
            java.lang.String r14 = " frame type "
            r2.append(r14)     // Catch:{ EOFException -> 0x00ac }
            r2.append(r1)     // Catch:{ EOFException -> 0x00ac }
            java.lang.String r14 = r2.toString()     // Catch:{ EOFException -> 0x00ac }
            com.google.android.gms.internal.ads.zzaz r14 = com.google.android.gms.internal.ads.zzaz.zza(r14, r7)     // Catch:{ EOFException -> 0x00ac }
            throw r14     // Catch:{ EOFException -> 0x00ac }
        L_0x009b:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ EOFException -> 0x00ac }
            r14.<init>(r1)     // Catch:{ EOFException -> 0x00ac }
            r14.append(r2)     // Catch:{ EOFException -> 0x00ac }
            java.lang.String r14 = r14.toString()     // Catch:{ EOFException -> 0x00ac }
            com.google.android.gms.internal.ads.zzaz r14 = com.google.android.gms.internal.ads.zzaz.zza(r14, r7)     // Catch:{ EOFException -> 0x00ac }
            throw r14     // Catch:{ EOFException -> 0x00ac }
        L_0x00ac:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzafi.zza(com.google.android.gms.internal.ads.zzadw):int");
    }

    private static boolean zzg(zzadw zzadw, byte[] bArr) throws IOException {
        zzadw.zzj();
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        zzadw.zzh(bArr2, 0, length);
        return Arrays.equals(bArr2, bArr);
    }

    private final boolean zzh(zzadw zzadw) throws IOException {
        byte[] bArr = zzc;
        if (zzg(zzadw, bArr)) {
            this.zzg = false;
            zzadw.zzk(bArr.length);
            return true;
        }
        byte[] bArr2 = zzd;
        if (!zzg(zzadw, bArr2)) {
            return false;
        }
        this.zzg = true;
        zzadw.zzk(bArr2.length);
        return true;
    }

    public final int zzb(zzadw zzadw, zzaer zzaer) throws IOException {
        zzdd.zzb(this.zzo);
        String str = zzex.zza;
        if (zzadw.zzf() != 0 || zzh(zzadw)) {
            if (!this.zzs) {
                this.zzs = true;
                boolean z = this.zzg;
                String str2 = MimeTypes.AUDIO_AMR_WB;
                String str3 = true != z ? "audio/amr" : str2;
                if (true != z) {
                    str2 = MimeTypes.AUDIO_AMR_NB;
                }
                int i = true != z ? 8000 : 16000;
                int i2 = z ? zzb[8] : zza[7];
                zzafb zzafb = this.zzo;
                zzx zzx = new zzx();
                zzx.zzG(str3);
                zzx.zzah(str2);
                zzx.zzX(i2);
                zzx.zzD(1);
                zzx.zzai(i);
                zzafb.zzm(zzx.zzan());
            }
            int zza2 = zza(zzadw);
            if (this.zzq == null) {
                zzaet zzaet = new zzaet(C.TIME_UNSET, 0);
                this.zzq = zzaet;
                this.zzn.zzP(zzaet);
            }
            return zza2 == -1 ? -1 : 0;
        }
        throw zzaz.zza("Could not find AMR header.", (Throwable) null);
    }

    public final /* synthetic */ zzadv zzc() {
        return this;
    }

    public final /* synthetic */ List zzd() {
        return zzfyq.zzn();
    }

    public final void zze(zzady zzady) {
        this.zzn = zzady;
        zzafb zzw = zzady.zzw(0, 1);
        this.zzo = zzw;
        this.zzp = zzw;
        zzady.zzG();
    }

    public final void zzf(long j, long j2) {
        this.zzh = 0;
        this.zzi = 0;
        this.zzj = 0;
        this.zzr = j2;
        this.zzm = 0;
    }

    public final boolean zzi(zzadw zzadw) throws IOException {
        return zzh(zzadw);
    }

    public zzafi(int i) {
        this.zze = new byte[1];
        this.zzk = -1;
        zzadr zzadr = new zzadr();
        this.zzf = zzadr;
        this.zzp = zzadr;
    }
}
