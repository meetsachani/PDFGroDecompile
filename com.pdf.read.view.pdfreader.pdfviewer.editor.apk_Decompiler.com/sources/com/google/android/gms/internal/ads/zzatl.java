package com.google.android.gms.internal.ads;

public final class zzatl extends zzgzh implements zzhat {
    /* access modifiers changed from: private */
    public static final zzatl zza;
    private static volatile zzhba zzb;
    private int zzc;
    private long zzd = -1;
    private int zze = 1000;

    static {
        zzatl zzatl = new zzatl();
        zza = zzatl;
        zzgzh.zzbZ(zzatl.class, zzatl);
    }

    private zzatl() {
    }

    public final Object zzdd(zzgzg zzgzg, Object obj, Object obj2) {
        int ordinal = zzgzg.ordinal();
        if (ordinal == 0) {
            return (byte) 1;
        }
        if (ordinal == 2) {
            return zzgzh.zzbQ(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002᠌\u0001", new Object[]{"zzc", "zzd", "zze", zzaty.zza});
        } else if (ordinal == 3) {
            return new zzatl();
        } else {
            if (ordinal == 4) {
                return new zzatk((zzaui) null);
            }
            if (ordinal == 5) {
                return zza;
            }
            if (ordinal == 6) {
                zzhba zzhba = zzb;
                if (zzhba == null) {
                    synchronized (zzatl.class) {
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
