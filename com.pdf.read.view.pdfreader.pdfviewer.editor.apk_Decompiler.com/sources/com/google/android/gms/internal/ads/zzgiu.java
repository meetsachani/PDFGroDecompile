package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class zzgiu {
    private zzgiw zza;
    private String zzb;
    private zzgiv zzc;
    private zzgga zzd;

    private zzgiu() {
        throw null;
    }

    public final zzgiu zza(zzgga zzgga) {
        this.zzd = zzgga;
        return this;
    }

    public final zzgiu zzb(zzgiv zzgiv) {
        this.zzc = zzgiv;
        return this;
    }

    public final zzgiu zzc(String str) {
        this.zzb = str;
        return this;
    }

    public final zzgiu zzd(zzgiw zzgiw) {
        this.zza = zzgiw;
        return this;
    }

    public final zzgiy zze() throws GeneralSecurityException {
        if (this.zza == null) {
            this.zza = zzgiw.zzb;
        }
        if (this.zzb != null) {
            zzgiv zzgiv = this.zzc;
            if (zzgiv != null) {
                zzgga zzgga = this.zzd;
                if (zzgga == null) {
                    throw new GeneralSecurityException("dekParametersForNewKeys must be set");
                } else if (zzgga.zza()) {
                    throw new GeneralSecurityException("dekParametersForNewKeys must not have ID Requirements");
                } else if ((zzgiv.equals(zzgiv.zza) && (zzgga instanceof zzghm)) || ((zzgiv.equals(zzgiv.zzc) && (zzgga instanceof zzgid)) || ((zzgiv.equals(zzgiv.zzb) && (zzgga instanceof zzgka)) || ((zzgiv.equals(zzgiv.zzd) && (zzgga instanceof zzggr)) || ((zzgiv.equals(zzgiv.zze) && (zzgga instanceof zzghb)) || (zzgiv.equals(zzgiv.zzf) && (zzgga instanceof zzghx))))))) {
                    return new zzgiy(this.zza, this.zzb, this.zzc, this.zzd, (zzgix) null);
                } else {
                    throw new GeneralSecurityException(C2371HISPj7KHQ7.OooO00o("Cannot use parsing strategy ", this.zzc.toString(), " when new keys are picked according to ", String.valueOf(this.zzd), "."));
                }
            } else {
                throw new GeneralSecurityException("dekParsingStrategy must be set");
            }
        } else {
            throw new GeneralSecurityException("kekUri must be set");
        }
    }

    public /* synthetic */ zzgiu(zzgix zzgix) {
    }
}
