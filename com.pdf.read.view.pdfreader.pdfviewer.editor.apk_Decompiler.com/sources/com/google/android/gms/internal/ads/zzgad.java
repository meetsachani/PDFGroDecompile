package com.google.android.gms.internal.ads;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.AbstractMap;
import java.util.Objects;

final class zzgad extends zzfyq {
    final /* synthetic */ zzgae zza;

    public zzgad(zzgae zzgae) {
        Objects.requireNonNull(zzgae);
        this.zza = zzgae;
    }

    public final /* bridge */ /* synthetic */ Object get(int i) {
        zzgae zzgae = this.zza;
        zzfvp.zza(i, zzgae.zzc, FirebaseAnalytics.Param.INDEX);
        int i2 = i + i;
        Object obj = zzgae.zzb[i2];
        Objects.requireNonNull(obj);
        Object obj2 = zzgae.zzb[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    public final int size() {
        return this.zza.zzc;
    }

    public final boolean zzf() {
        return true;
    }
}
