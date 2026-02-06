package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public final class zzgrg implements zzgpv {
    public zzgrg(zzgpm zzgpm) throws GeneralSecurityException {
        if (!zzgmg.zza(1)) {
            throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
        }
    }
}
