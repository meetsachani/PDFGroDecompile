package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public final class zzgpk {
    private zzgpu zza = null;
    private zzgxf zzb = null;
    private Integer zzc = null;

    private zzgpk() {
    }

    public final zzgpk zza(zzgxf zzgxf) throws GeneralSecurityException {
        this.zzb = zzgxf;
        return this;
    }

    public final zzgpk zzb(Integer num) {
        this.zzc = num;
        return this;
    }

    public final zzgpk zzc(zzgpu zzgpu) {
        this.zza = zzgpu;
        return this;
    }

    public final zzgpm zzd() throws GeneralSecurityException {
        zzgxf zzgxf;
        zzgxe zza2;
        zzgpu zzgpu = this.zza;
        if (zzgpu == null || (zzgxf = this.zzb) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        } else if (zzgpu.zzc() != zzgxf.zza()) {
            throw new GeneralSecurityException("Key size mismatch");
        } else if (zzgpu.zza() && this.zzc == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        } else if (this.zza.zza() || this.zzc == null) {
            if (this.zza.zzf() == zzgps.zzd) {
                zza2 = zzgnz.zza;
            } else if (this.zza.zzf() == zzgps.zzc || this.zza.zzf() == zzgps.zzb) {
                zza2 = zzgnz.zza(this.zzc.intValue());
            } else if (this.zza.zzf() == zzgps.zza) {
                zza2 = zzgnz.zzb(this.zzc.intValue());
            } else {
                throw new IllegalStateException("Unknown AesCmacParametersParameters.Variant: ".concat(String.valueOf(this.zza.zzf())));
            }
            return new zzgpm(this.zza, this.zzb, zza2, this.zzc, (zzgpl) null);
        } else {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
    }

    public /* synthetic */ zzgpk(zzgpl zzgpl) {
    }
}
