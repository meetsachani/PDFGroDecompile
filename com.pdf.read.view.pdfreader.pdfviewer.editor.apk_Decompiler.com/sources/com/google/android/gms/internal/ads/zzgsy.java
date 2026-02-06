package com.google.android.gms.internal.ads;

public final class zzgsy extends zzgzh implements zzhat {
    /* access modifiers changed from: private */
    public static final zzgsy zza;
    private static volatile zzhba zzb;
    private int zzc;
    /* access modifiers changed from: private */
    public zzgxz zzd = zzgxz.zzb;

    static {
        zzgsy zzgsy = new zzgsy();
        zza = zzgsy;
        zzgzh.zzbZ(zzgsy.class, zzgsy);
    }

    private zzgsy() {
    }

    public static zzgsw zzb() {
        return (zzgsw) zza.zzaZ();
    }

    public static zzgsy zzd(zzgxz zzgxz, zzgyr zzgyr) throws zzgzw {
        return (zzgsy) zzgzh.zzbr(zza, zzgxz, zzgyr);
    }

    public static zzhba zzg() {
        return zza.zzbN();
    }

    public final int zza() {
        return this.zzc;
    }

    public final Object zzdd(zzgzg zzgzg, Object obj, Object obj2) {
        int ordinal = zzgzg.ordinal();
        if (ordinal == 0) {
            return (byte) 1;
        }
        if (ordinal == 2) {
            return zzgzh.zzbQ(zza, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"zzc", "zzd"});
        } else if (ordinal == 3) {
            return new zzgsy();
        } else {
            if (ordinal == 4) {
                return new zzgsw((zzgsx) null);
            }
            if (ordinal == 5) {
                return zza;
            }
            if (ordinal == 6) {
                zzhba zzhba = zzb;
                if (zzhba == null) {
                    synchronized (zzgsy.class) {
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

    public final zzgxz zzf() {
        return this.zzd;
    }
}
