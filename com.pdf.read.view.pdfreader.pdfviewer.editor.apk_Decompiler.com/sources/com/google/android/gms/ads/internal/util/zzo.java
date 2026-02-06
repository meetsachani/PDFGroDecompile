package com.google.android.gms.ads.internal.util;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.google.android.gms.internal.ads.zzbee;
import com.google.android.gms.internal.ads.zzbef;
import com.google.android.gms.internal.ads.zzhhh;
import java.util.Objects;
import oOOO0O0O.o000oOoO.C1656OooO0o;
import oOOO0O0O.o000oOoO.C1658OooO0oO;

final class zzo implements zzbee {
    final /* synthetic */ zzbef zza;
    final /* synthetic */ Context zzb;
    final /* synthetic */ Uri zzc;

    public zzo(zzs zzs, zzbef zzbef, Context context, Uri uri) {
        this.zza = zzbef;
        this.zzb = context;
        this.zzc = uri;
        Objects.requireNonNull(zzs);
    }

    public final void zza() {
        zzbef zzbef = this.zza;
        C1658OooO0oO HISPj7KHQ7 = new C1656OooO0o(zzbef.zza()).HISPj7KHQ7();
        Context context = this.zzb;
        HISPj7KHQ7.HISPj7KHQ7.setPackage(zzhhh.zza(context));
        HISPj7KHQ7.HISPj7KHQ7(context, this.zzc);
        zzbef.zzf((Activity) context);
    }
}
