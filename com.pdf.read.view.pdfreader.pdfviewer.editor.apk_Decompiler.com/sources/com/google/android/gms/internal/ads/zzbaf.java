package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.Objects;

final class zzbaf implements Comparator {
    public zzbaf(zzbah zzbah) {
        Objects.requireNonNull(zzbah);
    }

    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        zzbal zzbal = (zzbal) obj;
        zzbal zzbal2 = (zzbal) obj2;
        int i = zzbal.zzc - zzbal2.zzc;
        return i != 0 ? i : Long.compare(zzbal.zza, zzbal2.zza);
    }
}
