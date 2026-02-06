package oOOO0O0O.OooOooO;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.OooOo0.C0450Wja3o2vx62;

/* renamed from: oOOO0O0O.OooOooO.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C0499Wja3o2vx62 extends C0501eyd3OXAZgV {
    private Map<C0496OyIbF7L6XB, MenuItem> mMenuItems;
    private Map<Object, SubMenu> mSubMenus;
    public final Context o0000OOO;

    public C0499Wja3o2vx62(Context context, Object obj) {
        super(obj);
        this.o0000OOO = context;
    }

    /* JADX WARNING: type inference failed for: r3v3, types: [java.lang.Object, oOOO0O0O.OooOooO.Wja3o2vx62, android.view.MenuItem] */
    public final MenuItem OooOOoo(MenuItem menuItem) {
        if (!(menuItem instanceof C0496OyIbF7L6XB)) {
            return menuItem;
        }
        C0496OyIbF7L6XB oyIbF7L6XB = (C0496OyIbF7L6XB) menuItem;
        if (this.mMenuItems == null) {
            this.mMenuItems = new C0450Wja3o2vx62();
        }
        MenuItem menuItem2 = this.mMenuItems.get(menuItem);
        if (menuItem2 != null) {
            return menuItem2;
        }
        ? wja3o2vx62 = new C0499Wja3o2vx62(this.o0000OOO, oyIbF7L6XB);
        this.mMenuItems.put(oyIbF7L6XB, wja3o2vx62);
        return wja3o2vx62;
    }

    public final void OooOo0(int i) {
        Map<C0496OyIbF7L6XB, MenuItem> map = this.mMenuItems;
        if (map != null) {
            Iterator<C0496OyIbF7L6XB> it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                if (i == it2.next().getGroupId()) {
                    it2.remove();
                }
            }
        }
    }

    public final void OooOo00() {
        Map<C0496OyIbF7L6XB, MenuItem> map = this.mMenuItems;
        if (map != null) {
            map.clear();
        }
        Map<Object, SubMenu> map2 = this.mSubMenus;
        if (map2 != null) {
            map2.clear();
        }
    }

    public final void OooOo0O(int i) {
        Map<C0496OyIbF7L6XB, MenuItem> map = this.mMenuItems;
        if (map != null) {
            Iterator<C0496OyIbF7L6XB> it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                if (i == it2.next().getItemId()) {
                    it2.remove();
                    return;
                }
            }
        }
    }
}
