package com.google.android.gms.ads.internal.util;

import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.internal.ads.zzaqh;
import com.google.android.gms.internal.ads.zzaqm;
import java.util.Objects;
import oOOO0O0O.OoooOoo.C0810OooO0o;

final class zzbi implements zzaqh {
    final /* synthetic */ String zza;
    final /* synthetic */ zzbk zzb;

    public zzbi(zzbo zzbo, String str, zzbk zzbk) {
        this.zza = str;
        this.zzb = zzbk;
        Objects.requireNonNull(zzbo);
    }

    public final void zza(zzaqm zzaqm) {
        String OooOO0O = C0810OooO0o.OooOO0O(new StringBuilder("Failed to load URL: "), this.zza, "\n", zzaqm.toString());
        int i = zze.zza;
        zzo.zzj(OooOO0O);
        this.zzb.zza((Object) null);
    }
}
