package oOOO0O0O.OooOoO0;

import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import java.util.List;
import oOOO0O0O.OooOoo.C0482R7N8DF4OVS;
import oOOO0O0O.OooOoo.C0484eyd3OXAZgV;
import oOOO0O0O.OooOooO.C0500cWbN6pumKk;

public final class OooO0o implements Window.Callback {
    public final /* synthetic */ OooOO0O o0000OO;
    public final Window.Callback o0000OO0;

    public OooO0o(OooOO0O oooOO0O, Window.Callback callback) {
        this.o0000OO = oooOO0O;
        if (callback != null) {
            this.o0000OO0 = callback;
            return;
        }
        throw new IllegalArgumentException("Window callback may not be null");
    }

    public final boolean HISPj7KHQ7(int i, Menu menu) {
        return this.o0000OO0.onMenuOpened(i, menu);
    }

    public final void Wja3o2vx62(int i, Menu menu) {
        this.o0000OO0.onPanelClosed(i, menu);
    }

    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.o0000OO0.dispatchGenericMotionEvent(motionEvent);
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.o0000OO.OooOOO0(keyEvent) || this.o0000OO0.dispatchKeyEvent(keyEvent);
    }

    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        if (!this.o0000OO0.dispatchKeyShortcutEvent(keyEvent)) {
            keyEvent.getKeyCode();
            return this.o0000OO.OooOo0(keyEvent);
        }
    }

    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.o0000OO0.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.o0000OO0.dispatchTouchEvent(motionEvent);
    }

    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.o0000OO0.dispatchTrackballEvent(motionEvent);
    }

    public final void eyd3OXAZgV(List list, Menu menu, int i) {
        this.o0000OO0.onProvideKeyboardShortcuts(list, menu, i);
    }

    public final void onActionModeFinished(ActionMode actionMode) {
        this.o0000OO0.onActionModeFinished(actionMode);
    }

    public final void onActionModeStarted(ActionMode actionMode) {
        this.o0000OO0.onActionModeStarted(actionMode);
    }

    public final void onAttachedToWindow() {
        this.o0000OO0.onAttachedToWindow();
    }

    public final void onContentChanged() {
    }

    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0 || (menu instanceof C0500cWbN6pumKk)) {
            return this.o0000OO0.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    public View onCreatePanelView(int i) {
        return this.o0000OO0.onCreatePanelView(i);
    }

    public final void onDetachedFromWindow() {
        this.o0000OO0.onDetachedFromWindow();
    }

    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.o0000OO0.onMenuItemSelected(i, menuItem);
    }

    public final boolean onMenuOpened(int i, Menu menu) {
        HISPj7KHQ7(i, menu);
        OooOO0O oooOO0O = this.o0000OO;
        if (i == 108) {
            oooOO0O.OooOOo();
            return true;
        }
        oooOO0O.getClass();
        return true;
    }

    public final void onPanelClosed(int i, Menu menu) {
        Wja3o2vx62(i, menu);
        OooOO0O oooOO0O = this.o0000OO;
        if (i == 108) {
            oooOO0O.OooOOo();
        } else if (i == 0) {
            OooO OooOOo0 = oooOO0O.OooOOo0(i);
            if (OooOOo0.SJowARcXwM) {
                oooOO0O.OooOO0(OooOOo0, false);
            }
        } else {
            oooOO0O.getClass();
        }
    }

    public final void onPointerCaptureChanged(boolean z) {
        this.o0000OO0.onPointerCaptureChanged(z);
    }

    public final boolean onPreparePanel(int i, View view, Menu menu) {
        C0500cWbN6pumKk cwbn6pumkk = menu instanceof C0500cWbN6pumKk ? (C0500cWbN6pumKk) menu : null;
        if (i == 0 && cwbn6pumkk == null) {
            return false;
        }
        if (cwbn6pumkk != null) {
            cwbn6pumkk.OooOo0o(true);
        }
        boolean onPreparePanel = this.o0000OO0.onPreparePanel(i, view, menu);
        if (cwbn6pumkk != null) {
            cwbn6pumkk.OooOo0o(false);
        }
        return onPreparePanel;
    }

    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        C0500cWbN6pumKk cwbn6pumkk = this.o0000OO.OooOOo0(0).OooO0OO;
        if (cwbn6pumkk != null) {
            menu = cwbn6pumkk;
        }
        eyd3OXAZgV(list, menu, i);
    }

    public final boolean onSearchRequested() {
        return this.o0000OO0.onSearchRequested();
    }

    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.o0000OO0.onWindowAttributesChanged(layoutParams);
    }

    public final void onWindowFocusChanged(boolean z) {
        this.o0000OO0.onWindowFocusChanged(z);
    }

    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }

    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return this.o0000OO0.onSearchRequested(searchEvent);
    }

    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        OooOO0O oooOO0O = this.o0000OO;
        if (!oooOO0O.OooOo00() || i != 0) {
            return this.o0000OO0.onWindowStartingActionMode(callback, i);
        }
        C0482R7N8DF4OVS r7n8df4ovs = new C0482R7N8DF4OVS(oooOO0O.o0000Oo, callback);
        C0484eyd3OXAZgV eyd3oxazgv = oooOO0O.o0000OO0;
        if (eyd3oxazgv != null) {
            eyd3oxazgv.Wja3o2vx62();
        }
        C0465OooO0o0 oooO0o0 = new C0465OooO0o0(oooOO0O, r7n8df4ovs);
        oooOO0O.OooOOo();
        if (oooOO0O.o0000OO0 == null) {
            oooOO0O.o0000OO0 = oooOO0O.OooOoO(oooO0o0);
        }
        C0484eyd3OXAZgV eyd3oxazgv2 = oooOO0O.o0000OO0;
        if (eyd3oxazgv2 != null) {
            return r7n8df4ovs.BsUTWEAMAI(eyd3oxazgv2);
        }
        return null;
    }
}
