package com.artifex.sonui.editor.b;

import android.view.animation.Animation;

public class k extends Animation implements Animation.AnimationListener {
    private a a = null;

    public interface a {
        void a();
    }

    public k(int i) {
        setDuration((long) i);
        setAnimationListener(this);
    }

    public void a(a aVar) {
        this.a = aVar;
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
}
