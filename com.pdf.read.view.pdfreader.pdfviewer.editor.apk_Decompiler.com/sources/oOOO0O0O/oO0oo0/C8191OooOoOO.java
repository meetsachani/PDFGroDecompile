package oOOO0O0O.oO0oO0;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoO.C8301R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oO0.OooOoOO  reason: case insensitive filesystem */
public final class C8191OooOoOO extends cWbN6pumKk {
    /* access modifiers changed from: private */
    @NotNull
    public final List<Object> delegate;

    public C8191OooOoOO(List list) {
        C8255OooO0o0.OooOOO0(list, "delegate");
        this.delegate = list;
    }

    public final Object get(int i) {
        List<Object> list = this.delegate;
        if (i >= 0 && i <= OooOO0O.o00Oo0(this)) {
            return list.get(OooOO0O.o00Oo0(this) - i);
        }
        StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "Element index ", " must be in range [");
        OooOO0.append(new C8301R7N8DF4OVS(0, OooOO0O.o00Oo0(this), 1));
        OooOO0.append("].");
        throw new IndexOutOfBoundsException(OooOO0.toString());
    }

    public final int getSize() {
        return this.delegate.size();
    }

    public final Iterator iterator() {
        return new C8189OooOoO(this, 0);
    }

    public final ListIterator listIterator() {
        return new C8189OooOoO(this, 0);
    }

    public final ListIterator listIterator(int i) {
        return new C8189OooOoO(this, i);
    }
}
