package com.artifex.sonui.editor.a;

import android.view.animation.Animation;
import com.artifex.sonui.editor.SlideShowConductorView;

public abstract class h extends Animation implements Animation.AnimationListener {
    private a a = null;
    protected int c = 0;
    protected int d = 0;
    SlideShowConductorView e;

    public interface a {
        void a();
    }

    public h(int i, boolean z, int i2, SlideShowConductorView slideShowConductorView) {
        setDuration((long) i2);
        setAnimationListener(this);
        int i3 = 1;
        setRepeatCount(i - 1);
        setRepeatMode(z ? 2 : i3);
        this.e = slideShowConductorView;
    }

    public void a() {
        cancel();
        this.e.setOpacity(this.c == 0 ? 1.0f : 0.0f);
    }

    public void b(int i) {
        this.c = i;
    }

    public void onAnimationEnd(Animation animation) {
        a aVar = this.a;
        if (aVar != null) {
            aVar.a();
            this.a = null;
        }
        setAnimationListener((Animation.AnimationListener) null);
    }

    public void onAnimationRepeat(Animation animation) {
    }

    public void onAnimationStart(Animation animation) {
    }

    public void a(int i) {
        this.d = i;
    }
}
