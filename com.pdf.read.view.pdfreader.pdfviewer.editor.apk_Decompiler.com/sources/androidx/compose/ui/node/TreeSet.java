package androidx.compose.ui.node;

import java.util.Comparator;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class TreeSet<E> extends java.util.TreeSet<E> {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TreeSet(Comparator<? super E> comparator) {
        super(comparator);
        C8255OooO0o0.OooOOO0(comparator, "comparator");
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public final /* bridge */ int size() {
        return getSize();
    }
}
