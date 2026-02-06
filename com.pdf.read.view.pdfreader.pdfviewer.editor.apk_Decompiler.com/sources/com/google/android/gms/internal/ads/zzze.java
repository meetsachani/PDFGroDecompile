package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;

public final class zzze {
    public final int zza;
    public final zzme[] zzb;
    public final zzyw[] zzc;
    public final zzbt zzd;
    @Nullable
    public final Object zze;

    public zzze(zzme[] zzmeArr, zzyw[] zzywArr, zzbt zzbt, @Nullable Object obj) {
        int length = zzmeArr.length;
        zzdd.zzd(length == zzywArr.length);
        this.zzb = zzmeArr;
        this.zzc = (zzyw[]) zzywArr.clone();
        this.zzd = zzbt;
        this.zze = obj;
        this.zza = length;
    }

    public final boolean zza(@Nullable zzze zzze, int i) {
        return zzze != null && Objects.equals(this.zzb[i], zzze.zzb[i]) && Objects.equals(this.zzc[i], zzze.zzc[i]);
    }

    public final boolean zzb(int i) {
        return this.zzb[i] != null;
    }
}
