package oOOO0O0O.o0Ooo;

import com.google.common.collect.BoundType;
import java.util.Iterator;
import java.util.NavigableSet;
import oOOO0O0O.o00O0O.SJowARcXwM;

/* renamed from: oOOO0O0O.o0Ooo.o000oOoo  reason: case insensitive filesystem */
public final class C5276o000oOoo extends C5274o000o0oo implements NavigableSet {
    public final Object ceiling(Object obj) {
        return SJowARcXwM.OooO00o(DxDJysLV5r().tailMultiset(obj, BoundType.CLOSED).firstEntry());
    }

    public final Iterator descendingIterator() {
        return ((C5274o000o0oo) descendingSet()).iterator();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o0Ooo.o000o0oo, java.util.NavigableSet] */
    public final NavigableSet descendingSet() {
        return new C5274o000o0oo(DxDJysLV5r().descendingMultiset());
    }

    public final Object floor(Object obj) {
        return SJowARcXwM.OooO00o(DxDJysLV5r().headMultiset(obj, BoundType.CLOSED).lastEntry());
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o0Ooo.o000o0oo, java.util.NavigableSet] */
    public final NavigableSet headSet(Object obj, boolean z) {
        return new C5274o000o0oo(DxDJysLV5r().headMultiset(obj, BoundType.forBoolean(z)));
    }

    public final Object higher(Object obj) {
        return SJowARcXwM.OooO00o(DxDJysLV5r().tailMultiset(obj, BoundType.OPEN).firstEntry());
    }

    public final Object lower(Object obj) {
        return SJowARcXwM.OooO00o(DxDJysLV5r().headMultiset(obj, BoundType.OPEN).lastEntry());
    }

    public final Object pollFirst() {
        return SJowARcXwM.OooO00o(DxDJysLV5r().pollFirstEntry());
    }

    public final Object pollLast() {
        return SJowARcXwM.OooO00o(DxDJysLV5r().pollLastEntry());
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o0Ooo.o000o0oo, java.util.NavigableSet] */
    public final NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
        return new C5274o000o0oo(DxDJysLV5r().subMultiset(obj, BoundType.forBoolean(z), obj2, BoundType.forBoolean(z2)));
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o0Ooo.o000o0oo, java.util.NavigableSet] */
    public final NavigableSet tailSet(Object obj, boolean z) {
        return new C5274o000o0oo(DxDJysLV5r().tailMultiset(obj, BoundType.forBoolean(z)));
    }
}
