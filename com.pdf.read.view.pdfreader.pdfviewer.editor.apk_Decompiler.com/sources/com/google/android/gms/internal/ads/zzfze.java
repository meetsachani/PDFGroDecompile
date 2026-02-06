package com.google.android.gms.internal.ads;

import java.util.ListIterator;
import java.util.Objects;

final class zzfze extends zzgav {
    final /* synthetic */ zzfzf zza;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zzfze(zzfzf zzfzf, ListIterator listIterator) {
        super(listIterator);
        Objects.requireNonNull(zzfzf);
        this.zza = zzfzf;
    }

    public final Object zza(Object obj) {
        return this.zza.zzb.apply(obj);
    }
}
