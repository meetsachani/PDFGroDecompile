package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Collections;
import java.util.Set;

final class zzgam extends zzgaq {
    final /* synthetic */ Set zza;
    final /* synthetic */ Set zzb;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zzgam(Set set, Set set2) {
        super((zzgar) null);
        this.zza = set;
        this.zzb = set2;
    }

    public final boolean contains(Object obj) {
        return this.zza.contains(obj) && this.zzb.contains(obj);
    }

    public final boolean containsAll(Collection collection) {
        return this.zza.containsAll(collection) && this.zzb.containsAll(collection);
    }

    public final boolean isEmpty() {
        return Collections.disjoint(this.zzb, this.zza);
    }

    public final int size() {
        int i = 0;
        for (Object contains : this.zza) {
            if (this.zzb.contains(contains)) {
                i++;
            }
        }
        return i;
    }

    public final int zza() {
        return Math.min(zzgaq.zzd(this.zza), zzgaq.zzd(this.zzb));
    }

    public final int zzb() {
        return 0;
    }

    /* renamed from: zzc */
    public final zzgaw iterator() {
        return new zzgal(this, this.zza, this.zzb);
    }
}
