package oOOO0O0O.o0OoOOoO;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import androidx.annotation.NonNull;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o0OoO000.C5011HISPj7KHQ7;
import oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV;
import oOOO0O0O.o0OoOooO.C5144HISPj7KHQ7;
import oOOO0O0O.o0OoOooO.C5148OooO0OO;
import oOOO0O0O.o0OoOooO.C5165SJowARcXwM;

/* renamed from: oOOO0O0O.o0OoOOoO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C5064HISPj7KHQ7 {
    private final ColorStateList backgroundColor;
    @NonNull
    private final Rect insets;
    private final C5148OooO0OO itemShape;
    private final ColorStateList strokeColor;
    private final int strokeWidth;
    private final ColorStateList textColor;

    public C5064HISPj7KHQ7(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i, C5148OooO0OO oooO0OO, Rect rect) {
        eyd3OXAZgV.OooO0O0(rect.left);
        eyd3OXAZgV.OooO0O0(rect.top);
        eyd3OXAZgV.OooO0O0(rect.right);
        eyd3OXAZgV.OooO0O0(rect.bottom);
        this.insets = rect;
        this.textColor = colorStateList2;
        this.backgroundColor = colorStateList;
        this.strokeColor = colorStateList3;
        this.strokeWidth = i;
        this.itemShape = oooO0OO;
    }

    public static C5064HISPj7KHQ7 HISPj7KHQ7(int i, Context context) {
        eyd3OXAZgV.OooO00o(i != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, C5011HISPj7KHQ7.OooO);
        Rect rect = new Rect(obtainStyledAttributes.getDimensionPixelOffset(0, 0), obtainStyledAttributes.getDimensionPixelOffset(2, 0), obtainStyledAttributes.getDimensionPixelOffset(1, 0), obtainStyledAttributes.getDimensionPixelOffset(3, 0));
        ColorStateList HISPj7KHQ7 = C5137eyd3OXAZgV.HISPj7KHQ7(context, obtainStyledAttributes, 4);
        ColorStateList HISPj7KHQ72 = C5137eyd3OXAZgV.HISPj7KHQ7(context, obtainStyledAttributes, 9);
        ColorStateList HISPj7KHQ73 = C5137eyd3OXAZgV.HISPj7KHQ7(context, obtainStyledAttributes, 7);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(8, 0);
        C5148OooO0OO HISPj7KHQ74 = C5148OooO0OO.HISPj7KHQ7(context, obtainStyledAttributes.getResourceId(5, 0), obtainStyledAttributes.getResourceId(6, 0), new C5144HISPj7KHQ7((float) 0)).HISPj7KHQ7();
        obtainStyledAttributes.recycle();
        return new C5064HISPj7KHQ7(HISPj7KHQ7, HISPj7KHQ72, HISPj7KHQ73, dimensionPixelSize, HISPj7KHQ74, rect);
    }

    public final void DxDJysLV5r(TextView textView) {
        C5165SJowARcXwM sJowARcXwM = new C5165SJowARcXwM();
        C5165SJowARcXwM sJowARcXwM2 = new C5165SJowARcXwM();
        sJowARcXwM.setShapeAppearanceModel(this.itemShape);
        sJowARcXwM2.setShapeAppearanceModel(this.itemShape);
        sJowARcXwM.OooOo0(this.backgroundColor);
        ColorStateList colorStateList = this.strokeColor;
        sJowARcXwM.OooOoo0((float) this.strokeWidth);
        sJowARcXwM.OooOoOO(colorStateList);
        textView.setTextColor(this.textColor);
        RippleDrawable rippleDrawable = new RippleDrawable(this.textColor.withAlpha(30), sJowARcXwM, sJowARcXwM2);
        Rect rect = this.insets;
        InsetDrawable insetDrawable = new InsetDrawable(rippleDrawable, rect.left, rect.top, rect.right, rect.bottom);
        int i = C1550OoooOo0.HISPj7KHQ7;
        textView.setBackground(insetDrawable);
    }

    public final int Wja3o2vx62() {
        return this.insets.bottom;
    }

    public final int eyd3OXAZgV() {
        return this.insets.top;
    }
}
