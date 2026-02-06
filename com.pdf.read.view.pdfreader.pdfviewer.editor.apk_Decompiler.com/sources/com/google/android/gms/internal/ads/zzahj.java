package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.PrivFrame;
import java.util.Arrays;
import java.util.Objects;

public final class zzahj extends zzahf {
    public final String zza;
    public final byte[] zzb;

    public zzahj(String str, byte[] bArr) {
        super(PrivFrame.ID);
        this.zza = str;
        this.zzb = bArr;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzahj.class == obj.getClass()) {
            zzahj zzahj = (zzahj) obj;
            return Objects.equals(this.zza, zzahj.zza) && Arrays.equals(this.zzb, zzahj.zzb);
        }
    }

    public final int hashCode() {
        int hashCode = this.zza.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        return Arrays.hashCode(this.zzb) + (hashCode * 31);
    }

    public final String toString() {
        return this.zzf + ": owner=" + this.zza;
    }
}
