package kotlin.collections.builders;

import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO0.OooO00o;
import oOOO0O0O.oO0oO0.cWbN6pumKk;
import oOOO0O0O.oO0oO0.eyd3OXAZgV;
import oOOO0O0O.oO0oO0O0.C8225HISPj7KHQ7;
import oOOO0O0O.oO0oO0O0.C8234Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ListBuilder<E> extends OooO00o implements List<E>, RandomAccess, Serializable {
    @NotNull
    private static final C8225HISPj7KHQ7 Companion = new Object();
    @NotNull
    private static final ListBuilder Empty;
    /* access modifiers changed from: private */
    @NotNull
    public E[] backing;
    /* access modifiers changed from: private */
    public boolean isReadOnly;
    /* access modifiers changed from: private */
    public int length;

    public static final class BuilderSubList<E> extends OooO00o implements List<E>, RandomAccess, Serializable {
        /* access modifiers changed from: private */
        @NotNull
        public E[] backing;
        /* access modifiers changed from: private */
        public int length;
        /* access modifiers changed from: private */
        public final int offset;
        @Nullable
        private final BuilderSubList<E> parent;
        /* access modifiers changed from: private */
        @NotNull
        public final ListBuilder<E> root;

        public BuilderSubList(@NotNull E[] eArr, int i, int i2, @Nullable BuilderSubList<E> builderSubList, @NotNull ListBuilder<E> listBuilder) {
            C8255OooO0o0.OooOOO0(eArr, "backing");
            C8255OooO0o0.OooOOO0(listBuilder, "root");
            this.backing = eArr;
            this.offset = i;
            this.length = i2;
            this.parent = builderSubList;
            this.root = listBuilder;
            this.modCount = listBuilder.modCount;
        }

        private final void addAllInternal(int i, Collection<? extends E> collection, int i2) {
            registerModification();
            BuilderSubList<E> builderSubList = this.parent;
            if (builderSubList != null) {
                builderSubList.addAllInternal(i, collection, i2);
            } else {
                this.root.addAllInternal(i, collection, i2);
            }
            this.backing = this.root.backing;
            this.length += i2;
        }

        private final void addAtInternal(int i, E e) {
            registerModification();
            BuilderSubList<E> builderSubList = this.parent;
            if (builderSubList != null) {
                builderSubList.addAtInternal(i, e);
            } else {
                this.root.addAtInternal(i, e);
            }
            this.backing = this.root.backing;
            this.length++;
        }

        private final void checkForComodification() {
            if (this.root.modCount != this.modCount) {
                throw new ConcurrentModificationException();
            }
        }

        private final void checkIsMutable() {
            if (isReadOnly()) {
                throw new UnsupportedOperationException();
            }
        }

        private final boolean contentEquals(List<?> list) {
            return DxDJysLV5r.BsUTWEAMAI(this.backing, this.offset, this.length, list);
        }

        private final boolean isReadOnly() {
            return this.root.isReadOnly;
        }

        private final void registerModification() {
            this.modCount++;
        }

        private final E removeAtInternal(int i) {
            registerModification();
            BuilderSubList<E> builderSubList = this.parent;
            this.length--;
            return builderSubList != null ? builderSubList.removeAtInternal(i) : this.root.removeAtInternal(i);
        }

        private final void removeRangeInternal(int i, int i2) {
            if (i2 > 0) {
                registerModification();
            }
            BuilderSubList<E> builderSubList = this.parent;
            if (builderSubList != null) {
                builderSubList.removeRangeInternal(i, i2);
            } else {
                this.root.removeRangeInternal(i, i2);
            }
            this.length -= i2;
        }

        private final int retainOrRemoveAllInternal(int i, int i2, Collection<? extends E> collection, boolean z) {
            BuilderSubList<E> builderSubList = this.parent;
            int retainOrRemoveAllInternal = builderSubList != null ? builderSubList.retainOrRemoveAllInternal(i, i2, collection, z) : this.root.retainOrRemoveAllInternal(i, i2, collection, z);
            if (retainOrRemoveAllInternal > 0) {
                registerModification();
            }
            this.length -= retainOrRemoveAllInternal;
            return retainOrRemoveAllInternal;
        }

        private final Object writeReplace() {
            if (isReadOnly()) {
                return new SerializedCollection(this, 0);
            }
            throw new NotSerializableException("The list cannot be serialized while it is being built.");
        }

        public boolean add(E e) {
            checkIsMutable();
            checkForComodification();
            addAtInternal(this.offset + this.length, e);
            return true;
        }

        public boolean addAll(@NotNull Collection<? extends E> collection) {
            C8255OooO0o0.OooOOO0(collection, "elements");
            checkIsMutable();
            checkForComodification();
            int size = collection.size();
            addAllInternal(this.offset + this.length, collection, size);
            return size > 0;
        }

        public void clear() {
            checkIsMutable();
            checkForComodification();
            removeRangeInternal(this.offset, this.length);
        }

        public boolean equals(@Nullable Object obj) {
            checkForComodification();
            return obj == this || ((obj instanceof List) && contentEquals((List) obj));
        }

        public E get(int i) {
            checkForComodification();
            eyd3OXAZgV eyd3oxazgv = cWbN6pumKk.Companion;
            int i2 = this.length;
            eyd3oxazgv.getClass();
            eyd3OXAZgV.HISPj7KHQ7(i, i2);
            return this.backing[this.offset + i];
        }

        public int getSize() {
            checkForComodification();
            return this.length;
        }

        public int hashCode() {
            checkForComodification();
            E[] eArr = this.backing;
            int i = this.offset;
            int i2 = this.length;
            int i3 = 1;
            for (int i4 = 0; i4 < i2; i4++) {
                E e = eArr[i + i4];
                i3 = (i3 * 31) + (e != null ? e.hashCode() : 0);
            }
            return i3;
        }

        public int indexOf(Object obj) {
            checkForComodification();
            for (int i = 0; i < this.length; i++) {
                if (C8255OooO0o0.OooO0o(this.backing[this.offset + i], obj)) {
                    return i;
                }
            }
            return -1;
        }

        public boolean isEmpty() {
            checkForComodification();
            return this.length == 0;
        }

        @NotNull
        public Iterator<E> iterator() {
            return listIterator(0);
        }

        public int lastIndexOf(Object obj) {
            checkForComodification();
            for (int i = this.length - 1; i >= 0; i--) {
                if (C8255OooO0o0.OooO0o(this.backing[this.offset + i], obj)) {
                    return i;
                }
            }
            return -1;
        }

        @NotNull
        public ListIterator<E> listIterator() {
            return listIterator(0);
        }

        public boolean remove(Object obj) {
            checkIsMutable();
            checkForComodification();
            int indexOf = indexOf(obj);
            if (indexOf >= 0) {
                remove(indexOf);
            }
            return indexOf >= 0;
        }

        public boolean removeAll(@NotNull Collection<? extends Object> collection) {
            C8255OooO0o0.OooOOO0(collection, "elements");
            checkIsMutable();
            checkForComodification();
            return retainOrRemoveAllInternal(this.offset, this.length, collection, false) > 0;
        }

        public E removeAt(int i) {
            checkIsMutable();
            checkForComodification();
            eyd3OXAZgV eyd3oxazgv = cWbN6pumKk.Companion;
            int i2 = this.length;
            eyd3oxazgv.getClass();
            eyd3OXAZgV.HISPj7KHQ7(i, i2);
            return removeAtInternal(this.offset + i);
        }

        public boolean retainAll(@NotNull Collection<? extends Object> collection) {
            C8255OooO0o0.OooOOO0(collection, "elements");
            checkIsMutable();
            checkForComodification();
            return retainOrRemoveAllInternal(this.offset, this.length, collection, true) > 0;
        }

        public E set(int i, E e) {
            checkIsMutable();
            checkForComodification();
            eyd3OXAZgV eyd3oxazgv = cWbN6pumKk.Companion;
            int i2 = this.length;
            eyd3oxazgv.getClass();
            eyd3OXAZgV.HISPj7KHQ7(i, i2);
            E[] eArr = this.backing;
            int i3 = this.offset + i;
            E e2 = eArr[i3];
            eArr[i3] = e;
            return e2;
        }

        @NotNull
        public List<E> subList(int i, int i2) {
            eyd3OXAZgV eyd3oxazgv = cWbN6pumKk.Companion;
            int i3 = this.length;
            eyd3oxazgv.getClass();
            eyd3OXAZgV.eyd3OXAZgV(i, i2, i3);
            return new BuilderSubList(this.backing, this.offset + i, i2 - i, this, this.root);
        }

        @NotNull
        public <T> T[] toArray(@NotNull T[] tArr) {
            C8255OooO0o0.OooOOO0(tArr, "array");
            checkForComodification();
            int length2 = tArr.length;
            int i = this.length;
            if (length2 < i) {
                E[] eArr = this.backing;
                int i2 = this.offset;
                T[] copyOfRange = Arrays.copyOfRange(eArr, i2, i + i2, tArr.getClass());
                C8255OooO0o0.OooOO0o(copyOfRange, "copyOfRange(...)");
                return copyOfRange;
            }
            E[] eArr2 = this.backing;
            int i3 = this.offset;
            C8179OooO0oO.Oooooo0(eArr2, 0, tArr, i3, i + i3);
            C8368OooOo0o.OooooOO(this.length, tArr);
            return tArr;
        }

        @NotNull
        public String toString() {
            checkForComodification();
            return DxDJysLV5r.R7N8DF4OVS(this.backing, this.offset, this.length, this);
        }

        @NotNull
        public ListIterator<E> listIterator(int i) {
            checkForComodification();
            eyd3OXAZgV eyd3oxazgv = cWbN6pumKk.Companion;
            int i2 = this.length;
            eyd3oxazgv.getClass();
            eyd3OXAZgV.Wja3o2vx62(i, i2);
            return new HISPj7KHQ7(this, i);
        }

        public void add(int i, E e) {
            checkIsMutable();
            checkForComodification();
            eyd3OXAZgV eyd3oxazgv = cWbN6pumKk.Companion;
            int i2 = this.length;
            eyd3oxazgv.getClass();
            eyd3OXAZgV.Wja3o2vx62(i, i2);
            addAtInternal(this.offset + i, e);
        }

        public boolean addAll(int i, @NotNull Collection<? extends E> collection) {
            C8255OooO0o0.OooOOO0(collection, "elements");
            checkIsMutable();
            checkForComodification();
            eyd3OXAZgV eyd3oxazgv = cWbN6pumKk.Companion;
            int i2 = this.length;
            eyd3oxazgv.getClass();
            eyd3OXAZgV.Wja3o2vx62(i, i2);
            int size = collection.size();
            addAllInternal(this.offset + i, collection, size);
            return size > 0;
        }

        @NotNull
        public Object[] toArray() {
            checkForComodification();
            E[] eArr = this.backing;
            int i = this.offset;
            return C8179OooO0oO.ooOO(eArr, i, this.length + i);
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0oO0O0.HISPj7KHQ7, java.lang.Object] */
    static {
        ListBuilder listBuilder = new ListBuilder(0);
        listBuilder.isReadOnly = true;
        Empty = listBuilder;
    }

    public ListBuilder() {
        this(0, 1, (C8263OyIbF7L6XB) null);
    }

    /* access modifiers changed from: private */
    public final void addAllInternal(int i, Collection<? extends E> collection, int i2) {
        registerModification();
        insertAtInternal(i, i2);
        Iterator<? extends E> it2 = collection.iterator();
        for (int i3 = 0; i3 < i2; i3++) {
            this.backing[i + i3] = it2.next();
        }
    }

    /* access modifiers changed from: private */
    public final void addAtInternal(int i, E e) {
        registerModification();
        insertAtInternal(i, 1);
        this.backing[i] = e;
    }

    private final void checkIsMutable() {
        if (this.isReadOnly) {
            throw new UnsupportedOperationException();
        }
    }

    private final boolean contentEquals(List<?> list) {
        return DxDJysLV5r.BsUTWEAMAI(this.backing, 0, this.length, list);
    }

    private final void ensureCapacityInternal(int i) {
        if (i >= 0) {
            E[] eArr = this.backing;
            if (i > eArr.length) {
                eyd3OXAZgV eyd3oxazgv = cWbN6pumKk.Companion;
                int length2 = eArr.length;
                eyd3oxazgv.getClass();
                int DxDJysLV5r = eyd3OXAZgV.DxDJysLV5r(length2, i);
                E[] eArr2 = this.backing;
                C8255OooO0o0.OooOOO0(eArr2, "<this>");
                E[] copyOf = Arrays.copyOf(eArr2, DxDJysLV5r);
                C8255OooO0o0.OooOO0o(copyOf, "copyOf(...)");
                this.backing = copyOf;
                return;
            }
            return;
        }
        throw new OutOfMemoryError();
    }

    private final void ensureExtraCapacity(int i) {
        ensureCapacityInternal(this.length + i);
    }

    private final void insertAtInternal(int i, int i2) {
        ensureExtraCapacity(i2);
        E[] eArr = this.backing;
        C8179OooO0oO.Oooooo0(eArr, i + i2, eArr, i, this.length);
        this.length += i2;
    }

    private final void registerModification() {
        this.modCount++;
    }

    /* access modifiers changed from: private */
    public final E removeAtInternal(int i) {
        registerModification();
        E[] eArr = this.backing;
        E e = eArr[i];
        C8179OooO0oO.Oooooo0(eArr, i, eArr, i + 1, this.length);
        E[] eArr2 = this.backing;
        C8255OooO0o0.OooOOO0(eArr2, "<this>");
        eArr2[this.length - 1] = null;
        this.length--;
        return e;
    }

    /* access modifiers changed from: private */
    public final void removeRangeInternal(int i, int i2) {
        if (i2 > 0) {
            registerModification();
        }
        E[] eArr = this.backing;
        C8179OooO0oO.Oooooo0(eArr, i, eArr, i + i2, this.length);
        E[] eArr2 = this.backing;
        int i3 = this.length;
        DxDJysLV5r.OooOoO(eArr2, i3 - i2, i3);
        this.length -= i2;
    }

    /* access modifiers changed from: private */
    public final int retainOrRemoveAllInternal(int i, int i2, Collection<? extends E> collection, boolean z) {
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            int i5 = i + i3;
            if (collection.contains(this.backing[i5]) == z) {
                E[] eArr = this.backing;
                i3++;
                eArr[i4 + i] = eArr[i5];
                i4++;
            } else {
                i3++;
            }
        }
        int i6 = i2 - i4;
        E[] eArr2 = this.backing;
        C8179OooO0oO.Oooooo0(eArr2, i + i4, eArr2, i2 + i, this.length);
        E[] eArr3 = this.backing;
        int i7 = this.length;
        DxDJysLV5r.OooOoO(eArr3, i7 - i6, i7);
        if (i6 > 0) {
            registerModification();
        }
        this.length -= i6;
        return i6;
    }

    private final Object writeReplace() {
        if (this.isReadOnly) {
            return new SerializedCollection(this, 0);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    public boolean add(E e) {
        checkIsMutable();
        addAtInternal(this.length, e);
        return true;
    }

    public boolean addAll(@NotNull Collection<? extends E> collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        checkIsMutable();
        int size = collection.size();
        addAllInternal(this.length, collection, size);
        return size > 0;
    }

    @NotNull
    public final List<E> build() {
        checkIsMutable();
        this.isReadOnly = true;
        return this.length > 0 ? this : Empty;
    }

    public void clear() {
        checkIsMutable();
        removeRangeInternal(0, this.length);
    }

    public boolean equals(@Nullable Object obj) {
        return obj == this || ((obj instanceof List) && contentEquals((List) obj));
    }

    public E get(int i) {
        eyd3OXAZgV eyd3oxazgv = cWbN6pumKk.Companion;
        int i2 = this.length;
        eyd3oxazgv.getClass();
        eyd3OXAZgV.HISPj7KHQ7(i, i2);
        return this.backing[i];
    }

    public int getSize() {
        return this.length;
    }

    public int hashCode() {
        E[] eArr = this.backing;
        int i = this.length;
        int i2 = 1;
        for (int i3 = 0; i3 < i; i3++) {
            E e = eArr[i3];
            i2 = (i2 * 31) + (e != null ? e.hashCode() : 0);
        }
        return i2;
    }

    public int indexOf(Object obj) {
        for (int i = 0; i < this.length; i++) {
            if (C8255OooO0o0.OooO0o(this.backing[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.length == 0;
    }

    @NotNull
    public Iterator<E> iterator() {
        return listIterator(0);
    }

    public int lastIndexOf(Object obj) {
        for (int i = this.length - 1; i >= 0; i--) {
            if (C8255OooO0o0.OooO0o(this.backing[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @NotNull
    public ListIterator<E> listIterator() {
        return listIterator(0);
    }

    public boolean remove(Object obj) {
        checkIsMutable();
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            remove(indexOf);
        }
        return indexOf >= 0;
    }

    public boolean removeAll(@NotNull Collection<? extends Object> collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        checkIsMutable();
        return retainOrRemoveAllInternal(0, this.length, collection, false) > 0;
    }

    public E removeAt(int i) {
        checkIsMutable();
        eyd3OXAZgV eyd3oxazgv = cWbN6pumKk.Companion;
        int i2 = this.length;
        eyd3oxazgv.getClass();
        eyd3OXAZgV.HISPj7KHQ7(i, i2);
        return removeAtInternal(i);
    }

    public boolean retainAll(@NotNull Collection<? extends Object> collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        checkIsMutable();
        return retainOrRemoveAllInternal(0, this.length, collection, true) > 0;
    }

    public E set(int i, E e) {
        checkIsMutable();
        eyd3OXAZgV eyd3oxazgv = cWbN6pumKk.Companion;
        int i2 = this.length;
        eyd3oxazgv.getClass();
        eyd3OXAZgV.HISPj7KHQ7(i, i2);
        E[] eArr = this.backing;
        E e2 = eArr[i];
        eArr[i] = e;
        return e2;
    }

    @NotNull
    public List<E> subList(int i, int i2) {
        eyd3OXAZgV eyd3oxazgv = cWbN6pumKk.Companion;
        int i3 = this.length;
        eyd3oxazgv.getClass();
        eyd3OXAZgV.eyd3OXAZgV(i, i2, i3);
        return new BuilderSubList(this.backing, i, i2 - i, (BuilderSubList) null, this);
    }

    @NotNull
    public <T> T[] toArray(@NotNull T[] tArr) {
        C8255OooO0o0.OooOOO0(tArr, "array");
        int length2 = tArr.length;
        int i = this.length;
        if (length2 < i) {
            T[] copyOfRange = Arrays.copyOfRange(this.backing, 0, i, tArr.getClass());
            C8255OooO0o0.OooOO0o(copyOfRange, "copyOfRange(...)");
            return copyOfRange;
        }
        C8179OooO0oO.Oooooo0(this.backing, 0, tArr, 0, i);
        C8368OooOo0o.OooooOO(this.length, tArr);
        return tArr;
    }

    @NotNull
    public String toString() {
        return DxDJysLV5r.R7N8DF4OVS(this.backing, 0, this.length, this);
    }

    public ListBuilder(int i) {
        if (i >= 0) {
            this.backing = new Object[i];
            return;
        }
        throw new IllegalArgumentException("capacity must be non-negative.".toString());
    }

    @NotNull
    public ListIterator<E> listIterator(int i) {
        eyd3OXAZgV eyd3oxazgv = cWbN6pumKk.Companion;
        int i2 = this.length;
        eyd3oxazgv.getClass();
        eyd3OXAZgV.Wja3o2vx62(i, i2);
        return new C8234Wja3o2vx62(this, i);
    }

    public void add(int i, E e) {
        checkIsMutable();
        eyd3OXAZgV eyd3oxazgv = cWbN6pumKk.Companion;
        int i2 = this.length;
        eyd3oxazgv.getClass();
        eyd3OXAZgV.Wja3o2vx62(i, i2);
        addAtInternal(i, e);
    }

    public boolean addAll(int i, @NotNull Collection<? extends E> collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        checkIsMutable();
        eyd3OXAZgV eyd3oxazgv = cWbN6pumKk.Companion;
        int i2 = this.length;
        eyd3oxazgv.getClass();
        eyd3OXAZgV.Wja3o2vx62(i, i2);
        int size = collection.size();
        addAllInternal(i, collection, size);
        return size > 0;
    }

    @NotNull
    public Object[] toArray() {
        return C8179OooO0oO.ooOO(this.backing, 0, this.length);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ListBuilder(int i, int i2, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i2 & 1) != 0 ? 10 : i);
    }
}
