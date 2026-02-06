package com.google.android.gms.internal.measurement;

import android.content.Context;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;

final class zzjj extends zzkg {
    private final Context zza;
    private final C5382OooOo zzb;

    public zzjj(Context context, C5382OooOo oooOo) {
        this.zza = context;
        this.zzb = oooOo;
    }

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
            boolean r1 = r5 instanceof com.google.android.gms.internal.measurement.zzkg
            r2 = 0
            if (r1 == 0) goto L_0x002e
            com.google.android.gms.internal.measurement.zzkg r5 = (com.google.android.gms.internal.measurement.zzkg) r5
            android.content.Context r1 = r4.zza
            android.content.Context r3 = r5.zza()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x002e
            oOOO0O0O.o0Ooo0oO.OooOo r1 = r4.zzb
            if (r1 != 0) goto L_0x0022
            oOOO0O0O.o0Ooo0oO.OooOo r5 = r5.zzb()
            if (r5 != 0) goto L_0x002e
            goto L_0x002d
        L_0x0022:
            oOOO0O0O.o0Ooo0oO.OooOo r5 = r5.zzb()
            boolean r5 = r1.equals(r5)
            if (r5 != 0) goto L_0x002d
            goto L_0x002e
        L_0x002d:
            return r0
        L_0x002e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjj.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int hashCode = this.zza.hashCode() ^ 1000003;
        C5382OooOo oooOo = this.zzb;
        return (hashCode * 1000003) ^ (oooOo == null ? 0 : oooOo.hashCode());
    }

    public final String toString() {
        return C2371HISPj7KHQ7.OooO00o("FlagsContext{context=", this.zza.toString(), ", hermeticFileOverrides=", String.valueOf(this.zzb), "}");
    }

    public final Context zza() {
        return this.zza;
    }

    public final C5382OooOo zzb() {
        return this.zzb;
    }
}
