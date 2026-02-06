package oOOO0O0O.o00oOo00;

import coil.memory.MemoryCache$Key;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;

/* renamed from: oOOO0O0O.o00oOo00.cWbN6pumKk  reason: case insensitive filesystem */
public final class C3129cWbN6pumKk implements C3121BsUTWEAMAI {
    private final C3124OooO0Oo strongMemoryCache;
    private final C3125OooO0o0 weakMemoryCache;

    public C3129cWbN6pumKk(C3124OooO0Oo oooO0Oo, C3125OooO0o0 oooO0o0) {
        this.strongMemoryCache = oooO0Oo;
        this.weakMemoryCache = oooO0o0;
    }

    public final C3122DxDJysLV5r HISPj7KHQ7(MemoryCache$Key memoryCache$Key) {
        C3122DxDJysLV5r cWbN6pumKk = this.strongMemoryCache.cWbN6pumKk(memoryCache$Key);
        return cWbN6pumKk == null ? this.weakMemoryCache.cWbN6pumKk(memoryCache$Key) : cWbN6pumKk;
    }

    public final void Wja3o2vx62(MemoryCache$Key memoryCache$Key, C3122DxDJysLV5r dxDJysLV5r) {
        this.strongMemoryCache.SJowARcXwM(MemoryCache$Key.HISPj7KHQ7(memoryCache$Key, C4651Wja3o2vx62.Ooooo00(memoryCache$Key.eyd3OXAZgV())), dxDJysLV5r.HISPj7KHQ7(), C4651Wja3o2vx62.Ooooo00(dxDJysLV5r.Wja3o2vx62()));
    }

    public final void eyd3OXAZgV(int i) {
        this.strongMemoryCache.eyd3OXAZgV(i);
        this.weakMemoryCache.eyd3OXAZgV(i);
    }
}
