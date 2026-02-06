package oOOO0O0O.o0OO00O;

import java.util.Iterator;
import oOOO0O0O.o00oO0o.C3051OooooOO;
import oOOO0O0O.o0OOO0o.eyd3OXAZgV;
import oOOO0O0O.o0ooOOo.cWbN6pumKk;
import oOOO0O0O.oO0oO0.C8177OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Wja3o2vx62 extends C8177OooO0Oo implements cWbN6pumKk {
    /* access modifiers changed from: private */
    public static final Wja3o2vx62 EMPTY;
    private final Object firstElement;
    private final eyd3OXAZgV hashMap;
    private final Object lastElement;

    static {
        oOOO0O0O.oo0o0Oo.Wja3o2vx62 wja3o2vx62 = oOOO0O0O.oo0o0Oo.Wja3o2vx62.HISPj7KHQ7;
        eyd3OXAZgV DxDJysLV5r = eyd3OXAZgV.EMPTY;
        C8255OooO0o0.OooOO0O(DxDJysLV5r, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf>");
        EMPTY = new Wja3o2vx62(wja3o2vx62, wja3o2vx62, DxDJysLV5r);
    }

    public Wja3o2vx62(Object obj, Object obj2, eyd3OXAZgV eyd3oxazgv) {
        this.firstElement = obj;
        this.lastElement = obj2;
        this.hashMap = eyd3oxazgv;
    }

    public final Wja3o2vx62 BsUTWEAMAI(Object obj) {
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) this.hashMap.get(obj);
        if (hISPj7KHQ7 == null) {
            return this;
        }
        eyd3OXAZgV SJowARcXwM = this.hashMap.SJowARcXwM(obj);
        if (hISPj7KHQ7.Wja3o2vx62()) {
            Object obj2 = SJowARcXwM.get(hISPj7KHQ7.DxDJysLV5r());
            C8255OooO0o0.OooOO0(obj2);
            SJowARcXwM = SJowARcXwM.cWbN6pumKk(hISPj7KHQ7.DxDJysLV5r(), ((HISPj7KHQ7) obj2).BsUTWEAMAI(hISPj7KHQ7.eyd3OXAZgV()));
        }
        if (hISPj7KHQ7.HISPj7KHQ7()) {
            Object obj3 = SJowARcXwM.get(hISPj7KHQ7.eyd3OXAZgV());
            C8255OooO0o0.OooOO0(obj3);
            SJowARcXwM = SJowARcXwM.cWbN6pumKk(hISPj7KHQ7.eyd3OXAZgV(), ((HISPj7KHQ7) obj3).R7N8DF4OVS(hISPj7KHQ7.DxDJysLV5r()));
        }
        return new Wja3o2vx62(!hISPj7KHQ7.Wja3o2vx62() ? hISPj7KHQ7.eyd3OXAZgV() : this.firstElement, !hISPj7KHQ7.HISPj7KHQ7() ? hISPj7KHQ7.DxDJysLV5r() : this.lastElement, SJowARcXwM);
    }

    public final Wja3o2vx62 DxDJysLV5r(C3051OooooOO oooooOO) {
        if (this.hashMap.containsKey(oooooOO)) {
            return this;
        }
        boolean isEmpty = isEmpty();
        oOOO0O0O.oo0o0Oo.Wja3o2vx62 wja3o2vx62 = oOOO0O0O.oo0o0Oo.Wja3o2vx62.HISPj7KHQ7;
        if (isEmpty) {
            return new Wja3o2vx62(oooooOO, oooooOO, this.hashMap.cWbN6pumKk(oooooOO, new HISPj7KHQ7(wja3o2vx62, wja3o2vx62)));
        }
        Object obj = this.lastElement;
        Object obj2 = this.hashMap.get(obj);
        C8255OooO0o0.OooOO0(obj2);
        return new Wja3o2vx62(this.firstElement, oooooOO, this.hashMap.cWbN6pumKk(obj, ((HISPj7KHQ7) obj2).BsUTWEAMAI(oooooOO)).cWbN6pumKk(oooooOO, new HISPj7KHQ7(obj, wja3o2vx62)));
    }

    public final boolean contains(Object obj) {
        return this.hashMap.containsKey(obj);
    }

    public final int getSize() {
        return this.hashMap.HISPj7KHQ7();
    }

    public final Iterator iterator() {
        return new eyd3OXAZgV(this.firstElement, this.hashMap);
    }
}
