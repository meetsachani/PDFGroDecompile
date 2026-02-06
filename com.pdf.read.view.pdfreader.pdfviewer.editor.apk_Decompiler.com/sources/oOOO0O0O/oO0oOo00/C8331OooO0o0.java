package oOOO0O0O.oO0oOo00;

import java.util.Iterator;
import java.util.regex.Matcher;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oO0.C8176HISPj7KHQ7;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8260OooOO0o;
import oOOO0O0O.oO0oOOoO.C8301R7N8DF4OVS;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;
import oOOO0O0O.oO0oOOoo.C8309OooO;
import oOOO0O0O.oO0oOOoo.C8313OooO0Oo;

/* renamed from: oOOO0O0O.oO0oOo00.OooO0o0  reason: case insensitive filesystem */
public final class C8331OooO0o0 extends C8176HISPj7KHQ7 implements OooO0O0 {
    public final /* synthetic */ OooO0o o0000OO0;

    public C8331OooO0o0(OooO0o oooO0o) {
        this.o0000OO0 = oooO0o;
    }

    public final OooO00o HISPj7KHQ7(int i) {
        OooO0o oooO0o = this.o0000OO0;
        Matcher HISPj7KHQ7 = OooO0o.HISPj7KHQ7(oooO0o);
        C8302SJowARcXwM o0000oo = C6676OooO0o.o0000oo(HISPj7KHQ7.start(i), HISPj7KHQ7.end(i));
        if (o0000oo.OooO0O0().intValue() < 0) {
            return null;
        }
        String group = OooO0o.HISPj7KHQ7(oooO0o).group(i);
        C8255OooO0o0.OooOO0o(group, "group(...)");
        return new OooO00o(group, o0000oo);
    }

    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj == null ? true : obj instanceof OooO00o)) {
            return false;
        }
        return super.contains((OooO00o) obj);
    }

    public final int getSize() {
        return OooO0o.HISPj7KHQ7(this.o0000OO0).groupCount() + 1;
    }

    public final boolean isEmpty() {
        return false;
    }

    public final Iterator iterator() {
        return new C8309OooO(C8313OooO0Oo.cWbN6pumKk(OooOO0.o000000(new C8301R7N8DF4OVS(0, size() - 1, 1)), new C8260OooOO0o(this, 1)));
    }
}
