package oOOO0O0O.Oooo;

import android.view.ActionMode;
import android.view.SearchEvent;
import android.view.Window;

/* renamed from: oOOO0O0O.Oooo.OooO0Oo  reason: case insensitive filesystem */
public abstract class C0577OooO0Oo {
    public static boolean HISPj7KHQ7(Window.Callback callback, SearchEvent searchEvent) {
        return callback.onSearchRequested(searchEvent);
    }

    public static ActionMode Wja3o2vx62(Window.Callback callback, ActionMode.Callback callback2, int i) {
        return callback.onWindowStartingActionMode(callback2, i);
    }
}
