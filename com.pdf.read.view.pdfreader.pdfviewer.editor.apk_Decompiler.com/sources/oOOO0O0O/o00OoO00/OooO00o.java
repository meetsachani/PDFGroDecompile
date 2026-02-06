package oOOO0O0O.o00oOo00;

import android.graphics.Bitmap;
import coil.memory.MemoryCache$Key;
import java.util.Map;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;

public final class OooO00o implements C3124OooO0Oo {
    private final OyIbF7L6XB cache;
    /* access modifiers changed from: private */
    public final C3125OooO0o0 weakMemoryCache;

    public OooO00o(int i, C3125OooO0o0 oooO0o0) {
        this.weakMemoryCache = oooO0o0;
        this.cache = new OyIbF7L6XB(i, this);
    }

    public final void SJowARcXwM(MemoryCache$Key memoryCache$Key, Bitmap bitmap, Map map) {
        int OooOoOO = C3595DxDJysLV5r.OooOoOO(bitmap);
        if (OooOoOO <= this.cache.maxSize()) {
            this.cache.put(memoryCache$Key, new C3127SJowARcXwM(bitmap, map, OooOoOO));
            return;
        }
        this.cache.remove(memoryCache$Key);
        this.weakMemoryCache.OooOOO0(memoryCache$Key, bitmap, map, OooOoOO);
    }

    public final C3122DxDJysLV5r cWbN6pumKk(MemoryCache$Key memoryCache$Key) {
        C3127SJowARcXwM sJowARcXwM = (C3127SJowARcXwM) this.cache.get(memoryCache$Key);
        if (sJowARcXwM != null) {
            return new C3122DxDJysLV5r(sJowARcXwM.HISPj7KHQ7(), sJowARcXwM.Wja3o2vx62());
        }
        return null;
    }

    public final void eyd3OXAZgV(int i) {
        if (i >= 40) {
            this.cache.evictAll();
        } else if (10 <= i && i < 20) {
            OyIbF7L6XB oyIbF7L6XB = this.cache;
            oyIbF7L6XB.trimToSize(oyIbF7L6XB.size() / 2);
        }
    }
}
