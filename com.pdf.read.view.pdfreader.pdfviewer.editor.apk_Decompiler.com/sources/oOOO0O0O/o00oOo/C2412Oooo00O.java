package oOOO0O0O.o00OoO;

import android.animation.Animator;
import android.animation.ValueAnimator;
import androidx.recyclerview.widget.C0372OooOO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00OoO.Oooo00O  reason: case insensitive filesystem */
public abstract class C2412Oooo00O implements Animator.AnimatorListener {
    private float mFraction;
    public final float o0000OO;
    public final float o0000OO0;
    public final float o0000OOO;
    public final float o0000OOo;
    public final int o0000Oo;
    public final C0372OooOO0o o0000Oo0;
    public final ValueAnimator o0000OoO;
    public boolean o0000o = false;
    public boolean o0000o0;
    public float o0000o0O;
    public float o0000o0o;
    public boolean o0000oO0 = false;

    public C2412Oooo00O(C0372OooOO0o oooOO0o, int i, float f, float f2, float f3, float f4) {
        this.o0000Oo = i;
        this.o0000Oo0 = oooOO0o;
        this.o0000OO0 = f;
        this.o0000OO = f2;
        this.o0000OOO = f3;
        this.o0000OOo = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        this.o0000OoO = ofFloat;
        ofFloat.addUpdateListener(new C2397OooOo(this, 1));
        ofFloat.setTarget(oooOO0o.itemView);
        ofFloat.addListener(this);
        this.mFraction = 0.0f;
    }

    public final void HISPj7KHQ7(float f) {
        this.mFraction = f;
    }

    public final void Wja3o2vx62() {
        float f = this.o0000OO0;
        float f2 = this.o0000OOO;
        int i = (f > f2 ? 1 : (f == f2 ? 0 : -1));
        C0372OooOO0o oooOO0o = this.o0000Oo0;
        if (i == 0) {
            this.o0000o0O = oooOO0o.itemView.getTranslationX();
        } else {
            this.o0000o0O = C2371HISPj7KHQ7.Wja3o2vx62(f2, f, this.mFraction, f);
        }
        float f3 = this.o0000OO;
        float f4 = this.o0000OOo;
        if (f3 == f4) {
            this.o0000o0o = oooOO0o.itemView.getTranslationY();
        } else {
            this.o0000o0o = C2371HISPj7KHQ7.Wja3o2vx62(f4, f3, this.mFraction, f3);
        }
    }

    public final void onAnimationCancel(Animator animator) {
        this.mFraction = 1.0f;
    }

    public void onAnimationEnd(Animator animator) {
        if (!this.o0000oO0) {
            this.o0000Oo0.setIsRecyclable(true);
        }
        this.o0000oO0 = true;
    }

    public final void onAnimationRepeat(Animator animator) {
    }

    public final void onAnimationStart(Animator animator) {
    }
}
