package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

final class zzfzq extends zzfzu {
    final /* synthetic */ Comparator zza;

    public zzfzq(Comparator comparator) {
        this.zza = comparator;
    }

    public final Map zza() {
        return new TreeMap(this.zza);
    }
}
