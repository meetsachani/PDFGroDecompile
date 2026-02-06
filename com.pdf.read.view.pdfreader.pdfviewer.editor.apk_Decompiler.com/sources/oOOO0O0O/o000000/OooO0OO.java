package oOOO0O0O.o000000;

import androidx.compose.runtime.snapshots.eyd3OXAZgV;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import oOOO0O0O.o0ooOOo.BsUTWEAMAI;
import oOOO0O0O.o0ooOOo.R7N8DF4OVS;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8270DxDJysLV5r;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

public final class OooO0OO extends C1067OooO0Oo {
    public final /* synthetic */ int o0000OO0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OooO0OO(OooO oooO, int i) {
        super(oooO);
        this.o0000OO0 = i;
    }

    private final boolean BsUTWEAMAI(Collection collection) {
        R7N8DF4OVS cWbN6pumKk;
        int SJowARcXwM;
        boolean z;
        SJowARcXwM OooOOO0;
        Set o000OoO = OooOO0.o000OoO(collection);
        OooO HISPj7KHQ7 = HISPj7KHQ7();
        boolean z2 = false;
        do {
            synchronized (OooOO0.sync) {
                OooOo00 BsUTWEAMAI = HISPj7KHQ7.BsUTWEAMAI();
                C8255OooO0o0.OooOO0O(BsUTWEAMAI, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                C1070OooO0oo oooO0oo = (C1070OooO0oo) eyd3OXAZgV.OooOO0O((C1070OooO0oo) BsUTWEAMAI);
                cWbN6pumKk = oooO0oo.cWbN6pumKk();
                SJowARcXwM = oooO0oo.SJowARcXwM();
                Unit unit = Unit.INSTANCE;
            }
            C8255OooO0o0.OooOO0(cWbN6pumKk);
            BsUTWEAMAI eyd3OXAZgV = cWbN6pumKk.eyd3OXAZgV();
            Iterator it2 = HISPj7KHQ7.entrySet().iterator();
            while (true) {
                z = true;
                if (!it2.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it2.next();
                if (!o000OoO.contains(entry.getKey())) {
                    eyd3OXAZgV.remove(entry.getKey());
                    z2 = true;
                }
            }
            Unit unit2 = Unit.INSTANCE;
            R7N8DF4OVS build = eyd3OXAZgV.build();
            if (C8255OooO0o0.OooO0o(build, cWbN6pumKk)) {
                break;
            }
            OooOo00 BsUTWEAMAI2 = HISPj7KHQ7.BsUTWEAMAI();
            C8255OooO0o0.OooOO0O(BsUTWEAMAI2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            C1070OooO0oo oooO0oo2 = (C1070OooO0oo) BsUTWEAMAI2;
            synchronized (eyd3OXAZgV.OooOOO()) {
                OooOOO0 = eyd3OXAZgV.OooOOO0();
                C1070OooO0oo oooO0oo3 = (C1070OooO0oo) eyd3OXAZgV.OooOoo0(oooO0oo2, HISPj7KHQ7, OooOOO0);
                synchronized (OooOO0.sync) {
                    if (oooO0oo3.SJowARcXwM() == SJowARcXwM) {
                        oooO0oo3.OyIbF7L6XB(build);
                        oooO0oo3.OooO00o(oooO0oo3.SJowARcXwM() + 1);
                    } else {
                        z = false;
                    }
                }
            }
            eyd3OXAZgV.OooOOo(OooOOO0, HISPj7KHQ7);
        } while (!z);
        return z2;
    }

    private final boolean DxDJysLV5r(Collection collection) {
        R7N8DF4OVS cWbN6pumKk;
        int SJowARcXwM;
        boolean z;
        SJowARcXwM OooOOO0;
        Iterable<Map.Entry> iterable = collection;
        int Wja3o2vx62 = C8190OooOoO0.Wja3o2vx62(C8181OooOO0o.o0ooOO0(iterable, 10));
        if (Wja3o2vx62 < 16) {
            Wja3o2vx62 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(Wja3o2vx62);
        for (Map.Entry entry : iterable) {
            Pair pair = new Pair(entry.getKey(), entry.getValue());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        OooO HISPj7KHQ7 = HISPj7KHQ7();
        boolean z2 = false;
        do {
            synchronized (OooOO0.sync) {
                OooOo00 BsUTWEAMAI = HISPj7KHQ7.BsUTWEAMAI();
                C8255OooO0o0.OooOO0O(BsUTWEAMAI, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                C1070OooO0oo oooO0oo = (C1070OooO0oo) eyd3OXAZgV.OooOO0O((C1070OooO0oo) BsUTWEAMAI);
                cWbN6pumKk = oooO0oo.cWbN6pumKk();
                SJowARcXwM = oooO0oo.SJowARcXwM();
                Unit unit = Unit.INSTANCE;
            }
            C8255OooO0o0.OooOO0(cWbN6pumKk);
            BsUTWEAMAI eyd3OXAZgV = cWbN6pumKk.eyd3OXAZgV();
            Iterator it2 = HISPj7KHQ7.entrySet().iterator();
            while (true) {
                z = true;
                if (!it2.hasNext()) {
                    break;
                }
                Map.Entry entry2 = (Map.Entry) it2.next();
                if (!linkedHashMap.containsKey(entry2.getKey()) || !C8255OooO0o0.OooO0o(linkedHashMap.get(entry2.getKey()), entry2.getValue())) {
                    eyd3OXAZgV.remove(entry2.getKey());
                    z2 = true;
                }
            }
            Unit unit2 = Unit.INSTANCE;
            R7N8DF4OVS build = eyd3OXAZgV.build();
            if (C8255OooO0o0.OooO0o(build, cWbN6pumKk)) {
                break;
            }
            OooOo00 BsUTWEAMAI2 = HISPj7KHQ7.BsUTWEAMAI();
            C8255OooO0o0.OooOO0O(BsUTWEAMAI2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            C1070OooO0oo oooO0oo2 = (C1070OooO0oo) BsUTWEAMAI2;
            synchronized (eyd3OXAZgV.OooOOO()) {
                OooOOO0 = eyd3OXAZgV.OooOOO0();
                C1070OooO0oo oooO0oo3 = (C1070OooO0oo) eyd3OXAZgV.OooOoo0(oooO0oo2, HISPj7KHQ7, OooOOO0);
                synchronized (OooOO0.sync) {
                    if (oooO0oo3.SJowARcXwM() == SJowARcXwM) {
                        oooO0oo3.OyIbF7L6XB(build);
                        oooO0oo3.OooO00o(oooO0oo3.SJowARcXwM() + 1);
                    } else {
                        z = false;
                    }
                }
            }
            eyd3OXAZgV.OooOOo(OooOOO0, HISPj7KHQ7);
        } while (!z);
        return z2;
    }

    public final boolean add(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                OooOO0.Wja3o2vx62();
                throw null;
            case 1:
                OooOO0.Wja3o2vx62();
                throw null;
            default:
                OooOO0.Wja3o2vx62();
                throw null;
        }
    }

    public final boolean addAll(Collection collection) {
        switch (this.o0000OO0) {
            case 0:
                OooOO0.Wja3o2vx62();
                throw null;
            case 1:
                OooOO0.Wja3o2vx62();
                throw null;
            default:
                OooOO0.Wja3o2vx62();
                throw null;
        }
    }

    public final boolean contains(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                if (!(obj instanceof Map.Entry) || ((obj instanceof C8271HISPj7KHQ7) && !(obj instanceof C8270DxDJysLV5r))) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return C8255OooO0o0.OooO0o(HISPj7KHQ7().get(entry.getKey()), entry.getValue());
            case 1:
                return HISPj7KHQ7().containsKey(obj);
            default:
                return HISPj7KHQ7().containsValue(obj);
        }
    }

    public final boolean containsAll(Collection collection) {
        switch (this.o0000OO0) {
            case 0:
                Iterable<Map.Entry> iterable = collection;
                if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                    return true;
                }
                for (Map.Entry contains : iterable) {
                    if (!contains(contains)) {
                        return false;
                    }
                }
                return true;
            case 1:
                Iterable<Object> iterable2 = collection;
                if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                    return true;
                }
                for (Object containsKey : iterable2) {
                    if (!HISPj7KHQ7().containsKey(containsKey)) {
                        return false;
                    }
                }
                return true;
            default:
                Iterable<Object> iterable3 = collection;
                if ((iterable3 instanceof Collection) && ((Collection) iterable3).isEmpty()) {
                    return true;
                }
                for (Object containsValue : iterable3) {
                    if (!HISPj7KHQ7().containsValue(containsValue)) {
                        return false;
                    }
                }
                return true;
        }
    }

    public final Iterator iterator() {
        switch (this.o0000OO0) {
            case 0:
                return new C1072OooOOOo(HISPj7KHQ7(), ((oOOO0O0O.o0ooOOo.eyd3OXAZgV) HISPj7KHQ7().HISPj7KHQ7().cWbN6pumKk().entrySet()).iterator(), 0);
            case 1:
                return new C1072OooOOOo(HISPj7KHQ7(), ((oOOO0O0O.o0ooOOo.eyd3OXAZgV) HISPj7KHQ7().HISPj7KHQ7().cWbN6pumKk().entrySet()).iterator(), 1);
            default:
                return new C1072OooOOOo(HISPj7KHQ7(), ((oOOO0O0O.o0ooOOo.eyd3OXAZgV) HISPj7KHQ7().HISPj7KHQ7().cWbN6pumKk().entrySet()).iterator(), 2);
        }
    }

    public final boolean remove(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                return ((obj instanceof Map.Entry) && (!(obj instanceof C8271HISPj7KHQ7) || (obj instanceof C8270DxDJysLV5r))) && HISPj7KHQ7().remove(((Map.Entry) obj).getKey()) != null;
            case 1:
                return HISPj7KHQ7().remove(obj) != null;
            default:
                return HISPj7KHQ7().DxDJysLV5r(obj);
        }
    }

    public final boolean removeAll(Collection collection) {
        R7N8DF4OVS cWbN6pumKk;
        int SJowARcXwM;
        SJowARcXwM OooOOO0;
        boolean z;
        switch (this.o0000OO0) {
            case 0:
                Iterator it2 = collection.iterator();
                while (true) {
                    boolean z2 = false;
                    while (true) {
                        if (!it2.hasNext()) {
                            return z2;
                        }
                        if (HISPj7KHQ7().remove(((Map.Entry) it2.next()).getKey()) != null || z2) {
                            z2 = true;
                        }
                    }
                }
                break;
            case 1:
                Iterator it3 = collection.iterator();
                while (true) {
                    boolean z3 = false;
                    while (true) {
                        if (!it3.hasNext()) {
                            return z3;
                        }
                        if (HISPj7KHQ7().remove(it3.next()) != null || z3) {
                            z3 = true;
                        }
                    }
                }
                break;
            default:
                Set o000OoO = OooOO0.o000OoO(collection);
                OooO HISPj7KHQ7 = HISPj7KHQ7();
                boolean z4 = false;
                do {
                    synchronized (OooOO0.sync) {
                        OooOo00 BsUTWEAMAI = HISPj7KHQ7.BsUTWEAMAI();
                        C8255OooO0o0.OooOO0O(BsUTWEAMAI, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                        C1070OooO0oo oooO0oo = (C1070OooO0oo) eyd3OXAZgV.OooOO0O((C1070OooO0oo) BsUTWEAMAI);
                        cWbN6pumKk = oooO0oo.cWbN6pumKk();
                        SJowARcXwM = oooO0oo.SJowARcXwM();
                        Unit unit = Unit.INSTANCE;
                    }
                    C8255OooO0o0.OooOO0(cWbN6pumKk);
                    BsUTWEAMAI eyd3OXAZgV = cWbN6pumKk.eyd3OXAZgV();
                    for (Map.Entry entry : HISPj7KHQ7.entrySet()) {
                        if (o000OoO.contains(entry.getValue())) {
                            eyd3OXAZgV.remove(entry.getKey());
                            z4 = true;
                        }
                    }
                    Unit unit2 = Unit.INSTANCE;
                    R7N8DF4OVS build = eyd3OXAZgV.build();
                    if (!C8255OooO0o0.OooO0o(build, cWbN6pumKk)) {
                        OooOo00 BsUTWEAMAI2 = HISPj7KHQ7.BsUTWEAMAI();
                        C8255OooO0o0.OooOO0O(BsUTWEAMAI2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                        C1070OooO0oo oooO0oo2 = (C1070OooO0oo) BsUTWEAMAI2;
                        synchronized (eyd3OXAZgV.OooOOO()) {
                            OooOOO0 = eyd3OXAZgV.OooOOO0();
                            C1070OooO0oo oooO0oo3 = (C1070OooO0oo) eyd3OXAZgV.OooOoo0(oooO0oo2, HISPj7KHQ7, OooOOO0);
                            synchronized (OooOO0.sync) {
                                if (oooO0oo3.SJowARcXwM() == SJowARcXwM) {
                                    oooO0oo3.OyIbF7L6XB(build);
                                    oooO0oo3.OooO00o(oooO0oo3.SJowARcXwM() + 1);
                                    z = true;
                                } else {
                                    z = false;
                                }
                            }
                        }
                        eyd3OXAZgV.OooOOo(OooOOO0, HISPj7KHQ7);
                    }
                    return z4;
                } while (!z);
                return z4;
        }
    }

    public final boolean retainAll(Collection collection) {
        R7N8DF4OVS cWbN6pumKk;
        int SJowARcXwM;
        boolean z;
        SJowARcXwM OooOOO0;
        switch (this.o0000OO0) {
            case 0:
                return DxDJysLV5r(collection);
            case 1:
                return BsUTWEAMAI(collection);
            default:
                Set o000OoO = OooOO0.o000OoO(collection);
                OooO HISPj7KHQ7 = HISPj7KHQ7();
                boolean z2 = false;
                do {
                    synchronized (OooOO0.sync) {
                        OooOo00 BsUTWEAMAI = HISPj7KHQ7.BsUTWEAMAI();
                        C8255OooO0o0.OooOO0O(BsUTWEAMAI, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                        C1070OooO0oo oooO0oo = (C1070OooO0oo) eyd3OXAZgV.OooOO0O((C1070OooO0oo) BsUTWEAMAI);
                        cWbN6pumKk = oooO0oo.cWbN6pumKk();
                        SJowARcXwM = oooO0oo.SJowARcXwM();
                        Unit unit = Unit.INSTANCE;
                    }
                    C8255OooO0o0.OooOO0(cWbN6pumKk);
                    BsUTWEAMAI eyd3OXAZgV = cWbN6pumKk.eyd3OXAZgV();
                    Iterator it2 = HISPj7KHQ7.entrySet().iterator();
                    while (true) {
                        z = true;
                        if (it2.hasNext()) {
                            Map.Entry entry = (Map.Entry) it2.next();
                            if (!o000OoO.contains(entry.getValue())) {
                                eyd3OXAZgV.remove(entry.getKey());
                                z2 = true;
                            }
                        } else {
                            Unit unit2 = Unit.INSTANCE;
                            R7N8DF4OVS build = eyd3OXAZgV.build();
                            if (!C8255OooO0o0.OooO0o(build, cWbN6pumKk)) {
                                OooOo00 BsUTWEAMAI2 = HISPj7KHQ7.BsUTWEAMAI();
                                C8255OooO0o0.OooOO0O(BsUTWEAMAI2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                                C1070OooO0oo oooO0oo2 = (C1070OooO0oo) BsUTWEAMAI2;
                                synchronized (eyd3OXAZgV.OooOOO()) {
                                    OooOOO0 = eyd3OXAZgV.OooOOO0();
                                    C1070OooO0oo oooO0oo3 = (C1070OooO0oo) eyd3OXAZgV.OooOoo0(oooO0oo2, HISPj7KHQ7, OooOOO0);
                                    synchronized (OooOO0.sync) {
                                        if (oooO0oo3.SJowARcXwM() == SJowARcXwM) {
                                            oooO0oo3.OyIbF7L6XB(build);
                                            oooO0oo3.OooO00o(oooO0oo3.SJowARcXwM() + 1);
                                        } else {
                                            z = false;
                                        }
                                    }
                                }
                                eyd3OXAZgV.OooOOo(OooOOO0, HISPj7KHQ7);
                            }
                            return z2;
                        }
                    }
                } while (!z);
                return z2;
        }
    }
}
