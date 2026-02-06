package oOOO0O0O.Oooo0o0;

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
import com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI;
import java.util.List;
import oOOO0O0O.Oooo.C0577OooO0Oo;
import oOOO0O0O.Oooo.C0578OooO0o;
import oOOO0O0O.Oooo.C0579OooO0o0;
import oOOO0O0O.Oooo.C0585eyd3OXAZgV;
import oOOO0O0O.OoooO00.C0744OooO0Oo;

/* renamed from: oOOO0O0O.Oooo0o0.OooOOo0  reason: case insensitive filesystem */
public final class C0626OooOOo0 implements Window.Callback {
    private OooOO0O mActionBarCallback;
    private boolean mDispatchKeyEventBypassEnabled;
    private boolean mOnContentChangedBypassEnabled;
    private boolean mOnPanelClosedBypassEnabled;
    public final /* synthetic */ OooOo o0000OO;
    public final Window.Callback o0000OO0;

    public C0626OooOOo0(OooOo oooOo, Window.Callback callback) {
        this.o0000OO = oooOo;
        if (callback != null) {
            this.o0000OO0 = callback;
            return;
        }
        throw new IllegalArgumentException("Window callback may not be null");
    }

    public final void BsUTWEAMAI(int i, Menu menu) {
        this.o0000OO0.onPanelClosed(i, menu);
    }

    public final boolean DxDJysLV5r(int i, Menu menu) {
        return this.o0000OO0.onMenuOpened(i, menu);
    }

    /* JADX INFO: finally extract failed */
    public final boolean HISPj7KHQ7(Window.Callback callback, KeyEvent keyEvent) {
        try {
            this.mDispatchKeyEventBypassEnabled = true;
            boolean dispatchKeyEvent = callback.dispatchKeyEvent(keyEvent);
            this.mDispatchKeyEventBypassEnabled = false;
            return dispatchKeyEvent;
        } catch (Throwable th) {
            this.mDispatchKeyEventBypassEnabled = false;
            throw th;
        }
    }

    public final void R7N8DF4OVS(List list, Menu menu, int i) {
        C0579OooO0o0.HISPj7KHQ7(this.o0000OO0, list, menu, i);
    }

    /* JADX INFO: finally extract failed */
    public final void Wja3o2vx62(Window.Callback callback) {
        try {
            this.mOnContentChangedBypassEnabled = true;
            callback.onContentChanged();
            this.mOnContentChangedBypassEnabled = false;
        } catch (Throwable th) {
            this.mOnContentChangedBypassEnabled = false;
            throw th;
        }
    }

    public final void cWbN6pumKk(Oooo000 oooo000) {
        this.mActionBarCallback = oooo000;
    }

    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.o0000OO0.dispatchGenericMotionEvent(motionEvent);
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z = this.mDispatchKeyEventBypassEnabled;
        Window.Callback callback = this.o0000OO0;
        return z ? callback.dispatchKeyEvent(keyEvent) : this.o0000OO.OooOooO(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        if (!this.o0000OO0.dispatchKeyShortcutEvent(keyEvent)) {
            return this.o0000OO.Oooo0oo(keyEvent.getKeyCode(), keyEvent);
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

    /* JADX INFO: finally extract failed */
    public final void eyd3OXAZgV(Window.Callback callback, int i, Menu menu) {
        try {
            this.mOnPanelClosedBypassEnabled = true;
            callback.onPanelClosed(i, menu);
            this.mOnPanelClosedBypassEnabled = false;
        } catch (Throwable th) {
            this.mOnPanelClosedBypassEnabled = false;
            throw th;
        }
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
        if (this.mOnContentChangedBypassEnabled) {
            this.o0000OO0.onContentChanged();
        }
    }

    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0 || (menu instanceof C0744OooO0Oo)) {
            return this.o0000OO0.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    public final View onCreatePanelView(int i) {
        OooOO0O oooOO0O = this.mActionBarCallback;
        if (oooOO0O != null) {
            View view = i == 0 ? new View(((Oooo000) oooOO0O).o0000OO0.HISPj7KHQ7.HISPj7KHQ7.getContext()) : null;
            if (view != null) {
                return view;
            }
        }
        return this.o0000OO0.onCreatePanelView(i);
    }

    public final void onDetachedFromWindow() {
        this.o0000OO0.onDetachedFromWindow();
    }

    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.o0000OO0.onMenuItemSelected(i, menuItem);
    }

    public final boolean onMenuOpened(int i, Menu menu) {
        DxDJysLV5r(i, menu);
        OooOo oooOo = this.o0000OO;
        if (i == 108) {
            oooOo.Oooo0O0();
            C0618HISPj7KHQ7 hISPj7KHQ7 = oooOo.o0000Oo;
            if (hISPj7KHQ7 != null) {
                hISPj7KHQ7.eyd3OXAZgV(true);
            }
        } else {
            oooOo.getClass();
        }
        return true;
    }

    public final void onPanelClosed(int i, Menu menu) {
        if (this.mOnPanelClosedBypassEnabled) {
            this.o0000OO0.onPanelClosed(i, menu);
            return;
        }
        BsUTWEAMAI(i, menu);
        OooOo oooOo = this.o0000OO;
        if (i == 108) {
            oooOo.Oooo0O0();
            C0618HISPj7KHQ7 hISPj7KHQ7 = oooOo.o0000Oo;
            if (hISPj7KHQ7 != null) {
                hISPj7KHQ7.eyd3OXAZgV(false);
            }
        } else if (i == 0) {
            C0629OooOo0O Oooo0 = oooOo.Oooo0(i);
            if (Oooo0.OooO0Oo) {
                oooOo.OooOoOO(Oooo0, false);
            }
        } else {
            oooOo.getClass();
        }
    }

    public final void onPointerCaptureChanged(boolean z) {
        C0578OooO0o.HISPj7KHQ7(this.o0000OO0, z);
    }

    public final boolean onPreparePanel(int i, View view, Menu menu) {
        C0744OooO0Oo oooO0Oo = menu instanceof C0744OooO0Oo ? (C0744OooO0Oo) menu : null;
        if (i == 0 && oooO0Oo == null) {
            return false;
        }
        if (oooO0Oo != null) {
            oooO0Oo.OooOoo0(true);
        }
        OooOO0O oooOO0O = this.mActionBarCallback;
        if (oooOO0O != null) {
            Oooo000 oooo000 = (Oooo000) oooOO0O;
            if (i == 0) {
                C0639Oooo00o oooo00o = oooo000.o0000OO0;
                if (!oooo00o.DxDJysLV5r) {
                    oooo00o.HISPj7KHQ7.DxDJysLV5r = true;
                    oooo00o.DxDJysLV5r = true;
                }
            }
        }
        boolean onPreparePanel = this.o0000OO0.onPreparePanel(i, view, menu);
        if (oooO0Oo != null) {
            oooO0Oo.OooOoo0(false);
        }
        return onPreparePanel;
    }

    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        C0744OooO0Oo oooO0Oo = this.o0000OO.Oooo0(0).SJowARcXwM;
        if (oooO0Oo != null) {
            R7N8DF4OVS(list, oooO0Oo, i);
        } else {
            R7N8DF4OVS(list, menu, i);
        }
    }

    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return C0577OooO0Oo.HISPj7KHQ7(this.o0000OO0, searchEvent);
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

    public final boolean onSearchRequested() {
        return this.o0000OO0.onSearchRequested();
    }

    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        OooOo oooOo = this.o0000OO;
        if (!oooOo.Oooo0o0() || i != 0) {
            return C0577OooO0Oo.Wja3o2vx62(this.o0000OO0, callback, i);
        }
        BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI(oooOo.o0000OOO, callback);
        C0585eyd3OXAZgV OooOo00 = oooOo.OooOo00(bsUTWEAMAI);
        if (OooOo00 != null) {
            return bsUTWEAMAI.OooO0O0(OooOo00);
        }
        return null;
    }
}
