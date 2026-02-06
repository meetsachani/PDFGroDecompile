package oOOO0O0O.o00o000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* renamed from: oOOO0O0O.o00o000.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C2659R7N8DF4OVS extends Drawable.ConstantState {
    private final Drawable.ConstantState mDelegateState;

    public C2659R7N8DF4OVS(Drawable.ConstantState constantState) {
        this.mDelegateState = constantState;
    }

    public final boolean canApplyTheme() {
        return this.mDelegateState.canApplyTheme();
    }

    public final int getChangingConfigurations() {
        return this.mDelegateState.getChangingConfigurations();
    }

    public final Drawable newDrawable() {
        C2662cWbN6pumKk cwbn6pumkk = new C2662cWbN6pumKk((Context) null);
        Drawable newDrawable = this.mDelegateState.newDrawable();
        cwbn6pumkk.o0000OO = newDrawable;
        newDrawable.setCallback(cwbn6pumkk.o0000OOo);
        return cwbn6pumkk;
    }

    public final Drawable newDrawable(Resources resources) {
        C2662cWbN6pumKk cwbn6pumkk = new C2662cWbN6pumKk((Context) null);
        Drawable newDrawable = this.mDelegateState.newDrawable(resources);
        cwbn6pumkk.o0000OO = newDrawable;
        newDrawable.setCallback(cwbn6pumkk.o0000OOo);
        return cwbn6pumkk;
    }

    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        C2662cWbN6pumKk cwbn6pumkk = new C2662cWbN6pumKk((Context) null);
        Drawable newDrawable = this.mDelegateState.newDrawable(resources, theme);
        cwbn6pumkk.o0000OO = newDrawable;
        newDrawable.setCallback(cwbn6pumkk.o0000OOo);
        return cwbn6pumkk;
    }
}
