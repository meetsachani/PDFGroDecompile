package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import java.util.Locale;
import java.util.Objects;

final class zzfkt {
    private final String zza;
    @Nullable
    private final AdFormat zzb;
    @Nullable
    private final String zzc;

    public /* synthetic */ zzfkt(zzfkr zzfkr, zzfks zzfks) {
        this.zza = zzfkr.zza;
        this.zzb = zzfkr.zzb;
        this.zzc = zzfkr.zzc;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0011, code lost:
        r0 = r3.zzb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0015, code lost:
        r4 = r4.zzb;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(@androidx.annotation.Nullable java.lang.Object r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof com.google.android.gms.internal.ads.zzfkt
            r1 = 0
            if (r0 == 0) goto L_0x0021
            com.google.android.gms.internal.ads.zzfkt r4 = (com.google.android.gms.internal.ads.zzfkt) r4
            java.lang.String r0 = r3.zza
            java.lang.String r2 = r4.zza
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0021
            com.google.android.gms.ads.AdFormat r0 = r3.zzb
            if (r0 == 0) goto L_0x0021
            com.google.android.gms.ads.AdFormat r4 = r4.zzb
            if (r4 == 0) goto L_0x0021
            boolean r4 = r0.equals(r4)
            if (r4 == 0) goto L_0x0021
            r4 = 1
            return r4
        L_0x0021:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfkt.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.zza, this.zzb});
    }

    public final String zza() {
        AdFormat adFormat = this.zzb;
        return adFormat == null ? "unknown" : adFormat.name().toLowerCase(Locale.ENGLISH);
    }

    public final String zzb() {
        return this.zza;
    }

    @Nullable
    public final String zzc() {
        return this.zzc;
    }
}
