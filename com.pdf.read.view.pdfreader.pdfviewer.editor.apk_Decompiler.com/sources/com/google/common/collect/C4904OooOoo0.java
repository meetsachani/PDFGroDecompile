package com.google.common.collect;

import java.util.Map;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo.C5216Oooooo0;

/* renamed from: com.google.common.collect.OooOoo0  reason: case insensitive filesystem */
public final class C4904OooOoo0 extends C4905OooOooO {
    public final Object HISPj7KHQ7(int i) {
        return new C4900OooOoO(this.o0000OO0, i, 1);
    }

    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        HashBiMap hashBiMap = this.o0000OO0;
        int findEntryByValue = hashBiMap.findEntryByValue(key);
        return findEntryByValue != -1 && C4651Wja3o2vx62.OooOo00(hashBiMap.keys[findEntryByValue], value);
    }

    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        int eyd3OXAZgV = C5216Oooooo0.eyd3OXAZgV(key);
        HashBiMap hashBiMap = this.o0000OO0;
        int findEntryByValue = hashBiMap.findEntryByValue(key, eyd3OXAZgV);
        if (findEntryByValue == -1 || !C4651Wja3o2vx62.OooOo00(hashBiMap.keys[findEntryByValue], value)) {
            return false;
        }
        hashBiMap.removeEntryValueHashKnown(findEntryByValue, eyd3OXAZgV);
        return true;
    }
}
