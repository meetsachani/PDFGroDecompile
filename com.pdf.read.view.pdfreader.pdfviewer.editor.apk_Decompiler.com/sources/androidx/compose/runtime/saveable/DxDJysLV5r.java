package androidx.compose.runtime.saveable;

import java.util.Map;
import oOOO0O0O.o000OOo.C1440DxDJysLV5r;
import oOOO0O0O.o000OOo.C1444eyd3OXAZgV;

public final class DxDJysLV5r {
    private final Object key;
    private final C1444eyd3OXAZgV registry;
    private boolean shouldSave = true;

    public DxDJysLV5r(BsUTWEAMAI bsUTWEAMAI, Object obj) {
        this.key = obj;
        SaveableStateHolderImpl$RegistryHolder$registry$1 saveableStateHolderImpl$RegistryHolder$registry$1 = new SaveableStateHolderImpl$RegistryHolder$registry$1(bsUTWEAMAI);
        int i = R7N8DF4OVS.HISPj7KHQ7;
        this.registry = new C1440DxDJysLV5r((Map) bsUTWEAMAI.savedStates.get(obj), saveableStateHolderImpl$RegistryHolder$registry$1);
    }

    public final C1444eyd3OXAZgV HISPj7KHQ7() {
        return this.registry;
    }

    public final void Wja3o2vx62(Map map) {
        if (this.shouldSave) {
            Map eyd3OXAZgV = this.registry.eyd3OXAZgV();
            if (eyd3OXAZgV.isEmpty()) {
                map.remove(this.key);
            } else {
                map.put(this.key, eyd3OXAZgV);
            }
        }
    }
}
