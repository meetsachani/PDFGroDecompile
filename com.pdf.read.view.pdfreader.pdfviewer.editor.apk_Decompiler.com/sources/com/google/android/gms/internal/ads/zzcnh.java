package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.Objects;

final class zzcnh implements zzbkf {
    final /* synthetic */ zzcni zza;

    public zzcnh(zzcni zzcni) {
        Objects.requireNonNull(zzcni);
        this.zza = zzcni;
    }

    public final void zza(Object obj, Map map) {
        zzcni zzcni = this.zza;
        if (zzcni.zzg(zzcni, map)) {
            zzcni.zzc.execute(new zzcng(this));
        }
    }
}
