package com.google.common.collect;

import com.google.common.collect.LinkedHashMultimap;
import java.util.Arrays;
import java.util.Iterator;
import oOOO0O0O.o0Ooo.C5216Oooooo0;
import oOOO0O0O.o0Ooo.C5270o000o0Oo;
import oOOO0O0O.o0Ooo.o00000OO;

/* renamed from: com.google.common.collect.OoooOOo  reason: case insensitive filesystem */
public final class C4922OoooOOo extends C5270o000o0Oo implements o00000OO {
    /* access modifiers changed from: private */
    public o00000OO firstEntry;
    private final Object key;
    private o00000OO lastEntry;
    /* access modifiers changed from: private */
    public int modCount = 0;
    public LinkedHashMultimap.ValueEntry[] o0000OO;
    public final /* synthetic */ LinkedHashMultimap o0000OOO;
    private int size = 0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C4922OoooOOo(LinkedHashMultimap linkedHashMultimap, Object obj, int i) {
        super(0);
        this.o0000OOO = linkedHashMultimap;
        this.key = obj;
        this.firstEntry = this;
        this.lastEntry = this;
        this.o0000OO = new LinkedHashMultimap.ValueEntry[C5216Oooooo0.HISPj7KHQ7(i, 1.0d)];
    }

    public final boolean add(Object obj) {
        int eyd3OXAZgV = C5216Oooooo0.eyd3OXAZgV(obj);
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
        int length2 = valueEntryArr2.length;
        if (((double) i) > 1.0d * ((double) length2) && length2 < 1073741824) {
            int length3 = valueEntryArr2.length * 2;
            LinkedHashMultimap.ValueEntry<K, V>[] valueEntryArr3 = new LinkedHashMultimap.ValueEntry[length3];
            this.o0000OO = valueEntryArr3;
            int i2 = length3 - 1;
            for (o00000OO o00000oo = this.firstEntry; o00000oo != this; o00000oo = o00000oo.getSuccessorInValueSet()) {
                LinkedHashMultimap.ValueEntry<K, V> valueEntry4 = (LinkedHashMultimap.ValueEntry) o00000oo;
                int i3 = valueEntry4.smearedValueHash & i2;
                valueEntry4.nextInValueBucket = valueEntryArr3[i3];
                valueEntryArr3[i3] = valueEntry4;
            }
        }
        return true;
    }

    public final void clear() {
        Arrays.fill(this.o0000OO, (Object) null);
        this.size = 0;
        for (o00000OO o00000oo = this.firstEntry; o00000oo != this; o00000oo = o00000oo.getSuccessorInValueSet()) {
            LinkedHashMultimap.deleteFromMultimap((LinkedHashMultimap.ValueEntry) o00000oo);
        }
        LinkedHashMultimap.succeedsInValueSet(this, this);
        this.modCount++;
    }

    public final boolean contains(Object obj) {
        int eyd3OXAZgV = C5216Oooooo0.eyd3OXAZgV(obj);
        LinkedHashMultimap.ValueEntry<K, V>[] valueEntryArr = this.o0000OO;
        for (LinkedHashMultimap.ValueEntry<K, V> valueEntry = valueEntryArr[(valueEntryArr.length - 1) & eyd3OXAZgV]; valueEntry != null; valueEntry = valueEntry.nextInValueBucket) {
            if (valueEntry.matchesValue(obj, eyd3OXAZgV)) {
                return true;
            }
        }
        return false;
    }

    public final o00000OO getPredecessorInValueSet() {
        return this.lastEntry;
    }

    public final o00000OO getSuccessorInValueSet() {
        return this.firstEntry;
    }

    public final Iterator iterator() {
        return new C4921OoooOOO(this);
    }

    public final boolean remove(Object obj) {
        int eyd3OXAZgV = C5216Oooooo0.eyd3OXAZgV(obj);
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

    public final void setPredecessorInValueSet(o00000OO o00000oo) {
        this.lastEntry = o00000oo;
    }

    public final void setSuccessorInValueSet(o00000OO o00000oo) {
        this.firstEntry = o00000oo;
    }

    public final int size() {
        return this.size;
    }
}
