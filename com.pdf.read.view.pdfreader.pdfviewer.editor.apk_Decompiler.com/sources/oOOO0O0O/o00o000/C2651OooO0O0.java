package oOOO0O0O.o00o000;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.util.AttributeSet;
import java.util.ArrayList;
import oOOO0O0O.OoooOo0.C0798eyd3OXAZgV;
import oOOO0O0O.o000OOoO.C1448OooO0oo;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: oOOO0O0O.o00o000.OooO0O0  reason: case insensitive filesystem */
public final class C2651OooO0O0 extends C2652OooO0OO {
    public final int BsUTWEAMAI;
    public final Matrix DxDJysLV5r;
    public final Matrix HISPj7KHQ7;
    public final ArrayList Wja3o2vx62;
    public float eyd3OXAZgV;
    private String mGroupName;
    private float mPivotX;
    private float mPivotY;
    private float mScaleX;
    private float mScaleY;
    private int[] mThemeAttrs;
    private float mTranslateX;
    private float mTranslateY;

    public C2651OooO0O0() {
        this.HISPj7KHQ7 = new Matrix();
        this.Wja3o2vx62 = new ArrayList();
        this.eyd3OXAZgV = 0.0f;
        this.mPivotX = 0.0f;
        this.mPivotY = 0.0f;
        this.mScaleX = 1.0f;
        this.mScaleY = 1.0f;
        this.mTranslateX = 0.0f;
        this.mTranslateY = 0.0f;
        this.DxDJysLV5r = new Matrix();
        this.mGroupName = null;
    }

    public final void DxDJysLV5r() {
        Matrix matrix = this.DxDJysLV5r;
        matrix.reset();
        matrix.postTranslate(-this.mPivotX, -this.mPivotY);
        matrix.postScale(this.mScaleX, this.mScaleY);
        matrix.postRotate(this.eyd3OXAZgV, 0.0f, 0.0f);
        matrix.postTranslate(this.mTranslateX + this.mPivotX, this.mTranslateY + this.mPivotY);
    }

    public final boolean HISPj7KHQ7() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Wja3o2vx62;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((C2652OooO0OO) arrayList.get(i)).HISPj7KHQ7()) {
                return true;
            }
            i++;
        }
    }

    public final boolean Wja3o2vx62(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.Wja3o2vx62;
            if (i >= arrayList.size()) {
                return z;
            }
            z |= ((C2652OooO0OO) arrayList.get(i)).Wja3o2vx62(iArr);
            i++;
        }
    }

    public final void eyd3OXAZgV(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        TypedArray BsUTWEAMAI2 = C1448OooO0oo.BsUTWEAMAI(resources, theme, attributeSet, C2649HISPj7KHQ7.Wja3o2vx62);
        this.mThemeAttrs = null;
        float f = this.eyd3OXAZgV;
        if (C1448OooO0oo.DxDJysLV5r(xmlPullParser, "rotation")) {
            f = BsUTWEAMAI2.getFloat(5, f);
        }
        this.eyd3OXAZgV = f;
        this.mPivotX = BsUTWEAMAI2.getFloat(1, this.mPivotX);
        this.mPivotY = BsUTWEAMAI2.getFloat(2, this.mPivotY);
        float f2 = this.mScaleX;
        if (C1448OooO0oo.DxDJysLV5r(xmlPullParser, "scaleX")) {
            f2 = BsUTWEAMAI2.getFloat(3, f2);
        }
        this.mScaleX = f2;
        float f3 = this.mScaleY;
        if (C1448OooO0oo.DxDJysLV5r(xmlPullParser, "scaleY")) {
            f3 = BsUTWEAMAI2.getFloat(4, f3);
        }
        this.mScaleY = f3;
        float f4 = this.mTranslateX;
        if (C1448OooO0oo.DxDJysLV5r(xmlPullParser, "translateX")) {
            f4 = BsUTWEAMAI2.getFloat(6, f4);
        }
        this.mTranslateX = f4;
        float f5 = this.mTranslateY;
        if (C1448OooO0oo.DxDJysLV5r(xmlPullParser, "translateY")) {
            f5 = BsUTWEAMAI2.getFloat(7, f5);
        }
        this.mTranslateY = f5;
        String string = BsUTWEAMAI2.getString(0);
        if (string != null) {
            this.mGroupName = string;
        }
        DxDJysLV5r();
        BsUTWEAMAI2.recycle();
    }

    public String getGroupName() {
        return this.mGroupName;
    }

    public Matrix getLocalMatrix() {
        return this.DxDJysLV5r;
    }

    public float getPivotX() {
        return this.mPivotX;
    }

    public float getPivotY() {
        return this.mPivotY;
    }

    public float getRotation() {
        return this.eyd3OXAZgV;
    }

    public float getScaleX() {
        return this.mScaleX;
    }

    public float getScaleY() {
        return this.mScaleY;
    }

    public float getTranslateX() {
        return this.mTranslateX;
    }

    public float getTranslateY() {
        return this.mTranslateY;
    }

    public void setPivotX(float f) {
        if (f != this.mPivotX) {
            this.mPivotX = f;
            DxDJysLV5r();
        }
    }

    public void setPivotY(float f) {
        if (f != this.mPivotY) {
            this.mPivotY = f;
            DxDJysLV5r();
        }
    }

    public void setRotation(float f) {
        if (f != this.eyd3OXAZgV) {
            this.eyd3OXAZgV = f;
            DxDJysLV5r();
        }
    }

    public void setScaleX(float f) {
        if (f != this.mScaleX) {
            this.mScaleX = f;
            DxDJysLV5r();
        }
    }

    public void setScaleY(float f) {
        if (f != this.mScaleY) {
            this.mScaleY = f;
            DxDJysLV5r();
        }
    }

    public void setTranslateX(float f) {
        if (f != this.mTranslateX) {
            this.mTranslateX = f;
            DxDJysLV5r();
        }
    }

    public void setTranslateY(float f) {
        if (f != this.mTranslateY) {
            this.mTranslateY = f;
            DxDJysLV5r();
        }
    }

    public C2651OooO0O0(C2651OooO0O0 oooO0O0, C0798eyd3OXAZgV eyd3oxazgv) {
        C2653OooO0Oo oooO0Oo;
        this.HISPj7KHQ7 = new Matrix();
        this.Wja3o2vx62 = new ArrayList();
        this.eyd3OXAZgV = 0.0f;
        this.mPivotX = 0.0f;
        this.mPivotY = 0.0f;
        this.mScaleX = 1.0f;
        this.mScaleY = 1.0f;
        this.mTranslateX = 0.0f;
        this.mTranslateY = 0.0f;
        Matrix matrix = new Matrix();
        this.DxDJysLV5r = matrix;
        this.mGroupName = null;
        this.eyd3OXAZgV = oooO0O0.eyd3OXAZgV;
        this.mPivotX = oooO0O0.mPivotX;
        this.mPivotY = oooO0O0.mPivotY;
        this.mScaleX = oooO0O0.mScaleX;
        this.mScaleY = oooO0O0.mScaleY;
        this.mTranslateX = oooO0O0.mTranslateX;
        this.mTranslateY = oooO0O0.mTranslateY;
        this.mThemeAttrs = oooO0O0.mThemeAttrs;
        String str = oooO0O0.mGroupName;
        this.mGroupName = str;
        this.BsUTWEAMAI = oooO0O0.BsUTWEAMAI;
        if (str != null) {
            eyd3oxazgv.put(str, this);
        }
        matrix.set(oooO0O0.DxDJysLV5r);
        ArrayList arrayList = oooO0O0.Wja3o2vx62;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof C2651OooO0O0) {
                this.Wja3o2vx62.add(new C2651OooO0O0((C2651OooO0O0) obj, eyd3oxazgv));
            } else {
                if (obj instanceof C2650OooO00o) {
                    oooO0Oo = new C2650OooO00o((C2650OooO00o) obj);
                } else if (obj instanceof C2658OyIbF7L6XB) {
                    oooO0Oo = new C2653OooO0Oo((C2658OyIbF7L6XB) obj);
                } else {
                    throw new IllegalStateException("Unknown object in the tree!");
                }
                this.Wja3o2vx62.add(oooO0Oo);
                String str2 = oooO0Oo.Wja3o2vx62;
                if (str2 != null) {
                    eyd3oxazgv.put(str2, oooO0Oo);
                }
            }
        }
    }
}
