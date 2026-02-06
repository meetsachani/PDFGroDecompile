package oOOO0O0O.OooOooo;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.supportv1.v7.appcompat.R;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;
import com.moloco.sdk.acm.eventprocessing.Wja3o2vx62;
import java.lang.ref.WeakReference;
import oOOO0O0O.OooOo.cWbN6pumKk;

/* renamed from: oOOO0O0O.OooOooo.OooOoO  reason: case insensitive filesystem */
public final class C0524OooOoO {
    private static final int MONOSPACE = 3;
    private static final int SANS = 1;
    private static final int SERIF = 2;
    private boolean mAsyncFontPending;
    private final C0528OooOoo0 mAutoSizeTextHelper;
    private C0565o00o0O mDrawableBottomTint;
    private C0565o00o0O mDrawableEndTint;
    private C0565o00o0O mDrawableLeftTint;
    private C0565o00o0O mDrawableRightTint;
    private C0565o00o0O mDrawableStartTint;
    private C0565o00o0O mDrawableTopTint;
    private Typeface mFontTypeface;
    private int mStyle = 0;
    private final TextView mView;

    public C0524OooOoO(TextView textView) {
        this.mView = textView;
        this.mAutoSizeTextHelper = new C0528OooOoo0(textView);
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, oOOO0O0O.OooOooo.o00o0O] */
    public static C0565o00o0O eyd3OXAZgV(Context context, C0512OooO0oO oooO0oO, int i) {
        ColorStateList OooO0Oo = oooO0oO.OooO0Oo(i, context);
        if (OooO0Oo == null) {
            return null;
        }
        ? obj = new Object();
        obj.HISPj7KHQ7 = true;
        obj.eyd3OXAZgV = OooO0Oo;
        return obj;
    }

    public final void BsUTWEAMAI(WeakReference weakReference, Typeface typeface) {
        if (this.mAsyncFontPending) {
            this.mFontTypeface = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                textView.setTypeface(typeface, this.mStyle);
            }
        }
    }

    public final void DxDJysLV5r(AttributeSet attributeSet, int i) {
        boolean z;
        boolean z2;
        Context context = this.mView.getContext();
        C0512OooO0oO OyIbF7L6XB = C0512OooO0oO.OyIbF7L6XB();
        oo000o OooO0oO = oo000o.OooO0oO(context, attributeSet, R.styleable.AppCompatTextHelper, i, 0);
        int OooO00o = OooO0oO.OooO00o(R.styleable.AppCompatTextHelper_android_textAppearance, -1);
        if (OooO0oO.OooO0Oo(R.styleable.AppCompatTextHelper_android_drawableLeft)) {
            this.mDrawableLeftTint = eyd3OXAZgV(context, OyIbF7L6XB, OooO0oO.OooO00o(R.styleable.AppCompatTextHelper_android_drawableLeft, 0));
        }
        if (OooO0oO.OooO0Oo(R.styleable.AppCompatTextHelper_android_drawableTop)) {
            this.mDrawableTopTint = eyd3OXAZgV(context, OyIbF7L6XB, OooO0oO.OooO00o(R.styleable.AppCompatTextHelper_android_drawableTop, 0));
        }
        if (OooO0oO.OooO0Oo(R.styleable.AppCompatTextHelper_android_drawableRight)) {
            this.mDrawableRightTint = eyd3OXAZgV(context, OyIbF7L6XB, OooO0oO.OooO00o(R.styleable.AppCompatTextHelper_android_drawableRight, 0));
        }
        if (OooO0oO.OooO0Oo(R.styleable.AppCompatTextHelper_android_drawableBottom)) {
            this.mDrawableBottomTint = eyd3OXAZgV(context, OyIbF7L6XB, OooO0oO.OooO00o(R.styleable.AppCompatTextHelper_android_drawableBottom, 0));
        }
        if (OooO0oO.OooO0Oo(R.styleable.AppCompatTextHelper_android_drawableStart)) {
            this.mDrawableStartTint = eyd3OXAZgV(context, OyIbF7L6XB, OooO0oO.OooO00o(R.styleable.AppCompatTextHelper_android_drawableStart, 0));
        }
        if (OooO0oO.OooO0Oo(R.styleable.AppCompatTextHelper_android_drawableEnd)) {
            this.mDrawableEndTint = eyd3OXAZgV(context, OyIbF7L6XB, OooO0oO.OooO00o(R.styleable.AppCompatTextHelper_android_drawableEnd, 0));
        }
        OooO0oO.OooO0oo();
        boolean z3 = this.mView.getTransformationMethod() instanceof PasswordTransformationMethod;
        boolean z4 = true;
        if (OooO00o != -1) {
            oo000o OooO0o0 = oo000o.OooO0o0(context, OooO00o, R.styleable.TextAppearance);
            if (z3 || !OooO0o0.OooO0Oo(R.styleable.TextAppearance_textAllCaps)) {
                z2 = false;
                z = false;
            } else {
                z2 = OooO0o0.HISPj7KHQ7(R.styleable.TextAppearance_textAllCaps);
                z = true;
            }
            SJowARcXwM(context, OooO0o0);
            OooO0o0.OooO0oo();
        } else {
            z2 = false;
            z = false;
        }
        oo000o OooO0oO2 = oo000o.OooO0oO(context, attributeSet, R.styleable.TextAppearance, i, 0);
        if (z3 || !OooO0oO2.OooO0Oo(R.styleable.TextAppearance_textAllCaps)) {
            z4 = z;
        } else {
            z2 = OooO0oO2.HISPj7KHQ7(R.styleable.TextAppearance_textAllCaps);
        }
        if (OooO0oO2.OooO0Oo(R.styleable.TextAppearance_android_textSize) && OooO0oO2.DxDJysLV5r(R.styleable.TextAppearance_android_textSize) == 0) {
            this.mView.setTextSize(0, 0.0f);
        }
        SJowARcXwM(context, OooO0oO2);
        OooO0oO2.OooO0oo();
        if (!z3 && z4) {
            cWbN6pumKk(z2);
        }
        Typeface typeface = this.mFontTypeface;
        if (typeface != null) {
            this.mView.setTypeface(typeface, this.mStyle);
        }
        this.mAutoSizeTextHelper.cWbN6pumKk(attributeSet, i);
        if (this.mAutoSizeTextHelper.R7N8DF4OVS() != 0) {
            int[] BsUTWEAMAI = this.mAutoSizeTextHelper.BsUTWEAMAI();
            if (BsUTWEAMAI.length > 0) {
                if (((float) this.mView.getAutoSizeStepGranularity()) != -1.0f) {
                    this.mView.setAutoSizeTextTypeUniformWithConfiguration(this.mAutoSizeTextHelper.eyd3OXAZgV(), this.mAutoSizeTextHelper.Wja3o2vx62(), this.mAutoSizeTextHelper.DxDJysLV5r(), 0);
                } else {
                    this.mView.setAutoSizeTextTypeUniformWithPresetSizes(BsUTWEAMAI, 0);
                }
            }
        }
        oo000o OooO0o = oo000o.OooO0o(context, attributeSet, R.styleable.AppCompatTextView);
        int DxDJysLV5r = OooO0o.DxDJysLV5r(R.styleable.AppCompatTextView_firstBaselineToTopHeight);
        int DxDJysLV5r2 = OooO0o.DxDJysLV5r(R.styleable.AppCompatTextView_lastBaselineToBottomHeight);
        int DxDJysLV5r3 = OooO0o.DxDJysLV5r(R.styleable.AppCompatTextView_lineHeight);
        OooO0o.OooO0oo();
        if (DxDJysLV5r != -1) {
            cWbN6pumKk.HISPj7KHQ7(this.mView, DxDJysLV5r);
        }
        if (DxDJysLV5r2 != -1) {
            cWbN6pumKk.Wja3o2vx62(this.mView, DxDJysLV5r2);
        }
        if (DxDJysLV5r3 != -1) {
            cWbN6pumKk.eyd3OXAZgV(this.mView, DxDJysLV5r3);
        }
    }

    public final void HISPj7KHQ7(Drawable drawable, C0565o00o0O o00o0o) {
        if (drawable != null && o00o0o != null) {
            C0512OooO0oO.OooOO0(drawable, o00o0o, this.mView.getDrawableState());
        }
    }

    public final void R7N8DF4OVS(int i, Context context) {
        oo000o OooO0o0 = oo000o.OooO0o0(context, i, R.styleable.TextAppearance);
        if (OooO0o0.OooO0Oo(R.styleable.TextAppearance_textAllCaps)) {
            cWbN6pumKk(OooO0o0.HISPj7KHQ7(R.styleable.TextAppearance_textAllCaps));
        }
        if (OooO0o0.OooO0Oo(R.styleable.TextAppearance_android_textSize) && OooO0o0.DxDJysLV5r(R.styleable.TextAppearance_android_textSize) == 0) {
            this.mView.setTextSize(0, 0.0f);
        }
        SJowARcXwM(context, OooO0o0);
        OooO0o0.OooO0oo();
        Typeface typeface = this.mFontTypeface;
        if (typeface != null) {
            this.mView.setTypeface(typeface, this.mStyle);
        }
    }

    public final void SJowARcXwM(Context context, oo000o oo000o) {
        String OooO0O0;
        Typeface typeface;
        this.mStyle = oo000o.SJowARcXwM(R.styleable.TextAppearance_android_textStyle, this.mStyle);
        boolean z = true;
        if (oo000o.OooO0Oo(R.styleable.TextAppearance_android_fontFamily) || oo000o.OooO0Oo(R.styleable.TextAppearance_fontFamily)) {
            this.mFontTypeface = null;
            int i = oo000o.OooO0Oo(R.styleable.TextAppearance_fontFamily) ? R.styleable.TextAppearance_fontFamily : R.styleable.TextAppearance_android_fontFamily;
            if (!context.isRestricted()) {
                try {
                    Typeface cWbN6pumKk = oo000o.cWbN6pumKk(i, this.mStyle, new Wja3o2vx62(12, (Object) this, (Object) new WeakReference(this.mView)));
                    this.mFontTypeface = cWbN6pumKk;
                    if (cWbN6pumKk != null) {
                        z = false;
                    }
                    this.mAsyncFontPending = z;
                } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
                }
            }
            if (this.mFontTypeface == null && (OooO0O0 = oo000o.OooO0O0(i)) != null) {
                this.mFontTypeface = Typeface.create(OooO0O0, this.mStyle);
            }
        } else if (oo000o.OooO0Oo(R.styleable.TextAppearance_android_typeface)) {
            this.mAsyncFontPending = false;
            int SJowARcXwM = oo000o.SJowARcXwM(R.styleable.TextAppearance_android_typeface, 1);
            if (SJowARcXwM == 1) {
                typeface = Typeface.SANS_SERIF;
            } else if (SJowARcXwM == 2) {
                typeface = Typeface.SERIF;
            } else if (SJowARcXwM == 3) {
                typeface = Typeface.MONOSPACE;
            } else {
                return;
            }
            this.mFontTypeface = typeface;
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

    public final void cWbN6pumKk(boolean z) {
        this.mView.setAllCaps(z);
    }
}
