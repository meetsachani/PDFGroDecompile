package oOOO0O0O.OooOooO;

import android.view.MenuItem;

/* renamed from: oOOO0O0O.OooOooO.OooO0OO  reason: case insensitive filesystem */
public final class C0491OooO0OO extends C0501eyd3OXAZgV implements MenuItem.OnMenuItemClickListener {
    public final /* synthetic */ C0492OooO0Oo o0000OOO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0491OooO0OO(C0492OooO0Oo oooO0Oo, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        super((Object) onMenuItemClickListener);
        this.o0000OOO = oooO0Oo;
    }

    public final boolean onMenuItemClick(MenuItem menuItem) {
        return ((MenuItem.OnMenuItemClickListener) this.o0000OO).onMenuItemClick(this.o0000OOO.OooOOoo(menuItem));
    }
}
