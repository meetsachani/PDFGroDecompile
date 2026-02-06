package com.google.android.gms.internal.ads;

import java.util.ListIterator;
import java.util.Objects;

final class zzfzc extends zzgav {
    final /* synthetic */ zzfzd zza;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zzfzc(zzfzd zzfzd, ListIterator listIterator) {
        super(listIterator);
        Objects.requireNonNull(zzfzd);
        this.zza = zzfzd;
    }

    public final Object zza(Object obj) {
        return this.zza.zzb.apply(obj);
    }
}
