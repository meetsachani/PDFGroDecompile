package oOOO0O0O.o0O0O0Oo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import oOOO0O0O.o0O0O0oo.C3777cWbN6pumKk;
import oOOO0O0O.o0O0OO0O.OooO0o;

/* renamed from: oOOO0O0O.o0O0O0Oo.OooOOo0  reason: case insensitive filesystem */
public final class C3759OooOOo0 implements OooO0O0 {
    private final Set<C3777cWbN6pumKk> targets = Collections.newSetFromMap(new WeakHashMap());

    public final void DxDJysLV5r(C3777cWbN6pumKk cwbn6pumkk) {
        this.targets.remove(cwbn6pumkk);
    }

    public final void HISPj7KHQ7() {
        this.targets.clear();
    }

    public final ArrayList Wja3o2vx62() {
        return OooO0o.BsUTWEAMAI(this.targets);
    }

    public final void eyd3OXAZgV(C3777cWbN6pumKk cwbn6pumkk) {
        this.targets.add(cwbn6pumkk);
    }

    public final void onDestroy() {
        Iterator it2 = OooO0o.BsUTWEAMAI(this.targets).iterator();
        while (it2.hasNext()) {
            ((C3777cWbN6pumKk) it2.next()).onDestroy();
        }
    }

    public final void onStart() {
        Iterator it2 = OooO0o.BsUTWEAMAI(this.targets).iterator();
        while (it2.hasNext()) {
            ((C3777cWbN6pumKk) it2.next()).onStart();
        }
    }

    public final void onStop() {
        Iterator it2 = OooO0o.BsUTWEAMAI(this.targets).iterator();
        while (it2.hasNext()) {
            ((C3777cWbN6pumKk) it2.next()).onStop();
        }
    }
}
