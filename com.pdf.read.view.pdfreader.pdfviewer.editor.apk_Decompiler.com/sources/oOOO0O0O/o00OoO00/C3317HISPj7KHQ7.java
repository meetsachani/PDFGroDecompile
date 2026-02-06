package oOOO0O0O.o00ooO00;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: oOOO0O0O.o00ooO00.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C3317HISPj7KHQ7 extends ValueAnimator {
    private final Set<Animator.AnimatorListener> listeners = new CopyOnWriteArraySet();
    private final Set<Animator.AnimatorPauseListener> pauseListeners = new CopyOnWriteArraySet();
    private final Set<ValueAnimator.AnimatorUpdateListener> updateListeners = new CopyOnWriteArraySet();

    public final void BsUTWEAMAI() {
        for (Animator.AnimatorPauseListener onAnimationResume : this.pauseListeners) {
            onAnimationResume.onAnimationResume(this);
        }
    }

    public final void DxDJysLV5r() {
        for (Animator.AnimatorListener onAnimationRepeat : this.listeners) {
            onAnimationRepeat.onAnimationRepeat(this);
        }
    }

    public void HISPj7KHQ7() {
        for (Animator.AnimatorListener onAnimationCancel : this.listeners) {
            onAnimationCancel.onAnimationCancel(this);
        }
    }

    public final void R7N8DF4OVS(boolean z) {
        for (Animator.AnimatorListener onAnimationStart : this.listeners) {
            onAnimationStart.onAnimationStart(this, z);
        }
    }

    public final void Wja3o2vx62(boolean z) {
        for (Animator.AnimatorListener onAnimationEnd : this.listeners) {
            onAnimationEnd.onAnimationEnd(this, z);
        }
    }

    public final void addListener(Animator.AnimatorListener animatorListener) {
        this.listeners.add(animatorListener);
    }

    public final void addPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.pauseListeners.add(animatorPauseListener);
    }

    public final void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.updateListeners.add(animatorUpdateListener);
    }

    public final void cWbN6pumKk() {
        for (ValueAnimator.AnimatorUpdateListener onAnimationUpdate : this.updateListeners) {
            onAnimationUpdate.onAnimationUpdate(this);
        }
    }

    public final void eyd3OXAZgV() {
        for (Animator.AnimatorPauseListener onAnimationPause : this.pauseListeners) {
            onAnimationPause.onAnimationPause(this);
        }
    }

    public final long getStartDelay() {
        throw new UnsupportedOperationException("LottieAnimator does not support getStartDelay.");
    }

    public final void removeAllListeners() {
        this.listeners.clear();
    }

    public final void removeAllUpdateListeners() {
        this.updateListeners.clear();
    }

    public final void removeListener(Animator.AnimatorListener animatorListener) {
        this.listeners.remove(animatorListener);
    }

    public final void removePauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.pauseListeners.remove(animatorPauseListener);
    }

    public final void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.updateListeners.remove(animatorUpdateListener);
    }

    public final void setInterpolator(TimeInterpolator timeInterpolator) {
        throw new UnsupportedOperationException("LottieAnimator does not support setInterpolator.");
    }

    public final void setStartDelay(long j) {
        throw new UnsupportedOperationException("LottieAnimator does not support setStartDelay.");
    }

    public final ValueAnimator setDuration(long j) {
        throw new UnsupportedOperationException("LottieAnimator does not support setDuration.");
    }
}
