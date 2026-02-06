package com.google.android.gms.internal.ads;

public final class zzfit extends zzgzh implements zzhat {
    /* access modifiers changed from: private */
    public static final zzfit zza;
    private static volatile zzhba zzb;
    private boolean zzc;

    static {
        zzfit zzfit = new zzfit();
        zza = zzfit;
        zzgzh.zzbZ(zzfit.class, zzfit);
    }

    private zzfit() {
    }

    public final Object zzdd(zzgzg zzgzg, Object obj, Object obj2) {
        int ordinal = zzgzg.ordinal();
        if (ordinal == 0) {
            return (byte) 1;
        }
        if (ordinal == 2) {
            return zzgzh.zzbQ(zza, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0007", new Object[]{"zzc"});
        } else if (ordinal == 3) {
            return new zzfit();
        } else {
            if (ordinal == 4) {
                return new zzfir((zzfis) null);
            }
            if (ordinal == 5) {
                return zza;
            }
            if (ordinal == 6) {
                zzhba zzhba = zzb;
                if (zzhba == null) {
                    synchronized (zzfit.class) {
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
