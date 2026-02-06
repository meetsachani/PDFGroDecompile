package oOOO0O0O.o0000Oo0;

import android.view.ActionMode;
import android.view.View;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000Oo0.OooooOo  reason: case insensitive filesystem */
public final class C1262OooooOo {
    public static final C1262OooooOo HISPj7KHQ7 = new Object();

    public final void HISPj7KHQ7(ActionMode actionMode) {
        C8255OooO0o0.OooOOO0(actionMode, "actionMode");
        actionMode.invalidateContentRect();
    }

    public final ActionMode Wja3o2vx62(View view, ActionMode.Callback callback, int i) {
        C8255OooO0o0.OooOOO0(view, "view");
        C8255OooO0o0.OooOOO0(callback, "actionModeCallback");
        return view.startActionMode(callback, i);
    }
}
