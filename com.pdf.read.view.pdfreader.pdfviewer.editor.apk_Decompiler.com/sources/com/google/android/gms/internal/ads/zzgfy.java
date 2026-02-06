package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public final class zzgfy {
    public static final /* synthetic */ int zza = 0;
    private static final zzgmo zzb = zzb();

    public static zzgex zza() throws GeneralSecurityException {
        if (!zzgmh.zzb()) {
            return zzb;
        }
        throw new GeneralSecurityException("Cannot use non-FIPS-compliant AeadConfigurationV1 in FIPS mode");
    }

    private static zzgmo zzb() {
        Class<zzget> cls = zzget.class;
        try {
            zzgos zza2 = zzgov.zza();
            zzggf.zzd(zza2);
            zza2.zza(zzgoq.zzb(new zzgfr(), zzggi.class, cls));
            zza2.zza(zzgoq.zzb(new zzgfs(), zzghe.class, cls));
            zza2.zza(zzgoq.zzb(new zzgft(), zzghp.class, cls));
            zza2.zza(zzgoq.zzb(new zzgfu(), zzggu.class, cls));
            zza2.zza(zzgoq.zzb(new zzgfv(), zzghy.class, cls));
            zza2.zza(zzgoq.zzb(new zzgfw(), zzgju.class, cls));
            zza2.zza(zzgoq.zzb(new zzgfx(), zzgjo.class, cls));
            return zzgmo.zzb(zza2.zzc());
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }
}
