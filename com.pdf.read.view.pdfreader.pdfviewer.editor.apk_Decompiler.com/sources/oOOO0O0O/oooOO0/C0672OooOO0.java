package oOOO0O0O.OoooO0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import oOOO0O0O.o00O0O.SJowARcXwM;

/* renamed from: oOOO0O0O.OoooO0.OooOO0  reason: case insensitive filesystem */
public class C0672OooOO0 extends Button {
    private C0679OooOOo mAppCompatEmojiTextHelper;
    private final C0663OooO mBackgroundTintHelper;
    private final C0702Oooo0oo mTextHelper;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0672OooOO0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        o00000OO.HISPj7KHQ7(context);
        o00000O.HISPj7KHQ7(this, getContext());
        C0663OooO oooO = new C0663OooO(this);
        this.mBackgroundTintHelper = oooO;
        oooO.DxDJysLV5r(attributeSet, i);
        C0702Oooo0oo oooo0oo = new C0702Oooo0oo(this);
        this.mTextHelper = oooo0oo;
        oooo0oo.R7N8DF4OVS(attributeSet, i);
        oooo0oo.Wja3o2vx62();
        getEmojiTextViewHelper().eyd3OXAZgV(attributeSet, i);
    }

    private C0679OooOOo getEmojiTextViewHelper() {
        if (this.mAppCompatEmojiTextHelper == null) {
            this.mAppCompatEmojiTextHelper = new C0679OooOOo(this);
        }
        return this.mAppCompatEmojiTextHelper;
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

    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C0702Oooo0oo oooo0oo = this.mTextHelper;
        if (oooo0oo != null) {
            oooo0oo.getClass();
        }
    }

    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
    }

    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().DxDJysLV5r(z);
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

    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().BsUTWEAMAI(z);
    }

    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().HISPj7KHQ7(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z) {
        C0702Oooo0oo oooo0oo = this.mTextHelper;
        if (oooo0oo != null) {
            oooo0oo.OyIbF7L6XB(z);
        }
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

    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C0702Oooo0oo oooo0oo = this.mTextHelper;
        if (oooo0oo != null) {
            oooo0oo.SJowARcXwM(i, context);
        }
    }
}
