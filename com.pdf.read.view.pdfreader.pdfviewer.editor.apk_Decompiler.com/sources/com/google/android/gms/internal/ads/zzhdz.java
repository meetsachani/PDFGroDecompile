package com.google.android.gms.internal.ads;

public final class zzhdz extends zzgzh implements zzhat {
    /* access modifiers changed from: private */
    public static final zzhdz zza;
    private static volatile zzhba zzb;
    private int zzc;
    private zzgxz zzd;
    private zzgxz zze;
    private zzgxz zzf;

    static {
        zzhdz zzhdz = new zzhdz();
        zza = zzhdz;
        zzgzh.zzbZ(zzhdz.class, zzhdz);
    }

    private zzhdz() {
        zzgxz zzgxz = zzgxz.zzb;
        this.zzd = zzgxz;
        this.zze = zzgxz;
        this.zzf = zzgxz;
    }

    public final Object zzdd(zzgzg zzgzg, Object obj, Object obj2) {
        int ordinal = zzgzg.ordinal();
        if (ordinal == 0) {
            return (byte) 1;
        }
        if (ordinal == 2) {
            return zzgzh.zzbQ(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ည\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"zzc", "zzd", "zze", "zzf"});
        } else if (ordinal == 3) {
            return new zzhdz();
        } else {
            if (ordinal == 4) {
                return new zzhdy((zzhfx) null);
            }
            if (ordinal == 5) {
                return zza;
            }
            if (ordinal == 6) {
                zzhba zzhba = zzb;
                if (zzhba == null) {
                    synchronized (zzhdz.class) {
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
