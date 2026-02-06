package oOOO0O0O.o0oOoOoo;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.textfield.TextInputLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o0OoO0.C5010HISPj7KHQ7;
import oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0ooOOoo.C5654OooO0O0;

/* renamed from: oOOO0O0O.o0oOoOoo.OooO0oo  reason: case insensitive filesystem */
public final class C5633OooO0oo {
    private static final int CAPTION_STATE_ERROR = 1;
    private static final int CAPTION_STATE_HELPER_TEXT = 2;
    private static final int CAPTION_STATE_NONE = 0;
    private static final int DEFAULT_CAPTION_FADE_ANIMATION_DURATION = 167;
    private static final int DEFAULT_CAPTION_TRANSLATION_Y_ANIMATION_DURATION = 217;
    /* access modifiers changed from: private */
    @Nullable
    public Animator captionAnimator;
    private FrameLayout captionArea;
    /* access modifiers changed from: private */
    public int captionDisplayed;
    private final int captionFadeInAnimationDuration;
    @NonNull
    private final TimeInterpolator captionFadeInAnimationInterpolator;
    private final int captionFadeOutAnimationDuration;
    @NonNull
    private final TimeInterpolator captionFadeOutAnimationInterpolator;
    private int captionToShow;
    private final int captionTranslationYAnimationDuration;
    @NonNull
    private final TimeInterpolator captionTranslationYAnimationInterpolator;
    private final float captionTranslationYPx;
    private final Context context;
    private boolean errorEnabled;
    @Nullable
    private CharSequence errorText;
    private int errorTextAppearance;
    /* access modifiers changed from: private */
    @Nullable
    public TextView errorView;
    private int errorViewAccessibilityLiveRegion;
    @Nullable
    private CharSequence errorViewContentDescription;
    @Nullable
    private ColorStateList errorViewTextColor;
    private CharSequence helperText;
    private boolean helperTextEnabled;
    private int helperTextTextAppearance;
    @Nullable
    private TextView helperTextView;
    @Nullable
    private ColorStateList helperTextViewTextColor;
    private LinearLayout indicatorArea;
    private int indicatorsAdded;
    /* access modifiers changed from: private */
    @NonNull
    public final TextInputLayout textInputView;
    private Typeface typeface;

    public C5633OooO0oo(TextInputLayout textInputLayout) {
        Context context2 = textInputLayout.getContext();
        this.context = context2;
        this.textInputView = textInputLayout;
        this.captionTranslationYPx = (float) context2.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
        this.captionTranslationYAnimationDuration = C5654OooO0O0.eyd3OXAZgV(context2, R.attr.motionDurationShort4, 217);
        this.captionFadeInAnimationDuration = C5654OooO0O0.eyd3OXAZgV(context2, R.attr.motionDurationMedium4, DEFAULT_CAPTION_FADE_ANIMATION_DURATION);
        this.captionFadeOutAnimationDuration = C5654OooO0O0.eyd3OXAZgV(context2, R.attr.motionDurationShort4, DEFAULT_CAPTION_FADE_ANIMATION_DURATION);
        this.captionTranslationYAnimationInterpolator = C5654OooO0O0.DxDJysLV5r(context2, R.attr.motionEasingEmphasizedDecelerateInterpolator, C5010HISPj7KHQ7.DxDJysLV5r);
        LinearInterpolator linearInterpolator = C5010HISPj7KHQ7.HISPj7KHQ7;
        this.captionFadeInAnimationInterpolator = C5654OooO0O0.DxDJysLV5r(context2, R.attr.motionEasingEmphasizedDecelerateInterpolator, linearInterpolator);
        this.captionFadeOutAnimationInterpolator = C5654OooO0O0.DxDJysLV5r(context2, R.attr.motionEasingLinearInterpolator, linearInterpolator);
    }

    public final void BsUTWEAMAI(TextView textView, int i) {
        if (this.indicatorArea == null && this.captionArea == null) {
            LinearLayout linearLayout = new LinearLayout(this.context);
            this.indicatorArea = linearLayout;
            linearLayout.setOrientation(0);
            this.textInputView.addView(this.indicatorArea, -1, -2);
            this.captionArea = new FrameLayout(this.context);
            this.indicatorArea.addView(this.captionArea, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.textInputView.getEditText() != null) {
                R7N8DF4OVS();
            }
        }
        if (i == 0 || i == 1) {
            this.captionArea.setVisibility(0);
            this.captionArea.addView(textView);
        } else {
            this.indicatorArea.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.indicatorArea.setVisibility(0);
        this.indicatorsAdded++;
    }

    public final int OooO() {
        TextView textView = this.helperTextView;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    public final TextView OooO00o(int i) {
        if (i == 1) {
            return this.errorView;
        }
        if (i != 2) {
            return null;
        }
        return this.helperTextView;
    }

    public final int OooO0O0() {
        return this.errorViewAccessibilityLiveRegion;
    }

    public final CharSequence OooO0OO() {
        return this.errorViewContentDescription;
    }

    public final CharSequence OooO0Oo() {
        return this.errorText;
    }

    public final ColorStateList OooO0o() {
        TextView textView = this.errorView;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    public final int OooO0o0() {
        TextView textView = this.errorView;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    public final CharSequence OooO0oO() {
        return this.helperText;
    }

    public final TextView OooO0oo() {
        return this.helperTextView;
    }

    public final void OooOO0() {
        this.errorText = null;
        cWbN6pumKk();
        if (this.captionDisplayed == 1) {
            if (!this.helperTextEnabled || TextUtils.isEmpty(this.helperText)) {
                this.captionToShow = 0;
            } else {
                this.captionToShow = 2;
            }
        }
        OooOoO(this.captionDisplayed, this.captionToShow, OooOo0o(this.errorView, ""));
    }

    public final boolean OooOO0O() {
        return this.errorEnabled;
    }

    public final boolean OooOO0o() {
        return this.helperTextEnabled;
    }

    public final void OooOOO(int i) {
        this.errorViewAccessibilityLiveRegion = i;
        TextView textView = this.errorView;
        if (textView != null) {
            int i2 = C1550OoooOo0.HISPj7KHQ7;
            textView.setAccessibilityLiveRegion(i);
        }
    }

    public final void OooOOO0(TextView textView, int i) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.indicatorArea;
        if (linearLayout != null) {
            if ((i == 0 || i == 1) && (frameLayout = this.captionArea) != null) {
                frameLayout.removeView(textView);
            } else {
                linearLayout.removeView(textView);
            }
            int i2 = this.indicatorsAdded - 1;
            this.indicatorsAdded = i2;
            LinearLayout linearLayout2 = this.indicatorArea;
            if (i2 == 0) {
                linearLayout2.setVisibility(8);
            }
        }
    }

    public final void OooOOOO(CharSequence charSequence) {
        this.errorViewContentDescription = charSequence;
        TextView textView = this.errorView;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    public final void OooOOOo(boolean z) {
        if (this.errorEnabled != z) {
            cWbN6pumKk();
            if (z) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(this.context, (AttributeSet) null);
                this.errorView = appCompatTextView;
                appCompatTextView.setId(R.id.textinput_error);
                this.errorView.setTextAlignment(5);
                Typeface typeface2 = this.typeface;
                if (typeface2 != null) {
                    this.errorView.setTypeface(typeface2);
                }
                OooOOo0(this.errorTextAppearance);
                OooOOo(this.errorViewTextColor);
                OooOOOO(this.errorViewContentDescription);
                OooOOO(this.errorViewAccessibilityLiveRegion);
                this.errorView.setVisibility(4);
                BsUTWEAMAI(this.errorView, 0);
            } else {
                OooOO0();
                OooOOO0(this.errorView, 0);
                this.errorView = null;
                this.textInputView.OooOOo();
                this.textInputView.OooOo();
            }
            this.errorEnabled = z;
        }
    }

    public final void OooOOo(ColorStateList colorStateList) {
        this.errorViewTextColor = colorStateList;
        TextView textView = this.errorView;
        if (textView != null && colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public final void OooOOo0(int i) {
        this.errorTextAppearance = i;
        TextView textView = this.errorView;
        if (textView != null) {
            this.textInputView.OooOO0o(textView, i);
        }
    }

    public final void OooOOoo(int i) {
        this.helperTextTextAppearance = i;
        TextView textView = this.helperTextView;
        if (textView != null) {
            textView.setTextAppearance(i);
        }
    }

    public final void OooOo(CharSequence charSequence) {
        cWbN6pumKk();
        this.errorText = charSequence;
        this.errorView.setText(charSequence);
        int i = this.captionDisplayed;
        if (i != 1) {
            this.captionToShow = 1;
        }
        OooOoO(i, this.captionToShow, OooOo0o(this.errorView, charSequence));
    }

    public final void OooOo0(ColorStateList colorStateList) {
        this.helperTextViewTextColor = colorStateList;
        TextView textView = this.helperTextView;
        if (textView != null && colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public final void OooOo00(boolean z) {
        if (this.helperTextEnabled != z) {
            cWbN6pumKk();
            if (z) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(this.context, (AttributeSet) null);
                this.helperTextView = appCompatTextView;
                appCompatTextView.setId(R.id.textinput_helper_text);
                this.helperTextView.setTextAlignment(5);
                Typeface typeface2 = this.typeface;
                if (typeface2 != null) {
                    this.helperTextView.setTypeface(typeface2);
                }
                this.helperTextView.setVisibility(4);
                TextView textView = this.helperTextView;
                int i = C1550OoooOo0.HISPj7KHQ7;
                textView.setAccessibilityLiveRegion(1);
                OooOOoo(this.helperTextTextAppearance);
                OooOo0(this.helperTextViewTextColor);
                BsUTWEAMAI(this.helperTextView, 1);
                this.helperTextView.setAccessibilityDelegate(new C5632OooO0oO(this));
            } else {
                cWbN6pumKk();
                int i2 = this.captionDisplayed;
                if (i2 == 2) {
                    this.captionToShow = 0;
                }
                OooOoO(i2, this.captionToShow, OooOo0o(this.helperTextView, ""));
                OooOOO0(this.helperTextView, 1);
                this.helperTextView = null;
                this.textInputView.OooOOo();
                this.textInputView.OooOo();
            }
            this.helperTextEnabled = z;
        }
    }

    public final void OooOo0O(Typeface typeface2) {
        if (typeface2 != this.typeface) {
            this.typeface = typeface2;
            TextView textView = this.errorView;
            if (textView != null) {
                textView.setTypeface(typeface2);
            }
            TextView textView2 = this.helperTextView;
            if (textView2 != null) {
                textView2.setTypeface(typeface2);
            }
        }
    }

    public final boolean OooOo0o(TextView textView, CharSequence charSequence) {
        TextInputLayout textInputLayout = this.textInputView;
        int i = C1550OoooOo0.HISPj7KHQ7;
        return textInputLayout.isLaidOut() && this.textInputView.isEnabled() && (this.captionToShow != this.captionDisplayed || textView == null || !TextUtils.equals(textView.getText(), charSequence));
    }

    public final void OooOoO(int i, int i2, boolean z) {
        TextView OooO00o;
        TextView OooO00o2;
        int i3 = i;
        int i4 = i2;
        boolean z2 = z;
        if (i3 != i4) {
            if (z2) {
                AnimatorSet animatorSet = new AnimatorSet();
                this.captionAnimator = animatorSet;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = arrayList;
                int i5 = i;
                int i6 = i2;
                SJowARcXwM(arrayList2, this.helperTextEnabled, this.helperTextView, 2, i5, i6);
                SJowARcXwM(arrayList2, this.errorEnabled, this.errorView, 1, i5, i6);
                C5505OooOOO0.o00000O(animatorSet, arrayList);
                animatorSet.addListener(new C5630OooO0o(this, i2, OooO00o(i), i, OooO00o(i4)));
                animatorSet.start();
            } else if (i3 != i4) {
                if (!(i4 == 0 || (OooO00o2 = OooO00o(i4)) == null)) {
                    OooO00o2.setVisibility(0);
                    OooO00o2.setAlpha(1.0f);
                }
                if (!(i3 == 0 || (OooO00o = OooO00o(i)) == null)) {
                    OooO00o.setVisibility(4);
                    if (i3 == 1) {
                        OooO00o.setText((CharSequence) null);
                    }
                }
                this.captionDisplayed = i4;
            }
            this.textInputView.OooOOo();
            this.textInputView.OooOo0(z2, false);
            this.textInputView.OooOo();
        }
    }

    public final void OooOoO0(CharSequence charSequence) {
        cWbN6pumKk();
        this.helperText = charSequence;
        this.helperTextView.setText(charSequence);
        int i = this.captionDisplayed;
        if (i != 2) {
            this.captionToShow = 2;
        }
        OooOoO(i, this.captionToShow, OooOo0o(this.helperTextView, charSequence));
    }

    public final boolean OyIbF7L6XB() {
        return this.captionToShow == 1 && this.errorView != null && !TextUtils.isEmpty(this.errorText);
    }

    public final void R7N8DF4OVS() {
        if (this.indicatorArea != null && this.textInputView.getEditText() != null) {
            EditText editText = this.textInputView.getEditText();
            boolean BsUTWEAMAI = C5137eyd3OXAZgV.BsUTWEAMAI(this.context);
            LinearLayout linearLayout = this.indicatorArea;
            int i = C1550OoooOo0.HISPj7KHQ7;
            int paddingStart = editText.getPaddingStart();
            if (BsUTWEAMAI) {
                paddingStart = this.context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
            }
            int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_default_padding_top);
            if (BsUTWEAMAI) {
                dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_top);
            }
            int paddingEnd = editText.getPaddingEnd();
            if (BsUTWEAMAI) {
                paddingEnd = this.context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
            }
            linearLayout.setPaddingRelative(paddingStart, dimensionPixelSize, paddingEnd, 0);
        }
    }

    public final void SJowARcXwM(ArrayList arrayList, boolean z, TextView textView, int i, int i2, int i3) {
        if (textView != null && z) {
            if (i == i3 || i == i2) {
                boolean z2 = i3 == i;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, View.ALPHA, new float[]{z2 ? 1.0f : 0.0f});
                ofFloat.setDuration((long) (z2 ? this.captionFadeInAnimationDuration : this.captionFadeOutAnimationDuration));
                ofFloat.setInterpolator(z2 ? this.captionFadeInAnimationInterpolator : this.captionFadeOutAnimationInterpolator);
                if (i == i3 && i2 != 0) {
                    ofFloat.setStartDelay((long) this.captionFadeOutAnimationDuration);
                }
                arrayList.add(ofFloat);
                if (i3 == i && i2 != 0) {
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, View.TRANSLATION_Y, new float[]{-this.captionTranslationYPx, 0.0f});
                    ofFloat2.setDuration((long) this.captionTranslationYAnimationDuration);
                    ofFloat2.setInterpolator(this.captionTranslationYAnimationInterpolator);
                    ofFloat2.setStartDelay((long) this.captionFadeOutAnimationDuration);
                    arrayList.add(ofFloat2);
                }
            }
        }
    }

    public final void cWbN6pumKk() {
        Animator animator = this.captionAnimator;
        if (animator != null) {
            animator.cancel();
        }
    }
}
