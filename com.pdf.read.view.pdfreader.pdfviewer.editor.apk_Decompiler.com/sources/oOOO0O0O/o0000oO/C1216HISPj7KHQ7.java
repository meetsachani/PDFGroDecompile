package oOOO0O0O.o0000Oo;

import android.graphics.Rect;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import oOOO0O0O.o00000OO.DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000Oo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C1216HISPj7KHQ7 extends ActionMode.Callback2 {
    private final C1218eyd3OXAZgV callback;

    public C1216HISPj7KHQ7(C1218eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "callback");
        this.callback = eyd3oxazgv;
    }

    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        return this.callback.DxDJysLV5r(actionMode, menuItem);
    }

    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        this.callback.BsUTWEAMAI(actionMode, menu);
        return true;
    }

    public final void onDestroyActionMode(ActionMode actionMode) {
        this.callback.R7N8DF4OVS();
    }

    public final void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
        DxDJysLV5r eyd3OXAZgV = this.callback.eyd3OXAZgV();
        if (rect != null) {
            rect.set((int) eyd3OXAZgV.OyIbF7L6XB(), (int) eyd3OXAZgV.OooO0O0(), (int) eyd3OXAZgV.OooO00o(), (int) eyd3OXAZgV.DxDJysLV5r());
        }
    }

    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        return this.callback.cWbN6pumKk(actionMode, menu);
    }
}
