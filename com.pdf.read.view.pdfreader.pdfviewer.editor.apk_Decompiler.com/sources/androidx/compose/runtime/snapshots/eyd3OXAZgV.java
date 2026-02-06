package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.AtomicInt;
import androidx.compose.runtime.collection.HISPj7KHQ7;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OoooOo0.C0781OooOO0O;
import oOOO0O0O.o000000.C1073OooOOo;
import oOOO0O0O.o000000.C1078OooOo0o;
import oOOO0O0O.o000000.OooO0O0;
import oOOO0O0O.o000000.OooOOO0;
import oOOO0O0O.o000000.OooOo;
import oOOO0O0O.o000000.OooOo00;
import oOOO0O0O.o000000.SJowARcXwM;
import oOOO0O0O.o000000.Wja3o2vx62;
import oOOO0O0O.o00oO0o.o000000;
import oOOO0O0O.o00oO0o.o0000Ooo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class eyd3OXAZgV {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final int INVALID_SNAPSHOT = 0;
    /* access modifiers changed from: private */
    public static List<? extends Function2<? super Set<? extends Object>, ? super SJowARcXwM, Unit>> applyObservers;
    /* access modifiers changed from: private */
    public static final AtomicReference<HISPj7KHQ7> currentGlobalSnapshot;
    /* access modifiers changed from: private */
    public static final Function1<Wja3o2vx62, Unit> emptyLambda = SnapshotKt$emptyLambda$1.INSTANCE;
    private static final OooOOO0 extraStateObjects = new OooOOO0();
    /* access modifiers changed from: private */
    public static List<? extends Function1<Object, Unit>> globalWriteObservers;
    private static final Object lock = new Object();
    /* access modifiers changed from: private */
    public static int nextSnapshotId;
    /* access modifiers changed from: private */
    public static Wja3o2vx62 openSnapshots;
    private static AtomicInt pendingApplyObserverCount = new AtomicInt(0);
    private static final OooO0O0 pinningTable = new OooO0O0();
    private static final SJowARcXwM snapshotInitializer;
    /* access modifiers changed from: private */
    public static final o000000 threadSnapshot = new o000000();

    static {
        openSnapshots = Wja3o2vx62.EMPTY;
        nextSnapshotId = 2;
        EmptyList emptyList = EmptyList.INSTANCE;
        applyObservers = emptyList;
        globalWriteObservers = emptyList;
        int i = nextSnapshotId;
        nextSnapshotId = i + 1;
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(i, Wja3o2vx62.EMPTY);
        openSnapshots = openSnapshots.OooO0o0(hISPj7KHQ7.R7N8DF4OVS());
        AtomicReference<HISPj7KHQ7> atomicReference = new AtomicReference<>(hISPj7KHQ7);
        currentGlobalSnapshot = atomicReference;
        snapshotInitializer = atomicReference.get();
    }

    public static final void HISPj7KHQ7() {
        OooO0oo(SnapshotKt$advanceGlobalSnapshot$3.INSTANCE);
    }

    public static final void OooO() {
        OooOOO0 oooOOO0 = extraStateObjects;
        int eyd3OXAZgV = oooOOO0.eyd3OXAZgV();
        int i = 0;
        int i2 = 0;
        while (true) {
            Object obj = null;
            if (i >= eyd3OXAZgV) {
                break;
            }
            o0000Ooo o0000ooo = oooOOO0.DxDJysLV5r()[i];
            if (o0000ooo != null) {
                obj = o0000ooo.get();
            }
            if (obj != null && !(!OooOo00((C1073OooOOo) obj))) {
                if (i2 != i) {
                    oooOOO0.DxDJysLV5r()[i2] = o0000ooo;
                    oooOOO0.Wja3o2vx62()[i2] = oooOOO0.Wja3o2vx62()[i];
                }
                i2++;
            }
            i++;
        }
        for (int i3 = i2; i3 < eyd3OXAZgV; i3++) {
            oooOOO0.DxDJysLV5r()[i3] = null;
            oooOOO0.Wja3o2vx62()[i3] = 0;
        }
        if (i2 != eyd3OXAZgV) {
            oooOOO0.BsUTWEAMAI(i2);
        }
    }

    public static final HashMap OooO00o(Wja3o2vx62 wja3o2vx62, Wja3o2vx62 wja3o2vx622, Wja3o2vx62 wja3o2vx623) {
        int i;
        long[] jArr;
        int i2;
        long[] jArr2;
        int i3;
        OooOo00 OooOo0o;
        C0781OooOO0O OooOo0 = wja3o2vx622.OooOo0();
        int R7N8DF4OVS = wja3o2vx62.R7N8DF4OVS();
        if (OooOo0 != null) {
            Wja3o2vx62 OooO0Oo = wja3o2vx622.cWbN6pumKk().OooO0o0(wja3o2vx622.R7N8DF4OVS()).OooO0Oo(wja3o2vx622.OooOo0O());
            Object[] objArr = OooOo0.Wja3o2vx62;
            long[] jArr3 = OooOo0.HISPj7KHQ7;
            int length = jArr3.length - 2;
            if (length < 0) {
                return null;
            }
            int i4 = 0;
            HashMap hashMap = null;
            loop0:
            while (true) {
                long j = jArr3[i4];
                if ((((~j) << 7) & j & -9187201950435737472L) != -9187201950435737472L) {
                    int i5 = 8;
                    int i6 = 8 - ((~(i4 - length)) >>> 31);
                    int i7 = 0;
                    while (i7 < i6) {
                        if ((255 & j) < 128) {
                            C1073OooOOo oooOOo = (C1073OooOOo) objArr[(i4 << 3) + i7];
                            OooOo00 BsUTWEAMAI = oooOOo.BsUTWEAMAI();
                            OooOo00 OooOo0o2 = OooOo0o(BsUTWEAMAI, R7N8DF4OVS, wja3o2vx623);
                            if (OooOo0o2 == null || (OooOo0o = OooOo0o(BsUTWEAMAI, R7N8DF4OVS, OooO0Oo)) == null || OooOo0o2.equals(OooOo0o)) {
                                jArr2 = jArr3;
                                i2 = R7N8DF4OVS;
                            } else {
                                jArr2 = jArr3;
                                i2 = R7N8DF4OVS;
                                OooOo00 OooOo0o3 = OooOo0o(BsUTWEAMAI, wja3o2vx622.R7N8DF4OVS(), wja3o2vx622.cWbN6pumKk());
                                if (OooOo0o3 != null) {
                                    OooOo00 cWbN6pumKk = oooOOo.cWbN6pumKk(OooOo0o, OooOo0o2, OooOo0o3);
                                    if (cWbN6pumKk == null) {
                                        break loop0;
                                    }
                                    if (hashMap == null) {
                                        hashMap = new HashMap();
                                    }
                                    hashMap.put(OooOo0o2, cWbN6pumKk);
                                    hashMap = hashMap;
                                } else {
                                    OooOo0O();
                                    throw null;
                                }
                            }
                            i3 = 8;
                        } else {
                            Wja3o2vx62 wja3o2vx624 = wja3o2vx623;
                            jArr2 = jArr3;
                            i2 = R7N8DF4OVS;
                            i3 = i5;
                        }
                        j >>= i3;
                        i7++;
                        i5 = i3;
                        jArr3 = jArr2;
                        R7N8DF4OVS = i2;
                    }
                    Wja3o2vx62 wja3o2vx625 = wja3o2vx623;
                    jArr = jArr3;
                    i = R7N8DF4OVS;
                    if (i6 != i5) {
                        break;
                    }
                } else {
                    Wja3o2vx62 wja3o2vx626 = wja3o2vx623;
                    jArr = jArr3;
                    i = R7N8DF4OVS;
                }
                if (i4 == length) {
                    break;
                }
                i4++;
                jArr3 = jArr;
                R7N8DF4OVS = i;
            }
            return hashMap;
        }
        return null;
    }

    public static final void OooO0o(SJowARcXwM sJowARcXwM) {
        int Wja3o2vx62;
        if (!openSnapshots.OooO0O0(sJowARcXwM.R7N8DF4OVS())) {
            StringBuilder sb = new StringBuilder("Snapshot is not open: id=");
            sb.append(sJowARcXwM.R7N8DF4OVS());
            sb.append(", disposed=");
            sb.append(sJowARcXwM.BsUTWEAMAI());
            sb.append(", applied=");
            Wja3o2vx62 wja3o2vx62 = sJowARcXwM instanceof Wja3o2vx62 ? (Wja3o2vx62) sJowARcXwM : null;
            sb.append(wja3o2vx62 != null ? Boolean.valueOf(wja3o2vx62.OooOo00()) : "read-only");
            sb.append(", lowestPin=");
            synchronized (lock) {
                Wja3o2vx62 = pinningTable.Wja3o2vx62(-1);
            }
            sb.append(Wja3o2vx62);
            throw new IllegalStateException(sb.toString().toString());
        }
    }

    public static final Wja3o2vx62 OooO0oO(Wja3o2vx62 wja3o2vx62, int i, int i2) {
        while (i < i2) {
            wja3o2vx62 = wja3o2vx62.OooO0o0(i);
            i++;
        }
        return wja3o2vx62;
    }

    public static final Object OooO0oo(Function1 function1) {
        HISPj7KHQ7 hISPj7KHQ7;
        C0781OooOO0O OooOo0;
        Object OooOoO;
        SJowARcXwM sJowARcXwM = snapshotInitializer;
        C8255OooO0o0.OooOO0O(sJowARcXwM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.GlobalSnapshot");
        HISPj7KHQ7 hISPj7KHQ72 = (HISPj7KHQ7) sJowARcXwM;
        synchronized (lock) {
            try {
                hISPj7KHQ7 = currentGlobalSnapshot.get();
                OooOo0 = hISPj7KHQ7.OooOo0();
                if (OooOo0 != null) {
                    pendingApplyObserverCount.add(1);
                }
                OooOoO = OooOoO(hISPj7KHQ7, function1);
            } finally {
            }
        }
        if (OooOo0 != null) {
            try {
                List<? extends Function2<? super Set<? extends Object>, ? super SJowARcXwM, Unit>> list = applyObservers;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ((Function2) list.get(i)).invoke(new HISPj7KHQ7(OooOo0), hISPj7KHQ7);
                }
            } finally {
                pendingApplyObserverCount.add(-1);
            }
        }
        synchronized (lock) {
            try {
                OooO();
                if (OooOo0 != null) {
                    Object[] objArr = OooOo0.Wja3o2vx62;
                    long[] jArr = OooOo0.HISPj7KHQ7;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i2 = 0;
                        while (true) {
                            long j = jArr[i2];
                            if ((((~j) << 7) & j & -9187201950435737472L) != -9187201950435737472L) {
                                int i3 = 8 - ((~(i2 - length)) >>> 31);
                                for (int i4 = 0; i4 < i3; i4++) {
                                    if ((255 & j) < 128) {
                                        OooOo0((C1073OooOOo) objArr[(i2 << 3) + i4]);
                                    }
                                    j >>= 8;
                                }
                                if (i3 != 8) {
                                    break;
                                }
                            }
                            if (i2 == length) {
                                break;
                            }
                            i2++;
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                }
            } finally {
            }
        }
        return OooOoO;
    }

    public static final SJowARcXwM OooOO0(SJowARcXwM sJowARcXwM, Function1 function1, boolean z) {
        boolean z2 = sJowARcXwM instanceof Wja3o2vx62;
        if (!z2 && sJowARcXwM != null) {
            return new OooOo(sJowARcXwM, function1, z);
        }
        return new C1078OooOo0o(z2 ? (Wja3o2vx62) sJowARcXwM : null, function1, (Function1) null, false, z);
    }

    public static final OooOo00 OooOO0O(OooOo00 oooOo00) {
        OooOo00 OooOo0o;
        SJowARcXwM OooOOO0 = OooOOO0();
        OooOo00 OooOo0o2 = OooOo0o(oooOo00, OooOOO0.R7N8DF4OVS(), OooOOO0.cWbN6pumKk());
        if (OooOo0o2 != null) {
            return OooOo0o2;
        }
        synchronized (lock) {
            SJowARcXwM OooOOO02 = OooOOO0();
            OooOo0o = OooOo0o(oooOo00, OooOOO02.R7N8DF4OVS(), OooOOO02.cWbN6pumKk());
        }
        if (OooOo0o != null) {
            return OooOo0o;
        }
        OooOo0O();
        throw null;
    }

    public static final OooOo00 OooOO0o(OooOo00 oooOo00, SJowARcXwM sJowARcXwM) {
        OooOo00 OooOo0o = OooOo0o(oooOo00, sJowARcXwM.R7N8DF4OVS(), sJowARcXwM.cWbN6pumKk());
        if (OooOo0o != null) {
            return OooOo0o;
        }
        OooOo0O();
        throw null;
    }

    public static final Object OooOOO() {
        return lock;
    }

    public static final SJowARcXwM OooOOO0() {
        SJowARcXwM sJowARcXwM = (SJowARcXwM) threadSnapshot.HISPj7KHQ7();
        return sJowARcXwM == null ? currentGlobalSnapshot.get() : sJowARcXwM;
    }

    public static final Function1 OooOOOO(Function1 function1, Function1 function12, boolean z) {
        if (!z) {
            function12 = null;
        }
        return (function1 == null || function12 == null || function1 == function12) ? function1 == null ? function12 : function1 : new SnapshotKt$mergedReadObserver$1(function1, function12);
    }

    public static final OooOo00 OooOOOo(OooOo00 oooOo00, C1073OooOOo oooOOo) {
        OooOo00 BsUTWEAMAI = oooOOo.BsUTWEAMAI();
        int Wja3o2vx62 = pinningTable.Wja3o2vx62(nextSnapshotId) - 1;
        Wja3o2vx62 DxDJysLV5r = Wja3o2vx62.EMPTY;
        OooOo00 oooOo002 = null;
        OooOo00 oooOo003 = null;
        while (true) {
            if (BsUTWEAMAI != null) {
                if (BsUTWEAMAI.DxDJysLV5r() == 0) {
                    break;
                }
                int DxDJysLV5r2 = BsUTWEAMAI.DxDJysLV5r();
                if (DxDJysLV5r2 != 0 && DxDJysLV5r2 <= Wja3o2vx62 && !DxDJysLV5r.OooO0O0(DxDJysLV5r2)) {
                    if (oooOo003 == null) {
                        oooOo003 = BsUTWEAMAI;
                    } else if (BsUTWEAMAI.DxDJysLV5r() >= oooOo003.DxDJysLV5r()) {
                        oooOo002 = oooOo003;
                    }
                }
                BsUTWEAMAI = BsUTWEAMAI.eyd3OXAZgV();
            } else {
                break;
            }
        }
        oooOo002 = BsUTWEAMAI;
        if (oooOo002 != null) {
            oooOo002.R7N8DF4OVS(Integer.MAX_VALUE);
            return oooOo002;
        }
        OooOo00 Wja3o2vx622 = oooOo00.Wja3o2vx62();
        Wja3o2vx622.R7N8DF4OVS(Integer.MAX_VALUE);
        Wja3o2vx622.BsUTWEAMAI(oooOOo.BsUTWEAMAI());
        oooOOo.R7N8DF4OVS(Wja3o2vx622);
        return Wja3o2vx622;
    }

    public static final void OooOOo(SJowARcXwM sJowARcXwM, C1073OooOOo oooOOo) {
        sJowARcXwM.OooOOO(sJowARcXwM.OooO00o() + 1);
        Function1 OooO0O0 = sJowARcXwM.OooO0O0();
        if (OooO0O0 != null) {
            OooO0O0.invoke(oooOOo);
        }
    }

    public static final OooOo00 OooOOo0(OooOo00 oooOo00, C1073OooOOo oooOOo, SJowARcXwM sJowARcXwM) {
        OooOo00 OooOOOo;
        synchronized (lock) {
            OooOOOo = OooOOOo(oooOo00, oooOOo);
            OooOOOo.HISPj7KHQ7(oooOo00);
            OooOOOo.R7N8DF4OVS(sJowARcXwM.R7N8DF4OVS());
        }
        return OooOOOo;
    }

    public static final OooOo00 OooOOoo(OooOo00 oooOo00, C1073OooOOo oooOOo, SJowARcXwM sJowARcXwM, OooOo00 oooOo002) {
        OooOo00 OooOOOo;
        if (sJowARcXwM.OyIbF7L6XB()) {
            sJowARcXwM.OooO0oO(oooOOo);
        }
        int R7N8DF4OVS = sJowARcXwM.R7N8DF4OVS();
        if (oooOo002.DxDJysLV5r() == R7N8DF4OVS) {
            return oooOo002;
        }
        synchronized (lock) {
            OooOOOo = OooOOOo(oooOo00, oooOOo);
        }
        OooOOOo.R7N8DF4OVS(R7N8DF4OVS);
        if (oooOo002.DxDJysLV5r() != 1) {
            sJowARcXwM.OooO0oO(oooOOo);
        }
        return OooOOOo;
    }

    public static final OooOo00 OooOo(OooOo00 oooOo00, C1073OooOOo oooOOo) {
        OooOo00 OooOo0o;
        SJowARcXwM OooOOO0 = OooOOO0();
        Function1 SJowARcXwM = OooOOO0.SJowARcXwM();
        if (SJowARcXwM != null) {
            SJowARcXwM.invoke(oooOOo);
        }
        OooOo00 OooOo0o2 = OooOo0o(oooOo00, OooOOO0.R7N8DF4OVS(), OooOOO0.cWbN6pumKk());
        if (OooOo0o2 != null) {
            return OooOo0o2;
        }
        synchronized (lock) {
            SJowARcXwM OooOOO02 = OooOOO0();
            OooOo00 BsUTWEAMAI = oooOOo.BsUTWEAMAI();
            C8255OooO0o0.OooOO0O(BsUTWEAMAI, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable$lambda$9");
            OooOo0o = OooOo0o(BsUTWEAMAI, OooOOO02.R7N8DF4OVS(), OooOOO02.cWbN6pumKk());
            if (OooOo0o == null) {
                OooOo0O();
                throw null;
            }
        }
        return OooOo0o;
    }

    public static final void OooOo0(C1073OooOOo oooOOo) {
        if (OooOo00(oooOOo)) {
            extraStateObjects.HISPj7KHQ7(oooOOo);
        }
    }

    public static final boolean OooOo00(C1073OooOOo oooOOo) {
        OooOo00 oooOo00;
        int Wja3o2vx62 = pinningTable.Wja3o2vx62(nextSnapshotId);
        OooOo00 oooOo002 = null;
        OooOo00 oooOo003 = null;
        int i = 0;
        for (OooOo00 BsUTWEAMAI = oooOOo.BsUTWEAMAI(); BsUTWEAMAI != null; BsUTWEAMAI = BsUTWEAMAI.eyd3OXAZgV()) {
            int DxDJysLV5r = BsUTWEAMAI.DxDJysLV5r();
            if (DxDJysLV5r != 0) {
                if (DxDJysLV5r >= Wja3o2vx62) {
                    i++;
                } else if (oooOo002 == null) {
                    i++;
                    oooOo002 = BsUTWEAMAI;
                } else {
                    if (BsUTWEAMAI.DxDJysLV5r() < oooOo002.DxDJysLV5r()) {
                        oooOo00 = oooOo002;
                        oooOo002 = BsUTWEAMAI;
                    } else {
                        oooOo00 = BsUTWEAMAI;
                    }
                    if (oooOo003 == null) {
                        oooOo003 = oooOOo.BsUTWEAMAI();
                        OooOo00 oooOo004 = oooOo003;
                        while (true) {
                            if (oooOo003 == null) {
                                oooOo003 = oooOo004;
                                break;
                            } else if (oooOo003.DxDJysLV5r() >= Wja3o2vx62) {
                                break;
                            } else {
                                if (oooOo004.DxDJysLV5r() < oooOo003.DxDJysLV5r()) {
                                    oooOo004 = oooOo003;
                                }
                                oooOo003 = oooOo003.eyd3OXAZgV();
                            }
                        }
                    }
                    oooOo002.R7N8DF4OVS(0);
                    oooOo002.HISPj7KHQ7(oooOo003);
                    oooOo002 = oooOo00;
                }
            }
        }
        return i > 1;
    }

    public static final void OooOo0O() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied".toString());
    }

    public static final OooOo00 OooOo0o(OooOo00 oooOo00, int i, Wja3o2vx62 wja3o2vx62) {
        OooOo00 oooOo002 = null;
        while (oooOo00 != null) {
            int DxDJysLV5r = oooOo00.DxDJysLV5r();
            if (DxDJysLV5r != 0 && DxDJysLV5r <= i && !wja3o2vx62.OooO0O0(DxDJysLV5r) && (oooOo002 == null || oooOo002.DxDJysLV5r() < oooOo00.DxDJysLV5r())) {
                oooOo002 = oooOo00;
            }
            oooOo00 = oooOo00.eyd3OXAZgV();
        }
        if (oooOo002 != null) {
            return oooOo002;
        }
        return null;
    }

    public static final Object OooOoO(SJowARcXwM sJowARcXwM, Function1 function1) {
        Object invoke = function1.invoke(openSnapshots.OooO00o(sJowARcXwM.R7N8DF4OVS()));
        synchronized (lock) {
            int i = nextSnapshotId;
            nextSnapshotId = i + 1;
            Wja3o2vx62 OooO00o = openSnapshots.OooO00o(sJowARcXwM.R7N8DF4OVS());
            openSnapshots = OooO00o;
            currentGlobalSnapshot.set(new HISPj7KHQ7(i, OooO00o));
            sJowARcXwM.DxDJysLV5r();
            openSnapshots = openSnapshots.OooO0o0(i);
            Unit unit = Unit.INSTANCE;
        }
        return invoke;
    }

    public static final void OooOoO0(int i) {
        pinningTable.eyd3OXAZgV(i);
    }

    public static final int OooOoOO(int i, Wja3o2vx62 wja3o2vx62) {
        int HISPj7KHQ72;
        int OooO0OO = wja3o2vx62.OooO0OO(i);
        synchronized (lock) {
            HISPj7KHQ72 = pinningTable.HISPj7KHQ7(OooO0OO);
        }
        return HISPj7KHQ72;
    }

    public static final OooOo00 OooOoo0(OooOo00 oooOo00, C1073OooOOo oooOOo, SJowARcXwM sJowARcXwM) {
        OooOo00 OooOo0o;
        if (sJowARcXwM.OyIbF7L6XB()) {
            sJowARcXwM.OooO0oO(oooOOo);
        }
        int R7N8DF4OVS = sJowARcXwM.R7N8DF4OVS();
        OooOo00 OooOo0o2 = OooOo0o(oooOo00, R7N8DF4OVS, sJowARcXwM.cWbN6pumKk());
        if (OooOo0o2 == null) {
            OooOo0O();
            throw null;
        } else if (OooOo0o2.DxDJysLV5r() == sJowARcXwM.R7N8DF4OVS()) {
            return OooOo0o2;
        } else {
            synchronized (lock) {
                OooOo0o = OooOo0o(oooOOo.BsUTWEAMAI(), R7N8DF4OVS, sJowARcXwM.cWbN6pumKk());
                if (OooOo0o == null) {
                    OooOo0O();
                    throw null;
                } else if (OooOo0o.DxDJysLV5r() != R7N8DF4OVS) {
                    OooOo00 OooOOOo = OooOOOo(OooOo0o, oooOOo);
                    OooOOOo.HISPj7KHQ7(OooOo0o);
                    OooOOOo.R7N8DF4OVS(sJowARcXwM.R7N8DF4OVS());
                    OooOo0o = OooOOOo;
                }
            }
            if (OooOo0o2.DxDJysLV5r() != 1) {
                sJowARcXwM.OooO0oO(oooOOo);
            }
            return OooOo0o;
        }
    }

    public static final Function1 OyIbF7L6XB(Function1 function1, Function1 function12) {
        return (function1 == null || function12 == null || function1 == function12) ? function1 == null ? function12 : function1 : new SnapshotKt$mergedWriteObserver$1(function1, function12);
    }
}
