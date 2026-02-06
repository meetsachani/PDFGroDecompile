package com.google.android.gms.internal.ads;

import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class zzdpc implements View.OnTouchListener {
    public final /* synthetic */ zzdpi zza;

    public /* synthetic */ zzdpc(zzdpi zzdpi) {
        this.zza = zzdpi;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        zzdpi.zzh(this.zza, view, motionEvent);
        return false;
    }
}
