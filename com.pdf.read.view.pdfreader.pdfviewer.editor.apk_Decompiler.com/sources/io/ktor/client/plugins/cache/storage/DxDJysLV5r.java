package io.ktor.client.plugins.cache.storage;

import io.ktor.http.SJowARcXwM;
import io.ktor.util.collections.HISPj7KHQ7;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.EmptySet;
import oOOO0O0O.oO0O00oO.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class DxDJysLV5r extends Wja3o2vx62 {
    @NotNull
    private final HISPj7KHQ7 store = new HISPj7KHQ7();

    public final eyd3OXAZgV HISPj7KHQ7(SJowARcXwM sJowARcXwM, Map map) {
        Object obj;
        C8255OooO0o0.OooOOO0(sJowARcXwM, "url");
        Iterator it2 = ((Set) this.store.HISPj7KHQ7(UnlimitedCacheStorage$find$data$1.INSTANCE, sJowARcXwM)).iterator();
        loop0:
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) obj;
            if (!map.isEmpty()) {
                Iterator it3 = map.entrySet().iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break loop0;
                    }
                    Map.Entry entry = (Map.Entry) it3.next();
                    if (!C8255OooO0o0.OooO0o(eyd3oxazgv.BsUTWEAMAI().get((String) entry.getKey()), (String) entry.getValue())) {
                    }
                }
            } else {
                break;
            }
        }
        return (eyd3OXAZgV) obj;
    }

    public final Set Wja3o2vx62(SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "url");
        Set set = (Set) this.store.get(sJowARcXwM);
        return set == null ? EmptySet.INSTANCE : set;
    }

    public final void eyd3OXAZgV(SJowARcXwM sJowARcXwM, eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "url");
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "value");
        Set set = (Set) this.store.HISPj7KHQ7(UnlimitedCacheStorage$store$data$1.INSTANCE, sJowARcXwM);
        if (!set.add(eyd3oxazgv)) {
            set.remove(eyd3oxazgv);
            set.add(eyd3oxazgv);
        }
    }
}
