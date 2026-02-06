package oOOO0O0O.oOo0000O;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

public abstract class o0OOO0o {
    private final Set<Object> inUseObjects = Collections.newSetFromMap(new IdentityHashMap());

    public final void BsUTWEAMAI(Object obj, boolean z) {
        int size = this.inUseObjects.size();
        if (z) {
            this.inUseObjects.add(obj);
            if (size == 0) {
                Wja3o2vx62();
            }
        } else if (this.inUseObjects.remove(obj) && size == 1) {
            eyd3OXAZgV();
        }
    }

    public final boolean DxDJysLV5r() {
        return !this.inUseObjects.isEmpty();
    }

    public final boolean HISPj7KHQ7(Object... objArr) {
        for (Object contains : objArr) {
            if (this.inUseObjects.contains(contains)) {
                return true;
            }
        }
        return false;
    }

    public abstract void Wja3o2vx62();

    public abstract void eyd3OXAZgV();
}
