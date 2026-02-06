package com.google.ads.mediation.inmobi;

import android.view.ViewGroup;
import android.widget.FrameLayout;

public class InMobiAdViewHolder {
    private final FrameLayout frameLayout;

    public InMobiAdViewHolder(FrameLayout frameLayout2) {
        this.frameLayout = frameLayout2;
    }

    public void addView(InMobiBannerWrapper inMobiBannerWrapper) {
        this.frameLayout.addView(inMobiBannerWrapper.getInMobiBanner());
    }

    public FrameLayout getFrameLayout() {
        return this.frameLayout;
    }

    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        this.frameLayout.setLayoutParams(layoutParams);
    }
}
