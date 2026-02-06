package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class zzgjo extends zzgfz {
    private final zzgjt zza;
    private final zzgxf zzb;
    private final zzgxe zzc;
    private final Integer zzd;

    private zzgjo(zzgjt zzgjt, zzgxf zzgxf, zzgxe zzgxe, Integer num) {
        this.zza = zzgjt;
        this.zzb = zzgxf;
        this.zzc = zzgxe;
        this.zzd = num;
    }

    public static zzgjo zzc(zzgjt zzgjt, zzgxf zzgxf, Integer num) throws GeneralSecurityException {
        zzgxe zzgxe;
        zzgjs zzc2 = zzgjt.zzc();
        zzgjs zzgjs = zzgjs.zzb;
        if (zzc2 != zzgjs && num == null) {
            throw new GeneralSecurityException(OooOOO0.OooO00o("For given Variant ", zzgjt.zzc().toString(), " the value of idRequirement must be non-null"));
        } else if (zzgjt.zzc() == zzgjs && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        } else if (zzgxf.zza() == 32) {
            if (zzgjt.zzc() == zzgjs) {
                zzgxe = zzgnz.zza;
            } else if (zzgjt.zzc() == zzgjs.zza) {
                zzgxe = zzgnz.zzb(num.intValue());
            } else {
                throw new IllegalStateException("Unknown Variant: ".concat(zzgjt.zzc().toString()));
            }
            return new zzgjo(zzgjt, zzgxf, zzgxe, num);
        } else {
            throw new GeneralSecurityException(C2371HISPj7KHQ7.cWbN6pumKk(zzgxf.zza(), "XAesGcmKey key must be constructed with key of length 32 bytes, not "));
        }
    }

    public final /* synthetic */ zzgfm zza() {
        return this.zza;
    }

    public final zzgxe zzb() {
        return this.zzc;
    }

    public final zzgjt zzd() {
        return this.zza;
    }

    public final zzgxf zze() {
        return this.zzb;
    }

    public final Integer zzf() {
        return this.zzd;
    }
}
