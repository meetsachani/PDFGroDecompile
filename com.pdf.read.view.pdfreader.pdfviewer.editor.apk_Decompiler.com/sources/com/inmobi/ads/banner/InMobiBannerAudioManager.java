package com.inmobi.ads.banner;

import android.view.View;
import android.view.ViewGroup;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.media.C5750b5;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class InMobiBannerAudioManager {
    @NotNull
    public static final InMobiBannerAudioManager INSTANCE = new InMobiBannerAudioManager();

    public static InMobiBanner a(ViewGroup viewGroup) {
        InMobiBanner a;
        if (!(viewGroup instanceof InMobiBanner)) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if ((childAt instanceof ViewGroup) && (a = a((ViewGroup) childAt)) != null) {
                    return a;
                }
            }
            return null;
        } else if (viewGroup.getVisibility() != 0 || !viewGroup.isShown()) {
            return null;
        } else {
            return (InMobiBanner) viewGroup;
        }
    }

    public static final void setAudioEnabled(boolean z) {
        C5750b5.d.set(z);
    }

    public static final <T extends ViewGroup> void setAudioListener(@NotNull T t, @NotNull AudioListener audioListener) {
        C8255OooO0o0.OooOOO0(t, "t");
        C8255OooO0o0.OooOOO0(audioListener, "audioListener");
        INSTANCE.getClass();
        InMobiBanner a = a(t);
        if (a != null && a.isAudioAd()) {
            a.setAudioListener(audioListener);
        }
    }
}
