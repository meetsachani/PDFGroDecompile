package com.google.android.gms.internal.ads;

import java.util.Comparator;

public abstract class zzgab implements Comparator {
    public static zzgab zzb(Comparator comparator) {
        return new zzfyb(comparator);
    }

    public static zzgab zzc() {
        return zzfzz.zza;
    }

    public abstract int compare(Object obj, Object obj2);

    public zzgab zza() {
        return new zzgak(this);
    }

    public final zzgab zzd(zzfve zzfve) {
        return new zzfxm(zzfve, this);
    }
}
