package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

final class zzgcv extends zzgcx {
    public zzgcv(zzfyl zzfyl, boolean z) {
        super(zzfyl, z);
        zzz();
    }

    public final /* bridge */ /* synthetic */ Object zzD(List list) {
        ArrayList zzb = zzfzg.zzb(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            zzgcw zzgcw = (zzgcw) it2.next();
            zzb.add(zzgcw != null ? zzgcw.zza : null);
        }
        return Collections.unmodifiableList(zzb);
    }
}
