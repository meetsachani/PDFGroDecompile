package oOOO0O0O.o000ooo0;

import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.OooOO0O;
import androidx.fragment.app.SpecialEffectsController$Operation$LifecycleImpact;
import androidx.fragment.app.SpecialEffectsController$Operation$State;
import com.facebook.gamingservices.Wja3o2vx62;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import oOOO0O0O.o000OoOO.C1464eyd3OXAZgV;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class Oooo0 {
    private final List<Runnable> completionListeners = new ArrayList();
    private SpecialEffectsController$Operation$State finalState;
    private final Fragment fragment;
    private boolean isCanceled;
    private boolean isComplete;
    private SpecialEffectsController$Operation$LifecycleImpact lifecycleImpact;
    private final Set<C1464eyd3OXAZgV> specialEffectsSignals = new LinkedHashSet();

    public Oooo0(SpecialEffectsController$Operation$State specialEffectsController$Operation$State, SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact, Fragment fragment2, C1464eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(specialEffectsController$Operation$State, "finalState");
        C8255OooO0o0.OooOOO0(specialEffectsController$Operation$LifecycleImpact, "lifecycleImpact");
        this.finalState = specialEffectsController$Operation$State;
        this.lifecycleImpact = specialEffectsController$Operation$LifecycleImpact;
        this.fragment = fragment2;
        eyd3oxazgv.eyd3OXAZgV(new Wja3o2vx62(this, 5));
    }

    public final SpecialEffectsController$Operation$State BsUTWEAMAI() {
        return this.finalState;
    }

    public final void DxDJysLV5r(C1464eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "signal");
        if (this.specialEffectsSignals.remove(eyd3oxazgv) && this.specialEffectsSignals.isEmpty()) {
            eyd3OXAZgV();
        }
    }

    public final void HISPj7KHQ7(Runnable runnable) {
        this.completionListeners.add(runnable);
    }

    public final void OooO00o(C1464eyd3OXAZgV eyd3oxazgv) {
        OooO0OO();
        this.specialEffectsSignals.add(eyd3oxazgv);
    }

    public final void OooO0O0(SpecialEffectsController$Operation$State specialEffectsController$Operation$State, SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact) {
        C8255OooO0o0.OooOOO0(specialEffectsController$Operation$State, "finalState");
        C8255OooO0o0.OooOOO0(specialEffectsController$Operation$LifecycleImpact, "lifecycleImpact");
        int i = C1852Oooo00o.HISPj7KHQ7[specialEffectsController$Operation$LifecycleImpact.ordinal()];
        if (i != 1) {
            if (i == 2) {
                if (OooOO0O.OoooOo0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.fragment + " mFinalState = " + this.finalState + " -> REMOVED. mLifecycleImpact  = " + this.lifecycleImpact + " to REMOVING.");
                }
                this.finalState = SpecialEffectsController$Operation$State.REMOVED;
                this.lifecycleImpact = SpecialEffectsController$Operation$LifecycleImpact.REMOVING;
            } else if (i == 3 && this.finalState != SpecialEffectsController$Operation$State.REMOVED) {
                if (OooOO0O.OoooOo0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.fragment + " mFinalState = " + this.finalState + " -> " + specialEffectsController$Operation$State + '.');
                }
                this.finalState = specialEffectsController$Operation$State;
            }
        } else if (this.finalState == SpecialEffectsController$Operation$State.REMOVED) {
            if (OooOO0O.OoooOo0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.fragment + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.lifecycleImpact + " to ADDING.");
            }
            this.finalState = SpecialEffectsController$Operation$State.VISIBLE;
            this.lifecycleImpact = SpecialEffectsController$Operation$LifecycleImpact.ADDING;
        }
    }

    public abstract void OooO0OO();

    public final boolean OyIbF7L6XB() {
        return this.isComplete;
    }

    public final Fragment R7N8DF4OVS() {
        return this.fragment;
    }

    public final boolean SJowARcXwM() {
        return this.isCanceled;
    }

    public final void Wja3o2vx62() {
        if (!this.isCanceled) {
            this.isCanceled = true;
            if (this.specialEffectsSignals.isEmpty()) {
                eyd3OXAZgV();
                return;
            }
            for (C1464eyd3OXAZgV HISPj7KHQ7 : OooOO0.o000O000(this.specialEffectsSignals)) {
                HISPj7KHQ7.HISPj7KHQ7();
            }
        }
    }

    public final SpecialEffectsController$Operation$LifecycleImpact cWbN6pumKk() {
        return this.lifecycleImpact;
    }

    public void eyd3OXAZgV() {
        if (!this.isComplete) {
            if (OooOO0O.OoooOo0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.isComplete = true;
            for (Runnable run : this.completionListeners) {
                run.run();
            }
        }
    }

    public final String toString() {
        StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("Operation {", Integer.toHexString(System.identityHashCode(this)), "} {finalState = ");
        OooOOO0.append(this.finalState);
        OooOOO0.append(" lifecycleImpact = ");
        OooOOO0.append(this.lifecycleImpact);
        OooOOO0.append(" fragment = ");
        OooOOO0.append(this.fragment);
        OooOOO0.append('}');
        return OooOOO0.toString();
    }
}
