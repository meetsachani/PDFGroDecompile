package com.artifex.mupdfdemo;

import android.view.View;

public class Stepper {
    protected boolean mPending = false;
    protected final View mPoster;
    protected final Runnable mTask;

    public Stepper(View view, Runnable runnable) {
        this.mPoster = view;
        this.mTask = runnable;
    }

    public void prod() {
        if (!this.mPending) {
            this.mPending = true;
            this.mPoster.postOnAnimation(new Runnable() {
                public void run() {
                    Stepper stepper = Stepper.this;
                    stepper.mPending = false;
                    stepper.mTask.run();
                }
            });
        }
    }
}
