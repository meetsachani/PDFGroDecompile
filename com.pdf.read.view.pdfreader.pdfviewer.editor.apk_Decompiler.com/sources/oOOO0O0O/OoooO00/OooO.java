package oOOO0O0O.OoooO00;

import android.view.MenuItem;

public final class OooO implements MenuItem.OnActionExpandListener {
    private final MenuItem.OnActionExpandListener mObject;
    public final /* synthetic */ OooOO0O o0000OO0;

    public OooO(OooOO0O oooOO0O, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.o0000OO0 = oooOO0O;
        this.mObject = onActionExpandListener;
    }

    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return this.mObject.onMenuItemActionCollapse(this.o0000OO0.eyd3OXAZgV(menuItem));
    }

    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        return this.mObject.onMenuItemActionExpand(this.o0000OO0.eyd3OXAZgV(menuItem));
    }
}
