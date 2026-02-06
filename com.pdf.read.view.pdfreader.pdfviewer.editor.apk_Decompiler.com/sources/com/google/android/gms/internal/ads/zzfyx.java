package com.google.android.gms.internal.ads;

import java.util.Iterator;

final class zzfyx extends zzfwq {
    final /* synthetic */ Iterator zza;
    final /* synthetic */ zzfvq zzb;

    public zzfyx(Iterator it2, zzfvq zzfvq) {
        this.zza = it2;
        this.zzb = zzfvq;
    }

    public final Object zza() {
        zzfvq zzfvq;
        Object next;
        do {
            Iterator it2 = this.zza;
            if (it2.hasNext()) {
                zzfvq = this.zzb;
                next = it2.next();
            } else {
                zzb();
                return null;
            }
        } while (!zzfvq.zza(next));
        return next;
    }
}
