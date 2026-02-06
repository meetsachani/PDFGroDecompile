package com.ping.comed.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO00OOoO.C7318Wja3o2vx62;
import oOOO0O0O.oOo00Oo0.C9776OooOo0;
import oOOO0O0O.oOo00Oo0.C9777OooOo0O;
import oOOO0O0O.oOo00Oo0.C9778OooOo0o;
import oOOO0O0O.oOo00Oo0.C9836o0000ooO;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;
import oOOO0O0O.oOo00Oo0.OooO00o;
import oOOO0O0O.oOo00Oo0.OooOo;

public final class ConcurrentHashMultiset<E> extends OooO00o implements Serializable {
    private static final long serialVersionUID = 1;
    /* access modifiers changed from: private */
    public final transient ConcurrentMap<E, AtomicInteger> countMap;
    private transient C9778OooOo0o entrySet;

    public ConcurrentHashMultiset(ConcurrentMap<E, AtomicInteger> concurrentMap) {
        C6887OooO0oo.OooO(concurrentMap.isEmpty());
        this.countMap = concurrentMap;
    }

    public static <E> ConcurrentHashMultiset<E> create() {
        return new ConcurrentHashMultiset<>(new ConcurrentHashMap());
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        OooOo.HISPj7KHQ7.Wja3o2vx62(this, (ConcurrentMap) objectInputStream.readObject());
    }

    private List<E> snapshot() {
        int size = size();
        C9850o000Ooo.OyIbF7L6XB(size, "arraySize");
        ArrayList arrayList = new ArrayList(C7318Wja3o2vx62.HISPj7KHQ7(((long) size) + 5 + ((long) (size / 10))));
        for (C9836o0000ooO next : entrySet()) {
            Object element = next.getElement();
            for (int count = next.getCount(); count > 0; count--) {
                arrayList.add(element);
            }
        }
        return arrayList;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.countMap);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0071, code lost:
        r2 = new java.util.concurrent.atomic.AtomicInteger(r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x007c, code lost:
        if (r8.countMap.putIfAbsent(r9, r2) == null) goto L_0x0086;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int add(E r9, int r10) {
        /*
            r8 = this;
            r9.getClass()
            if (r10 != 0) goto L_0x000a
            int r9 = r8.count(r9)
            return r9
        L_0x000a:
            r0 = 0
            if (r10 <= 0) goto L_0x000f
            r1 = 1
            goto L_0x0010
        L_0x000f:
            r1 = r0
        L_0x0010:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = "Invalid occurrences: %s"
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOO0O(r1, r3, r2)
        L_0x001d:
            java.util.concurrent.ConcurrentMap<E, java.util.concurrent.atomic.AtomicInteger> r1 = r8.countMap
            java.lang.Object r1 = com.ping.comed.collect.C6997OoooOOo.SJowARcXwM(r9, r1)
            java.util.concurrent.atomic.AtomicInteger r1 = (java.util.concurrent.atomic.AtomicInteger) r1
            if (r1 != 0) goto L_0x0037
            java.util.concurrent.ConcurrentMap<E, java.util.concurrent.atomic.AtomicInteger> r1 = r8.countMap
            java.util.concurrent.atomic.AtomicInteger r2 = new java.util.concurrent.atomic.AtomicInteger
            r2.<init>(r10)
            java.lang.Object r1 = r1.putIfAbsent(r9, r2)
            java.util.concurrent.atomic.AtomicInteger r1 = (java.util.concurrent.atomic.AtomicInteger) r1
            if (r1 != 0) goto L_0x0037
            return r0
        L_0x0037:
            int r2 = r1.get()
            if (r2 == 0) goto L_0x0071
            long r3 = (long) r2
            long r5 = (long) r10
            long r3 = r3 + r5
            int r5 = (int) r3
            long r6 = (long) r5
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 != 0) goto L_0x004d
            boolean r3 = r1.compareAndSet(r2, r5)     // Catch:{ ArithmeticException -> 0x0055 }
            if (r3 == 0) goto L_0x0037
            return r2
        L_0x004d:
            java.lang.ArithmeticException r9 = new java.lang.ArithmeticException     // Catch:{ ArithmeticException -> 0x0055 }
            java.lang.String r0 = "overflow"
            r9.<init>(r0)     // Catch:{ ArithmeticException -> 0x0055 }
            throw r9     // Catch:{ ArithmeticException -> 0x0055 }
        L_0x0055:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "Overflow adding "
            r9.<init>(r0)
            r9.append(r10)
            java.lang.String r10 = " occurrences to a count of "
            r9.append(r10)
            r9.append(r2)
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        L_0x0071:
            java.util.concurrent.atomic.AtomicInteger r2 = new java.util.concurrent.atomic.AtomicInteger
            r2.<init>(r10)
            java.util.concurrent.ConcurrentMap<E, java.util.concurrent.atomic.AtomicInteger> r3 = r8.countMap
            java.lang.Object r3 = r3.putIfAbsent(r9, r2)
            if (r3 == 0) goto L_0x0086
            java.util.concurrent.ConcurrentMap<E, java.util.concurrent.atomic.AtomicInteger> r3 = r8.countMap
            boolean r1 = r3.replace(r9, r1, r2)
            if (r1 == 0) goto L_0x001d
        L_0x0086:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ping.comed.collect.ConcurrentHashMultiset.add(java.lang.Object, int):int");
    }

    public /* bridge */ /* synthetic */ boolean addAll(Collection collection) {
        return super.addAll(collection);
    }

    public void clear() {
        this.countMap.clear();
    }

    public /* bridge */ /* synthetic */ boolean contains(Object obj) {
        return super.contains(obj);
    }

    public int count(Object obj) {
        AtomicInteger atomicInteger = (AtomicInteger) C6997OoooOOo.SJowARcXwM(obj, this.countMap);
        if (atomicInteger == null) {
            return 0;
        }
        return atomicInteger.get();
    }

    public Set<E> createElementSet() {
        return new C9776OooOo0(this.countMap.keySet());
    }

    public int distinctElements() {
        return this.countMap.size();
    }

    public /* bridge */ /* synthetic */ Set elementSet() {
        return super.elementSet();
    }

    public Iterator<C9836o0000ooO> entryIterator() {
        return new C9777OooOo0O(this, new OooOOOO(this));
    }

    public Set<C9836o0000ooO> entrySet() {
        C9778OooOo0o oooOo0o = this.entrySet;
        if (oooOo0o != null) {
            return oooOo0o;
        }
        C9778OooOo0o oooOo0o2 = new C9778OooOo0o(this);
        this.entrySet = oooOo0o2;
        return oooOo0o2;
    }

    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public boolean isEmpty() {
        return this.countMap.isEmpty();
    }

    public Iterator iterator() {
        return C7001Ooooo00.DxDJysLV5r(this);
    }

    public int remove(Object obj, int i) {
        int i2;
        int max;
        if (i == 0) {
            return count(obj);
        }
        C6887OooO0oo.OooOO0O(i > 0, "Invalid occurrences: %s", Integer.valueOf(i));
        AtomicInteger atomicInteger = (AtomicInteger) C6997OoooOOo.SJowARcXwM(obj, this.countMap);
        if (atomicInteger == null) {
            return 0;
        }
        do {
            i2 = atomicInteger.get();
            if (i2 == 0) {
                return 0;
            }
            max = Math.max(0, i2 - i);
        } while (!atomicInteger.compareAndSet(i2, max));
        if (max == 0) {
            this.countMap.remove(obj, atomicInteger);
        }
        return i2;
    }

    public /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    public boolean removeExactly(Object obj, int i) {
        int i2;
        int i3;
        if (i == 0) {
            return true;
        }
        C6887OooO0oo.OooOO0O(i > 0, "Invalid occurrences: %s", Integer.valueOf(i));
        AtomicInteger atomicInteger = (AtomicInteger) C6997OoooOOo.SJowARcXwM(obj, this.countMap);
        if (atomicInteger == null) {
            return false;
        }
        do {
            i2 = atomicInteger.get();
            if (i2 < i) {
                return false;
            }
            i3 = i2 - i;
        } while (!atomicInteger.compareAndSet(i2, i3));
        if (i3 == 0) {
            this.countMap.remove(obj, atomicInteger);
        }
        return true;
    }

    public /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x002c, code lost:
        if (r6 != 0) goto L_0x002f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002e, code lost:
        return 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002f, code lost:
        r2 = new java.util.concurrent.atomic.AtomicInteger(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x003a, code lost:
        if (r4.countMap.putIfAbsent(r5, r2) == null) goto L_0x0044;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int setCount(E r5, int r6) {
        /*
            r4 = this;
            r5.getClass()
            java.lang.String r0 = "count"
            oOOO0O0O.oOo00Oo0.C9850o000Ooo.OyIbF7L6XB(r6, r0)
        L_0x0008:
            java.util.concurrent.ConcurrentMap<E, java.util.concurrent.atomic.AtomicInteger> r0 = r4.countMap
            java.lang.Object r0 = com.ping.comed.collect.C6997OoooOOo.SJowARcXwM(r5, r0)
            java.util.concurrent.atomic.AtomicInteger r0 = (java.util.concurrent.atomic.AtomicInteger) r0
            r1 = 0
            if (r0 != 0) goto L_0x0026
            if (r6 != 0) goto L_0x0016
            return r1
        L_0x0016:
            java.util.concurrent.ConcurrentMap<E, java.util.concurrent.atomic.AtomicInteger> r0 = r4.countMap
            java.util.concurrent.atomic.AtomicInteger r2 = new java.util.concurrent.atomic.AtomicInteger
            r2.<init>(r6)
            java.lang.Object r0 = r0.putIfAbsent(r5, r2)
            java.util.concurrent.atomic.AtomicInteger r0 = (java.util.concurrent.atomic.AtomicInteger) r0
            if (r0 != 0) goto L_0x0026
            return r1
        L_0x0026:
            int r2 = r0.get()
            if (r2 != 0) goto L_0x0045
            if (r6 != 0) goto L_0x002f
            return r1
        L_0x002f:
            java.util.concurrent.atomic.AtomicInteger r2 = new java.util.concurrent.atomic.AtomicInteger
            r2.<init>(r6)
            java.util.concurrent.ConcurrentMap<E, java.util.concurrent.atomic.AtomicInteger> r3 = r4.countMap
            java.lang.Object r3 = r3.putIfAbsent(r5, r2)
            if (r3 == 0) goto L_0x0044
            java.util.concurrent.ConcurrentMap<E, java.util.concurrent.atomic.AtomicInteger> r3 = r4.countMap
            boolean r0 = r3.replace(r5, r0, r2)
            if (r0 == 0) goto L_0x0008
        L_0x0044:
            return r1
        L_0x0045:
            boolean r3 = r0.compareAndSet(r2, r6)
            if (r3 == 0) goto L_0x0026
            if (r6 != 0) goto L_0x0052
            java.util.concurrent.ConcurrentMap<E, java.util.concurrent.atomic.AtomicInteger> r6 = r4.countMap
            r6.remove(r5, r0)
        L_0x0052:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ping.comed.collect.ConcurrentHashMultiset.setCount(java.lang.Object, int):int");
    }

    public int size() {
        long j = 0;
        for (AtomicInteger atomicInteger : this.countMap.values()) {
            j += (long) atomicInteger.get();
        }
        return C7318Wja3o2vx62.HISPj7KHQ7(j);
    }

    public Object[] toArray() {
        return snapshot().toArray();
    }

    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    public static <E> ConcurrentHashMultiset<E> create(C6989Oooo0oO oooo0oO) {
        return new ConcurrentHashMultiset<>(oooo0oO.OooOo00());
    }

    public /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    public <T> T[] toArray(T[] tArr) {
        return snapshot().toArray(tArr);
    }

    public static <E> ConcurrentHashMultiset<E> create(Iterable<? extends E> iterable) {
        ConcurrentHashMultiset<E> create = create();
        C9850o000Ooo.BsUTWEAMAI(create, iterable);
        return create;
    }

    public boolean setCount(E e, int i, int i2) {
        e.getClass();
        C9850o000Ooo.OyIbF7L6XB(i, "oldCount");
        C9850o000Ooo.OyIbF7L6XB(i2, "newCount");
        AtomicInteger atomicInteger = (AtomicInteger) C6997OoooOOo.SJowARcXwM(e, this.countMap);
        if (atomicInteger != null) {
            int i3 = atomicInteger.get();
            if (i3 == i) {
                if (i3 == 0) {
                    if (i2 == 0) {
                        this.countMap.remove(e, atomicInteger);
                        return true;
                    }
                    AtomicInteger atomicInteger2 = new AtomicInteger(i2);
                    return this.countMap.putIfAbsent(e, atomicInteger2) == null || this.countMap.replace(e, atomicInteger, atomicInteger2);
                } else if (atomicInteger.compareAndSet(i3, i2)) {
                    if (i2 == 0) {
                        this.countMap.remove(e, atomicInteger);
                    }
                    return true;
                }
            }
            return false;
        } else if (i != 0) {
            return false;
        } else {
            if (i2 == 0) {
                return true;
            }
            return this.countMap.putIfAbsent(e, new AtomicInteger(i2)) == null;
        }
    }

    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return super.add(obj);
    }
}
