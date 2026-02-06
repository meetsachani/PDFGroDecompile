package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.Objects;

public final class zzbk {
    public static final Object zza = new Object();
    private static final zzap zzp;
    public Object zzb = zza;
    @Deprecated
    @Nullable
    public Object zzc;
    public zzap zzd = zzp;
    public long zze;
    public long zzf;
    public long zzg;
    public boolean zzh;
    public boolean zzi;
    @Nullable
    public zzaj zzj;
    public boolean zzk;
    public long zzl;
    public long zzm;
    public int zzn;
    public int zzo;

    static {
        zzad zzad = new zzad();
        zzad.zza("androidx.media3.common.Timeline");
        zzad.zzb(Uri.EMPTY);
        zzp = zzad.zzc();
        String str = zzex.zza;
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
        Integer.toString(8, 36);
        Integer.toString(9, 36);
        Integer.toString(10, 36);
        Integer.toString(11, 36);
        Integer.toString(12, 36);
        Integer.toString(13, 36);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (zzbk.class.equals(obj.getClass())) {
                zzbk zzbk = (zzbk) obj;
                return Objects.equals(this.zzb, zzbk.zzb) && Objects.equals(this.zzd, zzbk.zzd) && Objects.equals(this.zzj, zzbk.zzj) && this.zze == zzbk.zze && this.zzf == zzbk.zzf && this.zzg == zzbk.zzg && this.zzh == zzbk.zzh && this.zzi == zzbk.zzi && this.zzk == zzbk.zzk && this.zzm == zzbk.zzm && this.zzn == zzbk.zzn && this.zzo == zzbk.zzo;
            }
        }
    }

    public final int hashCode() {
        int hashCode = ((this.zzb.hashCode() + Sdk$SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE) * 31) + this.zzd.hashCode();
        zzaj zzaj = this.zzj;
        int hashCode2 = zzaj == null ? 0 : zzaj.hashCode();
        long j = this.zze;
        long j2 = this.zzf;
        long j3 = this.zzg;
        int i = (((((((((((((hashCode * 961) + hashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.zzh ? 1 : 0)) * 31) + (this.zzi ? 1 : 0)) * 31) + (this.zzk ? 1 : 0);
        long j4 = this.zzm;
        return ((((((i * 961) + ((int) (j4 ^ (j4 >>> 32)))) * 31) + this.zzn) * 31) + this.zzo) * 31;
    }

    public final zzbk zza(Object obj, @Nullable zzap zzap, @Nullable Object obj2, long j, long j2, long j3, boolean z, boolean z2, @Nullable zzaj zzaj, long j4, long j5, int i, int i2, long j6) {
        this.zzb = obj;
        this.zzd = zzap == null ? zzp : zzap;
        this.zzc = null;
        this.zze = C.TIME_UNSET;
        this.zzf = C.TIME_UNSET;
        this.zzg = C.TIME_UNSET;
        this.zzh = z;
        this.zzi = z2;
        this.zzj = zzaj;
        this.zzl = 0;
        this.zzm = j5;
        this.zzn = 0;
        this.zzo = 0;
        this.zzk = false;
        return this;
    }

    public final boolean zzb() {
        return this.zzj != null;
    }
}
