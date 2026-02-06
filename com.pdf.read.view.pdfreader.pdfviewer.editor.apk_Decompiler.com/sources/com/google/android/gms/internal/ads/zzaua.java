package com.google.android.gms.internal.ads;

import oOOO0O0O.oO00o00.HISPj7KHQ7;

public final class zzaua extends zzgzh implements zzhat {
    /* access modifiers changed from: private */
    public static final zzaua zza;
    private static volatile zzhba zzb;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private long zzf;
    private String zzg = HISPj7KHQ7.o0000OO;
    private long zzh;
    private long zzi;

    static {
        zzaua zzaua = new zzaua();
        zza = zzaua;
        zzgzh.zzbZ(zzaua.class, zzaua);
    }

    private zzaua() {
    }

    public static zzatz zza() {
        return (zzatz) zza.zzaZ();
    }

    public static /* synthetic */ void zzc(zzaua zzaua, String str) {
        zzaua.zzc |= 1;
        zzaua.zzd = "0.460000000";
    }

    public static /* synthetic */ void zzd(zzaua zzaua, String str) {
        str.getClass();
        zzaua.zzc |= 2;
        zzaua.zze = str;
    }

    public static /* synthetic */ void zzf(zzaua zzaua, String str) {
        str.getClass();
        zzaua.zzc |= 8;
        zzaua.zzg = str;
    }

    public static /* synthetic */ void zzg(zzaua zzaua, long j) {
        zzaua.zzc |= 4;
        zzaua.zzf = j;
    }

    public static /* synthetic */ void zzh(zzaua zzaua, long j) {
        zzaua.zzc |= 32;
        zzaua.zzi = j;
    }

    public static /* synthetic */ void zzi(zzaua zzaua, long j) {
        zzaua.zzc |= 16;
        zzaua.zzh = j;
    }

    public final Object zzdd(zzgzg zzgzg, Object obj, Object obj2) {
        int ordinal = zzgzg.ordinal();
        if (ordinal == 0) {
            return (byte) 1;
        }
        if (ordinal == 2) {
            return zzgzh.zzbQ(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ဈ\u0003\u0005ဂ\u0004\u0006ဂ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        } else if (ordinal == 3) {
            return new zzaua();
        } else {
            if (ordinal == 4) {
                return new zzatz((zzaui) null);
            }
            if (ordinal == 5) {
                return zza;
            }
            if (ordinal == 6) {
                zzhba zzhba = zzb;
                if (zzhba == null) {
                    synchronized (zzaua.class) {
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
