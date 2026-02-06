package com.google.android.gms.internal.ads;

public final class zzfip extends zzgzh implements zzhat {
    /* access modifiers changed from: private */
    public static final zzfip zza;
    private static volatile zzhba zzb;
    private String zzc = "";

    static {
        zzfip zzfip = new zzfip();
        zza = zzfip;
        zzgzh.zzbZ(zzfip.class, zzfip);
    }

    private zzfip() {
    }

    public final Object zzdd(zzgzg zzgzg, Object obj, Object obj2) {
        int ordinal = zzgzg.ordinal();
        if (ordinal == 0) {
            return (byte) 1;
        }
        if (ordinal == 2) {
            return zzgzh.zzbQ(zza, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zzc"});
        } else if (ordinal == 3) {
            return new zzfip();
        } else {
            if (ordinal == 4) {
                return new zzfin((zzfio) null);
            }
            if (ordinal == 5) {
                return zza;
            }
            if (ordinal == 6) {
                zzhba zzhba = zzb;
                if (zzhba == null) {
                    synchronized (zzfip.class) {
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
