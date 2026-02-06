package kotlin.collections.builders;

import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.collections.builders.ListBuilder;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public final class HISPj7KHQ7 implements ListIterator, C8271HISPj7KHQ7 {
    private int expectedModCount;
    private int index;
    private int lastIndex = -1;
    @NotNull
    private final ListBuilder.BuilderSubList<Object> list;

    public HISPj7KHQ7(ListBuilder.BuilderSubList builderSubList, int i) {
        C8255OooO0o0.OooOOO0(builderSubList, "list");
        this.list = builderSubList;
        this.index = i;
        this.expectedModCount = builderSubList.modCount;
    }

    public final void HISPj7KHQ7() {
        if (this.list.root.modCount != this.expectedModCount) {
            throw new ConcurrentModificationException();
        }
    }

    public final void add(Object obj) {
        HISPj7KHQ7();
        ListBuilder.BuilderSubList<Object> builderSubList = this.list;
        int i = this.index;
        this.index = i + 1;
        builderSubList.add(i, obj);
        this.lastIndex = -1;
        this.expectedModCount = this.list.modCount;
    }

    public final boolean hasNext() {
        return this.index < this.list.length;
    }

    public final boolean hasPrevious() {
        return this.index > 0;
    }

    public final Object next() {
        HISPj7KHQ7();
        if (this.index < this.list.length) {
            int i = this.index;
            this.index = i + 1;
            this.lastIndex = i;
            return this.list.backing[this.list.offset + this.lastIndex];
        }
        throw new NoSuchElementException();
    }

    public final int nextIndex() {
        return this.index;
    }

    public final Object previous() {
        HISPj7KHQ7();
        int i = this.index;
        if (i > 0) {
            int i2 = i - 1;
            this.index = i2;
            this.lastIndex = i2;
            return this.list.backing[this.list.offset + this.lastIndex];
        }
        throw new NoSuchElementException();
    }

    public final int previousIndex() {
        return this.index - 1;
    }

    public final void remove() {
        HISPj7KHQ7();
        int i = this.lastIndex;
        if (i != -1) {
            this.list.remove(i);
            this.index = this.lastIndex;
            this.lastIndex = -1;
            this.expectedModCount = this.list.modCount;
            return;
        }
        throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
    }

    public final void set(Object obj) {
        HISPj7KHQ7();
        int i = this.lastIndex;
        if (i != -1) {
            this.list.set(i, obj);
            return;
        }
        throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
    }
}
