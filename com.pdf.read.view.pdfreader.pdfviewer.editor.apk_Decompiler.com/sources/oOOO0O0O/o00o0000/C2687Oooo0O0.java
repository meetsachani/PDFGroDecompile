package oOOO0O0O.o00o0000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: oOOO0O0O.o00o0000.Oooo0O0  reason: case insensitive filesystem */
public final class C2687Oooo0O0 extends AnimatorListenerAdapter implements C2670OooOO0o {
    private final int mFinalVisibility;
    private boolean mLayoutSuppressed;
    private final ViewGroup mParent;
    private final boolean mSuppressLayout;
    private final View mView;
    public boolean o0000OO0 = false;

    public C2687Oooo0O0(int i, View view) {
        this.mView = view;
        this.mFinalVisibility = i;
        this.mParent = (ViewGroup) view.getParent();
        this.mSuppressLayout = true;
        cWbN6pumKk(true);
    }

    public final void DxDJysLV5r(OooOOO oooOOO) {
    }

    public final void HISPj7KHQ7() {
        cWbN6pumKk(false);
        if (!this.o0000OO0) {
            C2678OooOoO.R7N8DF4OVS(this.mView, this.mFinalVisibility);
        }
    }

    public final void R7N8DF4OVS(OooOOO oooOOO) {
        oooOOO.OooOo0O(this);
    }

    public final void Wja3o2vx62(OooOOO oooOOO) {
    }

    public final void cWbN6pumKk(boolean z) {
        ViewGroup viewGroup;
        if (this.mSuppressLayout && this.mLayoutSuppressed != z && (viewGroup = this.mParent) != null) {
            this.mLayoutSuppressed = z;
            C2679OooOoO0.HISPj7KHQ7(viewGroup, z);
        }
    }

    public final void eyd3OXAZgV() {
        cWbN6pumKk(true);
        if (!this.o0000OO0) {
            C2678OooOoO.R7N8DF4OVS(this.mView, 0);
        }
    }

    public final void onAnimationCancel(Animator animator) {
        this.o0000OO0 = true;
    }

    public final void onAnimationEnd(Animator animator) {
        if (!this.o0000OO0) {
            C2678OooOoO.R7N8DF4OVS(this.mView, this.mFinalVisibility);
            ViewGroup viewGroup = this.mParent;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        cWbN6pumKk(false);
    }

    public final void onAnimationRepeat(Animator animator) {
    }

    public final void onAnimationStart(Animator animator) {
    }

    public final void onAnimationStart(Animator animator, boolean z) {
        if (z) {
            C2678OooOoO.R7N8DF4OVS(this.mView, 0);
            ViewGroup viewGroup = this.mParent;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
    }

    public final void onAnimationEnd(Animator animator, boolean z) {
        if (!z) {
            if (!this.o0000OO0) {
                C2678OooOoO.R7N8DF4OVS(this.mView, this.mFinalVisibility);
                ViewGroup viewGroup = this.mParent;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            cWbN6pumKk(false);
        }
    }
}
