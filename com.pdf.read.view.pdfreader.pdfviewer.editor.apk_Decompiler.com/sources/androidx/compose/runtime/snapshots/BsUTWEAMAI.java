package androidx.compose.runtime.snapshots;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000000.C1071OooOO0o;
import oOOO0O0O.o000000.SJowARcXwM;
import oOOO0O0O.o000000.cWbN6pumKk;
import oOOO0O0O.o00oO0o.C3000OooO0O0;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class BsUTWEAMAI {
    private final Function2<Set<? extends Object>, SJowARcXwM, Unit> applyObserver = new SnapshotStateObserver$applyObserver$1(this);
    private oOOO0O0O.o000000.BsUTWEAMAI applyUnsubscribe;
    /* access modifiers changed from: private */
    public C1071OooOO0o currentMap;
    private long currentMapThreadId = -1;
    /* access modifiers changed from: private */
    public boolean isPaused;
    /* access modifiers changed from: private */
    public final oOOO0O0O.o0ooOO0.BsUTWEAMAI observedScopeMaps = new oOOO0O0O.o0ooOO0.BsUTWEAMAI(new C1071OooOO0o[16]);
    private final Function1<Function0<Unit>, Unit> onChangedExecutor;
    private final AtomicReference<Object> pendingChanges = new AtomicReference<>((Object) null);
    private final Function1<Object, Unit> readObserver = new SnapshotStateObserver$readObserver$1(this);
    /* access modifiers changed from: private */
    public boolean sendingNotifications;

    public BsUTWEAMAI(Function1 function1) {
        this.onChangedExecutor = function1;
    }

    public static final void HISPj7KHQ7(BsUTWEAMAI bsUTWEAMAI, Set set) {
        Object obj;
        while (true) {
            Object obj2 = bsUTWEAMAI.pendingChanges.get();
            if (obj2 == null) {
                obj = set;
            } else if (obj2 instanceof Set) {
                obj = OooOO0O.o00Ooo(obj2, set);
            } else if (obj2 instanceof List) {
                obj = OooOO0.o0000OOo(C8368OooOo0o.Oooo0o0(set), (Collection) obj2);
            } else {
                C3000OooO0O0.BsUTWEAMAI("Unexpected notification");
                throw null;
            }
            AtomicReference<Object> atomicReference = bsUTWEAMAI.pendingChanges;
            while (true) {
                if (!atomicReference.compareAndSet(obj2, obj)) {
                    if (atomicReference.get() != obj2) {
                    }
                } else {
                    return;
                }
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v0, resolved type: java.util.Set} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v1, resolved type: java.util.Set} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v6, resolved type: java.util.Set} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v8, resolved type: java.util.Set} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v10, resolved type: java.util.Set} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v11, resolved type: java.util.Set} */
    /* JADX WARNING: type inference failed for: r4v4, types: [java.util.List] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean Wja3o2vx62(androidx.compose.runtime.snapshots.BsUTWEAMAI r9) {
        /*
            r0 = 1
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r1 = r9.observedScopeMaps
            monitor-enter(r1)
            boolean r2 = r9.sendingNotifications     // Catch:{ all -> 0x008e }
            monitor-exit(r1)
            r1 = 0
            if (r2 == 0) goto L_0x000b
            goto L_0x0054
        L_0x000b:
            r2 = r1
        L_0x000c:
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r3 = r9.pendingChanges
            java.lang.Object r3 = r3.get()
            r4 = 0
            if (r3 != 0) goto L_0x0016
            goto L_0x0051
        L_0x0016:
            boolean r5 = r3 instanceof java.util.Set
            if (r5 == 0) goto L_0x0020
            r5 = r3
            java.util.Set r5 = (java.util.Set) r5
            r6 = r5
        L_0x001e:
            r5 = r4
            goto L_0x0048
        L_0x0020:
            boolean r5 = r3 instanceof java.util.List
            if (r5 == 0) goto L_0x0088
            r5 = r3
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r6 = r5.get(r1)
            java.util.Set r6 = (java.util.Set) r6
            int r7 = r5.size()
            r8 = 2
            if (r7 != r8) goto L_0x0039
            java.lang.Object r4 = r5.get(r0)
            goto L_0x001e
        L_0x0039:
            int r7 = r5.size()
            if (r7 <= r8) goto L_0x001e
            int r4 = r5.size()
            java.util.List r4 = r5.subList(r0, r4)
            goto L_0x001e
        L_0x0048:
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r7 = r9.pendingChanges
        L_0x004a:
            boolean r4 = r7.compareAndSet(r3, r5)
            if (r4 == 0) goto L_0x0081
            r4 = r6
        L_0x0051:
            if (r4 != 0) goto L_0x0055
            r1 = r2
        L_0x0054:
            return r1
        L_0x0055:
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r3 = r9.observedScopeMaps
            monitor-enter(r3)
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r5 = r9.observedScopeMaps     // Catch:{ all -> 0x0079 }
            int r6 = r5.OooO0Oo()     // Catch:{ all -> 0x0079 }
            if (r6 <= 0) goto L_0x007b
            java.lang.Object[] r5 = r5.OooO0OO()     // Catch:{ all -> 0x0079 }
            r7 = r1
        L_0x0065:
            r8 = r5[r7]     // Catch:{ all -> 0x0079 }
            oOOO0O0O.o000000.OooOO0o r8 = (oOOO0O0O.o000000.C1071OooOO0o) r8     // Catch:{ all -> 0x0079 }
            boolean r8 = r8.OyIbF7L6XB(r4)     // Catch:{ all -> 0x0079 }
            if (r8 != 0) goto L_0x0074
            if (r2 == 0) goto L_0x0072
            goto L_0x0074
        L_0x0072:
            r2 = r1
            goto L_0x0075
        L_0x0074:
            r2 = r0
        L_0x0075:
            int r7 = r7 + r0
            if (r7 < r6) goto L_0x0065
            goto L_0x007b
        L_0x0079:
            r9 = move-exception
            goto L_0x007f
        L_0x007b:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0079 }
            monitor-exit(r3)
            goto L_0x000c
        L_0x007f:
            monitor-exit(r3)
            throw r9
        L_0x0081:
            java.lang.Object r4 = r7.get()
            if (r4 == r3) goto L_0x004a
            goto L_0x000c
        L_0x0088:
            java.lang.String r9 = "Unexpected notification"
            oOOO0O0O.o00oO0o.C3000OooO0O0.BsUTWEAMAI(r9)
            throw r4
        L_0x008e:
            r9 = move-exception
            monitor-exit(r1)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.BsUTWEAMAI.Wja3o2vx62(androidx.compose.runtime.snapshots.BsUTWEAMAI):boolean");
    }

    public static final void cWbN6pumKk(BsUTWEAMAI bsUTWEAMAI) {
        bsUTWEAMAI.onChangedExecutor.invoke(new SnapshotStateObserver$sendNotifications$1(bsUTWEAMAI));
    }

    public final void OooO00o(Object obj) {
        synchronized (this.observedScopeMaps) {
            try {
                oOOO0O0O.o0ooOO0.BsUTWEAMAI bsUTWEAMAI = this.observedScopeMaps;
                int OooO0Oo = bsUTWEAMAI.OooO0Oo();
                int i = 0;
                for (int i2 = 0; i2 < OooO0Oo; i2++) {
                    C1071OooOO0o oooOO0o = (C1071OooOO0o) bsUTWEAMAI.OooO0OO()[i2];
                    oooOO0o.DxDJysLV5r(obj);
                    if (!oooOO0o.R7N8DF4OVS()) {
                        i++;
                    } else if (i > 0) {
                        bsUTWEAMAI.OooO0OO()[i2 - i] = bsUTWEAMAI.OooO0OO()[i2];
                    }
                }
                int i3 = OooO0Oo - i;
                C8179OooO0oO.o00O0O(i3, OooO0Oo, (Object) null, bsUTWEAMAI.OooO0OO());
                bsUTWEAMAI.OooOOOo(i3);
                Unit unit = Unit.INSTANCE;
            } finally {
            }
        }
    }

    public final void OooO0O0(Function1 function1) {
        synchronized (this.observedScopeMaps) {
            try {
                oOOO0O0O.o0ooOO0.BsUTWEAMAI bsUTWEAMAI = this.observedScopeMaps;
                int OooO0Oo = bsUTWEAMAI.OooO0Oo();
                int i = 0;
                for (int i2 = 0; i2 < OooO0Oo; i2++) {
                    C1071OooOO0o oooOO0o = (C1071OooOO0o) bsUTWEAMAI.OooO0OO()[i2];
                    oooOO0o.OooO0Oo(function1);
                    if (!oooOO0o.R7N8DF4OVS()) {
                        i++;
                    } else if (i > 0) {
                        bsUTWEAMAI.OooO0OO()[i2 - i] = bsUTWEAMAI.OooO0OO()[i2];
                    }
                }
                int i3 = OooO0Oo - i;
                C8179OooO0oO.o00O0O(i3, OooO0Oo, (Object) null, bsUTWEAMAI.OooO0OO());
                bsUTWEAMAI.OooOOOo(i3);
                Unit unit = Unit.INSTANCE;
            } finally {
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: java.lang.Object[]} */
    /* JADX WARNING: type inference failed for: r3v3 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o000000.C1071OooOO0o OooO0OO(kotlin.jvm.functions.Function1 r6) {
        /*
            r5 = this;
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r0 = r5.observedScopeMaps
            int r1 = r0.OooO0Oo()
            if (r1 <= 0) goto L_0x001d
            java.lang.Object[] r0 = r0.OooO0OO()
            r2 = 0
        L_0x000d:
            r3 = r0[r2]
            r4 = r3
            oOOO0O0O.o000000.OooOO0o r4 = (oOOO0O0O.o000000.C1071OooOO0o) r4
            kotlin.jvm.functions.Function1 r4 = r4.BsUTWEAMAI()
            if (r4 != r6) goto L_0x0019
            goto L_0x001e
        L_0x0019:
            int r2 = r2 + 1
            if (r2 < r1) goto L_0x000d
        L_0x001d:
            r3 = 0
        L_0x001e:
            oOOO0O0O.o000000.OooOO0o r3 = (oOOO0O0O.o000000.C1071OooOO0o) r3
            if (r3 != 0) goto L_0x0038
            oOOO0O0O.o000000.OooOO0o r0 = new oOOO0O0O.o000000.OooOO0o
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r6, r1)
            r1 = 1
            oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooO0OO(r1, r6)
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r0.<init>(r6)
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r6 = r5.observedScopeMaps
            r6.Wja3o2vx62(r0)
            return r0
        L_0x0038:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.BsUTWEAMAI.OooO0OO(kotlin.jvm.functions.Function1):oOOO0O0O.o000000.OooOO0o");
    }

    public final void OooO0Oo(Object obj, Function1 function1, Function0 function0) {
        C1071OooOO0o OooO0OO;
        synchronized (this.observedScopeMaps) {
            OooO0OO = OooO0OO(function1);
        }
        boolean z = this.isPaused;
        C1071OooOO0o oooOO0o = this.currentMap;
        long j = this.currentMapThreadId;
        if (j == -1 || j == Thread.currentThread().getId()) {
            try {
                this.isPaused = false;
                this.currentMap = OooO0OO;
                this.currentMapThreadId = Thread.currentThread().getId();
                OooO0OO.SJowARcXwM(obj, this.readObserver, function0);
            } finally {
                this.currentMap = oooOO0o;
                this.isPaused = z;
                this.currentMapThreadId = j;
            }
        } else {
            StringBuilder OooOO0o = C0810OooO0o.OooOO0o("Detected multithreaded access to SnapshotStateObserver: previousThreadId=", "), currentThread={id=", j);
            OooOO0o.append(Thread.currentThread().getId());
            OooOO0o.append(", name=");
            OooOO0o.append(Thread.currentThread().getName());
            OooOO0o.append("}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
            oOOO0O0O.o00O0O.SJowARcXwM.Oooo00O(OooOO0o.toString());
            throw null;
        }
    }

    public final void OooO0o() {
        oOOO0O0O.o000000.BsUTWEAMAI bsUTWEAMAI = this.applyUnsubscribe;
        if (bsUTWEAMAI != null) {
            bsUTWEAMAI.dispose();
        }
    }

    public final void OooO0o0() {
        Function2<Set<? extends Object>, SJowARcXwM, Unit> function2 = this.applyObserver;
        eyd3OXAZgV.OooO0oo(eyd3OXAZgV.emptyLambda);
        synchronized (eyd3OXAZgV.OooOOO()) {
            eyd3OXAZgV.applyObservers = OooOO0.o0000Oo0(function2, eyd3OXAZgV.applyObservers);
            Unit unit = Unit.INSTANCE;
        }
        this.applyUnsubscribe = new cWbN6pumKk(function2);
    }

    public final void OyIbF7L6XB() {
        synchronized (this.observedScopeMaps) {
            try {
                oOOO0O0O.o0ooOO0.BsUTWEAMAI bsUTWEAMAI = this.observedScopeMaps;
                int OooO0Oo = bsUTWEAMAI.OooO0Oo();
                if (OooO0Oo > 0) {
                    Object[] OooO0OO = bsUTWEAMAI.OooO0OO();
                    int i = 0;
                    do {
                        ((C1071OooOO0o) OooO0OO[i]).eyd3OXAZgV();
                        i++;
                    } while (i < OooO0Oo);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
