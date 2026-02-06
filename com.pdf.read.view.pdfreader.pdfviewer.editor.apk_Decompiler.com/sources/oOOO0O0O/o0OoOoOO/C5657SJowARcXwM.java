package oOOO0O0O.o0ooOOoo;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o000oooO.C1863Wja3o2vx62;
import oOOO0O0O.o0OoO0.C5010HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0ooOOoo.SJowARcXwM  reason: case insensitive filesystem */
public final class C5657SJowARcXwM extends C5652HISPj7KHQ7 {
    private final float maxScaleXDistance;
    private final float maxScaleYDistance;

    public C5657SJowARcXwM(View view) {
        super(view);
        Resources resources = view.getResources();
        this.maxScaleXDistance = resources.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_x_distance);
        this.maxScaleYDistance = resources.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_y_distance);
    }

    public final AnimatorSet R7N8DF4OVS() {
        AnimatorSet animatorSet = new AnimatorSet();
        View view = this.HISPj7KHQ7;
        animatorSet.playTogether(new Animator[]{ObjectAnimator.ofFloat(view, View.SCALE_X, new float[]{1.0f}), ObjectAnimator.ofFloat(view, View.SCALE_Y, new float[]{1.0f})});
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                animatorSet.playTogether(new Animator[]{ObjectAnimator.ofFloat(viewGroup.getChildAt(i), View.SCALE_Y, new float[]{1.0f})});
            }
        }
        animatorSet.setInterpolator(new C1863Wja3o2vx62());
        return animatorSet;
    }

    public final void cWbN6pumKk(float f) {
        float HISPj7KHQ7 = HISPj7KHQ7(f);
        View view = this.HISPj7KHQ7;
        float width = (float) view.getWidth();
        float height = (float) view.getHeight();
        if (width > 0.0f && height > 0.0f) {
            float HISPj7KHQ72 = 1.0f - C5010HISPj7KHQ7.HISPj7KHQ7(0.0f, this.maxScaleXDistance / width, HISPj7KHQ7);
            float HISPj7KHQ73 = 1.0f - C5010HISPj7KHQ7.HISPj7KHQ7(0.0f, this.maxScaleYDistance / height, HISPj7KHQ7);
            view.setScaleX(HISPj7KHQ72);
            view.setPivotY(height);
            view.setScaleY(HISPj7KHQ73);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    childAt.setPivotY((float) (-childAt.getTop()));
                    childAt.setScaleY(HISPj7KHQ73 != 0.0f ? HISPj7KHQ72 / HISPj7KHQ73 : 1.0f);
                }
            }
        }
    }
}
