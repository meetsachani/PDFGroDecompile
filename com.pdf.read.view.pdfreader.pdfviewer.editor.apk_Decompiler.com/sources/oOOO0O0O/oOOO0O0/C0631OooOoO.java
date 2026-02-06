package oOOO0O0O.Oooo0o0;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.cWbN6pumKk;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.savedstate.HISPj7KHQ7;
import oOOO0O0O.Oooo.C0583Wja3o2vx62;
import oOOO0O0O.Oooo.C0585eyd3OXAZgV;
import oOOO0O0O.Oooo000.C0590OooO0oo;
import oOOO0O0O.o000Oooo.OooOO0O;

/* renamed from: oOOO0O0O.Oooo0o0.OooOoO  reason: case insensitive filesystem */
public abstract class C0631OooOoO extends C0590OooO0oo implements OooO0O0 {
    private C0621OooO0oO mDelegate;
    private final OooOO0O mKeyDispatcher;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0631OooOoO(android.content.Context r5, int r6) {
        /*
            r4 = this;
            r0 = 1
            r1 = 2130969058(0x7f0401e2, float:1.7546787E38)
            if (r6 != 0) goto L_0x0015
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            android.content.res.Resources$Theme r3 = r5.getTheme()
            r3.resolveAttribute(r1, r2, r0)
            int r2 = r2.resourceId
            goto L_0x0016
        L_0x0015:
            r2 = r6
        L_0x0016:
            r4.<init>(r5, r2)
            oOOO0O0O.Oooo0o0.OooOoO0 r2 = new oOOO0O0O.Oooo0o0.OooOoO0
            r2.<init>(r4)
            r4.mKeyDispatcher = r2
            oOOO0O0O.Oooo0o0.OooO0oO r2 = r4.DxDJysLV5r()
            if (r6 != 0) goto L_0x0034
            android.util.TypedValue r6 = new android.util.TypedValue
            r6.<init>()
            android.content.res.Resources$Theme r5 = r5.getTheme()
            r5.resolveAttribute(r1, r6, r0)
            int r6 = r6.resourceId
        L_0x0034:
            r2.OooOOo(r6)
            r2.OooO0o()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.Oooo0o0.C0631OooOoO.<init>(android.content.Context, int):void");
    }

    public final void BsUTWEAMAI() {
        ViewTreeLifecycleOwner.set(getWindow().getDecorView(), this);
        HISPj7KHQ7.Wja3o2vx62(getWindow().getDecorView(), this);
        cWbN6pumKk.eyd3OXAZgV(getWindow().getDecorView(), this);
    }

    public final C0621OooO0oO DxDJysLV5r() {
        if (this.mDelegate == null) {
            OooO0o oooO0o = C0621OooO0oO.o0000OO0;
            this.mDelegate = new OooOo(getContext(), getWindow(), this, this);
        }
        return this.mDelegate;
    }

    public final boolean R7N8DF4OVS(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        DxDJysLV5r().eyd3OXAZgV(view, layoutParams);
    }

    public void dismiss() {
        super.dismiss();
        DxDJysLV5r().OooO0oO();
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        getWindow().getDecorView();
        OooOO0O oooOO0O = this.mKeyDispatcher;
        if (oooOO0O == null) {
            return false;
        }
        return oooOO0O.superDispatchKeyEvent(keyEvent);
    }

    public final View findViewById(int i) {
        OooOo oooOo = (OooOo) DxDJysLV5r();
        oooOo.Oooo000();
        return oooOo.o0000OOo.findViewById(i);
    }

    public final void invalidateOptionsMenu() {
        DxDJysLV5r().OooO0OO();
    }

    public void onCreate(Bundle bundle) {
        DxDJysLV5r().OooO0O0();
        super.onCreate(bundle);
        DxDJysLV5r().OooO0o();
    }

    public final void onStop() {
        super.onStop();
        OooOo oooOo = (OooOo) DxDJysLV5r();
        oooOo.Oooo0O0();
        C0618HISPj7KHQ7 hISPj7KHQ7 = oooOo.o0000Oo;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.OooO0o(false);
        }
    }

    public final void onSupportActionModeFinished(C0585eyd3OXAZgV eyd3oxazgv) {
    }

    public final void onSupportActionModeStarted(C0585eyd3OXAZgV eyd3oxazgv) {
    }

    public final C0585eyd3OXAZgV onWindowStartingSupportActionMode(C0583Wja3o2vx62 wja3o2vx62) {
        return null;
    }

    public void setContentView(int i) {
        BsUTWEAMAI();
        DxDJysLV5r().OooOOO0(i);
    }

    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        DxDJysLV5r().OooOOoo(charSequence);
    }

    public void setContentView(View view) {
        BsUTWEAMAI();
        DxDJysLV5r().OooOOO(view);
    }

    public final void setTitle(int i) {
        super.setTitle(i);
        DxDJysLV5r().OooOOoo(getContext().getString(i));
    }

    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        BsUTWEAMAI();
        DxDJysLV5r().OooOOOO(view, layoutParams);
    }
}
