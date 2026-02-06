package com.google.android.gms.ads.nonagon.signalgeneration;

import androidx.annotation.Nullable;
import com.google.android.gms.internal.ads.zzbze;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

public final class zzaz {
    private final String zza;
    @Nullable
    private final String zzb;
    @Nullable
    private final zzbze zzc;

    public /* synthetic */ zzaz(zzax zzax, zzay zzay) {
        this.zza = zzax.zza;
        this.zzb = zzax.zzb;
        this.zzc = zzax.zzc;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.ads.zzbcj.zza.C0095zza zza() {
        /*
            r5 = this;
            java.lang.String r0 = r5.zza
            int r1 = r0.hashCode()
            r2 = 2
            r3 = 1
            r4 = 3
            switch(r1) {
                case -1999289321: goto L_0x002b;
                case -1372958932: goto L_0x0021;
                case 543046670: goto L_0x0017;
                case 1951953708: goto L_0x000d;
                default: goto L_0x000c;
            }
        L_0x000c:
            goto L_0x0035
        L_0x000d:
            java.lang.String r1 = "BANNER"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0035
            r0 = 0
            goto L_0x0036
        L_0x0017:
            java.lang.String r1 = "REWARDED"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0035
            r0 = r4
            goto L_0x0036
        L_0x0021:
            java.lang.String r1 = "INTERSTITIAL"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0035
            r0 = r3
            goto L_0x0036
        L_0x002b:
            java.lang.String r1 = "NATIVE"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0035
            r0 = r2
            goto L_0x0036
        L_0x0035:
            r0 = -1
        L_0x0036:
            if (r0 == 0) goto L_0x004a
            if (r0 == r3) goto L_0x0047
            if (r0 == r2) goto L_0x0044
            if (r0 == r4) goto L_0x0041
            com.google.android.gms.internal.ads.zzbcj$zza$zza r0 = com.google.android.gms.internal.ads.zzbcj.zza.C0095zza.AD_INITIATER_UNSPECIFIED
            goto L_0x004c
        L_0x0041:
            com.google.android.gms.internal.ads.zzbcj$zza$zza r0 = com.google.android.gms.internal.ads.zzbcj.zza.C0095zza.REWARD_BASED_VIDEO_AD
            goto L_0x004c
        L_0x0044:
            com.google.android.gms.internal.ads.zzbcj$zza$zza r0 = com.google.android.gms.internal.ads.zzbcj.zza.C0095zza.AD_LOADER
            goto L_0x004c
        L_0x0047:
            com.google.android.gms.internal.ads.zzbcj$zza$zza r0 = com.google.android.gms.internal.ads.zzbcj.zza.C0095zza.INTERSTITIAL
            goto L_0x004c
        L_0x004a:
            com.google.android.gms.internal.ads.zzbcj$zza$zza r0 = com.google.android.gms.internal.ads.zzbcj.zza.C0095zza.BANNER
        L_0x004c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.nonagon.signalgeneration.zzaz.zza():com.google.android.gms.internal.ads.zzbcj$zza$zza");
    }

    @Nullable
    public final zzbze zzb() {
        return this.zzc;
    }

    public final String zzc() {
        return this.zza.toLowerCase(Locale.ROOT);
    }

    @Nullable
    public final String zzd() {
        return this.zzb;
    }

    public final Set zze() {
        HashSet hashSet = new HashSet();
        hashSet.add(this.zza.toLowerCase(Locale.ROOT));
        return hashSet;
    }
}
