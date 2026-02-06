package com.artifex.mupdfdemo;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;

public class SafeAnimatorInflater {
    /* access modifiers changed from: private */
    public final View mView;

    public SafeAnimatorInflater(Activity activity, int i, View view) {
        AnimatorSet animatorSet = (AnimatorSet) AnimatorInflater.loadAnimator(activity, R.animator.info);
        this.mView = view;
        animatorSet.setTarget(view);
        animatorSet.addListener(new Animator.AnimatorListener() {
            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationEnd(Animator animator) {
                SafeAnimatorInflater.this.mView.setVisibility(4);
            }

            public void onAnimationRepeat(Animator animator) {
            }

            public void onAnimationStart(Animator animator) {
                SafeAnimatorInflater.this.mView.setVisibility(0);
            }
        });
        animatorSet.start();
    }
}
