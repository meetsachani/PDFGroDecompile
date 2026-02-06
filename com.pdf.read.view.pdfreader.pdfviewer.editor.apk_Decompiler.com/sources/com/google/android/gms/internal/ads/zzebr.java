package com.google.android.gms.internal.ads;

import android.app.Activity;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.overlay.zzm;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

final class zzebr extends zzecn {
    private final Activity zza;
    @Nullable
    private final zzm zzb;
    @Nullable
    private final String zzc;
    @Nullable
    private final String zzd;

    public /* synthetic */ zzebr(Activity activity, zzm zzm, String str, String str2, zzebq zzebq) {
        this.zza = activity;
        this.zzb = zzm;
        this.zzc = str;
        this.zzd = str2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002c, code lost:
        r1 = r4.zzc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0041, code lost:
        r1 = r4.zzd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0017, code lost:
        r1 = r4.zzb;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof com.google.android.gms.internal.ads.zzecn
            r2 = 0
            if (r1 == 0) goto L_0x0058
            com.google.android.gms.internal.ads.zzecn r5 = (com.google.android.gms.internal.ads.zzecn) r5
            android.app.Activity r1 = r4.zza
            android.app.Activity r3 = r5.zza()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0058
            com.google.android.gms.ads.internal.overlay.zzm r1 = r4.zzb
            if (r1 != 0) goto L_0x0022
            com.google.android.gms.ads.internal.overlay.zzm r1 = r5.zzb()
            if (r1 != 0) goto L_0x0058
            goto L_0x002c
        L_0x0022:
            com.google.android.gms.ads.internal.overlay.zzm r3 = r5.zzb()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0058
        L_0x002c:
            java.lang.String r1 = r4.zzc
            if (r1 != 0) goto L_0x0037
            java.lang.String r1 = r5.zzc()
            if (r1 != 0) goto L_0x0058
            goto L_0x0041
        L_0x0037:
            java.lang.String r3 = r5.zzc()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0058
        L_0x0041:
            java.lang.String r1 = r4.zzd
            if (r1 != 0) goto L_0x004c
            java.lang.String r5 = r5.zzd()
            if (r5 != 0) goto L_0x0058
            goto L_0x0057
        L_0x004c:
            java.lang.String r5 = r5.zzd()
            boolean r5 = r1.equals(r5)
            if (r5 != 0) goto L_0x0057
            goto L_0x0058
        L_0x0057:
            return r0
        L_0x0058:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzebr.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int hashCode = this.zza.hashCode() ^ 1000003;
        zzm zzm = this.zzb;
        int i = 0;
        int hashCode2 = ((hashCode * 1000003) ^ (zzm == null ? 0 : zzm.hashCode())) * 1000003;
        String str = this.zzc;
        int hashCode3 = (hashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.zzd;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode3 ^ i;
    }

    public final String toString() {
        StringBuilder OooO0oo = OooOOO0.OooO0oo("OfflineUtilsParams{activity=", this.zza.toString(), ", adOverlay=", String.valueOf(this.zzb), ", gwsQueryId=");
        OooO0oo.append(this.zzc);
        OooO0oo.append(", uri=");
        return C2371HISPj7KHQ7.OooO0oO(OooO0oo, this.zzd, "}");
    }

    public final Activity zza() {
        return this.zza;
    }

    @Nullable
    public final zzm zzb() {
        return this.zzb;
    }

    @Nullable
    public final String zzc() {
        return this.zzc;
    }

    @Nullable
    public final String zzd() {
        return this.zzd;
    }
}
