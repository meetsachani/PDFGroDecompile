package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public final class zzgik {
    public static final /* synthetic */ int zza = 0;
    private static final zzgfa zzb;
    private static final zzgnn zzc = new zzgii();
    private static final zzgoq zzd;

    static {
        Class<zzget> cls = zzget.class;
        zzb = zzgmz.zzd("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", cls, zzgtz.SYMMETRIC, zzgvb.zzg());
        zzd = zzgoq.zzb(new zzgij(), zzgit.class, cls);
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        if (zzgmg.zza(1)) {
            int i = zzgjd.zza;
            zzgjd.zze(zzgny.zzc());
            zzgno.zzb().zzc(zzc, zzgiy.class);
            zzgnv.zza().zzc(zzd);
            zzgmp.zzc().zzd(zzb, true);
            return;
        }
        throw new GeneralSecurityException("Registering KMS Envelope AEAD is not supported in FIPS mode");
    }
}
