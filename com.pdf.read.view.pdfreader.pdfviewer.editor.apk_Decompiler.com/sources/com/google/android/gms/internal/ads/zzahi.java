package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

public final class zzahi extends zzahf {
    public final int zza;
    public final int zzb;
    public final int zzc;
    public final int[] zzd;
    public final int[] zze;

    public zzahi(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.zza = i;
        this.zzb = i2;
        this.zzc = i3;
        this.zzd = iArr;
        this.zze = iArr2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzahi.class == obj.getClass()) {
            zzahi zzahi = (zzahi) obj;
            return this.zza == zzahi.zza && this.zzb == zzahi.zzb && this.zzc == zzahi.zzc && Arrays.equals(this.zzd, zzahi.zzd) && Arrays.equals(this.zze, zzahi.zze);
        }
    }

    public final int hashCode() {
        int i = this.zza + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        int hashCode = Arrays.hashCode(this.zzd) + (((((i * 31) + this.zzb) * 31) + this.zzc) * 31);
        return Arrays.hashCode(this.zze) + (hashCode * 31);
    }
}
