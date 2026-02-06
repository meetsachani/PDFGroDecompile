package oOOO0O0O.o0oOoOoo;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.cWbN6pumKk;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o0OOo0o.C4299cWbN6pumKk;
import oOOO0O0O.o0OoO0.C5010HISPj7KHQ7;
import oOOO0O0O.o0OoOOoO.C5082eyd3OXAZgV;
import oOOO0O0O.o0ooOOoo.C5654OooO0O0;

/* renamed from: oOOO0O0O.o0oOoOoo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C5647eyd3OXAZgV extends C5631OooO0o0 {
    private static final float ANIMATION_SCALE_FROM_VALUE = 0.8f;
    private static final int DEFAULT_ANIMATION_FADE_DURATION = 100;
    private static final int DEFAULT_ANIMATION_SCALE_DURATION = 150;
    private final int animationFadeDuration;
    @NonNull
    private final TimeInterpolator animationFadeInterpolator;
    private final int animationScaleDuration;
    @NonNull
    private final TimeInterpolator animationScaleInterpolator;
    @Nullable
    private EditText editText;
    private AnimatorSet iconInAnim;
    private ValueAnimator iconOutAnim;
    private final View.OnFocusChangeListener onFocusChangeListener = new C5082eyd3OXAZgV(this, 1);
    private final View.OnClickListener onIconClickListener = new cWbN6pumKk(this, 21);

    public C5647eyd3OXAZgV(C5629OooO0Oo oooO0Oo) {
        super(oooO0Oo);
        this.animationFadeDuration = C5654OooO0O0.eyd3OXAZgV(oooO0Oo.getContext(), R.attr.motionDurationShort3, 100);
        this.animationScaleDuration = C5654OooO0O0.eyd3OXAZgV(oooO0Oo.getContext(), R.attr.motionDurationShort3, DEFAULT_ANIMATION_SCALE_DURATION);
        this.animationFadeInterpolator = C5654OooO0O0.DxDJysLV5r(oooO0Oo.getContext(), R.attr.motionEasingLinearInterpolator, C5010HISPj7KHQ7.HISPj7KHQ7);
        this.animationScaleInterpolator = C5654OooO0O0.DxDJysLV5r(oooO0Oo.getContext(), R.attr.motionEasingEmphasizedInterpolator, C5010HISPj7KHQ7.DxDJysLV5r);
    }

    public static /* synthetic */ void OooOO0O(C5647eyd3OXAZgV eyd3oxazgv) {
        EditText editText2 = eyd3oxazgv.editText;
        if (editText2 != null) {
            Editable text = editText2.getText();
            if (text != null) {
                text.clear();
            }
            eyd3oxazgv.OooO0oo();
        }
    }

    public final View.OnFocusChangeListener BsUTWEAMAI() {
        return this.onFocusChangeListener;
    }

    public final int DxDJysLV5r() {
        return R.drawable.mtrl_ic_cancel;
    }

    public final void HISPj7KHQ7() {
        if (this.Wja3o2vx62.OooO() == null) {
            OooOO0o(OooOOO0());
        }
    }

    public final void OooO() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{ANIMATION_SCALE_FROM_VALUE, 1.0f});
        ofFloat.setInterpolator(this.animationScaleInterpolator);
        ofFloat.setDuration((long) this.animationScaleDuration);
        ofFloat.addUpdateListener(new C5624HISPj7KHQ7(this, 1));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat2.setInterpolator(this.animationFadeInterpolator);
        ofFloat2.setDuration((long) this.animationFadeDuration);
        ofFloat2.addUpdateListener(new C5624HISPj7KHQ7(this, 0));
        AnimatorSet animatorSet = new AnimatorSet();
        this.iconInAnim = animatorSet;
        animatorSet.playTogether(new Animator[]{ofFloat, ofFloat2});
        this.iconInAnim.addListener(new C5645Wja3o2vx62(this, 0));
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(new float[]{1.0f, 0.0f});
        ofFloat3.setInterpolator(this.animationFadeInterpolator);
        ofFloat3.setDuration((long) this.animationFadeDuration);
        ofFloat3.addUpdateListener(new C5624HISPj7KHQ7(this, 0));
        this.iconOutAnim = ofFloat3;
        ofFloat3.addListener(new C5645Wja3o2vx62(this, 1));
    }

    public final void OooO0Oo(EditText editText2) {
        this.editText = editText2;
        this.HISPj7KHQ7.setEndIconVisible(OooOOO0());
    }

    public final void OooO0oO(boolean z) {
        if (this.Wja3o2vx62.OooO() != null) {
            OooOO0o(z);
        }
    }

    public final void OooOO0() {
        EditText editText2 = this.editText;
        if (editText2 != null) {
            editText2.post(new C4299cWbN6pumKk(this, 16));
        }
    }

    public final void OooOO0o(boolean z) {
        boolean z2 = this.Wja3o2vx62.OooOOOO() == z;
        if (z && !this.iconInAnim.isRunning()) {
            this.iconOutAnim.cancel();
            this.iconInAnim.start();
            if (z2) {
                this.iconInAnim.end();
            }
        } else if (!z) {
            this.iconInAnim.cancel();
            this.iconOutAnim.start();
            if (z2) {
                this.iconOutAnim.end();
            }
        }
    }

    public final boolean OooOOO0() {
        EditText editText2 = this.editText;
        return editText2 != null && (editText2.hasFocus() || this.DxDJysLV5r.hasFocus()) && this.editText.getText().length() > 0;
    }

    public final View.OnClickListener R7N8DF4OVS() {
        return this.onIconClickListener;
    }

    public final View.OnFocusChangeListener cWbN6pumKk() {
        return this.onFocusChangeListener;
    }

    public final int eyd3OXAZgV() {
        return R.string.clear_text_end_icon_content_description;
    }
}
