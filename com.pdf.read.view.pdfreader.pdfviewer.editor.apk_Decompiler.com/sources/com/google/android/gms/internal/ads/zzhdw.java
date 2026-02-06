package com.google.android.gms.internal.ads;

public final class zzhdw extends zzgzh implements zzhat {
    /* access modifiers changed from: private */
    public static final zzhdw zza;
    private static volatile zzhba zzb;
    private int zzc;
    private zzgxz zzd;
    private zzgxz zze;
    private byte zzf = 2;

    static {
        zzhdw zzhdw = new zzhdw();
        zza = zzhdw;
        zzgzh.zzbZ(zzhdw.class, zzhdw);
    }

    private zzhdw() {
        zzgxz zzgxz = zzgxz.zzb;
        this.zzd = zzgxz;
        this.zze = zzgxz;
    }

    public static zzhdv zzc() {
        return (zzhdv) zza.zzaZ();
    }

    public static /* synthetic */ void zzf(zzhdw zzhdw, zzgxz zzgxz) {
        zzhdw.zzc |= 1;
        zzhdw.zzd = zzgxz;
    }

    public static /* synthetic */ void zzg(zzhdw zzhdw, zzgxz zzgxz) {
        zzhdw.zzc |= 2;
        zzhdw.zze = zzgxz;
    }

    public final Object zzdd(zzgzg zzgzg, Object obj, Object obj2) {
        switch (zzgzg.ordinal()) {
            case 0:
                return Byte.valueOf(this.zzf);
            case 1:
                this.zzf = obj == null ? (byte) 0 : 1;
                return null;
            case 2:
                return zzgzh.zzbQ(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᔊ\u0000\u0002ည\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 3:
                return new zzhdw();
            case 4:
                return new zzhdv((zzhfx) null);
            case 5:
                return zza;
            case 6:
                zzhba zzhba = zzb;
                if (zzhba == null) {
                    synchronized (zzhdw.class) {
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
            default:
                throw null;
        }
    }
}
