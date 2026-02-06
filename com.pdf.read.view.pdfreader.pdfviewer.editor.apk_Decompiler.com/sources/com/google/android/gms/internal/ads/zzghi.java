package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

public final class zzghi {
    public static final /* synthetic */ int zza = 0;
    private static final zzgoq zzb;
    private static final zzgfa zzc;
    private static final zzgnp zzd = new zzghg();
    private static final zzgnn zze = new zzghh();
    private static final int zzf = 2;

    static {
        Class<zzget> cls = zzget.class;
        zzb = zzgoq.zzb(new zzghf(), zzghe.class, cls);
        zzc = zzgmz.zzd("type.googleapis.com/google.crypto.tink.AesGcmKey", cls, zzgtz.SYMMETRIC, zzgsy.zzg());
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        int i = zzf;
        if (zzgmg.zza(i)) {
            int i2 = zzgkr.zza;
            zzgkr.zze(zzgny.zzc());
            zzgnv.zza().zzc(zzb);
            zzgnu zzb2 = zzgnu.zzb();
            HashMap hashMap = new HashMap();
            hashMap.put("AES128_GCM", zzgjn.zza);
            zzghj zzghj = new zzghj((zzghl) null);
            zzghj.zza(12);
            zzghj.zzb(16);
            zzghj.zzc(16);
            zzghk zzghk = zzghk.zzc;
            zzghj.zzd(zzghk);
            hashMap.put("AES128_GCM_RAW", zzghj.zze());
            hashMap.put("AES256_GCM", zzgjn.zzb);
            zzghj zzghj2 = new zzghj((zzghl) null);
            zzghj2.zza(12);
            zzghj2.zzb(32);
            zzghj2.zzc(16);
            zzghj2.zzd(zzghk);
            hashMap.put("AES256_GCM_RAW", zzghj2.zze());
            zzb2.zzd(Collections.unmodifiableMap(hashMap));
            Class<zzghm> cls = zzghm.class;
            zzgnq.zza().zzb(zzd, cls);
            zzgno.zzb().zzc(zze, cls);
            zzgmp.zzc().zzf(zzc, i, true);
            return;
        }
        throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
    }
}
