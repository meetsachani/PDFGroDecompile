package oOOO0O0O.oO0oO0;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import org.jetbrains.annotations.NotNull;

public final class OooO0o extends OooO00o {
    private static final int defaultMinCapacity = 10;
    @NotNull
    private static final Object[] emptyElementData = new Object[0];
    @NotNull
    private Object[] elementData;
    private int head;
    private int size;

    public OooO0o(int i) {
        Object[] objArr;
        if (i == 0) {
            objArr = emptyElementData;
        } else if (i > 0) {
            objArr = new Object[i];
        } else {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Illegal Capacity: "));
        }
        this.elementData = objArr;
    }

    public final Object BsUTWEAMAI() {
        if (isEmpty()) {
            return null;
        }
        return this.elementData[this.head];
    }

    public final void DxDJysLV5r(int i) {
        if (i >= 0) {
            Object[] objArr = this.elementData;
            if (i > objArr.length) {
                if (objArr == emptyElementData) {
                    if (i < 10) {
                        i = 10;
                    }
                    this.elementData = new Object[i];
                    return;
                }
                eyd3OXAZgV eyd3oxazgv = cWbN6pumKk.Companion;
                int length = objArr.length;
                eyd3oxazgv.getClass();
                Object[] objArr2 = new Object[eyd3OXAZgV.DxDJysLV5r(length, i)];
                Object[] objArr3 = this.elementData;
                C8179OooO0oO.Oooooo0(objArr3, 0, objArr2, this.head, objArr3.length);
                Object[] objArr4 = this.elementData;
                int length2 = objArr4.length;
                int i2 = this.head;
                C8179OooO0oO.Oooooo0(objArr4, length2 - i2, objArr2, 0, i2);
                this.head = 0;
                this.elementData = objArr2;
                return;
            }
            return;
        }
        throw new IllegalStateException("Deque is too big.");
    }

    public final void HISPj7KHQ7(int i, Collection collection) {
        Iterator it2 = collection.iterator();
        int length = this.elementData.length;
        while (i < length && it2.hasNext()) {
            this.elementData[i] = it2.next();
            i++;
        }
        int i2 = this.head;
        for (int i3 = 0; i3 < i2 && it2.hasNext(); i3++) {
            this.elementData[i3] = it2.next();
        }
        this.size = collection.size() + size();
    }

    public final void OooO00o(int i, int i2) {
        if (i < i2) {
            C8179OooO0oO.o00O0O(i, i2, (Object) null, this.elementData);
            return;
        }
        Object[] objArr = this.elementData;
        C8179OooO0oO.o00O0O(i, objArr.length, (Object) null, objArr);
        C8179OooO0oO.o00O0O(0, i2, (Object) null, this.elementData);
    }

    public final int OooO0O0(int i) {
        Object[] objArr = this.elementData;
        return i >= objArr.length ? i - objArr.length : i;
    }

    public final int R7N8DF4OVS(int i) {
        Object[] objArr = this.elementData;
        C8255OooO0o0.OooOOO0(objArr, "<this>");
        if (i == objArr.length - 1) {
            return 0;
        }
        return i + 1;
    }

    public final int SJowARcXwM(int i) {
        return i < 0 ? i + this.elementData.length : i;
    }

    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    public final boolean addAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        registerModification();
        DxDJysLV5r(collection.size() + size());
        HISPj7KHQ7(OooO0O0(size() + this.head), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        registerModification();
        DxDJysLV5r(size() + 1);
        int i = this.head;
        if (i == 0) {
            Object[] objArr = this.elementData;
            C8255OooO0o0.OooOOO0(objArr, "<this>");
            i = objArr.length;
        }
        int i2 = i - 1;
        this.head = i2;
        this.elementData[i2] = obj;
        this.size = size() + 1;
    }

    public final void addLast(Object obj) {
        registerModification();
        DxDJysLV5r(size() + 1);
        this.elementData[OooO0O0(size() + this.head)] = obj;
        this.size = size() + 1;
    }

    public final Object cWbN6pumKk() {
        if (isEmpty()) {
            return null;
        }
        return this.elementData[OooO0O0(OooOO0O.o00Oo0(this) + this.head)];
    }

    public final void clear() {
        if (!isEmpty()) {
            registerModification();
            OooO00o(this.head, OooO0O0(size() + this.head));
        }
        this.head = 0;
        this.size = 0;
    }

    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final Object first() {
        if (!isEmpty()) {
            return this.elementData[this.head];
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final Object get(int i) {
        eyd3OXAZgV eyd3oxazgv = cWbN6pumKk.Companion;
        int size2 = size();
        eyd3oxazgv.getClass();
        eyd3OXAZgV.HISPj7KHQ7(i, size2);
        return this.elementData[OooO0O0(this.head + i)];
    }

    public final int getSize() {
        return this.size;
    }

    public final int indexOf(Object obj) {
        int i;
        int OooO0O0 = OooO0O0(size() + this.head);
        int i2 = this.head;
        if (i2 < OooO0O0) {
            while (i2 < OooO0O0) {
                if (C8255OooO0o0.OooO0o(obj, this.elementData[i2])) {
                    i = this.head;
                } else {
                    i2++;
                }
            }
            return -1;
        } else if (i2 < OooO0O0) {
            return -1;
        } else {
            int length = this.elementData.length;
            while (true) {
                if (i2 >= length) {
                    int i3 = 0;
                    while (i3 < OooO0O0) {
                        if (C8255OooO0o0.OooO0o(obj, this.elementData[i3])) {
                            i2 = i3 + this.elementData.length;
                            i = this.head;
                        } else {
                            i3++;
                        }
                    }
                    return -1;
                } else if (C8255OooO0o0.OooO0o(obj, this.elementData[i2])) {
                    i = this.head;
                    break;
                } else {
                    i2++;
                }
            }
        }
        return i2 - i;
    }

    public final boolean isEmpty() {
        return size() == 0;
    }

    public final Object last() {
        if (!isEmpty()) {
            return this.elementData[OooO0O0(OooOO0O.o00Oo0(this) + this.head)];
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final int lastIndexOf(Object obj) {
        int i;
        int i2;
        int OooO0O0 = OooO0O0(size() + this.head);
        int i3 = this.head;
        if (i3 < OooO0O0) {
            i = OooO0O0 - 1;
            if (i3 <= i) {
                while (!C8255OooO0o0.OooO0o(obj, this.elementData[i])) {
                    if (i != i3) {
                        i--;
                    }
                }
                i2 = this.head;
            }
            return -1;
        }
        if (i3 > OooO0O0) {
            int i4 = OooO0O0 - 1;
            while (true) {
                if (-1 >= i4) {
                    Object[] objArr = this.elementData;
                    C8255OooO0o0.OooOOO0(objArr, "<this>");
                    int length = objArr.length - 1;
                    int i5 = this.head;
                    if (i5 <= length) {
                        while (!C8255OooO0o0.OooO0o(obj, this.elementData[i])) {
                            if (i != i5) {
                                length = i - 1;
                            }
                        }
                        i2 = this.head;
                    }
                } else if (C8255OooO0o0.OooO0o(obj, this.elementData[i4])) {
                    i = i4 + this.elementData.length;
                    i2 = this.head;
                    break;
                } else {
                    i4--;
                }
            }
        }
        return -1;
        return i - i2;
    }

    public final void registerModification() {
        this.modCount++;
    }

    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: boolean} */
    /* JADX WARNING: type inference failed for: r1v0 */
    /* JADX WARNING: type inference failed for: r1v2 */
    /* JADX WARNING: type inference failed for: r1v3, types: [int] */
    /* JADX WARNING: type inference failed for: r1v4 */
    /* JADX WARNING: type inference failed for: r1v6 */
    /* JADX WARNING: type inference failed for: r1v9 */
    /* JADX WARNING: type inference failed for: r1v10 */
    /* JADX WARNING: type inference failed for: r1v12 */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean removeAll(java.util.Collection r12) {
        /*
            r11 = this;
            java.lang.String r0 = "elements"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r0)
            boolean r0 = r11.isEmpty()
            r1 = 0
            if (r0 != 0) goto L_0x0094
            java.lang.Object[] r0 = r11.elementData
            int r0 = r0.length
            if (r0 != 0) goto L_0x0013
            goto L_0x0094
        L_0x0013:
            int r0 = r11.head
            int r2 = r11.size()
            int r2 = r2 + r0
            int r0 = r11.OooO0O0(r2)
            int r2 = r11.head
            r3 = 0
            r4 = 1
            if (r2 >= r0) goto L_0x0044
            r5 = r2
        L_0x0025:
            if (r2 >= r0) goto L_0x003e
            java.lang.Object[] r6 = r11.elementData
            r6 = r6[r2]
            boolean r7 = r12.contains(r6)
            r7 = r7 ^ r4
            if (r7 == 0) goto L_0x003a
            java.lang.Object[] r7 = r11.elementData
            int r8 = r5 + 1
            r7[r5] = r6
            r5 = r8
            goto L_0x003b
        L_0x003a:
            r1 = r4
        L_0x003b:
            int r2 = r2 + 1
            goto L_0x0025
        L_0x003e:
            java.lang.Object[] r12 = r11.elementData
            oOOO0O0O.oO0oO0.C8179OooO0oO.o00O0O(r5, r0, r3, r12)
            goto L_0x0086
        L_0x0044:
            java.lang.Object[] r5 = r11.elementData
            int r5 = r5.length
            r7 = r1
            r6 = r2
        L_0x0049:
            if (r2 >= r5) goto L_0x0064
            java.lang.Object[] r8 = r11.elementData
            r9 = r8[r2]
            r8[r2] = r3
            boolean r8 = r12.contains(r9)
            r8 = r8 ^ r4
            if (r8 == 0) goto L_0x0060
            java.lang.Object[] r8 = r11.elementData
            int r10 = r6 + 1
            r8[r6] = r9
            r6 = r10
            goto L_0x0061
        L_0x0060:
            r7 = r4
        L_0x0061:
            int r2 = r2 + 1
            goto L_0x0049
        L_0x0064:
            int r2 = r11.OooO0O0(r6)
            r5 = r2
        L_0x0069:
            if (r1 >= r0) goto L_0x0085
            java.lang.Object[] r2 = r11.elementData
            r6 = r2[r1]
            r2[r1] = r3
            boolean r2 = r12.contains(r6)
            r2 = r2 ^ r4
            if (r2 == 0) goto L_0x0081
            java.lang.Object[] r2 = r11.elementData
            r2[r5] = r6
            int r5 = r11.R7N8DF4OVS(r5)
            goto L_0x0082
        L_0x0081:
            r7 = r4
        L_0x0082:
            int r1 = r1 + 1
            goto L_0x0069
        L_0x0085:
            r1 = r7
        L_0x0086:
            if (r1 == 0) goto L_0x0094
            r11.registerModification()
            int r12 = r11.head
            int r5 = r5 - r12
            int r12 = r11.SJowARcXwM(r5)
            r11.size = r12
        L_0x0094:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oO0.OooO0o.removeAll(java.util.Collection):boolean");
    }

    public final Object removeAt(int i) {
        eyd3OXAZgV eyd3oxazgv = cWbN6pumKk.Companion;
        int size2 = size();
        eyd3oxazgv.getClass();
        eyd3OXAZgV.HISPj7KHQ7(i, size2);
        if (i == OooOO0O.o00Oo0(this)) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        registerModification();
        int OooO0O0 = OooO0O0(this.head + i);
        Object obj = this.elementData[OooO0O0];
        if (i < (size() >> 1)) {
            int i2 = this.head;
            if (OooO0O0 >= i2) {
                Object[] objArr = this.elementData;
                C8179OooO0oO.Oooooo0(objArr, i2 + 1, objArr, i2, OooO0O0);
            } else {
                Object[] objArr2 = this.elementData;
                C8179OooO0oO.Oooooo0(objArr2, 1, objArr2, 0, OooO0O0);
                Object[] objArr3 = this.elementData;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i3 = this.head;
                C8179OooO0oO.Oooooo0(objArr3, i3 + 1, objArr3, i3, objArr3.length - 1);
            }
            Object[] objArr4 = this.elementData;
            int i4 = this.head;
            objArr4[i4] = null;
            this.head = R7N8DF4OVS(i4);
        } else {
            int OooO0O02 = OooO0O0(OooOO0O.o00Oo0(this) + this.head);
            if (OooO0O0 <= OooO0O02) {
                Object[] objArr5 = this.elementData;
                C8179OooO0oO.Oooooo0(objArr5, OooO0O0, objArr5, OooO0O0 + 1, OooO0O02 + 1);
            } else {
                Object[] objArr6 = this.elementData;
                C8179OooO0oO.Oooooo0(objArr6, OooO0O0, objArr6, OooO0O0 + 1, objArr6.length);
                Object[] objArr7 = this.elementData;
                objArr7[objArr7.length - 1] = objArr7[0];
                C8179OooO0oO.Oooooo0(objArr7, 0, objArr7, 1, OooO0O02 + 1);
            }
            this.elementData[OooO0O02] = null;
        }
        this.size = size() - 1;
        return obj;
    }

    public final Object removeFirst() {
        if (!isEmpty()) {
            registerModification();
            Object[] objArr = this.elementData;
            int i = this.head;
            Object obj = objArr[i];
            objArr[i] = null;
            this.head = R7N8DF4OVS(i);
            this.size = size() - 1;
            return obj;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final Object removeLast() {
        if (!isEmpty()) {
            registerModification();
            int OooO0O0 = OooO0O0(OooOO0O.o00Oo0(this) + this.head);
            Object[] objArr = this.elementData;
            Object obj = objArr[OooO0O0];
            objArr[OooO0O0] = null;
            this.size = size() - 1;
            return obj;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final void removeRange(int i, int i2) {
        eyd3OXAZgV eyd3oxazgv = cWbN6pumKk.Companion;
        int size2 = size();
        eyd3oxazgv.getClass();
        eyd3OXAZgV.eyd3OXAZgV(i, i2, size2);
        int i3 = i2 - i;
        if (i3 != 0) {
            if (i3 == size()) {
                clear();
            } else if (i3 == 1) {
                remove(i);
            } else {
                registerModification();
                if (i < size() - i2) {
                    int OooO0O0 = OooO0O0((i - 1) + this.head);
                    int OooO0O02 = OooO0O0((i2 - 1) + this.head);
                    while (i > 0) {
                        int i4 = OooO0O0 + 1;
                        int min = Math.min(i, Math.min(i4, OooO0O02 + 1));
                        Object[] objArr = this.elementData;
                        int i5 = OooO0O02 - min;
                        int i6 = OooO0O0 - min;
                        C8179OooO0oO.Oooooo0(objArr, i5 + 1, objArr, i6 + 1, i4);
                        OooO0O0 = SJowARcXwM(i6);
                        OooO0O02 = SJowARcXwM(i5);
                        i -= min;
                    }
                    int OooO0O03 = OooO0O0(this.head + i3);
                    OooO00o(this.head, OooO0O03);
                    this.head = OooO0O03;
                } else {
                    int OooO0O04 = OooO0O0(this.head + i2);
                    int OooO0O05 = OooO0O0(this.head + i);
                    int size3 = size();
                    while (true) {
                        size3 -= i2;
                        if (size3 <= 0) {
                            break;
                        }
                        Object[] objArr2 = this.elementData;
                        i2 = Math.min(size3, Math.min(objArr2.length - OooO0O04, objArr2.length - OooO0O05));
                        Object[] objArr3 = this.elementData;
                        int i7 = OooO0O04 + i2;
                        C8179OooO0oO.Oooooo0(objArr3, OooO0O05, objArr3, OooO0O04, i7);
                        OooO0O04 = OooO0O0(i7);
                        OooO0O05 = OooO0O0(OooO0O05 + i2);
                    }
                    int OooO0O06 = OooO0O0(size() + this.head);
                    OooO00o(SJowARcXwM(OooO0O06 - i3), OooO0O06);
                }
                this.size = size() - i3;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: boolean} */
    /* JADX WARNING: type inference failed for: r1v0 */
    /* JADX WARNING: type inference failed for: r1v2 */
    /* JADX WARNING: type inference failed for: r1v3, types: [int] */
    /* JADX WARNING: type inference failed for: r1v4 */
    /* JADX WARNING: type inference failed for: r1v6 */
    /* JADX WARNING: type inference failed for: r1v9 */
    /* JADX WARNING: type inference failed for: r1v10 */
    /* JADX WARNING: type inference failed for: r1v12 */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean retainAll(java.util.Collection r12) {
        /*
            r11 = this;
            java.lang.String r0 = "elements"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r0)
            boolean r0 = r11.isEmpty()
            r1 = 0
            if (r0 != 0) goto L_0x0091
            java.lang.Object[] r0 = r11.elementData
            int r0 = r0.length
            if (r0 != 0) goto L_0x0013
            goto L_0x0091
        L_0x0013:
            int r0 = r11.head
            int r2 = r11.size()
            int r2 = r2 + r0
            int r0 = r11.OooO0O0(r2)
            int r2 = r11.head
            r3 = 0
            r4 = 1
            if (r2 >= r0) goto L_0x0043
            r5 = r2
        L_0x0025:
            if (r2 >= r0) goto L_0x003d
            java.lang.Object[] r6 = r11.elementData
            r6 = r6[r2]
            boolean r7 = r12.contains(r6)
            if (r7 == 0) goto L_0x0039
            java.lang.Object[] r7 = r11.elementData
            int r8 = r5 + 1
            r7[r5] = r6
            r5 = r8
            goto L_0x003a
        L_0x0039:
            r1 = r4
        L_0x003a:
            int r2 = r2 + 1
            goto L_0x0025
        L_0x003d:
            java.lang.Object[] r12 = r11.elementData
            oOOO0O0O.oO0oO0.C8179OooO0oO.o00O0O(r5, r0, r3, r12)
            goto L_0x0083
        L_0x0043:
            java.lang.Object[] r5 = r11.elementData
            int r5 = r5.length
            r7 = r1
            r6 = r2
        L_0x0048:
            if (r2 >= r5) goto L_0x0062
            java.lang.Object[] r8 = r11.elementData
            r9 = r8[r2]
            r8[r2] = r3
            boolean r8 = r12.contains(r9)
            if (r8 == 0) goto L_0x005e
            java.lang.Object[] r8 = r11.elementData
            int r10 = r6 + 1
            r8[r6] = r9
            r6 = r10
            goto L_0x005f
        L_0x005e:
            r7 = r4
        L_0x005f:
            int r2 = r2 + 1
            goto L_0x0048
        L_0x0062:
            int r2 = r11.OooO0O0(r6)
            r5 = r2
        L_0x0067:
            if (r1 >= r0) goto L_0x0082
            java.lang.Object[] r2 = r11.elementData
            r6 = r2[r1]
            r2[r1] = r3
            boolean r2 = r12.contains(r6)
            if (r2 == 0) goto L_0x007e
            java.lang.Object[] r2 = r11.elementData
            r2[r5] = r6
            int r5 = r11.R7N8DF4OVS(r5)
            goto L_0x007f
        L_0x007e:
            r7 = r4
        L_0x007f:
            int r1 = r1 + 1
            goto L_0x0067
        L_0x0082:
            r1 = r7
        L_0x0083:
            if (r1 == 0) goto L_0x0091
            r11.registerModification()
            int r12 = r11.head
            int r5 = r5 - r12
            int r12 = r11.SJowARcXwM(r5)
            r11.size = r12
        L_0x0091:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oO0.OooO0o.retainAll(java.util.Collection):boolean");
    }

    public final Object set(int i, Object obj) {
        eyd3OXAZgV eyd3oxazgv = cWbN6pumKk.Companion;
        int size2 = size();
        eyd3oxazgv.getClass();
        eyd3OXAZgV.HISPj7KHQ7(i, size2);
        int OooO0O0 = OooO0O0(this.head + i);
        Object[] objArr = this.elementData;
        Object obj2 = objArr[OooO0O0];
        objArr[OooO0O0] = obj;
        return obj2;
    }

    public final Object[] toArray(Object[] objArr) {
        C8255OooO0o0.OooOOO0(objArr, "array");
        if (objArr.length < size()) {
            Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), size());
            C8255OooO0o0.OooOO0O(newInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            objArr = (Object[]) newInstance;
        }
        int OooO0O0 = OooO0O0(size() + this.head);
        int i = this.head;
        if (i < OooO0O0) {
            C8179OooO0oO.OoooooO(this.elementData, i, objArr, OooO0O0, 2);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.elementData;
            C8179OooO0oO.Oooooo0(objArr2, 0, objArr, this.head, objArr2.length);
            Object[] objArr3 = this.elementData;
            C8179OooO0oO.Oooooo0(objArr3, objArr3.length - this.head, objArr, 0, OooO0O0);
        }
        C8368OooOo0o.OooooOO(size(), objArr);
        return objArr;
    }

    public final void add(int i, Object obj) {
        int i2;
        eyd3OXAZgV eyd3oxazgv = cWbN6pumKk.Companion;
        int size2 = size();
        eyd3oxazgv.getClass();
        eyd3OXAZgV.Wja3o2vx62(i, size2);
        if (i == size()) {
            addLast(obj);
        } else if (i == 0) {
            addFirst(obj);
        } else {
            registerModification();
            DxDJysLV5r(size() + 1);
            int OooO0O0 = OooO0O0(this.head + i);
            if (i < ((size() + 1) >> 1)) {
                if (OooO0O0 == 0) {
                    Object[] objArr = this.elementData;
                    C8255OooO0o0.OooOOO0(objArr, "<this>");
                    OooO0O0 = objArr.length;
                }
                int i3 = OooO0O0 - 1;
                int i4 = this.head;
                if (i4 == 0) {
                    Object[] objArr2 = this.elementData;
                    C8255OooO0o0.OooOOO0(objArr2, "<this>");
                    i2 = objArr2.length - 1;
                } else {
                    i2 = i4 - 1;
                }
                int i5 = this.head;
                if (i3 >= i5) {
                    Object[] objArr3 = this.elementData;
                    objArr3[i2] = objArr3[i5];
                    C8179OooO0oO.Oooooo0(objArr3, i5, objArr3, i5 + 1, i3 + 1);
                } else {
                    Object[] objArr4 = this.elementData;
                    C8179OooO0oO.Oooooo0(objArr4, i5 - 1, objArr4, i5, objArr4.length);
                    Object[] objArr5 = this.elementData;
                    objArr5[objArr5.length - 1] = objArr5[0];
                    C8179OooO0oO.Oooooo0(objArr5, 0, objArr5, 1, i3 + 1);
                }
                this.elementData[i3] = obj;
                this.head = i2;
            } else {
                int OooO0O02 = OooO0O0(size() + this.head);
                if (OooO0O0 < OooO0O02) {
                    Object[] objArr6 = this.elementData;
                    C8179OooO0oO.Oooooo0(objArr6, OooO0O0 + 1, objArr6, OooO0O0, OooO0O02);
                } else {
                    Object[] objArr7 = this.elementData;
                    C8179OooO0oO.Oooooo0(objArr7, 1, objArr7, 0, OooO0O02);
                    Object[] objArr8 = this.elementData;
                    objArr8[0] = objArr8[objArr8.length - 1];
                    C8179OooO0oO.Oooooo0(objArr8, OooO0O0 + 1, objArr8, OooO0O0, objArr8.length - 1);
                }
                this.elementData[OooO0O0] = obj;
            }
            this.size = size() + 1;
        }
    }

    public final boolean addAll(int i, Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        eyd3OXAZgV eyd3oxazgv = cWbN6pumKk.Companion;
        int size2 = size();
        eyd3oxazgv.getClass();
        eyd3OXAZgV.Wja3o2vx62(i, size2);
        if (collection.isEmpty()) {
            return false;
        }
        if (i == size()) {
            return addAll(collection);
        }
        registerModification();
        DxDJysLV5r(collection.size() + size());
        int OooO0O0 = OooO0O0(size() + this.head);
        int OooO0O02 = OooO0O0(this.head + i);
        int size3 = collection.size();
        if (i < ((size() + 1) >> 1)) {
            int i2 = this.head;
            int i3 = i2 - size3;
            if (OooO0O02 < i2) {
                Object[] objArr = this.elementData;
                C8179OooO0oO.Oooooo0(objArr, i3, objArr, i2, objArr.length);
                if (size3 >= OooO0O02) {
                    Object[] objArr2 = this.elementData;
                    C8179OooO0oO.Oooooo0(objArr2, objArr2.length - size3, objArr2, 0, OooO0O02);
                } else {
                    Object[] objArr3 = this.elementData;
                    C8179OooO0oO.Oooooo0(objArr3, objArr3.length - size3, objArr3, 0, size3);
                    Object[] objArr4 = this.elementData;
                    C8179OooO0oO.Oooooo0(objArr4, 0, objArr4, size3, OooO0O02);
                }
            } else if (i3 >= 0) {
                Object[] objArr5 = this.elementData;
                C8179OooO0oO.Oooooo0(objArr5, i3, objArr5, i2, OooO0O02);
            } else {
                Object[] objArr6 = this.elementData;
                i3 += objArr6.length;
                int i4 = OooO0O02 - i2;
                int length = objArr6.length - i3;
                if (length >= i4) {
                    C8179OooO0oO.Oooooo0(objArr6, i3, objArr6, i2, OooO0O02);
                } else {
                    C8179OooO0oO.Oooooo0(objArr6, i3, objArr6, i2, i2 + length);
                    Object[] objArr7 = this.elementData;
                    C8179OooO0oO.Oooooo0(objArr7, 0, objArr7, this.head + length, OooO0O02);
                }
            }
            this.head = i3;
            HISPj7KHQ7(SJowARcXwM(OooO0O02 - size3), collection);
        } else {
            int i5 = OooO0O02 + size3;
            if (OooO0O02 < OooO0O0) {
                int i6 = size3 + OooO0O0;
                Object[] objArr8 = this.elementData;
                if (i6 <= objArr8.length) {
                    C8179OooO0oO.Oooooo0(objArr8, i5, objArr8, OooO0O02, OooO0O0);
                } else if (i5 >= objArr8.length) {
                    C8179OooO0oO.Oooooo0(objArr8, i5 - objArr8.length, objArr8, OooO0O02, OooO0O0);
                } else {
                    int length2 = OooO0O0 - (i6 - objArr8.length);
                    C8179OooO0oO.Oooooo0(objArr8, 0, objArr8, length2, OooO0O0);
                    Object[] objArr9 = this.elementData;
                    C8179OooO0oO.Oooooo0(objArr9, i5, objArr9, OooO0O02, length2);
                }
            } else {
                Object[] objArr10 = this.elementData;
                C8179OooO0oO.Oooooo0(objArr10, size3, objArr10, 0, OooO0O0);
                Object[] objArr11 = this.elementData;
                if (i5 >= objArr11.length) {
                    C8179OooO0oO.Oooooo0(objArr11, i5 - objArr11.length, objArr11, OooO0O02, objArr11.length);
                } else {
                    C8179OooO0oO.Oooooo0(objArr11, 0, objArr11, objArr11.length - size3, objArr11.length);
                    Object[] objArr12 = this.elementData;
                    C8179OooO0oO.Oooooo0(objArr12, i5, objArr12, OooO0O02, objArr12.length - size3);
                }
            }
            HISPj7KHQ7(OooO0O02, collection);
        }
        return true;
    }

    public final Object[] toArray() {
        return toArray(new Object[size()]);
    }

    public OooO0o() {
        this.elementData = emptyElementData;
    }
}
