package com.mbridge.msdk.mbnative.cache;

import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public abstract class b<K, V> {
    public long a() {
        g DxDJysLV5r = C5436HISPj7KHQ7.DxDJysLV5r(h.b());
        if (DxDJysLV5r == null) {
            DxDJysLV5r = h.b().a();
        }
        return DxDJysLV5r.Z() * 1000;
    }

    public abstract V a(K k, int i);

    public abstract void a(K k, V v);

    public abstract void a(K k, V v, String str);

    public abstract void a(String str, Campaign campaign, String str2);

    public V b(K k, int i) {
        return null;
    }

    public long b() {
        g DxDJysLV5r = C5436HISPj7KHQ7.DxDJysLV5r(h.b());
        if (DxDJysLV5r == null) {
            DxDJysLV5r = h.b().a();
        }
        return DxDJysLV5r.a0() * 1000;
    }
}
