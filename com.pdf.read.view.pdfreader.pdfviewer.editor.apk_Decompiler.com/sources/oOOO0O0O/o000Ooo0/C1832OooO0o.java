package oOOO0O0O.o000ooo0;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;
import oOOO0O0O.o000Oooo.C1528OooOoO0;

/* renamed from: oOOO0O0O.o000ooo0.OooO0o  reason: case insensitive filesystem */
public final class C1832OooO0o extends AnimationSet implements Runnable {
    private boolean mAnimating = true;
    private final View mChild;
    private boolean mEnded;
    private final ViewGroup mParent;
    private boolean mTransitionEnded;

    public C1832OooO0o(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.mParent = viewGroup;
        this.mChild = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    public final boolean getTransformation(long j, Transformation transformation) {
        this.mAnimating = true;
        if (this.mEnded) {
            return !this.mTransitionEnded;
        }
        if (!super.getTransformation(j, transformation)) {
            this.mEnded = true;
            C1528OooOoO0.HISPj7KHQ7(this.mParent, this);
        }
        return true;
    }

    public final void run() {
        if (this.mEnded || !this.mAnimating) {
            this.mParent.endViewTransition(this.mChild);
            this.mTransitionEnded = true;
            return;
        }
        this.mAnimating = false;
        this.mParent.post(this);
    }

    public final boolean getTransformation(long j, Transformation transformation, float f) {
        this.mAnimating = true;
        if (this.mEnded) {
            return !this.mTransitionEnded;
        }
        if (!super.getTransformation(j, transformation, f)) {
            this.mEnded = true;
            C1528OooOoO0.HISPj7KHQ7(this.mParent, this);
        }
        return true;
    }
}
