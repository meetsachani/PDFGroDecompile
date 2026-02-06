package oOOO0O0O.OoooO00;

import android.view.MenuItem;

public final class OooOO0 implements MenuItem.OnMenuItemClickListener {
    private final MenuItem.OnMenuItemClickListener mObject;
    public final /* synthetic */ OooOO0O o0000OO0;

    public OooOO0(OooOO0O oooOO0O, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.o0000OO0 = oooOO0O;
        this.mObject = onMenuItemClickListener;
    }

    public final boolean onMenuItemClick(MenuItem menuItem) {
        return this.mObject.onMenuItemClick(this.o0000OO0.eyd3OXAZgV(menuItem));
    }
}
