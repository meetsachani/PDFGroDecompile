package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public final class zzgrh implements zzgpv {
    public zzgrh(zzgqb zzgqb) throws GeneralSecurityException {
        if (!zzgmg.zza(2)) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
    }
}
