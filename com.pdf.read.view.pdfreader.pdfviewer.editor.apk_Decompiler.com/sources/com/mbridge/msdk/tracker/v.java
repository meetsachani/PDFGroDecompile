package com.mbridge.msdk.tracker;

import com.ironsource.dc;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.tracker.network.e;
import com.mbridge.msdk.tracker.network.q;
import com.mbridge.msdk.tracker.network.t;
import com.mbridge.msdk.tracker.network.v;
import com.mbridge.msdk.tracker.network.x;
import java.util.HashMap;
import java.util.Map;

public class v<T> extends t<T> {
    private e A;
    private Map<String, String> w;
    private t.a x;
    private v.b<T> y;
    private w z;

    public v(String str, int i) {
        super(i, str);
    }

    public v.b<T> C() {
        return this.y;
    }

    public boolean a() {
        return false;
    }

    public Map<String, String> f() {
        HashMap hashMap = new HashMap();
        hashMap.put(dc.K, "application/x-www-form-urlencoded");
        hashMap.put("Charset", C.UTF8_NAME);
        return hashMap;
    }

    public Map<String, String> i() {
        return this.w;
    }

    public t.a l() {
        return this.x;
    }

    public x o() {
        if (y.b((Object) this.A)) {
            this.A = new e(30000, 0);
        }
        return this.A;
    }

    public v(String str, int i, int i2) {
        super(i, str, i2);
    }

    public void a(w wVar) {
        this.z = wVar;
    }

    public void a(t.a aVar) {
        this.x = aVar;
    }

    public void a(Map<String, String> map) {
        this.w = map;
    }

    public void a(v.b<T> bVar) {
        this.y = bVar;
    }

    public com.mbridge.msdk.tracker.network.v<T> a(q qVar) {
        return this.z.a(qVar);
    }

    public void a(T t) {
        v.b<T> C = C();
        this.y = C;
        if (C != null) {
            C.a(t);
        }
    }
}
