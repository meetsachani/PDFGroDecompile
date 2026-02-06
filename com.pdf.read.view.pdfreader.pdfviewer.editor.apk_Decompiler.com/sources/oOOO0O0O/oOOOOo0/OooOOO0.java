package oOOO0O0O.OooOoO0;

import android.app.Dialog;
import android.os.Bundle;
import android.supportv1.v7.appcompat.R;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import oOOO0O0O.OooOo0O.C0454DxDJysLV5r;

public abstract class OooOOO0 extends Dialog implements SJowARcXwM {
    private OyIbF7L6XB mDelegate;
    private final C0454DxDJysLV5r mKeyDispatcher = new C0468OooOO0o((C0476cWbN6pumKk) this);

    public OooOOO0(ContextThemeWrapper contextThemeWrapper, int i) {
        super(contextThemeWrapper, Wja3o2vx62(contextThemeWrapper, i));
        HISPj7KHQ7().SJowARcXwM((Bundle) null);
        HISPj7KHQ7().eyd3OXAZgV();
    }

    public static int Wja3o2vx62(ContextThemeWrapper contextThemeWrapper, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    public final void DxDJysLV5r() {
        HISPj7KHQ7().OooO0OO(1);
    }

    public final OyIbF7L6XB HISPj7KHQ7() {
        if (this.mDelegate == null) {
            this.mDelegate = new OooOO0O(getContext(), getWindow(), this);
        }
        return this.mDelegate;
    }

    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        HISPj7KHQ7().Wja3o2vx62(view, layoutParams);
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        getWindow().getDecorView();
        C0454DxDJysLV5r dxDJysLV5r = this.mKeyDispatcher;
        if (dxDJysLV5r == null) {
            return false;
        }
        return dxDJysLV5r.superDispatchKeyEvent(keyEvent);
    }

    public final boolean eyd3OXAZgV(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public final View findViewById(int i) {
        OooOO0O oooOO0O = (OooOO0O) HISPj7KHQ7();
        oooOO0O.OooOOOO();
        return oooOO0O.o000O000.findViewById(i);
    }

    public final void invalidateOptionsMenu() {
        HISPj7KHQ7().R7N8DF4OVS();
    }

    public void onCreate(Bundle bundle) {
        HISPj7KHQ7().BsUTWEAMAI();
        super.onCreate(bundle);
        HISPj7KHQ7().SJowARcXwM(bundle);
    }

    public final void onStop() {
        super.onStop();
        HISPj7KHQ7().OooO0O0();
    }

    public final void setContentView(int i) {
        HISPj7KHQ7().OooO0Oo(i);
    }

    public final void setTitle(int i) {
        super.setTitle(i);
        HISPj7KHQ7().OooO0oO(getContext().getString(i));
    }

    public final void setContentView(View view) {
        HISPj7KHQ7().OooO0o0(view);
    }

    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        HISPj7KHQ7().OooO0oO(charSequence);
    }

    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        HISPj7KHQ7().OooO0o(view, layoutParams);
    }
}
