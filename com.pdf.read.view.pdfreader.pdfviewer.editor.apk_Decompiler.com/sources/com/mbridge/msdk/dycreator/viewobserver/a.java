package com.mbridge.msdk.dycreator.viewobserver;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public abstract class a extends com.mbridge.msdk.dycreator.observable.a {
    private List<Object> a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    protected ConcurrentHashMap<Integer, Object> f5516b = new ConcurrentHashMap<>();

    public synchronized void a(Object obj, int i) {
        if (obj != null) {
            ConcurrentHashMap<Integer, Object> concurrentHashMap = this.f5516b;
            if (concurrentHashMap != null && !concurrentHashMap.containsValue(obj)) {
                this.f5516b.put(Integer.valueOf(i), obj);
            }
        }
    }

    public synchronized void a() {
        this.f5516b.clear();
    }
}
