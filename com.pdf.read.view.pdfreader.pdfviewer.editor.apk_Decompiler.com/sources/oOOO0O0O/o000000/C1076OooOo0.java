package oOOO0O0O.o000000;

import java.util.ListIterator;
import kotlin.jvm.internal.Ref$IntRef;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

/* renamed from: oOOO0O0O.o000000.OooOo0  reason: case insensitive filesystem */
public final class C1076OooOo0 implements ListIterator, C8271HISPj7KHQ7 {
    public final /* synthetic */ C1077OooOo0O o0000OO;
    public final /* synthetic */ Ref$IntRef o0000OO0;

    public C1076OooOo0(Ref$IntRef ref$IntRef, C1077OooOo0O oooOo0O) {
        this.o0000OO0 = ref$IntRef;
        this.o0000OO = oooOo0O;
    }

    public final void add(Object obj) {
        throw new IllegalStateException("Cannot modify a state list through an iterator".toString());
    }

    public final boolean hasNext() {
        return this.o0000OO0.element < this.o0000OO.size() - 1;
    }

    public final boolean hasPrevious() {
        return this.o0000OO0.element >= 0;
    }

    public final Object next() {
        Ref$IntRef ref$IntRef = this.o0000OO0;
        int i = ref$IntRef.element + 1;
        C1077OooOo0O oooOo0O = this.o0000OO;
        C1069OooO0oO.Wja3o2vx62(i, oooOo0O.size());
        ref$IntRef.element = i;
        return oooOo0O.get(i);
    }

    public final int nextIndex() {
        return this.o0000OO0.element + 1;
    }

    public final Object previous() {
        Ref$IntRef ref$IntRef = this.o0000OO0;
        int i = ref$IntRef.element;
        C1077OooOo0O oooOo0O = this.o0000OO;
        C1069OooO0oO.Wja3o2vx62(i, oooOo0O.size());
        ref$IntRef.element = i - 1;
        return oooOo0O.get(i);
    }

    public final int previousIndex() {
        return this.o0000OO0.element;
    }

    public final void remove() {
        throw new IllegalStateException("Cannot modify a state list through an iterator".toString());
    }

    public final void set(Object obj) {
        throw new IllegalStateException("Cannot modify a state list through an iterator".toString());
    }
}
