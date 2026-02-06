package com.bykv.vk.openvk.preload.geckox.statistic;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

final class a {
    private static final Map<Long, a> a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, com.bykv.vk.openvk.preload.geckox.statistic.model.a> f4050b = new HashMap();

    public static a a(long j) {
        a aVar;
        Map<Long, a> map = a;
        synchronized (map) {
            try {
                aVar = map.get(Long.valueOf(j));
                if (aVar == null) {
                    aVar = new a();
                    map.put(Long.valueOf(j), aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    public final com.bykv.vk.openvk.preload.geckox.statistic.model.a a(String str) {
        com.bykv.vk.openvk.preload.geckox.statistic.model.a aVar;
        synchronized (this.f4050b) {
            try {
                aVar = this.f4050b.get(str);
                if (aVar == null) {
                    aVar = new com.bykv.vk.openvk.preload.geckox.statistic.model.a();
                    this.f4050b.put(str, aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    public final List<com.bykv.vk.openvk.preload.geckox.statistic.model.a> a() {
        ArrayList arrayList;
        synchronized (this.f4050b) {
            arrayList = new ArrayList(this.f4050b.values());
        }
        return arrayList;
    }
}
