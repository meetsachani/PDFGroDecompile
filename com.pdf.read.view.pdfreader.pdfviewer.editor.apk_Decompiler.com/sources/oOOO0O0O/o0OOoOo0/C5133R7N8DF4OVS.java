package oOOO0O0O.o0OoOoO0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import android.util.TypedValue;
import androidx.annotation.Nullable;
import oOOO0O0O.o000OOoO.C1445OooO0Oo;
import oOOO0O0O.o000OOoO.C1447OooO0oO;
import oOOO0O0O.o0OoO000.C5011HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;

/* renamed from: oOOO0O0O.o0OoOoO0.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C5133R7N8DF4OVS {
    private static final String TAG = "TextAppearance";
    private static final int TYPEFACE_MONOSPACE = 3;
    private static final int TYPEFACE_SANS = 1;
    private static final int TYPEFACE_SERIF = 2;
    public final float BsUTWEAMAI;
    public final int DxDJysLV5r;
    public final ColorStateList HISPj7KHQ7;
    public final float OyIbF7L6XB;
    public final float R7N8DF4OVS;
    public final boolean SJowARcXwM;
    public final String Wja3o2vx62;
    public final float cWbN6pumKk;
    public final int eyd3OXAZgV;
    /* access modifiers changed from: private */
    public Typeface font;
    private final int fontFamilyResourceId;
    /* access modifiers changed from: private */
    public boolean fontResolved = false;
    @Nullable
    private ColorStateList textColor;
    private float textSize;

    public C5133R7N8DF4OVS(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, C5011HISPj7KHQ7.OooOoO);
        this.textSize = obtainStyledAttributes.getDimension(0, 0.0f);
        this.textColor = C5137eyd3OXAZgV.HISPj7KHQ7(context, obtainStyledAttributes, 3);
        C5137eyd3OXAZgV.HISPj7KHQ7(context, obtainStyledAttributes, 4);
        C5137eyd3OXAZgV.HISPj7KHQ7(context, obtainStyledAttributes, 5);
        this.eyd3OXAZgV = obtainStyledAttributes.getInt(2, 0);
        this.DxDJysLV5r = obtainStyledAttributes.getInt(1, 1);
        int i2 = !obtainStyledAttributes.hasValue(12) ? 10 : 12;
        this.fontFamilyResourceId = obtainStyledAttributes.getResourceId(i2, 0);
        this.Wja3o2vx62 = obtainStyledAttributes.getString(i2);
        obtainStyledAttributes.getBoolean(14, false);
        this.HISPj7KHQ7 = C5137eyd3OXAZgV.HISPj7KHQ7(context, obtainStyledAttributes, 6);
        this.BsUTWEAMAI = obtainStyledAttributes.getFloat(7, 0.0f);
        this.R7N8DF4OVS = obtainStyledAttributes.getFloat(8, 0.0f);
        this.cWbN6pumKk = obtainStyledAttributes.getFloat(9, 0.0f);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(i, C5011HISPj7KHQ7.OooOOO);
        this.SJowARcXwM = obtainStyledAttributes2.hasValue(0);
        this.OyIbF7L6XB = obtainStyledAttributes2.getFloat(0, 0.0f);
        obtainStyledAttributes2.recycle();
    }

    public final Typeface BsUTWEAMAI() {
        DxDJysLV5r();
        return this.font;
    }

    public final void DxDJysLV5r() {
        String str;
        Typeface typeface = this.font;
        int i = this.eyd3OXAZgV;
        if (typeface == null && (str = this.Wja3o2vx62) != null) {
            this.font = Typeface.create(str, i);
        }
        if (this.font == null) {
            int i2 = this.DxDJysLV5r;
            if (i2 == 1) {
                this.font = Typeface.SANS_SERIF;
            } else if (i2 == 2) {
                this.font = Typeface.SERIF;
            } else if (i2 != 3) {
                this.font = Typeface.DEFAULT;
            } else {
                this.font = Typeface.MONOSPACE;
            }
            this.font = Typeface.create(this.font, i);
        }
    }

    public final void OooO00o(float f) {
        this.textSize = f;
    }

    public final boolean OooO0O0(Context context) {
        if (C5136cWbN6pumKk.HISPj7KHQ7()) {
            return true;
        }
        int i = this.fontFamilyResourceId;
        Typeface typeface = null;
        if (i != 0) {
            int i2 = C1447OooO0oO.HISPj7KHQ7;
            if (!context.isRestricted()) {
                typeface = C1447OooO0oO.eyd3OXAZgV(context, i, new TypedValue(), 0, (C1445OooO0Oo) null, false, true);
            }
        }
        return typeface != null;
    }

    public final void OooO0OO(Context context, TextPaint textPaint, C5134SJowARcXwM sJowARcXwM) {
        OooO0Oo(context, textPaint, sJowARcXwM);
        ColorStateList colorStateList = this.textColor;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        ColorStateList colorStateList2 = this.HISPj7KHQ7;
        textPaint.setShadowLayer(this.cWbN6pumKk, this.BsUTWEAMAI, this.R7N8DF4OVS, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public final void OooO0Oo(Context context, TextPaint textPaint, C5134SJowARcXwM sJowARcXwM) {
        if (OooO0O0(context)) {
            OooO0o0(context, textPaint, R7N8DF4OVS(context));
            return;
        }
        DxDJysLV5r();
        OooO0o0(context, textPaint, this.font);
        cWbN6pumKk(context, new C5130BsUTWEAMAI(this, context, textPaint, sJowARcXwM));
    }

    public final void OooO0o0(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface OooOo0o = C8258OooOO0.OooOo0o(context.getResources().getConfiguration(), typeface);
        if (OooOo0o != null) {
            typeface = OooOo0o;
        }
        textPaint.setTypeface(typeface);
        int i = (~typeface.getStyle()) & this.eyd3OXAZgV;
        textPaint.setFakeBoldText((i & 1) != 0);
        textPaint.setTextSkewX((i & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.textSize);
        if (this.SJowARcXwM) {
            textPaint.setLetterSpacing(this.OyIbF7L6XB);
        }
    }

    public final float OyIbF7L6XB() {
        return this.textSize;
    }

    public final Typeface R7N8DF4OVS(Context context) {
        if (this.fontResolved) {
            return this.font;
        }
        if (!context.isRestricted()) {
            try {
                Typeface Wja3o2vx622 = C1447OooO0oO.Wja3o2vx62(this.fontFamilyResourceId, context);
                this.font = Wja3o2vx622;
                if (Wja3o2vx622 != null) {
                    this.font = Typeface.create(Wja3o2vx622, this.eyd3OXAZgV);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e) {
                Log.d(TAG, "Error loading font " + this.Wja3o2vx62, e);
            }
        }
        DxDJysLV5r();
        this.fontResolved = true;
        return this.font;
    }

    public final ColorStateList SJowARcXwM() {
        return this.textColor;
    }

    public final void cWbN6pumKk(Context context, C5134SJowARcXwM sJowARcXwM) {
        if (OooO0O0(context)) {
            R7N8DF4OVS(context);
        } else {
            DxDJysLV5r();
        }
        int i = this.fontFamilyResourceId;
        if (i == 0) {
            this.fontResolved = true;
        }
        if (this.fontResolved) {
            sJowARcXwM.Wja3o2vx62(this.font, true);
            return;
        }
        try {
            C5131DxDJysLV5r dxDJysLV5r = new C5131DxDJysLV5r(this, sJowARcXwM);
            int i2 = C1447OooO0oO.HISPj7KHQ7;
            if (context.isRestricted()) {
                dxDJysLV5r.HISPj7KHQ7(-4);
                return;
            }
            C1447OooO0oO.eyd3OXAZgV(context, i, new TypedValue(), 0, dxDJysLV5r, false, false);
        } catch (Resources.NotFoundException unused) {
            this.fontResolved = true;
            sJowARcXwM.HISPj7KHQ7(1);
        } catch (Exception e) {
            Log.d(TAG, "Error loading font " + this.Wja3o2vx62, e);
            this.fontResolved = true;
            sJowARcXwM.HISPj7KHQ7(-3);
        }
    }
}
