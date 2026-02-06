package com.google.android.gms.internal.ads;

import android.media.AudioRouting;

public final /* synthetic */ class zzrg implements AudioRouting.OnRoutingChangedListener {
    public final /* synthetic */ zzrh zza;

    public /* synthetic */ zzrg(zzrh zzrh) {
        this.zza = zzrh;
    }

    public final void onRoutingChanged(AudioRouting audioRouting) {
        zzrh.zza(this.zza, audioRouting);
    }
}
