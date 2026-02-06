package oOOO0O0O.OoooO00;

import android.content.Context;
import android.view.ActionProvider;
import android.view.MenuItem;
import android.view.View;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import oOOO0O0O.o000Oooo.C1507BsUTWEAMAI;
import oOOO0O0O.o000Oooo.C1508DxDJysLV5r;

/* renamed from: oOOO0O0O.OoooO00.OooO0oO  reason: case insensitive filesystem */
public final class C0746OooO0oO extends C1507BsUTWEAMAI implements ActionProvider.VisibilityListener {
    public final /* synthetic */ OooOO0O HISPj7KHQ7;
    /* access modifiers changed from: private */
    public final ActionProvider mInner;
    private C1508DxDJysLV5r mListener;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0746OooO0oO(OooOO0O oooOO0O, Context context, ActionProvider actionProvider) {
        super(context);
        this.HISPj7KHQ7 = oooOO0O;
        this.mInner = actionProvider;
    }

    public final void BsUTWEAMAI(C0754OooOo0O oooOo0O) {
        ActionProvider actionProvider = this.mInner;
        this.HISPj7KHQ7.getClass();
        actionProvider.onPrepareSubMenu(oooOo0O);
    }

    public final boolean DxDJysLV5r() {
        return this.mInner.onPerformDefaultAction();
    }

    public final boolean HISPj7KHQ7() {
        return this.mInner.hasSubMenu();
    }

    public final void OyIbF7L6XB(eyd3OXAZgV eyd3oxazgv) {
        this.mListener = eyd3oxazgv;
        this.mInner.setVisibilityListener(this);
    }

    public final boolean R7N8DF4OVS() {
        return this.mInner.overridesItemVisibility();
    }

    public final boolean Wja3o2vx62() {
        return this.mInner.isVisible();
    }

    public final View eyd3OXAZgV(MenuItem menuItem) {
        return this.mInner.onCreateActionView(menuItem);
    }

    public final void onActionProviderVisibilityChanged(boolean z) {
        C1508DxDJysLV5r dxDJysLV5r = this.mListener;
        if (dxDJysLV5r != null) {
            ((OooO0o) ((eyd3OXAZgV) dxDJysLV5r).o0000OO).o0000OO0.OooOOOo();
        }
    }
}
