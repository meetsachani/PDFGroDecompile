package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import oOOO0O0O.o0Ooo.C5216Oooooo0;
import oOOO0O0O.o0Ooo.C5291o00ooo;
import oOOO0O0O.o0Ooo.oOO00O;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

final class RegularImmutableMap<K, V> extends ImmutableMap<K, V> {
    private static final byte ABSENT = -1;
    private static final int BYTE_MASK = 255;
    private static final int BYTE_MAX_SIZE = 128;
    static final ImmutableMap<Object, Object> EMPTY = new RegularImmutableMap((Object) null, new Object[0], 0);
    private static final int SHORT_MASK = 65535;
    private static final int SHORT_MAX_SIZE = 32768;
    private static final long serialVersionUID = 0;
    final transient Object[] alternatingKeysAndValues;
    private final transient Object hashTable;
    private final transient int size;

    public static class EntrySet<K, V> extends ImmutableSet<Map.Entry<K, V>> {
        /* access modifiers changed from: private */
        public final transient Object[] alternatingKeysAndValues;
        /* access modifiers changed from: private */
        public final transient int keyOffset;
        private final transient ImmutableMap<K, V> map;
        /* access modifiers changed from: private */
        public final transient int size;

        public EntrySet(ImmutableMap<K, V> immutableMap, Object[] objArr, int i, int i2) {
            this.map = immutableMap;
            this.alternatingKeysAndValues = objArr;
            this.keyOffset = i;
            this.size = i2;
        }

        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            return value != null && value.equals(this.map.get(key));
        }

        public int copyIntoArray(Object[] objArr, int i) {
            return asList().copyIntoArray(objArr, i);
        }

        public ImmutableList<Map.Entry<K, V>> createAsList() {
            return new ImmutableList<Map.Entry<K, V>>() {
                public boolean isPartialView() {
                    return true;
                }

                public int size() {
                    return EntrySet.this.size;
                }

                public Object writeReplace() {
                    return super.writeReplace();
                }

                public Map.Entry<K, V> get(int i) {
                    C5505OooOOO0.OoooO0(i, EntrySet.this.size);
                    int i2 = i * 2;
                    Object obj = EntrySet.this.alternatingKeysAndValues[EntrySet.this.keyOffset + i2];
                    Objects.requireNonNull(obj);
                    Object obj2 = EntrySet.this.alternatingKeysAndValues[i2 + (EntrySet.this.keyOffset ^ 1)];
                    Objects.requireNonNull(obj2);
                    return new AbstractMap.SimpleImmutableEntry(obj, obj2);
                }
            };
        }

        public boolean isPartialView() {
            return true;
        }

        public int size() {
            return this.size;
        }

        public Object writeReplace() {
            return super.writeReplace();
        }

        public oOO00O iterator() {
            return asList().iterator();
        }
    }

    public static final class KeySet<K> extends ImmutableSet<K> {
        private final transient ImmutableList<K> list;
        private final transient ImmutableMap<K, ?> map;

        public KeySet(ImmutableMap<K, ?> immutableMap, ImmutableList<K> immutableList) {
            this.map = immutableMap;
            this.list = immutableList;
        }

        public ImmutableList<K> asList() {
            return this.list;
        }

        public boolean contains(Object obj) {
            return this.map.get(obj) != null;
        }

        public int copyIntoArray(Object[] objArr, int i) {
            return asList().copyIntoArray(objArr, i);
        }

        public boolean isPartialView() {
            return true;
        }

        public int size() {
            return this.map.size();
        }

        public Object writeReplace() {
            return super.writeReplace();
        }

        public oOO00O iterator() {
            return asList().iterator();
        }
    }

    public static final class KeysOrValuesAsList extends ImmutableList<Object> {
        private final transient Object[] alternatingKeysAndValues;
        private final transient int offset;
        private final transient int size;

        public KeysOrValuesAsList(Object[] objArr, int i, int i2) {
            this.alternatingKeysAndValues = objArr;
            this.offset = i;
            this.size = i2;
        }

        public Object get(int i) {
            C5505OooOOO0.OoooO0(i, this.size);
            Object obj = this.alternatingKeysAndValues[(i * 2) + this.offset];
            Objects.requireNonNull(obj);
            return obj;
        }

        public boolean isPartialView() {
            return true;
        }

        public int size() {
            return this.size;
        }

        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    private RegularImmutableMap(Object obj, Object[] objArr, int i) {
        this.hashTable = obj;
        this.alternatingKeysAndValues = objArr;
        this.size = i;
    }

    public static <K, V> RegularImmutableMap<K, V> create(int i, Object[] objArr) {
        return create(i, objArr, (Oooo000) null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.Object createHashTable(java.lang.Object[] r16, int r17, int r18, int r19) {
        /*
            r0 = r17
            r1 = r18
            r2 = 0
            r3 = 1
            if (r0 != r3) goto L_0x0015
            r0 = r16[r19]
            java.util.Objects.requireNonNull(r0)
            r0 = r19 ^ 1
            r0 = r16[r0]
            java.util.Objects.requireNonNull(r0)
            return r2
        L_0x0015:
            int r4 = r1 + -1
            r5 = 128(0x80, float:1.794E-43)
            r6 = 3
            r7 = -1
            r8 = 2
            r9 = 0
            if (r1 > r5) goto L_0x0086
            byte[] r1 = new byte[r1]
            java.util.Arrays.fill(r1, r7)
            r5 = r9
            r7 = r5
        L_0x0026:
            if (r5 >= r0) goto L_0x0075
            int r10 = r5 * 2
            int r10 = r10 + r19
            int r11 = r7 * 2
            int r11 = r11 + r19
            r12 = r16[r10]
            java.util.Objects.requireNonNull(r12)
            r10 = r10 ^ r3
            r10 = r16[r10]
            java.util.Objects.requireNonNull(r10)
            int r13 = r12.hashCode()
            int r13 = oOOO0O0O.o0Ooo.C5216Oooooo0.Wja3o2vx62(r13)
        L_0x0043:
            r13 = r13 & r4
            byte r14 = r1[r13]
            r15 = 255(0xff, float:3.57E-43)
            r14 = r14 & r15
            if (r14 != r15) goto L_0x0059
            byte r14 = (byte) r11
            r1[r13] = r14
            if (r7 >= r5) goto L_0x0056
            r16[r11] = r12
            r11 = r11 ^ 1
            r16[r11] = r10
        L_0x0056:
            int r7 = r7 + 1
            goto L_0x006f
        L_0x0059:
            r15 = r16[r14]
            boolean r15 = r12.equals(r15)
            if (r15 == 0) goto L_0x0072
            oOOO0O0O.o0Ooo.o00ooo r2 = new oOOO0O0O.o0Ooo.o00ooo
            r11 = r14 ^ 1
            r13 = r16[r11]
            java.util.Objects.requireNonNull(r13)
            r2.<init>(r12, r10, r13)
            r16[r11] = r10
        L_0x006f:
            int r5 = r5 + 1
            goto L_0x0026
        L_0x0072:
            int r13 = r13 + 1
            goto L_0x0043
        L_0x0075:
            if (r7 != r0) goto L_0x0078
            goto L_0x0085
        L_0x0078:
            java.lang.Object[] r0 = new java.lang.Object[r6]
            r0[r9] = r1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)
            r0[r3] = r1
            r0[r8] = r2
            r1 = r0
        L_0x0085:
            return r1
        L_0x0086:
            r5 = 32768(0x8000, float:4.5918E-41)
            if (r1 > r5) goto L_0x00f3
            short[] r1 = new short[r1]
            java.util.Arrays.fill(r1, r7)
            r5 = r9
            r7 = r5
        L_0x0092:
            if (r5 >= r0) goto L_0x00e2
            int r10 = r5 * 2
            int r10 = r10 + r19
            int r11 = r7 * 2
            int r11 = r11 + r19
            r12 = r16[r10]
            java.util.Objects.requireNonNull(r12)
            r10 = r10 ^ r3
            r10 = r16[r10]
            java.util.Objects.requireNonNull(r10)
            int r13 = r12.hashCode()
            int r13 = oOOO0O0O.o0Ooo.C5216Oooooo0.Wja3o2vx62(r13)
        L_0x00af:
            r13 = r13 & r4
            short r14 = r1[r13]
            r15 = 65535(0xffff, float:9.1834E-41)
            r14 = r14 & r15
            if (r14 != r15) goto L_0x00c6
            short r14 = (short) r11
            r1[r13] = r14
            if (r7 >= r5) goto L_0x00c3
            r16[r11] = r12
            r11 = r11 ^ 1
            r16[r11] = r10
        L_0x00c3:
            int r7 = r7 + 1
            goto L_0x00dc
        L_0x00c6:
            r15 = r16[r14]
            boolean r15 = r12.equals(r15)
            if (r15 == 0) goto L_0x00df
            oOOO0O0O.o0Ooo.o00ooo r2 = new oOOO0O0O.o0Ooo.o00ooo
            r11 = r14 ^ 1
            r13 = r16[r11]
            java.util.Objects.requireNonNull(r13)
            r2.<init>(r12, r10, r13)
            r16[r11] = r10
        L_0x00dc:
            int r5 = r5 + 1
            goto L_0x0092
        L_0x00df:
            int r13 = r13 + 1
            goto L_0x00af
        L_0x00e2:
            if (r7 != r0) goto L_0x00e5
            goto L_0x00f2
        L_0x00e5:
            java.lang.Object[] r0 = new java.lang.Object[r6]
            r0[r9] = r1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)
            r0[r3] = r1
            r0[r8] = r2
            r1 = r0
        L_0x00f2:
            return r1
        L_0x00f3:
            int[] r1 = new int[r1]
            java.util.Arrays.fill(r1, r7)
            r5 = r9
            r10 = r5
        L_0x00fa:
            if (r5 >= r0) goto L_0x0147
            int r11 = r5 * 2
            int r11 = r11 + r19
            int r12 = r10 * 2
            int r12 = r12 + r19
            r13 = r16[r11]
            java.util.Objects.requireNonNull(r13)
            r11 = r11 ^ r3
            r11 = r16[r11]
            java.util.Objects.requireNonNull(r11)
            int r14 = r13.hashCode()
            int r14 = oOOO0O0O.o0Ooo.C5216Oooooo0.Wja3o2vx62(r14)
        L_0x0117:
            r14 = r14 & r4
            r15 = r1[r14]
            if (r15 != r7) goto L_0x0129
            r1[r14] = r12
            if (r10 >= r5) goto L_0x0126
            r16[r12] = r13
            r12 = r12 ^ 1
            r16[r12] = r11
        L_0x0126:
            int r10 = r10 + 1
            goto L_0x013f
        L_0x0129:
            r7 = r16[r15]
            boolean r7 = r13.equals(r7)
            if (r7 == 0) goto L_0x0143
            oOOO0O0O.o0Ooo.o00ooo r2 = new oOOO0O0O.o0Ooo.o00ooo
            r7 = r15 ^ 1
            r12 = r16[r7]
            java.util.Objects.requireNonNull(r12)
            r2.<init>(r13, r11, r12)
            r16[r7] = r11
        L_0x013f:
            int r5 = r5 + 1
            r7 = -1
            goto L_0x00fa
        L_0x0143:
            int r14 = r14 + 1
            r7 = -1
            goto L_0x0117
        L_0x0147:
            if (r10 != r0) goto L_0x014a
            goto L_0x0157
        L_0x014a:
            java.lang.Object[] r0 = new java.lang.Object[r6]
            r0[r9] = r1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r10)
            r0[r3] = r1
            r0[r8] = r2
            r1 = r0
        L_0x0157:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.collect.RegularImmutableMap.createHashTable(java.lang.Object[], int, int, int):java.lang.Object");
    }

    public static Object createHashTableOrThrow(Object[] objArr, int i, int i2, int i3) {
        Object createHashTable = createHashTable(objArr, i, i2, i3);
        if (!(createHashTable instanceof Object[])) {
            return createHashTable;
        }
        throw ((C5291o00ooo) ((Object[]) createHashTable)[2]).HISPj7KHQ7();
    }

    public ImmutableSet<Map.Entry<K, V>> createEntrySet() {
        return new EntrySet(this, this.alternatingKeysAndValues, 0, this.size);
    }

    public ImmutableSet<K> createKeySet() {
        return new KeySet(this, new KeysOrValuesAsList(this.alternatingKeysAndValues, 0, this.size));
    }

    public ImmutableCollection<V> createValues() {
        return new KeysOrValuesAsList(this.alternatingKeysAndValues, 1, this.size);
    }

    public V get(Object obj) {
        V v = get(this.hashTable, this.alternatingKeysAndValues, this.size, 0, obj);
        if (v == null) {
            return null;
        }
        return v;
    }

    public boolean isPartialView() {
        return false;
    }

    public int size() {
        return this.size;
    }

    public Object writeReplace() {
        return super.writeReplace();
    }

    public static <K, V> RegularImmutableMap<K, V> create(int i, Object[] objArr, Oooo000 oooo000) {
        if (i == 0) {
            return (RegularImmutableMap) EMPTY;
        }
        if (i == 1) {
            Objects.requireNonNull(objArr[0]);
            Objects.requireNonNull(objArr[1]);
            return new RegularImmutableMap<>((Object) null, objArr, 1);
        }
        C5505OooOOO0.OoooO(i, objArr.length >> 1);
        Object createHashTable = createHashTable(objArr, i, ImmutableSet.chooseTableSize(i), 0);
        if (createHashTable instanceof Object[]) {
            Object[] objArr2 = (Object[]) createHashTable;
            C5291o00ooo o00ooo = (C5291o00ooo) objArr2[2];
            if (oooo000 != null) {
                oooo000.eyd3OXAZgV = o00ooo;
                Object obj = objArr2[0];
                int intValue = ((Integer) objArr2[1]).intValue();
                objArr = Arrays.copyOf(objArr, intValue * 2);
                createHashTable = obj;
                i = intValue;
            } else {
                throw o00ooo.HISPj7KHQ7();
            }
        }
        return new RegularImmutableMap<>(createHashTable, objArr, i);
    }

    public static Object get(Object obj, Object[] objArr, int i, int i2, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i == 1) {
            Object obj3 = objArr[i2];
            Objects.requireNonNull(obj3);
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i2 ^ 1];
            Objects.requireNonNull(obj4);
            return obj4;
        } else if (obj == null) {
            return null;
        } else {
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                int length = bArr.length - 1;
                int Wja3o2vx62 = C5216Oooooo0.Wja3o2vx62(obj2.hashCode());
                while (true) {
                    int i3 = Wja3o2vx62 & length;
                    byte b2 = bArr[i3] & 255;
                    if (b2 == 255) {
                        return null;
                    }
                    if (obj2.equals(objArr[b2])) {
                        return objArr[b2 ^ 1];
                    }
                    Wja3o2vx62 = i3 + 1;
                }
            } else if (obj instanceof short[]) {
                short[] sArr = (short[]) obj;
                int length2 = sArr.length - 1;
                int Wja3o2vx622 = C5216Oooooo0.Wja3o2vx62(obj2.hashCode());
                while (true) {
                    int i4 = Wja3o2vx622 & length2;
                    short s = sArr[i4] & 65535;
                    if (s == 65535) {
                        return null;
                    }
                    if (obj2.equals(objArr[s])) {
                        return objArr[s ^ 1];
                    }
                    Wja3o2vx622 = i4 + 1;
                }
            } else {
                int[] iArr = (int[]) obj;
                int length3 = iArr.length - 1;
                int Wja3o2vx623 = C5216Oooooo0.Wja3o2vx62(obj2.hashCode());
                while (true) {
                    int i5 = Wja3o2vx623 & length3;
                    int i6 = iArr[i5];
                    if (i6 == -1) {
                        return null;
                    }
                    if (obj2.equals(objArr[i6])) {
                        return objArr[i6 ^ 1];
                    }
                    Wja3o2vx623 = i5 + 1;
                }
            }
        }
    }
}
