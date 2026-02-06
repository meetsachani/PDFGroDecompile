package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public final class zzgig {
    public static final /* synthetic */ int zza = 0;
    private static final zzgoq zzb;
    private static final zzgfa zzc;
    private static final zzgnn zzd = new zzgif();

    static {
        Class<zzget> cls = zzget.class;
        zzb = zzgoq.zzb(new zzgie(), zzgil.class, cls);
        zzc = zzgmz.zzd("type.googleapis.com/google.crypto.tink.KmsAeadKey", cls, zzgtz.REMOTE, zzguv.zzg());
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        if (zzgmg.zza(1)) {
            int i = zzgis.zza;
            zzgis.zze(zzgny.zzc());
            zzgnv.zza().zzc(zzb);
            zzgno.zzb().zzc(zzd, zzgin.class);
            zzgmp.zzc().zzd(zzc, true);
            return;
        }
        throw new GeneralSecurityException("Registering KMS AEAD is not supported in FIPS mode");
    }
}
