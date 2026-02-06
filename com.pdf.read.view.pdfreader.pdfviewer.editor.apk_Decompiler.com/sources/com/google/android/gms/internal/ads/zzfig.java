package com.google.android.gms.internal.ads;

public final class zzfig extends zzgzh implements zzhat {
    /* access modifiers changed from: private */
    public static final zzfig zza;
    private static volatile zzhba zzb;
    /* access modifiers changed from: private */
    public zzgzt zzc = zzgzh.zzbK();

    static {
        zzfig zzfig = new zzfig();
        zza = zzfig;
        zzgzh.zzbZ(zzfig.class, zzfig);
    }

    private zzfig() {
    }

    public static zzfic zzb() {
        return (zzfic) zza.zzaZ();
    }

    public static /* synthetic */ void zzd(zzfig zzfig, zzfie zzfie) {
        zzfie.getClass();
        zzgzt zzgzt = zzfig.zzc;
        if (!zzgzt.zzc()) {
            zzfig.zzc = zzgzh.zzbL(zzgzt);
        }
        zzfig.zzc.add(zzfie);
    }

    public final int zza() {
        return this.zzc.size();
    }

    public final Object zzdd(zzgzg zzgzg, Object obj, Object obj2) {
        int ordinal = zzgzg.ordinal();
        if (ordinal == 0) {
            return (byte) 1;
        }
        if (ordinal == 2) {
            return zzgzh.zzbQ(zza, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", zzfie.class});
        } else if (ordinal == 3) {
            return new zzfig();
        } else {
            if (ordinal == 4) {
                return new zzfic((zzfif) null);
            }
            if (ordinal == 5) {
                return zza;
            }
            if (ordinal == 6) {
                zzhba zzhba = zzb;
                if (zzhba == null) {
                    synchronized (zzfig.class) {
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
