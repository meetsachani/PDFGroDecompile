package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.List;

final class zzagj implements zzadv {
    private final zzen zza = new zzen(6);
    private zzady zzb;
    private int zzc;
    private int zzd;
    private int zze;
    private long zzf = -1;
    @Nullable
    private zzahm zzg;
    private zzadw zzh;
    private zzagm zzi;
    @Nullable
    private zzajj zzj;

    private final int zza(zzadw zzadw) throws IOException {
        zzen zzen = this.zza;
        zzen.zzI(2);
        ((zzadl) zzadw).zzm(zzen.zzN(), 0, 2, false);
        return zzen.zzq();
    }

    private final void zzg() {
        zzady zzady = this.zzb;
        zzady.getClass();
        zzady.zzG();
        this.zzb.zzP(new zzaet(C.TIME_UNSET, 0));
        this.zzc = 6;
    }

    /* JADX WARNING: Removed duplicated region for block: B:79:0x0187  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int zzb(com.google.android.gms.internal.ads.zzadw r25, com.google.android.gms.internal.ads.zzaer r26) throws java.io.IOException {
        /*
            r24 = this;
            r0 = r24
            r1 = r25
            r2 = r26
            r3 = -1
            r4 = 0
            r5 = 1
            int r6 = r0.zzc
            r7 = 4
            r8 = -1
            r10 = 2
            if (r6 == 0) goto L_0x01b0
            if (r6 == r5) goto L_0x0198
            if (r6 == r10) goto L_0x00d6
            r8 = 5
            if (r6 == r7) goto L_0x004c
            if (r6 == r8) goto L_0x0024
            r1 = 6
            if (r6 != r1) goto L_0x001e
            return r3
        L_0x001e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x0024:
            com.google.android.gms.internal.ads.zzagm r3 = r0.zzi
            if (r3 == 0) goto L_0x002c
            com.google.android.gms.internal.ads.zzadw r3 = r0.zzh
            if (r1 == r3) goto L_0x0037
        L_0x002c:
            r0.zzh = r1
            com.google.android.gms.internal.ads.zzagm r3 = new com.google.android.gms.internal.ads.zzagm
            long r6 = r0.zzf
            r3.<init>(r1, r6)
            r0.zzi = r3
        L_0x0037:
            com.google.android.gms.internal.ads.zzajj r1 = r0.zzj
            r1.getClass()
            com.google.android.gms.internal.ads.zzagm r3 = r0.zzi
            int r1 = r1.zzb(r3, r2)
            if (r1 != r5) goto L_0x004b
            long r3 = r2.zza
            long r5 = r0.zzf
            long r3 = r3 + r5
            r2.zza = r3
        L_0x004b:
            return r1
        L_0x004c:
            long r9 = r25.zzf()
            long r11 = r0.zzf
            int r3 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r3 != 0) goto L_0x00d3
            com.google.android.gms.internal.ads.zzen r2 = r0.zza
            byte[] r2 = r2.zzN()
            boolean r2 = r1.zzm(r2, r4, r5, r5)
            if (r2 != 0) goto L_0x0066
            r24.zzg()
            goto L_0x00d2
        L_0x0066:
            r25.zzj()
            com.google.android.gms.internal.ads.zzajj r2 = r0.zzj
            if (r2 != 0) goto L_0x0078
            com.google.android.gms.internal.ads.zzajj r2 = new com.google.android.gms.internal.ads.zzajj
            com.google.android.gms.internal.ads.zzakr r3 = com.google.android.gms.internal.ads.zzakr.zza
            r6 = 8
            r2.<init>(r3, r6)
            r0.zzj = r2
        L_0x0078:
            com.google.android.gms.internal.ads.zzagm r2 = new com.google.android.gms.internal.ads.zzagm
            long r9 = r0.zzf
            r2.<init>(r1, r9)
            r0.zzi = r2
            com.google.android.gms.internal.ads.zzajj r1 = r0.zzj
            boolean r1 = r1.zzi(r2)
            if (r1 == 0) goto L_0x00cf
            com.google.android.gms.internal.ads.zzajj r1 = r0.zzj
            com.google.android.gms.internal.ads.zzago r2 = new com.google.android.gms.internal.ads.zzago
            long r9 = r0.zzf
            com.google.android.gms.internal.ads.zzady r3 = r0.zzb
            r3.getClass()
            r2.<init>(r9, r3)
            r1.zze(r2)
            com.google.android.gms.internal.ads.zzahm r1 = r0.zzg
            r1.getClass()
            com.google.android.gms.internal.ads.zzady r2 = r0.zzb
            r2.getClass()
            r3 = 1024(0x400, float:1.435E-42)
            com.google.android.gms.internal.ads.zzafb r2 = r2.zzw(r3, r7)
            com.google.android.gms.internal.ads.zzx r3 = new com.google.android.gms.internal.ads.zzx
            r3.<init>()
            java.lang.String r6 = "image/jpeg"
            r3.zzG(r6)
            com.google.android.gms.internal.ads.zzav r6 = new com.google.android.gms.internal.ads.zzav
            r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            com.google.android.gms.internal.ads.zzau[] r5 = new com.google.android.gms.internal.ads.zzau[r5]
            r5[r4] = r1
            r6.<init>(r9, r5)
            r3.zzaa(r6)
            com.google.android.gms.internal.ads.zzz r1 = r3.zzan()
            r2.zzm(r1)
            r0.zzc = r8
            goto L_0x00d2
        L_0x00cf:
            r24.zzg()
        L_0x00d2:
            return r4
        L_0x00d3:
            r2.zza = r11
            return r5
        L_0x00d6:
            int r2 = r0.zzd
            r5 = 65505(0xffe1, float:9.1792E-41)
            if (r2 != r5) goto L_0x018f
            com.google.android.gms.internal.ads.zzen r2 = new com.google.android.gms.internal.ads.zzen
            int r5 = r0.zze
            r2.<init>((int) r5)
            byte[] r5 = r2.zzN()
            int r6 = r0.zze
            r1.zzi(r5, r4, r6)
            com.google.android.gms.internal.ads.zzahm r5 = r0.zzg
            if (r5 != 0) goto L_0x018d
            java.lang.String r5 = r2.zzy(r4)
            java.lang.String r6 = "http://ns.adobe.com/xap/1.0/"
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto L_0x018d
            java.lang.String r2 = r2.zzy(r4)
            if (r2 == 0) goto L_0x018d
            long r5 = r25.zzd()
            int r1 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r1 != 0) goto L_0x010e
        L_0x010b:
            r7 = 0
            goto L_0x0183
        L_0x010e:
            com.google.android.gms.internal.ads.zzagl r1 = com.google.android.gms.internal.ads.zzagp.zza(r2)
            if (r1 != 0) goto L_0x0115
            goto L_0x010b
        L_0x0115:
            java.util.List r2 = r1.zzb
            int r11 = r2.size()
            if (r11 >= r10) goto L_0x011e
            goto L_0x010b
        L_0x011e:
            int r10 = r2.size()
            int r10 = r10 + r3
            r11 = r4
            r12 = r8
            r14 = r12
            r18 = r14
            r20 = r18
        L_0x012a:
            if (r10 < 0) goto L_0x0167
            java.lang.Object r16 = r2.get(r10)
            r7 = r16
            com.google.android.gms.internal.ads.zzagk r7 = (com.google.android.gms.internal.ads.zzagk) r7
            java.lang.String r4 = r7.zza
            java.lang.String r8 = "video/mp4"
            boolean r4 = r8.equals(r4)
            r4 = r4 | r11
            if (r10 != 0) goto L_0x014a
            long r7 = r7.zzc
            long r5 = r5 - r7
            r7 = 0
        L_0x0144:
            r22 = r5
            r5 = r7
            r7 = r22
            goto L_0x014f
        L_0x014a:
            long r7 = r7.zzb
            long r7 = r5 - r7
            goto L_0x0144
        L_0x014f:
            if (r4 == 0) goto L_0x015b
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r9 == 0) goto L_0x015b
            long r20 = r7 - r5
            r18 = r5
            r11 = 0
            goto L_0x015c
        L_0x015b:
            r11 = r4
        L_0x015c:
            if (r10 != 0) goto L_0x015f
            r14 = r7
        L_0x015f:
            if (r10 != 0) goto L_0x0162
            r12 = r5
        L_0x0162:
            int r10 = r10 + r3
            r4 = 0
            r8 = -1
            goto L_0x012a
        L_0x0167:
            r4 = r8
            int r2 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            if (r2 == 0) goto L_0x010b
            int r2 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            if (r2 == 0) goto L_0x010b
            int r2 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r2 == 0) goto L_0x010b
            int r2 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r2 != 0) goto L_0x0179
            goto L_0x010b
        L_0x0179:
            long r1 = r1.zza
            com.google.android.gms.internal.ads.zzahm r7 = new com.google.android.gms.internal.ads.zzahm
            r11 = r7
            r16 = r1
            r11.<init>(r12, r14, r16, r18, r20)
        L_0x0183:
            r0.zzg = r7
            if (r7 == 0) goto L_0x018b
            long r1 = r7.zzd
            r0.zzf = r1
        L_0x018b:
            r2 = 0
            goto L_0x0195
        L_0x018d:
            r2 = r4
            goto L_0x0195
        L_0x018f:
            int r2 = r0.zze
            r1.zzk(r2)
            goto L_0x018b
        L_0x0195:
            r0.zzc = r2
            return r2
        L_0x0198:
            r2 = r4
            com.google.android.gms.internal.ads.zzen r3 = r0.zza
            r3.zzI(r10)
            byte[] r4 = r3.zzN()
            r1.zzi(r4, r2, r10)
            int r1 = r3.zzq()
            int r1 = r1 + -2
            r0.zze = r1
            r0.zzc = r10
            return r2
        L_0x01b0:
            r2 = r4
            com.google.android.gms.internal.ads.zzen r3 = r0.zza
            r3.zzI(r10)
            byte[] r4 = r3.zzN()
            r1.zzi(r4, r2, r10)
            int r1 = r3.zzq()
            r0.zzd = r1
            r2 = 65498(0xffda, float:9.1782E-41)
            if (r1 != r2) goto L_0x01d8
            long r1 = r0.zzf
            r3 = -1
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L_0x01d4
            r0.zzc = r7
        L_0x01d2:
            r1 = 0
            goto L_0x01ea
        L_0x01d4:
            r24.zzg()
            goto L_0x01d2
        L_0x01d8:
            r2 = 65488(0xffd0, float:9.1768E-41)
            if (r1 < r2) goto L_0x01e2
            r2 = 65497(0xffd9, float:9.1781E-41)
            if (r1 <= r2) goto L_0x01d2
        L_0x01e2:
            r2 = 65281(0xff01, float:9.1478E-41)
            if (r1 == r2) goto L_0x01d2
            r0.zzc = r5
            goto L_0x01d2
        L_0x01ea:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzagj.zzb(com.google.android.gms.internal.ads.zzadw, com.google.android.gms.internal.ads.zzaer):int");
    }

    public final /* synthetic */ zzadv zzc() {
        return this;
    }

    public final /* synthetic */ List zzd() {
        return zzfyq.zzn();
    }

    public final void zze(zzady zzady) {
        this.zzb = zzady;
    }

    public final void zzf(long j, long j2) {
        if (j == 0) {
            this.zzc = 0;
            this.zzj = null;
        } else if (this.zzc == 5) {
            zzajj zzajj = this.zzj;
            zzajj.getClass();
            zzajj.zzf(j, j2);
        }
    }

    public final boolean zzi(zzadw zzadw) throws IOException {
        if (zza(zzadw) != 65496) {
            return false;
        }
        int zza2 = zza(zzadw);
        this.zzd = zza2;
        if (zza2 == 65504) {
            zzen zzen = this.zza;
            zzen.zzI(2);
            zzadl zzadl = (zzadl) zzadw;
            zzadl.zzm(zzen.zzN(), 0, 2, false);
            zzadl.zzl(zzen.zzq() - 2, false);
            zza2 = zza(zzadw);
            this.zzd = zza2;
        }
        if (zza2 == 65505) {
            zzadl zzadl2 = (zzadl) zzadw;
            zzadl2.zzl(2, false);
            zzen zzen2 = this.zza;
            zzen2.zzI(6);
            zzadl2.zzm(zzen2.zzN(), 0, 6, false);
            return zzen2.zzu() == 1165519206 && zzen2.zzq() == 0;
        }
    }
}
