package oOOO0O0O.OooOooO;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class OooOO0O extends C0500cWbN6pumKk implements SubMenu {
    private C0496OyIbF7L6XB mItem;
    private C0500cWbN6pumKk mParentMenu;

    public OooOO0O(Context context, C0500cWbN6pumKk cwbn6pumkk, C0496OyIbF7L6XB oyIbF7L6XB) {
        super(context);
        this.mParentMenu = cwbn6pumkk;
        this.mItem = oyIbF7L6XB;
    }

    public final boolean BsUTWEAMAI(C0496OyIbF7L6XB oyIbF7L6XB) {
        return this.mParentMenu.BsUTWEAMAI(oyIbF7L6XB);
    }

    public final C0500cWbN6pumKk OooO() {
        return this.mParentMenu.OooO();
    }

    public final String OooO0O0() {
        C0496OyIbF7L6XB oyIbF7L6XB = this.mItem;
        int itemId = oyIbF7L6XB != null ? oyIbF7L6XB.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return C2371HISPj7KHQ7.cWbN6pumKk(itemId, "android:menu:actionviewstates:");
    }

    public final boolean OooOO0O() {
        return this.mParentMenu.OooOO0O();
    }

    public final void OooOOoo(C0497R7N8DF4OVS r7n8df4ovs) {
        throw null;
    }

    public final C0500cWbN6pumKk OooOoO() {
        return this.mParentMenu;
    }

    public final boolean R7N8DF4OVS(C0500cWbN6pumKk cwbn6pumkk, MenuItem menuItem) {
        return super.R7N8DF4OVS(cwbn6pumkk, menuItem) || this.mParentMenu.R7N8DF4OVS(cwbn6pumkk, menuItem);
    }

    public final boolean cWbN6pumKk(C0496OyIbF7L6XB oyIbF7L6XB) {
        return this.mParentMenu.cWbN6pumKk(oyIbF7L6XB);
    }

    public final MenuItem getItem() {
        return this.mItem;
    }

    public final void setGroupDividerEnabled(boolean z) {
        this.mParentMenu.setGroupDividerEnabled(z);
    }

    public final SubMenu setHeaderIcon(int i) {
        OooOo0O(0, (CharSequence) null, i, (Drawable) null, (View) null);
        return this;
    }

    public final SubMenu setHeaderTitle(int i) {
        OooOo0O(i, (CharSequence) null, 0, (Drawable) null, (View) null);
        return this;
    }

    public final SubMenu setHeaderView(View view) {
        OooOo0O(0, (CharSequence) null, 0, (Drawable) null, view);
        return this;
    }

    public final SubMenu setIcon(int i) {
        this.mItem.setIcon(i);
        return this;
    }

    public final void setQwertyMode(boolean z) {
        this.mParentMenu.setQwertyMode(z);
    }

    public final SubMenu setHeaderIcon(Drawable drawable) {
        OooOo0O(0, (CharSequence) null, 0, drawable, (View) null);
        return this;
    }

    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        OooOo0O(0, charSequence, 0, (Drawable) null, (View) null);
        return this;
    }

    public final SubMenu setIcon(Drawable drawable) {
        this.mItem.setIcon(drawable);
        return this;
    }
}
