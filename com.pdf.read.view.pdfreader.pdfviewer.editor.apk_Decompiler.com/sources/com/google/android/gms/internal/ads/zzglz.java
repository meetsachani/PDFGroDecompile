package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class zzglz {
    public static final /* synthetic */ int zza = 0;
    private static final zzgxe zzb;
    private static final zzgoh zzc;
    private static final zzgod zzd;
    private static final zzgmx zze;
    private static final zzgmt zzf;

    static {
        zzgxe zzb2 = zzgpj.zzb("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        zzb = zzb2;
        Class<zzgoy> cls = zzgoy.class;
        zzc = zzgoh.zzb(new zzglv(), zzgka.class, cls);
        zzd = zzgod.zzb(new zzglw(), zzb2, cls);
        Class<zzgox> cls2 = zzgox.class;
        zze = zzgmx.zzb(new zzglx(), zzgju.class, cls2);
        zzf = zzgmt.zzb(new zzgly(), zzb2, cls2);
    }

    public static /* synthetic */ zzgju zza(zzgox zzgox, zzgfn zzgfn) {
        if (zzgox.zzg().equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
            try {
                zzgvu zzd2 = zzgvu.zzd(zzgox.zze(), zzgyr.zza());
                if (zzd2.zza() == 0) {
                    return zzgju.zzc(zzf(zzgox.zzc()), zzgxf.zzb(zzd2.zzf().zzA(), zzgfn), zzgox.zzf());
                }
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            } catch (zzgzw unused) {
                throw new GeneralSecurityException("Parsing XChaCha20Poly1305Key failed");
            }
        } else {
            throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseKey");
        }
    }

    public static /* synthetic */ zzgka zzb(zzgoy zzgoy) {
        if (zzgoy.zzc().zzi().equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
            try {
                if (zzgvx.zzd(zzgoy.zzc().zzh(), zzgyr.zza()).zza() == 0) {
                    return zzgka.zzc(zzf(zzgoy.zzc().zzg()));
                }
                throw new GeneralSecurityException("Only version 0 parameters are accepted");
            } catch (zzgzw e) {
                throw new GeneralSecurityException("Parsing XChaCha20Poly1305Parameters failed: ", e);
            }
        } else {
            throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseParameters: ".concat(String.valueOf(zzgoy.zzc().zzi())));
        }
    }

    public static /* synthetic */ zzgox zzc(zzgju zzgju, zzgfn zzgfn) {
        zzgvs zzb2 = zzgvu.zzb();
        byte[] zzd2 = zzgju.zze().zzd(zzgfn);
        zzb2.zza(zzgxz.zzv(zzd2, 0, zzd2.length));
        return zzgox.zza("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", ((zzgvu) zzb2.zzbr()).zzaN(), zzgtz.SYMMETRIC, zzg(zzgju.zzd().zzb()), zzgju.zzf());
    }

    public static /* synthetic */ zzgoy zzd(zzgka zzgka) {
        zzgud zza2 = zzguf.zza();
        zza2.zzb("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        zza2.zzc(zzgvx.zzc().zzaN());
        zza2.zza(zzg(zzgka.zzb()));
        return zzgoy.zzb((zzguf) zza2.zzbr());
    }

    public static void zze(zzgny zzgny) throws GeneralSecurityException {
        zzgny.zzi(zzc);
        zzgny.zzh(zzd);
        zzgny.zzg(zze);
        zzgny.zzf(zzf);
    }

    private static zzgjz zzf(zzgvf zzgvf) throws GeneralSecurityException {
        int ordinal = zzgvf.ordinal();
        if (ordinal == 1) {
            return zzgjz.zza;
        }
        if (ordinal != 2) {
            if (ordinal == 3) {
                return zzgjz.zzc;
            }
            if (ordinal != 4) {
                throw new GeneralSecurityException(C2371HISPj7KHQ7.cWbN6pumKk(zzgvf.zza(), "Unable to parse OutputPrefixType: "));
            }
        }
        return zzgjz.zzb;
    }

    private static zzgvf zzg(zzgjz zzgjz) throws GeneralSecurityException {
        if (zzgjz.zza.equals(zzgjz)) {
            return zzgvf.TINK;
        }
        if (zzgjz.zzb.equals(zzgjz)) {
            return zzgvf.CRUNCHY;
        }
        if (zzgjz.zzc.equals(zzgjz)) {
            return zzgvf.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(zzgjz.toString()));
    }
}
