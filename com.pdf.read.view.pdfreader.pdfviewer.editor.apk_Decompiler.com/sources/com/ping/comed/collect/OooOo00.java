package com.ping.comed.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.ping.comed.collect.HashBiMap;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00Oo0.BsUTWEAMAI;

public final class OooOo00 extends BsUTWEAMAI {
    public HashBiMap.BiEntry o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ C6976OooOoO0 o0000OOO;

    public /* synthetic */ OooOo00(C6976OooOoO0 oooOoO0, HashBiMap.BiEntry biEntry, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = oooOoO0;
        this.o0000OO = biEntry;
    }

    public final Object getKey() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO.key;
            default:
                return this.o0000OO.value;
        }
    }

    public final Object getValue() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO.value;
            default:
                return this.o0000OO.key;
        }
    }

    public final Object setValue(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                V v = this.o0000OO.value;
                int access$300 = HashBiMap.hash(obj);
                if (access$300 == this.o0000OO.valueHash && C9591OooOO0o.OooO0oo(obj, v)) {
                    return obj;
                }
                C6972OooOo0 oooOo0 = (C6972OooOo0) this.o0000OOO;
                C6887OooO0oo.OooOO0O(((HashBiMap) oooOo0.o0000Oo.o0000OOo).seekByValue(obj, access$300) == null, "value already present: %s", obj);
                ((HashBiMap) oooOo0.o0000Oo.o0000OOo).delete(this.o0000OO);
                HashBiMap.BiEntry biEntry = this.o0000OO;
                HashBiMap.BiEntry biEntry2 = new HashBiMap.BiEntry(biEntry.key, biEntry.keyHash, obj, access$300);
                ((HashBiMap) oooOo0.o0000Oo.o0000OOo).insert(biEntry2);
                oooOo0.o0000OO0 = ((HashBiMap) oooOo0.o0000Oo.o0000OOo).modCount;
                if (oooOo0.o0000Oo0 == this.o0000OO) {
                    oooOo0.o0000Oo0 = biEntry2;
                }
                this.o0000OO = biEntry2;
                return v;
            default:
                HashBiMap.BiEntry biEntry3 = this.o0000OO;
                K k = biEntry3.key;
                int access$3002 = HashBiMap.hash(obj);
                if (access$3002 == biEntry3.keyHash && C9591OooOO0o.OooO0oo(obj, k)) {
                    return obj;
                }
                C6973OooOo0O oooOo0O = (C6973OooOo0O) this.o0000OOO;
                C6887OooO0oo.OooOO0O(HashBiMap.this.seekByKey(obj, access$3002) == null, "value already present: %s", obj);
                HashBiMap.this.delete(biEntry3);
                HashBiMap.this.insert(new HashBiMap.BiEntry(obj, access$3002, biEntry3.value, biEntry3.valueHash));
                oooOo0O.o0000OO0 = HashBiMap.this.modCount;
                return k;
        }
    }
}
