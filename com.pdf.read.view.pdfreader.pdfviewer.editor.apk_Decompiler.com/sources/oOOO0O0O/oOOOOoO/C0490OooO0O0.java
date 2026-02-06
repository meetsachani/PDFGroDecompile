package oOOO0O0O.OooOooO;

import android.view.MenuItem;

/* renamed from: oOOO0O0O.OooOooO.OooO0O0  reason: case insensitive filesystem */
public final class C0490OooO0O0 extends C0501eyd3OXAZgV implements MenuItem.OnActionExpandListener {
    public final /* synthetic */ C0492OooO0Oo o0000OOO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0490OooO0O0(C0492OooO0Oo oooO0Oo, MenuItem.OnActionExpandListener onActionExpandListener) {
        super((Object) onActionExpandListener);
        this.o0000OOO = oooO0Oo;
    }

    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return ((MenuItem.OnActionExpandListener) this.o0000OO).onMenuItemActionCollapse(this.o0000OOO.OooOOoo(menuItem));
    }

    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        return ((MenuItem.OnActionExpandListener) this.o0000OO).onMenuItemActionExpand(this.o0000OOO.OooOOoo(menuItem));
    }
}
