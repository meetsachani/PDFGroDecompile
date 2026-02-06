package androidx.navigation;

import android.util.Log;
import androidx.lifecycle.Lifecycle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oO0.OooO0o;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoo0.C8491OoooOO0;
import oOOO0O0O.oOooo0o.C3511OooOoOO;

public final class DxDJysLV5r extends C3511OooOoOO {
    public final /* synthetic */ BsUTWEAMAI HISPj7KHQ7;
    private final OooO00o navigator;

    public DxDJysLV5r(BsUTWEAMAI bsUTWEAMAI, OooO00o oooO00o) {
        C8255OooO0o0.OooOOO0(oooO00o, "navigator");
        this.HISPj7KHQ7 = bsUTWEAMAI;
        this.navigator = oooO00o;
    }

    public final void DxDJysLV5r(eyd3OXAZgV eyd3oxazgv) {
        NavControllerViewModel OooO00o;
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "entry");
        BsUTWEAMAI bsUTWEAMAI = this.HISPj7KHQ7;
        boolean OooO0o = C8255OooO0o0.OooO0o(bsUTWEAMAI.entrySavedState.get(eyd3oxazgv), Boolean.TRUE);
        super.DxDJysLV5r(eyd3oxazgv);
        bsUTWEAMAI.entrySavedState.remove(eyd3oxazgv);
        if (!bsUTWEAMAI.backQueue.contains(eyd3oxazgv)) {
            bsUTWEAMAI.Oooo00O(eyd3oxazgv);
            if (eyd3oxazgv.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
                eyd3oxazgv.OooO00o(Lifecycle.State.DESTROYED);
            }
            OooO0o eyd3OXAZgV = bsUTWEAMAI.backQueue;
            if (!(eyd3OXAZgV instanceof Collection) || !eyd3OXAZgV.isEmpty()) {
                Iterator it2 = eyd3OXAZgV.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (C8255OooO0o0.OooO0o(((eyd3OXAZgV) it2.next()).BsUTWEAMAI(), eyd3oxazgv.BsUTWEAMAI())) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                bsUTWEAMAI.Oooo00o();
                C8491OoooOO0 OooO0Oo = bsUTWEAMAI._visibleEntries;
                ArrayList OooOoO = bsUTWEAMAI.OooOoO();
                C7031OooOo0o oooOo0o = (C7031OooOo0o) OooO0Oo;
                oooOo0o.getClass();
                oooOo0o.OooO0o0((Object) null, OooOoO);
            }
            if (!OooO0o && (OooO00o = bsUTWEAMAI.viewModel) != null) {
                OooO00o.DxDJysLV5r(eyd3oxazgv.BsUTWEAMAI());
            }
            bsUTWEAMAI.Oooo00o();
            C8491OoooOO0 OooO0Oo2 = bsUTWEAMAI._visibleEntries;
            ArrayList OooOoO2 = bsUTWEAMAI.OooOoO();
            C7031OooOo0o oooOo0o2 = (C7031OooOo0o) OooO0Oo2;
            oooOo0o2.getClass();
            oooOo0o2.OooO0o0((Object) null, OooOoO2);
        } else if (!eyd3OXAZgV()) {
            bsUTWEAMAI.Oooo00o();
            C8491OoooOO0 OooO0O0 = bsUTWEAMAI._currentBackStack;
            ArrayList o0000ooO = OooOO0.o0000ooO(bsUTWEAMAI.backQueue);
            C7031OooOo0o oooOo0o3 = (C7031OooOo0o) OooO0O0;
            oooOo0o3.getClass();
            oooOo0o3.OooO0o0((Object) null, o0000ooO);
            C8491OoooOO0 OooO0Oo3 = bsUTWEAMAI._visibleEntries;
            ArrayList OooOoO3 = bsUTWEAMAI.OooOoO();
            C7031OooOo0o oooOo0o4 = (C7031OooOo0o) OooO0Oo3;
            oooOo0o4.getClass();
            oooOo0o4.OooO0o0((Object) null, OooOoO3);
        }
    }

    public final void OooO00o(eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "backStackEntry");
        BsUTWEAMAI bsUTWEAMAI = this.HISPj7KHQ7;
        OooO00o eyd3OXAZgV = bsUTWEAMAI._navigatorProvider.eyd3OXAZgV(eyd3oxazgv.DxDJysLV5r().OooO0OO());
        if (eyd3OXAZgV.equals(this.navigator)) {
            Function1 Wja3o2vx62 = bsUTWEAMAI.addToBackStackHandler;
            if (Wja3o2vx62 != null) {
                Wja3o2vx62.invoke(eyd3oxazgv);
                super.OooO00o(eyd3oxazgv);
                return;
            }
            Log.i("NavController", "Ignoring add of destination " + eyd3oxazgv.DxDJysLV5r() + " outside of the call to navigate(). ");
            return;
        }
        Object obj = bsUTWEAMAI.navigatorState.get(eyd3OXAZgV);
        if (obj != null) {
            ((DxDJysLV5r) obj).OooO00o(eyd3oxazgv);
            return;
        }
        throw new IllegalStateException(("NavigatorBackStack for " + eyd3oxazgv.DxDJysLV5r().OooO0OO() + " should already be created").toString());
    }

    public final void OooO0o0(eyd3OXAZgV eyd3oxazgv) {
        super.OooO00o(eyd3oxazgv);
    }

    public final void OyIbF7L6XB(eyd3OXAZgV eyd3oxazgv) {
        super.OyIbF7L6XB(eyd3oxazgv);
        if (this.HISPj7KHQ7.backQueue.contains(eyd3oxazgv)) {
            eyd3oxazgv.OooO00o(Lifecycle.State.STARTED);
            return;
        }
        throw new IllegalStateException("Cannot transition entry that is not in the back stack");
    }

    public final void SJowARcXwM(eyd3OXAZgV eyd3oxazgv, boolean z) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "popUpTo");
        super.SJowARcXwM(eyd3oxazgv, z);
    }

    public final void cWbN6pumKk(eyd3OXAZgV eyd3oxazgv, boolean z) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "popUpTo");
        BsUTWEAMAI bsUTWEAMAI = this.HISPj7KHQ7;
        OooO00o eyd3OXAZgV = bsUTWEAMAI._navigatorProvider.eyd3OXAZgV(eyd3oxazgv.DxDJysLV5r().OooO0OO());
        bsUTWEAMAI.entrySavedState.put(eyd3oxazgv, Boolean.valueOf(z));
        if (eyd3OXAZgV.equals(this.navigator)) {
            Function1 OyIbF7L6XB = bsUTWEAMAI.popFromBackStackHandler;
            if (OyIbF7L6XB != null) {
                OyIbF7L6XB.invoke(eyd3oxazgv);
                super.cWbN6pumKk(eyd3oxazgv, z);
                return;
            }
            bsUTWEAMAI.OooOo0(eyd3oxazgv, new NavController$NavControllerNavigatorState$pop$1(this, eyd3oxazgv, z));
            return;
        }
        Object obj = bsUTWEAMAI.navigatorState.get(eyd3OXAZgV);
        C8255OooO0o0.OooOO0(obj);
        ((DxDJysLV5r) obj).cWbN6pumKk(eyd3oxazgv, z);
    }
}
