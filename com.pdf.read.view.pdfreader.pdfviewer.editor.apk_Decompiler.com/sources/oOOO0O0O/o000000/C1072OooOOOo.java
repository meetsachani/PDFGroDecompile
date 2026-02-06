package oOOO0O0O.o000000;

import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

/* renamed from: oOOO0O0O.o000000.OooOOOo  reason: case insensitive filesystem */
public final class C1072OooOOOo extends C1074OooOOo0 implements Iterator, C8271HISPj7KHQ7 {
    public final /* synthetic */ int o0000OO0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1072OooOOOo(OooO oooO, Iterator it2, int i) {
        super(oooO, it2);
        this.o0000OO0 = i;
    }

    public final Object next() {
        switch (this.o0000OO0) {
            case 0:
                DxDJysLV5r();
                if (BsUTWEAMAI() != null) {
                    return new OooOOOO(this);
                }
                throw new IllegalStateException();
            case 1:
                Map.Entry cWbN6pumKk = cWbN6pumKk();
                if (cWbN6pumKk != null) {
                    DxDJysLV5r();
                    return cWbN6pumKk.getKey();
                }
                throw new IllegalStateException();
            default:
                Map.Entry cWbN6pumKk2 = cWbN6pumKk();
                if (cWbN6pumKk2 != null) {
                    DxDJysLV5r();
                    return cWbN6pumKk2.getValue();
                }
                throw new IllegalStateException();
        }
    }
}
