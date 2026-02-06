package oOOO0O0O.o0ooOOoo;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.Oooo000.Wja3o2vx62;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000oooO.C1863Wja3o2vx62;
import oOOO0O0O.o0OoO0.C5010HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0ooOOoo.OooO00o  reason: case insensitive filesystem */
public final class C5653OooO00o extends C5652HISPj7KHQ7 {
    private final float maxScaleXDistanceGrow;
    private final float maxScaleXDistanceShrink;
    private final float maxScaleYDistance;

    public C5653OooO00o(View view) {
        super(view);
        Resources resources = view.getResources();
        this.maxScaleXDistanceShrink = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_shrink);
        this.maxScaleXDistanceGrow = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_grow);
        this.maxScaleYDistance = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_y_distance);
    }

    public final void R7N8DF4OVS() {
        if (Wja3o2vx62() != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            View view = this.HISPj7KHQ7;
            animatorSet.playTogether(new Animator[]{ObjectAnimator.ofFloat(view, View.SCALE_X, new float[]{1.0f}), ObjectAnimator.ofFloat(view, View.SCALE_Y, new float[]{1.0f})});
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    animatorSet.playTogether(new Animator[]{ObjectAnimator.ofFloat(viewGroup.getChildAt(i), View.SCALE_Y, new float[]{1.0f})});
                }
            }
            animatorSet.setDuration((long) this.DxDJysLV5r);
            animatorSet.start();
        }
    }

    public final void SJowARcXwM(int i, float f, boolean z) {
        float HISPj7KHQ7 = HISPj7KHQ7(f);
        int i2 = C1550OoooOo0.HISPj7KHQ7;
        View view = this.HISPj7KHQ7;
        boolean z2 = (Gravity.getAbsoluteGravity(i, view.getLayoutDirection()) & 3) == 3;
        boolean z3 = z == z2;
        int width = view.getWidth();
        int height = view.getHeight();
        float f2 = (float) width;
        if (f2 > 0.0f) {
            float f3 = (float) height;
            if (f3 > 0.0f) {
                float f4 = this.maxScaleXDistanceShrink / f2;
                float f5 = this.maxScaleXDistanceGrow / f2;
                float f6 = this.maxScaleYDistance / f3;
                if (z2) {
                    f2 = 0.0f;
                }
                view.setPivotX(f2);
                if (!z3) {
                    f5 = -f4;
                }
                float HISPj7KHQ72 = C5010HISPj7KHQ7.HISPj7KHQ7(0.0f, f5, HISPj7KHQ7);
                float f7 = HISPj7KHQ72 + 1.0f;
                view.setScaleX(f7);
                float HISPj7KHQ73 = 1.0f - C5010HISPj7KHQ7.HISPj7KHQ7(0.0f, f6, HISPj7KHQ7);
                view.setScaleY(HISPj7KHQ73);
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                        View childAt = viewGroup.getChildAt(i3);
                        childAt.setPivotX(z2 ? (float) (childAt.getWidth() + (width - childAt.getRight())) : (float) (-childAt.getLeft()));
                        childAt.setPivotY((float) (-childAt.getTop()));
                        float f8 = z3 ? 1.0f - HISPj7KHQ72 : 1.0f;
                        float f9 = HISPj7KHQ73 != 0.0f ? (f7 / HISPj7KHQ73) * f8 : 1.0f;
                        childAt.setScaleX(f8);
                        childAt.setScaleY(f9);
                    }
                }
            }
        }
    }

    public final void cWbN6pumKk(Wja3o2vx62 wja3o2vx62, int i, AnimatorListenerAdapter animatorListenerAdapter, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        int i2;
        boolean z = wja3o2vx62.Wja3o2vx62() == 0;
        int i3 = C1550OoooOo0.HISPj7KHQ7;
        View view = this.HISPj7KHQ7;
        boolean z2 = (Gravity.getAbsoluteGravity(i, view.getLayoutDirection()) & 3) == 3;
        float scaleX = view.getScaleX() * ((float) view.getWidth());
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            i2 = z2 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
        } else {
            i2 = 0;
        }
        float f = scaleX + ((float) i2);
        Property property = View.TRANSLATION_X;
        if (z2) {
            f = -f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, new float[]{f});
        if (animatorUpdateListener != null) {
            ofFloat.addUpdateListener(animatorUpdateListener);
        }
        ofFloat.setInterpolator(new C1863Wja3o2vx62());
        ofFloat.setDuration((long) C5010HISPj7KHQ7.eyd3OXAZgV(wja3o2vx62.HISPj7KHQ7(), this.Wja3o2vx62, this.eyd3OXAZgV));
        ofFloat.addListener(new C5655OyIbF7L6XB(this, z, i));
        ofFloat.addListener(animatorListenerAdapter);
        ofFloat.start();
    }
}
