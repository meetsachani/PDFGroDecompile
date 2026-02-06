package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;

final class zzaij implements zzaig {
    private final long zza;
    private final int zzb;
    private final long zzc;
    private final int zzd;
    private final long zze;
    private final long zzf;
    @Nullable
    private final long[] zzg;

    private zzaij(long j, int i, long j2, int i2, long j3, @Nullable long[] jArr) {
        this.zza = j;
        this.zzb = i;
        this.zzc = j2;
        this.zzd = i2;
        this.zze = j3;
        this.zzg = jArr;
        this.zzf = j3 != -1 ? j + j3 : -1;
    }

    @Nullable
    public static zzaij zzb(zzaii zzaii, long j) {
        long zza2 = zzaii.zza();
        if (zza2 == C.TIME_UNSET) {
            return null;
        }
        zzaen zzaen = zzaii.zza;
        return new zzaij(j, zzaen.zzc, zza2, zzaen.zzf, zzaii.zzc, zzaii.zzf);
    }

    private final long zzf(int i) {
        return (this.zzc * ((long) i)) / 100;
    }

    public final long zza() {
        return this.zzc;
    }

    public final int zzc() {
        return this.zzd;
    }

    public final long zzd() {
        return this.zzf;
    }

    public final long zze(long j) {
        if (!zzh()) {
            return 0;
        }
        long j2 = j - this.zza;
        if (j2 <= ((long) this.zzb)) {
            return 0;
        }
        long[] jArr = this.zzg;
        zzdd.zzb(jArr);
        double d = (((double) j2) * 256.0d) / ((double) this.zze);
        int zzd2 = zzex.zzd(jArr, (long) d, true, true);
        long zzf2 = zzf(zzd2);
        long j3 = jArr[zzd2];
        int i = zzd2 + 1;
        long zzf3 = zzf(i);
        long j4 = zzd2 == 99 ? 256 : jArr[i];
        return Math.round((j3 == j4 ? 0.0d : (d - ((double) j3)) / ((double) (j4 - j3))) * ((double) (zzf3 - zzf2))) + zzf2;
    }

    public final zzaes zzg(long j) {
        if (!zzh()) {
            zzaev zzaev = new zzaev(0, this.zza + ((long) this.zzb));
            return new zzaes(zzaev, zzaev);
        }
        long j2 = this.zzc;
        String str = zzex.zza;
        long max = Math.max(0, Math.min(j, j2));
        double d = (((double) max) * 100.0d) / ((double) j2);
        double d2 = 0.0d;
        if (d > 0.0d) {
            if (d >= 100.0d) {
                d2 = 256.0d;
            } else {
                int i = (int) d;
                long[] jArr = this.zzg;
                zzdd.zzb(jArr);
                double d3 = (double) jArr[i];
                d2 = (((i == 99 ? 256.0d : (double) jArr[i + 1]) - d3) * (d - ((double) i))) + d3;
            }
        }
        long j3 = this.zze;
        zzaev zzaev2 = new zzaev(max, this.zza + Math.max((long) this.zzb, Math.min(Math.round((d2 / 256.0d) * ((double) j3)), j3 - 1)));
        return new zzaes(zzaev2, zzaev2);
    }

    public final boolean zzh() {
        return this.zzg != null;
    }
}
