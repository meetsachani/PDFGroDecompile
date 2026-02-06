package oOOO0O0O.oO00ooOo;

import java.util.IdentityHashMap;
import java.util.Map;

/* renamed from: oOOO0O0O.oO00ooOo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7551HISPj7KHQ7 {
    private C7616eyd3OXAZgV base;
    private IdentityHashMap<C7614Wja3o2vx62, Object> newdata;

    public C7551HISPj7KHQ7(C7616eyd3OXAZgV eyd3oxazgv) {
        this.base = eyd3oxazgv;
    }

    public final C7616eyd3OXAZgV HISPj7KHQ7() {
        if (this.newdata != null) {
            for (Map.Entry entry : this.base.data.entrySet()) {
                if (!this.newdata.containsKey(entry.getKey())) {
                    this.newdata.put((C7614Wja3o2vx62) entry.getKey(), entry.getValue());
                }
            }
            this.base = new C7616eyd3OXAZgV(this.newdata);
            this.newdata = null;
        }
        return this.base;
    }

    public final void Wja3o2vx62(C7614Wja3o2vx62 wja3o2vx62) {
        if (this.base.data.containsKey(wja3o2vx62)) {
            IdentityHashMap identityHashMap = new IdentityHashMap(this.base.data);
            identityHashMap.remove(wja3o2vx62);
            this.base = new C7616eyd3OXAZgV(identityHashMap);
        }
        IdentityHashMap<C7614Wja3o2vx62, Object> identityHashMap2 = this.newdata;
        if (identityHashMap2 != null) {
            identityHashMap2.remove(wja3o2vx62);
        }
    }

    public final void eyd3OXAZgV(C7614Wja3o2vx62 wja3o2vx62, Object obj) {
        if (this.newdata == null) {
            this.newdata = new IdentityHashMap<>(1);
        }
        this.newdata.put(wja3o2vx62, obj);
    }
}
