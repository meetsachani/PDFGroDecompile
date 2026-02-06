package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import com.moloco.sdk.acm.eventprocessing.Wja3o2vx62;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import oOOO0O0O.Oooo000.HISPj7KHQ7;
import oOOO0O0O.OoooO0.C0663OooO;
import oOOO0O0O.OoooO0.C0679OooOOo;
import oOOO0O0O.OoooO0.C0694Oooo;
import oOOO0O0O.OoooO0.C0702Oooo0oo;
import oOOO0O0O.OoooO0.C0705OoooO00;
import oOOO0O0O.OoooO0.Oooo0;
import oOOO0O0O.OoooO0.o00000O;
import oOOO0O0O.OoooO0.o00000OO;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o000Ooo0.C1494BsUTWEAMAI;
import oOOO0O0O.o000Ooo0.C1495DxDJysLV5r;
import oOOO0O0O.o000o00.C1576HISPj7KHQ7;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class AppCompatTextView extends TextView {
    private final C0663OooO mBackgroundTintHelper;
    private C0679OooOOo mEmojiTextViewHelper;
    private boolean mIsSetTypefaceProcessing;
    private Future<C1494BsUTWEAMAI> mPrecomputedTextFuture;
    private C0694Oooo mSuperCaller;
    private final Oooo0 mTextClassifierHelper;
    private final C0702Oooo0oo mTextHelper;

    public AppCompatTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842884);
    }

    private C0679OooOOo getEmojiTextViewHelper() {
        if (this.mEmojiTextViewHelper == null) {
            this.mEmojiTextViewHelper = new C0679OooOOo(this);
        }
        return this.mEmojiTextViewHelper;
    }

    public final void SJowARcXwM() {
        Future<C1494BsUTWEAMAI> future = this.mPrecomputedTextFuture;
        if (future != null) {
            try {
                this.mPrecomputedTextFuture = null;
                C2371HISPj7KHQ7.OooOo00(future.get());
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                new C1495DxDJysLV5r(getTextMetricsParams());
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0663OooO oooO = this.mBackgroundTintHelper;
        if (oooO != null) {
            oooO.HISPj7KHQ7();
        }
        C0702Oooo0oo oooo0oo = this.mTextHelper;
        if (oooo0oo != null) {
            oooo0oo.Wja3o2vx62();
        }
    }

    public int getAutoSizeMaxTextSize() {
        return super.getAutoSizeMaxTextSize();
    }

    public int getAutoSizeMinTextSize() {
        return super.getAutoSizeMinTextSize();
    }

    public int getAutoSizeStepGranularity() {
        return super.getAutoSizeStepGranularity();
    }

    public int[] getAutoSizeTextAvailableSizes() {
        return super.getAutoSizeTextAvailableSizes();
    }

    public int getAutoSizeTextType() {
        return super.getAutoSizeTextType() == 1 ? 1 : 0;
    }

    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return SJowARcXwM.Oooo0o0(super.getCustomSelectionActionModeCallback());
    }

    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public C0694Oooo getSuperCaller() {
        if (this.mSuperCaller == null) {
            if (Build.VERSION.SDK_INT >= 34) {
                this.mSuperCaller = new C0705OoooO00(this);
            } else {
                this.mSuperCaller = new Wja3o2vx62(this);
            }
        }
        return this.mSuperCaller;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0663OooO oooO = this.mBackgroundTintHelper;
        if (oooO != null) {
            return oooO.Wja3o2vx62();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0663OooO oooO = this.mBackgroundTintHelper;
        if (oooO != null) {
            return oooO.eyd3OXAZgV();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.mTextHelper.DxDJysLV5r();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.mTextHelper.BsUTWEAMAI();
    }

    public CharSequence getText() {
        SJowARcXwM();
        return super.getText();
    }

    public TextClassifier getTextClassifier() {
        return super.getTextClassifier();
    }

    public C1495DxDJysLV5r getTextMetricsParamsCompat() {
        return new C1495DxDJysLV5r(getTextMetricsParams());
    }

    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.mTextHelper.getClass();
        if (Build.VERSION.SDK_INT < 30 && onCreateInputConnection != null) {
            C1576HISPj7KHQ7.HISPj7KHQ7(editorInfo, getText());
        }
        DxDJysLV5r.OooOOo0(onCreateInputConnection, editorInfo, this);
        return onCreateInputConnection;
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 && i < 33 && onCheckIsTextEditor()) {
            ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
        }
    }

    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C0702Oooo0oo oooo0oo = this.mTextHelper;
        if (oooo0oo != null) {
            oooo0oo.getClass();
        }
    }

    public void onMeasure(int i, int i2) {
        SJowARcXwM();
        super.onMeasure(i, i2);
    }

    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
    }

    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().DxDJysLV5r(z);
    }

    public final void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
    }

    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
    }

    public void setAutoSizeTextTypeWithDefaults(int i) {
        super.setAutoSizeTextTypeWithDefaults(i);
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0663OooO oooO = this.mBackgroundTintHelper;
        if (oooO != null) {
            oooO.BsUTWEAMAI();
        }
    }

    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0663OooO oooO = this.mBackgroundTintHelper;
        if (oooO != null) {
            oooO.R7N8DF4OVS(i);
        }
    }

    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0702Oooo0oo oooo0oo = this.mTextHelper;
        if (oooo0oo != null) {
            oooo0oo.Wja3o2vx62();
        }
    }

    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0702Oooo0oo oooo0oo = this.mTextHelper;
        if (oooo0oo != null) {
            oooo0oo.Wja3o2vx62();
        }
    }

    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C0702Oooo0oo oooo0oo = this.mTextHelper;
        if (oooo0oo != null) {
            oooo0oo.Wja3o2vx62();
        }
    }

    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C0702Oooo0oo oooo0oo = this.mTextHelper;
        if (oooo0oo != null) {
            oooo0oo.Wja3o2vx62();
        }
    }

    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().BsUTWEAMAI(z);
    }

    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().HISPj7KHQ7(inputFilterArr));
    }

    public void setFirstBaselineToTopHeight(int i) {
        getSuperCaller().OooO00o(i);
    }

    public void setLastBaselineToBottomHeight(int i) {
        getSuperCaller().eyd3OXAZgV(i);
    }

    public void setLineHeight(int i) {
        SJowARcXwM.OooOoOO(this, i);
    }

    public void setPrecomputedText(C1494BsUTWEAMAI bsUTWEAMAI) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        new C1495DxDJysLV5r(getTextMetricsParams());
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0663OooO oooO = this.mBackgroundTintHelper;
        if (oooO != null) {
            oooO.SJowARcXwM(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0663OooO oooO = this.mBackgroundTintHelper;
        if (oooO != null) {
            oooO.OyIbF7L6XB(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.mTextHelper.OooO00o(colorStateList);
        this.mTextHelper.Wja3o2vx62();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.mTextHelper.OooO0O0(mode);
        this.mTextHelper.Wja3o2vx62();
    }

    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C0702Oooo0oo oooo0oo = this.mTextHelper;
        if (oooo0oo != null) {
            oooo0oo.SJowARcXwM(i, context);
        }
    }

    public void setTextClassifier(TextClassifier textClassifier) {
        super.setTextClassifier(textClassifier);
    }

    public void setTextFuture(Future<C1494BsUTWEAMAI> future) {
        this.mPrecomputedTextFuture = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(C1495DxDJysLV5r dxDJysLV5r) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic eyd3OXAZgV = dxDJysLV5r.eyd3OXAZgV();
        TextDirectionHeuristic textDirectionHeuristic2 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i = 1;
        if (!(eyd3OXAZgV == textDirectionHeuristic2 || eyd3OXAZgV == (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR))) {
            if (eyd3OXAZgV == TextDirectionHeuristics.ANYRTL_LTR) {
                i = 2;
            } else if (eyd3OXAZgV == TextDirectionHeuristics.LTR) {
                i = 3;
            } else if (eyd3OXAZgV == TextDirectionHeuristics.RTL) {
                i = 4;
            } else if (eyd3OXAZgV == TextDirectionHeuristics.LOCALE) {
                i = 5;
            } else if (eyd3OXAZgV == textDirectionHeuristic) {
                i = 6;
            } else if (eyd3OXAZgV == textDirectionHeuristic2) {
                i = 7;
            }
        }
        setTextDirection(i);
        getPaint().set(dxDJysLV5r.DxDJysLV5r());
        setBreakStrategy(dxDJysLV5r.HISPj7KHQ7());
        setHyphenationFrequency(dxDJysLV5r.Wja3o2vx62());
    }

    public final void setTypeface(Typeface typeface, int i) {
        Typeface typeface2;
        if (!this.mIsSetTypefaceProcessing) {
            if (typeface == null || i <= 0) {
                typeface2 = null;
            } else {
                Context context = getContext();
                int i2 = oOOO0O0O.o000Oo00.SJowARcXwM.HISPj7KHQ7;
                if (context != null) {
                    typeface2 = Typeface.create(typeface, i);
                } else {
                    throw new IllegalArgumentException("Context cannot be null");
                }
            }
            this.mIsSetTypefaceProcessing = true;
            if (typeface2 != null) {
                typeface = typeface2;
            }
            try {
                super.setTypeface(typeface, i);
            } finally {
                this.mIsSetTypefaceProcessing = false;
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AppCompatTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        o00000OO.HISPj7KHQ7(context);
        this.mIsSetTypefaceProcessing = false;
        this.mSuperCaller = null;
        o00000O.HISPj7KHQ7(this, getContext());
        C0663OooO oooO = new C0663OooO(this);
        this.mBackgroundTintHelper = oooO;
        oooO.DxDJysLV5r(attributeSet, i);
        C0702Oooo0oo oooo0oo = new C0702Oooo0oo(this);
        this.mTextHelper = oooo0oo;
        oooo0oo.R7N8DF4OVS(attributeSet, i);
        oooo0oo.Wja3o2vx62();
        this.mTextClassifierHelper = new Oooo0(this);
        getEmojiTextViewHelper().eyd3OXAZgV(attributeSet, i);
    }

    public final void setLineHeight(int i, float f) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            getSuperCaller().cWbN6pumKk(i, f);
        } else if (i2 >= 34) {
            HISPj7KHQ7.OyIbF7L6XB(this, i, f);
        } else {
            SJowARcXwM.OooOoOO(this, Math.round(TypedValue.applyDimension(i, f, getResources().getDisplayMetrics())));
        }
    }

    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        Drawable drawable = null;
        Drawable OooOoo0 = i != 0 ? oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(context, i) : null;
        Drawable OooOoo02 = i2 != 0 ? oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(context, i2) : null;
        Drawable OooOoo03 = i3 != 0 ? oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(context, i3) : null;
        if (i4 != 0) {
            drawable = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(context, i4);
        }
        setCompoundDrawablesRelativeWithIntrinsicBounds(OooOoo0, OooOoo02, OooOoo03, drawable);
        C0702Oooo0oo oooo0oo = this.mTextHelper;
        if (oooo0oo != null) {
            oooo0oo.Wja3o2vx62();
        }
    }

    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        Drawable drawable = null;
        Drawable OooOoo0 = i != 0 ? oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(context, i) : null;
        Drawable OooOoo02 = i2 != 0 ? oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(context, i2) : null;
        Drawable OooOoo03 = i3 != 0 ? oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(context, i3) : null;
        if (i4 != 0) {
            drawable = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(context, i4);
        }
        setCompoundDrawablesWithIntrinsicBounds(OooOoo0, OooOoo02, OooOoo03, drawable);
        C0702Oooo0oo oooo0oo = this.mTextHelper;
        if (oooo0oo != null) {
            oooo0oo.Wja3o2vx62();
        }
    }
}
