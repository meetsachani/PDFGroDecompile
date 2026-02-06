package com.google.android.gms.internal.ads;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import androidx.annotation.Nullable;
import java.util.Objects;

public final class zzch {
    private final int zza = 1;
    private final AudioManager.OnAudioFocusChangeListener zzb;
    private final Handler zzc;
    private final zze zzd;
    private final boolean zze;
    @Nullable
    private final Object zzf;

    public zzch(int i, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, zze zze2, boolean z) {
        this.zzc = handler;
        this.zzd = zze2;
        this.zze = false;
        this.zzb = onAudioFocusChangeListener;
        this.zzf = new AudioFocusRequest.Builder(1).setAudioAttributes(zze2.zza().zza).setWillPauseWhenDucked(false).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).build();
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzch)) {
            return false;
        }
        zzch zzch = (zzch) obj;
        int i = zzch.zza;
        return Objects.equals(this.zzb, zzch.zzb) && Objects.equals(this.zzc, zzch.zzc) && Objects.equals(this.zzd, zzch.zzd);
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{1, this.zzb, this.zzc, this.zzd, Boolean.FALSE});
    }

    public final AudioFocusRequest zza() {
        Object obj = this.zzf;
        obj.getClass();
        return (AudioFocusRequest) obj;
    }

    public final AudioManager.OnAudioFocusChangeListener zzb() {
        return this.zzb;
    }

    public final zze zzc() {
        return this.zzd;
    }
}
