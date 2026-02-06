package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.ImmutableSet;
import java.util.Iterator;
import oOOO0O0O.oO00OOO.C7289OooO0o0;
import oOOO0O0O.oO00OOO.OooOO0O;

/* renamed from: oOOO0O0O.oOo00Oo0.Oooo0OO  reason: case insensitive filesystem */
public abstract class C9790Oooo0OO implements Iterable {
    private final Iterable<Object> iterable;

    public C9790Oooo0OO() {
        this.iterable = this;
    }

    public static C9790Oooo0OO Wja3o2vx62(Iterable iterable2) {
        return iterable2 instanceof C9790Oooo0OO ? (C9790Oooo0OO) iterable2 : new C9789Oooo0O0(iterable2, iterable2);
    }

    public final ImmutableSet DxDJysLV5r() {
        return ImmutableSet.copyOf(this.iterable);
    }

    public final C9790Oooo0OO HISPj7KHQ7(OooOO0O oooOO0O) {
        Iterable<Object> iterable2 = this.iterable;
        iterable2.getClass();
        oooOO0O.getClass();
        return Wja3o2vx62(new o00Ooo(iterable2, oooOO0O, 0));
    }

    public final String toString() {
        Iterator<Object> it2 = this.iterable.iterator();
        C7289OooO0o0 oooO0o0 = C9772OooOOOo.HISPj7KHQ7;
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        oooO0o0.Wja3o2vx62(sb, it2);
        sb.append(']');
        return sb.toString();
    }

    public C9790Oooo0OO(Iterable iterable2) {
        iterable2.getClass();
        this.iterable = iterable2;
    }
}
