package oOOO0O0O.OooOooO;

import android.content.Context;
import android.view.ActionProvider;
import android.view.MenuItem;
import android.view.View;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import oOOO0O0O.OooOo0O.C0457Wja3o2vx62;
import oOOO0O0O.OooOo0O.C0458eyd3OXAZgV;

/* renamed from: oOOO0O0O.OooOooO.OooO0o0  reason: case insensitive filesystem */
public final class C0493OooO0o0 extends C0458eyd3OXAZgV implements ActionProvider.VisibilityListener {
    public final ActionProvider HISPj7KHQ7;
    public final /* synthetic */ C0492OooO0Oo Wja3o2vx62;
    public C0457Wja3o2vx62 eyd3OXAZgV;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0493OooO0o0(C0492OooO0Oo oooO0Oo, Context context, ActionProvider actionProvider) {
        super(context);
        this.Wja3o2vx62 = oooO0Oo;
        this.HISPj7KHQ7 = actionProvider;
    }

    public final void BsUTWEAMAI(eyd3OXAZgV eyd3oxazgv) {
        this.eyd3OXAZgV = eyd3oxazgv;
        this.HISPj7KHQ7.setVisibilityListener(this);
    }

    public final boolean HISPj7KHQ7() {
        return this.HISPj7KHQ7.isVisible();
    }

    public final View Wja3o2vx62(MenuItem menuItem) {
        return this.HISPj7KHQ7.onCreateActionView(menuItem);
    }

    public final boolean eyd3OXAZgV() {
        return this.HISPj7KHQ7.overridesItemVisibility();
    }

    public final void onActionProviderVisibilityChanged(boolean z) {
        C0457Wja3o2vx62 wja3o2vx62 = this.eyd3OXAZgV;
        if (wja3o2vx62 != null) {
            ((C0496OyIbF7L6XB) ((eyd3OXAZgV) wja3o2vx62).o0000OO).o0000OO0.OooOOO0();
        }
    }
}
