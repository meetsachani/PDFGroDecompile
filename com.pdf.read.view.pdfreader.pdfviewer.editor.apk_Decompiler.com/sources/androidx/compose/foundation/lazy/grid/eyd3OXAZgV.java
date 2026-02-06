package androidx.compose.foundation.lazy.grid;

import androidx.compose.runtime.DxDJysLV5r;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.OoooooO.C1051OooO0o;
import oOOO0O0O.OoooooO.C1060eyd3OXAZgV;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;

public final class eyd3OXAZgV {
    private final boolean hasCustomSpans;
    private final C1060eyd3OXAZgV intervals;
    private final Map<Object, Integer> keyToIndexMap;
    private final cWbN6pumKk spanLayoutProvider = new cWbN6pumKk(this);

    public eyd3OXAZgV(C1051OooO0o oooO0o, boolean z, C8302SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(oooO0o, "intervals");
        C8255OooO0o0.OooOOO0(sJowARcXwM, "nearestItemsRange");
        this.intervals = oooO0o;
        this.hasCustomSpans = z;
        int HISPj7KHQ7 = sJowARcXwM.HISPj7KHQ7();
        if (HISPj7KHQ7 >= 0) {
            int min = Math.min(sJowARcXwM.DxDJysLV5r(), oooO0o.DxDJysLV5r() - 1);
            if (min < HISPj7KHQ7) {
                this.keyToIndexMap = HISPj7KHQ7.BsUTWEAMAI();
            } else {
                oooO0o.Wja3o2vx62(HISPj7KHQ7, min, new LazyGridItemProviderImplKt$generateKeyToIndexMap$1$1(HISPj7KHQ7, min, new HashMap()));
                throw null;
            }
        } else {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    public final void BsUTWEAMAI(int i) {
        ((C1051OooO0o) this.intervals).eyd3OXAZgV(i);
        throw null;
    }

    public final int DxDJysLV5r() {
        return ((C1051OooO0o) this.intervals).DxDJysLV5r();
    }

    public final void HISPj7KHQ7(C3061cWbN6pumKk cwbn6pumkk, int i) {
        ((DxDJysLV5r) cwbn6pumkk).o0ooOOo(-405085610);
        ((C1051OooO0o) this.intervals).eyd3OXAZgV(i);
        throw null;
    }

    public final Map R7N8DF4OVS() {
        return this.keyToIndexMap;
    }

    public final cWbN6pumKk SJowARcXwM() {
        return this.spanLayoutProvider;
    }

    public final void Wja3o2vx62(int i) {
        ((C1051OooO0o) this.intervals).eyd3OXAZgV(i);
        throw null;
    }

    public final void cWbN6pumKk(int i) {
        ((C1051OooO0o) this.intervals).eyd3OXAZgV(i);
        throw null;
    }

    public final boolean eyd3OXAZgV() {
        return this.hasCustomSpans;
    }
}
