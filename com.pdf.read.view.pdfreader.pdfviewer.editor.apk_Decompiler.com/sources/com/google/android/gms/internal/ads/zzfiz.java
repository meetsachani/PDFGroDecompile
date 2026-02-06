package com.google.android.gms.internal.ads;

public final class zzfiz extends zzgzh implements zzhat {
    /* access modifiers changed from: private */
    public static final zzfiz zza;
    private static volatile zzhba zzb;
    private int zzc;
    private String zzd = "";
    private int zze;
    private String zzf = "";

    static {
        zzfiz zzfiz = new zzfiz();
        zza = zzfiz;
        zzgzh.zzbZ(zzfiz.class, zzfiz);
    }

    private zzfiz() {
    }

    public final Object zzdd(zzgzg zzgzg, Object obj, Object obj2) {
        int ordinal = zzgzg.ordinal();
        if (ordinal == 0) {
            return (byte) 1;
        }
        if (ordinal == 2) {
            return zzgzh.zzbQ(zza, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\f\u0002Ȉ\u0003\f\u0004Ȉ", new Object[]{"zzc", "zzd", "zze", "zzf"});
        } else if (ordinal == 3) {
            return new zzfiz();
        } else {
            if (ordinal == 4) {
                return new zzfix((zzfiy) null);
            }
            if (ordinal == 5) {
                return zza;
            }
            if (ordinal == 6) {
                zzhba zzhba = zzb;
                if (zzhba == null) {
                    synchronized (zzfiz.class) {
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
