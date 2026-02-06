package com.google.android.gms.internal.ads;

public final class zzfim extends zzgzh implements zzhat {
    /* access modifiers changed from: private */
    public static final zzfim zza;
    private static volatile zzhba zzb;
    private String zzc = "";
    private int zzd;

    static {
        zzfim zzfim = new zzfim();
        zza = zzfim;
        zzgzh.zzbZ(zzfim.class, zzfim);
    }

    private zzfim() {
    }

    public final Object zzdd(zzgzg zzgzg, Object obj, Object obj2) {
        int ordinal = zzgzg.ordinal();
        if (ordinal == 0) {
            return (byte) 1;
        }
        if (ordinal == 2) {
            return zzgzh.zzbQ(zza, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\u0004", new Object[]{"zzc", "zzd"});
        } else if (ordinal == 3) {
            return new zzfim();
        } else {
            if (ordinal == 4) {
                return new zzfik((zzfil) null);
            }
            if (ordinal == 5) {
                return zza;
            }
            if (ordinal == 6) {
                zzhba zzhba = zzb;
                if (zzhba == null) {
                    synchronized (zzfim.class) {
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
