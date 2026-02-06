package oOOO0O0O.o0O0O0Oo;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.OooOO0O;
import androidx.lifecycle.Lifecycle;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import oOOO0O0O.o0O000oo.C3601OooO0o0;
import oOOO0O0O.o0O0OO0O.OooO0o;

/* renamed from: oOOO0O0O.o0O0O0Oo.OooO0Oo  reason: case insensitive filesystem */
public final class C3753OooO0Oo implements OooO {
    private final OooOO0O childFragmentManager;
    public final /* synthetic */ C3754OooO0o0 o0000OO0;

    public C3753OooO0Oo(C3754OooO0o0 oooO0o0, OooOO0O oooOO0O) {
        this.o0000OO0 = oooO0o0;
        this.childFragmentManager = oooOO0O;
    }

    public final void HISPj7KHQ7(OooOO0O oooOO0O, HashSet hashSet) {
        List Oooo0o = oooOO0O.Oooo0o();
        int size = Oooo0o.size();
        for (int i = 0; i < size; i++) {
            Fragment fragment = (Fragment) Oooo0o.get(i);
            HISPj7KHQ7(fragment.getChildFragmentManager(), hashSet);
            Lifecycle lifecycle = fragment.getLifecycle();
            C3754OooO0o0 oooO0o0 = this.o0000OO0;
            oooO0o0.getClass();
            OooO0o.HISPj7KHQ7();
            C3601OooO0o0 oooO0o02 = (C3601OooO0o0) oooO0o0.HISPj7KHQ7.get(lifecycle);
            if (oooO0o02 != null) {
                hashSet.add(oooO0o02);
            }
        }
    }

    public final Set OooO0Oo() {
        HashSet hashSet = new HashSet();
        HISPj7KHQ7(this.childFragmentManager, hashSet);
        return hashSet;
    }
}
