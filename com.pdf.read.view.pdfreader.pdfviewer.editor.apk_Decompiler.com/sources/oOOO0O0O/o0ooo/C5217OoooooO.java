package oOOO0O0O.o0Ooo;

import com.google.common.collect.ImmutableClassToInstanceMap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Oooo000;
import java.util.Map;
import oOOO0O0O.o0OoooOO.C5483OyIbF7L6XB;

/* renamed from: oOOO0O0O.o0Ooo.OoooooO  reason: case insensitive filesystem */
public final class C5217OoooooO {
    private final Oooo000 mapBuilder = ImmutableMap.builder();

    public final ImmutableClassToInstanceMap HISPj7KHQ7() {
        ImmutableMap eyd3OXAZgV = this.mapBuilder.eyd3OXAZgV();
        return eyd3OXAZgV.isEmpty() ? ImmutableClassToInstanceMap.of() : new ImmutableClassToInstanceMap(eyd3OXAZgV);
    }

    public final void Wja3o2vx62(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            Class cls = (Class) entry.getKey();
            this.mapBuilder.R7N8DF4OVS(cls, C5483OyIbF7L6XB.eyd3OXAZgV(cls).cast(entry.getValue()));
        }
    }
}
