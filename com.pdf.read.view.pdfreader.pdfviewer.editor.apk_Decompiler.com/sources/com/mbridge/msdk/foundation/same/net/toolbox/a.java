package com.mbridge.msdk.foundation.same.net.toolbox;

import com.mbridge.msdk.tracker.network.g;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class a {
    public final byte[] a;

    /* renamed from: b  reason: collision with root package name */
    public final List<g> f5582b;
    public final Map<String, String> c;
    public final int d;

    public a(int i, byte[] bArr, List<g> list) {
        this(i, bArr, a(list), list);
    }

    private static Map<String, String> a(List<g> list) {
        if (list == null) {
            return null;
        }
        if (list.isEmpty()) {
            return Collections.emptyMap();
        }
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (g next : list) {
            treeMap.put(next.a(), next.b());
        }
        return treeMap;
    }

    private a(int i, byte[] bArr, Map<String, String> map, List<g> list) {
        this.d = i;
        this.a = bArr;
        this.c = map;
        if (list == null) {
            this.f5582b = null;
        } else {
            this.f5582b = Collections.unmodifiableList(list);
        }
    }
}
