package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import androidx.annotation.Nullable;

final class zzqz {
    public static void zza(AudioTrack audioTrack, @Nullable zzpp zzpp) {
        audioTrack.setPreferredDevice(zzpp == null ? null : zzpp.zza);
    }
}
