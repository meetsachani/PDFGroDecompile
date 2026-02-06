package oOOO0O0O.oO00ooOo;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: oOOO0O0O.oO00ooOo.OooOOOo  reason: case insensitive filesystem */
public final class C7567OooOOOo {
    private static final C7567OooOOOo DEFAULT_INSTANCE = new C7567OooOOOo(new C7563OooOO0o(1), C7563OooOO0o.Wja3o2vx62);
    private final ConcurrentMap<String, C7566OooOOOO> compressors = new ConcurrentHashMap();

    public C7567OooOOOo(C7566OooOOOO... oooOOOOArr) {
        for (C7566OooOOOO oooOOOO : oooOOOOArr) {
            this.compressors.put(oooOOOO.HISPj7KHQ7(), oooOOOO);
        }
    }

    public static C7567OooOOOo HISPj7KHQ7() {
        return DEFAULT_INSTANCE;
    }

    public final C7566OooOOOO Wja3o2vx62(String str) {
        return this.compressors.get(str);
    }
}
