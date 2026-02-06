package com.google.android.gms.internal.ads;

import android.os.Build;
import android.view.Display;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;

public final class zzabw {
    private final zzaat zza = new zzaat();
    @Nullable
    private final zzabu zzb;
    @Nullable
    private final zzabv zzc;
    private boolean zzd;
    @Nullable
    private Surface zze;
    private float zzf;
    private float zzg;
    private float zzh;
    private float zzi;
    private int zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private long zzq;

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000f, code lost:
        r3 = (android.hardware.display.DisplayManager) r3.getSystemService("display");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public zzabw(@androidx.annotation.Nullable android.content.Context r3) {
        /*
            r2 = this;
            r2.<init>()
            com.google.android.gms.internal.ads.zzaat r0 = new com.google.android.gms.internal.ads.zzaat
            r0.<init>()
            r2.zza = r0
            r0 = 0
            if (r3 != 0) goto L_0x000f
        L_0x000d:
            r1 = r0
            goto L_0x001e
        L_0x000f:
            java.lang.String r1 = "display"
            java.lang.Object r3 = r3.getSystemService(r1)
            android.hardware.display.DisplayManager r3 = (android.hardware.display.DisplayManager) r3
            if (r3 == 0) goto L_0x000d
            com.google.android.gms.internal.ads.zzabu r1 = new com.google.android.gms.internal.ads.zzabu
            r1.<init>(r2, r3)
        L_0x001e:
            r2.zzb = r1
            if (r1 == 0) goto L_0x0026
            com.google.android.gms.internal.ads.zzabv r0 = com.google.android.gms.internal.ads.zzabv.zza()
        L_0x0026:
            r2.zzc = r0
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.zzk = r0
            r2.zzl = r0
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2.zzf = r3
            r3 = 1065353216(0x3f800000, float:1.0)
            r2.zzi = r3
            r3 = 0
            r2.zzj = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzabw.<init>(android.content.Context):void");
    }

    public static /* bridge */ /* synthetic */ void zzb(zzabw zzabw, Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            zzabw.zzk = refreshRate;
            zzabw.zzl = (refreshRate * 80) / 100;
            return;
        }
        zzea.zzf("VideoFrameReleaseHelper", "Unable to query display refresh rate");
        zzabw.zzk = C.TIME_UNSET;
        zzabw.zzl = C.TIME_UNSET;
    }

    private final void zzk() {
        Surface surface;
        if (Build.VERSION.SDK_INT >= 30 && (surface = this.zze) != null && this.zzj != Integer.MIN_VALUE && this.zzh != 0.0f) {
            this.zzh = 0.0f;
            zzabt.zza(surface, 0.0f);
        }
    }

    private final void zzl() {
        this.zzm = 0;
        this.zzp = -1;
        this.zzn = -1;
    }

    private final void zzm() {
        if (Build.VERSION.SDK_INT >= 30 && this.zze != null) {
            zzaat zzaat = this.zza;
            float zza2 = zzaat.zzg() ? zzaat.zza() : this.zzf;
            float f = this.zzg;
            if (zza2 != f) {
                int i = (zza2 > -1.0f ? 1 : (zza2 == -1.0f ? 0 : -1));
                if (i != 0 && f != -1.0f) {
                    float f2 = 1.0f;
                    if (zzaat.zzg() && zzaat.zzd() >= 5000000000L) {
                        f2 = 0.02f;
                    }
                    if (Math.abs(zza2 - this.zzg) < f2) {
                        return;
                    }
                } else if (i == 0 && zzaat.zzb() < 30) {
                    return;
                }
                this.zzg = zza2;
                zzn(false);
            }
        }
    }

    private final void zzn(boolean z) {
        Surface surface;
        if (Build.VERSION.SDK_INT >= 30 && (surface = this.zze) != null && this.zzj != Integer.MIN_VALUE) {
            float f = 0.0f;
            if (this.zzd) {
                float f2 = this.zzg;
                if (f2 != -1.0f) {
                    f = this.zzi * f2;
                }
            }
            if (z || this.zzh != f) {
                this.zzh = f;
                zzabt.zza(surface, f);
            }
        }
    }

    public final long zza(long j) {
        long j2;
        if (this.zzp != -1) {
            zzaat zzaat = this.zza;
            if (zzaat.zzg()) {
                long zzc2 = zzaat.zzc();
                long j3 = this.zzq + ((long) (((float) ((this.zzm - this.zzp) * zzc2)) / this.zzi));
                if (Math.abs(j - j3) > 20000000) {
                    zzl();
                } else {
                    j = j3;
                }
            }
        }
        this.zzn = this.zzm;
        this.zzo = j;
        zzabv zzabv = this.zzc;
        if (!(zzabv == null || this.zzk == C.TIME_UNSET)) {
            long j4 = zzabv.zza;
            if (j4 != C.TIME_UNSET) {
                long j5 = this.zzk;
                long j6 = (((j - j4) / j5) * j5) + j4;
                if (j <= j6) {
                    j2 = j6 - j5;
                } else {
                    j2 = j6;
                    j6 = j5 + j6;
                }
                long j7 = this.zzl;
                if (j6 - j >= j - j2) {
                    j6 = j2;
                }
                return j6 - j7;
            }
        }
        return j;
    }

    public final void zzc(float f) {
        this.zzf = f;
        this.zza.zzf();
        zzm();
    }

    public final void zzd(long j) {
        long j2 = this.zzn;
        if (j2 != -1) {
            this.zzp = j2;
            this.zzq = this.zzo;
        }
        this.zzm++;
        this.zza.zze(j * 1000);
        zzm();
    }

    public final void zze(float f) {
        this.zzi = f;
        zzl();
        zzn(false);
    }

    public final void zzf() {
        zzl();
    }

    public final void zzg() {
        this.zzd = true;
        zzl();
        zzabu zzabu = this.zzb;
        if (zzabu != null) {
            zzabv zzabv = this.zzc;
            zzabv.getClass();
            zzabv.zzb();
            zzabu.zza();
        }
        zzn(false);
    }

    public final void zzh() {
        this.zzd = false;
        zzabu zzabu = this.zzb;
        if (zzabu != null) {
            zzabu.zzb();
            zzabv zzabv = this.zzc;
            zzabv.getClass();
            zzabv.zzc();
        }
        zzk();
    }

    public final void zzi(@Nullable Surface surface) {
        if (this.zze != surface) {
            zzk();
            this.zze = surface;
            zzn(true);
        }
    }

    public final void zzj(int i) {
        if (this.zzj != i) {
            this.zzj = i;
            zzn(true);
        }
    }
}
