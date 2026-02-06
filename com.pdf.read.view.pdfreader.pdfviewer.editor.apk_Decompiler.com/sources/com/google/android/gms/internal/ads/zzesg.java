package com.google.android.gms.internal.ads;

import android.content.pm.PackageInfo;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.zzg;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzesg implements zzeuc {
    private final zzgdy zza;
    private final zzfcw zzb;
    @Nullable
    private final PackageInfo zzc;
    private final zzg zzd;

    public zzesg(zzgdy zzgdy, zzfcw zzfcw, @Nullable PackageInfo packageInfo, zzg zzg) {
        this.zza = zzgdy;
        this.zzb = zzfcw;
        this.zzc = packageInfo;
        this.zzd = zzg;
    }

    public static /* synthetic */ zzesh zzc(zzesg zzesg) {
        return new zzesh(zzesg.zzb, zzesg.zzc, zzesg.zzd);
    }

    public final int zza() {
        return 26;
    }

    public final C5537OooOoOO zzb() {
        return this.zza.zzb(new zzesf(this));
    }
}
