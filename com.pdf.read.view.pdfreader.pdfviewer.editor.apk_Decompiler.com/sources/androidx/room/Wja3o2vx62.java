package androidx.room;

import android.content.Context;
import android.content.Intent;
import androidx.room.support.HISPj7KHQ7;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o00OoOO0.C2467OooO0Oo;
import oOOO0O0O.o00OoOO0.C2468OooO0o0;
import oOOO0O0O.o00OoOO0.C2470OooO0oo;
import oOOO0O0O.o00OoOO0.OooO0o;
import oOOO0O0O.o00OoOO0.OooOO0;
import oOOO0O0O.o00OoOO0.OooOOO;
import oOOO0O0O.o00OoOOo.C2509HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class Wja3o2vx62 {
    private HISPj7KHQ7 autoCloser;
    private final BsUTWEAMAI database;
    /* access modifiers changed from: private */
    public final OooO00o implementation;
    private final C2467OooO0Oo invalidationLiveDataContainer;
    private OooOO0 multiInstanceInvalidationClient;
    private Intent multiInstanceInvalidationIntent;
    private final Map<OooO0o, OooOOO> observerMap = new LinkedHashMap();
    private final ReentrantLock observerMapLock = new ReentrantLock();
    /* access modifiers changed from: private */
    public final Function0<Unit> onRefreshCompleted = new C2468OooO0o0(this, 1);
    /* access modifiers changed from: private */
    public final Function0<Unit> onRefreshScheduled = new C2468OooO0o0(this, 0);
    private final Map<String, String> shadowTablesMap;
    private final String[] tableNames;
    private final Object trackerLock;
    private final Map<String, Set<String>> viewTables;

    public Wja3o2vx62(BsUTWEAMAI bsUTWEAMAI, HashMap hashMap, HashMap hashMap2, String... strArr) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "database");
        this.database = bsUTWEAMAI;
        this.shadowTablesMap = hashMap;
        this.viewTables = hashMap2;
        this.tableNames = strArr;
        OooO00o oooO00o = new OooO00o(bsUTWEAMAI, hashMap, hashMap2, strArr, bsUTWEAMAI.OooOOO0(), new InvalidationTracker$implementation$1(this));
        this.implementation = oooO00o;
        this.invalidationLiveDataContainer = new C2467OooO0Oo(bsUTWEAMAI);
        this.trackerLock = new Object();
        oooO00o.OooO0o0(new C2468OooO0o0(this, 2));
    }

    public static Unit HISPj7KHQ7(Wja3o2vx62 wja3o2vx62) {
        HISPj7KHQ7 hISPj7KHQ7 = wja3o2vx62.autoCloser;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.DxDJysLV5r();
        }
        return Unit.INSTANCE;
    }

    public static final void SJowARcXwM(Wja3o2vx62 wja3o2vx62) {
        ReentrantLock reentrantLock;
        synchronized (wja3o2vx62.trackerLock) {
            try {
                OooOO0 oooOO0 = wja3o2vx62.multiInstanceInvalidationClient;
                if (oooOO0 != null) {
                    reentrantLock = wja3o2vx62.observerMapLock;
                    reentrantLock.lock();
                    List o0000oo0 = oOOO0O0O.oO0oO0.OooOO0.o0000oo0(wja3o2vx62.observerMap.keySet());
                    reentrantLock.unlock();
                    ArrayList arrayList = new ArrayList();
                    for (Object next : o0000oo0) {
                        OooO0o oooO0o = (OooO0o) next;
                        oooO0o.getClass();
                        if (!(oooO0o instanceof C2470OooO0oo)) {
                            arrayList.add(next);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        oooOO0.OooO00o();
                    }
                }
                wja3o2vx62.implementation.OooO0Oo();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean Wja3o2vx62(Wja3o2vx62 wja3o2vx62) {
        return !wja3o2vx62.database.OooOOO() || wja3o2vx62.database.OooOOoo();
    }

    /* JADX INFO: finally extract failed */
    public static final void cWbN6pumKk(Wja3o2vx62 wja3o2vx62, Set set) {
        ReentrantLock reentrantLock = wja3o2vx62.observerMapLock;
        reentrantLock.lock();
        try {
            List<OooOOO> o0000oo0 = oOOO0O0O.oO0oO0.OooOO0.o0000oo0(wja3o2vx62.observerMap.values());
            reentrantLock.unlock();
            for (OooOOO eyd3OXAZgV : o0000oo0) {
                eyd3OXAZgV.eyd3OXAZgV(set);
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static Unit eyd3OXAZgV(Wja3o2vx62 wja3o2vx62) {
        HISPj7KHQ7 hISPj7KHQ7 = wja3o2vx62.autoCloser;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.cWbN6pumKk();
        }
        return Unit.INSTANCE;
    }

    public final void OooO(HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "autoCloser");
        this.autoCloser = hISPj7KHQ7;
        hISPj7KHQ7.OooO00o(new InvalidationTracker$setAutoCloser$1(this));
    }

    public final BsUTWEAMAI OooO00o() {
        return this.database;
    }

    public final String[] OooO0O0() {
        return this.tableNames;
    }

    public final void OooO0OO(Context context, String str, Intent intent) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "name");
        C8255OooO0o0.OooOOO0(intent, "serviceIntent");
        this.multiInstanceInvalidationIntent = intent;
        this.multiInstanceInvalidationClient = new OooOO0(context, str, this);
    }

    public final void OooO0Oo(C2509HISPj7KHQ7 hISPj7KHQ7) {
        this.implementation.cWbN6pumKk(hISPj7KHQ7);
        synchronized (this.trackerLock) {
            try {
                OooOO0 oooOO0 = this.multiInstanceInvalidationClient;
                if (oooOO0 != null) {
                    Intent intent = this.multiInstanceInvalidationIntent;
                    if (intent != null) {
                        oooOO0.OyIbF7L6XB(intent);
                        Unit unit = Unit.INSTANCE;
                    } else {
                        throw new IllegalStateException("Required value was null.".toString());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void OooO0o() {
        this.implementation.OooO0OO(this.onRefreshScheduled, this.onRefreshCompleted);
    }

    /* JADX INFO: finally extract failed */
    public final void OooO0o0(Set set) {
        C8255OooO0o0.OooOOO0(set, "tables");
        ReentrantLock reentrantLock = this.observerMapLock;
        reentrantLock.lock();
        try {
            List<OooOOO> o0000oo0 = oOOO0O0O.oO0oO0.OooOO0.o0000oo0(this.observerMap.values());
            reentrantLock.unlock();
            for (OooOOO oooOOO : o0000oo0) {
                OooO0o HISPj7KHQ7 = oooOOO.HISPj7KHQ7();
                HISPj7KHQ7.getClass();
                if (!(HISPj7KHQ7 instanceof C2470OooO0oo)) {
                    oooOOO.DxDJysLV5r(set);
                }
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void OooO0oO() {
        this.implementation.OooO0OO(this.onRefreshScheduled, this.onRefreshCompleted);
    }

    public final void OooO0oo(OooO0o oooO0o) {
        C8255OooO0o0.OooOOO0(oooO0o, "observer");
        ReentrantLock reentrantLock = this.observerMapLock;
        reentrantLock.lock();
        try {
            OooOOO remove = this.observerMap.remove(oooO0o);
            if (remove != null && this.implementation.OooO00o(remove.Wja3o2vx62())) {
                androidx.room.coroutines.HISPj7KHQ7.HISPj7KHQ7(new InvalidationTracker$removeObserver$1(this, (C9872eyd3OXAZgV<? super InvalidationTracker$removeObserver$1>) null));
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void OooOO0() {
        OooOO0 oooOO0 = this.multiInstanceInvalidationClient;
        if (oooOO0 != null) {
            oooOO0.OooO00o();
        }
    }

    public final Object OooOO0O(C9872eyd3OXAZgV eyd3oxazgv) {
        if (this.database.OooOOO() && !this.database.OooOOoo()) {
            return Unit.INSTANCE;
        }
        Object OooO0o = this.implementation.OooO0o(eyd3oxazgv);
        return OooO0o == CoroutineSingletons.COROUTINE_SUSPENDED ? OooO0o : Unit.INSTANCE;
    }

    public final boolean OyIbF7L6XB(OooO0o oooO0o) {
        Pair OooO0oO = this.implementation.OooO0oO(oooO0o.HISPj7KHQ7());
        int[] iArr = (int[]) OooO0oO.component2();
        OooOOO oooOOO = new OooOOO(oooO0o, iArr, (String[]) OooO0oO.component1());
        ReentrantLock reentrantLock = this.observerMapLock;
        reentrantLock.lock();
        try {
            return (this.observerMap.containsKey(oooO0o) ? (OooOOO) kotlin.collections.HISPj7KHQ7.R7N8DF4OVS(oooO0o, this.observerMap) : this.observerMap.put(oooO0o, oooOOO)) == null && this.implementation.OyIbF7L6XB(iArr);
        } finally {
            reentrantLock.unlock();
        }
    }
}
