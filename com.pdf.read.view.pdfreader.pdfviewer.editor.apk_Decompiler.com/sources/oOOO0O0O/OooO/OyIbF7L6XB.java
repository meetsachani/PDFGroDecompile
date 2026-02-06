package oOOO0O0O.OooO;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

public final class OyIbF7L6XB extends AnimatorListenerAdapter implements C0388OooOoO0 {

    /* renamed from: b  reason: collision with root package name */
    private final View f3629b;
    private final int c;
    private final ViewGroup d;
    private final boolean e;
    private boolean f;
    public boolean o0000OO0 = false;

    public OyIbF7L6XB(int i, View view) {
        this.f3629b = view;
        this.c = i;
        this.d = (ViewGroup) view.getParent();
        this.e = true;
        Wja3o2vx62(true);
    }

    public final void HISPj7KHQ7(C0387OooOoO oooOoO) {
        if (!this.o0000OO0) {
            eyd3OXAZgV.Wja3o2vx62(this.f3629b, this.c);
            ViewGroup viewGroup = this.d;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        Wja3o2vx62(false);
        oooOoO.OooOOOo(this);
    }

    public final void Wja3o2vx62(boolean z) {
        ViewGroup viewGroup;
        if (this.e && this.f != z && (viewGroup = this.d) != null) {
            this.f = z;
            C0396Oooo0O0.HISPj7KHQ7(viewGroup, z);
        }
    }

    public final void b() {
        Wja3o2vx62(false);
    }

    public final void c() {
        Wja3o2vx62(true);
    }

    public final void d() {
    }

    public final void onAnimationCancel(Animator animator) {
        this.o0000OO0 = true;
    }

    public final void onAnimationEnd(Animator animator) {
        if (!this.o0000OO0) {
            eyd3OXAZgV.Wja3o2vx62(this.f3629b, this.c);
            ViewGroup viewGroup = this.d;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        Wja3o2vx62(false);
    }

    public final void onAnimationPause(Animator animator) {
        if (!this.o0000OO0) {
            eyd3OXAZgV.Wja3o2vx62(this.f3629b, this.c);
        }
    }

    public final void onAnimationRepeat(Animator animator) {
    }

    public final void onAnimationResume(Animator animator) {
        if (!this.o0000OO0) {
            eyd3OXAZgV.Wja3o2vx62(this.f3629b, 0);
        }
    }

    public final void onAnimationStart(Animator animator) {
    }
}
