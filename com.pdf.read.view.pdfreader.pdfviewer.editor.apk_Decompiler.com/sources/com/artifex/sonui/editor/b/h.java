package com.artifex.sonui.editor.b;

import android.graphics.Path;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.artifex.sonui.editor.AnimatableView;

public class h extends k {
    static final /* synthetic */ boolean h = true;
    protected AnimatableView c;
    protected AnimatableView d;
    protected String e;
    protected int f;
    protected int g = this.d.getMeasuredWidth();

    public h(String str, View view, View view2, int i) {
        super(i);
        this.c = (AnimatableView) view;
        AnimatableView animatableView = (AnimatableView) view2;
        this.d = animatableView;
        this.e = str;
        this.f = animatableView.getMeasuredHeight();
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
        this.c.setClipPath((Path) null);
        this.d.setClipPath((Path) null);
        this.c = null;
        this.d = null;
    }
}
