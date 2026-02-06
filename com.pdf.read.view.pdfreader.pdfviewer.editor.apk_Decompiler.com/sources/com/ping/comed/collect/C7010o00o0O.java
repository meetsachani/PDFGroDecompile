package com.ping.comed.collect;

import com.ping.comed.base.BsUTWEAMAI;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o0Ooo.C5270o000o0Oo;
import oOOO0O0O.oO00OOO.C7289OooO0o0;
import oOOO0O0O.oO00OOO.OooO0o;
import oOOO0O0O.oO00OOO.OooOO0O;
import oOOO0O0O.oOo00Oo0.C9772OooOOOo;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;

/* renamed from: com.ping.comed.collect.o00o0O  reason: case insensitive filesystem */
public final class C7010o00o0O extends C5270o000o0Oo {
    public final /* synthetic */ StandardTable o0000OO;
    public final /* synthetic */ int o0000OOO;
    public final /* synthetic */ Object o0000OOo;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C7010o00o0O(oo000o oo000o) {
        this(oo000o.o0000OO0, (byte) 0);
        this.o0000OOO = 1;
        this.o0000OOo = oo000o;
    }

    public final void clear() {
        this.o0000OO.backingMap.clear();
    }

    public final boolean contains(Object obj) {
        boolean z;
        Object obj2 = this.o0000OOo;
        switch (this.o0000OOO) {
            case 0:
                return ((StandardTable) obj2).containsColumn(obj);
            case 1:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                oo000o oo000o = (oo000o) obj2;
                if (!oo000o.o0000OO0.containsColumn(entry.getKey())) {
                    return false;
                }
                Object key = entry.getKey();
                StandardTable standardTable = oo000o.o0000OO0;
                return (standardTable.containsColumn(key) ? standardTable.column(key) : null).equals(entry.getValue());
            default:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry2 = (Map.Entry) obj;
                if (entry2.getKey() == null || !(entry2.getValue() instanceof Map)) {
                    return false;
                }
                Set<Map.Entry<R, Map<C, V>>> entrySet = ((o00oO0O) obj2).o0000OO0.backingMap.entrySet();
                C7289OooO0o0 oooO0o0 = C9772OooOOOo.HISPj7KHQ7;
                entrySet.getClass();
                try {
                    z = entrySet.contains(entry2);
                } catch (ClassCastException | NullPointerException unused) {
                    z = false;
                }
                return z;
        }
    }

    public final boolean isEmpty() {
        return this.o0000OO.backingMap.isEmpty();
    }

    public final Iterator iterator() {
        Object obj = this.o0000OOo;
        switch (this.o0000OOO) {
            case 0:
                return ((StandardTable) obj).createColumnKeyIterator();
            case 1:
                Set columnKeySet = ((oo000o) obj).o0000OO0.columnKeySet();
                C7012o00ooo o00ooo = new C7012o00ooo(this, 0);
                OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
                return new o000oOoO(columnKeySet.iterator(), o00ooo);
            default:
                Set<R> keySet = ((o00oO0O) obj).o0000OO0.backingMap.keySet();
                C7012o00ooo o00ooo2 = new C7012o00ooo(this, 1);
                OooO0o oooO0o2 = C6997OoooOOo.HISPj7KHQ7;
                return new o000oOoO(keySet.iterator(), o00ooo2);
        }
    }

    public final boolean remove(Object obj) {
        switch (this.o0000OOO) {
            case 0:
                boolean z = false;
                if (obj != null) {
                    Iterator<Map<C, V>> it2 = ((StandardTable) this.o0000OOo).backingMap.values().iterator();
                    while (it2.hasNext()) {
                        Map next = it2.next();
                        if (next.keySet().remove(obj)) {
                            if (next.isEmpty()) {
                                it2.remove();
                            }
                            z = true;
                        }
                    }
                }
                return z;
            case 1:
                if (!contains(obj)) {
                    return false;
                }
                Map unused = ((oo000o) this.o0000OOo).o0000OO0.removeColumn(((Map.Entry) obj).getKey());
                return true;
            default:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    return entry.getKey() != null && (entry.getValue() instanceof Map) && ((o00oO0O) this.o0000OOo).o0000OO0.backingMap.entrySet().remove(entry);
                }
        }
    }

    public boolean removeAll(Collection collection) {
        switch (this.o0000OOO) {
            case 0:
                collection.getClass();
                Iterator<Map<C, V>> it2 = ((StandardTable) this.o0000OOo).backingMap.values().iterator();
                boolean z = false;
                while (it2.hasNext()) {
                    Map next = it2.next();
                    Iterator it3 = next.keySet().iterator();
                    OooOO0O BsUTWEAMAI = BsUTWEAMAI.BsUTWEAMAI(collection);
                    boolean z2 = false;
                    while (it3.hasNext()) {
                        if (BsUTWEAMAI.apply(it3.next())) {
                            it3.remove();
                            z2 = true;
                        }
                    }
                    if (z2) {
                        if (next.isEmpty()) {
                            it2.remove();
                        }
                        z = true;
                    }
                }
                return z;
            case 1:
                collection.getClass();
                return C9850o000Ooo.OooOOOO(this, collection.iterator());
            default:
                return super.removeAll(collection);
        }
    }

    public boolean retainAll(Collection collection) {
        boolean z = false;
        Object obj = this.o0000OOo;
        switch (this.o0000OOO) {
            case 0:
                collection.getClass();
                Iterator<Map<C, V>> it2 = ((StandardTable) obj).backingMap.values().iterator();
                while (it2.hasNext()) {
                    Map next = it2.next();
                    if (next.keySet().retainAll(collection)) {
                        if (next.isEmpty()) {
                            it2.remove();
                        }
                        z = true;
                    }
                }
                return z;
            case 1:
                collection.getClass();
                oo000o oo000o = (oo000o) obj;
                Iterator it3 = C9850o000Ooo.OooOO0(oo000o.o0000OO0.columnKeySet().iterator()).iterator();
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    Map column = oo000o.o0000OO0.column(next2);
                    OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
                    if (!collection.contains(new ImmutableEntry(next2, column))) {
                        Map unused = oo000o.o0000OO0.removeColumn(next2);
                        z = true;
                    }
                }
                return z;
            default:
                return super.retainAll(collection);
        }
    }

    public final int size() {
        switch (this.o0000OOO) {
            case 0:
                Iterator createColumnKeyIterator = ((StandardTable) this.o0000OOo).createColumnKeyIterator();
                int i = 0;
                while (createColumnKeyIterator.hasNext()) {
                    createColumnKeyIterator.next();
                    i++;
                }
                return i;
            case 1:
                return ((oo000o) this.o0000OOo).o0000OO0.columnKeySet().size();
            default:
                return ((o00oO0O) this.o0000OOo).o0000OO0.backingMap.size();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C7010o00o0O(o00oO0O o00oo0o) {
        this(o00oo0o.o0000OO0, (byte) 0);
        this.o0000OOO = 2;
        this.o0000OOo = o00oo0o;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C7010o00o0O(StandardTable standardTable) {
        this(standardTable, (byte) 0);
        this.o0000OOO = 0;
        this.o0000OOo = standardTable;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7010o00o0O(StandardTable standardTable, byte b2) {
        super(2);
        this.o0000OO = standardTable;
    }
}
