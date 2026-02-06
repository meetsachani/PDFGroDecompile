package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.zzv;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;

public final class zzfdl {
    public zzfdl() {
        try {
            zzgfq.zza();
        } catch (GeneralSecurityException e) {
            zze.zza("Failed to Configure Aead. ".concat(e.toString()));
            zzv.zzp().zzw(e, "CryptoUtils.registerAead");
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:6|7|8) */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x002c, code lost:
        throw new java.security.GeneralSecurityException("Serialize keyset failed");
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0025 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String zza() {
        /*
            java.lang.String r0 = "AES128_GCM"
            com.google.android.gms.internal.ads.zzgnu r1 = com.google.android.gms.internal.ads.zzgnu.zzb()     // Catch:{ GeneralSecurityException -> 0x0023 }
            com.google.android.gms.internal.ads.zzgfm r0 = r1.zza(r0)     // Catch:{ GeneralSecurityException -> 0x0023 }
            com.google.android.gms.internal.ads.zzgfm r0 = com.google.android.gms.internal.ads.zzgfc.zza(r0)     // Catch:{ GeneralSecurityException -> 0x0023 }
            com.google.android.gms.internal.ads.zzgfi r0 = com.google.android.gms.internal.ads.zzgfi.zze(r0)     // Catch:{ GeneralSecurityException -> 0x0023 }
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch:{ IOException -> 0x0025 }
            r1.<init>()     // Catch:{ IOException -> 0x0025 }
            com.google.android.gms.internal.ads.zzgev r2 = com.google.android.gms.internal.ads.zzgev.zzb(r1)     // Catch:{ IOException -> 0x0025 }
            com.google.android.gms.internal.ads.zzgew.zzb(r0, r2)     // Catch:{ IOException -> 0x0025 }
            byte[] r0 = r1.toByteArray()     // Catch:{ IOException -> 0x0025 }
            goto L_0x0046
        L_0x0023:
            r0 = move-exception
            goto L_0x002d
        L_0x0025:
            java.security.GeneralSecurityException r0 = new java.security.GeneralSecurityException     // Catch:{ GeneralSecurityException -> 0x0023 }
            java.lang.String r1 = "Serialize keyset failed"
            r0.<init>(r1)     // Catch:{ GeneralSecurityException -> 0x0023 }
            throw r0     // Catch:{ GeneralSecurityException -> 0x0023 }
        L_0x002d:
            java.lang.String r1 = "Failed to generate key"
            java.lang.String r2 = r0.toString()
            java.lang.String r1 = r1.concat(r2)
            com.google.android.gms.ads.internal.util.zze.zza(r1)
            java.lang.String r1 = "CryptoUtils.generateKey"
            com.google.android.gms.internal.ads.zzbzs r2 = com.google.android.gms.ads.internal.zzv.zzp()
            r2.zzw(r0, r1)
            r0 = 0
            byte[] r0 = new byte[r0]
        L_0x0046:
            r1 = 11
            java.lang.String r0 = android.util.Base64.encodeToString(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfdl.zza():java.lang.String");
    }

    public static final String zzb(byte[] bArr, byte[] bArr2, String str, zzdsd zzdsd) {
        zzgfi zzc;
        if (!(str == null || (zzc = zzc(str)) == null)) {
            try {
                byte[] zza = ((zzget) zzc.zzg(zzgfy.zza(), zzget.class)).zza(bArr, bArr2);
                zzdsd.zzb().put("ds", "1");
                return new String(zza, C.UTF8_NAME);
            } catch (UnsupportedEncodingException | UnsupportedOperationException | GeneralSecurityException e) {
                zze.zza("Failed to decrypt ".concat(e.toString()));
                zzv.zzp().zzw(e, "CryptoUtils.decrypt");
                zzdsd.zzb().put("dsf", e.toString());
            }
        }
        return null;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:6|7|8) */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0018, code lost:
        throw new java.security.GeneralSecurityException("Parse keyset failed");
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0011 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final com.google.android.gms.internal.ads.zzgfi zzc(java.lang.String r2) {
        /*
            r0 = 11
            byte[] r2 = android.util.Base64.decode(r2, r0)     // Catch:{ GeneralSecurityException -> 0x000f }
            com.google.android.gms.internal.ads.zzgeu r2 = com.google.android.gms.internal.ads.zzgeu.zzb(r2)     // Catch:{ IOException -> 0x0011 }
            com.google.android.gms.internal.ads.zzgfi r2 = com.google.android.gms.internal.ads.zzgew.zza(r2)     // Catch:{ IOException -> 0x0011 }
            goto L_0x0030
        L_0x000f:
            r2 = move-exception
            goto L_0x0019
        L_0x0011:
            java.security.GeneralSecurityException r2 = new java.security.GeneralSecurityException     // Catch:{ GeneralSecurityException -> 0x000f }
            java.lang.String r0 = "Parse keyset failed"
            r2.<init>(r0)     // Catch:{ GeneralSecurityException -> 0x000f }
            throw r2     // Catch:{ GeneralSecurityException -> 0x000f }
        L_0x0019:
            java.lang.String r0 = "Failed to get keysethandle"
            java.lang.String r1 = r2.toString()
            java.lang.String r0 = r0.concat(r1)
            com.google.android.gms.ads.internal.util.zze.zza(r0)
            java.lang.String r0 = "CryptoUtils.getHandle"
            com.google.android.gms.internal.ads.zzbzs r1 = com.google.android.gms.ads.internal.zzv.zzp()
            r1.zzw(r2, r0)
            r2 = 0
        L_0x0030:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfdl.zzc(java.lang.String):com.google.android.gms.internal.ads.zzgfi");
    }
}
