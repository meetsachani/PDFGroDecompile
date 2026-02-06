package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Map;

final class zzhaa implements Iterator {
    private final Iterator zza;

    public zzhaa(Iterator it2) {
        this.zza = it2;
    }

    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.zza.next();
        return entry.getValue() instanceof zzhac ? new zzgzz(entry, (zzhab) null) : entry;
    }

    public final void remove() {
        this.zza.remove();
    }
}
