package com.google.common.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import oOOO0O0O.o0Ooo.C5270o000o0Oo;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class o00000OO extends C5270o000o0Oo {
    public final /* synthetic */ StandardTable o0000OO;
    public final /* synthetic */ int o0000OOO;
    public final /* synthetic */ Object o0000OOo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public o00000OO(StandardTable standardTable, byte b2) {
        super(0);
        this.o0000OO = standardTable;
    }

    public final void clear() {
        this.o0000OO.backingMap.clear();
    }

    public final boolean contains(Object obj) {
        Map map;
        switch (this.o0000OOO) {
            case 0:
                return ((StandardTable) this.o0000OOo).containsColumn(obj);
            case 1:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    C4937o00000o0 o00000o0 = (C4937o00000o0) this.o0000OOo;
                    if (o00000o0.o0000OO0.containsColumn(entry.getKey())) {
                        Object key = entry.getKey();
                        StandardTable standardTable = o00000o0.o0000OO0;
                        if (standardTable.containsColumn(key)) {
                            Objects.requireNonNull(key);
                            map = standardTable.column(key);
                        } else {
                            map = null;
                        }
                        Objects.requireNonNull(map);
                        return map.equals(entry.getValue());
                    }
                }
                return false;
            default:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry2 = (Map.Entry) obj;
                return entry2.getKey() != null && (entry2.getValue() instanceof Map) && C8368OooOo0o.OoooOo0(entry2, ((C4938o00000oO) this.o0000OOo).o0000OO0.backingMap.entrySet());
        }
    }

    public final boolean isEmpty() {
        return this.o0000OO.backingMap.isEmpty();
    }

    public final Iterator iterator() {
        switch (this.o0000OOO) {
            case 0:
                return ((StandardTable) this.o0000OOo).createColumnKeyIterator();
            case 1:
                Set columnKeySet = ((C4937o00000o0) this.o0000OOo).o0000OO0.columnKeySet();
                return new oo000o(columnKeySet.iterator(), new C4936o00000Oo(this, 0));
            default:
                Set<R> keySet = ((C4938o00000oO) this.o0000OOo).o0000OO0.backingMap.keySet();
                return new oo000o(keySet.iterator(), new C4936o00000Oo(this, 1));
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
                if (!contains(obj) || !(obj instanceof Map.Entry)) {
                    return false;
                }
                Map unused = ((C4937o00000o0) this.o0000OOo).o0000OO0.removeColumn(((Map.Entry) obj).getKey());
                return true;
            default:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return entry.getKey() != null && (entry.getValue() instanceof Map) && ((C4938o00000oO) this.o0000OOo).o0000OO0.backingMap.entrySet().remove(entry);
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
                    if (C6887OooO0oo.Oooo(collection, next.keySet().iterator())) {
                        if (next.isEmpty()) {
                            it2.remove();
                        }
                        z = true;
                    }
                }
                return z;
            case 1:
                collection.getClass();
                return C4924OoooOoO.OooOOOo(this, collection.iterator());
            default:
                return super.removeAll(collection);
        }
    }

    public boolean retainAll(Collection collection) {
        switch (this.o0000OOO) {
            case 0:
                collection.getClass();
                Iterator<Map<C, V>> it2 = ((StandardTable) this.o0000OOo).backingMap.values().iterator();
                boolean z = false;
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
                C4937o00000o0 o00000o0 = (C4937o00000o0) this.o0000OOo;
                Iterator it3 = C4924OoooOoO.OooOO0o(o00000o0.o0000OO0.columnKeySet().iterator()).iterator();
                boolean z2 = false;
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    if (!collection.contains(new ImmutableEntry(next2, o00000o0.o0000OO0.column(next2)))) {
                        Map unused = o00000o0.o0000OO0.removeColumn(next2);
                        z2 = true;
                    }
                }
                return z2;
            default:
                return super.retainAll(collection);
        }
    }

    public final int size() {
        switch (this.o0000OOO) {
            case 0:
                return C6887OooO0oo.OoooO(((StandardTable) this.o0000OOo).createColumnKeyIterator());
            case 1:
                return ((C4937o00000o0) this.o0000OOo).o0000OO0.columnKeySet().size();
            default:
                return ((C4938o00000oO) this.o0000OOo).o0000OO0.backingMap.size();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public o00000OO(StandardTable standardTable) {
        this(standardTable, (byte) 0);
        this.o0000OOO = 0;
        this.o0000OOo = standardTable;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public o00000OO(C4938o00000oO o00000oo) {
        this(o00000oo.o0000OO0, (byte) 0);
        this.o0000OOO = 2;
        this.o0000OOo = o00000oo;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public o00000OO(C4937o00000o0 o00000o0) {
        this(o00000o0.o0000OO0, (byte) 0);
        this.o0000OOO = 1;
        this.o0000OOo = o00000o0;
    }
}
