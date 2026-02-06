package com.bytedance.adsdk.vDE.rJU;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

public abstract class Is extends ValueAnimator {
    private final Set<Animator.AnimatorPauseListener> Eq = new CopyOnWriteArraySet();
    private final Set<ValueAnimator.AnimatorUpdateListener> Is = new CopyOnWriteArraySet();
    private final Set<Animator.AnimatorListener> vDE = new CopyOnWriteArraySet();

    public void EM() {
        for (Animator.AnimatorPauseListener onAnimationPause : this.Eq) {
            onAnimationPause.onAnimationPause(this);
        }
    }

    public void Eq() {
        for (ValueAnimator.AnimatorUpdateListener onAnimationUpdate : this.Is) {
            onAnimationUpdate.onAnimationUpdate(this);
        }
    }

    public void Is(boolean z) {
        for (Animator.AnimatorListener onAnimationStart : this.vDE) {
            onAnimationStart.onAnimationStart(this, z);
        }
    }

    public void addListener(Animator.AnimatorListener animatorListener) {
        this.vDE.add(animatorListener);
    }

    public void addPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.Eq.add(animatorPauseListener);
    }

    public void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.Is.add(animatorUpdateListener);
    }

    public void eV() {
        for (Animator.AnimatorPauseListener onAnimationResume : this.Eq) {
            onAnimationResume.onAnimationResume(this);
        }
    }

    public long getStartDelay() {
        throw new UnsupportedOperationException("LottieAnimator does not support getStartDelay.");
    }

    public void removeAllListeners() {
        this.vDE.clear();
    }

    public void removeAllUpdateListeners() {
        this.Is.clear();
    }

    public void removeListener(Animator.AnimatorListener animatorListener) {
        this.vDE.remove(animatorListener);
    }

    public void removePauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.Eq.remove(animatorPauseListener);
    }

    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.Is.remove(animatorUpdateListener);
    }

    public void setInterpolator(TimeInterpolator timeInterpolator) {
        throw new UnsupportedOperationException("LottieAnimator does not support setInterpolator.");
    }

    public void setStartDelay(long j) {
        throw new UnsupportedOperationException("LottieAnimator does not support setStartDelay.");
    }

    public void vDE(boolean z) {
        for (Animator.AnimatorListener onAnimationEnd : this.vDE) {
            onAnimationEnd.onAnimationEnd(this, z);
        }
    }

    public ValueAnimator setDuration(long j) {
        throw new UnsupportedOperationException("LottieAnimator does not support setDuration.");
    }

    public void Is() {
        for (Animator.AnimatorListener onAnimationRepeat : this.vDE) {
            onAnimationRepeat.onAnimationRepeat(this);
        }
    }

    public void vDE() {
        for (Animator.AnimatorListener onAnimationCancel : this.vDE) {
            onAnimationCancel.onAnimationCancel(this);
        }
    }
}
