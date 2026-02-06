package oOOO0O0O.o000ooo0;

import android.transition.Transition;
import androidx.fragment.app.BsUTWEAMAI;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.SpecialEffectsController$Operation$State;
import oOOO0O0O.o000OoOO.C1464eyd3OXAZgV;

/* renamed from: oOOO0O0O.o000ooo0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C1858Wja3o2vx62 extends BsUTWEAMAI {
    private final boolean isOverlapAllowed;
    private final Object sharedElementTransition;
    private final Object transition;

    public C1858Wja3o2vx62(Oooo0 oooo0, C1464eyd3OXAZgV eyd3oxazgv, boolean z, boolean z2) {
        super(oooo0, eyd3oxazgv);
        Object obj;
        SpecialEffectsController$Operation$State BsUTWEAMAI = oooo0.BsUTWEAMAI();
        SpecialEffectsController$Operation$State specialEffectsController$Operation$State = SpecialEffectsController$Operation$State.VISIBLE;
        if (BsUTWEAMAI == specialEffectsController$Operation$State) {
            Fragment R7N8DF4OVS = oooo0.R7N8DF4OVS();
            obj = z ? R7N8DF4OVS.getReenterTransition() : R7N8DF4OVS.getEnterTransition();
        } else {
            Fragment R7N8DF4OVS2 = oooo0.R7N8DF4OVS();
            obj = z ? R7N8DF4OVS2.getReturnTransition() : R7N8DF4OVS2.getExitTransition();
        }
        this.transition = obj;
        this.isOverlapAllowed = oooo0.BsUTWEAMAI() == specialEffectsController$Operation$State ? z ? oooo0.R7N8DF4OVS().getAllowReturnTransitionOverlap() : oooo0.R7N8DF4OVS().getAllowEnterTransitionOverlap() : true;
        this.sharedElementTransition = z2 ? z ? oooo0.R7N8DF4OVS().getSharedElementReturnTransition() : oooo0.R7N8DF4OVS().getSharedElementEnterTransition() : null;
    }

    public final C1847OooOoo BsUTWEAMAI() {
        C1847OooOoo R7N8DF4OVS = R7N8DF4OVS(this.transition);
        C1847OooOoo R7N8DF4OVS2 = R7N8DF4OVS(this.sharedElementTransition);
        if (R7N8DF4OVS == null || R7N8DF4OVS2 == null || R7N8DF4OVS == R7N8DF4OVS2) {
            return R7N8DF4OVS == null ? R7N8DF4OVS2 : R7N8DF4OVS;
        }
        throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + Wja3o2vx62().R7N8DF4OVS() + " returned Transition " + this.transition + " which uses a different Transition  type than its shared element transition " + this.sharedElementTransition).toString());
    }

    public final boolean OooO00o() {
        return this.isOverlapAllowed;
    }

    public final boolean OyIbF7L6XB() {
        return this.sharedElementTransition != null;
    }

    public final C1847OooOoo R7N8DF4OVS(Object obj) {
        if (obj == null) {
            return null;
        }
        C1848OooOoo0 oooOoo0 = C1844OooOoO.HISPj7KHQ7;
        if (obj instanceof Transition) {
            return oooOoo0;
        }
        C1847OooOoo oooOoo = C1844OooOoO.Wja3o2vx62;
        if (oooOoo != null && oooOoo.BsUTWEAMAI(obj)) {
            return oooOoo;
        }
        throw new IllegalArgumentException("Transition " + obj + " for fragment " + Wja3o2vx62().R7N8DF4OVS() + " is not a valid framework Transition or AndroidX Transition");
    }

    public final Object SJowARcXwM() {
        return this.transition;
    }

    public final Object cWbN6pumKk() {
        return this.sharedElementTransition;
    }
}
