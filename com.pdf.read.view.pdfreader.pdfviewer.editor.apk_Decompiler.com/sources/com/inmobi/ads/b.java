package com.inmobi.ads;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.media.W0;
import com.inmobi.media.X0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class b {
    public static final Animation a(InMobiBanner.AnimationType animationType, float f, float f2) {
        C8255OooO0o0.OooOOO0(animationType, "animationType");
        int i = a.a[animationType.ordinal()];
        if (i == 1) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.5f);
            alphaAnimation.setDuration(1000);
            alphaAnimation.setFillAfter(false);
            alphaAnimation.setInterpolator(new DecelerateInterpolator());
            return alphaAnimation;
        } else if (i == 2) {
            W0 w0 = new W0(f / 2.0f, f2 / 2.0f);
            w0.setDuration(500);
            w0.setFillAfter(false);
            w0.setInterpolator(new AccelerateInterpolator());
            return w0;
        } else if (i != 3) {
            return null;
        } else {
            X0 x0 = new X0(f / 2.0f, f2 / 2.0f);
            x0.setDuration(500);
            x0.setFillAfter(false);
            x0.setInterpolator(new AccelerateInterpolator());
            return x0;
        }
    }
}
