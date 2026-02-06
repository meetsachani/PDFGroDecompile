package com.google.common.collect;

import java.util.Map;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo.C5216Oooooo0;

/* renamed from: com.google.common.collect.OooOoOO  reason: case insensitive filesystem */
public final class C4902OooOoOO extends C4905OooOooO {
    public final /* synthetic */ int o0000OO;
    public final /* synthetic */ HashBiMap o0000OOO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4902OooOoOO(HashBiMap hashBiMap, int i) {
        super(hashBiMap);
        this.o0000OO = i;
        this.o0000OOO = hashBiMap;
    }

    public final Object HISPj7KHQ7(int i) {
        switch (this.o0000OO) {
            case 0:
                return new C4900OooOoO(this.o0000OOO, i, 0);
            case 1:
                return this.o0000OOO.keys[i];
            default:
                return this.o0000OOO.values[i];
        }
    }

    public final boolean contains(Object obj) {
        switch (this.o0000OO) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                HashBiMap hashBiMap = this.o0000OOO;
                int findEntryByKey = hashBiMap.findEntryByKey(key);
                return findEntryByKey != -1 && C4651Wja3o2vx62.OooOo00(value, hashBiMap.values[findEntryByKey]);
            case 1:
                return this.o0000OOO.containsKey(obj);
            default:
                return this.o0000OOO.containsValue(obj);
        }
    }

    public final boolean remove(Object obj) {
        switch (this.o0000OO) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    int eyd3OXAZgV = C5216Oooooo0.eyd3OXAZgV(key);
                    HashBiMap hashBiMap = this.o0000OOO;
                    int findEntryByKey = hashBiMap.findEntryByKey(key, eyd3OXAZgV);
                    if (findEntryByKey != -1 && C4651Wja3o2vx62.OooOo00(value, hashBiMap.values[findEntryByKey])) {
                        hashBiMap.removeEntryKeyHashKnown(findEntryByKey, eyd3OXAZgV);
                        return true;
                    }
                }
                return false;
            case 1:
                int eyd3OXAZgV2 = C5216Oooooo0.eyd3OXAZgV(obj);
                HashBiMap hashBiMap2 = this.o0000OOO;
                int findEntryByKey2 = hashBiMap2.findEntryByKey(obj, eyd3OXAZgV2);
                if (findEntryByKey2 == -1) {
                    return false;
                }
                hashBiMap2.removeEntryKeyHashKnown(findEntryByKey2, eyd3OXAZgV2);
                return true;
            default:
                int eyd3OXAZgV3 = C5216Oooooo0.eyd3OXAZgV(obj);
                HashBiMap hashBiMap3 = this.o0000OOO;
                int findEntryByValue = hashBiMap3.findEntryByValue(obj, eyd3OXAZgV3);
                if (findEntryByValue == -1) {
                    return false;
                }
                hashBiMap3.removeEntryValueHashKnown(findEntryByValue, eyd3OXAZgV3);
                return true;
        }
    }
}
