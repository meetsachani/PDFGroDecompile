package com.google.common.collect;

import com.google.common.primitives.HISPj7KHQ7;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo.C5190OooOooo;
import oOOO0O0O.o0Ooo.C5216Oooooo0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

class CompactHashSet<E> extends AbstractSet<E> implements Serializable {
    static final double HASH_FLOODING_FPP = 0.001d;
    private static final int MAX_HASH_BUCKET_LENGTH = 9;
    transient Object[] elements;
    private transient int[] entries;
    /* access modifiers changed from: private */
    public transient int metadata;
    private transient int size;
    private transient Object table;

    public CompactHashSet() {
        init(3);
    }

    public static <E> CompactHashSet<E> create() {
        return new CompactHashSet<>();
    }

    private Set<E> createHashFloodingResistantDelegate(int i) {
        return new LinkedHashSet(i, 1.0f);
    }

    public static <E> CompactHashSet<E> createWithExpectedSize(int i) {
        return new CompactHashSet<>(i);
    }

    /* access modifiers changed from: private */
    public E element(int i) {
        return requireElements()[i];
    }

    private int entry(int i) {
        return requireEntries()[i];
    }

    private int hashTableMask() {
        return (1 << (this.metadata & 31)) - 1;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        int readInt = objectInputStream.readInt();
        if (readInt >= 0) {
            init(readInt);
            for (int i = 0; i < readInt; i++) {
                add(objectInputStream.readObject());
            }
            return;
        }
        throw new InvalidObjectException(C2371HISPj7KHQ7.cWbN6pumKk(readInt, "Invalid size: "));
    }

    private Object[] requireElements() {
        Object[] objArr = this.elements;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    private int[] requireEntries() {
        int[] iArr = this.entries;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    private Object requireTable() {
        Object obj = this.table;
        Objects.requireNonNull(obj);
        return obj;
    }

    private void resizeMeMaybe(int i) {
        int min;
        int length = requireEntries().length;
        if (i > length && (min = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            resizeEntries(min);
        }
    }

    private int resizeTable(int i, int i2, int i3, int i4) {
        Object HISPj7KHQ7 = C5190OooOooo.HISPj7KHQ7(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            C5190OooOooo.R7N8DF4OVS(i3 & i5, i4 + 1, HISPj7KHQ7);
        }
        Object requireTable = requireTable();
        int[] requireEntries = requireEntries();
        for (int i6 = 0; i6 <= i; i6++) {
            int BsUTWEAMAI = C5190OooOooo.BsUTWEAMAI(i6, requireTable);
            while (BsUTWEAMAI != 0) {
                int i7 = BsUTWEAMAI - 1;
                int i8 = requireEntries[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int BsUTWEAMAI2 = C5190OooOooo.BsUTWEAMAI(i10, HISPj7KHQ7);
                C5190OooOooo.R7N8DF4OVS(i10, BsUTWEAMAI, HISPj7KHQ7);
                requireEntries[i7] = C5190OooOooo.Wja3o2vx62(i9, BsUTWEAMAI2, i5);
                BsUTWEAMAI = i8 & i;
            }
        }
        this.table = HISPj7KHQ7;
        setHashTableMask(i5);
        return i5;
    }

    private void setElement(int i, E e) {
        requireElements()[i] = e;
    }

    private void setEntry(int i, int i2) {
        requireEntries()[i] = i2;
    }

    private void setHashTableMask(int i) {
        this.metadata = C5190OooOooo.Wja3o2vx62(this.metadata, 32 - Integer.numberOfLeadingZeros(i), 31);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            objectOutputStream.writeObject(it2.next());
        }
    }

    public boolean add(E e) {
        if (needsAllocArrays()) {
            allocArrays();
        }
        Set delegateOrNull = delegateOrNull();
        if (delegateOrNull != null) {
            return delegateOrNull.add(e);
        }
        int[] requireEntries = requireEntries();
        Object[] requireElements = requireElements();
        int i = this.size;
        int i2 = i + 1;
        int eyd3OXAZgV = C5216Oooooo0.eyd3OXAZgV(e);
        int hashTableMask = hashTableMask();
        int i3 = eyd3OXAZgV & hashTableMask;
        int BsUTWEAMAI = C5190OooOooo.BsUTWEAMAI(i3, requireTable());
        if (BsUTWEAMAI != 0) {
            int i4 = ~hashTableMask;
            int i5 = eyd3OXAZgV & i4;
            int i6 = 0;
            while (true) {
                int i7 = BsUTWEAMAI - 1;
                int i8 = requireEntries[i7];
                if ((i8 & i4) == i5 && C4651Wja3o2vx62.OooOo00(e, requireElements[i7])) {
                    return false;
                }
                int i9 = i8 & hashTableMask;
                i6++;
                if (i9 != 0) {
                    BsUTWEAMAI = i9;
                } else if (i6 >= 9) {
                    return convertToHashFloodingResistantImplementation().add(e);
                } else {
                    if (i2 > hashTableMask) {
                        hashTableMask = resizeTable(hashTableMask, C5190OooOooo.eyd3OXAZgV(hashTableMask), eyd3OXAZgV, i);
                    } else {
                        requireEntries[i7] = C5190OooOooo.Wja3o2vx62(i8, i2, hashTableMask);
                    }
                }
            }
        } else if (i2 > hashTableMask) {
            hashTableMask = resizeTable(hashTableMask, C5190OooOooo.eyd3OXAZgV(hashTableMask), eyd3OXAZgV, i);
        } else {
            C5190OooOooo.R7N8DF4OVS(i3, i2, requireTable());
        }
        resizeMeMaybe(i2);
        insertEntry(i, e, eyd3OXAZgV, hashTableMask);
        this.size = i2;
        incrementModCount();
        return true;
    }

    public int adjustAfterRemove(int i, int i2) {
        return i - 1;
    }

    public int allocArrays() {
        C5505OooOOO0.OoooOoO(needsAllocArrays(), "Arrays already allocated");
        int i = this.metadata;
        int cWbN6pumKk = C5190OooOooo.cWbN6pumKk(i);
        this.table = C5190OooOooo.HISPj7KHQ7(cWbN6pumKk);
        setHashTableMask(cWbN6pumKk - 1);
        this.entries = new int[i];
        this.elements = new Object[i];
        return i;
    }

    public void clear() {
        if (!needsAllocArrays()) {
            incrementModCount();
            Set delegateOrNull = delegateOrNull();
            if (delegateOrNull != null) {
                this.metadata = HISPj7KHQ7.eyd3OXAZgV(size(), 3);
                delegateOrNull.clear();
                this.table = null;
                this.size = 0;
                return;
            }
            Arrays.fill(requireElements(), 0, this.size, (Object) null);
            Object requireTable = requireTable();
            if (requireTable instanceof byte[]) {
                Arrays.fill((byte[]) requireTable, (byte) 0);
            } else if (requireTable instanceof short[]) {
                Arrays.fill((short[]) requireTable, 0);
            } else {
                Arrays.fill((int[]) requireTable, 0);
            }
            Arrays.fill(requireEntries(), 0, this.size, 0);
            this.size = 0;
        }
    }

    public boolean contains(Object obj) {
        if (needsAllocArrays()) {
            return false;
        }
        Set delegateOrNull = delegateOrNull();
        if (delegateOrNull != null) {
            return delegateOrNull.contains(obj);
        }
        int eyd3OXAZgV = C5216Oooooo0.eyd3OXAZgV(obj);
        int hashTableMask = hashTableMask();
        int BsUTWEAMAI = C5190OooOooo.BsUTWEAMAI(eyd3OXAZgV & hashTableMask, requireTable());
        if (BsUTWEAMAI == 0) {
            return false;
        }
        int i = ~hashTableMask;
        int i2 = eyd3OXAZgV & i;
        do {
            int i3 = BsUTWEAMAI - 1;
            int entry = entry(i3);
            if ((entry & i) == i2 && C4651Wja3o2vx62.OooOo00(obj, element(i3))) {
                return true;
            }
            BsUTWEAMAI = entry & hashTableMask;
        } while (BsUTWEAMAI != 0);
        return false;
    }

    public Set<E> convertToHashFloodingResistantImplementation() {
        Set<E> createHashFloodingResistantDelegate = createHashFloodingResistantDelegate(hashTableMask() + 1);
        int firstEntryIndex = firstEntryIndex();
        while (firstEntryIndex >= 0) {
            createHashFloodingResistantDelegate.add(element(firstEntryIndex));
            firstEntryIndex = getSuccessor(firstEntryIndex);
        }
        this.table = createHashFloodingResistantDelegate;
        this.entries = null;
        this.elements = null;
        incrementModCount();
        return createHashFloodingResistantDelegate;
    }

    public Set<E> delegateOrNull() {
        Object obj = this.table;
        if (obj instanceof Set) {
            return (Set) obj;
        }
        return null;
    }

    public int firstEntryIndex() {
        return isEmpty() ? -1 : 0;
    }

    public int getSuccessor(int i) {
        int i2 = i + 1;
        if (i2 < this.size) {
            return i2;
        }
        return -1;
    }

    public void incrementModCount() {
        this.metadata += 32;
    }

    public void init(int i) {
        C5505OooOOO0.Oooo0oO(i >= 0, "Expected size must be >= 0");
        this.metadata = HISPj7KHQ7.eyd3OXAZgV(i, 1);
    }

    public void insertEntry(int i, E e, int i2, int i3) {
        setEntry(i, C5190OooOooo.Wja3o2vx62(i2, 0, i3));
        setElement(i, e);
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public boolean isUsingHashFloodingResistance() {
        return delegateOrNull() != null;
    }

    public Iterator<E> iterator() {
        Set delegateOrNull = delegateOrNull();
        return delegateOrNull != null ? delegateOrNull.iterator() : new C4898OooOo0O(this);
    }

    public void moveLastEntry(int i, int i2) {
        Object requireTable = requireTable();
        int[] requireEntries = requireEntries();
        Object[] requireElements = requireElements();
        int size2 = size();
        int i3 = size2 - 1;
        if (i < i3) {
            Object obj = requireElements[i3];
            requireElements[i] = obj;
            requireElements[i3] = null;
            requireEntries[i] = requireEntries[i3];
            requireEntries[i3] = 0;
            int eyd3OXAZgV = C5216Oooooo0.eyd3OXAZgV(obj) & i2;
            int BsUTWEAMAI = C5190OooOooo.BsUTWEAMAI(eyd3OXAZgV, requireTable);
            if (BsUTWEAMAI == size2) {
                C5190OooOooo.R7N8DF4OVS(eyd3OXAZgV, i + 1, requireTable);
                return;
            }
            while (true) {
                int i4 = BsUTWEAMAI - 1;
                int i5 = requireEntries[i4];
                int i6 = i5 & i2;
                if (i6 == size2) {
                    requireEntries[i4] = C5190OooOooo.Wja3o2vx62(i5, i + 1, i2);
                    return;
                }
                BsUTWEAMAI = i6;
            }
        } else {
            requireElements[i] = null;
            requireEntries[i] = 0;
        }
    }

    public boolean needsAllocArrays() {
        return this.table == null;
    }

    public boolean remove(Object obj) {
        if (needsAllocArrays()) {
            return false;
        }
        Set delegateOrNull = delegateOrNull();
        if (delegateOrNull != null) {
            return delegateOrNull.remove(obj);
        }
        int hashTableMask = hashTableMask();
        int DxDJysLV5r = C5190OooOooo.DxDJysLV5r(obj, (Object) null, hashTableMask, requireTable(), requireEntries(), requireElements(), (Object[]) null);
        if (DxDJysLV5r == -1) {
            return false;
        }
        moveLastEntry(DxDJysLV5r, hashTableMask);
        this.size--;
        incrementModCount();
        return true;
    }

    public void resizeEntries(int i) {
        this.entries = Arrays.copyOf(requireEntries(), i);
        this.elements = Arrays.copyOf(requireElements(), i);
    }

    public int size() {
        Set delegateOrNull = delegateOrNull();
        return delegateOrNull != null ? delegateOrNull.size() : this.size;
    }

    public Object[] toArray() {
        if (needsAllocArrays()) {
            return new Object[0];
        }
        Set delegateOrNull = delegateOrNull();
        return delegateOrNull != null ? delegateOrNull.toArray() : Arrays.copyOf(requireElements(), this.size);
    }

    public void trimToSize() {
        if (!needsAllocArrays()) {
            Set delegateOrNull = delegateOrNull();
            if (delegateOrNull != null) {
                Set createHashFloodingResistantDelegate = createHashFloodingResistantDelegate(size());
                createHashFloodingResistantDelegate.addAll(delegateOrNull);
                this.table = createHashFloodingResistantDelegate;
                return;
            }
            int i = this.size;
            if (i < requireEntries().length) {
                resizeEntries(i);
            }
            int cWbN6pumKk = C5190OooOooo.cWbN6pumKk(i);
            int hashTableMask = hashTableMask();
            if (cWbN6pumKk < hashTableMask) {
                resizeTable(hashTableMask, cWbN6pumKk, 0, 0);
            }
        }
    }

    public static <E> CompactHashSet<E> create(Collection<? extends E> collection) {
        CompactHashSet<E> createWithExpectedSize = createWithExpectedSize(collection.size());
        createWithExpectedSize.addAll(collection);
        return createWithExpectedSize;
    }

    public CompactHashSet(int i) {
        init(i);
    }

    @SafeVarargs
    public static <E> CompactHashSet<E> create(E... eArr) {
        CompactHashSet<E> createWithExpectedSize = createWithExpectedSize(eArr.length);
        Collections.addAll(createWithExpectedSize, eArr);
        return createWithExpectedSize;
    }

    public <T> T[] toArray(T[] tArr) {
        if (needsAllocArrays()) {
            if (tArr.length > 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        Set delegateOrNull = delegateOrNull();
        if (delegateOrNull != null) {
            return delegateOrNull.toArray(tArr);
        }
        Object[] requireElements = requireElements();
        int i = this.size;
        C5505OooOOO0.OoooOO0(0, i, requireElements.length);
        if (tArr.length < i) {
            if (tArr.length != 0) {
                tArr = Arrays.copyOf(tArr, 0);
            }
            tArr = Arrays.copyOf(tArr, i);
        } else if (tArr.length > i) {
            tArr[i] = null;
        }
        System.arraycopy(requireElements, 0, tArr, 0, i);
        return tArr;
    }
}
