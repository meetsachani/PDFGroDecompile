package com.mbridge.msdk.dycreator.viewobserver;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class f extends a {
    public void a(Object obj) {
        e eVar;
        ConcurrentHashMap<Integer, Object> concurrentHashMap = this.f5516b;
        if (concurrentHashMap != null && concurrentHashMap.size() > 0) {
            for (Map.Entry next : this.f5516b.entrySet()) {
                if (next != null) {
                    try {
                        if (!(next.getValue() == null || (eVar = (e) next.getValue()) == null)) {
                            eVar.a(obj);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }
}
