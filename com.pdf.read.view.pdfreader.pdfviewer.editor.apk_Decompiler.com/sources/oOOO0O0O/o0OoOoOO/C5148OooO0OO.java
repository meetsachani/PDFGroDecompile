package oOOO0O0O.o0OoOooO;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import oOOO0O0O.o0OoO000.C5011HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OoOooO.OooO0OO  reason: case insensitive filesystem */
public final class C5148OooO0OO {
    public static final C5163OyIbF7L6XB OooO0Oo = new C5163OyIbF7L6XB(0.5f);
    public C5168eyd3OXAZgV BsUTWEAMAI = new C5144HISPj7KHQ7(0.0f);
    public C5143DxDJysLV5r DxDJysLV5r = new C5146OooO00o();
    public C5143DxDJysLV5r HISPj7KHQ7 = new C5146OooO00o();
    public C5164R7N8DF4OVS OooO00o = new Object();
    public C5164R7N8DF4OVS OooO0O0 = new Object();
    public C5164R7N8DF4OVS OooO0OO = new Object();
    public C5164R7N8DF4OVS OyIbF7L6XB = new Object();
    public C5168eyd3OXAZgV R7N8DF4OVS = new C5144HISPj7KHQ7(0.0f);
    public C5168eyd3OXAZgV SJowARcXwM = new C5144HISPj7KHQ7(0.0f);
    public C5143DxDJysLV5r Wja3o2vx62 = new C5146OooO00o();
    public C5168eyd3OXAZgV cWbN6pumKk = new C5144HISPj7KHQ7(0.0f);
    public C5143DxDJysLV5r eyd3OXAZgV = new C5146OooO00o();

    public static C5147OooO0O0 HISPj7KHQ7(Context context, int i, int i2, C5168eyd3OXAZgV eyd3oxazgv) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
        if (i2 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i2);
        }
        TypedArray obtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(C5011HISPj7KHQ7.OooOo0);
        try {
            int i3 = obtainStyledAttributes.getInt(0, 0);
            int i4 = obtainStyledAttributes.getInt(3, i3);
            int i5 = obtainStyledAttributes.getInt(4, i3);
            int i6 = obtainStyledAttributes.getInt(2, i3);
            int i7 = obtainStyledAttributes.getInt(1, i3);
            C5168eyd3OXAZgV eyd3OXAZgV2 = eyd3OXAZgV(obtainStyledAttributes, 5, eyd3oxazgv);
            C5168eyd3OXAZgV eyd3OXAZgV3 = eyd3OXAZgV(obtainStyledAttributes, 8, eyd3OXAZgV2);
            C5168eyd3OXAZgV eyd3OXAZgV4 = eyd3OXAZgV(obtainStyledAttributes, 9, eyd3OXAZgV2);
            C5168eyd3OXAZgV eyd3OXAZgV5 = eyd3OXAZgV(obtainStyledAttributes, 7, eyd3OXAZgV2);
            C5168eyd3OXAZgV eyd3OXAZgV6 = eyd3OXAZgV(obtainStyledAttributes, 6, eyd3OXAZgV2);
            C5147OooO0O0 oooO0O0 = new C5147OooO0O0();
            oooO0O0.OooO0Oo(i4, eyd3OXAZgV3);
            oooO0O0.OooO0oo(i5, eyd3OXAZgV4);
            oooO0O0.OyIbF7L6XB(i6, eyd3OXAZgV5);
            oooO0O0.BsUTWEAMAI(i7, eyd3OXAZgV6);
            return oooO0O0;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static C5147OooO0O0 Wja3o2vx62(Context context, AttributeSet attributeSet, int i, int i2) {
        C5144HISPj7KHQ7 hISPj7KHQ7 = new C5144HISPj7KHQ7((float) 0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5011HISPj7KHQ7.OooOOO0, i, i2);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        return HISPj7KHQ7(context, resourceId, resourceId2, hISPj7KHQ7);
    }

    public static C5168eyd3OXAZgV eyd3OXAZgV(TypedArray typedArray, int i, C5168eyd3OXAZgV eyd3oxazgv) {
        TypedValue peekValue = typedArray.peekValue(i);
        if (peekValue == null) {
            return eyd3oxazgv;
        }
        int i2 = peekValue.type;
        return i2 == 5 ? new C5144HISPj7KHQ7((float) TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics())) : i2 == 6 ? new C5163OyIbF7L6XB(peekValue.getFraction(1.0f, 1.0f)) : eyd3oxazgv;
    }

    public final C5148OooO0OO BsUTWEAMAI(float f) {
        C5147OooO0O0 oooO0O0 = new C5147OooO0O0(this);
        oooO0O0.eyd3OXAZgV(f);
        return oooO0O0.HISPj7KHQ7();
    }

    public final boolean DxDJysLV5r(RectF rectF) {
        Class<C5164R7N8DF4OVS> cls = C5164R7N8DF4OVS.class;
        boolean z = this.OooO0OO.getClass().equals(cls) && this.OooO00o.getClass().equals(cls) && this.OyIbF7L6XB.getClass().equals(cls) && this.OooO0O0.getClass().equals(cls);
        float HISPj7KHQ72 = this.BsUTWEAMAI.HISPj7KHQ7(rectF);
        return z && ((this.R7N8DF4OVS.HISPj7KHQ7(rectF) > HISPj7KHQ72 ? 1 : (this.R7N8DF4OVS.HISPj7KHQ7(rectF) == HISPj7KHQ72 ? 0 : -1)) == 0 && (this.SJowARcXwM.HISPj7KHQ7(rectF) > HISPj7KHQ72 ? 1 : (this.SJowARcXwM.HISPj7KHQ7(rectF) == HISPj7KHQ72 ? 0 : -1)) == 0 && (this.cWbN6pumKk.HISPj7KHQ7(rectF) > HISPj7KHQ72 ? 1 : (this.cWbN6pumKk.HISPj7KHQ7(rectF) == HISPj7KHQ72 ? 0 : -1)) == 0) && ((this.Wja3o2vx62 instanceof C5146OooO00o) && (this.HISPj7KHQ7 instanceof C5146OooO00o) && (this.eyd3OXAZgV instanceof C5146OooO00o) && (this.DxDJysLV5r instanceof C5146OooO00o));
    }
}
