package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.List;
import java.util.ListIterator;

final class zzfzf extends AbstractSequentialList implements Serializable {
    final List zza;
    final zzfve zzb;

    public zzfzf(List list, zzfve zzfve) {
        list.getClass();
        this.zza = list;
        this.zzb = zzfve;
    }

    public final boolean isEmpty() {
        return this.zza.isEmpty();
    }

    public final ListIterator listIterator(int i) {
        return new zzfze(this, this.zza.listIterator(i));
    }

    public final void removeRange(int i, int i2) {
        this.zza.subList(i, i2).clear();
    }

    public final int size() {
        return this.zza.size();
    }
}
