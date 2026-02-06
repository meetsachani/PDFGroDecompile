package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;
import oOOO0O0O.o000ooo0.OooOOO0;

final class zzebo extends zzebs {
    @Nullable
    private final String zza;
    private final String zzb;
    @Nullable
    private final Drawable zzc;

    public zzebo(@Nullable String str, String str2, @Nullable Drawable drawable) {
        this.zza = str;
        if (str2 != null) {
            this.zzb = str2;
            this.zzc = drawable;
            return;
        }
        throw new NullPointerException("Null imageUrl");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002c, code lost:
        r1 = r4.zzc;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof com.google.android.gms.internal.ads.zzebs
            r2 = 0
            if (r1 == 0) goto L_0x0043
            com.google.android.gms.internal.ads.zzebs r5 = (com.google.android.gms.internal.ads.zzebs) r5
            java.lang.String r1 = r4.zza
            if (r1 != 0) goto L_0x0016
            java.lang.String r1 = r5.zzb()
            if (r1 != 0) goto L_0x0043
            goto L_0x0020
        L_0x0016:
            java.lang.String r3 = r5.zzb()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0043
        L_0x0020:
            java.lang.String r1 = r4.zzb
            java.lang.String r3 = r5.zzc()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0043
            android.graphics.drawable.Drawable r1 = r4.zzc
            if (r1 != 0) goto L_0x0037
            android.graphics.drawable.Drawable r5 = r5.zza()
            if (r5 != 0) goto L_0x0043
            goto L_0x0042
        L_0x0037:
            android.graphics.drawable.Drawable r5 = r5.zza()
            boolean r5 = r1.equals(r5)
            if (r5 != 0) goto L_0x0042
            goto L_0x0043
        L_0x0042:
            return r0
        L_0x0043:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzebo.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        String str = this.zza;
        int i = 0;
        int hashCode = (((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.zzb.hashCode();
        Drawable drawable = this.zzc;
        if (drawable != null) {
            i = drawable.hashCode();
        }
        return (hashCode * 1000003) ^ i;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.zzc);
        StringBuilder sb = new StringBuilder("OfflineAdAssets{advertiserName=");
        sb.append(this.zza);
        sb.append(", imageUrl=");
        return OooOOO0.OooO0Oo(sb, this.zzb, ", icon=", valueOf, "}");
    }

    @Nullable
    public final Drawable zza() {
        return this.zzc;
    }

    @Nullable
    public final String zzb() {
        return this.zza;
    }

    public final String zzc() {
        return this.zzb;
    }
}
