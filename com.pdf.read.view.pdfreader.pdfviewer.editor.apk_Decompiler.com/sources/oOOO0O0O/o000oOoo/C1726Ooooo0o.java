package oOOO0O0O.o000oOoo;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: oOOO0O0O.o000oOoo.Ooooo0o  reason: case insensitive filesystem */
public final class C1726Ooooo0o {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final C1726Ooooo0o INSTANCE = new C1726Ooooo0o();
    private final ConcurrentMap<Class<?>, C1731Oooooo0> schemaCache = new ConcurrentHashMap();
    private final C1730Oooooo schemaFactory = new C1714Oooo0oo();

    public static C1726Ooooo0o HISPj7KHQ7() {
        return INSTANCE;
    }

    public final C1731Oooooo0 Wja3o2vx62(Class cls) {
        C1703OooOooo.HISPj7KHQ7(cls, "messageType");
        C1731Oooooo0 oooooo0 = this.schemaCache.get(cls);
        if (oooooo0 != null) {
            return oooooo0;
        }
        C1731Oooooo0 HISPj7KHQ72 = ((C1714Oooo0oo) this.schemaFactory).HISPj7KHQ7(cls);
        C1731Oooooo0 putIfAbsent = this.schemaCache.putIfAbsent(cls, HISPj7KHQ72);
        return putIfAbsent != null ? putIfAbsent : HISPj7KHQ72;
    }
}
