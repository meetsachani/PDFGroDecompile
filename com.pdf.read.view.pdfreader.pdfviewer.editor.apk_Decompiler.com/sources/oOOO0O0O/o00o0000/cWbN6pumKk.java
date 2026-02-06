package oOOO0O0O.o00o0000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Paint;
import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;

public final class cWbN6pumKk extends AnimatorListenerAdapter implements C2670OooOO0o {
    private boolean mLayerTypeChanged = false;
    private final View mView;

    public cWbN6pumKk(View view) {
        this.mView = view;
    }

    public final void BsUTWEAMAI(OooOOO oooOOO) {
    }

    public final void DxDJysLV5r(OooOOO oooOOO) {
    }

    public final void HISPj7KHQ7() {
        this.mView.setTag(R.id.transition_pause_alpha, Float.valueOf(this.mView.getVisibility() == 0 ? C2678OooOoO.Wja3o2vx62(this.mView) : 0.0f));
    }

    public final void R7N8DF4OVS(OooOOO oooOOO) {
    }

    public final void Wja3o2vx62(OooOOO oooOOO) {
    }

    public final void eyd3OXAZgV() {
        this.mView.setTag(R.id.transition_pause_alpha, (Object) null);
    }

    public final void onAnimationCancel(Animator animator) {
        C2678OooOoO.BsUTWEAMAI(this.mView, 1.0f);
    }

    public final void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }

    public final void onAnimationStart(Animator animator) {
        if (this.mView.hasOverlappingRendering() && this.mView.getLayerType() == 0) {
            this.mLayerTypeChanged = true;
            this.mView.setLayerType(2, (Paint) null);
        }
    }

    public final void onAnimationEnd(Animator animator, boolean z) {
        if (this.mLayerTypeChanged) {
            this.mView.setLayerType(0, (Paint) null);
        }
        if (!z) {
            C2678OooOoO.BsUTWEAMAI(this.mView, 1.0f);
            C2678OooOoO.HISPj7KHQ7();
        }
    }
}
