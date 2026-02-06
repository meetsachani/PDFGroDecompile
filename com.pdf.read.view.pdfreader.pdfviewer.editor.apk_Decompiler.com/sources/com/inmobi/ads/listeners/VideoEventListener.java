package com.inmobi.ads.listeners;

import com.inmobi.ads.InMobiNative;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public abstract class VideoEventListener {
    public void onAudioStateChanged(@NotNull InMobiNative inMobiNative, boolean z) {
        C8255OooO0o0.OooOOO0(inMobiNative, "inMobiNative");
    }

    public void onVideoCompleted(@NotNull InMobiNative inMobiNative) {
        C8255OooO0o0.OooOOO0(inMobiNative, "ad");
    }

    public void onVideoSkipped(@NotNull InMobiNative inMobiNative) {
        C8255OooO0o0.OooOOO0(inMobiNative, "ad");
    }
}
