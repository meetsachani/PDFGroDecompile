package com.google.android.gms.internal.ads;

public final class zzgth extends zzgzh implements zzhat {
    /* access modifiers changed from: private */
    public static final zzgth zza;
    private static volatile zzhba zzb;
    /* access modifiers changed from: private */
    public int zzc;
    private int zzd;

    static {
        zzgth zzgth = new zzgth();
        zza = zzgth;
        zzgzh.zzbZ(zzgth.class, zzgth);
    }

    private zzgth() {
    }

    public static zzgtf zzc() {
        return (zzgtf) zza.zzaZ();
    }

    public static zzgth zzf(zzgxz zzgxz, zzgyr zzgyr) throws zzgzw {
        return (zzgth) zzgzh.zzbr(zza, zzgxz, zzgyr);
    }

    public final int zza() {
        return this.zzc;
    }

    public final int zzb() {
        return this.zzd;
    }

    public final Object zzdd(zzgzg zzgzg, Object obj, Object obj2) {
        int ordinal = zzgzg.ordinal();
        if (ordinal == 0) {
            return (byte) 1;
        }
        if (ordinal == 2) {
            return zzgzh.zzbQ(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"zzd", "zzc"});
        } else if (ordinal == 3) {
            return new zzgth();
        } else {
            if (ordinal == 4) {
                return new zzgtf((zzgtg) null);
            }
            if (ordinal == 5) {
                return zza;
            }
            if (ordinal == 6) {
                zzhba zzhba = zzb;
                if (zzhba == null) {
                    synchronized (zzgth.class) {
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
