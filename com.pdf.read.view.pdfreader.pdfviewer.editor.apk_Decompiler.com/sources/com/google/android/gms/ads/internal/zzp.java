package com.google.android.gms.ads.internal;

import android.view.MotionEvent;
import android.view.View;
import java.util.Objects;

final class zzp implements View.OnTouchListener {
    final /* synthetic */ zzu zza;

    public zzp(zzu zzu) {
        Objects.requireNonNull(zzu);
        this.zza = zzu;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        zzu zzu = this.zza;
        if (zzu.zzh == null) {
            return false;
        }
        zzu.zzh.zzd(motionEvent);
        return false;
    }
}
