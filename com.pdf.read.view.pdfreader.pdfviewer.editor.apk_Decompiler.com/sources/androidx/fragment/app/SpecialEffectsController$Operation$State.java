package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import oOOO0O0O.o000ooo0.C1851Oooo00O;
import oOOO0O0O.o000ooo0.Oooo000;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public enum SpecialEffectsController$Operation$State {
    REMOVED,
    VISIBLE,
    GONE,
    INVISIBLE;
    
    public static final Oooo000 Companion = null;

    /* JADX WARNING: type inference failed for: r0v5, types: [java.lang.Object, oOOO0O0O.o000ooo0.Oooo000] */
    static {
        Companion = new Object();
    }

    public static final SpecialEffectsController$Operation$State from(int i) {
        Companion.getClass();
        return Oooo000.Wja3o2vx62(i);
    }

    public final void applyState(View view) {
        C8255OooO0o0.OooOOO0(view, "view");
        int i = C1851Oooo00O.HISPj7KHQ7[ordinal()];
        if (i == 1) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                if (OooOO0O.OoooOo0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                }
                viewGroup.removeView(view);
            }
        } else if (i == 2) {
            if (OooOO0O.OoooOo0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
            }
            view.setVisibility(0);
        } else if (i == 3) {
            if (OooOO0O.OoooOo0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
            }
            view.setVisibility(8);
        } else if (i == 4) {
            if (OooOO0O.OoooOo0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
            }
            view.setVisibility(4);
        }
    }
}
