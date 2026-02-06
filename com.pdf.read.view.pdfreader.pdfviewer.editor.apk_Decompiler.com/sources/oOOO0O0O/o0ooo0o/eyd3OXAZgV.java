package oOOO0O0O.o0OOO0o;

import oOOO0O0O.o0OO00O.HISPj7KHQ7;
import oOOO0O0O.o0ooOOo.R7N8DF4OVS;
import oOOO0O0O.oO0oO0.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public class eyd3OXAZgV extends SJowARcXwM implements R7N8DF4OVS {
    /* access modifiers changed from: private */
    public static final eyd3OXAZgV EMPTY = new eyd3OXAZgV(C3458OooO0oo.EMPTY, 0);
    private final C3458OooO0oo node;
    private final int size;

    public eyd3OXAZgV(C3458OooO0oo oooO0oo, int i) {
        this.node = oooO0oo;
        this.size = i;
    }

    /* renamed from: BsUTWEAMAI */
    public BsUTWEAMAI eyd3OXAZgV() {
        return new BsUTWEAMAI(this);
    }

    public final int HISPj7KHQ7() {
        return this.size;
    }

    public final C3458OooO0oo R7N8DF4OVS() {
        return this.node;
    }

    public final eyd3OXAZgV SJowARcXwM(Object obj) {
        C3458OooO0oo OooOOOo = this.node.OooOOOo(obj != null ? obj.hashCode() : 0, 0, obj);
        if (this.node == OooOOOo) {
            return this;
        }
        if (OooOOOo != null) {
            return new eyd3OXAZgV(OooOOOo, this.size - 1);
        }
        eyd3OXAZgV DxDJysLV5r = EMPTY;
        C8255OooO0o0.OooOO0O(DxDJysLV5r, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf>");
        return DxDJysLV5r;
    }

    public final eyd3OXAZgV cWbN6pumKk(Object obj, HISPj7KHQ7 hISPj7KHQ7) {
        C3457OooO0oO OooOOOO = this.node.OooOOOO(obj != null ? obj.hashCode() : 0, obj, hISPj7KHQ7, 0);
        if (OooOOOO == null) {
            return this;
        }
        return new eyd3OXAZgV(OooOOOO.HISPj7KHQ7(), OooOOOO.Wja3o2vx62() + this.size);
    }

    public boolean containsKey(Object obj) {
        return this.node.BsUTWEAMAI(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    public Object get(Object obj) {
        return this.node.OyIbF7L6XB(obj != null ? obj.hashCode() : 0, 0, obj);
    }
}
