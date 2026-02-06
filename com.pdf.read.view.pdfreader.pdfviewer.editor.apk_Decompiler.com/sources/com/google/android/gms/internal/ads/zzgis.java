package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

final class zzgis {
    public static final /* synthetic */ int zza = 0;
    private static final zzgxe zzb;
    private static final zzgoh zzc;
    private static final zzgod zzd;
    private static final zzgmx zze;
    private static final zzgmt zzf;

    static {
        zzgxe zzb2 = zzgpj.zzb("type.googleapis.com/google.crypto.tink.KmsAeadKey");
        zzb = zzb2;
        Class<zzgoy> cls = zzgoy.class;
        zzc = zzgoh.zzb(new zzgio(), zzgin.class, cls);
        zzd = zzgod.zzb(new zzgip(), zzb2, cls);
        Class<zzgox> cls2 = zzgox.class;
        zze = zzgmx.zzb(new zzgiq(), zzgil.class, cls2);
        zzf = zzgmt.zzb(new zzgir(), zzb2, cls2);
    }

    public static /* synthetic */ zzgil zza(zzgox zzgox, zzgfn zzgfn) {
        if (zzgox.zzg().equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
            try {
                zzguv zzd2 = zzguv.zzd(zzgox.zze(), zzgyr.zza());
                if (zzd2.zza() == 0) {
                    return zzgil.zzc(zzgin.zzc(zzd2.zzf().zzf(), zzf(zzgox.zzc())), zzgox.zzf());
                }
                throw new GeneralSecurityException("KmsAeadKey are only accepted with version 0, got ".concat(String.valueOf(zzd2)));
            } catch (zzgzw e) {
                throw new GeneralSecurityException("Parsing KmsAeadKey failed: ", e);
            }
        } else {
            throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseKey");
        }
    }

    public static /* synthetic */ zzgin zzb(zzgoy zzgoy) {
        if (zzgoy.zzc().zzi().equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
            try {
                return zzgin.zzc(zzguy.zzd(zzgoy.zzc().zzh(), zzgyr.zza()).zzf(), zzf(zzgoy.zzc().zzg()));
            } catch (zzgzw e) {
                throw new GeneralSecurityException("Parsing KmsAeadKeyFormat failed: ", e);
            }
        } else {
            throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseParameters: ".concat(String.valueOf(zzgoy.zzc().zzi())));
        }
    }

    public static /* synthetic */ zzgox zzc(zzgil zzgil, zzgfn zzgfn) {
        zzgut zzb2 = zzguv.zzb();
        zzguw zza2 = zzguy.zza();
        zza2.zza(zzgil.zzd().zzd());
        zzb2.zza((zzguy) zza2.zzbr());
        return zzgox.zza("type.googleapis.com/google.crypto.tink.KmsAeadKey", ((zzguv) zzb2.zzbr()).zzaN(), zzgtz.REMOTE, zzg(zzgil.zzd().zzb()), zzgil.zze());
    }

    public static /* synthetic */ zzgoy zzd(zzgin zzgin) {
        zzgud zza2 = zzguf.zza();
        zza2.zzb("type.googleapis.com/google.crypto.tink.KmsAeadKey");
        zzguw zza3 = zzguy.zza();
        zza3.zza(zzgin.zzd());
        zza2.zzc(((zzguy) zza3.zzbr()).zzaN());
        zza2.zza(zzg(zzgin.zzb()));
        return zzgoy.zzb((zzguf) zza2.zzbr());
    }

    public static void zze(zzgny zzgny) throws GeneralSecurityException {
        zzgny.zzi(zzc);
        zzgny.zzh(zzd);
        zzgny.zzg(zze);
        zzgny.zzf(zzf);
    }

    private static zzgim zzf(zzgvf zzgvf) throws GeneralSecurityException {
        int ordinal = zzgvf.ordinal();
        if (ordinal == 1) {
            return zzgim.zza;
        }
        if (ordinal == 3) {
            return zzgim.zzb;
        }
        throw new GeneralSecurityException(C2371HISPj7KHQ7.cWbN6pumKk(zzgvf.zza(), "Unable to parse OutputPrefixType: "));
    }

    private static zzgvf zzg(zzgim zzgim) throws GeneralSecurityException {
        if (zzgim.zza.equals(zzgim)) {
            return zzgvf.TINK;
        }
        if (zzgim.zzb.equals(zzgim)) {
            return zzgvf.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(zzgim.toString()));
    }
}
