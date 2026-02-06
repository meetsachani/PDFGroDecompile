package com.google.android.material.chip;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatCheckBox;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.C1565Wja3o2vx62;
import oOOO0O0O.o0OoO0.BsUTWEAMAI;
import oOOO0O0O.o0OoOO0o.C5033BsUTWEAMAI;
import oOOO0O0O.o0OoOO0o.C5034DxDJysLV5r;
import oOOO0O0O.o0OoOO0o.C5036R7N8DF4OVS;
import oOOO0O0O.o0OoOO0o.C5037Wja3o2vx62;
import oOOO0O0O.o0OoOo00.C5126eyd3OXAZgV;
import oOOO0O0O.o0OoOoO0.C5133R7N8DF4OVS;
import oOOO0O0O.o0OoOoO0.C5134SJowARcXwM;
import oOOO0O0O.o0OoOoo0.C5141eyd3OXAZgV;
import oOOO0O0O.o0OoOooO.C5148OooO0OO;
import oOOO0O0O.o0OoOooO.C5159OooOOOO;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

public class Chip extends AppCompatCheckBox implements C5033BsUTWEAMAI, C5159OooOOOO, Checkable {
    private static final String BUTTON_ACCESSIBILITY_CLASS_NAME = "android.widget.Button";
    private static final int[] CHECKABLE_STATE_SET = {16842911};
    private static final int CHIP_BODY_VIRTUAL_ID = 0;
    private static final int CLOSE_ICON_VIRTUAL_ID = 1;
    private static final int DEF_STYLE_RES = 2132018446;
    /* access modifiers changed from: private */
    public static final Rect EMPTY_BOUNDS = new Rect();
    private static final String GENERIC_VIEW_ACCESSIBILITY_CLASS_NAME = "android.view.View";
    private static final int MIN_TOUCH_TARGET_DP = 48;
    private static final String NAMESPACE_ANDROID = "http://schemas.android.com/apk/res/android";
    private static final String RADIO_BUTTON_ACCESSIBILITY_CLASS_NAME = "android.widget.RadioButton";
    private static final int[] SELECTED_STATE = {16842913};
    private static final String TAG = "Chip";
    public static final /* synthetic */ int o0000OO0 = 0;
    @Nullable
    private CharSequence accessibilityClassName;
    /* access modifiers changed from: private */
    @Nullable
    public C5036R7N8DF4OVS chipDrawable;
    /* access modifiers changed from: private */
    public boolean closeIconFocused;
    private boolean closeIconHovered;
    private boolean closeIconPressed;
    private boolean deferredCheckedValue;
    private boolean ensureMinTouchTargetSize;
    private final C5134SJowARcXwM fontCallback = new C5037Wja3o2vx62(this, 0);
    @Nullable
    private InsetDrawable insetBackgroundDrawable;
    private int lastLayoutDirection;
    private int minTouchTargetSize;
    @Nullable
    private CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
    @Nullable
    private C5126eyd3OXAZgV onCheckedChangeListenerInternal;
    /* access modifiers changed from: private */
    @Nullable
    public View.OnClickListener onCloseIconClickListener;
    private final Rect rect = new Rect();
    private final RectF rectF = new RectF();
    @Nullable
    private RippleDrawable ripple;
    @NonNull
    private final C5034DxDJysLV5r touchHelper;
    private boolean touchHelperEnabled;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public Chip(android.content.Context r14, android.util.AttributeSet r15) {
        /*
            r13 = this;
            int r6 = DEF_STYLE_RES
            r7 = 2130968843(0x7f04010b, float:1.7546351E38)
            android.content.Context r14 = oOOO0O0O.o0Ooo00o.C5324HISPj7KHQ7.HISPj7KHQ7(r14, r15, r7, r6)
            r13.<init>(r14, r15, r7)
            android.graphics.Rect r14 = new android.graphics.Rect
            r14.<init>()
            r13.rect = r14
            android.graphics.RectF r14 = new android.graphics.RectF
            r14.<init>()
            r13.rectF = r14
            oOOO0O0O.o0OoOO0o.Wja3o2vx62 r14 = new oOOO0O0O.o0OoOO0o.Wja3o2vx62
            r0 = 0
            r14.<init>(r13, r0)
            r13.fontCallback = r14
            android.content.Context r14 = r13.getContext()
            r8 = 8388627(0x800013, float:1.175497E-38)
            r9 = 1
            if (r15 != 0) goto L_0x002d
            goto L_0x008d
        L_0x002d:
            java.lang.String r0 = "http://schemas.android.com/apk/res/android"
            java.lang.String r1 = "background"
            java.lang.String r1 = r15.getAttributeValue(r0, r1)
            java.lang.String r2 = "Chip"
            if (r1 == 0) goto L_0x003e
            java.lang.String r1 = "Do not set the background; Chip manages its own background drawable."
            android.util.Log.w(r2, r1)
        L_0x003e:
            java.lang.String r1 = "drawableLeft"
            java.lang.String r1 = r15.getAttributeValue(r0, r1)
            if (r1 != 0) goto L_0x015f
            java.lang.String r1 = "drawableStart"
            java.lang.String r1 = r15.getAttributeValue(r0, r1)
            if (r1 != 0) goto L_0x0157
            java.lang.String r1 = "drawableEnd"
            java.lang.String r1 = r15.getAttributeValue(r0, r1)
            java.lang.String r3 = "Please set end drawable using R.attr#closeIcon."
            if (r1 != 0) goto L_0x0151
            java.lang.String r1 = "drawableRight"
            java.lang.String r1 = r15.getAttributeValue(r0, r1)
            if (r1 != 0) goto L_0x014b
            java.lang.String r1 = "singleLine"
            boolean r1 = r15.getAttributeBooleanValue(r0, r1, r9)
            if (r1 == 0) goto L_0x0143
            java.lang.String r1 = "lines"
            int r1 = r15.getAttributeIntValue(r0, r1, r9)
            if (r1 != r9) goto L_0x0143
            java.lang.String r1 = "minLines"
            int r1 = r15.getAttributeIntValue(r0, r1, r9)
            if (r1 != r9) goto L_0x0143
            java.lang.String r1 = "maxLines"
            int r1 = r15.getAttributeIntValue(r0, r1, r9)
            if (r1 != r9) goto L_0x0143
            java.lang.String r1 = "gravity"
            int r0 = r15.getAttributeIntValue(r0, r1, r8)
            if (r0 == r8) goto L_0x008d
            java.lang.String r0 = "Chip text must be vertically center and start aligned"
            android.util.Log.w(r2, r0)
        L_0x008d:
            oOOO0O0O.o0OoOO0o.R7N8DF4OVS r10 = oOOO0O0O.o0OoOO0o.C5036R7N8DF4OVS.Oooo0o0(r14, r15, r6)
            int[] r11 = oOOO0O0O.o0OoO000.C5011HISPj7KHQ7.R7N8DF4OVS
            r12 = 0
            int[] r5 = new int[r12]
            r0 = r14
            r1 = r15
            r2 = r11
            r3 = r7
            r4 = r6
            android.content.res.TypedArray r0 = oOOO0O0O.o0OoOo00.C5117OooOOOo.R7N8DF4OVS(r0, r1, r2, r3, r4, r5)
            r1 = 32
            boolean r1 = r0.getBoolean(r1, r12)
            r13.ensureMinTouchTargetSize = r1
            android.content.Context r1 = r13.getContext()
            r2 = 48
            float r1 = oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooO0oo(r2, r1)
            double r1 = (double) r1
            double r1 = java.lang.Math.ceil(r1)
            float r1 = (float) r1
            r2 = 20
            float r1 = r0.getDimension(r2, r1)
            double r1 = (double) r1
            double r1 = java.lang.Math.ceil(r1)
            int r1 = (int) r1
            r13.minTouchTargetSize = r1
            r0.recycle()
            r13.setChipDrawable(r10)
            float r0 = oOOO0O0O.o000Oooo.C1545OoooO00.BsUTWEAMAI(r13)
            r10.OooOo00(r0)
            int[] r5 = new int[r12]
            oOOO0O0O.o0OoOo00.C5117OooOOOo.Wja3o2vx62(r14, r15, r7, r6)
            r0 = r14
            r1 = r15
            r2 = r11
            r3 = r7
            r4 = r6
            oOOO0O0O.o0OoOo00.C5117OooOOOo.DxDJysLV5r(r0, r1, r2, r3, r4, r5)
            android.content.res.TypedArray r14 = r14.obtainStyledAttributes(r15, r11, r7, r6)
            r15 = 37
            boolean r15 = r14.hasValue(r15)
            r14.recycle()
            oOOO0O0O.o0OoOO0o.DxDJysLV5r r14 = new oOOO0O0O.o0OoOO0o.DxDJysLV5r
            r14.<init>(r13, r13)
            r13.touchHelper = r14
            r13.OooO0o0()
            if (r15 != 0) goto L_0x0101
            oOOO0O0O.o0OoOO0o.eyd3OXAZgV r14 = new oOOO0O0O.o0OoOO0o.eyd3OXAZgV
            r15 = 0
            r14.<init>(r13, r15)
            r13.setOutlineProvider(r14)
        L_0x0101:
            boolean r14 = r13.deferredCheckedValue
            r13.setChecked(r14)
            java.lang.CharSequence r14 = r10.o0OoOo0()
            r13.setText(r14)
            android.text.TextUtils$TruncateAt r14 = r10.OooooOO()
            r13.setEllipsize(r14)
            r13.OooO0oo()
            oOOO0O0O.o0OoOO0o.R7N8DF4OVS r14 = r13.chipDrawable
            boolean r14 = r14.o000Oo00()
            if (r14 != 0) goto L_0x0125
            r13.setLines(r9)
            r13.setHorizontallyScrolling(r9)
        L_0x0125:
            r13.setGravity(r8)
            r13.OooO0oO()
            boolean r14 = r13.ensureMinTouchTargetSize
            if (r14 == 0) goto L_0x0134
            int r14 = r13.minTouchTargetSize
            r13.setMinHeight(r14)
        L_0x0134:
            int r14 = r13.getLayoutDirection()
            r13.lastLayoutDirection = r14
            oOOO0O0O.o0OoOO0o.HISPj7KHQ7 r14 = new oOOO0O0O.o0OoOO0o.HISPj7KHQ7
            r14.<init>(r13)
            super.setOnCheckedChangeListener(r14)
            return
        L_0x0143:
            java.lang.UnsupportedOperationException r14 = new java.lang.UnsupportedOperationException
            java.lang.String r15 = "Chip does not support multi-line text"
            r14.<init>(r15)
            throw r14
        L_0x014b:
            java.lang.UnsupportedOperationException r14 = new java.lang.UnsupportedOperationException
            r14.<init>(r3)
            throw r14
        L_0x0151:
            java.lang.UnsupportedOperationException r14 = new java.lang.UnsupportedOperationException
            r14.<init>(r3)
            throw r14
        L_0x0157:
            java.lang.UnsupportedOperationException r14 = new java.lang.UnsupportedOperationException
            java.lang.String r15 = "Please set start drawable using R.attr#chipIcon."
            r14.<init>(r15)
            throw r14
        L_0x015f:
            java.lang.UnsupportedOperationException r14 = new java.lang.UnsupportedOperationException
            java.lang.String r15 = "Please set left drawable using R.attr#chipIcon."
            r14.<init>(r15)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public static /* synthetic */ void HISPj7KHQ7(Chip chip, CompoundButton compoundButton, boolean z) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener2 = chip.onCheckedChangeListener;
        if (onCheckedChangeListener2 != null) {
            onCheckedChangeListener2.onCheckedChanged(compoundButton, z);
        }
    }

    /* access modifiers changed from: private */
    @NonNull
    public RectF getCloseIconTouchBounds() {
        this.rectF.setEmpty();
        if (OyIbF7L6XB() && this.onCloseIconClickListener != null) {
            C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
            r7n8df4ovs.Oooo0O0(r7n8df4ovs.getBounds(), this.rectF);
        }
        return this.rectF;
    }

    /* access modifiers changed from: private */
    @NonNull
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.rect.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.rect;
    }

    @Nullable
    private C5133R7N8DF4OVS getTextAppearance() {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs.ooOO();
        }
        return null;
    }

    private void setCloseIconHovered(boolean z) {
        if (this.closeIconHovered != z) {
            this.closeIconHovered = z;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z) {
        if (this.closeIconPressed != z) {
            this.closeIconPressed = z;
            refreshDrawableState();
        }
    }

    public final boolean OooO00o() {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        return r7n8df4ovs != null && r7n8df4ovs.o00o0O();
    }

    public final boolean OooO0O0() {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        return r7n8df4ovs != null && r7n8df4ovs.oo000o();
    }

    public final void OooO0OO() {
        SJowARcXwM(this.minTouchTargetSize);
        requestLayout();
        invalidateOutline();
    }

    public final boolean OooO0Oo() {
        boolean z = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.onCloseIconClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z = true;
        }
        if (this.touchHelperEnabled) {
            this.touchHelper.OooO00o(1, 1);
        }
        return z;
    }

    public final void OooO0o() {
        this.ripple = new RippleDrawable(C5141eyd3OXAZgV.eyd3OXAZgV(this.chipDrawable.OoooooO()), getBackgroundDrawable(), (Drawable) null);
        this.chipDrawable.o000OOoO();
        RippleDrawable rippleDrawable = this.ripple;
        int i = C1550OoooOo0.HISPj7KHQ7;
        setBackground(rippleDrawable);
        OooO0oO();
    }

    public final void OooO0o0() {
        if (!OyIbF7L6XB() || !OooO0O0() || this.onCloseIconClickListener == null) {
            C1550OoooOo0.OooO0o0(this, (C1565Wja3o2vx62) null);
            this.touchHelperEnabled = false;
            return;
        }
        C1550OoooOo0.OooO0o0(this, this.touchHelper);
        this.touchHelperEnabled = true;
    }

    public final void OooO0oO() {
        C5036R7N8DF4OVS r7n8df4ovs;
        if (!TextUtils.isEmpty(getText()) && (r7n8df4ovs = this.chipDrawable) != null) {
            int Oooo0OO = (int) (this.chipDrawable.Oooo0OO() + this.chipDrawable.o00O0O() + r7n8df4ovs.OoooO00());
            int Oooo00o = (int) (this.chipDrawable.Oooo00o() + this.chipDrawable.o00Oo0() + this.chipDrawable.o000oOoO());
            if (this.insetBackgroundDrawable != null) {
                Rect rect2 = new Rect();
                this.insetBackgroundDrawable.getPadding(rect2);
                Oooo00o += rect2.left;
                Oooo0OO += rect2.right;
            }
            int paddingTop = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            int i = C1550OoooOo0.HISPj7KHQ7;
            setPaddingRelative(Oooo00o, paddingTop, Oooo0OO, paddingBottom);
        }
    }

    public final void OooO0oo() {
        TextPaint paint = getPaint();
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            paint.drawableState = r7n8df4ovs.getState();
        }
        C5133R7N8DF4OVS textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.OooO0OO(getContext(), paint, this.fontCallback);
        }
    }

    public final boolean OyIbF7L6XB() {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        return (r7n8df4ovs == null || r7n8df4ovs.OoooOo0() == null) ? false : true;
    }

    public final void SJowARcXwM(int i) {
        this.minTouchTargetSize = i;
        int i2 = 0;
        if (!this.ensureMinTouchTargetSize) {
            InsetDrawable insetDrawable = this.insetBackgroundDrawable;
            if (insetDrawable == null) {
                OooO0o();
            } else if (insetDrawable != null) {
                this.insetBackgroundDrawable = null;
                setMinWidth(0);
                setMinHeight((int) getChipMinHeight());
                OooO0o();
            }
        } else {
            int max = Math.max(0, i - this.chipDrawable.getIntrinsicHeight());
            int max2 = Math.max(0, i - this.chipDrawable.getIntrinsicWidth());
            if (max2 > 0 || max > 0) {
                int i3 = max2 > 0 ? max2 / 2 : 0;
                if (max > 0) {
                    i2 = max / 2;
                }
                int i4 = i2;
                if (this.insetBackgroundDrawable != null) {
                    Rect rect2 = new Rect();
                    this.insetBackgroundDrawable.getPadding(rect2);
                    if (rect2.top == i4 && rect2.bottom == i4 && rect2.left == i3 && rect2.right == i3) {
                        OooO0o();
                        return;
                    }
                }
                if (getMinHeight() != i) {
                    setMinHeight(i);
                }
                if (getMinWidth() != i) {
                    setMinWidth(i);
                }
                this.insetBackgroundDrawable = new InsetDrawable(this.chipDrawable, i3, i4, i3, i4);
                OooO0o();
                return;
            }
            InsetDrawable insetDrawable2 = this.insetBackgroundDrawable;
            if (insetDrawable2 == null) {
                OooO0o();
            } else if (insetDrawable2 != null) {
                this.insetBackgroundDrawable = null;
                setMinWidth(0);
                setMinHeight((int) getChipMinHeight());
                OooO0o();
            }
        }
    }

    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return !this.touchHelperEnabled ? super.dispatchHoverEvent(motionEvent) : this.touchHelper.eyd3OXAZgV(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.touchHelperEnabled) {
            return super.dispatchKeyEvent(keyEvent);
        }
        C5034DxDJysLV5r dxDJysLV5r = this.touchHelper;
        dxDJysLV5r.getClass();
        int i = 0;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i2 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i2 = 33;
                                } else if (keyCode == 21) {
                                    i2 = 17;
                                } else if (keyCode != 22) {
                                    i2 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                int i3 = 0;
                                while (i < repeatCount && dxDJysLV5r.BsUTWEAMAI(i2, (Rect) null)) {
                                    i++;
                                    i3 = 1;
                                }
                                i = i3;
                                break;
                            }
                            break;
                        case 23:
                            break;
                    }
                }
                if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                    int i4 = dxDJysLV5r.Wja3o2vx62;
                    if (i4 != Integer.MIN_VALUE) {
                        Chip chip = dxDJysLV5r.eyd3OXAZgV;
                        if (i4 == 0) {
                            boolean performClick = chip.performClick();
                        } else if (i4 == 1) {
                            boolean OooO0Oo = chip.OooO0Oo();
                        }
                    }
                    i = 1;
                }
            } else if (keyEvent.hasNoModifiers()) {
                i = dxDJysLV5r.BsUTWEAMAI(2, (Rect) null);
            } else if (keyEvent.hasModifiers(1)) {
                i = dxDJysLV5r.BsUTWEAMAI(1, (Rect) null);
            }
        }
        if (i == 0 || this.touchHelper.Wja3o2vx62 == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        int i = 0;
        if (r7n8df4ovs != null && r7n8df4ovs.o00ooo()) {
            C5036R7N8DF4OVS r7n8df4ovs2 = this.chipDrawable;
            int isEnabled = isEnabled();
            if (this.closeIconFocused) {
                isEnabled++;
            }
            if (this.closeIconHovered) {
                isEnabled++;
            }
            if (this.closeIconPressed) {
                isEnabled++;
            }
            if (isChecked()) {
                isEnabled++;
            }
            int[] iArr = new int[isEnabled];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i = 1;
            }
            if (this.closeIconFocused) {
                iArr[i] = 16842908;
                i++;
            }
            if (this.closeIconHovered) {
                iArr[i] = 16843623;
                i++;
            }
            if (this.closeIconPressed) {
                iArr[i] = 16842919;
                i++;
            }
            if (isChecked()) {
                iArr[i] = 16842913;
            }
            i = r7n8df4ovs2.o0000oOO(iArr);
        }
        if (i != 0) {
            invalidate();
        }
    }

    @NonNull
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.accessibilityClassName)) {
            return this.accessibilityClassName;
        }
        if (!OooO00o()) {
            return isClickable() ? BUTTON_ACCESSIBILITY_CLASS_NAME : GENERIC_VIEW_ACCESSIBILITY_CLASS_NAME;
        }
        getParent();
        return BUTTON_ACCESSIBILITY_CLASS_NAME;
    }

    @Nullable
    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.insetBackgroundDrawable;
        return insetDrawable == null ? this.chipDrawable : insetDrawable;
    }

    @Nullable
    public Drawable getCheckedIcon() {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs.Oooo0o();
        }
        return null;
    }

    @Nullable
    public ColorStateList getCheckedIconTint() {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs.Oooo0oO();
        }
        return null;
    }

    @Nullable
    public ColorStateList getChipBackgroundColor() {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs.Oooo0oo();
        }
        return null;
    }

    public float getChipCornerRadius() {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            return Math.max(0.0f, r7n8df4ovs.Oooo());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.chipDrawable;
    }

    public float getChipEndPadding() {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs.OoooO00();
        }
        return 0.0f;
    }

    @Nullable
    public Drawable getChipIcon() {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs.OoooO0();
        }
        return null;
    }

    public float getChipIconSize() {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs.OoooO0O();
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getChipIconTint() {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs.OoooO();
        }
        return null;
    }

    public float getChipMinHeight() {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs.OoooOO0();
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs.o000oOoO();
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getChipStrokeColor() {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs.OoooOOO();
        }
        return null;
    }

    public float getChipStrokeWidth() {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs.OoooOOo();
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    @Nullable
    public Drawable getCloseIcon() {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs.OoooOo0();
        }
        return null;
    }

    @Nullable
    public CharSequence getCloseIconContentDescription() {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs.OoooOoO();
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs.OoooOoo();
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs.Ooooo00();
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs.Ooooo0o();
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getCloseIconTint() {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs.OooooO0();
        }
        return null;
    }

    @Nullable
    public TextUtils.TruncateAt getEllipsize() {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs.OooooOO();
        }
        return null;
    }

    public final void getFocusedRect(Rect rect2) {
        if (this.touchHelperEnabled) {
            C5034DxDJysLV5r dxDJysLV5r = this.touchHelper;
            if (dxDJysLV5r.Wja3o2vx62 == 1 || dxDJysLV5r.HISPj7KHQ7 == 1) {
                rect2.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect2);
    }

    @Nullable
    public BsUTWEAMAI getHideMotionSpec() {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs.OooooOo();
        }
        return null;
    }

    public float getIconEndPadding() {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs.Oooooo0();
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs.Oooooo();
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getRippleColor() {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs.OoooooO();
        }
        return null;
    }

    @NonNull
    public C5148OooO0OO getShapeAppearanceModel() {
        return this.chipDrawable.OooOO0O();
    }

    @Nullable
    public BsUTWEAMAI getShowMotionSpec() {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs.Ooooooo();
        }
        return null;
    }

    public float getTextEndPadding() {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs.o00O0O();
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs.o00Oo0();
        }
        return 0.0f;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C8259OooOO0O.o00ooo(this, this.chipDrawable);
    }

    public final int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, SELECTED_STATE);
        }
        if (OooO00o()) {
            View.mergeDrawableStates(onCreateDrawableState, CHECKABLE_STATE_SET);
        }
        return onCreateDrawableState;
    }

    public final void onFocusChanged(boolean z, int i, Rect rect2) {
        super.onFocusChanged(z, i, rect2);
        if (this.touchHelperEnabled) {
            C5034DxDJysLV5r dxDJysLV5r = this.touchHelper;
            int i2 = dxDJysLV5r.Wja3o2vx62;
            if (i2 != Integer.MIN_VALUE) {
                dxDJysLV5r.HISPj7KHQ7(i2);
            }
            if (z) {
                dxDJysLV5r.BsUTWEAMAI(i, rect2);
            }
        }
    }

    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(OooO00o());
        accessibilityNodeInfo.setClickable(isClickable());
        getParent();
    }

    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        return (!getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) || !isEnabled()) ? super.onResolvePointerIcon(motionEvent, i) : PointerIcon.getSystemIcon(getContext(), 1002);
    }

    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        if (this.lastLayoutDirection != i) {
            this.lastLayoutDirection = i;
            OooO0oO();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001e, code lost:
        if (r0 != 3) goto L_0x0040;
     */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getActionMasked()
            android.graphics.RectF r1 = r5.getCloseIconTouchBounds()
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r1 = r1.contains(r2, r3)
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L_0x003a
            if (r0 == r2) goto L_0x002c
            r4 = 2
            if (r0 == r4) goto L_0x0021
            r1 = 3
            if (r0 == r1) goto L_0x0035
            goto L_0x0040
        L_0x0021:
            boolean r0 = r5.closeIconPressed
            if (r0 == 0) goto L_0x0040
            if (r1 != 0) goto L_0x002a
            r5.setCloseIconPressed(r3)
        L_0x002a:
            r0 = r2
            goto L_0x0041
        L_0x002c:
            boolean r0 = r5.closeIconPressed
            if (r0 == 0) goto L_0x0035
            r5.OooO0Oo()
            r0 = r2
            goto L_0x0036
        L_0x0035:
            r0 = r3
        L_0x0036:
            r5.setCloseIconPressed(r3)
            goto L_0x0041
        L_0x003a:
            if (r1 == 0) goto L_0x0040
            r5.setCloseIconPressed(r2)
            goto L_0x002a
        L_0x0040:
            r0 = r3
        L_0x0041:
            if (r0 != 0) goto L_0x004b
            boolean r6 = super.onTouchEvent(r6)
            if (r6 == 0) goto L_0x004a
            goto L_0x004b
        L_0x004a:
            r2 = r3
        L_0x004b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAccessibilityClassName(@Nullable CharSequence charSequence) {
        this.accessibilityClassName = charSequence;
    }

    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.ripple) {
            super.setBackground(drawable);
        } else {
            Log.w(TAG, "Do not set the background; Chip manages its own background drawable.");
        }
    }

    public void setBackgroundColor(int i) {
        Log.w(TAG, "Do not set the background color; Chip manages its own background drawable.");
    }

    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.ripple) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w(TAG, "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    public void setBackgroundResource(int i) {
        Log.w(TAG, "Do not set the background resource; Chip manages its own background drawable.");
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        Log.w(TAG, "Do not set the background tint list; Chip manages its own background drawable.");
    }

    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        Log.w(TAG, "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o0ooOoO(z);
        }
    }

    public void setCheckableResource(int i) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o0OOO0o(i);
        }
    }

    public void setChecked(boolean z) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs == null) {
            this.deferredCheckedValue = z;
        } else if (r7n8df4ovs.o00o0O()) {
            super.setChecked(z);
        }
    }

    public void setCheckedIcon(@Nullable Drawable drawable) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o0Oo0oo(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z) {
        setCheckedIconVisible(z);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i) {
        setCheckedIconVisible(i);
    }

    public void setCheckedIconResource(int i) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o0OO00O(i);
        }
    }

    public void setCheckedIconTint(@Nullable ColorStateList colorStateList) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.oo0o0Oo(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o0O0O00(i);
        }
    }

    public void setCheckedIconVisible(int i) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o000OOo(i);
        }
    }

    public void setChipBackgroundColor(@Nullable ColorStateList colorStateList) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o000000O(colorStateList);
        }
    }

    public void setChipBackgroundColorResource(int i) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o000000o(i);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o00000(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o00000O0(i);
        }
    }

    public void setChipDrawable(@NonNull C5036R7N8DF4OVS r7n8df4ovs) {
        C5036R7N8DF4OVS r7n8df4ovs2 = this.chipDrawable;
        if (r7n8df4ovs2 != r7n8df4ovs) {
            if (r7n8df4ovs2 != null) {
                r7n8df4ovs2.o000((C5033BsUTWEAMAI) null);
            }
            this.chipDrawable = r7n8df4ovs;
            r7n8df4ovs.o000OO0O();
            this.chipDrawable.o000(this);
            SJowARcXwM(this.minTouchTargetSize);
        }
    }

    public void setChipEndPadding(float f) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o00000O(f);
        }
    }

    public void setChipEndPaddingResource(int i) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o00000OO(i);
        }
    }

    public void setChipIcon(@Nullable Drawable drawable) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o00000Oo(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z) {
        setChipIconVisible(z);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i) {
        setChipIconVisible(i);
    }

    public void setChipIconResource(int i) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o00000o0(i);
        }
    }

    public void setChipIconSize(float f) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o0000Ooo(f);
        }
    }

    public void setChipIconSizeResource(int i) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o00000oO(i);
        }
    }

    public void setChipIconTint(@Nullable ColorStateList colorStateList) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o00000oo(colorStateList);
        }
    }

    public void setChipIconTintResource(int i) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o0000(i);
        }
    }

    public void setChipIconVisible(int i) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o0000O00(i);
        }
    }

    public void setChipMinHeight(float f) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o0000oO(f);
        }
    }

    public void setChipMinHeightResource(int i) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o0000O0(i);
        }
    }

    public void setChipStartPadding(float f) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o0000O0O(f);
        }
    }

    public void setChipStartPaddingResource(int i) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o000OO(i);
        }
    }

    public void setChipStrokeColor(@Nullable ColorStateList colorStateList) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o0000O(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o0000OO0(i);
        }
    }

    public void setChipStrokeWidth(float f) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o0000OO(f);
        }
    }

    public void setChipStrokeWidthResource(int i) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o0000OOO(i);
        }
    }

    @Deprecated
    public void setChipText(@Nullable CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i) {
        setText(getResources().getString(i));
    }

    public void setCloseIcon(@Nullable Drawable drawable) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o0000OOo(drawable);
        }
        OooO0o0();
    }

    public void setCloseIconContentDescription(@Nullable CharSequence charSequence) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o0000Oo0(charSequence);
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z) {
        setCloseIconVisible(z);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i) {
        setCloseIconVisible(i);
    }

    public void setCloseIconEndPadding(float f) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o0000Oo(f);
        }
    }

    public void setCloseIconEndPaddingResource(int i) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o0000OoO(i);
        }
    }

    public void setCloseIconResource(int i) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o0000o0(i);
        }
        OooO0o0();
    }

    public void setCloseIconSize(float f) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o0000o0O(f);
        }
    }

    public void setCloseIconSizeResource(int i) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o0000o0o(i);
        }
    }

    public void setCloseIconStartPadding(float f) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o0000o(f);
        }
    }

    public void setCloseIconStartPaddingResource(int i) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o0000oO0(i);
        }
    }

    public void setCloseIconTint(@Nullable ColorStateList colorStateList) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o0000oOo(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o0000oo0(i);
        }
    }

    public void setCloseIconVisible(int i) {
        setCloseIconVisible(getResources().getBoolean(i));
    }

    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (i3 == 0) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (i3 == 0) {
            super.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    public void setElevation(float f) {
        super.setElevation(f);
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.OooOo00(f);
        }
    }

    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.chipDrawable != null) {
            if (truncateAt != TextUtils.TruncateAt.MARQUEE) {
                super.setEllipsize(truncateAt);
                C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
                if (r7n8df4ovs != null) {
                    r7n8df4ovs.o000O000(truncateAt);
                    return;
                }
                return;
            }
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        this.ensureMinTouchTargetSize = z;
        SJowARcXwM(this.minTouchTargetSize);
    }

    public void setGravity(int i) {
        if (i != 8388627) {
            Log.w(TAG, "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i);
        }
    }

    public void setHideMotionSpec(@Nullable BsUTWEAMAI bsUTWEAMAI) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o000OoO(bsUTWEAMAI);
        }
    }

    public void setHideMotionSpecResource(int i) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o000O0o(i);
        }
    }

    public void setIconEndPadding(float f) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o000Ooo(f);
        }
    }

    public void setIconEndPaddingResource(int i) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o000O0O(i);
        }
    }

    public void setIconStartPadding(float f) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o000Oo0(f);
        }
    }

    public void setIconStartPaddingResource(int i) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o000O00(i);
        }
    }

    public void setInternalOnCheckedChangeListener(@Nullable C5126eyd3OXAZgV eyd3oxazgv) {
    }

    public void setLayoutDirection(int i) {
        if (this.chipDrawable != null) {
            super.setLayoutDirection(i);
        }
    }

    public void setLines(int i) {
        if (i <= 1) {
            super.setLines(i);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    public void setMaxLines(int i) {
        if (i <= 1) {
            super.setMaxLines(i);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    public void setMaxWidth(int i) {
        super.setMaxWidth(i);
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o000O00O(i);
        }
    }

    public void setMinLines(int i) {
        if (i <= 1) {
            super.setMinLines(i);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    public void setOnCheckedChangeListener(@Nullable CompoundButton.OnCheckedChangeListener onCheckedChangeListener2) {
        this.onCheckedChangeListener = onCheckedChangeListener2;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.onCloseIconClickListener = onClickListener;
        OooO0o0();
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o000O0(colorStateList);
        }
        if (!this.chipDrawable.o00Ooo()) {
            OooO0o();
        }
    }

    public void setRippleColorResource(int i) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o000O0Oo(i);
            if (!this.chipDrawable.o00Ooo()) {
                OooO0o();
            }
        }
    }

    public void setShapeAppearanceModel(@NonNull C5148OooO0OO oooO0OO) {
        this.chipDrawable.setShapeAppearanceModel(oooO0OO);
    }

    public void setShowMotionSpec(@Nullable BsUTWEAMAI bsUTWEAMAI) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o000O0O0(bsUTWEAMAI);
        }
    }

    public void setShowMotionSpecResource(int i) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o000O0o0(i);
        }
    }

    public void setSingleLine(boolean z) {
        if (z) {
            super.setSingleLine(z);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            if (charSequence == null) {
                charSequence = "";
            }
            super.setText(r7n8df4ovs.o000Oo00() ? null : charSequence, bufferType);
            C5036R7N8DF4OVS r7n8df4ovs2 = this.chipDrawable;
            if (r7n8df4ovs2 != null) {
                r7n8df4ovs2.o000O0oO(charSequence);
            }
        }
    }

    public void setTextAppearance(@Nullable C5133R7N8DF4OVS r7n8df4ovs) {
        C5036R7N8DF4OVS r7n8df4ovs2 = this.chipDrawable;
        if (r7n8df4ovs2 != null) {
            r7n8df4ovs2.o000O0oo(r7n8df4ovs);
        }
        OooO0oo();
    }

    public void setTextAppearanceResource(int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o000OO00(f);
        }
    }

    public void setTextEndPaddingResource(int i) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o0OoO0o(i);
        }
    }

    public final void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o000OO0o(TypedValue.applyDimension(i, f, getResources().getDisplayMetrics()));
        }
        OooO0oo();
    }

    public void setTextStartPadding(float f) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o000OOO(f);
        }
    }

    public void setTextStartPaddingResource(int i) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o000OOo0(i);
        }
    }

    public void setCloseIconVisible(boolean z) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o0000ooO(z);
        }
        OooO0o0();
    }

    public void setCheckedIconVisible(boolean z) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o000000(z);
        }
    }

    public void setChipIconVisible(boolean z) {
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o0000oo(z);
        }
    }

    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
        }
    }

    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o000O(i);
        }
        OooO0oo();
    }

    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        C5036R7N8DF4OVS r7n8df4ovs = this.chipDrawable;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o000O(i);
        }
        OooO0oo();
    }
}
