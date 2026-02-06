package com.google.android.gms.internal.ads;

final class zzgza implements zzhaq {
    private static final zzgza zza = new zzgza();

    private zzgza() {
    }

    public static zzgza zza() {
        return zza;
    }

    public final zzhap zzb(Class cls) {
        Class cls2 = zzgzh.class;
        if (cls2.isAssignableFrom(cls)) {
            try {
                return (zzhap) zzgzh.zzbh(cls.asSubclass(cls2)).zzbO();
            } catch (Exception e) {
                throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
            }
        } else {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
    }

    public final boolean zzc(Class cls) {
        return zzgzh.class.isAssignableFrom(cls);
    }
}
