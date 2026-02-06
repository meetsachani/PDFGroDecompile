package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.zzg;
import com.google.android.gms.common.util.Clock;

final class zzbyh {
    private Context zza;
    private Clock zzb;
    private zzg zzc;
    private zzbyo zzd;

    private zzbyh() {
        throw null;
    }

    public final zzbyh zza(zzg zzg) {
        this.zzc = zzg;
        return this;
    }

    public final zzbyh zzb(Context context) {
        context.getClass();
        this.zza = context;
        return this;
    }

    public final zzbyh zzc(Clock clock) {
        clock.getClass();
        this.zzb = clock;
        return this;
    }

    public final zzbyh zzd(zzbyo zzbyo) {
        this.zzd = zzbyo;
        return this;
    }

    public final zzbyp zze() {
        zzhgz.zzc(this.zza, Context.class);
        zzhgz.zzc(this.zzb, Clock.class);
        zzhgz.zzc(this.zzc, zzg.class);
        zzhgz.zzc(this.zzd, zzbyo.class);
        return new zzbyi(this.zza, this.zzb, this.zzc, this.zzd);
    }

    public /* synthetic */ zzbyh(zzbyj zzbyj) {
    }
}
