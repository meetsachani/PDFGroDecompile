package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

final class zzggd implements zzget {
    private final zzgom zza;

    public /* synthetic */ zzggd(zzggc zzggc, zzgom zzgom, zzgni zzgni, zzgni zzgni2, zzgge zzgge) {
        this.zza = zzgom;
    }

    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        for (zzggc zzggc : this.zza.zza(bArr)) {
            try {
                byte[] zza2 = zzggc.zza.zza(bArr, bArr2);
                int length = bArr.length;
                return zza2;
            } catch (GeneralSecurityException unused) {
            }
        }
        throw new GeneralSecurityException("decryption failed");
    }
}
