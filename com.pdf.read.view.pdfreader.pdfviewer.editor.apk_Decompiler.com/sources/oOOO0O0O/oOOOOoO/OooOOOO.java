package oOOO0O0O.OooOooo;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.RadioButton;
import oOOO0O0O.OooOoO.C0460HISPj7KHQ7;

public final class OooOOOO extends RadioButton {
    private final C0509OooO0Oo mCompoundButtonHelper;
    private final C0524OooOoO mTextHelper;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public OooOOOO(android.content.Context r2, android.util.AttributeSet r3) {
        /*
            r1 = this;
            int r0 = android.supportv1.v7.appcompat.R.attr.radioButtonStyle
            oOOO0O0O.OooOooo.o00Ooo.HISPj7KHQ7(r2)
            r1.<init>(r2, r3, r0)
            oOOO0O0O.OooOooo.OooO0Oo r2 = new oOOO0O0O.OooOooo.OooO0Oo
            r2.<init>(r1)
            r1.mCompoundButtonHelper = r2
            r2.DxDJysLV5r(r3, r0)
            oOOO0O0O.OooOooo.OooOoO r2 = new oOOO0O0O.OooOooo.OooOoO
            r2.<init>(r1)
            r1.mTextHelper = r2
            r2.DxDJysLV5r(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOooo.OooOOOO.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public int getCompoundPaddingLeft() {
        return super.getCompoundPaddingLeft();
    }

    public ColorStateList getSupportButtonTintList() {
        C0509OooO0Oo oooO0Oo = this.mCompoundButtonHelper;
        if (oooO0Oo != null) {
            return oooO0Oo.Wja3o2vx62();
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C0509OooO0Oo oooO0Oo = this.mCompoundButtonHelper;
        if (oooO0Oo != null) {
            return oooO0Oo.eyd3OXAZgV();
        }
        return null;
    }

    public void setButtonDrawable(int i) {
        setButtonDrawable(C0460HISPj7KHQ7.Wja3o2vx62(getContext(), i));
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C0509OooO0Oo oooO0Oo = this.mCompoundButtonHelper;
        if (oooO0Oo != null) {
            oooO0Oo.R7N8DF4OVS(colorStateList);
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C0509OooO0Oo oooO0Oo = this.mCompoundButtonHelper;
        if (oooO0Oo != null) {
            oooO0Oo.cWbN6pumKk(mode);
        }
    }

    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C0509OooO0Oo oooO0Oo = this.mCompoundButtonHelper;
        if (oooO0Oo != null) {
            oooO0Oo.BsUTWEAMAI();
        }
    }
}
