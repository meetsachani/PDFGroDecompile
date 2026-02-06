package com.google.android.gms.internal.ads;

public final class zzfph extends zzgzh implements zzhat {
    /* access modifiers changed from: private */
    public static final zzfph zza;
    private static volatile zzhba zzb;
    private int zzc;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private zzfpd zzg;

    static {
        zzfph zzfph = new zzfph();
        zza = zzfph;
        zzgzh.zzbZ(zzfph.class, zzfph);
    }

    private zzfph() {
    }

    public static zzfpe zza() {
        return (zzfpe) zza.zzaZ();
    }

    public static /* synthetic */ void zzc(zzfph zzfph, String str) {
        str.getClass();
        zzfph.zzc |= 2;
        zzfph.zze = str;
    }

    public static /* synthetic */ void zzd(zzfph zzfph, zzfpd zzfpd) {
        zzfpd.getClass();
        zzfph.zzg = zzfpd;
        zzfph.zzc |= 8;
    }

    public static /* synthetic */ void zzf(zzfph zzfph, int i) {
        zzfph.zzd = 1;
        zzfph.zzc = 1 | zzfph.zzc;
    }

    public final Object zzdd(zzgzg zzgzg, Object obj, Object obj2) {
        int ordinal = zzgzg.ordinal();
        if (ordinal == 0) {
            return (byte) 1;
        }
        if (ordinal == 2) {
            return zzgzh.zzbQ(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဉ\u0003", new Object[]{"zzc", "zzd", zzfpf.zza, "zze", "zzf", "zzg"});
        } else if (ordinal == 3) {
            return new zzfph();
        } else {
            if (ordinal == 4) {
                return new zzfpe((zzfpg) null);
            }
            if (ordinal == 5) {
                return zza;
            }
            if (ordinal == 6) {
                zzhba zzhba = zzb;
                if (zzhba == null) {
                    synchronized (zzfph.class) {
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
