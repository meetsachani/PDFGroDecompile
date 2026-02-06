package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;

public final class zzane implements zzamz {
    private static final float[] zza = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    @Nullable
    private final zzaor zzb;
    @Nullable
    private final zzen zzc = new zzen();
    private final boolean[] zzd = new boolean[4];
    private final zzanc zze = new zzanc(128);
    @Nullable
    private final zzanr zzf = new zzanr(178, 128);
    private zzand zzg;
    private long zzh;
    private String zzi;
    private zzafb zzj;
    private boolean zzk;
    private long zzl = C.TIME_UNSET;

    public zzane(@Nullable zzaor zzaor, String str) {
        this.zzb = zzaor;
    }

    public final void zza(zzen zzen) {
        int i;
        int i2 = 3;
        zzdd.zzb(this.zzg);
        zzdd.zzb(this.zzj);
        int zzc2 = zzen.zzc();
        int zzd2 = zzen.zzd();
        byte[] zzN = zzen.zzN();
        this.zzh += (long) zzen.zza();
        this.zzj.zzr(zzen, zzen.zza());
        while (true) {
            int zza2 = zzfv.zza(zzN, zzc2, zzd2, this.zzd);
            if (zza2 == zzd2) {
                break;
            }
            int i3 = zza2 + 3;
            byte b2 = zzen.zzN()[i3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            int i4 = zza2 - zzc2;
            if (!this.zzk) {
                if (i4 > 0) {
                    this.zze.zza(zzN, zzc2, zza2);
                }
                int i5 = i4 < 0 ? -i4 : 0;
                zzanc zzanc = this.zze;
                if (zzanc.zzc(b2, i5)) {
                    zzafb zzafb = this.zzj;
                    int i6 = zzanc.zzb;
                    String str = this.zzi;
                    str.getClass();
                    byte[] copyOf = Arrays.copyOf(zzanc.zzc, zzanc.zza);
                    zzem zzem = new zzem(copyOf, copyOf.length);
                    zzem.zzo(i6);
                    zzem.zzo(4);
                    zzem.zzm();
                    zzem.zzn(8);
                    if (zzem.zzp()) {
                        zzem.zzn(4);
                        zzem.zzn(i2);
                    }
                    int zzd3 = zzem.zzd(4);
                    float f = 1.0f;
                    if (zzd3 == 15) {
                        int zzd4 = zzem.zzd(8);
                        int zzd5 = zzem.zzd(8);
                        if (zzd5 == 0) {
                            zzea.zzf("H263Reader", "Invalid aspect ratio");
                        } else {
                            f = ((float) zzd4) / ((float) zzd5);
                        }
                    } else if (zzd3 < 7) {
                        f = zza[zzd3];
                    } else {
                        zzea.zzf("H263Reader", "Invalid aspect ratio");
                    }
                    float f2 = f;
                    if (zzem.zzp()) {
                        zzem.zzn(2);
                        zzem.zzn(1);
                        if (zzem.zzp()) {
                            zzem.zzn(15);
                            zzem.zzm();
                            zzem.zzn(15);
                            zzem.zzm();
                            zzem.zzn(15);
                            zzem.zzm();
                            zzem.zzn(3);
                            zzem.zzn(11);
                            zzem.zzm();
                            zzem.zzn(15);
                            zzem.zzm();
                        }
                    }
                    if (zzem.zzd(2) != 0) {
                        zzea.zzf("H263Reader", "Unhandled video object layer shape");
                    }
                    zzem.zzm();
                    int zzd6 = zzem.zzd(16);
                    zzem.zzm();
                    if (zzem.zzp()) {
                        if (zzd6 == 0) {
                            zzea.zzf("H263Reader", "Invalid vop_increment_time_resolution");
                        } else {
                            int i7 = zzd6 - 1;
                            int i8 = 0;
                            while (i7 > 0) {
                                i7 >>= 1;
                                i8++;
                            }
                            zzem.zzn(i8);
                        }
                    }
                    zzem.zzm();
                    int zzd7 = zzem.zzd(13);
                    zzem.zzm();
                    int zzd8 = zzem.zzd(13);
                    zzem.zzm();
                    zzem.zzm();
                    zzx zzx = new zzx();
                    zzx.zzS(str);
                    zzx.zzG("video/mp2t");
                    zzx.zzah(MimeTypes.VIDEO_MP4V);
                    zzx.zzam(zzd7);
                    zzx.zzQ(zzd8);
                    zzx.zzad(f2);
                    zzx.zzT(Collections.singletonList(copyOf));
                    zzafb.zzm(zzx.zzan());
                    this.zzk = true;
                }
            }
            this.zzg.zza(zzN, zzc2, zza2);
            zzanr zzanr = this.zzf;
            if (i4 > 0) {
                zzanr.zza(zzN, zzc2, zza2);
                i = 0;
            } else {
                i = -i4;
            }
            if (zzanr.zzd(i)) {
                int zzc3 = zzfv.zzc(zzanr.zza, zzanr.zzb);
                zzen zzen2 = this.zzc;
                String str2 = zzex.zza;
                zzen2.zzJ(zzanr.zza, zzc3);
                this.zzb.zzb(this.zzl, zzen2);
            }
            if (b2 == 178) {
                if (zzen.zzN()[zza2 + 2] == 1) {
                    zzanr.zzc(178);
                }
                b2 = 178;
            }
            int i9 = zzd2 - zza2;
            this.zzg.zzb(this.zzh - ((long) i9), i9, this.zzk);
            this.zzg.zzc(b2, this.zzl);
            zzen zzen3 = zzen;
            zzc2 = i3;
            i2 = 3;
        }
        if (!this.zzk) {
            this.zze.zza(zzN, zzc2, zzd2);
        }
        this.zzg.zza(zzN, zzc2, zzd2);
        this.zzf.zza(zzN, zzc2, zzd2);
    }

    public final void zzb(zzady zzady, zzaon zzaon) {
        zzaon.zzc();
        this.zzi = zzaon.zzb();
        zzafb zzw = zzady.zzw(zzaon.zza(), 2);
        this.zzj = zzw;
        this.zzg = new zzand(zzw);
        this.zzb.zzc(zzady, zzaon);
    }

    public final void zzc(boolean z) {
        zzdd.zzb(this.zzg);
        if (z) {
            this.zzg.zzb(this.zzh, 0, this.zzk);
            this.zzg.zzd();
        }
    }

    public final void zzd(long j, int i) {
        this.zzl = j;
    }

    public final void zze() {
        zzfv.zzi(this.zzd);
        this.zze.zzb();
        zzand zzand = this.zzg;
        if (zzand != null) {
            zzand.zzd();
        }
        this.zzf.zzb();
        this.zzh = 0;
        this.zzl = C.TIME_UNSET;
    }
}
