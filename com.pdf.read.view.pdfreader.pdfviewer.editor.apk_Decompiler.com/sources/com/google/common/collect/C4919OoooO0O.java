package com.google.common.collect;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

/* renamed from: com.google.common.collect.OoooO0O  reason: case insensitive filesystem */
public final class C4919OoooO0O extends Oooo000 {
    private final Comparator<Object> comparator;
    private transient Object[] keys = new Object[4];
    private transient Object[] values = new Object[4];

    public C4919OoooO0O(Comparator comparator2) {
        super(4);
        comparator2.getClass();
        this.comparator = comparator2;
    }

    /* renamed from: OooO00o */
    public final ImmutableSortedMap eyd3OXAZgV() {
        int i = this.Wja3o2vx62;
        if (i == 0) {
            return ImmutableSortedMap.emptyMap(this.comparator);
        }
        if (i != 1) {
            Object[] copyOf = Arrays.copyOf(this.keys, i);
            Arrays.sort(copyOf, this.comparator);
            Object[] objArr = new Object[this.Wja3o2vx62];
            for (int i2 = 0; i2 < this.Wja3o2vx62; i2++) {
                if (i2 > 0) {
                    int i3 = i2 - 1;
                    if (this.comparator.compare(copyOf[i3], copyOf[i2]) == 0) {
                        throw new IllegalArgumentException("keys required to be distinct but compared as equal: " + copyOf[i3] + " and " + copyOf[i2]);
                    }
                }
                Object obj = this.keys[i2];
                Objects.requireNonNull(obj);
                int binarySearch = Arrays.binarySearch(copyOf, obj, this.comparator);
                Object obj2 = this.values[i2];
                Objects.requireNonNull(obj2);
                objArr[binarySearch] = obj2;
            }
            return new ImmutableSortedMap(new RegularImmutableSortedSet(ImmutableList.asImmutableList(copyOf), this.comparator), ImmutableList.asImmutableList(objArr));
        }
        Comparator<Object> comparator2 = this.comparator;
        Object obj3 = this.keys[0];
        Objects.requireNonNull(obj3);
        Object obj4 = this.values[0];
        Objects.requireNonNull(obj4);
        return ImmutableSortedMap.of(comparator2, obj3, obj4);
    }

    public final void OooO0O0(C4919OoooO0O ooooO0O) {
        int i = this.Wja3o2vx62 + ooooO0O.Wja3o2vx62;
        Object[] objArr = this.keys;
        if (i > objArr.length) {
            int OooOOo = Wja3o2vx62.OooOOo(objArr.length, i);
            this.keys = Arrays.copyOf(this.keys, OooOOo);
            this.values = Arrays.copyOf(this.values, OooOOo);
        }
        System.arraycopy(ooooO0O.keys, 0, this.keys, this.Wja3o2vx62, ooooO0O.Wja3o2vx62);
        System.arraycopy(ooooO0O.values, 0, this.values, this.Wja3o2vx62, ooooO0O.Wja3o2vx62);
        this.Wja3o2vx62 += ooooO0O.Wja3o2vx62;
    }

    public final void OooO0OO(Object obj, Object obj2) {
        int i = this.Wja3o2vx62 + 1;
        Object[] objArr = this.keys;
        if (i > objArr.length) {
            int OooOOo = Wja3o2vx62.OooOOo(objArr.length, i);
            this.keys = Arrays.copyOf(this.keys, OooOOo);
            this.values = Arrays.copyOf(this.values, OooOOo);
        }
        C8275HISPj7KHQ7.OooO0oo(obj, obj2);
        Object[] objArr2 = this.keys;
        int i2 = this.Wja3o2vx62;
        objArr2[i2] = obj;
        this.values[i2] = obj2;
        this.Wja3o2vx62 = i2 + 1;
    }

    public final Oooo000 OyIbF7L6XB(Map map) {
        super.OyIbF7L6XB(map);
        return this;
    }

    public final /* bridge */ /* synthetic */ Oooo000 R7N8DF4OVS(Object obj, Object obj2) {
        OooO0OO(obj, obj2);
        return this;
    }

    public final Oooo000 SJowARcXwM(Iterable iterable) {
        super.SJowARcXwM(iterable);
        return this;
    }

    public final ImmutableMap Wja3o2vx62() {
        throw new UnsupportedOperationException("ImmutableSortedMap.Builder does not yet implement buildKeepingLast()");
    }
}
