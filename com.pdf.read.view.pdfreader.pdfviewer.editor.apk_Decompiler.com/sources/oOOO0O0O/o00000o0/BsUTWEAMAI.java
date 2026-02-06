package oOOO0O0O.o00000O0;

import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0000OOo.C1200OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class BsUTWEAMAI implements DxDJysLV5r {
    private final Wja3o2vx62 cacheDrawScope;
    private final Function1<Wja3o2vx62, cWbN6pumKk> onBuildDrawCache;

    public BsUTWEAMAI(Wja3o2vx62 wja3o2vx62, Function1 function1) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "cacheDrawScope");
        C8255OooO0o0.OooOOO0(function1, "onBuildDrawCache");
        this.cacheDrawScope = wja3o2vx62;
        this.onBuildDrawCache = function1;
    }

    public final void OooOOO(C1200OooO0oO oooO0oO) {
        cWbN6pumKk HISPj7KHQ7 = this.cacheDrawScope.HISPj7KHQ7();
        C8255OooO0o0.OooOO0(HISPj7KHQ7);
        HISPj7KHQ7.HISPj7KHQ7().invoke(oooO0oO);
    }

    public final void R7N8DF4OVS(HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "params");
        Wja3o2vx62 wja3o2vx62 = this.cacheDrawScope;
        wja3o2vx62.eyd3OXAZgV(hISPj7KHQ7);
        wja3o2vx62.DxDJysLV5r();
        this.onBuildDrawCache.invoke(wja3o2vx62);
        if (wja3o2vx62.HISPj7KHQ7() == null) {
            throw new IllegalStateException("DrawResult not defined, did you forget to call onDraw?".toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BsUTWEAMAI)) {
            return false;
        }
        BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) obj;
        return C8255OooO0o0.OooO0o(this.cacheDrawScope, bsUTWEAMAI.cacheDrawScope) && C8255OooO0o0.OooO0o(this.onBuildDrawCache, bsUTWEAMAI.onBuildDrawCache);
    }

    public final int hashCode() {
        return this.onBuildDrawCache.hashCode() + (this.cacheDrawScope.hashCode() * 31);
    }

    public final String toString() {
        return "DrawContentCacheModifier(cacheDrawScope=" + this.cacheDrawScope + ", onBuildDrawCache=" + this.onBuildDrawCache + ')';
    }
}
