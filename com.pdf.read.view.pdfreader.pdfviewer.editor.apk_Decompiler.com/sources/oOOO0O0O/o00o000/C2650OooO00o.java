package oOOO0O0O.o00o000;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.util.AttributeSet;
import oOOO0O0O.o000OOoO.C1448OooO0oo;
import oOOO0O0O.o000OOoO.DxDJysLV5r;
import oOOO0O0O.o000Oo00.R7N8DF4OVS;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: oOOO0O0O.o00o000.OooO00o  reason: case insensitive filesystem */
public final class C2650OooO00o extends C2653OooO0Oo {
    public DxDJysLV5r BsUTWEAMAI;
    public float OooO00o = 0.0f;
    public float OooO0O0 = 1.0f;
    public float OooO0OO = 0.0f;
    public Paint.Cap OooO0Oo = Paint.Cap.BUTT;
    public float OooO0o = 4.0f;
    public Paint.Join OooO0o0 = Paint.Join.MITER;
    public float OyIbF7L6XB = 1.0f;
    public float R7N8DF4OVS = 0.0f;
    public float SJowARcXwM = 1.0f;
    public DxDJysLV5r cWbN6pumKk;
    private int[] mThemeAttrs;

    public C2650OooO00o(C2650OooO00o oooO00o) {
        super(oooO00o);
        this.mThemeAttrs = oooO00o.mThemeAttrs;
        this.BsUTWEAMAI = oooO00o.BsUTWEAMAI;
        this.R7N8DF4OVS = oooO00o.R7N8DF4OVS;
        this.SJowARcXwM = oooO00o.SJowARcXwM;
        this.cWbN6pumKk = oooO00o.cWbN6pumKk;
        this.eyd3OXAZgV = oooO00o.eyd3OXAZgV;
        this.OyIbF7L6XB = oooO00o.OyIbF7L6XB;
        this.OooO00o = oooO00o.OooO00o;
        this.OooO0O0 = oooO00o.OooO0O0;
        this.OooO0OO = oooO00o.OooO0OO;
        this.OooO0Oo = oooO00o.OooO0Oo;
        this.OooO0o0 = oooO00o.OooO0o0;
        this.OooO0o = oooO00o.OooO0o;
    }

    public final boolean HISPj7KHQ7() {
        return this.cWbN6pumKk.BsUTWEAMAI() || this.BsUTWEAMAI.BsUTWEAMAI();
    }

    public final boolean Wja3o2vx62(int[] iArr) {
        return this.BsUTWEAMAI.R7N8DF4OVS(iArr) | this.cWbN6pumKk.R7N8DF4OVS(iArr);
    }

    public final void eyd3OXAZgV(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        TypedArray BsUTWEAMAI2 = C1448OooO0oo.BsUTWEAMAI(resources, theme, attributeSet, C2649HISPj7KHQ7.eyd3OXAZgV);
        this.mThemeAttrs = null;
        if (C1448OooO0oo.DxDJysLV5r(xmlPullParser, "pathData")) {
            String string = BsUTWEAMAI2.getString(0);
            if (string != null) {
                this.Wja3o2vx62 = string;
            }
            String string2 = BsUTWEAMAI2.getString(2);
            if (string2 != null) {
                this.HISPj7KHQ7 = R7N8DF4OVS.Wja3o2vx62(string2);
            }
            this.cWbN6pumKk = C1448OooO0oo.eyd3OXAZgV(BsUTWEAMAI2, xmlPullParser, theme, "fillColor", 1);
            float f = this.OyIbF7L6XB;
            if (C1448OooO0oo.DxDJysLV5r(xmlPullParser, "fillAlpha")) {
                f = BsUTWEAMAI2.getFloat(12, f);
            }
            this.OyIbF7L6XB = f;
            int i = -1;
            int i2 = !C1448OooO0oo.DxDJysLV5r(xmlPullParser, "strokeLineCap") ? -1 : BsUTWEAMAI2.getInt(8, -1);
            Paint.Cap cap = this.OooO0Oo;
            if (i2 == 0) {
                cap = Paint.Cap.BUTT;
            } else if (i2 == 1) {
                cap = Paint.Cap.ROUND;
            } else if (i2 == 2) {
                cap = Paint.Cap.SQUARE;
            }
            this.OooO0Oo = cap;
            if (C1448OooO0oo.DxDJysLV5r(xmlPullParser, "strokeLineJoin")) {
                i = BsUTWEAMAI2.getInt(9, -1);
            }
            Paint.Join join = this.OooO0o0;
            if (i == 0) {
                join = Paint.Join.MITER;
            } else if (i == 1) {
                join = Paint.Join.ROUND;
            } else if (i == 2) {
                join = Paint.Join.BEVEL;
            }
            this.OooO0o0 = join;
            float f2 = this.OooO0o;
            if (C1448OooO0oo.DxDJysLV5r(xmlPullParser, "strokeMiterLimit")) {
                f2 = BsUTWEAMAI2.getFloat(10, f2);
            }
            this.OooO0o = f2;
            this.BsUTWEAMAI = C1448OooO0oo.eyd3OXAZgV(BsUTWEAMAI2, xmlPullParser, theme, "strokeColor", 3);
            float f3 = this.SJowARcXwM;
            if (C1448OooO0oo.DxDJysLV5r(xmlPullParser, "strokeAlpha")) {
                f3 = BsUTWEAMAI2.getFloat(11, f3);
            }
            this.SJowARcXwM = f3;
            float f4 = this.R7N8DF4OVS;
            if (C1448OooO0oo.DxDJysLV5r(xmlPullParser, "strokeWidth")) {
                f4 = BsUTWEAMAI2.getFloat(4, f4);
            }
            this.R7N8DF4OVS = f4;
            float f5 = this.OooO0O0;
            if (C1448OooO0oo.DxDJysLV5r(xmlPullParser, "trimPathEnd")) {
                f5 = BsUTWEAMAI2.getFloat(6, f5);
            }
            this.OooO0O0 = f5;
            float f6 = this.OooO0OO;
            if (C1448OooO0oo.DxDJysLV5r(xmlPullParser, "trimPathOffset")) {
                f6 = BsUTWEAMAI2.getFloat(7, f6);
            }
            this.OooO0OO = f6;
            float f7 = this.OooO00o;
            if (C1448OooO0oo.DxDJysLV5r(xmlPullParser, "trimPathStart")) {
                f7 = BsUTWEAMAI2.getFloat(5, f7);
            }
            this.OooO00o = f7;
            int i3 = this.eyd3OXAZgV;
            if (C1448OooO0oo.DxDJysLV5r(xmlPullParser, "fillType")) {
                i3 = BsUTWEAMAI2.getInt(13, i3);
            }
            this.eyd3OXAZgV = i3;
        }
        BsUTWEAMAI2.recycle();
    }

    public float getFillAlpha() {
        return this.OyIbF7L6XB;
    }

    public int getFillColor() {
        return this.cWbN6pumKk.Wja3o2vx62();
    }

    public float getStrokeAlpha() {
        return this.SJowARcXwM;
    }

    public int getStrokeColor() {
        return this.BsUTWEAMAI.Wja3o2vx62();
    }

    public float getStrokeWidth() {
        return this.R7N8DF4OVS;
    }

    public float getTrimPathEnd() {
        return this.OooO0O0;
    }

    public float getTrimPathOffset() {
        return this.OooO0OO;
    }

    public float getTrimPathStart() {
        return this.OooO00o;
    }

    public void setFillAlpha(float f) {
        this.OyIbF7L6XB = f;
    }

    public void setFillColor(int i) {
        this.cWbN6pumKk.cWbN6pumKk(i);
    }

    public void setStrokeAlpha(float f) {
        this.SJowARcXwM = f;
    }

    public void setStrokeColor(int i) {
        this.BsUTWEAMAI.cWbN6pumKk(i);
    }

    public void setStrokeWidth(float f) {
        this.R7N8DF4OVS = f;
    }

    public void setTrimPathEnd(float f) {
        this.OooO0O0 = f;
    }

    public void setTrimPathOffset(float f) {
        this.OooO0OO = f;
    }

    public void setTrimPathStart(float f) {
        this.OooO00o = f;
    }
}
