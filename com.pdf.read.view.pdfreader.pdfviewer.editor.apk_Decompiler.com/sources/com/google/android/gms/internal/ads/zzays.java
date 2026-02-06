package com.google.android.gms.internal.ads;

public final class zzays extends zzgzh implements zzhat {
    /* access modifiers changed from: private */
    public static final zzays zza;
    private static volatile zzhba zzb;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        zzays zzays = new zzays();
        zza = zzays;
        zzgzh.zzbZ(zzays.class, zzays);
    }

    private zzays() {
    }

    public static zzayq zzd() {
        return (zzayq) zza.zzaZ();
    }

    public static zzays zzg() {
        return zza;
    }

    public static zzays zzh(zzgxz zzgxz) throws zzgzw {
        return (zzays) zzgzh.zzbm(zza, zzgxz);
    }

    public static zzays zzi(zzgxz zzgxz, zzgyr zzgyr) throws zzgzw {
        return (zzays) zzgzh.zzbr(zza, zzgxz, zzgyr);
    }

    public static /* synthetic */ void zzl(zzays zzays, String str) {
        str.getClass();
        zzays.zzc |= 2;
        zzays.zze = str;
    }

    public static /* synthetic */ void zzm(zzays zzays, long j) {
        zzays.zzc |= 8;
        zzays.zzg = j;
    }

    public static /* synthetic */ void zzn(zzays zzays, long j) {
        zzays.zzc |= 4;
        zzays.zzf = j;
    }

    public static /* synthetic */ void zzo(zzays zzays, long j) {
        zzays.zzc |= 16;
        zzays.zzh = j;
    }

    public static /* synthetic */ void zzp(zzays zzays, String str) {
        str.getClass();
        zzays.zzc |= 1;
        zzays.zzd = str;
    }

    public final long zza() {
        return this.zzg;
    }

    public final long zzb() {
        return this.zzf;
    }

    public final long zzc() {
        return this.zzh;
    }

    public final Object zzdd(zzgzg zzgzg, Object obj, Object obj2) {
        int ordinal = zzgzg.ordinal();
        if (ordinal == 0) {
            return (byte) 1;
        }
        if (ordinal == 2) {
            return zzgzh.zzbQ(zza, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဃ\u0002\u0004ဃ\u0003\u0005ဃ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
        } else if (ordinal == 3) {
            return new zzays();
        } else {
            if (ordinal == 4) {
                return new zzayq((zzayr) null);
            }
            if (ordinal == 5) {
                return zza;
            }
            if (ordinal == 6) {
                zzhba zzhba = zzb;
                if (zzhba == null) {
                    synchronized (zzays.class) {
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

    public final String zzj() {
        return this.zze;
    }

    public final String zzk() {
        return this.zzd;
    }
}
