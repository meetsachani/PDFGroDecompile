package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import oOOO0O0O.o000ooo0.OooOOO0;

public final class zzgpy implements zzgow {
    private static final zzgpy zza = new zzgpy();

    private zzgpy() {
    }

    public static void zzc() throws GeneralSecurityException {
        zzgnv.zza().zzd(zza);
    }

    public final Class zza() {
        return zzgpv.class;
    }

    public final Class zzb() {
        return zzgpv.class;
    }

    public final /* bridge */ /* synthetic */ Object zze(zzgmy zzgmy, zzgnh zzgnh, zzgor zzgor) throws GeneralSecurityException {
        zzgxe zzgxe;
        zzgfg zzc = ((zzgfi) zzgmy).zzc();
        zzgoj zzgoj = new zzgoj();
        for (int i = 0; i < zzgmy.zza(); i++) {
            zzgfg zzb = ((zzgfi) zzgmy).zzb(i);
            if (zzb.zzc().equals(zzgfb.zza)) {
                zzgpv zzgpv = (zzgpv) zzgor.zza(zzb);
                zzgez zzb2 = zzb.zzb();
                if (zzb2 instanceof zzgqn) {
                    zzgxe = ((zzgqn) zzb2).zzd();
                } else if (zzb2 instanceof zzgnd) {
                    zzgxe = ((zzgnd) zzb2).zzc();
                } else {
                    throw new GeneralSecurityException(OooOOO0.OooO0O0("Cannot get output prefix for key of class ", zzb2.getClass().getName(), " with parameters ", String.valueOf(zzb2.zza())));
                }
                zzgoj.zza(zzgxe, zzgpv);
            }
        }
        return new zzgpw(zzgoj.zzb(), (zzgpv) zzgor.zza(zzc), (zzgpx) null);
    }
}
