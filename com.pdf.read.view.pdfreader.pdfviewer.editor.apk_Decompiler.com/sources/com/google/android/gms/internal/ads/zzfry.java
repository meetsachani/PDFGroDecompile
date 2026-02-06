package com.google.android.gms.internal.ads;

public final class zzfry {
    private static final zzfry zza;
    private static volatile zzfry zzb;

    static {
        zzfry zzfry = new zzfry();
        zza = zzfry;
        zzb = zzfry;
    }

    public static zzfry zza() {
        return zzb;
    }
}
