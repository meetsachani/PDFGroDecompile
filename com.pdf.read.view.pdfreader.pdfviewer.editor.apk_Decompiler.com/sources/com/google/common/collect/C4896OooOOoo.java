package com.google.common.collect;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo.C5175OooO0oo;
import oOOO0O0O.o0Ooo.C5190OooOooo;
import oOOO0O0O.o0Ooo.C5280o000oo0O;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: com.google.common.collect.OooOOoo  reason: case insensitive filesystem */
public final class C4896OooOOoo extends AbstractSet {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C4896OooOOoo(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final void clear() {
        switch (this.o0000OO0) {
            case 0:
                ((CompactHashMap) this.o0000OO).clear();
                return;
            case 1:
                ((CompactHashMap) this.o0000OO).clear();
                return;
            default:
                ((C5175OooO0oo) this.o0000OO).clear();
                return;
        }
    }

    public final boolean contains(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                CompactHashMap compactHashMap = (CompactHashMap) this.o0000OO;
                Map delegateOrNull = compactHashMap.delegateOrNull();
                if (delegateOrNull != null) {
                    return delegateOrNull.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int access$500 = compactHashMap.indexOf(entry.getKey());
                    if (access$500 != -1 && C4651Wja3o2vx62.OooOo00(compactHashMap.value(access$500), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            case 1:
                return ((CompactHashMap) this.o0000OO).containsKey(obj);
            default:
                if (!(obj instanceof C5280o000oo0O)) {
                    return false;
                }
                C5280o000oo0O o000oo0o = (C5280o000oo0O) obj;
                Map map = (Map) C4924OoooOoO.OooOOo(o000oo0o.getRowKey(), ((C5175OooO0oo) this.o0000OO).rowMap());
                if (map == null) {
                    return false;
                }
                return C8368OooOo0o.OoooOo0(new ImmutableEntry(o000oo0o.getColumnKey(), o000oo0o.getValue()), map.entrySet());
        }
    }

    public final Iterator iterator() {
        switch (this.o0000OO0) {
            case 0:
                return ((CompactHashMap) this.o0000OO).entrySetIterator();
            case 1:
                return ((CompactHashMap) this.o0000OO).keySetIterator();
            default:
                return ((C5175OooO0oo) this.o0000OO).cellIterator();
        }
    }

    public final boolean remove(Object obj) {
        int access$700;
        int DxDJysLV5r;
        boolean z;
        switch (this.o0000OO0) {
            case 0:
                CompactHashMap compactHashMap = (CompactHashMap) this.o0000OO;
                Map delegateOrNull = compactHashMap.delegateOrNull();
                if (delegateOrNull != null) {
                    return delegateOrNull.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!compactHashMap.needsAllocArrays() && (DxDJysLV5r = C5190OooOooo.DxDJysLV5r(entry.getKey(), entry.getValue(), access$700, compactHashMap.requireTable(), compactHashMap.requireEntries(), compactHashMap.requireKeys(), compactHashMap.requireValues())) != -1) {
                        compactHashMap.moveLastEntry(DxDJysLV5r, (access$700 = compactHashMap.hashTableMask()));
                        CompactHashMap.access$1210(compactHashMap);
                        compactHashMap.incrementModCount();
                        return true;
                    }
                }
                return false;
            case 1:
                CompactHashMap compactHashMap2 = (CompactHashMap) this.o0000OO;
                Map delegateOrNull2 = compactHashMap2.delegateOrNull();
                return delegateOrNull2 != null ? delegateOrNull2.keySet().remove(obj) : compactHashMap2.removeHelper(obj) != CompactHashMap.NOT_FOUND;
            default:
                if (!(obj instanceof C5280o000oo0O)) {
                    return false;
                }
                C5280o000oo0O o000oo0o = (C5280o000oo0O) obj;
                Map map = (Map) C4924OoooOoO.OooOOo(o000oo0o.getRowKey(), ((C5175OooO0oo) this.o0000OO).rowMap());
                if (map == null) {
                    return false;
                }
                Set entrySet = map.entrySet();
                ImmutableEntry immutableEntry = new ImmutableEntry(o000oo0o.getColumnKey(), o000oo0o.getValue());
                entrySet.getClass();
                try {
                    z = entrySet.remove(immutableEntry);
                } catch (ClassCastException | NullPointerException unused) {
                    z = false;
                }
                return z;
        }
    }

    public final int size() {
        switch (this.o0000OO0) {
            case 0:
                return ((CompactHashMap) this.o0000OO).size();
            case 1:
                return ((CompactHashMap) this.o0000OO).size();
            default:
                return ((C5175OooO0oo) this.o0000OO).size();
        }
    }
}
