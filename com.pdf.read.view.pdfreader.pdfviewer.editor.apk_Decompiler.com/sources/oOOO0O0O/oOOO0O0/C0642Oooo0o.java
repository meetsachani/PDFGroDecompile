package oOOO0O0O.Oooo0o0;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.Wja3o2vx62;
import java.lang.ref.WeakReference;
import oOOO0O0O.Oooo.C0574OooO00o;
import oOOO0O0O.Oooo.C0583Wja3o2vx62;
import oOOO0O0O.Oooo.C0585eyd3OXAZgV;
import oOOO0O0O.OoooO00.C0744OooO0Oo;
import oOOO0O0O.OoooO00.OooO0O0;

/* renamed from: oOOO0O0O.Oooo0o0.Oooo0o  reason: case insensitive filesystem */
public final class C0642Oooo0o extends C0585eyd3OXAZgV implements OooO0O0 {
    private final Context mActionModeContext;
    private C0583Wja3o2vx62 mCallback;
    private WeakReference<View> mCustomView;
    private final C0744OooO0Oo mMenu;
    public final /* synthetic */ C0645Oooo0oo o0000OO0;

    public C0642Oooo0o(C0645Oooo0oo oooo0oo, Context context, OooOOO0 oooOOO0) {
        this.o0000OO0 = oooo0oo;
        this.mActionModeContext = context;
        this.mCallback = oooOOO0;
        C0744OooO0Oo oooO0Oo = new C0744OooO0Oo(context);
        oooO0Oo.OooOoO0();
        this.mMenu = oooO0Oo;
        oooO0Oo.OooOo(this);
    }

    public final CharSequence BsUTWEAMAI() {
        return this.o0000OO0.BsUTWEAMAI.getSubtitle();
    }

    public final MenuInflater DxDJysLV5r() {
        return new C0574OooO00o(this.mActionModeContext);
    }

    public final void HISPj7KHQ7() {
        C0645Oooo0oo oooo0oo = this.o0000OO0;
        if (oooo0oo.cWbN6pumKk == this) {
            if (oooo0oo.OooO0O0) {
                oooo0oo.SJowARcXwM = this;
                oooo0oo.OyIbF7L6XB = this.mCallback;
            } else {
                this.mCallback.Wja3o2vx62(this);
            }
            this.mCallback = null;
            oooo0oo.OooO(false);
            oooo0oo.BsUTWEAMAI.R7N8DF4OVS();
            oooo0oo.Wja3o2vx62.setHideOnContentScrollEnabled(oooo0oo.OooO0Oo);
            oooo0oo.cWbN6pumKk = null;
        }
    }

    public final void OooO(boolean z) {
        super.OooO(z);
        this.o0000OO0.BsUTWEAMAI.setTitleOptional(z);
    }

    public final void OooO00o() {
        if (this.o0000OO0.cWbN6pumKk == this) {
            this.mMenu.OooOooO();
            try {
                this.mCallback.DxDJysLV5r(this, this.mMenu);
            } finally {
                this.mMenu.OooOoo();
            }
        }
    }

    public final boolean OooO0O0() {
        return this.o0000OO0.BsUTWEAMAI.OyIbF7L6XB();
    }

    public final void OooO0OO(View view) {
        this.o0000OO0.BsUTWEAMAI.setCustomView(view);
        this.mCustomView = new WeakReference<>(view);
    }

    public final void OooO0Oo(int i) {
        OooO0o0(this.o0000OO0.HISPj7KHQ7.getResources().getString(i));
    }

    public final void OooO0o0(CharSequence charSequence) {
        this.o0000OO0.BsUTWEAMAI.setSubtitle(charSequence);
    }

    public final void OooO0oO(int i) {
        OooO0oo(this.o0000OO0.HISPj7KHQ7.getResources().getString(i));
    }

    public final void OooO0oo(CharSequence charSequence) {
        this.o0000OO0.BsUTWEAMAI.setTitle(charSequence);
    }

    public final boolean OooOO0() {
        this.mMenu.OooOooO();
        try {
            return this.mCallback.eyd3OXAZgV(this, this.mMenu);
        } finally {
            this.mMenu.OooOoo();
        }
    }

    public final boolean OooOO0o(C0744OooO0Oo oooO0Oo, MenuItem menuItem) {
        C0583Wja3o2vx62 wja3o2vx62 = this.mCallback;
        if (wja3o2vx62 != null) {
            return wja3o2vx62.HISPj7KHQ7(this, menuItem);
        }
        return false;
    }

    public final void R7N8DF4OVS(C0744OooO0Oo oooO0Oo) {
        if (this.mCallback != null) {
            OooO00o();
            Wja3o2vx62 wja3o2vx62 = this.o0000OO0.BsUTWEAMAI.o0000OOo;
            if (wja3o2vx62 != null) {
                wja3o2vx62.OooOOO();
            }
        }
    }

    public final CharSequence SJowARcXwM() {
        return this.o0000OO0.BsUTWEAMAI.getTitle();
    }

    public final View Wja3o2vx62() {
        WeakReference<View> weakReference = this.mCustomView;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final C0744OooO0Oo eyd3OXAZgV() {
        return this.mMenu;
    }
}
