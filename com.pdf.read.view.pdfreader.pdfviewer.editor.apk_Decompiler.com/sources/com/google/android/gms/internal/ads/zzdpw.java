package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Map;

public final class zzdpw {
    private final Map zza = new HashMap();

    public final synchronized zzdpv zza(String str) {
        return (zzdpv) this.zza.get(str);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r1 = r1.zzb;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String zzb(java.lang.String r1) {
        /*
            r0 = this;
            com.google.android.gms.internal.ads.zzdpv r1 = r0.zza(r1)
            if (r1 == 0) goto L_0x0010
            com.google.android.gms.internal.ads.zzbse r1 = r1.zzb
            if (r1 != 0) goto L_0x000b
            goto L_0x0010
        L_0x000b:
            java.lang.String r1 = r1.toString()
            return r1
        L_0x0010:
            java.lang.String r1 = ""
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdpw.zzb(java.lang.String):java.lang.String");
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:18:0x0020 */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x001c A[SYNTHETIC, Splitter:B:16:0x001c] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0034  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzc(java.lang.String r6, com.google.android.gms.internal.ads.zzfdu r7) {
        /*
            r5 = this;
            monitor-enter(r5)
            java.util.Map r0 = r5.zza     // Catch:{ all -> 0x0017 }
            boolean r0 = r0.containsKey(r6)     // Catch:{ all -> 0x0017 }
            if (r0 == 0) goto L_0x000b
            monitor-exit(r5)
            return
        L_0x000b:
            com.google.android.gms.internal.ads.zzdpv r0 = new com.google.android.gms.internal.ads.zzdpv     // Catch:{ all -> 0x0017 }
            r1 = 0
            if (r7 != 0) goto L_0x0012
        L_0x0010:
            r2 = r1
            goto L_0x0019
        L_0x0012:
            com.google.android.gms.internal.ads.zzbse r2 = r7.zze()     // Catch:{ zzfdd -> 0x0010 }
            goto L_0x0019
        L_0x0017:
            r6 = move-exception
            goto L_0x0046
        L_0x0019:
            if (r7 != 0) goto L_0x001c
            goto L_0x0020
        L_0x001c:
            com.google.android.gms.internal.ads.zzbse r1 = r7.zzf()     // Catch:{ zzfdd -> 0x0020 }
        L_0x0020:
            com.google.android.gms.internal.ads.zzbcv r3 = com.google.android.gms.internal.ads.zzbde.zzjM     // Catch:{ all -> 0x0017 }
            com.google.android.gms.internal.ads.zzbdc r4 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0017 }
            java.lang.Object r3 = r4.zzb(r3)     // Catch:{ all -> 0x0017 }
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ all -> 0x0017 }
            boolean r3 = r3.booleanValue()     // Catch:{ all -> 0x0017 }
            r4 = 1
            if (r3 != 0) goto L_0x0034
            goto L_0x003c
        L_0x0034:
            r3 = 0
            if (r7 != 0) goto L_0x0039
        L_0x0037:
            r4 = r3
            goto L_0x003c
        L_0x0039:
            r7.zzC()     // Catch:{ zzfdd -> 0x0037 }
        L_0x003c:
            r0.<init>(r6, r2, r1, r4)     // Catch:{ all -> 0x0017 }
            java.util.Map r7 = r5.zza     // Catch:{ all -> 0x0017 }
            r7.put(r6, r0)     // Catch:{ all -> 0x0017 }
            monitor-exit(r5)
            return
        L_0x0046:
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdpw.zzc(java.lang.String, com.google.android.gms.internal.ads.zzfdu):void");
    }

    public final synchronized void zzd(String str, zzbrp zzbrp) {
        if (!this.zza.containsKey(str)) {
            try {
                this.zza.put(str, new zzdpv(str, zzbrp.zzf(), zzbrp.zzg(), true));
            } catch (Throwable unused) {
            }
        }
    }
}
