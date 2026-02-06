package oOOO0O0O.OoooO00;

import android.content.Context;
import android.view.MenuItem;
import oOOO0O0O.OoooOo0.C0787OooOOo;
import oOOO0O0O.o000Oo0o.C1454Wja3o2vx62;

public abstract class eyd3OXAZgV {
    private C0787OooOOo mMenuItems;
    private C0787OooOOo mSubMenus;
    public final Context o0000OO0;

    public eyd3OXAZgV(Context context) {
        this.o0000OO0 = context;
    }

    public final void BsUTWEAMAI(int i) {
        if (this.mMenuItems != null) {
            int i2 = 0;
            while (i2 < this.mMenuItems.size()) {
                if (((C1454Wja3o2vx62) this.mMenuItems.SJowARcXwM(i2)).getGroupId() == i) {
                    this.mMenuItems.OooO00o(i2);
                    i2--;
                }
                i2++;
            }
        }
    }

    public final void DxDJysLV5r() {
        C0787OooOOo oooOOo = this.mMenuItems;
        if (oooOOo != null) {
            oooOOo.clear();
        }
        C0787OooOOo oooOOo2 = this.mSubMenus;
        if (oooOOo2 != null) {
            oooOOo2.clear();
        }
    }

    public final void R7N8DF4OVS(int i) {
        if (this.mMenuItems != null) {
            for (int i2 = 0; i2 < this.mMenuItems.size(); i2++) {
                if (((C1454Wja3o2vx62) this.mMenuItems.SJowARcXwM(i2)).getItemId() == i) {
                    this.mMenuItems.OooO00o(i2);
                    return;
                }
            }
        }
    }

    public final MenuItem eyd3OXAZgV(MenuItem menuItem) {
        if (!(menuItem instanceof C1454Wja3o2vx62)) {
            return menuItem;
        }
        C1454Wja3o2vx62 wja3o2vx62 = (C1454Wja3o2vx62) menuItem;
        if (this.mMenuItems == null) {
            this.mMenuItems = new C0787OooOOo();
        }
        MenuItem menuItem2 = (MenuItem) this.mMenuItems.get(wja3o2vx62);
        if (menuItem2 != null) {
            return menuItem2;
        }
        OooOO0O oooOO0O = new OooOO0O(this.o0000OO0, wja3o2vx62);
        this.mMenuItems.put(wja3o2vx62, oooOO0O);
        return oooOO0O;
    }
}
