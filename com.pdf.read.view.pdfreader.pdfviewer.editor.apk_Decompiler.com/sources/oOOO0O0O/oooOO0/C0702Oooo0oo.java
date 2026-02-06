package oOOO0O0O.OoooO0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.Oooo000.HISPj7KHQ7;
import oOOO0O0O.Oooo0OO.C0615HISPj7KHQ7;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o00O0O.SJowARcXwM;

/* renamed from: oOOO0O0O.OoooO0.Oooo0oo  reason: case insensitive filesystem */
public final class C0702Oooo0oo {
    private static final int MONOSPACE = 3;
    private static final int SANS = 1;
    private static final int SERIF = 2;
    private static final int TEXT_FONT_WEIGHT_UNSPECIFIED = -1;
    private boolean mAsyncFontPending;
    private final C0707OoooOO0 mAutoSizeTextHelper;
    private C0729o00000Oo mDrawableBottomTint;
    private C0729o00000Oo mDrawableEndTint;
    private C0729o00000Oo mDrawableLeftTint;
    private C0729o00000Oo mDrawableRightTint;
    private C0729o00000Oo mDrawableStartTint;
    private C0729o00000Oo mDrawableTint;
    private C0729o00000Oo mDrawableTopTint;
    private Typeface mFontTypeface;
    private int mFontWeight = -1;
    private int mStyle = 0;
    private final TextView mView;

    public C0702Oooo0oo(TextView textView) {
        this.mView = textView;
        this.mAutoSizeTextHelper = new C0707OoooOO0(textView);
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.OoooO0.o00000Oo, java.lang.Object] */
    public static C0729o00000Oo eyd3OXAZgV(Context context, C0677OooOOOO oooOOOO, int i) {
        ColorStateList R7N8DF4OVS = oooOOOO.R7N8DF4OVS(i, context);
        if (R7N8DF4OVS == null) {
            return null;
        }
        ? obj = new Object();
        obj.DxDJysLV5r = true;
        obj.HISPj7KHQ7 = R7N8DF4OVS;
        return obj;
    }

    public final PorterDuff.Mode BsUTWEAMAI() {
        C0729o00000Oo o00000oo = this.mDrawableTint;
        if (o00000oo != null) {
            return o00000oo.Wja3o2vx62;
        }
        return null;
    }

    public final ColorStateList DxDJysLV5r() {
        C0729o00000Oo o00000oo = this.mDrawableTint;
        if (o00000oo != null) {
            return o00000oo.HISPj7KHQ7;
        }
        return null;
    }

    public final void HISPj7KHQ7(Drawable drawable, C0729o00000Oo o00000oo) {
        if (drawable != null && o00000oo != null) {
            int[] drawableState = this.mView.getDrawableState();
            int i = C0677OooOOOO.HISPj7KHQ7;
            o0O0O00.OooO0Oo(drawable, o00000oo, drawableState);
        }
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.OoooO0.o00000Oo, java.lang.Object] */
    public final void OooO00o(ColorStateList colorStateList) {
        if (this.mDrawableTint == null) {
            this.mDrawableTint = new Object();
        }
        C0729o00000Oo o00000oo = this.mDrawableTint;
        o00000oo.HISPj7KHQ7 = colorStateList;
        o00000oo.DxDJysLV5r = colorStateList != null;
        this.mDrawableLeftTint = o00000oo;
        this.mDrawableTopTint = o00000oo;
        this.mDrawableRightTint = o00000oo;
        this.mDrawableBottomTint = o00000oo;
        this.mDrawableStartTint = o00000oo;
        this.mDrawableEndTint = o00000oo;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.OoooO0.o00000Oo, java.lang.Object] */
    public final void OooO0O0(PorterDuff.Mode mode) {
        if (this.mDrawableTint == null) {
            this.mDrawableTint = new Object();
        }
        C0729o00000Oo o00000oo = this.mDrawableTint;
        o00000oo.Wja3o2vx62 = mode;
        o00000oo.eyd3OXAZgV = mode != null;
        this.mDrawableLeftTint = o00000oo;
        this.mDrawableTopTint = o00000oo;
        this.mDrawableRightTint = o00000oo;
        this.mDrawableBottomTint = o00000oo;
        this.mDrawableStartTint = o00000oo;
        this.mDrawableEndTint = o00000oo;
    }

    public final void OooO0OO(Context context, C0734o0000Ooo o0000ooo) {
        String OooO0o;
        this.mStyle = o0000ooo.OooO0O0(2, this.mStyle);
        int OooO0O0 = o0000ooo.OooO0O0(11, -1);
        this.mFontWeight = OooO0O0;
        if (OooO0O0 != -1) {
            this.mStyle &= 2;
        }
        int i = 10;
        boolean z = false;
        if (o0000ooo.OooOO0(10) || o0000ooo.OooOO0(12)) {
            this.mFontTypeface = null;
            if (o0000ooo.OooOO0(12)) {
                i = 12;
            }
            int i2 = this.mFontWeight;
            int i3 = this.mStyle;
            if (!context.isRestricted()) {
                try {
                    Typeface OooO00o = o0000ooo.OooO00o(i, this.mStyle, new C0697Oooo0O0(this, i2, i3, new WeakReference(this.mView)));
                    if (OooO00o != null) {
                        if (this.mFontWeight != -1) {
                            this.mFontTypeface = C0701Oooo0oO.HISPj7KHQ7(Typeface.create(OooO00o, 0), this.mFontWeight, (this.mStyle & 2) != 0);
                        } else {
                            this.mFontTypeface = OooO00o;
                        }
                    }
                    this.mAsyncFontPending = this.mFontTypeface == null;
                } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
                }
            }
            if (this.mFontTypeface == null && (OooO0o = o0000ooo.OooO0o(i)) != null) {
                if (this.mFontWeight != -1) {
                    Typeface create = Typeface.create(OooO0o, 0);
                    int i4 = this.mFontWeight;
                    if ((this.mStyle & 2) != 0) {
                        z = true;
                    }
                    this.mFontTypeface = C0701Oooo0oO.HISPj7KHQ7(create, i4, z);
                    return;
                }
                this.mFontTypeface = Typeface.create(OooO0o, this.mStyle);
            }
        } else if (o0000ooo.OooOO0(1)) {
            this.mAsyncFontPending = false;
            int OooO0O02 = o0000ooo.OooO0O0(1, 1);
            if (OooO0O02 == 1) {
                this.mFontTypeface = Typeface.SANS_SERIF;
            } else if (OooO0O02 == 2) {
                this.mFontTypeface = Typeface.SERIF;
            } else if (OooO0O02 == 3) {
                this.mFontTypeface = Typeface.MONOSPACE;
            }
        }
    }

    public final void OyIbF7L6XB(boolean z) {
        this.mView.setAllCaps(z);
    }

    public final void R7N8DF4OVS(AttributeSet attributeSet, int i) {
        String str;
        String str2;
        boolean z;
        boolean z2;
        int i2;
        float f;
        AttributeSet attributeSet2 = attributeSet;
        int i3 = i;
        Context context = this.mView.getContext();
        C0677OooOOOO Wja3o2vx62 = C0677OooOOOO.Wja3o2vx62();
        int[] iArr = C0615HISPj7KHQ7.SJowARcXwM;
        C0734o0000Ooo OooOO0O = C0734o0000Ooo.OooOO0O(context, attributeSet2, iArr, i3, 0);
        TextView textView = this.mView;
        C1550OoooOo0.OooO0Oo(textView, textView.getContext(), iArr, attributeSet, OooOO0O.OooO(), i);
        int OooO0o0 = OooOO0O.OooO0o0(0, -1);
        if (OooOO0O.OooOO0(3)) {
            this.mDrawableLeftTint = eyd3OXAZgV(context, Wja3o2vx62, OooOO0O.OooO0o0(3, 0));
        }
        if (OooOO0O.OooOO0(1)) {
            this.mDrawableTopTint = eyd3OXAZgV(context, Wja3o2vx62, OooOO0O.OooO0o0(1, 0));
        }
        if (OooOO0O.OooOO0(4)) {
            this.mDrawableRightTint = eyd3OXAZgV(context, Wja3o2vx62, OooOO0O.OooO0o0(4, 0));
        }
        if (OooOO0O.OooOO0(2)) {
            this.mDrawableBottomTint = eyd3OXAZgV(context, Wja3o2vx62, OooOO0O.OooO0o0(2, 0));
        }
        if (OooOO0O.OooOO0(5)) {
            this.mDrawableStartTint = eyd3OXAZgV(context, Wja3o2vx62, OooOO0O.OooO0o0(5, 0));
        }
        if (OooOO0O.OooOO0(6)) {
            this.mDrawableEndTint = eyd3OXAZgV(context, Wja3o2vx62, OooOO0O.OooO0o0(6, 0));
        }
        OooOO0O.OooOOO0();
        boolean z3 = this.mView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr2 = C0615HISPj7KHQ7.OooOOO;
        if (OooO0o0 != -1) {
            C0734o0000Ooo o0000ooo = new C0734o0000Ooo(context, context.obtainStyledAttributes(OooO0o0, iArr2));
            if (z3 || !o0000ooo.OooOO0(14)) {
                z2 = false;
                z = false;
            } else {
                z2 = o0000ooo.HISPj7KHQ7(14, false);
                z = true;
            }
            OooO0OO(context, o0000ooo);
            str2 = o0000ooo.OooOO0(15) ? o0000ooo.OooO0o(15) : null;
            str = o0000ooo.OooOO0(13) ? o0000ooo.OooO0o(13) : null;
            o0000ooo.OooOOO0();
        } else {
            z2 = false;
            z = false;
            str2 = null;
            str = null;
        }
        C0734o0000Ooo o0000ooo2 = new C0734o0000Ooo(context, context.obtainStyledAttributes(attributeSet2, iArr2, i3, 0));
        if (!z3 && o0000ooo2.OooOO0(14)) {
            z2 = o0000ooo2.HISPj7KHQ7(14, false);
            z = true;
        }
        if (o0000ooo2.OooOO0(15)) {
            str2 = o0000ooo2.OooO0o(15);
        }
        if (o0000ooo2.OooOO0(13)) {
            str = o0000ooo2.OooO0o(13);
        }
        String str3 = str;
        if (o0000ooo2.OooOO0(0) && o0000ooo2.R7N8DF4OVS(0, -1) == 0) {
            this.mView.setTextSize(0, 0.0f);
        }
        OooO0OO(context, o0000ooo2);
        o0000ooo2.OooOOO0();
        if (!z3 && z) {
            OyIbF7L6XB(z2);
        }
        Typeface typeface = this.mFontTypeface;
        if (typeface != null) {
            if (this.mFontWeight == -1) {
                this.mView.setTypeface(typeface, this.mStyle);
            } else {
                this.mView.setTypeface(typeface);
            }
        }
        if (str3 != null) {
            C0699Oooo0o.DxDJysLV5r(this.mView, str3);
        }
        if (str2 != null) {
            C0700Oooo0o0.Wja3o2vx62(this.mView, C0700Oooo0o0.HISPj7KHQ7(str2));
        }
        this.mAutoSizeTextHelper.cWbN6pumKk(attributeSet2, i3);
        if (this.mAutoSizeTextHelper.R7N8DF4OVS() != 0) {
            int[] BsUTWEAMAI = this.mAutoSizeTextHelper.BsUTWEAMAI();
            if (BsUTWEAMAI.length > 0) {
                if (((float) C0699Oooo0o.HISPj7KHQ7(this.mView)) != -1.0f) {
                    C0699Oooo0o.Wja3o2vx62(this.mView, this.mAutoSizeTextHelper.eyd3OXAZgV(), this.mAutoSizeTextHelper.Wja3o2vx62(), this.mAutoSizeTextHelper.DxDJysLV5r(), 0);
                } else {
                    C0699Oooo0o.eyd3OXAZgV(this.mView, BsUTWEAMAI, 0);
                }
            }
        }
        C0734o0000Ooo o0000ooo3 = new C0734o0000Ooo(context, context.obtainStyledAttributes(attributeSet2, C0615HISPj7KHQ7.OyIbF7L6XB));
        int OooO0o02 = o0000ooo3.OooO0o0(8, -1);
        Drawable eyd3OXAZgV = OooO0o02 != -1 ? Wja3o2vx62.eyd3OXAZgV(context, OooO0o02) : null;
        int OooO0o03 = o0000ooo3.OooO0o0(13, -1);
        Drawable eyd3OXAZgV2 = OooO0o03 != -1 ? Wja3o2vx62.eyd3OXAZgV(context, OooO0o03) : null;
        int OooO0o04 = o0000ooo3.OooO0o0(9, -1);
        Drawable eyd3OXAZgV3 = OooO0o04 != -1 ? Wja3o2vx62.eyd3OXAZgV(context, OooO0o04) : null;
        int OooO0o05 = o0000ooo3.OooO0o0(6, -1);
        Drawable eyd3OXAZgV4 = OooO0o05 != -1 ? Wja3o2vx62.eyd3OXAZgV(context, OooO0o05) : null;
        int OooO0o06 = o0000ooo3.OooO0o0(10, -1);
        Drawable eyd3OXAZgV5 = OooO0o06 != -1 ? Wja3o2vx62.eyd3OXAZgV(context, OooO0o06) : null;
        int OooO0o07 = o0000ooo3.OooO0o0(7, -1);
        Drawable eyd3OXAZgV6 = OooO0o07 != -1 ? Wja3o2vx62.eyd3OXAZgV(context, OooO0o07) : null;
        if (eyd3OXAZgV5 != null || eyd3OXAZgV6 != null) {
            Drawable[] compoundDrawablesRelative = this.mView.getCompoundDrawablesRelative();
            if (eyd3OXAZgV5 == null) {
                eyd3OXAZgV5 = compoundDrawablesRelative[0];
            }
            if (eyd3OXAZgV2 == null) {
                eyd3OXAZgV2 = compoundDrawablesRelative[1];
            }
            if (eyd3OXAZgV6 == null) {
                eyd3OXAZgV6 = compoundDrawablesRelative[2];
            }
            TextView textView2 = this.mView;
            if (eyd3OXAZgV4 == null) {
                eyd3OXAZgV4 = compoundDrawablesRelative[3];
            }
            textView2.setCompoundDrawablesRelativeWithIntrinsicBounds(eyd3OXAZgV5, eyd3OXAZgV2, eyd3OXAZgV6, eyd3OXAZgV4);
        } else if (!(eyd3OXAZgV == null && eyd3OXAZgV2 == null && eyd3OXAZgV3 == null && eyd3OXAZgV4 == null)) {
            Drawable[] compoundDrawablesRelative2 = this.mView.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative2[0];
            if (drawable == null && compoundDrawablesRelative2[2] == null) {
                Drawable[] compoundDrawables = this.mView.getCompoundDrawables();
                TextView textView3 = this.mView;
                if (eyd3OXAZgV == null) {
                    eyd3OXAZgV = compoundDrawables[0];
                }
                if (eyd3OXAZgV2 == null) {
                    eyd3OXAZgV2 = compoundDrawables[1];
                }
                if (eyd3OXAZgV3 == null) {
                    eyd3OXAZgV3 = compoundDrawables[2];
                }
                if (eyd3OXAZgV4 == null) {
                    eyd3OXAZgV4 = compoundDrawables[3];
                }
                textView3.setCompoundDrawablesWithIntrinsicBounds(eyd3OXAZgV, eyd3OXAZgV2, eyd3OXAZgV3, eyd3OXAZgV4);
            } else {
                if (eyd3OXAZgV2 == null) {
                    eyd3OXAZgV2 = compoundDrawablesRelative2[1];
                }
                if (eyd3OXAZgV4 == null) {
                    eyd3OXAZgV4 = compoundDrawablesRelative2[3];
                }
                this.mView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, eyd3OXAZgV2, compoundDrawablesRelative2[2], eyd3OXAZgV4);
            }
        }
        if (o0000ooo3.OooOO0(11)) {
            ColorStateList eyd3OXAZgV7 = o0000ooo3.eyd3OXAZgV(11);
            TextView textView4 = this.mView;
            textView4.getClass();
            textView4.setCompoundDrawableTintList(eyd3OXAZgV7);
        }
        if (o0000ooo3.OooOO0(12)) {
            PorterDuff.Mode eyd3OXAZgV8 = C0713Ooooo00.eyd3OXAZgV(o0000ooo3.OooO0O0(12, -1), (PorterDuff.Mode) null);
            TextView textView5 = this.mView;
            textView5.getClass();
            textView5.setCompoundDrawableTintMode(eyd3OXAZgV8);
        }
        int R7N8DF4OVS = o0000ooo3.R7N8DF4OVS(15, -1);
        int R7N8DF4OVS2 = o0000ooo3.R7N8DF4OVS(18, -1);
        if (o0000ooo3.OooOO0(19)) {
            TypedValue OooOO0o = o0000ooo3.OooOO0o();
            if (OooOO0o == null || OooOO0o.type != 5) {
                f = (float) o0000ooo3.R7N8DF4OVS(19, -1);
                i2 = -1;
            } else {
                int i4 = OooOO0o.data;
                i2 = i4 & 15;
                f = TypedValue.complexToFloat(i4);
            }
        } else {
            i2 = -1;
            f = -1.0f;
        }
        o0000ooo3.OooOOO0();
        if (R7N8DF4OVS != -1) {
            TextView textView6 = this.mView;
            eyd3OXAZgV.OooO0O0(R7N8DF4OVS);
            textView6.setFirstBaselineToTopHeight(R7N8DF4OVS);
        }
        if (R7N8DF4OVS2 != -1) {
            TextView textView7 = this.mView;
            eyd3OXAZgV.OooO0O0(R7N8DF4OVS2);
            Paint.FontMetricsInt fontMetricsInt = textView7.getPaint().getFontMetricsInt();
            int i5 = textView7.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
            if (R7N8DF4OVS2 > Math.abs(i5)) {
                textView7.setPadding(textView7.getPaddingLeft(), textView7.getPaddingTop(), textView7.getPaddingRight(), R7N8DF4OVS2 - i5);
            }
        }
        if (f == -1.0f) {
            return;
        }
        if (i2 == -1) {
            SJowARcXwM.OooOoOO(this.mView, (int) f);
            return;
        }
        TextView textView8 = this.mView;
        if (Build.VERSION.SDK_INT >= 34) {
            HISPj7KHQ7.OyIbF7L6XB(textView8, i2, f);
        } else {
            SJowARcXwM.OooOoOO(textView8, Math.round(TypedValue.applyDimension(i2, f, textView8.getResources().getDisplayMetrics())));
        }
    }

    public final void SJowARcXwM(int i, Context context) {
        String OooO0o;
        C0734o0000Ooo o0000ooo = new C0734o0000Ooo(context, context.obtainStyledAttributes(i, C0615HISPj7KHQ7.OooOOO));
        if (o0000ooo.OooOO0(14)) {
            OyIbF7L6XB(o0000ooo.HISPj7KHQ7(14, false));
        }
        if (o0000ooo.OooOO0(0) && o0000ooo.R7N8DF4OVS(0, -1) == 0) {
            this.mView.setTextSize(0, 0.0f);
        }
        OooO0OO(context, o0000ooo);
        if (o0000ooo.OooOO0(13) && (OooO0o = o0000ooo.OooO0o(13)) != null) {
            C0699Oooo0o.DxDJysLV5r(this.mView, OooO0o);
        }
        o0000ooo.OooOOO0();
        Typeface typeface = this.mFontTypeface;
        if (typeface != null) {
            this.mView.setTypeface(typeface, this.mStyle);
        }
    }

    public final void Wja3o2vx62() {
        if (!(this.mDrawableLeftTint == null && this.mDrawableTopTint == null && this.mDrawableRightTint == null && this.mDrawableBottomTint == null)) {
            Drawable[] compoundDrawables = this.mView.getCompoundDrawables();
            HISPj7KHQ7(compoundDrawables[0], this.mDrawableLeftTint);
            HISPj7KHQ7(compoundDrawables[1], this.mDrawableTopTint);
            HISPj7KHQ7(compoundDrawables[2], this.mDrawableRightTint);
            HISPj7KHQ7(compoundDrawables[3], this.mDrawableBottomTint);
        }
        if (this.mDrawableStartTint != null || this.mDrawableEndTint != null) {
            Drawable[] compoundDrawablesRelative = this.mView.getCompoundDrawablesRelative();
            HISPj7KHQ7(compoundDrawablesRelative[0], this.mDrawableStartTint);
            HISPj7KHQ7(compoundDrawablesRelative[2], this.mDrawableEndTint);
        }
    }

    public final void cWbN6pumKk(WeakReference weakReference, Typeface typeface) {
        if (this.mAsyncFontPending) {
            this.mFontTypeface = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView == null) {
                return;
            }
            if (textView.isAttachedToWindow()) {
                textView.post(new C0698Oooo0OO(textView, typeface, this.mStyle));
            } else {
                textView.setTypeface(typeface, this.mStyle);
            }
        }
    }
}
