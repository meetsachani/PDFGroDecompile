package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class zzghy extends zzgfz {
    private final zzgid zza;
    private final zzgxf zzb;
    private final zzgxe zzc;
    private final Integer zzd;

    private zzghy(zzgid zzgid, zzgxf zzgxf, zzgxe zzgxe, Integer num) {
        this.zza = zzgid;
        this.zzb = zzgxf;
        this.zzc = zzgxe;
        this.zzd = num;
    }

    public static zzghy zzc(zzgic zzgic, zzgxf zzgxf, Integer num) throws GeneralSecurityException {
        zzgxe zzgxe;
        zzgic zzgic2 = zzgic.zzc;
        if (zzgic != zzgic2 && num == null) {
            throw new GeneralSecurityException(OooOOO0.OooO00o("For given Variant ", zzgic.toString(), " the value of idRequirement must be non-null"));
        } else if (zzgic == zzgic2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        } else if (zzgxf.zza() == 32) {
            zzgid zzc2 = zzgid.zzc(zzgic);
            if (zzc2.zzb() == zzgic2) {
                zzgxe = zzgnz.zza;
            } else if (zzc2.zzb() == zzgic.zzb) {
                zzgxe = zzgnz.zza(num.intValue());
            } else if (zzc2.zzb() == zzgic.zza) {
                zzgxe = zzgnz.zzb(num.intValue());
            } else {
                throw new IllegalStateException("Unknown Variant: ".concat(zzc2.zzb().toString()));
            }
            return new zzghy(zzc2, zzgxf, zzgxe, num);
        } else {
            throw new GeneralSecurityException(C2371HISPj7KHQ7.cWbN6pumKk(zzgxf.zza(), "ChaCha20Poly1305 key must be constructed with key of length 32 bytes, not "));
        }
    }

    public final /* synthetic */ zzgfm zza() {
        return this.zza;
    }

    public final zzgxe zzb() {
        return this.zzc;
    }

    public final zzgid zzd() {
        return this.zza;
    }

    public final zzgxf zze() {
        return this.zzb;
    }

    public final Integer zzf() {
        return this.zzd;
    }
}
