package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.Iterator;
import oOOO0O0O.o0Ooo.C5175OooO0oo;
import oOOO0O0O.o0Ooo.o0000OO0;

/* renamed from: com.google.common.collect.OooOo0  reason: case insensitive filesystem */
public final class C4897OooOo0 extends AbstractCollection {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C4897OooOo0(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final void clear() {
        switch (this.o0000OO0) {
            case 0:
                ((CompactHashMap) this.o0000OO).clear();
                return;
            case 1:
                ((MapMakerInternalMap) this.o0000OO).clear();
                return;
            default:
                ((C5175OooO0oo) this.o0000OO).clear();
                return;
        }
    }

    public boolean contains(Object obj) {
        switch (this.o0000OO0) {
            case 1:
                return ((MapMakerInternalMap) this.o0000OO).containsValue(obj);
            case 2:
                return ((C5175OooO0oo) this.o0000OO).containsValue(obj);
            default:
                return super.contains(obj);
        }
    }

    public boolean isEmpty() {
        switch (this.o0000OO0) {
            case 1:
                return ((MapMakerInternalMap) this.o0000OO).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    public final Iterator iterator() {
        switch (this.o0000OO0) {
            case 0:
                return ((CompactHashMap) this.o0000OO).valuesIterator();
            case 1:
                return new o0000OO0((MapMakerInternalMap) this.o0000OO, 2);
            default:
                return ((C5175OooO0oo) this.o0000OO).valuesIterator();
        }
    }

    public final int size() {
        switch (this.o0000OO0) {
            case 0:
                return ((CompactHashMap) this.o0000OO).size();
            case 1:
                return ((MapMakerInternalMap) this.o0000OO).size();
            default:
                return ((C5175OooO0oo) this.o0000OO).size();
        }
    }

    public Object[] toArray() {
        switch (this.o0000OO0) {
            case 1:
                return MapMakerInternalMap.toArrayList(this).toArray();
            default:
                return super.toArray();
        }
    }

    public Object[] toArray(Object[] objArr) {
        switch (this.o0000OO0) {
            case 1:
                return MapMakerInternalMap.toArrayList(this).toArray(objArr);
            default:
                return super.toArray(objArr);
        }
    }
}
