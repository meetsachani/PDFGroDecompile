package com.google.android.gms.internal.ads;

public final class zzgsm extends zzgzh implements zzhat {
    /* access modifiers changed from: private */
    public static final zzgsm zza;
    private static volatile zzhba zzb;
    /* access modifiers changed from: private */
    public int zzc;

    static {
        zzgsm zzgsm = new zzgsm();
        zza = zzgsm;
        zzgzh.zzbZ(zzgsm.class, zzgsm);
    }

    private zzgsm() {
    }

    public static zzgsk zzb() {
        return (zzgsk) zza.zzaZ();
    }

    public static zzgsm zzd() {
        return zza;
    }

    public final int zza() {
        return this.zzc;
    }

    public final Object zzdd(zzgzg zzgzg, Object obj, Object obj2) {
        int ordinal = zzgzg.ordinal();
        if (ordinal == 0) {
            return (byte) 1;
        }
        if (ordinal == 2) {
            return zzgzh.zzbQ(zza, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zzc"});
        } else if (ordinal == 3) {
            return new zzgsm();
        } else {
            if (ordinal == 4) {
                return new zzgsk((zzgsl) null);
            }
            if (ordinal == 5) {
                return zza;
            }
            if (ordinal == 6) {
                zzhba zzhba = zzb;
                if (zzhba == null) {
                    synchronized (zzgsm.class) {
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
