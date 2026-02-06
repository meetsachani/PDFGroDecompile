package oOOO0O0O.o000Oooo;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

/* renamed from: oOOO0O0O.o000Oooo.OoooOoO  reason: case insensitive filesystem */
public final class C1551OoooOoO implements Iterator, C8271HISPj7KHQ7 {
    private int index;
    public final /* synthetic */ ViewGroup o0000OO0;

    public C1551OoooOoO(ViewGroup viewGroup) {
        this.o0000OO0 = viewGroup;
    }

    public final boolean hasNext() {
        return this.index < this.o0000OO0.getChildCount();
    }

    public final Object next() {
        int i = this.index;
        this.index = i + 1;
        View childAt = this.o0000OO0.getChildAt(i);
        if (childAt != null) {
            return childAt;
        }
        throw new IndexOutOfBoundsException();
    }

    public final void remove() {
        int i = this.index - 1;
        this.index = i;
        this.o0000OO0.removeViewAt(i);
    }
}
