package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.C6979OooOoo0;
import com.ping.comed.collect.ImmutableClassToInstanceMap;
import com.ping.comed.collect.ImmutableMap;
import java.util.Map;
import oOOO0O0O.oO00OOoO.C7319eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOo00Oo0.OoooOoO  reason: case insensitive filesystem */
public final class C9803OoooOoO {
    private final C6979OooOoo0 mapBuilder = ImmutableMap.builder();

    public final ImmutableClassToInstanceMap HISPj7KHQ7() {
        return new ImmutableClassToInstanceMap(this.mapBuilder.HISPj7KHQ7());
    }

    public final void Wja3o2vx62(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            Class cls = (Class) entry.getKey();
            this.mapBuilder.Wja3o2vx62(cls, C7319eyd3OXAZgV.eyd3OXAZgV(cls).cast(entry.getValue()));
        }
    }
}
