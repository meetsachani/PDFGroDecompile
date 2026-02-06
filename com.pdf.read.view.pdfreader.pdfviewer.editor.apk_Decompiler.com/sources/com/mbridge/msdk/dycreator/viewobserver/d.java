package com.mbridge.msdk.dycreator.viewobserver;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class d extends a {
    public void a(Object obj) {
        i iVar;
        try {
            synchronized (this) {
                ConcurrentHashMap<Integer, Object> concurrentHashMap = this.f5516b;
                if (concurrentHashMap != null && concurrentHashMap.size() > 0) {
                    for (Map.Entry next : this.f5516b.entrySet()) {
                        if (!(next == null || !(next.getValue() instanceof i) || (iVar = (i) next.getValue()) == null)) {
                            iVar.a(obj);
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } catch (Throwable th) {
            throw th;
        }
    }
}
