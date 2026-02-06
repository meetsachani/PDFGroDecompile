package oOOO0O0O.OoooO00;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.OoooO00.OooOo0O  reason: case insensitive filesystem */
public class C0754OooOo0O extends C0744OooO0Oo implements SubMenu {
    private OooO0o mItem;
    private C0744OooO0Oo mParentMenu;

    public C0754OooOo0O(Context context, C0744OooO0Oo oooO0Oo, OooO0o oooO0o) {
        super(context);
        this.mParentMenu = oooO0Oo;
        this.mItem = oooO0o;
    }

    public final C0744OooO0Oo OooO() {
        return this.mParentMenu.OooO();
    }

    public final String OooO0Oo() {
        OooO0o oooO0o = this.mItem;
        int itemId = oooO0o != null ? oooO0o.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return C2371HISPj7KHQ7.cWbN6pumKk(itemId, "android:menu:actionviewstates:");
    }

    public final boolean OooOO0o() {
        return this.mParentMenu.OooOO0o();
    }

    public final boolean OooOOO() {
        return this.mParentMenu.OooOOO();
    }

    public final boolean OooOOO0() {
        return this.mParentMenu.OooOOO0();
    }

    public final void OooOo(OooO0O0 oooO0O0) {
        throw null;
    }

    public final C0744OooO0Oo OooOooo() {
        return this.mParentMenu;
    }

    public final boolean R7N8DF4OVS(OooO0o oooO0o) {
        return this.mParentMenu.R7N8DF4OVS(oooO0o);
    }

    public final boolean SJowARcXwM(OooO0o oooO0o) {
        return this.mParentMenu.SJowARcXwM(oooO0o);
    }

    public final boolean cWbN6pumKk(C0744OooO0Oo oooO0Oo, MenuItem menuItem) {
        return super.cWbN6pumKk(oooO0Oo, menuItem) || this.mParentMenu.cWbN6pumKk(oooO0Oo, menuItem);
    }

    public final MenuItem getItem() {
        return this.mItem;
    }

    public final void setGroupDividerEnabled(boolean z) {
        this.mParentMenu.setGroupDividerEnabled(z);
    }

    public final SubMenu setHeaderIcon(Drawable drawable) {
        OooOoOO(0, (CharSequence) null, 0, drawable, (View) null);
        return this;
    }

    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        OooOoOO(0, charSequence, 0, (Drawable) null, (View) null);
        return this;
    }

    public final SubMenu setHeaderView(View view) {
        OooOoOO(0, (CharSequence) null, 0, (Drawable) null, view);
        return this;
    }

    public final SubMenu setIcon(Drawable drawable) {
        this.mItem.setIcon(drawable);
        return this;
    }

    public final void setQwertyMode(boolean z) {
        this.mParentMenu.setQwertyMode(z);
    }

    public final SubMenu setHeaderIcon(int i) {
        OooOoOO(0, (CharSequence) null, i, (Drawable) null, (View) null);
        return this;
    }

    public final SubMenu setHeaderTitle(int i) {
        OooOoOO(i, (CharSequence) null, 0, (Drawable) null, (View) null);
        return this;
    }

    public final SubMenu setIcon(int i) {
        this.mItem.setIcon(i);
        return this;
    }
}
