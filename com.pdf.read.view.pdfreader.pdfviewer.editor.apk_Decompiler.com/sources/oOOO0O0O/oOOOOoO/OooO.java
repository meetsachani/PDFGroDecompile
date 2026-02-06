package oOOO0O0O.OooOooO;

import android.content.ComponentName;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;

public class OooO extends C0499Wja3o2vx62 implements Menu {
    public final MenuItem add(int i) {
        return OooOOoo(((C0500cWbN6pumKk) this.o0000OO).add(i));
    }

    public final int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr;
        MenuItem[] menuItemArr3 = menuItemArr2 != null ? new MenuItem[menuItemArr2.length] : null;
        int addIntentOptions = ((C0500cWbN6pumKk) this.o0000OO).addIntentOptions(i, i2, i3, componentName, intentArr, intent, i4, menuItemArr3);
        if (menuItemArr3 != null) {
            int length = menuItemArr3.length;
            for (int i5 = 0; i5 < length; i5++) {
                menuItemArr2[i5] = OooOOoo(menuItemArr3[i5]);
            }
        }
        return addIntentOptions;
    }

    public final SubMenu addSubMenu(int i) {
        return ((C0500cWbN6pumKk) this.o0000OO).addSubMenu(i);
    }

    public final void clear() {
        OooOo00();
        ((C0500cWbN6pumKk) this.o0000OO).clear();
    }

    public final void close() {
        ((C0500cWbN6pumKk) this.o0000OO).close();
    }

    public final MenuItem findItem(int i) {
        return OooOOoo(((C0500cWbN6pumKk) this.o0000OO).findItem(i));
    }

    public final MenuItem getItem(int i) {
        return OooOOoo(((C0500cWbN6pumKk) this.o0000OO).getItem(i));
    }

    public final boolean hasVisibleItems() {
        return ((C0500cWbN6pumKk) this.o0000OO).hasVisibleItems();
    }

    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return ((C0500cWbN6pumKk) this.o0000OO).isShortcutKey(i, keyEvent);
    }

    public final boolean performIdentifierAction(int i, int i2) {
        return ((C0500cWbN6pumKk) this.o0000OO).performIdentifierAction(i, i2);
    }

    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        return ((C0500cWbN6pumKk) this.o0000OO).performShortcut(i, keyEvent, i2);
    }

    public final void removeGroup(int i) {
        OooOo0(i);
        ((C0500cWbN6pumKk) this.o0000OO).removeGroup(i);
    }

    public final void removeItem(int i) {
        OooOo0O(i);
        ((C0500cWbN6pumKk) this.o0000OO).removeItem(i);
    }

    public final void setGroupCheckable(int i, boolean z, boolean z2) {
        ((C0500cWbN6pumKk) this.o0000OO).setGroupCheckable(i, z, z2);
    }

    public final void setGroupEnabled(int i, boolean z) {
        ((C0500cWbN6pumKk) this.o0000OO).setGroupEnabled(i, z);
    }

    public final void setGroupVisible(int i, boolean z) {
        ((C0500cWbN6pumKk) this.o0000OO).setGroupVisible(i, z);
    }

    public final void setQwertyMode(boolean z) {
        ((C0500cWbN6pumKk) this.o0000OO).setQwertyMode(z);
    }

    public final int size() {
        return ((C0500cWbN6pumKk) this.o0000OO).size();
    }

    public final MenuItem add(int i, int i2, int i3, int i4) {
        return OooOOoo(((C0500cWbN6pumKk) this.o0000OO).add(i, i2, i3, i4));
    }

    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return ((C0500cWbN6pumKk) this.o0000OO).addSubMenu(i, i2, i3, i4);
    }

    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return OooOOoo(((C0500cWbN6pumKk) this.o0000OO).add(i, i2, i3, charSequence));
    }

    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        return ((C0500cWbN6pumKk) this.o0000OO).addSubMenu(i, i2, i3, charSequence);
    }

    public final MenuItem add(CharSequence charSequence) {
        return OooOOoo(((C0500cWbN6pumKk) this.o0000OO).add(charSequence));
    }

    public final SubMenu addSubMenu(CharSequence charSequence) {
        return ((C0500cWbN6pumKk) this.o0000OO).addSubMenu(charSequence);
    }
}
