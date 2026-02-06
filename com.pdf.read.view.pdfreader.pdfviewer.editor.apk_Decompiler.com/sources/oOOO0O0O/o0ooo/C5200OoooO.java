package oOOO0O0O.o0Ooo;

import com.google.common.base.Optional;
import com.google.common.collect.ImmutableSet;
import oOOO0O0O.o0Ooo0oO.C5380OooOOo0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: oOOO0O0O.o0Ooo.OoooO  reason: case insensitive filesystem */
public abstract class C5200OoooO implements Iterable {
    private final Optional<Iterable<Object>> iterableDelegate;

    public C5200OoooO() {
        this.iterableDelegate = Optional.absent();
    }

    public static C5200OoooO Wja3o2vx62(Iterable iterable) {
        return iterable instanceof C5200OoooO ? (C5200OoooO) iterable : new C5203OoooO0O(iterable, iterable);
    }

    public final ImmutableSet DxDJysLV5r() {
        return ImmutableSet.copyOf(this.iterableDelegate.or(this));
    }

    public final C5200OoooO HISPj7KHQ7(C5380OooOOo0 oooOOo0) {
        Iterable or = this.iterableDelegate.or(this);
        or.getClass();
        oooOOo0.getClass();
        return Wja3o2vx62(new o0OO00O(or, oooOOo0, 0));
    }

    public final String toString() {
        return C9591OooOO0o.Oooo(this.iterableDelegate.or(this));
    }

    public C5200OoooO(Iterable iterable) {
        this.iterableDelegate = Optional.of(iterable);
    }
}
