package oOOO0O0O.o000ooo0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DxDJysLV5r;
import androidx.fragment.app.OooOO0O;
import androidx.fragment.app.R7N8DF4OVS;
import androidx.fragment.app.SpecialEffectsController$Operation$State;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o000ooo0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C1860eyd3OXAZgV extends AnimatorListenerAdapter {
    public final /* synthetic */ View o0000OO;
    public final /* synthetic */ R7N8DF4OVS o0000OO0;
    public final /* synthetic */ boolean o0000OOO;
    public final /* synthetic */ Oooo0 o0000OOo;
    public final /* synthetic */ DxDJysLV5r o0000Oo0;

    public C1860eyd3OXAZgV(R7N8DF4OVS r7n8df4ovs, View view, boolean z, Oooo0 oooo0, DxDJysLV5r dxDJysLV5r) {
        this.o0000OO0 = r7n8df4ovs;
        this.o0000OO = view;
        this.o0000OOO = z;
        this.o0000OOo = oooo0;
        this.o0000Oo0 = dxDJysLV5r;
    }

    public final void onAnimationEnd(Animator animator) {
        C8255OooO0o0.OooOOO0(animator, "anim");
        ViewGroup OooO0o0 = this.o0000OO0.OooO0o0();
        View view = this.o0000OO;
        OooO0o0.endViewTransition(view);
        boolean z = this.o0000OOO;
        Oooo0 oooo0 = this.o0000OOo;
        if (z) {
            SpecialEffectsController$Operation$State BsUTWEAMAI = oooo0.BsUTWEAMAI();
            C8255OooO0o0.OooOO0o(view, "viewToAnimate");
            BsUTWEAMAI.applyState(view);
        }
        this.o0000Oo0.HISPj7KHQ7();
        if (OooOO0O.OoooOo0(2)) {
            Log.v("FragmentManager", "Animator from operation " + oooo0 + " has ended.");
        }
    }
}
