package com.google.android.gms.internal.ads;

public final class zzfjc extends zzgzh implements zzhat {
    /* access modifiers changed from: private */
    public static final zzfjc zza;
    private static volatile zzhba zzb;
    private zzgzt zzc = zzgzh.zzbK();

    static {
        zzfjc zzfjc = new zzfjc();
        zza = zzfjc;
        zzgzh.zzbZ(zzfjc.class, zzfjc);
    }

    private zzfjc() {
    }

    public final Object zzdd(zzgzg zzgzg, Object obj, Object obj2) {
        int ordinal = zzgzg.ordinal();
        if (ordinal == 0) {
            return (byte) 1;
        }
        if (ordinal == 2) {
            return zzgzh.zzbQ(zza, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", zzfiz.class});
        } else if (ordinal == 3) {
            return new zzfjc();
        } else {
            if (ordinal == 4) {
                return new zzfja((zzfjb) null);
            }
            if (ordinal == 5) {
                return zza;
            }
            if (ordinal == 6) {
                zzhba zzhba = zzb;
                if (zzhba == null) {
                    synchronized (zzfjc.class) {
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
