package com.google.android.gms.internal.ads;

public final class zzatb extends zzgzh implements zzhat {
    /* access modifiers changed from: private */
    public static final zzatb zza;
    private static volatile zzhba zzb;
    private int zzc;
    private long zzd = -1;
    private int zze = 1000;
    private int zzf = 1000;

    static {
        zzatb zzatb = new zzatb();
        zza = zzatb;
        zzgzh.zzbZ(zzatb.class, zzatb);
    }

    private zzatb() {
    }

    public final Object zzdd(zzgzg zzgzg, Object obj, Object obj2) {
        int ordinal = zzgzg.ordinal();
        if (ordinal == 0) {
            return (byte) 1;
        }
        if (ordinal == 2) {
            zzgzn zzgzn = zzaty.zza;
            return zzgzh.zzbQ(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzc", "zzd", "zze", zzgzn, "zzf", zzgzn});
        } else if (ordinal == 3) {
            return new zzatb();
        } else {
            if (ordinal == 4) {
                return new zzata((zzaui) null);
            }
            if (ordinal == 5) {
                return zza;
            }
            if (ordinal == 6) {
                zzhba zzhba = zzb;
                if (zzhba == null) {
                    synchronized (zzatb.class) {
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
