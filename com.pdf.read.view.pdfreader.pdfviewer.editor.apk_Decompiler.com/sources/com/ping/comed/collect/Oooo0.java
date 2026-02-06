package com.ping.comed.collect;

import com.ping.comed.collect.LinkedHashMultimap;
import java.util.Arrays;
import java.util.Iterator;
import oOOO0O0O.o0Ooo.C5270o000o0Oo;
import oOOO0O0O.oOo00Oo0.C9801OoooOOo;
import oOOO0O0O.oOo00Oo0.o0Oo0oo;

public final class Oooo0 extends C5270o000o0Oo implements o0Oo0oo {
    /* access modifiers changed from: private */
    public o0Oo0oo firstEntry;
    private final Object key;
    private o0Oo0oo lastEntry;
    /* access modifiers changed from: private */
    public int modCount = 0;
    public LinkedHashMultimap.ValueEntry[] o0000OO;
    public final /* synthetic */ LinkedHashMultimap o0000OOO;
    private int size = 0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Oooo0(LinkedHashMultimap linkedHashMultimap, Object obj, int i) {
        super(2);
        this.o0000OOO = linkedHashMultimap;
        this.key = obj;
        this.firstEntry = this;
        this.lastEntry = this;
        this.o0000OO = new LinkedHashMultimap.ValueEntry[C9801OoooOOo.HISPj7KHQ7(i, 1.0d)];
    }

    public final boolean add(Object obj) {
        int eyd3OXAZgV = C9801OoooOOo.eyd3OXAZgV(obj == null ? 0 : obj.hashCode());
        LinkedHashMultimap.ValueEntry<K, V>[] valueEntryArr = this.o0000OO;
        int length = (valueEntryArr.length - 1) & eyd3OXAZgV;
        LinkedHashMultimap.ValueEntry<K, V> valueEntry = valueEntryArr[length];
        for (LinkedHashMultimap.ValueEntry<K, V> valueEntry2 = valueEntry; valueEntry2 != null; valueEntry2 = valueEntry2.nextInValueBucket) {
            if (valueEntry2.matchesValue(obj, eyd3OXAZgV)) {
                return false;
            }
        }
        LinkedHashMultimap.ValueEntry valueEntry3 = new LinkedHashMultimap.ValueEntry(this.key, obj, eyd3OXAZgV, valueEntry);
        LinkedHashMultimap.succeedsInValueSet(this.lastEntry, valueEntry3);
        LinkedHashMultimap.succeedsInValueSet(valueEntry3, this);
        LinkedHashMultimap linkedHashMultimap = this.o0000OOO;
        LinkedHashMultimap.succeedsInMultimap(linkedHashMultimap.multimapHeaderEntry.getPredecessorInMultimap(), valueEntry3);
        LinkedHashMultimap.succeedsInMultimap(valueEntry3, linkedHashMultimap.multimapHeaderEntry);
        LinkedHashMultimap.ValueEntry[] valueEntryArr2 = this.o0000OO;
        valueEntryArr2[length] = valueEntry3;
        int i = this.size + 1;
        this.size = i;
        this.modCount++;
        if (C9801OoooOOo.Wja3o2vx62(i, valueEntryArr2.length)) {
            int length2 = this.o0000OO.length * 2;
            LinkedHashMultimap.ValueEntry<K, V>[] valueEntryArr3 = new LinkedHashMultimap.ValueEntry[length2];
            this.o0000OO = valueEntryArr3;
            for (o0Oo0oo o0oo0oo = this.firstEntry; o0oo0oo != this; o0oo0oo = o0oo0oo.getSuccessorInValueSet()) {
                LinkedHashMultimap.ValueEntry<K, V> valueEntry4 = (LinkedHashMultimap.ValueEntry) o0oo0oo;
                int i2 = valueEntry4.smearedValueHash & (length2 - 1);
                valueEntry4.nextInValueBucket = valueEntryArr3[i2];
                valueEntryArr3[i2] = valueEntry4;
            }
        }
        return true;
    }

    public final void clear() {
        Arrays.fill(this.o0000OO, (Object) null);
        this.size = 0;
        for (o0Oo0oo o0oo0oo = this.firstEntry; o0oo0oo != this; o0oo0oo = o0oo0oo.getSuccessorInValueSet()) {
            LinkedHashMultimap.deleteFromMultimap((LinkedHashMultimap.ValueEntry) o0oo0oo);
        }
        LinkedHashMultimap.succeedsInValueSet(this, this);
        this.modCount++;
    }

    public final boolean contains(Object obj) {
        int eyd3OXAZgV = C9801OoooOOo.eyd3OXAZgV(obj == null ? 0 : obj.hashCode());
        LinkedHashMultimap.ValueEntry<K, V>[] valueEntryArr = this.o0000OO;
        for (LinkedHashMultimap.ValueEntry<K, V> valueEntry = valueEntryArr[(valueEntryArr.length - 1) & eyd3OXAZgV]; valueEntry != null; valueEntry = valueEntry.nextInValueBucket) {
            if (valueEntry.matchesValue(obj, eyd3OXAZgV)) {
                return true;
            }
        }
        return false;
    }

    public final o0Oo0oo getPredecessorInValueSet() {
        return this.lastEntry;
    }

    public final o0Oo0oo getSuccessorInValueSet() {
        return this.firstEntry;
    }

    public final Iterator iterator() {
        return new C6984Oooo00o(this);
    }

    public final boolean remove(Object obj) {
        int eyd3OXAZgV = C9801OoooOOo.eyd3OXAZgV(obj == null ? 0 : obj.hashCode());
        LinkedHashMultimap.ValueEntry<K, V>[] valueEntryArr = this.o0000OO;
        int length = (valueEntryArr.length - 1) & eyd3OXAZgV;
        LinkedHashMultimap.ValueEntry<K, V> valueEntry = null;
        for (LinkedHashMultimap.ValueEntry<K, V> valueEntry2 = valueEntryArr[length]; valueEntry2 != null; valueEntry2 = valueEntry2.nextInValueBucket) {
            if (valueEntry2.matchesValue(obj, eyd3OXAZgV)) {
                if (valueEntry == null) {
                    this.o0000OO[length] = valueEntry2.nextInValueBucket;
                } else {
                    valueEntry.nextInValueBucket = valueEntry2.nextInValueBucket;
                }
                LinkedHashMultimap.deleteFromValueSet(valueEntry2);
                LinkedHashMultimap.deleteFromMultimap(valueEntry2);
                this.size--;
                this.modCount++;
                return true;
            }
            valueEntry = valueEntry2;
        }
        return false;
    }

    public final void setPredecessorInValueSet(o0Oo0oo o0oo0oo) {
        this.lastEntry = o0oo0oo;
    }

    public final void setSuccessorInValueSet(o0Oo0oo o0oo0oo) {
        this.firstEntry = o0oo0oo;
    }

    public final int size() {
        return this.size;
    }
}
