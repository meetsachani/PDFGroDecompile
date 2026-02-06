package com.inmobi.ads.listeners;

import com.inmobi.ads.AudioStatus;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiAudio;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public abstract class AudioAdEventListener extends AdEventListener<InMobiAudio> {
    public void onAdDismissed(@NotNull InMobiAudio inMobiAudio) {
        C8255OooO0o0.OooOOO0(inMobiAudio, "ad");
    }

    public void onAdDisplayFailed(@NotNull InMobiAudio inMobiAudio) {
        C8255OooO0o0.OooOOO0(inMobiAudio, "ad");
    }

    public void onAdDisplayed(@NotNull InMobiAudio inMobiAudio) {
        C8255OooO0o0.OooOOO0(inMobiAudio, "ad");
    }

    public void onAdFetchFailed(@NotNull InMobiAudio inMobiAudio, @NotNull InMobiAdRequestStatus inMobiAdRequestStatus) {
        C8255OooO0o0.OooOOO0(inMobiAudio, "ad");
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "status");
    }

    public void onAudioStatusChanged(@NotNull InMobiAudio inMobiAudio, @NotNull AudioStatus audioStatus) {
        C8255OooO0o0.OooOOO0(inMobiAudio, "ad");
        C8255OooO0o0.OooOOO0(audioStatus, "audioStatus");
    }

    public void onRewardsUnlocked(@NotNull InMobiAudio inMobiAudio, @NotNull Map<Object, ? extends Object> map) {
        C8255OooO0o0.OooOOO0(inMobiAudio, "ad");
        C8255OooO0o0.OooOOO0(map, "rewards");
    }

    public void onUserLeftApplication(@NotNull InMobiAudio inMobiAudio) {
        C8255OooO0o0.OooOOO0(inMobiAudio, "ad");
    }
}
