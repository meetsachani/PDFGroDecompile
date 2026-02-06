package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.HISPj7KHQ7;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.Wja3o2vx62;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o000000.C1069OooO0oO;
import oOOO0O0O.o000000.C1073OooOOo;
import oOOO0O0O.o000000.C1077OooOo0O;
import oOOO0O0O.o000000.OooO0o;
import oOOO0O0O.o000000.OooOOO;
import oOOO0O0O.o000000.OooOo00;
import oOOO0O0O.o0ooOoO.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8265SJowARcXwM;
import oOOO0O0O.oO0oOO0o.C8274eyd3OXAZgV;

public final class DxDJysLV5r implements C1073OooOOo, List, RandomAccess, C8274eyd3OXAZgV {
    private OooOo00 firstStateRecord;

    public DxDJysLV5r() {
        SJowARcXwM DxDJysLV5r = SJowARcXwM.EMPTY;
        OooO0o oooO0o = new OooO0o(DxDJysLV5r);
        if (eyd3OXAZgV.threadSnapshot.HISPj7KHQ7() != null) {
            OooO0o oooO0o2 = new OooO0o(DxDJysLV5r);
            oooO0o2.R7N8DF4OVS(1);
            oooO0o.BsUTWEAMAI(oooO0o2);
        }
        this.firstStateRecord = oooO0o;
    }

    public final OooOo00 BsUTWEAMAI() {
        return this.firstStateRecord;
    }

    public final int DxDJysLV5r() {
        OooOo00 oooOo00 = this.firstStateRecord;
        C8255OooO0o0.OooOO0O(oooOo00, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return ((OooO0o) eyd3OXAZgV.OooOO0O((OooO0o) oooOo00)).OyIbF7L6XB();
    }

    public final OooO0o HISPj7KHQ7() {
        OooOo00 oooOo00 = this.firstStateRecord;
        C8255OooO0o0.OooOO0O(oooOo00, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return (OooO0o) eyd3OXAZgV.OooOo((OooO0o) oooOo00, this);
    }

    public final void OooO00o(int i, int i2) {
        int SJowARcXwM;
        oOOO0O0O.o0ooOOo.DxDJysLV5r cWbN6pumKk;
        oOOO0O0O.o000000.SJowARcXwM OooOOO0;
        boolean z;
        do {
            synchronized (C1069OooO0oO.HISPj7KHQ7()) {
                OooOo00 oooOo00 = this.firstStateRecord;
                C8255OooO0o0.OooOO0O(oooOo00, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                OooO0o oooO0o = (OooO0o) eyd3OXAZgV.OooOO0O((OooO0o) oooOo00);
                SJowARcXwM = oooO0o.SJowARcXwM();
                cWbN6pumKk = oooO0o.cWbN6pumKk();
                Unit unit = Unit.INSTANCE;
            }
            C8255OooO0o0.OooOO0(cWbN6pumKk);
            Wja3o2vx62 eyd3OXAZgV = cWbN6pumKk.eyd3OXAZgV();
            eyd3OXAZgV.subList(i, i2).clear();
            oOOO0O0O.o0ooOOo.DxDJysLV5r HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7();
            if (!C8255OooO0o0.OooO0o(HISPj7KHQ7, cWbN6pumKk)) {
                OooOo00 oooOo002 = this.firstStateRecord;
                C8255OooO0o0.OooOO0O(oooOo002, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                OooO0o oooO0o2 = (OooO0o) oooOo002;
                synchronized (eyd3OXAZgV.OooOOO()) {
                    OooOOO0 = eyd3OXAZgV.OooOOO0();
                    OooO0o oooO0o3 = (OooO0o) eyd3OXAZgV.OooOoo0(oooO0o2, this, OooOOO0);
                    synchronized (C1069OooO0oO.HISPj7KHQ7()) {
                        if (oooO0o3.SJowARcXwM() == SJowARcXwM) {
                            oooO0o3.OooO00o(HISPj7KHQ7);
                            z = true;
                            oooO0o3.OooO0O0(oooO0o3.SJowARcXwM() + 1);
                            oooO0o3.OooO0OO(oooO0o3.OyIbF7L6XB() + 1);
                        } else {
                            z = false;
                        }
                    }
                }
                eyd3OXAZgV.OooOOo(OooOOO0, this);
            } else {
                return;
            }
        } while (!z);
    }

    public final int OooO0O0(int i, Collection collection, int i2) {
        int SJowARcXwM;
        oOOO0O0O.o0ooOOo.DxDJysLV5r cWbN6pumKk;
        oOOO0O0O.o000000.SJowARcXwM OooOOO0;
        boolean z;
        int size = size();
        do {
            synchronized (C1069OooO0oO.HISPj7KHQ7()) {
                OooOo00 oooOo00 = this.firstStateRecord;
                C8255OooO0o0.OooOO0O(oooOo00, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                OooO0o oooO0o = (OooO0o) eyd3OXAZgV.OooOO0O((OooO0o) oooOo00);
                SJowARcXwM = oooO0o.SJowARcXwM();
                cWbN6pumKk = oooO0o.cWbN6pumKk();
                Unit unit = Unit.INSTANCE;
            }
            C8255OooO0o0.OooOO0(cWbN6pumKk);
            Wja3o2vx62 eyd3OXAZgV = cWbN6pumKk.eyd3OXAZgV();
            eyd3OXAZgV.subList(i, i2).retainAll(collection);
            oOOO0O0O.o0ooOOo.DxDJysLV5r HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7();
            if (C8255OooO0o0.OooO0o(HISPj7KHQ7, cWbN6pumKk)) {
                break;
            }
            OooOo00 oooOo002 = this.firstStateRecord;
            C8255OooO0o0.OooOO0O(oooOo002, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            OooO0o oooO0o2 = (OooO0o) oooOo002;
            synchronized (eyd3OXAZgV.OooOOO()) {
                OooOOO0 = eyd3OXAZgV.OooOOO0();
                OooO0o oooO0o3 = (OooO0o) eyd3OXAZgV.OooOoo0(oooO0o2, this, OooOOO0);
                synchronized (C1069OooO0oO.HISPj7KHQ7()) {
                    if (oooO0o3.SJowARcXwM() == SJowARcXwM) {
                        oooO0o3.OooO00o(HISPj7KHQ7);
                        z = true;
                        oooO0o3.OooO0O0(oooO0o3.SJowARcXwM() + 1);
                        oooO0o3.OooO0OO(oooO0o3.OyIbF7L6XB() + 1);
                    } else {
                        z = false;
                    }
                }
            }
            eyd3OXAZgV.OooOOo(OooOOO0, this);
        } while (!z);
        return size - size();
    }

    public final void R7N8DF4OVS(OooOo00 oooOo00) {
        oooOo00.BsUTWEAMAI(this.firstStateRecord);
        this.firstStateRecord = (OooO0o) oooOo00;
    }

    public final boolean SJowARcXwM(Function1 function1) {
        int SJowARcXwM;
        oOOO0O0O.o0ooOOo.DxDJysLV5r cWbN6pumKk;
        Object invoke;
        oOOO0O0O.o000000.SJowARcXwM OooOOO0;
        boolean z;
        do {
            synchronized (C1069OooO0oO.HISPj7KHQ7()) {
                OooOo00 oooOo00 = this.firstStateRecord;
                C8255OooO0o0.OooOO0O(oooOo00, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                OooO0o oooO0o = (OooO0o) eyd3OXAZgV.OooOO0O((OooO0o) oooOo00);
                SJowARcXwM = oooO0o.SJowARcXwM();
                cWbN6pumKk = oooO0o.cWbN6pumKk();
                Unit unit = Unit.INSTANCE;
            }
            C8255OooO0o0.OooOO0(cWbN6pumKk);
            Wja3o2vx62 eyd3OXAZgV = cWbN6pumKk.eyd3OXAZgV();
            invoke = function1.invoke(eyd3OXAZgV);
            oOOO0O0O.o0ooOOo.DxDJysLV5r HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7();
            if (C8255OooO0o0.OooO0o(HISPj7KHQ7, cWbN6pumKk)) {
                break;
            }
            OooOo00 oooOo002 = this.firstStateRecord;
            C8255OooO0o0.OooOO0O(oooOo002, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            OooO0o oooO0o2 = (OooO0o) oooOo002;
            synchronized (eyd3OXAZgV.OooOOO()) {
                OooOOO0 = eyd3OXAZgV.OooOOO0();
                OooO0o oooO0o3 = (OooO0o) eyd3OXAZgV.OooOoo0(oooO0o2, this, OooOOO0);
                synchronized (C1069OooO0oO.HISPj7KHQ7()) {
                    if (oooO0o3.SJowARcXwM() == SJowARcXwM) {
                        oooO0o3.OooO00o(HISPj7KHQ7);
                        z = true;
                        oooO0o3.OooO0O0(oooO0o3.SJowARcXwM() + 1);
                        oooO0o3.OooO0OO(oooO0o3.OyIbF7L6XB() + 1);
                    } else {
                        z = false;
                    }
                }
            }
            eyd3OXAZgV.OooOOo(OooOOO0, this);
        } while (!z);
        return ((Boolean) invoke).booleanValue();
    }

    public final boolean add(Object obj) {
        int SJowARcXwM;
        oOOO0O0O.o0ooOOo.DxDJysLV5r cWbN6pumKk;
        boolean z;
        oOOO0O0O.o000000.SJowARcXwM OooOOO0;
        do {
            synchronized (C1069OooO0oO.HISPj7KHQ7()) {
                OooOo00 oooOo00 = this.firstStateRecord;
                C8255OooO0o0.OooOO0O(oooOo00, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                OooO0o oooO0o = (OooO0o) eyd3OXAZgV.OooOO0O((OooO0o) oooOo00);
                SJowARcXwM = oooO0o.SJowARcXwM();
                cWbN6pumKk = oooO0o.cWbN6pumKk();
                Unit unit = Unit.INSTANCE;
            }
            C8255OooO0o0.OooOO0(cWbN6pumKk);
            oOOO0O0O.o0ooOOo.DxDJysLV5r add = cWbN6pumKk.add(obj);
            z = false;
            if (add.equals(cWbN6pumKk)) {
                return false;
            }
            OooOo00 oooOo002 = this.firstStateRecord;
            C8255OooO0o0.OooOO0O(oooOo002, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            OooO0o oooO0o2 = (OooO0o) oooOo002;
            synchronized (eyd3OXAZgV.OooOOO()) {
                OooOOO0 = eyd3OXAZgV.OooOOO0();
                OooO0o oooO0o3 = (OooO0o) eyd3OXAZgV.OooOoo0(oooO0o2, this, OooOOO0);
                synchronized (C1069OooO0oO.HISPj7KHQ7()) {
                    if (oooO0o3.SJowARcXwM() == SJowARcXwM) {
                        oooO0o3.OooO00o(add);
                        oooO0o3.OooO0OO(oooO0o3.OyIbF7L6XB() + 1);
                        oooO0o3.OooO0O0(oooO0o3.SJowARcXwM() + 1);
                        z = true;
                    }
                }
            }
            eyd3OXAZgV.OooOOo(OooOOO0, this);
        } while (!z);
        return true;
    }

    public final boolean addAll(int i, Collection collection) {
        return SJowARcXwM(new SnapshotStateList$addAll$1(i, collection));
    }

    public final void clear() {
        oOOO0O0O.o000000.SJowARcXwM OooOOO0;
        OooOo00 oooOo00 = this.firstStateRecord;
        C8255OooO0o0.OooOO0O(oooOo00, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        OooO0o oooO0o = (OooO0o) oooOo00;
        synchronized (eyd3OXAZgV.OooOOO()) {
            OooOOO0 = eyd3OXAZgV.OooOOO0();
            OooO0o oooO0o2 = (OooO0o) eyd3OXAZgV.OooOoo0(oooO0o, this, OooOOO0);
            synchronized (C1069OooO0oO.HISPj7KHQ7()) {
                oooO0o2.OooO00o(SJowARcXwM.EMPTY);
                oooO0o2.OooO0O0(oooO0o2.SJowARcXwM() + 1);
                oooO0o2.OooO0OO(oooO0o2.OyIbF7L6XB() + 1);
            }
        }
        eyd3OXAZgV.OooOOo(OooOOO0, this);
    }

    public final boolean contains(Object obj) {
        return HISPj7KHQ7().cWbN6pumKk().contains(obj);
    }

    public final boolean containsAll(Collection collection) {
        return HISPj7KHQ7().cWbN6pumKk().containsAll(collection);
    }

    public final Object get(int i) {
        return HISPj7KHQ7().cWbN6pumKk().get(i);
    }

    public final int indexOf(Object obj) {
        return HISPj7KHQ7().cWbN6pumKk().indexOf(obj);
    }

    public final boolean isEmpty() {
        return HISPj7KHQ7().cWbN6pumKk().isEmpty();
    }

    public final Iterator iterator() {
        return listIterator();
    }

    public final int lastIndexOf(Object obj) {
        return HISPj7KHQ7().cWbN6pumKk().lastIndexOf(obj);
    }

    public final ListIterator listIterator() {
        return new OooOOO(this, 0);
    }

    public final Object remove(int i) {
        int SJowARcXwM;
        oOOO0O0O.o0ooOOo.DxDJysLV5r cWbN6pumKk;
        oOOO0O0O.o000000.SJowARcXwM OooOOO0;
        boolean z;
        Object obj = get(i);
        do {
            synchronized (C1069OooO0oO.HISPj7KHQ7()) {
                OooOo00 oooOo00 = this.firstStateRecord;
                C8255OooO0o0.OooOO0O(oooOo00, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                OooO0o oooO0o = (OooO0o) eyd3OXAZgV.OooOO0O((OooO0o) oooOo00);
                SJowARcXwM = oooO0o.SJowARcXwM();
                cWbN6pumKk = oooO0o.cWbN6pumKk();
                Unit unit = Unit.INSTANCE;
            }
            C8255OooO0o0.OooOO0(cWbN6pumKk);
            oOOO0O0O.o0ooOOo.DxDJysLV5r OyIbF7L6XB = cWbN6pumKk.OyIbF7L6XB(i);
            if (C8255OooO0o0.OooO0o(OyIbF7L6XB, cWbN6pumKk)) {
                break;
            }
            OooOo00 oooOo002 = this.firstStateRecord;
            C8255OooO0o0.OooOO0O(oooOo002, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            OooO0o oooO0o2 = (OooO0o) oooOo002;
            synchronized (eyd3OXAZgV.OooOOO()) {
                OooOOO0 = eyd3OXAZgV.OooOOO0();
                OooO0o oooO0o3 = (OooO0o) eyd3OXAZgV.OooOoo0(oooO0o2, this, OooOOO0);
                synchronized (C1069OooO0oO.HISPj7KHQ7()) {
                    if (oooO0o3.SJowARcXwM() == SJowARcXwM) {
                        oooO0o3.OooO00o(OyIbF7L6XB);
                        z = true;
                        oooO0o3.OooO0OO(oooO0o3.OyIbF7L6XB() + 1);
                        oooO0o3.OooO0O0(oooO0o3.SJowARcXwM() + 1);
                    } else {
                        z = false;
                    }
                }
            }
            eyd3OXAZgV.OooOOo(OooOOO0, this);
        } while (!z);
        return obj;
    }

    public final boolean removeAll(Collection collection) {
        int SJowARcXwM;
        oOOO0O0O.o0ooOOo.DxDJysLV5r cWbN6pumKk;
        boolean z;
        oOOO0O0O.o000000.SJowARcXwM OooOOO0;
        do {
            synchronized (C1069OooO0oO.HISPj7KHQ7()) {
                OooOo00 oooOo00 = this.firstStateRecord;
                C8255OooO0o0.OooOO0O(oooOo00, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                OooO0o oooO0o = (OooO0o) eyd3OXAZgV.OooOO0O((OooO0o) oooOo00);
                SJowARcXwM = oooO0o.SJowARcXwM();
                cWbN6pumKk = oooO0o.cWbN6pumKk();
                Unit unit = Unit.INSTANCE;
            }
            C8255OooO0o0.OooOO0(cWbN6pumKk);
            oOOO0O0O.o0ooOOo.DxDJysLV5r HISPj7KHQ7 = ((HISPj7KHQ7) cWbN6pumKk).HISPj7KHQ7(collection);
            z = false;
            if (C8255OooO0o0.OooO0o(HISPj7KHQ7, cWbN6pumKk)) {
                return false;
            }
            OooOo00 oooOo002 = this.firstStateRecord;
            C8255OooO0o0.OooOO0O(oooOo002, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            OooO0o oooO0o2 = (OooO0o) oooOo002;
            synchronized (eyd3OXAZgV.OooOOO()) {
                OooOOO0 = eyd3OXAZgV.OooOOO0();
                OooO0o oooO0o3 = (OooO0o) eyd3OXAZgV.OooOoo0(oooO0o2, this, OooOOO0);
                synchronized (C1069OooO0oO.HISPj7KHQ7()) {
                    if (oooO0o3.SJowARcXwM() == SJowARcXwM) {
                        oooO0o3.OooO00o(HISPj7KHQ7);
                        oooO0o3.OooO0OO(oooO0o3.OyIbF7L6XB() + 1);
                        oooO0o3.OooO0O0(oooO0o3.SJowARcXwM() + 1);
                        z = true;
                    }
                }
            }
            eyd3OXAZgV.OooOOo(OooOOO0, this);
        } while (!z);
        return true;
    }

    public final boolean retainAll(Collection collection) {
        return SJowARcXwM(new SnapshotStateList$retainAll$1(collection));
    }

    public final Object set(int i, Object obj) {
        int SJowARcXwM;
        oOOO0O0O.o0ooOOo.DxDJysLV5r cWbN6pumKk;
        oOOO0O0O.o000000.SJowARcXwM OooOOO0;
        boolean z;
        Object obj2 = get(i);
        do {
            synchronized (C1069OooO0oO.HISPj7KHQ7()) {
                OooOo00 oooOo00 = this.firstStateRecord;
                C8255OooO0o0.OooOO0O(oooOo00, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                OooO0o oooO0o = (OooO0o) eyd3OXAZgV.OooOO0O((OooO0o) oooOo00);
                SJowARcXwM = oooO0o.SJowARcXwM();
                cWbN6pumKk = oooO0o.cWbN6pumKk();
                Unit unit = Unit.INSTANCE;
            }
            C8255OooO0o0.OooOO0(cWbN6pumKk);
            oOOO0O0O.o0ooOOo.DxDJysLV5r dxDJysLV5r = cWbN6pumKk.set(i, obj);
            if (dxDJysLV5r.equals(cWbN6pumKk)) {
                break;
            }
            OooOo00 oooOo002 = this.firstStateRecord;
            C8255OooO0o0.OooOO0O(oooOo002, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            OooO0o oooO0o2 = (OooO0o) oooOo002;
            synchronized (eyd3OXAZgV.OooOOO()) {
                OooOOO0 = eyd3OXAZgV.OooOOO0();
                OooO0o oooO0o3 = (OooO0o) eyd3OXAZgV.OooOoo0(oooO0o2, this, OooOOO0);
                synchronized (C1069OooO0oO.HISPj7KHQ7()) {
                    if (oooO0o3.SJowARcXwM() == SJowARcXwM) {
                        oooO0o3.OooO00o(dxDJysLV5r);
                        z = true;
                        oooO0o3.OooO0O0(oooO0o3.SJowARcXwM() + 1);
                    } else {
                        z = false;
                    }
                }
            }
            eyd3OXAZgV.OooOOo(OooOOO0, this);
        } while (!z);
        return obj2;
    }

    public final int size() {
        return HISPj7KHQ7().cWbN6pumKk().size();
    }

    public final List subList(int i, int i2) {
        if (i >= 0 && i <= i2 && i2 <= size()) {
            return new C1077OooOo0O(this, i, i2);
        }
        oOOO0O0O.o00O0O.SJowARcXwM.Oooo00O("fromIndex or toIndex are out of bounds");
        throw null;
    }

    public final Object[] toArray() {
        return C8265SJowARcXwM.HISPj7KHQ7(this);
    }

    public final String toString() {
        OooOo00 oooOo00 = this.firstStateRecord;
        C8255OooO0o0.OooOO0O(oooOo00, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return "SnapshotStateList(value=" + ((OooO0o) eyd3OXAZgV.OooOO0O((OooO0o) oooOo00)).cWbN6pumKk() + ")@" + hashCode();
    }

    public final boolean addAll(Collection collection) {
        int SJowARcXwM;
        oOOO0O0O.o0ooOOo.DxDJysLV5r cWbN6pumKk;
        boolean z;
        oOOO0O0O.o000000.SJowARcXwM OooOOO0;
        do {
            synchronized (C1069OooO0oO.HISPj7KHQ7()) {
                OooOo00 oooOo00 = this.firstStateRecord;
                C8255OooO0o0.OooOO0O(oooOo00, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                OooO0o oooO0o = (OooO0o) eyd3OXAZgV.OooOO0O((OooO0o) oooOo00);
                SJowARcXwM = oooO0o.SJowARcXwM();
                cWbN6pumKk = oooO0o.cWbN6pumKk();
                Unit unit = Unit.INSTANCE;
            }
            C8255OooO0o0.OooOO0(cWbN6pumKk);
            oOOO0O0O.o0ooOOo.DxDJysLV5r addAll = cWbN6pumKk.addAll(collection);
            z = false;
            if (C8255OooO0o0.OooO0o(addAll, cWbN6pumKk)) {
                return false;
            }
            OooOo00 oooOo002 = this.firstStateRecord;
            C8255OooO0o0.OooOO0O(oooOo002, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            OooO0o oooO0o2 = (OooO0o) oooOo002;
            synchronized (eyd3OXAZgV.OooOOO()) {
                OooOOO0 = eyd3OXAZgV.OooOOO0();
                OooO0o oooO0o3 = (OooO0o) eyd3OXAZgV.OooOoo0(oooO0o2, this, OooOOO0);
                synchronized (C1069OooO0oO.HISPj7KHQ7()) {
                    if (oooO0o3.SJowARcXwM() == SJowARcXwM) {
                        oooO0o3.OooO00o(addAll);
                        oooO0o3.OooO0OO(oooO0o3.OyIbF7L6XB() + 1);
                        oooO0o3.OooO0O0(oooO0o3.SJowARcXwM() + 1);
                        z = true;
                    }
                }
            }
            eyd3OXAZgV.OooOOo(OooOOO0, this);
        } while (!z);
        return true;
    }

    public final ListIterator listIterator(int i) {
        return new OooOOO(this, i);
    }

    public final Object[] toArray(Object[] objArr) {
        return C8265SJowARcXwM.Wja3o2vx62(this, objArr);
    }

    public final void add(int i, Object obj) {
        int SJowARcXwM;
        oOOO0O0O.o0ooOOo.DxDJysLV5r cWbN6pumKk;
        oOOO0O0O.o000000.SJowARcXwM OooOOO0;
        boolean z;
        do {
            synchronized (C1069OooO0oO.HISPj7KHQ7()) {
                OooOo00 oooOo00 = this.firstStateRecord;
                C8255OooO0o0.OooOO0O(oooOo00, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                OooO0o oooO0o = (OooO0o) eyd3OXAZgV.OooOO0O((OooO0o) oooOo00);
                SJowARcXwM = oooO0o.SJowARcXwM();
                cWbN6pumKk = oooO0o.cWbN6pumKk();
                Unit unit = Unit.INSTANCE;
            }
            C8255OooO0o0.OooOO0(cWbN6pumKk);
            oOOO0O0O.o0ooOOo.DxDJysLV5r add = cWbN6pumKk.add(i, obj);
            if (!add.equals(cWbN6pumKk)) {
                OooOo00 oooOo002 = this.firstStateRecord;
                C8255OooO0o0.OooOO0O(oooOo002, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                OooO0o oooO0o2 = (OooO0o) oooOo002;
                synchronized (eyd3OXAZgV.OooOOO()) {
                    OooOOO0 = eyd3OXAZgV.OooOOO0();
                    OooO0o oooO0o3 = (OooO0o) eyd3OXAZgV.OooOoo0(oooO0o2, this, OooOOO0);
                    synchronized (C1069OooO0oO.HISPj7KHQ7()) {
                        if (oooO0o3.SJowARcXwM() == SJowARcXwM) {
                            oooO0o3.OooO00o(add);
                            z = true;
                            oooO0o3.OooO0OO(oooO0o3.OyIbF7L6XB() + 1);
                            oooO0o3.OooO0O0(oooO0o3.SJowARcXwM() + 1);
                        } else {
                            z = false;
                        }
                    }
                }
                eyd3OXAZgV.OooOOo(OooOOO0, this);
            } else {
                return;
            }
        } while (!z);
    }

    public final boolean remove(Object obj) {
        int SJowARcXwM;
        oOOO0O0O.o0ooOOo.DxDJysLV5r cWbN6pumKk;
        boolean z;
        oOOO0O0O.o000000.SJowARcXwM OooOOO0;
        do {
            synchronized (C1069OooO0oO.HISPj7KHQ7()) {
                OooOo00 oooOo00 = this.firstStateRecord;
                C8255OooO0o0.OooOO0O(oooOo00, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                OooO0o oooO0o = (OooO0o) eyd3OXAZgV.OooOO0O((OooO0o) oooOo00);
                SJowARcXwM = oooO0o.SJowARcXwM();
                cWbN6pumKk = oooO0o.cWbN6pumKk();
                Unit unit = Unit.INSTANCE;
            }
            C8255OooO0o0.OooOO0(cWbN6pumKk);
            HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) cWbN6pumKk;
            int indexOf = hISPj7KHQ7.indexOf(obj);
            oOOO0O0O.o0ooOOo.DxDJysLV5r dxDJysLV5r = hISPj7KHQ7;
            if (indexOf != -1) {
                dxDJysLV5r = hISPj7KHQ7.OyIbF7L6XB(indexOf);
            }
            z = false;
            if (C8255OooO0o0.OooO0o(dxDJysLV5r, cWbN6pumKk)) {
                return false;
            }
            OooOo00 oooOo002 = this.firstStateRecord;
            C8255OooO0o0.OooOO0O(oooOo002, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            OooO0o oooO0o2 = (OooO0o) oooOo002;
            synchronized (eyd3OXAZgV.OooOOO()) {
                OooOOO0 = eyd3OXAZgV.OooOOO0();
                OooO0o oooO0o3 = (OooO0o) eyd3OXAZgV.OooOoo0(oooO0o2, this, OooOOO0);
                synchronized (C1069OooO0oO.HISPj7KHQ7()) {
                    if (oooO0o3.SJowARcXwM() == SJowARcXwM) {
                        oooO0o3.OooO00o(dxDJysLV5r);
                        oooO0o3.OooO0OO(oooO0o3.OyIbF7L6XB() + 1);
                        oooO0o3.OooO0O0(oooO0o3.SJowARcXwM() + 1);
                        z = true;
                    }
                }
            }
            eyd3OXAZgV.OooOOo(OooOOO0, this);
        } while (!z);
        return true;
    }
}
