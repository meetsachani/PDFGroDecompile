package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

public final class zzfzg {
    public static ArrayList zza(Iterator it2) {
        ArrayList arrayList = new ArrayList();
        it2.getClass();
        while (it2.hasNext()) {
            arrayList.add(it2.next());
        }
        return arrayList;
    }

    public static ArrayList zzb(int i) {
        zzfxn.zza(i, "initialArraySize");
        return new ArrayList(i);
    }

    public static List zzc(List list, zzfve zzfve) {
        return list instanceof RandomAccess ? new zzfzd(list, zzfve) : new zzfzf(list, zzfve);
    }
}
