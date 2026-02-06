package oOOO0O0O.o0OOO0o;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.oO0oO0.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oo0o0Oo.HISPj7KHQ7;
import oOOO0O0O.oo0o0Oo.eyd3OXAZgV;

public class BsUTWEAMAI extends OooO0O0 implements oOOO0O0O.o0ooOOo.BsUTWEAMAI {
    private eyd3OXAZgV map;
    private int modCount;
    private C3458OooO0oo node;
    private Object operationResult;
    private eyd3OXAZgV ownership = new Object();
    private int size;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.oo0o0Oo.eyd3OXAZgV] */
    public BsUTWEAMAI(eyd3OXAZgV eyd3oxazgv) {
        this.map = eyd3oxazgv;
        this.node = eyd3oxazgv.R7N8DF4OVS();
        this.size = this.map.HISPj7KHQ7();
    }

    public final int BsUTWEAMAI() {
        return this.size;
    }

    public final Set DxDJysLV5r() {
        return new OyIbF7L6XB(this);
    }

    public final Set HISPj7KHQ7() {
        return new cWbN6pumKk(this);
    }

    public final C3458OooO0oo OooO00o() {
        return this.node;
    }

    public final eyd3OXAZgV OooO0O0() {
        return this.ownership;
    }

    public final void OooO0OO(int i) {
        this.modCount = i;
    }

    public final void OooO0Oo(Object obj) {
        this.operationResult = obj;
    }

    public final void OooO0o(int i) {
        this.size = i;
        this.modCount++;
    }

    public final void OooO0o0(eyd3OXAZgV eyd3oxazgv) {
        this.ownership = eyd3oxazgv;
    }

    public final Collection R7N8DF4OVS() {
        return new OooO0O0(this);
    }

    public final int SJowARcXwM() {
        return this.modCount;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, oOOO0O0O.oo0o0Oo.eyd3OXAZgV] */
    /* renamed from: cWbN6pumKk */
    public eyd3OXAZgV build() {
        eyd3OXAZgV eyd3oxazgv;
        if (this.node == this.map.R7N8DF4OVS()) {
            eyd3oxazgv = this.map;
        } else {
            this.ownership = new Object();
            eyd3oxazgv = new eyd3OXAZgV(this.node, BsUTWEAMAI());
        }
        this.map = eyd3oxazgv;
        return eyd3oxazgv;
    }

    public final void clear() {
        C3458OooO0oo HISPj7KHQ7 = C3458OooO0oo.EMPTY;
        C8255OooO0o0.OooOO0O(HISPj7KHQ7, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.node = HISPj7KHQ7;
        OooO0o(0);
    }

    public boolean containsKey(Object obj) {
        return this.node.BsUTWEAMAI(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    public Object get(Object obj) {
        return this.node.OyIbF7L6XB(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    public final Object put(Object obj, Object obj2) {
        this.operationResult = null;
        this.node = this.node.OooO0o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.operationResult;
    }

    public final void putAll(Map map2) {
        eyd3OXAZgV eyd3oxazgv = null;
        eyd3OXAZgV eyd3oxazgv2 = map2 instanceof eyd3OXAZgV ? (eyd3OXAZgV) map2 : null;
        if (eyd3oxazgv2 == null) {
            BsUTWEAMAI bsUTWEAMAI = map2 instanceof BsUTWEAMAI ? (BsUTWEAMAI) map2 : null;
            if (bsUTWEAMAI != null) {
                eyd3oxazgv = bsUTWEAMAI.build();
            }
        } else {
            eyd3oxazgv = eyd3oxazgv2;
        }
        if (eyd3oxazgv != null) {
            HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7();
            int i = this.size;
            C3458OooO0oo oooO0oo = this.node;
            C3458OooO0oo R7N8DF4OVS = eyd3oxazgv.R7N8DF4OVS();
            C8255OooO0o0.OooOO0O(R7N8DF4OVS, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
            this.node = oooO0oo.OooO0oO(R7N8DF4OVS, 0, hISPj7KHQ7, this);
            int HISPj7KHQ7 = (eyd3oxazgv.HISPj7KHQ7() + i) - hISPj7KHQ7.HISPj7KHQ7();
            if (i != HISPj7KHQ7) {
                OooO0o(HISPj7KHQ7);
                return;
            }
            return;
        }
        super.putAll(map2);
    }

    public final boolean remove(Object obj, Object obj2) {
        int BsUTWEAMAI = BsUTWEAMAI();
        C3458OooO0oo OooO = this.node.OooO(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (OooO == null) {
            OooO = C3458OooO0oo.EMPTY;
            C8255OooO0o0.OooOO0O(OooO, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        }
        this.node = OooO;
        if (BsUTWEAMAI != BsUTWEAMAI()) {
            return true;
        }
        return false;
    }

    public Object remove(Object obj) {
        this.operationResult = null;
        C3458OooO0oo OooO0oo = this.node.OooO0oo(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (OooO0oo == null) {
            OooO0oo = C3458OooO0oo.EMPTY;
            C8255OooO0o0.OooOO0O(OooO0oo, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        }
        this.node = OooO0oo;
        return this.operationResult;
    }
}
