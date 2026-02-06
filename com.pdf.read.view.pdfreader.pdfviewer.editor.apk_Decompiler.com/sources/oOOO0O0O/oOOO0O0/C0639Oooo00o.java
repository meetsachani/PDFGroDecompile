package oOOO0O0O.Oooo0o0;

import android.content.Context;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import oOOO0O0O.OooOO0.C0404OooO0Oo;
import oOOO0O0O.OoooO0.C0735o0000oO;
import oOOO0O0O.OoooO0.o000OO;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.Oooo0o0.Oooo00o  reason: case insensitive filesystem */
public final class C0639Oooo00o extends C0618HISPj7KHQ7 {
    public boolean DxDJysLV5r;
    public final o000OO HISPj7KHQ7;
    public final Window.Callback Wja3o2vx62;
    public final Oooo000 eyd3OXAZgV;
    private boolean mLastMenuVisibility;
    private boolean mMenuCallbackSet;
    private final C0735o0000oO mMenuClicker;
    private final Runnable mMenuInvalidator = new C0404OooO0Oo((Object) this, 6);
    private ArrayList<Object> mMenuVisibilityListeners = new ArrayList<>();

    public C0639Oooo00o(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        Oooo000 oooo000 = new Oooo000(this);
        this.mMenuClicker = oooo000;
        toolbar.getClass();
        o000OO o000oo = new o000OO(toolbar, false);
        this.HISPj7KHQ7 = o000oo;
        callback.getClass();
        this.Wja3o2vx62 = callback;
        o000oo.eyd3OXAZgV = callback;
        toolbar.setOnMenuItemClickListener(oooo000);
        o000oo.SJowARcXwM(charSequence);
        this.eyd3OXAZgV = new Oooo000(this);
    }

    public final Context BsUTWEAMAI() {
        return this.HISPj7KHQ7.HISPj7KHQ7.getContext();
    }

    public final int DxDJysLV5r() {
        return this.HISPj7KHQ7.HISPj7KHQ7();
    }

    public final boolean HISPj7KHQ7() {
        ActionMenuView actionMenuView = this.HISPj7KHQ7.HISPj7KHQ7.o0000OO0;
        return actionMenuView != null && actionMenuView.OooO0o();
    }

    public final Menu OooO() {
        boolean z = this.mMenuCallbackSet;
        o000OO o000oo = this.HISPj7KHQ7;
        if (!z) {
            o000oo.HISPj7KHQ7.OooOOo0(new C0638Oooo00O(this), new Oooo000(this));
            this.mMenuCallbackSet = true;
        }
        return o000oo.HISPj7KHQ7.getMenu();
    }

    public final boolean OooO00o(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            OooO0O0();
        }
        return true;
    }

    public final boolean OooO0O0() {
        return this.HISPj7KHQ7.HISPj7KHQ7.OooOo0();
    }

    public final void OooO0OO(boolean z) {
    }

    public final void OooO0Oo(boolean z) {
        o000OO o000oo = this.HISPj7KHQ7;
        o000oo.eyd3OXAZgV((o000oo.HISPj7KHQ7() & -5) | 4);
    }

    public final void OooO0o(boolean z) {
    }

    public final void OooO0o0() {
        o000OO o000oo = this.HISPj7KHQ7;
        o000oo.eyd3OXAZgV((o000oo.HISPj7KHQ7() & -17) | 16);
    }

    public final void OooO0oO(CharSequence charSequence) {
        this.HISPj7KHQ7.SJowARcXwM(charSequence);
    }

    public final boolean OyIbF7L6XB(int i, KeyEvent keyEvent) {
        Menu OooO = OooO();
        if (OooO == null) {
            return false;
        }
        boolean z = true;
        if (KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() == 1) {
            z = false;
        }
        OooO.setQwertyMode(z);
        return OooO.performShortcut(i, keyEvent, 0);
    }

    public final boolean R7N8DF4OVS() {
        o000OO o000oo = this.HISPj7KHQ7;
        o000oo.HISPj7KHQ7.removeCallbacks(this.mMenuInvalidator);
        Toolbar toolbar = o000oo.HISPj7KHQ7;
        Runnable runnable = this.mMenuInvalidator;
        int i = C1550OoooOo0.HISPj7KHQ7;
        toolbar.postOnAnimation(runnable);
        return true;
    }

    public final void SJowARcXwM() {
        this.HISPj7KHQ7.HISPj7KHQ7.removeCallbacks(this.mMenuInvalidator);
    }

    public final boolean Wja3o2vx62() {
        o000OO o000oo = this.HISPj7KHQ7;
        if (!o000oo.HISPj7KHQ7.OooO0o0()) {
            return false;
        }
        o000oo.HISPj7KHQ7.DxDJysLV5r();
        return true;
    }

    public final void cWbN6pumKk() {
    }

    public final void eyd3OXAZgV(boolean z) {
        if (z != this.mLastMenuVisibility) {
            this.mLastMenuVisibility = z;
            if (this.mMenuVisibilityListeners.size() > 0) {
                C2371HISPj7KHQ7.OooOo00(this.mMenuVisibilityListeners.get(0));
                throw null;
            }
        }
    }
}
