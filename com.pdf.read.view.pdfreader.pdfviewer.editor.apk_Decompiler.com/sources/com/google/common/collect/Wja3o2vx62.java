package com.google.common.collect;

import java.util.Map;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo.C5206OoooOOo;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public final class Wja3o2vx62 extends C5206OoooOOo {
    private final Map.Entry<Object, Object> delegate;
    public final /* synthetic */ AbstractBiMap o0000OO0;

    public Wja3o2vx62(AbstractBiMap abstractBiMap, Map.Entry entry) {
        this.o0000OO0 = abstractBiMap;
        this.delegate = entry;
    }

    public final Map.Entry HISPj7KHQ7() {
        return this.delegate;
    }

    public final Object delegate() {
        return this.delegate;
    }

    public final Object setValue(Object obj) {
        AbstractBiMap abstractBiMap = this.o0000OO0;
        abstractBiMap.checkValue(obj);
        C5505OooOOO0.OoooOoO(abstractBiMap.entrySet().contains(this), "entry no longer in map");
        if (C4651Wja3o2vx62.OooOo00(obj, getValue())) {
            return obj;
        }
        C5505OooOOO0.Oooo0o0(obj, "value already present: %s", !abstractBiMap.containsValue(obj));
        Object value = this.delegate.setValue(obj);
        C5505OooOOO0.OoooOoO(C4651Wja3o2vx62.OooOo00(obj, abstractBiMap.get(getKey())), "entry no longer in map");
        abstractBiMap.updateInverseMap(getKey(), true, value, obj);
        return value;
    }
}
