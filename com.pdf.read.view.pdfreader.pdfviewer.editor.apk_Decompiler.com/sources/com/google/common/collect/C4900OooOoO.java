package com.google.common.collect;

import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo.C5170DxDJysLV5r;

/* renamed from: com.google.common.collect.OooOoO  reason: case insensitive filesystem */
public final class C4900OooOoO extends C5170DxDJysLV5r {
    public final HashBiMap o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final Object o0000OOO;
    public int o0000OOo;

    public C4900OooOoO(HashBiMap hashBiMap, int i, int i2) {
        this.o0000OO0 = i2;
        switch (i2) {
            case 1:
                this.o0000OO = hashBiMap;
                this.o0000OOO = hashBiMap.values[i];
                this.o0000OOo = i;
                return;
            default:
                this.o0000OO = hashBiMap;
                this.o0000OOO = hashBiMap.keys[i];
                this.o0000OOo = i;
                return;
        }
    }

    public void HISPj7KHQ7() {
        int i = this.o0000OOo;
        Object obj = this.o0000OOO;
        HashBiMap hashBiMap = this.o0000OO;
        if (i == -1 || i > hashBiMap.size || !C4651Wja3o2vx62.OooOo00(hashBiMap.keys[i], obj)) {
            this.o0000OOo = hashBiMap.findEntryByKey(obj);
        }
    }

    public void Wja3o2vx62() {
        int i = this.o0000OOo;
        Object obj = this.o0000OOO;
        HashBiMap hashBiMap = this.o0000OO;
        if (i == -1 || i > hashBiMap.size || !C4651Wja3o2vx62.OooOo00(obj, hashBiMap.values[i])) {
            this.o0000OOo = hashBiMap.findEntryByValue(obj);
        }
    }

    public final Object getKey() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OOO;
            default:
                return this.o0000OOO;
        }
    }

    public final Object getValue() {
        switch (this.o0000OO0) {
            case 0:
                HISPj7KHQ7();
                int i = this.o0000OOo;
                if (i == -1) {
                    return null;
                }
                return this.o0000OO.values[i];
            default:
                Wja3o2vx62();
                int i2 = this.o0000OOo;
                if (i2 == -1) {
                    return null;
                }
                return this.o0000OO.keys[i2];
        }
    }

    public final Object setValue(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                HISPj7KHQ7();
                int i = this.o0000OOo;
                HashBiMap hashBiMap = this.o0000OO;
                if (i == -1) {
                    hashBiMap.put(this.o0000OOO, obj);
                    return null;
                }
                V v = hashBiMap.values[i];
                if (C4651Wja3o2vx62.OooOo00(v, obj)) {
                    return obj;
                }
                hashBiMap.replaceValueInEntry(this.o0000OOo, obj, false);
                return v;
            default:
                Wja3o2vx62();
                int i2 = this.o0000OOo;
                HashBiMap hashBiMap2 = this.o0000OO;
                if (i2 == -1) {
                    hashBiMap2.putInverse(this.o0000OOO, obj, false);
                    return null;
                }
                K k = hashBiMap2.keys[i2];
                if (C4651Wja3o2vx62.OooOo00(k, obj)) {
                    return obj;
                }
                hashBiMap2.replaceKeyInEntry(this.o0000OOo, obj, false);
                return k;
        }
    }
}
