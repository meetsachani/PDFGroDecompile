package com.google.android.gms.internal.consent_sdk;

public final class zzdm implements zzdo {
    private zzdr zza;

    public static void zzb(zzdr zzdr, zzdr zzdr2) {
        zzdm zzdm = (zzdm) zzdr;
        if (zzdm.zza == null) {
            zzdm.zza = zzdr2;
            return;
        }
        throw new IllegalStateException();
    }

    public final Object zza() {
        zzdr zzdr = this.zza;
        if (zzdr != null) {
            return zzdr.zza();
        }
        throw new IllegalStateException();
    }
}
