package oOOO0O0O.o0OoOoo0;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import oOOO0O0O.o0OoOooO.C5148OooO0OO;
import oOOO0O0O.o0OoOooO.C5159OooOOOO;

/* renamed from: oOOO0O0O.o0OoOoo0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C5140Wja3o2vx62 extends Drawable implements C5159OooOOOO {
    private C5139HISPj7KHQ7 drawableState;

    public C5140Wja3o2vx62(C5139HISPj7KHQ7 hISPj7KHQ7) {
        this.drawableState = hISPj7KHQ7;
    }

    public final void draw(Canvas canvas) {
        C5139HISPj7KHQ7 hISPj7KHQ7 = this.drawableState;
        if (hISPj7KHQ7.Wja3o2vx62) {
            hISPj7KHQ7.HISPj7KHQ7.draw(canvas);
        }
    }

    public final Drawable.ConstantState getConstantState() {
        return this.drawableState;
    }

    public final int getOpacity() {
        this.drawableState.HISPj7KHQ7.getClass();
        return -3;
    }

    public final boolean isStateful() {
        return true;
    }

    public final Drawable mutate() {
        this.drawableState = new C5139HISPj7KHQ7(this.drawableState);
        return this;
    }

    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.drawableState.HISPj7KHQ7.setBounds(rect);
    }

    public final boolean onStateChange(int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        if (this.drawableState.HISPj7KHQ7.setState(iArr)) {
            onStateChange = true;
        }
        boolean DxDJysLV5r = C5141eyd3OXAZgV.DxDJysLV5r(iArr);
        C5139HISPj7KHQ7 hISPj7KHQ7 = this.drawableState;
        if (hISPj7KHQ7.Wja3o2vx62 == DxDJysLV5r) {
            return onStateChange;
        }
        hISPj7KHQ7.Wja3o2vx62 = DxDJysLV5r;
        return true;
    }

    public final void setAlpha(int i) {
        this.drawableState.HISPj7KHQ7.setAlpha(i);
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        this.drawableState.HISPj7KHQ7.setColorFilter(colorFilter);
    }

    public final void setShapeAppearanceModel(C5148OooO0OO oooO0OO) {
        this.drawableState.HISPj7KHQ7.setShapeAppearanceModel(oooO0OO);
    }

    public final void setTint(int i) {
        this.drawableState.HISPj7KHQ7.setTint(i);
    }

    public final void setTintList(ColorStateList colorStateList) {
        this.drawableState.HISPj7KHQ7.setTintList(colorStateList);
    }

    public final void setTintMode(PorterDuff.Mode mode) {
        this.drawableState.HISPj7KHQ7.setTintMode(mode);
    }
}
