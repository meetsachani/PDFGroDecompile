package oOOO0O0O.o0000OoO;

import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000OoO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C1276eyd3OXAZgV {
    private final HashMap<C1275Wja3o2vx62, WeakReference<C1274HISPj7KHQ7>> map = new HashMap<>();

    public final void DxDJysLV5r(C1275Wja3o2vx62 wja3o2vx62, C1274HISPj7KHQ7 hISPj7KHQ7) {
        this.map.put(wja3o2vx62, new WeakReference(hISPj7KHQ7));
    }

    public final void HISPj7KHQ7() {
        this.map.clear();
    }

    public final C1274HISPj7KHQ7 Wja3o2vx62(C1275Wja3o2vx62 wja3o2vx62) {
        WeakReference weakReference = this.map.get(wja3o2vx62);
        if (weakReference != null) {
            return (C1274HISPj7KHQ7) weakReference.get();
        }
        return null;
    }

    public final void eyd3OXAZgV(int i) {
        Iterator<Map.Entry<C1275Wja3o2vx62, WeakReference<C1274HISPj7KHQ7>>> it2 = this.map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry<C1275Wja3o2vx62, WeakReference<C1274HISPj7KHQ7>> next = it2.next();
            C8255OooO0o0.OooOO0o(next, "it.next()");
            C1274HISPj7KHQ7 hISPj7KHQ7 = (C1274HISPj7KHQ7) ((WeakReference) next.getValue()).get();
            if (hISPj7KHQ7 == null || Configuration.needNewResources(i, hISPj7KHQ7.HISPj7KHQ7())) {
                it2.remove();
            }
        }
    }
}
