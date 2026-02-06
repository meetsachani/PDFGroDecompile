package com.google.android.gms.internal.ads;

import java.util.Iterator;

public final class zzfza {
    public static Object zza(Iterator it2) {
        if (!it2.hasNext()) {
            return null;
        }
        Object next = it2.next();
        it2.remove();
        return next;
    }

    public static void zzb(Iterator it2) {
        while (it2.hasNext()) {
            it2.next();
            it2.remove();
        }
    }
}
