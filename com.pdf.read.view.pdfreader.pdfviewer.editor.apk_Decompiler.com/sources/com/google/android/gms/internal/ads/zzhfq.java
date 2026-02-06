package com.google.android.gms.internal.ads;

public final class zzhfq extends zzgzh implements zzhat {
    /* access modifiers changed from: private */
    public static final zzhfq zza;
    private static volatile zzhba zzb;
    private int zzc;
    private int zzd;
    private String zze = "";
    private zzgzp zzf = zzgzh.zzbG();
    private int zzg;
    private zzgzt zzh = zzgzh.zzbK();
    private zzgxz zzi = zzgxz.zzb;

    static {
        zzhfq zzhfq = new zzhfq();
        zza = zzhfq;
        zzgzh.zzbZ(zzhfq.class, zzhfq);
    }

    private zzhfq() {
    }

    public final Object zzdd(zzgzg zzgzg, Object obj, Object obj2) {
        int ordinal = zzgzg.ordinal();
        if (ordinal == 0) {
            return (byte) 1;
        }
        if (ordinal == 2) {
            return zzgzh.zzbQ(zza, "\u0001\u0006\u0000\u0001\u0001\u0007\u0006\u0000\u0002\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u0016\u0005င\u0002\u0006\u001b\u0007ည\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", zzhfo.class, "zzi"});
        } else if (ordinal == 3) {
            return new zzhfq();
        } else {
            if (ordinal == 4) {
                return new zzhfp((zzhfx) null);
            }
            if (ordinal == 5) {
                return zza;
            }
            if (ordinal == 6) {
                zzhba zzhba = zzb;
                if (zzhba == null) {
                    synchronized (zzhfq.class) {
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
