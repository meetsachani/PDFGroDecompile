package com.google.android.gms.internal.ads;

import android.media.AudioManager;

public final /* synthetic */ class zzhy implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ zzib zza;

    public /* synthetic */ zzhy(zzib zzib) {
        this.zza = zzib;
    }

    public final void onAudioFocusChange(int i) {
        zzib.zzc(this.zza, i);
    }
}
