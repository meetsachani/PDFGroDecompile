package oOOO0O0O.OoooO00;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import oOOO0O0O.o000Oo0o.C1453HISPj7KHQ7;

/* renamed from: oOOO0O0O.OoooO00.OooOOoo  reason: case insensitive filesystem */
public class C0752OooOOoo extends eyd3OXAZgV implements Menu {
    private final C1453HISPj7KHQ7 mWrappedObject;

    public C0752OooOOoo(Context context, C1453HISPj7KHQ7 hISPj7KHQ7) {
        super(context);
        if (hISPj7KHQ7 != null) {
            this.mWrappedObject = hISPj7KHQ7;
            return;
        }
        throw new IllegalArgumentException("Wrapped Object can not be null.");
    }

    public final MenuItem add(CharSequence charSequence) {
        return eyd3OXAZgV(((C0744OooO0Oo) this.mWrappedObject).add(charSequence));
    }

    public final int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr;
        MenuItem[] menuItemArr3 = menuItemArr2 != null ? new MenuItem[menuItemArr2.length] : null;
        int addIntentOptions = ((C0744OooO0Oo) this.mWrappedObject).addIntentOptions(i, i2, i3, componentName, intentArr, intent, i4, menuItemArr3);
        if (menuItemArr3 != null) {
            int length = menuItemArr3.length;
            for (int i5 = 0; i5 < length; i5++) {
                menuItemArr2[i5] = eyd3OXAZgV(menuItemArr3[i5]);
            }
        }
        return addIntentOptions;
    }

    public final SubMenu addSubMenu(CharSequence charSequence) {
        return ((C0744OooO0Oo) this.mWrappedObject).addSubMenu(charSequence);
    }

    public final void clear() {
        DxDJysLV5r();
        ((C0744OooO0Oo) this.mWrappedObject).clear();
    }

    public final void close() {
        ((C0744OooO0Oo) this.mWrappedObject).close();
    }

    public final MenuItem findItem(int i) {
        return eyd3OXAZgV(((C0744OooO0Oo) this.mWrappedObject).findItem(i));
    }

    public final MenuItem getItem(int i) {
        return eyd3OXAZgV(((C0744OooO0Oo) this.mWrappedObject).getItem(i));
    }

    public final boolean hasVisibleItems() {
        return ((C0744OooO0Oo) this.mWrappedObject).hasVisibleItems();
    }

    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return ((C0744OooO0Oo) this.mWrappedObject).isShortcutKey(i, keyEvent);
    }

    public final boolean performIdentifierAction(int i, int i2) {
        return ((C0744OooO0Oo) this.mWrappedObject).performIdentifierAction(i, i2);
    }

    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        return ((C0744OooO0Oo) this.mWrappedObject).performShortcut(i, keyEvent, i2);
    }

    public final void removeGroup(int i) {
        BsUTWEAMAI(i);
        ((C0744OooO0Oo) this.mWrappedObject).removeGroup(i);
    }

    public final void removeItem(int i) {
        R7N8DF4OVS(i);
        ((C0744OooO0Oo) this.mWrappedObject).removeItem(i);
    }

    public final void setGroupCheckable(int i, boolean z, boolean z2) {
        ((C0744OooO0Oo) this.mWrappedObject).setGroupCheckable(i, z, z2);
    }

    public final void setGroupEnabled(int i, boolean z) {
        ((C0744OooO0Oo) this.mWrappedObject).setGroupEnabled(i, z);
    }

    public final void setGroupVisible(int i, boolean z) {
        ((C0744OooO0Oo) this.mWrappedObject).setGroupVisible(i, z);
    }

    public final void setQwertyMode(boolean z) {
        this.mWrappedObject.setQwertyMode(z);
    }

    public final int size() {
        return ((C0744OooO0Oo) this.mWrappedObject).size();
    }

    public final MenuItem add(int i) {
        return eyd3OXAZgV(((C0744OooO0Oo) this.mWrappedObject).add(i));
    }

    public final SubMenu addSubMenu(int i) {
        return ((C0744OooO0Oo) this.mWrappedObject).addSubMenu(i);
    }

    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return eyd3OXAZgV(((C0744OooO0Oo) this.mWrappedObject).add(i, i2, i3, charSequence));
    }

    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        return this.mWrappedObject.addSubMenu(i, i2, i3, charSequence);
    }

    public final MenuItem add(int i, int i2, int i3, int i4) {
        return eyd3OXAZgV(((C0744OooO0Oo) this.mWrappedObject).add(i, i2, i3, i4));
    }

    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return ((C0744OooO0Oo) this.mWrappedObject).addSubMenu(i, i2, i3, i4);
    }
}
