package oOOO0O0O.o0Ooo0oO;

import java.util.Iterator;
import oOOO0O0O.oO00O.C7268OooOO0;
import oOOO0O0O.oO00O0oo.C7276BsUTWEAMAI;
import oOOO0O0O.oO00OOO.OooOO0;

/* renamed from: oOOO0O0O.o0Ooo0oO.OooOOOO  reason: case insensitive filesystem */
public final class C5377OooOOOO implements Iterable {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C5377OooOOOO(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final Iterator iterator() {
        switch (this.o0000OO0) {
            case 0:
                return new C5375OooOOO(this);
            case 1:
                return new C7276BsUTWEAMAI(this);
            case 2:
                return new OooOO0(this);
            default:
                return new C7268OooOO0(this);
        }
    }
}
