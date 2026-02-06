package androidx.activity;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import oOOO0O0O.Oooo000.C0596OooOo0;
import oOOO0O0O.Oooo000.C0597OooOo0O;
import oOOO0O0O.Oooo000.C0598OooOo0o;
import oOOO0O0O.Oooo000.OooOo;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.Oooo000.OyIbF7L6XB;
import oOOO0O0O.Oooo000.Wja3o2vx62;
import oOOO0O0O.o000OooO.C1505Wja3o2vx62;
import oOOO0O0O.oO0oO0.OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class DxDJysLV5r {
    private boolean backInvokedCallbackRegistered;
    private final Runnable fallbackOnBackPressed;
    private boolean hasEnabledCallbacks;
    /* access modifiers changed from: private */
    public OooOo00 inProgressCallback;
    private OnBackInvokedDispatcher invokedDispatcher;
    private OnBackInvokedCallback onBackInvokedCallback;
    /* access modifiers changed from: private */
    public final OooO0o onBackPressedCallbacks = new OooO0o();
    private final C1505Wja3o2vx62 onHasEnabledCallbacksChanged = null;

    public DxDJysLV5r(Runnable runnable) {
        this.fallbackOnBackPressed = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            this.onBackInvokedCallback = i >= 34 ? new C0597OooOo0O(new OnBackPressedDispatcher$1(this), new OnBackPressedDispatcher$2(this), new OnBackPressedDispatcher$3(this), new OnBackPressedDispatcher$4(this)) : new C0596OooOo0(new OnBackPressedDispatcher$5(this), 0);
        }
    }

    public static final void DxDJysLV5r(DxDJysLV5r dxDJysLV5r, Wja3o2vx62 wja3o2vx62) {
        Object obj;
        OooO0o oooO0o = dxDJysLV5r.onBackPressedCallbacks;
        ListIterator listIterator = oooO0o.listIterator(oooO0o.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            if (((OooOo00) obj).cWbN6pumKk()) {
                break;
            }
        }
        OooOo00 oooOo00 = (OooOo00) obj;
        if (dxDJysLV5r.inProgressCallback != null) {
            dxDJysLV5r.SJowARcXwM();
        }
        dxDJysLV5r.inProgressCallback = oooOo00;
        if (oooOo00 != null) {
            oooOo00.R7N8DF4OVS(wja3o2vx62);
        }
    }

    public static final void eyd3OXAZgV(DxDJysLV5r dxDJysLV5r, Wja3o2vx62 wja3o2vx62) {
        Object obj;
        OooOo00 oooOo00 = dxDJysLV5r.inProgressCallback;
        if (oooOo00 == null) {
            OooO0o oooO0o = dxDJysLV5r.onBackPressedCallbacks;
            ListIterator listIterator = oooO0o.listIterator(oooO0o.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    obj = null;
                    break;
                }
                obj = listIterator.previous();
                if (((OooOo00) obj).cWbN6pumKk()) {
                    break;
                }
            }
            oooOo00 = (OooOo00) obj;
        }
        if (oooOo00 != null) {
            oooOo00.BsUTWEAMAI(wja3o2vx62);
        }
    }

    public final void OooO00o(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        this.invokedDispatcher = onBackInvokedDispatcher;
        OooO0O0(this.hasEnabledCallbacks);
    }

    public final void OooO0O0(boolean z) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.invokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback2 = this.onBackInvokedCallback;
        if (onBackInvokedDispatcher != null && onBackInvokedCallback2 != null) {
            if (z && !this.backInvokedCallbackRegistered) {
                OyIbF7L6XB.R7N8DF4OVS(onBackInvokedDispatcher, onBackInvokedCallback2);
                this.backInvokedCallbackRegistered = true;
            } else if (!z && this.backInvokedCallbackRegistered) {
                OyIbF7L6XB.cWbN6pumKk(onBackInvokedDispatcher, onBackInvokedCallback2);
                this.backInvokedCallbackRegistered = false;
            }
        }
    }

    public final void OooO0OO() {
        boolean z = this.hasEnabledCallbacks;
        OooO0o oooO0o = this.onBackPressedCallbacks;
        boolean z2 = false;
        if (!(oooO0o instanceof Collection) || !oooO0o.isEmpty()) {
            Iterator it2 = oooO0o.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((OooOo00) it2.next()).cWbN6pumKk()) {
                        z2 = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        this.hasEnabledCallbacks = z2;
        if (z2 != z) {
            C1505Wja3o2vx62 wja3o2vx62 = this.onHasEnabledCallbacksChanged;
            if (wja3o2vx62 != null) {
                wja3o2vx62.accept(Boolean.valueOf(z2));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                OooO0O0(z2);
            }
        }
    }

    public final void OyIbF7L6XB() {
        Object obj;
        OooOo00 oooOo00 = this.inProgressCallback;
        if (oooOo00 == null) {
            OooO0o oooO0o = this.onBackPressedCallbacks;
            ListIterator listIterator = oooO0o.listIterator(oooO0o.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    obj = null;
                    break;
                }
                obj = listIterator.previous();
                if (((OooOo00) obj).cWbN6pumKk()) {
                    break;
                }
            }
            oooOo00 = (OooOo00) obj;
        }
        this.inProgressCallback = null;
        if (oooOo00 != null) {
            oooOo00.DxDJysLV5r();
            return;
        }
        Runnable runnable = this.fallbackOnBackPressed;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void R7N8DF4OVS(LifecycleOwner lifecycleOwner, OooOo00 oooOo00) {
        C8255OooO0o0.OooOOO0(lifecycleOwner, "owner");
        C8255OooO0o0.OooOOO0(oooOo00, "onBackPressedCallback");
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
            oooOo00.HISPj7KHQ7(new C0598OooOo0o(this, lifecycle, oooOo00));
            OooO0OO();
            oooOo00.OooO0O0(new OnBackPressedDispatcher$addCallback$1(this));
        }
    }

    public final void SJowARcXwM() {
        Object obj;
        OooOo00 oooOo00 = this.inProgressCallback;
        if (oooOo00 == null) {
            OooO0o oooO0o = this.onBackPressedCallbacks;
            ListIterator listIterator = oooO0o.listIterator(oooO0o.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    obj = null;
                    break;
                }
                obj = listIterator.previous();
                if (((OooOo00) obj).cWbN6pumKk()) {
                    break;
                }
            }
            oooOo00 = (OooOo00) obj;
        }
        this.inProgressCallback = null;
        if (oooOo00 != null) {
            oooOo00.eyd3OXAZgV();
        }
    }

    public final OooOo cWbN6pumKk(OooOo00 oooOo00) {
        C8255OooO0o0.OooOOO0(oooOo00, "onBackPressedCallback");
        this.onBackPressedCallbacks.addLast(oooOo00);
        OooOo oooOo = new OooOo(this, oooOo00);
        oooOo00.HISPj7KHQ7(oooOo);
        OooO0OO();
        oooOo00.OooO0O0(new OnBackPressedDispatcher$addCancellableCallback$1(this));
        return oooOo;
    }
}
