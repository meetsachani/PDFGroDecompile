package com.bytedance.sdk.component.adexpress.dynamic.animation.Is;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jT;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rJU;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public abstract class EM implements jT {
    /* access modifiers changed from: private */
    public Set<ScheduledFuture<?>> EM = new HashSet();
    public View Eq;
    public List<ObjectAnimator> Is = Is();
    com.bytedance.sdk.component.adexpress.dynamic.EM.Is vDE;

    public class Is implements Runnable {
        ObjectAnimator Is;
        ScheduledFuture<?> vDE;

        public Is(ObjectAnimator objectAnimator) {
            this.Is = objectAnimator;
        }

        public void Is(ScheduledFuture<?> scheduledFuture) {
            this.vDE = scheduledFuture;
        }

        public void run() {
            if (com.bytedance.sdk.component.adexpress.Is.Is.Is.Is().Eq() != null) {
                com.bytedance.sdk.component.adexpress.Is.Is.Is.Is().Eq().Eq().post(new Runnable() {
                    public void run() {
                        Is.this.Is.resume();
                    }
                });
                if (this.vDE != null) {
                    EM.this.EM.remove(this.vDE);
                }
            }
        }
    }

    public EM(View view, com.bytedance.sdk.component.adexpress.dynamic.EM.Is is) {
        this.Eq = view;
        this.vDE = is;
    }

    public void Eq() {
        List<ObjectAnimator> list = this.Is;
        if (list != null) {
            for (final ObjectAnimator next : list) {
                next.start();
                if (this.vDE.uQ() > 0.0d) {
                    next.addListener(new Animator.AnimatorListener() {
                        public void onAnimationCancel(Animator animator) {
                        }

                        public void onAnimationEnd(Animator animator) {
                        }

                        public void onAnimationRepeat(Animator animator) {
                            next.pause();
                            Is is = new Is(next);
                            ScheduledFuture Is2 = com.bytedance.sdk.component.adexpress.EM.EM.Is(is, (long) (EM.this.vDE.uQ() * 1000.0d), TimeUnit.MILLISECONDS);
                            is.Is(Is2);
                            EM.this.EM.add(Is2);
                        }

                        public void onAnimationStart(Animator animator) {
                        }
                    });
                }
            }
        }
    }

    public abstract List<ObjectAnimator> Is();

    public void vDE() {
        List<ObjectAnimator> list = this.Is;
        if (list != null) {
            for (ObjectAnimator next : list) {
                next.cancel();
                next.removeAllUpdateListeners();
            }
            for (ScheduledFuture<?> cancel : this.EM) {
                cancel.cancel(true);
            }
        }
    }

    public ObjectAnimator Is(final ObjectAnimator objectAnimator) {
        objectAnimator.setStartDelay((long) (this.vDE.Bm() * 1000.0d));
        if (this.vDE.sWS() > 0) {
            objectAnimator.setRepeatCount(this.vDE.sWS() - 1);
        } else {
            objectAnimator.setRepeatCount(-1);
        }
        if (!"normal".equals(this.vDE.YWK())) {
            if ("alternate".equals(this.vDE.YWK()) || "alternate-reverse".equals(this.vDE.YWK())) {
                objectAnimator.setRepeatMode(2);
            } else {
                objectAnimator.setRepeatMode(1);
            }
        }
        if ("ease-in-out".equals(this.vDE.vZ())) {
            objectAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        } else if ("ease-in".equals(this.vDE.YWK())) {
            objectAnimator.setInterpolator(new AccelerateInterpolator());
        } else if ("ease-out".equals(this.vDE.YWK())) {
            objectAnimator.setInterpolator(new DecelerateInterpolator());
        } else {
            objectAnimator.setInterpolator(new LinearInterpolator());
        }
        objectAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (valueAnimator.getCurrentPlayTime() > 0) {
                    EM.this.Eq.setVisibility(0);
                    if (EM.this.Eq.getParent() instanceof rJU) {
                        ((View) EM.this.Eq.getParent()).setVisibility(0);
                    }
                    objectAnimator.removeAllUpdateListeners();
                }
            }
        });
        return objectAnimator;
    }
}
