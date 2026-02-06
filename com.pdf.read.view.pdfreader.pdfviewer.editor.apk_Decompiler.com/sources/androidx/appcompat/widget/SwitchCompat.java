package androidx.appcompat.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.OooO.Wja3o2vx62;
import oOOO0O0O.Oooo0OO.C0615HISPj7KHQ7;
import oOOO0O0O.Oooo0oo.C0653HISPj7KHQ7;
import oOOO0O0O.OoooO0.C0679OooOOo;
import oOOO0O0O.OoooO0.C0702Oooo0oo;
import oOOO0O0O.OoooO0.C0713Ooooo00;
import oOOO0O0O.OoooO0.C0734o0000Ooo;
import oOOO0O0O.OoooO0.o00000O;
import oOOO0O0O.OoooO0.o00000O0;
import oOOO0O0O.o000Oooo.C1540Oooo0o0;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000oo0o.C1772OooO0oO;
import oOOO0O0O.o00O0O.SJowARcXwM;

public class SwitchCompat extends CompoundButton {
    private static final String ACCESSIBILITY_EVENT_CLASS_NAME = "android.widget.Switch";
    private static final int[] CHECKED_STATE_SET = {16842912};
    private static final int MONOSPACE = 3;
    private static final int SANS = 1;
    private static final int SERIF = 2;
    private static final int THUMB_ANIMATION_DURATION = 250;
    private static final Property<SwitchCompat, Float> THUMB_POS = new Wja3o2vx62("thumbPos", 7, Float.class);
    private static final int TOUCH_MODE_DOWN = 1;
    private static final int TOUCH_MODE_DRAGGING = 2;
    private static final int TOUCH_MODE_IDLE = 0;
    private C0679OooOOo mAppCompatEmojiTextHelper;
    private o00000O0 mEmojiCompatInitCallback;
    private boolean mEnforceSwitchWidth;
    private boolean mHasThumbTint = false;
    private boolean mHasThumbTintMode = false;
    private boolean mHasTrackTint = false;
    private boolean mHasTrackTintMode = false;
    private int mMinFlingVelocity;
    private Layout mOffLayout;
    private Layout mOnLayout;
    private boolean mShowText;
    private boolean mSplitTrack;
    private int mSwitchBottom;
    private int mSwitchHeight;
    private int mSwitchLeft;
    private int mSwitchMinWidth;
    private int mSwitchPadding;
    private int mSwitchRight;
    private int mSwitchTop;
    private TransformationMethod mSwitchTransformationMethod;
    private int mSwitchWidth;
    private final Rect mTempRect;
    private ColorStateList mTextColors;
    private final C0702Oooo0oo mTextHelper;
    private CharSequence mTextOff;
    private CharSequence mTextOffTransformed;
    private CharSequence mTextOn;
    private CharSequence mTextOnTransformed;
    private final TextPaint mTextPaint;
    private Drawable mThumbDrawable;
    private int mThumbTextPadding;
    private ColorStateList mThumbTintList = null;
    private PorterDuff.Mode mThumbTintMode = null;
    private int mThumbWidth;
    private int mTouchMode;
    private int mTouchSlop;
    private float mTouchX;
    private float mTouchY;
    private Drawable mTrackDrawable;
    private ColorStateList mTrackTintList = null;
    private PorterDuff.Mode mTrackTintMode = null;
    private VelocityTracker mVelocityTracker = VelocityTracker.obtain();
    public ObjectAnimator o0000OO;
    public float o0000OO0;

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.switchStyle);
        boolean z = true;
        this.mEnforceSwitchWidth = true;
        this.mTempRect = new Rect();
        o00000O.HISPj7KHQ7(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.mTextPaint = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = C0615HISPj7KHQ7.OooOOO0;
        C0734o0000Ooo OooOO0O = C0734o0000Ooo.OooOO0O(context, attributeSet, iArr, R.attr.switchStyle, 0);
        C1550OoooOo0.OooO0Oo(this, context, iArr, attributeSet, OooOO0O.OooO(), R.attr.switchStyle);
        Drawable cWbN6pumKk = OooOO0O.cWbN6pumKk(2);
        this.mThumbDrawable = cWbN6pumKk;
        if (cWbN6pumKk != null) {
            cWbN6pumKk.setCallback(this);
        }
        Drawable cWbN6pumKk2 = OooOO0O.cWbN6pumKk(11);
        this.mTrackDrawable = cWbN6pumKk2;
        if (cWbN6pumKk2 != null) {
            cWbN6pumKk2.setCallback(this);
        }
        setTextOnInternal(OooOO0O.OooO0oO(0));
        setTextOffInternal(OooOO0O.OooO0oO(1));
        this.mShowText = OooOO0O.HISPj7KHQ7(3, true);
        this.mThumbTextPadding = OooOO0O.R7N8DF4OVS(8, 0);
        this.mSwitchMinWidth = OooOO0O.R7N8DF4OVS(5, 0);
        this.mSwitchPadding = OooOO0O.R7N8DF4OVS(6, 0);
        this.mSplitTrack = OooOO0O.HISPj7KHQ7(4, false);
        ColorStateList eyd3OXAZgV = OooOO0O.eyd3OXAZgV(9);
        if (eyd3OXAZgV != null) {
            this.mThumbTintList = eyd3OXAZgV;
            this.mHasThumbTint = true;
        }
        PorterDuff.Mode eyd3OXAZgV2 = C0713Ooooo00.eyd3OXAZgV(OooOO0O.OooO0O0(10, -1), (PorterDuff.Mode) null);
        if (this.mThumbTintMode != eyd3OXAZgV2) {
            this.mThumbTintMode = eyd3OXAZgV2;
            this.mHasThumbTintMode = true;
        }
        if (this.mHasThumbTint || this.mHasThumbTintMode) {
            HISPj7KHQ7();
        }
        ColorStateList eyd3OXAZgV3 = OooOO0O.eyd3OXAZgV(12);
        if (eyd3OXAZgV3 != null) {
            this.mTrackTintList = eyd3OXAZgV3;
            this.mHasTrackTint = true;
        }
        PorterDuff.Mode eyd3OXAZgV4 = C0713Ooooo00.eyd3OXAZgV(OooOO0O.OooO0O0(13, -1), (PorterDuff.Mode) null);
        if (this.mTrackTintMode != eyd3OXAZgV4) {
            this.mTrackTintMode = eyd3OXAZgV4;
            this.mHasTrackTintMode = true;
        }
        if (this.mHasTrackTint || this.mHasTrackTintMode) {
            Wja3o2vx62();
        }
        int OooO0o0 = OooOO0O.OooO0o0(7, 0);
        if (OooO0o0 != 0) {
            C0734o0000Ooo o0000ooo = new C0734o0000Ooo(context, context.obtainStyledAttributes(OooO0o0, C0615HISPj7KHQ7.OooOOO));
            ColorStateList eyd3OXAZgV5 = o0000ooo.eyd3OXAZgV(3);
            if (eyd3OXAZgV5 != null) {
                this.mTextColors = eyd3OXAZgV5;
            } else {
                this.mTextColors = getTextColors();
            }
            int R7N8DF4OVS = o0000ooo.R7N8DF4OVS(0, 0);
            if (R7N8DF4OVS != 0) {
                float f = (float) R7N8DF4OVS;
                if (f != textPaint.getTextSize()) {
                    textPaint.setTextSize(f);
                    requestLayout();
                }
            }
            int OooO0O0 = o0000ooo.OooO0O0(1, -1);
            int OooO0O02 = o0000ooo.OooO0O0(2, -1);
            Typeface typeface = OooO0O0 != 1 ? OooO0O0 != 2 ? OooO0O0 != 3 ? null : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF;
            float f2 = 0.0f;
            if (OooO0O02 > 0) {
                Typeface defaultFromStyle = typeface == null ? Typeface.defaultFromStyle(OooO0O02) : Typeface.create(typeface, OooO0O02);
                setSwitchTypeface(defaultFromStyle);
                int i = (~(defaultFromStyle != null ? defaultFromStyle.getStyle() : 0)) & OooO0O02;
                textPaint.setFakeBoldText((i & 1) == 0 ? false : z);
                textPaint.setTextSkewX((2 & i) != 0 ? -0.25f : f2);
            } else {
                textPaint.setFakeBoldText(false);
                textPaint.setTextSkewX(0.0f);
                setSwitchTypeface(typeface);
            }
            if (o0000ooo.HISPj7KHQ7(14, false)) {
                this.mSwitchTransformationMethod = new C0653HISPj7KHQ7(getContext());
            } else {
                this.mSwitchTransformationMethod = null;
            }
            setTextOnInternal(this.mTextOn);
            setTextOffInternal(this.mTextOff);
            o0000ooo.OooOOO0();
        }
        C0702Oooo0oo oooo0oo = new C0702Oooo0oo(this);
        this.mTextHelper = oooo0oo;
        oooo0oo.R7N8DF4OVS(attributeSet, R.attr.switchStyle);
        OooOO0O.OooOOO0();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mMinFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().eyd3OXAZgV(attributeSet, R.attr.switchStyle);
        refreshDrawableState();
        setChecked(isChecked());
    }

    private C0679OooOOo getEmojiTextViewHelper() {
        if (this.mAppCompatEmojiTextHelper == null) {
            this.mAppCompatEmojiTextHelper = new C0679OooOOo(this);
        }
        return this.mAppCompatEmojiTextHelper;
    }

    private boolean getTargetCheckedState() {
        return this.o0000OO0 > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((getLayoutDirection() == 1 ? 1.0f - this.o0000OO0 : this.o0000OO0) * ((float) getThumbScrollRange())) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.mTrackDrawable;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.mTempRect;
        drawable.getPadding(rect);
        Drawable drawable2 = this.mThumbDrawable;
        Rect Wja3o2vx62 = drawable2 != null ? C0713Ooooo00.Wja3o2vx62(drawable2) : C0713Ooooo00.HISPj7KHQ7;
        return ((((this.mSwitchWidth - this.mThumbWidth) - rect.left) - rect.right) - Wja3o2vx62.left) - Wja3o2vx62.right;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.mTextOff = charSequence;
        TransformationMethod R7N8DF4OVS = getEmojiTextViewHelper().R7N8DF4OVS(this.mSwitchTransformationMethod);
        if (R7N8DF4OVS != null) {
            charSequence = R7N8DF4OVS.getTransformation(charSequence, this);
        }
        this.mTextOffTransformed = charSequence;
        this.mOffLayout = null;
        if (this.mShowText) {
            DxDJysLV5r();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.mTextOn = charSequence;
        TransformationMethod R7N8DF4OVS = getEmojiTextViewHelper().R7N8DF4OVS(this.mSwitchTransformationMethod);
        if (R7N8DF4OVS != null) {
            charSequence = R7N8DF4OVS.getTransformation(charSequence, this);
        }
        this.mTextOnTransformed = charSequence;
        this.mOnLayout = null;
        if (this.mShowText) {
            DxDJysLV5r();
        }
    }

    public final void DxDJysLV5r() {
        if (this.mEmojiCompatInitCallback == null && this.mAppCompatEmojiTextHelper.Wja3o2vx62() && C1772OooO0oO.cWbN6pumKk()) {
            C1772OooO0oO eyd3OXAZgV = C1772OooO0oO.eyd3OXAZgV();
            int BsUTWEAMAI = eyd3OXAZgV.BsUTWEAMAI();
            if (BsUTWEAMAI == 3 || BsUTWEAMAI == 0) {
                o00000O0 o00000o0 = new o00000O0(this);
                this.mEmojiCompatInitCallback = o00000o0;
                eyd3OXAZgV.OooO0Oo(o00000o0);
            }
        }
    }

    public final void HISPj7KHQ7() {
        Drawable drawable = this.mThumbDrawable;
        if (drawable == null) {
            return;
        }
        if (this.mHasThumbTint || this.mHasThumbTintMode) {
            Drawable mutate = drawable.mutate();
            this.mThumbDrawable = mutate;
            if (this.mHasThumbTint) {
                mutate.setTintList(this.mThumbTintList);
            }
            if (this.mHasThumbTintMode) {
                this.mThumbDrawable.setTintMode(this.mThumbTintMode);
            }
            if (this.mThumbDrawable.isStateful()) {
                this.mThumbDrawable.setState(getDrawableState());
            }
        }
    }

    public final void Wja3o2vx62() {
        Drawable drawable = this.mTrackDrawable;
        if (drawable == null) {
            return;
        }
        if (this.mHasTrackTint || this.mHasTrackTintMode) {
            Drawable mutate = drawable.mutate();
            this.mTrackDrawable = mutate;
            if (this.mHasTrackTint) {
                mutate.setTintList(this.mTrackTintList);
            }
            if (this.mHasTrackTintMode) {
                this.mTrackDrawable.setTintMode(this.mTrackTintMode);
            }
            if (this.mTrackDrawable.isStateful()) {
                this.mTrackDrawable.setState(getDrawableState());
            }
        }
    }

    public final void draw(Canvas canvas) {
        int i;
        int i2;
        Rect rect = this.mTempRect;
        int i3 = this.mSwitchLeft;
        int i4 = this.mSwitchTop;
        int i5 = this.mSwitchRight;
        int i6 = this.mSwitchBottom;
        int thumbOffset = getThumbOffset() + i3;
        Drawable drawable = this.mThumbDrawable;
        Rect Wja3o2vx62 = drawable != null ? C0713Ooooo00.Wja3o2vx62(drawable) : C0713Ooooo00.HISPj7KHQ7;
        Drawable drawable2 = this.mTrackDrawable;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i7 = rect.left;
            thumbOffset += i7;
            if (Wja3o2vx62 != null) {
                int i8 = Wja3o2vx62.left;
                if (i8 > i7) {
                    i3 += i8 - i7;
                }
                int i9 = Wja3o2vx62.top;
                int i10 = rect.top;
                i = i9 > i10 ? (i9 - i10) + i4 : i4;
                int i11 = Wja3o2vx62.right;
                int i12 = rect.right;
                if (i11 > i12) {
                    i5 -= i11 - i12;
                }
                int i13 = Wja3o2vx62.bottom;
                int i14 = rect.bottom;
                if (i13 > i14) {
                    i2 = i6 - (i13 - i14);
                    this.mTrackDrawable.setBounds(i3, i, i5, i2);
                }
            } else {
                i = i4;
            }
            i2 = i6;
            this.mTrackDrawable.setBounds(i3, i, i5, i2);
        }
        Drawable drawable3 = this.mThumbDrawable;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i15 = thumbOffset - rect.left;
            int i16 = thumbOffset + this.mThumbWidth + rect.right;
            this.mThumbDrawable.setBounds(i15, i4, i16, i6);
            Drawable background = getBackground();
            if (background != null) {
                background.setHotspotBounds(i15, i4, i16, i6);
            }
        }
        super.draw(canvas);
    }

    public final void drawableHotspotChanged(float f, float f2) {
        super.drawableHotspotChanged(f, f2);
        Drawable drawable = this.mThumbDrawable;
        if (drawable != null) {
            drawable.setHotspot(f, f2);
        }
        Drawable drawable2 = this.mTrackDrawable;
        if (drawable2 != null) {
            drawable2.setHotspot(f, f2);
        }
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.mThumbDrawable;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.mTrackDrawable;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    public final void eyd3OXAZgV() {
        setTextOnInternal(this.mTextOn);
        setTextOffInternal(this.mTextOff);
        requestLayout();
    }

    public int getCompoundPaddingLeft() {
        if (getLayoutDirection() != 1) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.mSwitchWidth;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.mSwitchPadding : compoundPaddingLeft;
    }

    public int getCompoundPaddingRight() {
        if (getLayoutDirection() == 1) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.mSwitchWidth;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.mSwitchPadding : compoundPaddingRight;
    }

    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return SJowARcXwM.Oooo0o0(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.mShowText;
    }

    public boolean getSplitTrack() {
        return this.mSplitTrack;
    }

    public int getSwitchMinWidth() {
        return this.mSwitchMinWidth;
    }

    public int getSwitchPadding() {
        return this.mSwitchPadding;
    }

    public CharSequence getTextOff() {
        return this.mTextOff;
    }

    public CharSequence getTextOn() {
        return this.mTextOn;
    }

    public Drawable getThumbDrawable() {
        return this.mThumbDrawable;
    }

    public final float getThumbPosition() {
        return this.o0000OO0;
    }

    public int getThumbTextPadding() {
        return this.mThumbTextPadding;
    }

    public ColorStateList getThumbTintList() {
        return this.mThumbTintList;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.mThumbTintMode;
    }

    public Drawable getTrackDrawable() {
        return this.mTrackDrawable;
    }

    public ColorStateList getTrackTintList() {
        return this.mTrackTintList;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.mTrackTintMode;
    }

    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.mThumbDrawable;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.mTrackDrawable;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.o0000OO;
        if (objectAnimator != null && objectAnimator.isStarted()) {
            this.o0000OO.end();
            this.o0000OO = null;
        }
    }

    public final int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, CHECKED_STATE_SET);
        }
        return onCreateDrawableState;
    }

    public final void onDraw(Canvas canvas) {
        int i;
        super.onDraw(canvas);
        Rect rect = this.mTempRect;
        Drawable drawable = this.mTrackDrawable;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i2 = this.mSwitchTop;
        int i3 = this.mSwitchBottom;
        int i4 = i2 + rect.top;
        int i5 = i3 - rect.bottom;
        Drawable drawable2 = this.mThumbDrawable;
        if (drawable != null) {
            if (!this.mSplitTrack || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect Wja3o2vx62 = C0713Ooooo00.Wja3o2vx62(drawable2);
                drawable2.copyBounds(rect);
                rect.left += Wja3o2vx62.left;
                rect.right -= Wja3o2vx62.right;
                int save = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(save);
            }
        }
        int save2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Layout layout = getTargetCheckedState() ? this.mOnLayout : this.mOffLayout;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.mTextColors;
            if (colorStateList != null) {
                this.mTextPaint.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.mTextPaint.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                i = bounds.left + bounds.right;
            } else {
                i = getWidth();
            }
            canvas.translate((float) ((i / 2) - (layout.getWidth() / 2)), (float) (((i4 + i5) / 2) - (layout.getHeight() / 2)));
            layout.draw(canvas);
        }
        canvas.restoreToCount(save2);
    }

    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(ACCESSIBILITY_EVENT_CLASS_NAME);
    }

    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(ACCESSIBILITY_EVENT_CLASS_NAME);
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.mTextOn : this.mTextOff;
            if (!TextUtils.isEmpty(charSequence)) {
                CharSequence text = accessibilityNodeInfo.getText();
                if (TextUtils.isEmpty(text)) {
                    accessibilityNodeInfo.setText(charSequence);
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(text);
                sb.append(' ');
                sb.append(charSequence);
                accessibilityNodeInfo.setText(sb);
            }
        }
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        super.onLayout(z, i, i2, i3, i4);
        int i10 = 0;
        if (this.mThumbDrawable != null) {
            Rect rect = this.mTempRect;
            Drawable drawable = this.mTrackDrawable;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect Wja3o2vx62 = C0713Ooooo00.Wja3o2vx62(this.mThumbDrawable);
            i5 = Math.max(0, Wja3o2vx62.left - rect.left);
            i10 = Math.max(0, Wja3o2vx62.right - rect.right);
        } else {
            i5 = 0;
        }
        if (getLayoutDirection() == 1) {
            i7 = getPaddingLeft() + i5;
            i6 = ((this.mSwitchWidth + i7) - i5) - i10;
        } else {
            i6 = (getWidth() - getPaddingRight()) - i10;
            i7 = (i6 - this.mSwitchWidth) + i5 + i10;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int paddingTop = getPaddingTop();
            int i11 = this.mSwitchHeight;
            int height = (((getHeight() + paddingTop) - getPaddingBottom()) / 2) - (i11 / 2);
            int i12 = height;
            i8 = i11 + height;
            i9 = i12;
        } else if (gravity != 80) {
            i9 = getPaddingTop();
            i8 = this.mSwitchHeight + i9;
        } else {
            i8 = getHeight() - getPaddingBottom();
            i9 = i8 - this.mSwitchHeight;
        }
        this.mSwitchLeft = i7;
        this.mSwitchTop = i9;
        this.mSwitchBottom = i8;
        this.mSwitchRight = i6;
    }

    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5 = 0;
        if (this.mShowText) {
            if (this.mOnLayout == null) {
                CharSequence charSequence = this.mTextOnTransformed;
                TextPaint textPaint = this.mTextPaint;
                this.mOnLayout = new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil((double) Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
            if (this.mOffLayout == null) {
                CharSequence charSequence2 = this.mTextOffTransformed;
                TextPaint textPaint2 = this.mTextPaint;
                this.mOffLayout = new StaticLayout(charSequence2, textPaint2, charSequence2 != null ? (int) Math.ceil((double) Layout.getDesiredWidth(charSequence2, textPaint2)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
        }
        Rect rect = this.mTempRect;
        Drawable drawable = this.mThumbDrawable;
        if (drawable != null) {
            drawable.getPadding(rect);
            i4 = (this.mThumbDrawable.getIntrinsicWidth() - rect.left) - rect.right;
            i3 = this.mThumbDrawable.getIntrinsicHeight();
        } else {
            i4 = 0;
            i3 = 0;
        }
        this.mThumbWidth = Math.max(this.mShowText ? (this.mThumbTextPadding * 2) + Math.max(this.mOnLayout.getWidth(), this.mOffLayout.getWidth()) : 0, i4);
        Drawable drawable2 = this.mTrackDrawable;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            i5 = this.mTrackDrawable.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int i6 = rect.left;
        int i7 = rect.right;
        Drawable drawable3 = this.mThumbDrawable;
        if (drawable3 != null) {
            Rect Wja3o2vx62 = C0713Ooooo00.Wja3o2vx62(drawable3);
            i6 = Math.max(i6, Wja3o2vx62.left);
            i7 = Math.max(i7, Wja3o2vx62.right);
        }
        int max = this.mEnforceSwitchWidth ? Math.max(this.mSwitchMinWidth, (this.mThumbWidth * 2) + i6 + i7) : this.mSwitchMinWidth;
        int max2 = Math.max(i5, i3);
        this.mSwitchWidth = max;
        this.mSwitchHeight = max2;
        super.onMeasure(i, i2);
        if (getMeasuredHeight() < max2) {
            setMeasuredDimension(getMeasuredWidthAndState(), max2);
        }
    }

    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.mTextOn : this.mTextOff;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0013, code lost:
        if (r0 != 3) goto L_0x014d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            r9 = this;
            android.view.VelocityTracker r0 = r9.mVelocityTracker
            r0.addMovement(r10)
            int r0 = r10.getActionMasked()
            r1 = 1
            if (r0 == 0) goto L_0x00fd
            r2 = 3
            r3 = 0
            r4 = 2
            if (r0 == r1) goto L_0x008f
            if (r0 == r4) goto L_0x0017
            if (r0 == r2) goto L_0x008f
            goto L_0x014d
        L_0x0017:
            int r0 = r9.mTouchMode
            if (r0 == r1) goto L_0x005b
            if (r0 == r4) goto L_0x001f
            goto L_0x014d
        L_0x001f:
            float r10 = r10.getX()
            int r0 = r9.getThumbScrollRange()
            float r2 = r9.mTouchX
            float r2 = r10 - r2
            r4 = 1065353216(0x3f800000, float:1.0)
            if (r0 == 0) goto L_0x0032
            float r0 = (float) r0
            float r2 = r2 / r0
            goto L_0x003b
        L_0x0032:
            int r0 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r0 <= 0) goto L_0x0038
            r2 = r4
            goto L_0x003b
        L_0x0038:
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2 = r0
        L_0x003b:
            int r0 = r9.getLayoutDirection()
            if (r0 != r1) goto L_0x0042
            float r2 = -r2
        L_0x0042:
            float r0 = r9.o0000OO0
            float r2 = r2 + r0
            int r5 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r5 >= 0) goto L_0x004a
            goto L_0x0051
        L_0x004a:
            int r3 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r3 <= 0) goto L_0x0050
            r3 = r4
            goto L_0x0051
        L_0x0050:
            r3 = r2
        L_0x0051:
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 == 0) goto L_0x005a
            r9.mTouchX = r10
            r9.setThumbPosition(r3)
        L_0x005a:
            return r1
        L_0x005b:
            float r0 = r10.getX()
            float r2 = r10.getY()
            float r3 = r9.mTouchX
            float r3 = r0 - r3
            float r3 = java.lang.Math.abs(r3)
            int r5 = r9.mTouchSlop
            float r5 = (float) r5
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 > 0) goto L_0x0081
            float r3 = r9.mTouchY
            float r3 = r2 - r3
            float r3 = java.lang.Math.abs(r3)
            int r5 = r9.mTouchSlop
            float r5 = (float) r5
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L_0x014d
        L_0x0081:
            r9.mTouchMode = r4
            android.view.ViewParent r10 = r9.getParent()
            r10.requestDisallowInterceptTouchEvent(r1)
            r9.mTouchX = r0
            r9.mTouchY = r2
            return r1
        L_0x008f:
            int r0 = r9.mTouchMode
            r5 = 0
            if (r0 != r4) goto L_0x00f5
            r9.mTouchMode = r5
            int r0 = r10.getAction()
            if (r0 != r1) goto L_0x00a4
            boolean r0 = r9.isEnabled()
            if (r0 == 0) goto L_0x00a4
            r0 = r1
            goto L_0x00a5
        L_0x00a4:
            r0 = r5
        L_0x00a5:
            boolean r4 = r9.isChecked()
            if (r0 == 0) goto L_0x00db
            android.view.VelocityTracker r0 = r9.mVelocityTracker
            r6 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r6)
            android.view.VelocityTracker r0 = r9.mVelocityTracker
            float r0 = r0.getXVelocity()
            float r6 = java.lang.Math.abs(r0)
            int r7 = r9.mMinFlingVelocity
            float r7 = (float) r7
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 <= 0) goto L_0x00d6
            int r6 = r9.getLayoutDirection()
            if (r6 != r1) goto L_0x00d1
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L_0x00cf
        L_0x00cd:
            r0 = r1
            goto L_0x00dc
        L_0x00cf:
            r0 = r5
            goto L_0x00dc
        L_0x00d1:
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L_0x00cf
            goto L_0x00cd
        L_0x00d6:
            boolean r0 = r9.getTargetCheckedState()
            goto L_0x00dc
        L_0x00db:
            r0 = r4
        L_0x00dc:
            if (r0 == r4) goto L_0x00e1
            r9.playSoundEffect(r5)
        L_0x00e1:
            r9.setChecked(r0)
            android.view.MotionEvent r0 = android.view.MotionEvent.obtain(r10)
            r0.setAction(r2)
            super.onTouchEvent(r0)
            r0.recycle()
            super.onTouchEvent(r10)
            return r1
        L_0x00f5:
            r9.mTouchMode = r5
            android.view.VelocityTracker r0 = r9.mVelocityTracker
            r0.clear()
            goto L_0x014d
        L_0x00fd:
            float r0 = r10.getX()
            float r2 = r10.getY()
            boolean r3 = r9.isEnabled()
            if (r3 == 0) goto L_0x014d
            android.graphics.drawable.Drawable r3 = r9.mThumbDrawable
            if (r3 != 0) goto L_0x0110
            goto L_0x014d
        L_0x0110:
            int r3 = r9.getThumbOffset()
            android.graphics.drawable.Drawable r4 = r9.mThumbDrawable
            android.graphics.Rect r5 = r9.mTempRect
            r4.getPadding(r5)
            int r4 = r9.mSwitchTop
            int r5 = r9.mTouchSlop
            int r4 = r4 - r5
            int r6 = r9.mSwitchLeft
            int r6 = r6 + r3
            int r6 = r6 - r5
            int r3 = r9.mThumbWidth
            int r3 = r3 + r6
            android.graphics.Rect r7 = r9.mTempRect
            int r8 = r7.left
            int r3 = r3 + r8
            int r7 = r7.right
            int r3 = r3 + r7
            int r3 = r3 + r5
            int r7 = r9.mSwitchBottom
            int r7 = r7 + r5
            float r5 = (float) r6
            int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r5 <= 0) goto L_0x014d
            float r3 = (float) r3
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 >= 0) goto L_0x014d
            float r3 = (float) r4
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 <= 0) goto L_0x014d
            float r3 = (float) r7
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 >= 0) goto L_0x014d
            r9.mTouchMode = r1
            r9.mTouchX = r0
            r9.mTouchY = r2
        L_0x014d:
            boolean r10 = super.onTouchEvent(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SwitchCompat.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().DxDJysLV5r(z);
    }

    public void setChecked(boolean z) {
        super.setChecked(z);
        boolean isChecked = isChecked();
        Class<CharSequence> cls = CharSequence.class;
        if (isChecked) {
            if (Build.VERSION.SDK_INT >= 30) {
                Object obj = this.mTextOn;
                if (obj == null) {
                    obj = getResources().getString(R.string.abc_capital_on);
                }
                Object obj2 = obj;
                int i = C1550OoooOo0.HISPj7KHQ7;
                new C1540Oooo0o0(R.id.tag_state_description, cls, 64, 30, 2).DxDJysLV5r(this, obj2);
            }
        } else if (Build.VERSION.SDK_INT >= 30) {
            Object obj3 = this.mTextOff;
            if (obj3 == null) {
                obj3 = getResources().getString(R.string.abc_capital_off);
            }
            Object obj4 = obj3;
            int i2 = C1550OoooOo0.HISPj7KHQ7;
            new C1540Oooo0o0(R.id.tag_state_description, cls, 64, 30, 2).DxDJysLV5r(this, obj4);
        }
        float f = 0.0f;
        if (getWindowToken() == null || !isLaidOut()) {
            ObjectAnimator objectAnimator = this.o0000OO;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            if (isChecked) {
                f = 1.0f;
            }
            setThumbPosition(f);
            return;
        }
        if (isChecked) {
            f = 1.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, THUMB_POS, new float[]{f});
        this.o0000OO = ofFloat;
        ofFloat.setDuration(250);
        this.o0000OO.setAutoCancel(true);
        this.o0000OO.start();
    }

    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().BsUTWEAMAI(z);
        setTextOnInternal(this.mTextOn);
        setTextOffInternal(this.mTextOff);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z) {
        this.mEnforceSwitchWidth = z;
        invalidate();
    }

    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().HISPj7KHQ7(inputFilterArr));
    }

    public void setShowText(boolean z) {
        if (this.mShowText != z) {
            this.mShowText = z;
            requestLayout();
            if (z) {
                DxDJysLV5r();
            }
        }
    }

    public void setSplitTrack(boolean z) {
        this.mSplitTrack = z;
        invalidate();
    }

    public void setSwitchMinWidth(int i) {
        this.mSwitchMinWidth = i;
        requestLayout();
    }

    public void setSwitchPadding(int i) {
        this.mSwitchPadding = i;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        if ((this.mTextPaint.getTypeface() != null && !this.mTextPaint.getTypeface().equals(typeface)) || (this.mTextPaint.getTypeface() == null && typeface != null)) {
            this.mTextPaint.setTypeface(typeface);
            requestLayout();
            invalidate();
        }
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (!isChecked() && Build.VERSION.SDK_INT >= 30) {
            Object obj = this.mTextOff;
            if (obj == null) {
                obj = getResources().getString(R.string.abc_capital_off);
            }
            int i = C1550OoooOo0.HISPj7KHQ7;
            new C1540Oooo0o0(R.id.tag_state_description, CharSequence.class, 64, 30, 2).DxDJysLV5r(this, obj);
        }
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked() && Build.VERSION.SDK_INT >= 30) {
            Object obj = this.mTextOn;
            if (obj == null) {
                obj = getResources().getString(R.string.abc_capital_on);
            }
            int i = C1550OoooOo0.HISPj7KHQ7;
            new C1540Oooo0o0(R.id.tag_state_description, CharSequence.class, 64, 30, 2).DxDJysLV5r(this, obj);
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.mThumbDrawable;
        if (drawable2 != null) {
            drawable2.setCallback((Drawable.Callback) null);
        }
        this.mThumbDrawable = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f) {
        this.o0000OO0 = f;
        invalidate();
    }

    public void setThumbResource(int i) {
        setThumbDrawable(oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(getContext(), i));
    }

    public void setThumbTextPadding(int i) {
        this.mThumbTextPadding = i;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.mThumbTintList = colorStateList;
        this.mHasThumbTint = true;
        HISPj7KHQ7();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.mThumbTintMode = mode;
        this.mHasThumbTintMode = true;
        HISPj7KHQ7();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.mTrackDrawable;
        if (drawable2 != null) {
            drawable2.setCallback((Drawable.Callback) null);
        }
        this.mTrackDrawable = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i) {
        setTrackDrawable(oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(getContext(), i));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.mTrackTintList = colorStateList;
        this.mHasTrackTint = true;
        Wja3o2vx62();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.mTrackTintMode = mode;
        this.mHasTrackTintMode = true;
        Wja3o2vx62();
    }

    public final void toggle() {
        setChecked(!isChecked());
    }

    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.mThumbDrawable || drawable == this.mTrackDrawable;
    }
}
