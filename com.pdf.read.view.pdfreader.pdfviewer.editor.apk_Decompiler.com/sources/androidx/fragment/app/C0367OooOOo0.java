package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import oOOO0O0O.o000ooo0.Oooo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: androidx.fragment.app.OooOOo0  reason: case insensitive filesystem */
public final class C0367OooOOo0 extends Oooo0 {
    private final OooOOO fragmentStateManager;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0367OooOOo0(androidx.fragment.app.SpecialEffectsController$Operation$State r3, androidx.fragment.app.SpecialEffectsController$Operation$LifecycleImpact r4, androidx.fragment.app.OooOOO r5, oOOO0O0O.o000OoOO.C1464eyd3OXAZgV r6) {
        /*
            r2 = this;
            java.lang.String r0 = "finalState"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            java.lang.String r0 = "lifecycleImpact"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            java.lang.String r0 = "fragmentStateManager"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            androidx.fragment.app.Fragment r0 = r5.OooO0O0()
            java.lang.String r1 = "fragmentStateManager.fragment"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
            r2.<init>(r3, r4, r0, r6)
            r2.fragmentStateManager = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0367OooOOo0.<init>(androidx.fragment.app.SpecialEffectsController$Operation$State, androidx.fragment.app.SpecialEffectsController$Operation$LifecycleImpact, androidx.fragment.app.OooOOO, oOOO0O0O.o000OoOO.eyd3OXAZgV):void");
    }

    public final void OooO0OO() {
        if (cWbN6pumKk() == SpecialEffectsController$Operation$LifecycleImpact.ADDING) {
            Fragment OooO0O0 = this.fragmentStateManager.OooO0O0();
            C8255OooO0o0.OooOO0o(OooO0O0, "fragmentStateManager.fragment");
            View findFocus = OooO0O0.mView.findFocus();
            if (findFocus != null) {
                OooO0O0.setFocusedView(findFocus);
                if (OooOO0O.OoooOo0(2)) {
                    Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + OooO0O0);
                }
            }
            View requireView = R7N8DF4OVS().requireView();
            C8255OooO0o0.OooOO0o(requireView, "this.fragment.requireView()");
            if (requireView.getParent() == null) {
                this.fragmentStateManager.Wja3o2vx62();
                requireView.setAlpha(0.0f);
            }
            if (requireView.getAlpha() == 0.0f && requireView.getVisibility() == 0) {
                requireView.setVisibility(4);
            }
            requireView.setAlpha(OooO0O0.getPostOnViewCreatedAlpha());
        } else if (cWbN6pumKk() == SpecialEffectsController$Operation$LifecycleImpact.REMOVING) {
            Fragment OooO0O02 = this.fragmentStateManager.OooO0O0();
            C8255OooO0o0.OooOO0o(OooO0O02, "fragmentStateManager.fragment");
            View requireView2 = OooO0O02.requireView();
            C8255OooO0o0.OooOO0o(requireView2, "fragment.requireView()");
            if (OooOO0O.OoooOo0(2)) {
                Log.v("FragmentManager", "Clearing focus " + requireView2.findFocus() + " on view " + requireView2 + " for Fragment " + OooO0O02);
            }
            requireView2.clearFocus();
        }
    }

    public final void eyd3OXAZgV() {
        super.eyd3OXAZgV();
        this.fragmentStateManager.OooO0OO();
    }
}
