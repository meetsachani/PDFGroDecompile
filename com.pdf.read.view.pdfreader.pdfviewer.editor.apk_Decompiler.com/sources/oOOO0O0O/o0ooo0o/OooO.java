package oOOO0O0O.o0OOO0o;

import java.util.Iterator;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

public abstract class OooO implements Iterator, C8271HISPj7KHQ7 {
    private Object[] buffer = C3458OooO0oo.EMPTY.OooO00o();
    private int dataSize;
    private int index;

    public final Object[] BsUTWEAMAI() {
        return this.buffer;
    }

    public final C3458OooO0oo DxDJysLV5r() {
        SJowARcXwM();
        Object obj = this.buffer[this.index];
        C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        return (C3458OooO0oo) obj;
    }

    public final Object HISPj7KHQ7() {
        return this.buffer[this.index];
    }

    public final void OooO00o() {
        this.index += 2;
    }

    public final void OooO0O0() {
        SJowARcXwM();
        this.index++;
    }

    public final void OooO0OO(Object[] objArr, int i, int i2) {
        this.buffer = objArr;
        this.dataSize = i;
        this.index = i2;
    }

    public final void OooO0Oo(int i) {
        this.index = i;
    }

    public final int R7N8DF4OVS() {
        return this.index;
    }

    public final boolean SJowARcXwM() {
        return this.index < this.buffer.length;
    }

    public final boolean cWbN6pumKk() {
        return this.index < this.dataSize;
    }

    public final boolean hasNext() {
        return cWbN6pumKk();
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
