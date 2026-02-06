package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

final class zzgal extends zzfwq {
    final Iterator zza;
    final /* synthetic */ Set zzb;
    final /* synthetic */ Set zzc;

    public zzgal(zzgam zzgam, Set set, Set set2) {
        this.zzb = set;
        this.zzc = set2;
        Objects.requireNonNull(zzgam);
        this.zza = set.iterator();
    }

    public final Object zza() {
        Set set;
        Object next;
        do {
            Iterator it2 = this.zza;
            if (it2.hasNext()) {
                set = this.zzc;
                next = it2.next();
            } else {
                zzb();
                return null;
            }
        } while (!set.contains(next));
        return next;
    }
}
