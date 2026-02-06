package oOOO0O0O.OoooOo0;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.OooOo0.C0440OooO0O0;
import oOOO0O0O.oO00O.C7273Wja3o2vx62;
import oOOO0O0O.oO00O.C7275eyd3OXAZgV;

/* renamed from: oOOO0O0O.OoooOo0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C0770HISPj7KHQ7 extends AbstractSet {
    public final /* synthetic */ Map o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C0770HISPj7KHQ7(Map map, int i) {
        this.o0000OO0 = i;
        this.o0000OO = map;
    }

    public final Iterator iterator() {
        switch (this.o0000OO0) {
            case 0:
                return new C0440OooO0O0((C0798eyd3OXAZgV) this.o0000OO);
            default:
                return new C7273Wja3o2vx62((C7275eyd3OXAZgV) this.o0000OO);
        }
    }

    public final int size() {
        switch (this.o0000OO0) {
            case 0:
                return ((C0798eyd3OXAZgV) this.o0000OO).size();
            default:
                return ((C7275eyd3OXAZgV) this.o0000OO).o0000OO0;
        }
    }
}
