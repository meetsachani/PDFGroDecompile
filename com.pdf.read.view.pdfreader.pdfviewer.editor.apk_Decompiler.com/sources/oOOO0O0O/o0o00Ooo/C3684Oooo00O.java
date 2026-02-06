package oOOO0O0O.o0O00Ooo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: oOOO0O0O.o0O00Ooo.Oooo00O  reason: case insensitive filesystem */
public final class C3684Oooo00O {
    private final Map<Class<?>, Oooo000> cachedModelLoaders = new HashMap();

    public final void HISPj7KHQ7() {
        this.cachedModelLoaders.clear();
    }

    public final List Wja3o2vx62(Class cls) {
        Oooo000 oooo000 = this.cachedModelLoaders.get(cls);
        if (oooo000 == null) {
            return null;
        }
        return oooo000.HISPj7KHQ7;
    }

    public final void eyd3OXAZgV(Class cls, List list) {
        if (this.cachedModelLoaders.put(cls, new Oooo000(list)) != null) {
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }
}
