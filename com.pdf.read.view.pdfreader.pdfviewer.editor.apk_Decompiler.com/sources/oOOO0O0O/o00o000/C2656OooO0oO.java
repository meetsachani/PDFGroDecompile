package oOOO0O0O.o00o000;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* renamed from: oOOO0O0O.o00o000.OooO0oO  reason: case insensitive filesystem */
public final class C2656OooO0oO extends Drawable.ConstantState {
    private final Drawable.ConstantState mDelegateState;

    public C2656OooO0oO(Drawable.ConstantState constantState) {
        this.mDelegateState = constantState;
    }

    public final boolean canApplyTheme() {
        return this.mDelegateState.canApplyTheme();
    }

    public int getChangingConfigurations() {
        return this.mDelegateState.getChangingConfigurations();
    }

    public final Drawable newDrawable() {
        C2657OooO0oo oooO0oo = new C2657OooO0oo();
        oooO0oo.o0000OO = (VectorDrawable) this.mDelegateState.newDrawable();
        return oooO0oo;
    }

    public final Drawable newDrawable(Resources resources) {
        C2657OooO0oo oooO0oo = new C2657OooO0oo();
        oooO0oo.o0000OO = (VectorDrawable) this.mDelegateState.newDrawable(resources);
        return oooO0oo;
    }

    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        C2657OooO0oo oooO0oo = new C2657OooO0oo();
        oooO0oo.o0000OO = (VectorDrawable) this.mDelegateState.newDrawable(resources, theme);
        return oooO0oo;
    }
}
