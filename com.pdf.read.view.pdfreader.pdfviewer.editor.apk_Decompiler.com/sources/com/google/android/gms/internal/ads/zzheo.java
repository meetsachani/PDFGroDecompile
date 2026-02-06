package com.google.android.gms.internal.ads;

public final class zzheo extends zzgzh implements zzhat {
    /* access modifiers changed from: private */
    public static final zzheo zza;
    private static volatile zzhba zzb;
    private int zzc;
    private String zzd = "";
    private long zze;

    static {
        zzheo zzheo = new zzheo();
        zza = zzheo;
        zzgzh.zzbZ(zzheo.class, zzheo);
    }

    private zzheo() {
    }

    public final Object zzdd(zzgzg zzgzg, Object obj, Object obj2) {
        int ordinal = zzgzg.ordinal();
        if (ordinal == 0) {
            return (byte) 1;
        }
        if (ordinal == 2) {
            return zzgzh.zzbQ(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
        } else if (ordinal == 3) {
            return new zzheo();
        } else {
            if (ordinal == 4) {
                return new zzhen((zzhfx) null);
            }
            if (ordinal == 5) {
                return zza;
            }
            if (ordinal == 6) {
                zzhba zzhba = zzb;
                if (zzhba == null) {
                    synchronized (zzheo.class) {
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
