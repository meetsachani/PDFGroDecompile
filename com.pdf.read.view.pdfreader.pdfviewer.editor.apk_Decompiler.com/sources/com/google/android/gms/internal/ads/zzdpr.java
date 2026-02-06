package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;

public final class zzdpr implements zzcwt {
    @Nullable
    private final zzcfg zza;

    public zzdpr(@Nullable zzcfg zzcfg) {
        this.zza = zzcfg;
    }

    public final void zzdj(@Nullable Context context) {
        zzcfg zzcfg = this.zza;
        if (zzcfg != null) {
            zzcfg.destroy();
        }
    }

    public final void zzdl(@Nullable Context context) {
        zzcfg zzcfg = this.zza;
        if (zzcfg != null) {
            zzcfg.onPause();
        }
    }

    public final void zzdm(@Nullable Context context) {
        zzcfg zzcfg = this.zza;
        if (zzcfg != null) {
            zzcfg.onResume();
        }
    }
}
