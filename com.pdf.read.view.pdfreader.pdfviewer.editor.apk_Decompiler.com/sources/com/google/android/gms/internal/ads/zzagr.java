package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Objects;

public final class zzagr implements zzau {
    public final String zza;
    public final String zzb;
    public final long zzc;
    public final long zzd;
    public final byte[] zze;
    private int zzf;

    static {
        zzx zzx = new zzx();
        zzx.zzah(MimeTypes.APPLICATION_ID3);
        zzx.zzan();
        zzx zzx2 = new zzx();
        zzx2.zzah(MimeTypes.APPLICATION_SCTE35);
        zzx2.zzan();
    }

    public zzagr(String str, String str2, long j, long j2, byte[] bArr) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = j;
        this.zzd = j2;
        this.zze = bArr;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzagr.class == obj.getClass()) {
            zzagr zzagr = (zzagr) obj;
            return this.zzc == zzagr.zzc && this.zzd == zzagr.zzd && Objects.equals(this.zza, zzagr.zza) && Objects.equals(this.zzb, zzagr.zzb) && Arrays.equals(this.zze, zzagr.zze);
        }
    }

    public final int hashCode() {
        int i = this.zzf;
        if (i != 0) {
            return i;
        }
        int hashCode = this.zza.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        int hashCode2 = this.zzb.hashCode() + (hashCode * 31);
        long j = this.zzc;
        long j2 = this.zzd;
        int hashCode3 = Arrays.hashCode(this.zze) + (((((hashCode2 * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) j2)) * 31);
        this.zzf = hashCode3;
        return hashCode3;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.zza + ", id=" + this.zzd + ", durationMs=" + this.zzc + ", value=" + this.zzb;
    }

    public final /* synthetic */ void zza(zzar zzar) {
    }
}
