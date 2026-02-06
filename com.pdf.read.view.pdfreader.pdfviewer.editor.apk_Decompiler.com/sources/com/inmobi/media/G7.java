package com.inmobi.media;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

public final class G7 implements Iterator, C8271HISPj7KHQ7 {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ H7 f4356b;

    public G7(H7 h7) {
        this.f4356b = h7;
    }

    public final boolean hasNext() {
        return this.a < this.f4356b.B;
    }

    public final Object next() {
        try {
            ArrayList arrayList = this.f4356b.A;
            int i = this.a;
            this.a = i + 1;
            D7 d7 = (D7) arrayList.get(i);
            C8255OooO0o0.OooOO0(d7);
            return d7;
        } catch (IndexOutOfBoundsException e) {
            this.a--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
