package com.google.android.gms.internal.ads;

import android.graphics.Rect;

public final /* synthetic */ class zzdmp implements zzazd {
    public final /* synthetic */ zzcfg zza;

    public /* synthetic */ zzdmp(zzcfg zzcfg) {
        this.zza = zzcfg;
    }

    public final void zzdr(zzazc zzazc) {
        zzcgy zzN = this.zza.zzN();
        Rect rect = zzazc.zzd;
        zzN.zzr(rect.left, rect.top, false);
    }
}
