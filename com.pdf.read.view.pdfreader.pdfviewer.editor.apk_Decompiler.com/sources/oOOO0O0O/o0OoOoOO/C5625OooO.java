package oOOO0O0O.o0oOoOoo;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.annotation.Nullable;
import oOOO0O0O.o000Oo00.Wja3o2vx62;
import oOOO0O0O.o000Oooo.C1550OoooOo0;

/* renamed from: oOOO0O0O.o0oOoOoo.OooO  reason: case insensitive filesystem */
public final class C5625OooO extends ArrayAdapter {
    public final /* synthetic */ C5634OooOO0 o0000OO0;
    @Nullable
    private ColorStateList pressedRippleColor;
    @Nullable
    private ColorStateList selectedItemRippleOverlaidColor;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5625OooO(C5634OooOO0 oooOO0, Context context, int i, String[] strArr) {
        super(context, i, strArr);
        this.o0000OO0 = oooOO0;
        HISPj7KHQ7();
    }

    public final void HISPj7KHQ7() {
        ColorStateList colorStateList;
        C5634OooOO0 oooOO0 = this.o0000OO0;
        ColorStateList colorStateList2 = null;
        if (!(oooOO0.simpleItemSelectedRippleColor != null)) {
            colorStateList = null;
        } else {
            int[] iArr = {16842919};
            colorStateList = new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{oooOO0.simpleItemSelectedRippleColor.getColorForState(iArr, 0), 0});
        }
        this.pressedRippleColor = colorStateList;
        if (!(oooOO0.simpleItemSelectedColor == 0 || oooOO0.simpleItemSelectedRippleColor == null)) {
            int[] iArr2 = {16843623, -16842919};
            int[] iArr3 = {16842913, -16842919};
            colorStateList2 = new ColorStateList(new int[][]{iArr3, iArr2, new int[0]}, new int[]{Wja3o2vx62.eyd3OXAZgV(oooOO0.simpleItemSelectedRippleColor.getColorForState(iArr3, 0), oooOO0.simpleItemSelectedColor), Wja3o2vx62.eyd3OXAZgV(oooOO0.simpleItemSelectedRippleColor.getColorForState(iArr2, 0), oooOO0.simpleItemSelectedColor), oooOO0.simpleItemSelectedColor});
        }
        this.selectedItemRippleOverlaidColor = colorStateList2;
    }

    public final View getView(int i, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i, view, viewGroup);
        if (view2 instanceof TextView) {
            TextView textView = (TextView) view2;
            C5634OooOO0 oooOO0 = this.o0000OO0;
            RippleDrawable rippleDrawable = null;
            if (oooOO0.getText().toString().contentEquals(textView.getText()) && oooOO0.simpleItemSelectedColor != 0) {
                ColorDrawable colorDrawable = new ColorDrawable(oooOO0.simpleItemSelectedColor);
                if (this.pressedRippleColor != null) {
                    colorDrawable.setTintList(this.selectedItemRippleOverlaidColor);
                    rippleDrawable = new RippleDrawable(this.pressedRippleColor, colorDrawable, (Drawable) null);
                } else {
                    rippleDrawable = colorDrawable;
                }
            }
            int i2 = C1550OoooOo0.HISPj7KHQ7;
            textView.setBackground(rippleDrawable);
        }
        return view2;
    }
}
