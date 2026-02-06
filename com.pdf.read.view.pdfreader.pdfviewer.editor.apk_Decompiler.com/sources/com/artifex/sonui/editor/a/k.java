package com.artifex.sonui.editor.a;

import android.graphics.Path;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.artifex.sonui.editor.SlideShowConductorView;

public abstract class k extends h {
    static final /* synthetic */ boolean h = true;
    protected int f = 0;
    protected int g = 0;

    public k(int i, boolean z, int i2, SlideShowConductorView slideShowConductorView) {
        super(i, z, i2, slideShowConductorView);
        SlideShowConductorView slideShowConductorView2 = this.e;
        if (slideShowConductorView2 != null) {
            this.f = slideShowConductorView2.getSize().y;
            this.g = this.e.getSize().x;
        }
    }

    public void a(float f2) {
        if (!h) {
            throw new AssertionError();
        }
    }

    public void applyTransformation(float f2, Transformation transformation) {
        super.applyTransformation(f2, transformation);
        a(f2);
    }

    public void onAnimationEnd(Animation animation) {
        super.onAnimationEnd(animation);
        this.e.setClipPath((Path) null);
        this.e = null;
    }
}
