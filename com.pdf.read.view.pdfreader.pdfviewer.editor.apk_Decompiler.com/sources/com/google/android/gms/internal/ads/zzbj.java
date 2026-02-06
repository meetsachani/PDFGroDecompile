package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.Objects;

public final class zzbj {
    @Nullable
    public Object zza;
    @Nullable
    public Object zzb;
    public int zzc;
    public long zzd;
    public long zze;
    public boolean zzf;
    public zzb zzg = zzb.zza;

    static {
        String str = zzex.zza;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (zzbj.class.equals(obj.getClass())) {
                zzbj zzbj = (zzbj) obj;
                return Objects.equals(this.zza, zzbj.zza) && Objects.equals(this.zzb, zzbj.zzb) && this.zzc == zzbj.zzc && this.zzd == zzbj.zzd && this.zzf == zzbj.zzf && Objects.equals(this.zzg, zzbj.zzg);
            }
        }
    }

    public final int hashCode() {
        Object obj = this.zza;
        int i = 0;
        int hashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.zzb;
        if (obj2 != null) {
            i = obj2.hashCode();
        }
        int i2 = ((((hashCode + Sdk$SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE) * 31) + i) * 31) + this.zzc;
        long j = this.zzd;
        return this.zzg.hashCode() + (((((i2 * 31) + ((int) (j ^ (j >>> 32)))) * 961) + (this.zzf ? 1 : 0)) * 31);
    }

    public final int zza(int i) {
        return this.zzg.zza(i).zzb;
    }

    public final int zzb() {
        int i = this.zzg.zzb;
        return 0;
    }

    public final int zzc(long j) {
        return -1;
    }

    public final int zzd(long j) {
        this.zzg.zzb(-1);
        return -1;
    }

    public final int zze(int i) {
        return this.zzg.zza(i).zza(-1);
    }

    public final long zzf(int i, int i2) {
        zza zza2 = this.zzg.zza(i);
        return zza2.zzb != -1 ? zza2.zzf[i2] : C.TIME_UNSET;
    }

    public final long zzg(int i) {
        long j = this.zzg.zza(i).zza;
        return 0;
    }

    public final long zzh() {
        long j = this.zzg.zzc;
        return 0;
    }

    public final zzbj zzi(@Nullable Object obj, @Nullable Object obj2, int i, long j, long j2, zzb zzb2, boolean z) {
        this.zza = obj;
        this.zzb = obj2;
        this.zzc = i;
        this.zzd = j;
        this.zze = 0;
        this.zzg = zzb2;
        this.zzf = z;
        return this;
    }

    public final boolean zzj(int i) {
        zzb();
        if (i != -1) {
            return false;
        }
        this.zzg.zzb(-1);
        return false;
    }

    public final boolean zzk(int i) {
        boolean z = this.zzg.zza(i).zzi;
        return false;
    }
}
