package com.google.android.gms.internal.ads;

public final class zzhfl extends zzgzh implements zzhat {
    /* access modifiers changed from: private */
    public static final zzhfl zza;
    private static volatile zzhba zzb;
    private int zzc;
    private int zzd;
    private String zze = "";

    static {
        zzhfl zzhfl = new zzhfl();
        zza = zzhfl;
        zzgzh.zzbZ(zzhfl.class, zzhfl);
    }

    private zzhfl() {
    }

    public final Object zzdd(zzgzg zzgzg, Object obj, Object obj2) {
        int ordinal = zzgzg.ordinal();
        if (ordinal == 0) {
            return (byte) 1;
        }
        if (ordinal == 2) {
            return zzgzh.zzbQ(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", zzhfk.zza, "zze"});
        } else if (ordinal == 3) {
            return new zzhfl();
        } else {
            if (ordinal == 4) {
                return new zzhfj((zzhfx) null);
            }
            if (ordinal == 5) {
                return zza;
            }
            if (ordinal == 6) {
                zzhba zzhba = zzb;
                if (zzhba == null) {
                    synchronized (zzhfl.class) {
                        try {
                            zzhba = zzb;
                            if (zzhba == null) {
                                zzhba = new zzgzc(zza);
                                zzb = zzhba;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                return zzhba;
            }
            throw null;
        }
    }
}
