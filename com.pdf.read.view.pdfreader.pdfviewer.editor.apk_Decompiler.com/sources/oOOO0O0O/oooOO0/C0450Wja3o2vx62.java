package oOOO0O0O.OooOo0;

import android.supportv1.v4.util.SimpleArrayMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* renamed from: oOOO0O0O.OooOo0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C0450Wja3o2vx62 extends SimpleArrayMap implements Map {
    public C0437HISPj7KHQ7 o0000OO0;

    public C0450Wja3o2vx62() {
    }

    public final void HISPj7KHQ7(Collection collection) {
        C0442OooO0Oo.OooO0O0(this, collection);
    }

    public final Set entrySet() {
        if (this.o0000OO0 == null) {
            this.o0000OO0 = new C0437HISPj7KHQ7(this);
        }
        C0437HISPj7KHQ7 hISPj7KHQ7 = this.o0000OO0;
        if (hISPj7KHQ7.HISPj7KHQ7 == null) {
            hISPj7KHQ7.HISPj7KHQ7 = new C0439OooO00o(hISPj7KHQ7, 0);
        }
        return hISPj7KHQ7.HISPj7KHQ7;
    }

    public final Set keySet() {
        if (this.o0000OO0 == null) {
            this.o0000OO0 = new C0437HISPj7KHQ7(this);
        }
        C0437HISPj7KHQ7 hISPj7KHQ7 = this.o0000OO0;
        if (hISPj7KHQ7.Wja3o2vx62 == null) {
            hISPj7KHQ7.Wja3o2vx62 = new C0439OooO00o(hISPj7KHQ7, 1);
        }
        return hISPj7KHQ7.Wja3o2vx62;
    }

    public final void putAll(Map map) {
        ensureCapacity(map.size() + this.mSize);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    public final Collection values() {
        if (this.o0000OO0 == null) {
            this.o0000OO0 = new C0437HISPj7KHQ7(this);
        }
        C0437HISPj7KHQ7 hISPj7KHQ7 = this.o0000OO0;
        if (hISPj7KHQ7.eyd3OXAZgV == null) {
            hISPj7KHQ7.eyd3OXAZgV = new C0441OooO0OO(hISPj7KHQ7, 0);
        }
        return hISPj7KHQ7.eyd3OXAZgV;
    }

    public C0450Wja3o2vx62(SimpleArrayMap simpleArrayMap) {
        super(simpleArrayMap);
    }
}
