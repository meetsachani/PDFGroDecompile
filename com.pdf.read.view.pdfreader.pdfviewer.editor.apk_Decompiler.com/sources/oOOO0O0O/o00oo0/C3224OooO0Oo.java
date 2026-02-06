package oOOO0O0O.o00oo0;

import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00oo0o0.C3303cWbN6pumKk;

/* renamed from: oOOO0O0O.o00oo0.OooO0Oo  reason: case insensitive filesystem */
public final class C3224OooO0Oo {
    private final List<C3217BsUTWEAMAI> maskAnimations;
    private final List<C3303cWbN6pumKk> masks;
    private final List<C3217BsUTWEAMAI> opacityAnimations;

    public C3224OooO0Oo(List list) {
        this.masks = list;
        this.maskAnimations = new ArrayList(list.size());
        this.opacityAnimations = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            this.maskAnimations.add(new C3220OooO((List) ((C3303cWbN6pumKk) list.get(i)).Wja3o2vx62().o0000OO));
            this.opacityAnimations.add(((C3303cWbN6pumKk) list.get(i)).eyd3OXAZgV().eyd3OXAZgV());
        }
    }

    public final List HISPj7KHQ7() {
        return this.maskAnimations;
    }

    public final List Wja3o2vx62() {
        return this.masks;
    }

    public final List eyd3OXAZgV() {
        return this.opacityAnimations;
    }
}
