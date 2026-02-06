package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

public final class zzgjy {
    public static final /* synthetic */ int zza = 0;
    private static final zzgoq zzb;
    private static final zzgfa zzc;
    private static final zzgnp zzd = new zzgjw();
    private static final zzgnn zze = new zzgjx();

    static {
        Class<zzget> cls = zzget.class;
        zzb = zzgoq.zzb(new zzgjv(), zzgju.class, cls);
        zzc = zzgmz.zzd("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", cls, zzgtz.SYMMETRIC, zzgvu.zzg());
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        if (zzgmg.zza(1)) {
            int i = zzglz.zza;
            zzglz.zze(zzgny.zzc());
            zzgnv.zza().zzc(zzb);
            zzgnu zzb2 = zzgnu.zzb();
            HashMap hashMap = new HashMap();
            hashMap.put("XCHACHA20_POLY1305", zzgka.zzc(zzgjz.zza));
            hashMap.put("XCHACHA20_POLY1305_RAW", zzgka.zzc(zzgjz.zzc));
            zzb2.zzd(Collections.unmodifiableMap(hashMap));
            Class<zzgka> cls = zzgka.class;
            zzgno.zzb().zzc(zze, cls);
            zzgnq.zza().zzb(zzd, cls);
            zzgmp.zzc().zzd(zzc, true);
            return;
        }
        throw new GeneralSecurityException("Registering XChaCha20Poly1305 is not supported in FIPS mode");
    }
}
