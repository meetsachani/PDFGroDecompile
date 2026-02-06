package oOOO0O0O.o000000;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import oOOO0O0O.o0OOO0o.BsUTWEAMAI;
import oOOO0O0O.o0OOO0o.eyd3OXAZgV;
import oOOO0O0O.o0ooOOo.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8269BsUTWEAMAI;

public final class OooO implements C1073OooOOo, Map, C8269BsUTWEAMAI {
    private final Set<Map.Entry<Object, Object>> entries;
    private OooOo00 firstStateRecord;
    private final Set<Object> keys;
    private final Collection<Object> values;

    public OooO() {
        eyd3OXAZgV DxDJysLV5r = eyd3OXAZgV.EMPTY;
        C8255OooO0o0.OooOO0O(DxDJysLV5r, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf>");
        C1070OooO0oo oooO0oo = new C1070OooO0oo(DxDJysLV5r);
        if (androidx.compose.runtime.snapshots.eyd3OXAZgV.threadSnapshot.HISPj7KHQ7() != null) {
            C1070OooO0oo oooO0oo2 = new C1070OooO0oo(DxDJysLV5r);
            oooO0oo2.R7N8DF4OVS(1);
            oooO0oo.BsUTWEAMAI(oooO0oo2);
        }
        this.firstStateRecord = oooO0oo;
        this.entries = new OooO0OO(this, 0);
        this.keys = new OooO0OO(this, 1);
        this.values = new OooO0OO(this, 2);
    }

    public final OooOo00 BsUTWEAMAI() {
        return this.firstStateRecord;
    }

    public final boolean DxDJysLV5r(Object obj) {
        Object obj2;
        Iterator it2 = this.entries.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it2.next();
            if (C8255OooO0o0.OooO0o(((Map.Entry) obj2).getValue(), obj)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj2;
        if (entry == null) {
            return false;
        }
        remove(entry.getKey());
        return true;
    }

    public final C1070OooO0oo HISPj7KHQ7() {
        OooOo00 oooOo00 = this.firstStateRecord;
        C8255OooO0o0.OooOO0O(oooOo00, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return (C1070OooO0oo) androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOo((C1070OooO0oo) oooOo00, this);
    }

    public final void R7N8DF4OVS(OooOo00 oooOo00) {
        this.firstStateRecord = (C1070OooO0oo) oooOo00;
    }

    public final void clear() {
        SJowARcXwM OooOOO0;
        OooOo00 oooOo00 = this.firstStateRecord;
        C8255OooO0o0.OooOO0O(oooOo00, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        eyd3OXAZgV DxDJysLV5r = eyd3OXAZgV.EMPTY;
        C8255OooO0o0.OooOO0O(DxDJysLV5r, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf>");
        if (DxDJysLV5r != ((C1070OooO0oo) androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOO0O((C1070OooO0oo) oooOo00)).cWbN6pumKk()) {
            OooOo00 oooOo002 = this.firstStateRecord;
            C8255OooO0o0.OooOO0O(oooOo002, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            C1070OooO0oo oooO0oo = (C1070OooO0oo) oooOo002;
            synchronized (androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOOO()) {
                OooOOO0 = androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOOO0();
                C1070OooO0oo oooO0oo2 = (C1070OooO0oo) androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOoo0(oooO0oo, this, OooOOO0);
                synchronized (OooOO0.sync) {
                    oooO0oo2.OyIbF7L6XB(DxDJysLV5r);
                    oooO0oo2.OooO00o(oooO0oo2.SJowARcXwM() + 1);
                }
            }
            androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOOo(OooOOO0, this);
        }
    }

    public final boolean containsKey(Object obj) {
        return HISPj7KHQ7().cWbN6pumKk().containsKey(obj);
    }

    public final boolean containsValue(Object obj) {
        return HISPj7KHQ7().cWbN6pumKk().containsValue(obj);
    }

    public final Set entrySet() {
        return this.entries;
    }

    public final Object get(Object obj) {
        return HISPj7KHQ7().cWbN6pumKk().get(obj);
    }

    public final boolean isEmpty() {
        return HISPj7KHQ7().cWbN6pumKk().isEmpty();
    }

    public final Set keySet() {
        return this.keys;
    }

    public final Object put(Object obj, Object obj2) {
        R7N8DF4OVS cWbN6pumKk;
        int SJowARcXwM;
        Object put;
        SJowARcXwM OooOOO0;
        boolean z;
        do {
            synchronized (OooOO0.sync) {
                OooOo00 oooOo00 = this.firstStateRecord;
                C8255OooO0o0.OooOO0O(oooOo00, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                C1070OooO0oo oooO0oo = (C1070OooO0oo) androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOO0O((C1070OooO0oo) oooOo00);
                cWbN6pumKk = oooO0oo.cWbN6pumKk();
                SJowARcXwM = oooO0oo.SJowARcXwM();
                Unit unit = Unit.INSTANCE;
            }
            C8255OooO0o0.OooOO0(cWbN6pumKk);
            BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) cWbN6pumKk.eyd3OXAZgV();
            put = bsUTWEAMAI.put(obj, obj2);
            R7N8DF4OVS build = bsUTWEAMAI.build();
            if (C8255OooO0o0.OooO0o(build, cWbN6pumKk)) {
                break;
            }
            OooOo00 oooOo002 = this.firstStateRecord;
            C8255OooO0o0.OooOO0O(oooOo002, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            C1070OooO0oo oooO0oo2 = (C1070OooO0oo) oooOo002;
            synchronized (androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOOO()) {
                OooOOO0 = androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOOO0();
                C1070OooO0oo oooO0oo3 = (C1070OooO0oo) androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOoo0(oooO0oo2, this, OooOOO0);
                synchronized (OooOO0.sync) {
                    if (oooO0oo3.SJowARcXwM() == SJowARcXwM) {
                        oooO0oo3.OyIbF7L6XB(build);
                        z = true;
                        oooO0oo3.OooO00o(oooO0oo3.SJowARcXwM() + 1);
                    } else {
                        z = false;
                    }
                }
            }
            androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOOo(OooOOO0, this);
        } while (!z);
        return put;
    }

    public final void putAll(Map map) {
        R7N8DF4OVS cWbN6pumKk;
        int SJowARcXwM;
        SJowARcXwM OooOOO0;
        boolean z;
        do {
            synchronized (OooOO0.sync) {
                OooOo00 oooOo00 = this.firstStateRecord;
                C8255OooO0o0.OooOO0O(oooOo00, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                C1070OooO0oo oooO0oo = (C1070OooO0oo) androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOO0O((C1070OooO0oo) oooOo00);
                cWbN6pumKk = oooO0oo.cWbN6pumKk();
                SJowARcXwM = oooO0oo.SJowARcXwM();
                Unit unit = Unit.INSTANCE;
            }
            C8255OooO0o0.OooOO0(cWbN6pumKk);
            BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) cWbN6pumKk.eyd3OXAZgV();
            bsUTWEAMAI.putAll(map);
            R7N8DF4OVS build = bsUTWEAMAI.build();
            if (!C8255OooO0o0.OooO0o(build, cWbN6pumKk)) {
                OooOo00 oooOo002 = this.firstStateRecord;
                C8255OooO0o0.OooOO0O(oooOo002, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                C1070OooO0oo oooO0oo2 = (C1070OooO0oo) oooOo002;
                synchronized (androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOOO()) {
                    OooOOO0 = androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOOO0();
                    C1070OooO0oo oooO0oo3 = (C1070OooO0oo) androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOoo0(oooO0oo2, this, OooOOO0);
                    synchronized (OooOO0.sync) {
                        if (oooO0oo3.SJowARcXwM() == SJowARcXwM) {
                            oooO0oo3.OyIbF7L6XB(build);
                            z = true;
                            oooO0oo3.OooO00o(oooO0oo3.SJowARcXwM() + 1);
                        } else {
                            z = false;
                        }
                    }
                }
                androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOOo(OooOOO0, this);
            } else {
                return;
            }
        } while (!z);
    }

    public final Object remove(Object obj) {
        R7N8DF4OVS cWbN6pumKk;
        int SJowARcXwM;
        Object remove;
        SJowARcXwM OooOOO0;
        boolean z;
        do {
            synchronized (OooOO0.sync) {
                OooOo00 oooOo00 = this.firstStateRecord;
                C8255OooO0o0.OooOO0O(oooOo00, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                C1070OooO0oo oooO0oo = (C1070OooO0oo) androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOO0O((C1070OooO0oo) oooOo00);
                cWbN6pumKk = oooO0oo.cWbN6pumKk();
                SJowARcXwM = oooO0oo.SJowARcXwM();
                Unit unit = Unit.INSTANCE;
            }
            C8255OooO0o0.OooOO0(cWbN6pumKk);
            oOOO0O0O.o0ooOOo.BsUTWEAMAI eyd3OXAZgV = cWbN6pumKk.eyd3OXAZgV();
            remove = eyd3OXAZgV.remove(obj);
            R7N8DF4OVS build = eyd3OXAZgV.build();
            if (C8255OooO0o0.OooO0o(build, cWbN6pumKk)) {
                break;
            }
            OooOo00 oooOo002 = this.firstStateRecord;
            C8255OooO0o0.OooOO0O(oooOo002, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            C1070OooO0oo oooO0oo2 = (C1070OooO0oo) oooOo002;
            synchronized (androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOOO()) {
                OooOOO0 = androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOOO0();
                C1070OooO0oo oooO0oo3 = (C1070OooO0oo) androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOoo0(oooO0oo2, this, OooOOO0);
                synchronized (OooOO0.sync) {
                    if (oooO0oo3.SJowARcXwM() == SJowARcXwM) {
                        oooO0oo3.OyIbF7L6XB(build);
                        z = true;
                        oooO0oo3.OooO00o(oooO0oo3.SJowARcXwM() + 1);
                    } else {
                        z = false;
                    }
                }
            }
            androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOOo(OooOOO0, this);
        } while (!z);
        return remove;
    }

    public final int size() {
        return HISPj7KHQ7().cWbN6pumKk().size();
    }

    public final String toString() {
        OooOo00 oooOo00 = this.firstStateRecord;
        C8255OooO0o0.OooOO0O(oooOo00, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return "SnapshotStateMap(value=" + ((C1070OooO0oo) androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOO0O((C1070OooO0oo) oooOo00)).cWbN6pumKk() + ")@" + hashCode();
    }

    public final Collection values() {
        return this.values;
    }
}
