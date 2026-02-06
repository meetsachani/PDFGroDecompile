package oOOO0O0O.oO0oo0oo;

import java.util.Iterator;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO0oo0oo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C8613cWbN6pumKk implements Iterator, C8271HISPj7KHQ7 {
    private int elementsLeft;
    public final /* synthetic */ SerialDescriptor o0000OO0;

    public C8613cWbN6pumKk(SerialDescriptor serialDescriptor) {
        this.o0000OO0 = serialDescriptor;
        this.elementsLeft = serialDescriptor.DxDJysLV5r();
    }

    public final boolean hasNext() {
        return this.elementsLeft > 0;
    }

    public final Object next() {
        SerialDescriptor serialDescriptor = this.o0000OO0;
        int DxDJysLV5r = serialDescriptor.DxDJysLV5r();
        int i = this.elementsLeft;
        this.elementsLeft = i - 1;
        return serialDescriptor.cWbN6pumKk(DxDJysLV5r - i);
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
