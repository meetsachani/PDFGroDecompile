package oOOO0O0O.o0000Oo;

import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import androidx.compose.ui.platform.actionmodecallback.MenuItemOption;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o00000OO.DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000Oo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C1218eyd3OXAZgV {
    private final Function0<Unit> onActionModeDestroy;
    private Function0<Unit> onCopyRequested = null;
    private Function0<Unit> onCutRequested = null;
    private Function0<Unit> onPasteRequested = null;
    private Function0<Unit> onSelectAllRequested = null;
    private DxDJysLV5r rect;

    public C1218eyd3OXAZgV(Function0 function0) {
        DxDJysLV5r HISPj7KHQ7 = DxDJysLV5r.Zero;
        C8255OooO0o0.OooOOO0(HISPj7KHQ7, "rect");
        this.onActionModeDestroy = function0;
        this.rect = HISPj7KHQ7;
    }

    public static void HISPj7KHQ7(Menu menu, MenuItemOption menuItemOption) {
        C8255OooO0o0.OooOOO0(menu, "menu");
        C8255OooO0o0.OooOOO0(menuItemOption, "item");
        menu.add(0, menuItemOption.getId(), menuItemOption.getOrder(), menuItemOption.getTitleResource()).setShowAsAction(1);
    }

    public static void Wja3o2vx62(Menu menu, MenuItemOption menuItemOption, Function0 function0) {
        if (function0 != null && menu.findItem(menuItemOption.getId()) == null) {
            HISPj7KHQ7(menu, menuItemOption);
        } else if (function0 == null && menu.findItem(menuItemOption.getId()) != null) {
            menu.removeItem(menuItemOption.getId());
        }
    }

    public final void BsUTWEAMAI(ActionMode actionMode, Menu menu) {
        if (menu == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        } else if (actionMode != null) {
            if (this.onCopyRequested != null) {
                HISPj7KHQ7(menu, MenuItemOption.Copy);
            }
            if (this.onPasteRequested != null) {
                HISPj7KHQ7(menu, MenuItemOption.Paste);
            }
            if (this.onCutRequested != null) {
                HISPj7KHQ7(menu, MenuItemOption.Cut);
            }
            if (this.onSelectAllRequested != null) {
                HISPj7KHQ7(menu, MenuItemOption.SelectAll);
            }
        } else {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
    }

    public final boolean DxDJysLV5r(ActionMode actionMode, MenuItem menuItem) {
        C8255OooO0o0.OooOO0(menuItem);
        int itemId = menuItem.getItemId();
        if (itemId == MenuItemOption.Copy.getId()) {
            Function0<Unit> function0 = this.onCopyRequested;
            if (function0 != null) {
                function0.invoke();
            }
        } else if (itemId == MenuItemOption.Paste.getId()) {
            Function0<Unit> function02 = this.onPasteRequested;
            if (function02 != null) {
                function02.invoke();
            }
        } else if (itemId == MenuItemOption.Cut.getId()) {
            Function0<Unit> function03 = this.onCutRequested;
            if (function03 != null) {
                function03.invoke();
            }
        } else if (itemId != MenuItemOption.SelectAll.getId()) {
            return false;
        } else {
            Function0<Unit> function04 = this.onSelectAllRequested;
            if (function04 != null) {
                function04.invoke();
            }
        }
        if (actionMode == null) {
            return true;
        }
        actionMode.finish();
        return true;
    }

    public final void OooO00o(Function0 function0) {
        this.onPasteRequested = function0;
    }

    public final void OooO0O0(Function0 function0) {
        this.onSelectAllRequested = function0;
    }

    public final void OooO0OO(DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "<set-?>");
        this.rect = dxDJysLV5r;
    }

    public final void OyIbF7L6XB(Function0 function0) {
        this.onCutRequested = function0;
    }

    public final void R7N8DF4OVS() {
        Function0<Unit> function0 = this.onActionModeDestroy;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void SJowARcXwM(Function0 function0) {
        this.onCopyRequested = function0;
    }

    public final boolean cWbN6pumKk(ActionMode actionMode, Menu menu) {
        if (actionMode == null || menu == null) {
            return false;
        }
        Wja3o2vx62(menu, MenuItemOption.Copy, this.onCopyRequested);
        Wja3o2vx62(menu, MenuItemOption.Paste, this.onPasteRequested);
        Wja3o2vx62(menu, MenuItemOption.Cut, this.onCutRequested);
        Wja3o2vx62(menu, MenuItemOption.SelectAll, this.onSelectAllRequested);
        return true;
    }

    public final DxDJysLV5r eyd3OXAZgV() {
        return this.rect;
    }
}
