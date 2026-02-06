package androidx.compose.runtime;

import android.util.Log;
import androidx.compose.runtime.collection.HISPj7KHQ7;
import androidx.compose.runtime.snapshots.eyd3OXAZgV;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.OyIbF7L6XB;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.OoooOo0.C0781OooOO0O;
import oOOO0O0O.o000000.SJowARcXwM;
import oOOO0O0O.o00oO0o.C3002OooO0Oo;
import oOOO0O0O.o00oO0o.C3005OooO0oO;
import oOOO0O0O.o00oO0o.C3013OooOOOo;
import oOOO0O0O.o00oO0o.C3032Oooo0O0;
import oOOO0O0O.o00oO0o.C3033Oooo0OO;
import oOOO0O0O.o00oO0o.C3035Oooo0o0;
import oOOO0O0O.o00oO0o.C3050OooooO0;
import oOOO0O0O.o00oO0o.C3051OooooOO;
import oOOO0O0O.o0OO00O.Wja3o2vx62;
import oOOO0O0O.o0ooOO0.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOOoo.C8311OooO0O0;
import oOOO0O0O.oO0oOOoo.C8315OooO0o0;
import oOOO0O0O.oO0oOoO0.C8346OooO00o;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oO0oOoO0.C8355OooOO0O;
import oOOO0O0O.oO0oOoO0.C8362OooOOo0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oOoO0.C8397Ooooo00;
import oOOO0O0O.oO0oOoo0.C8491OoooOO0;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: androidx.compose.runtime.OooO0o0  reason: case insensitive filesystem */
public final class C0347OooO0o0 extends C3002OooO0Oo {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final AtomicReference<Boolean> _hotReloadEnabled = new AtomicReference<>(Boolean.FALSE);
    /* access modifiers changed from: private */
    public static final C8491OoooOO0 _runningRecomposers = C8503Oooooo0.HISPj7KHQ7(Wja3o2vx62.EMPTY);
    private final List<C3013OooOOOo> _knownCompositions = new ArrayList();
    private List<? extends C3013OooOOOo> _knownCompositionsCache;
    /* access modifiers changed from: private */
    public final C8491OoooOO0 _state = C8503Oooooo0.HISPj7KHQ7(Recomposer$State.Inactive);
    /* access modifiers changed from: private */
    public final Wja3o2vx62 broadcastFrameClock;
    /* access modifiers changed from: private */
    public long changeCount;
    /* access modifiers changed from: private */
    public Throwable closeCause;
    /* access modifiers changed from: private */
    public final BsUTWEAMAI compositionInvalidations = new BsUTWEAMAI(new C3013OooOOOo[16]);
    private final Map<C3035Oooo0o0, C3033Oooo0OO> compositionValueStatesAvailable = new LinkedHashMap();
    /* access modifiers changed from: private */
    public final List<C3035Oooo0o0> compositionValuesAwaitingInsert = new ArrayList();
    private final Map<C3032Oooo0O0, List<C3035Oooo0o0>> compositionValuesRemoved = new LinkedHashMap();
    /* access modifiers changed from: private */
    public final List<C3013OooOOOo> compositionsAwaitingApply = new ArrayList();
    /* access modifiers changed from: private */
    public Set<C3013OooOOOo> compositionsRemoved;
    /* access modifiers changed from: private */
    public int concurrentCompositionsOutstanding;
    private final C9869SJowARcXwM effectCoroutineContext;
    private final C8355OooOO0O effectJob;
    private C3050OooooO0 errorState;
    private List<C3013OooOOOo> failedCompositions;
    private boolean frameClockPaused;
    /* access modifiers changed from: private */
    public boolean isClosed;
    /* access modifiers changed from: private */
    public final C3051OooooOO recomposerInfo;
    /* access modifiers changed from: private */
    public C8395OoooOoO runnerJob;
    /* access modifiers changed from: private */
    public C0781OooOO0O snapshotInvalidations = new C0781OooOO0O();
    /* access modifiers changed from: private */
    public final Object stateLock = new Object();
    /* access modifiers changed from: private */
    public C8346OooO00o workContinuation;

    /* JADX WARNING: type inference failed for: r4v3, types: [oOOO0O0O.o00oO0o.OooooOO, java.lang.Object] */
    public C0347OooO0o0(C9869SJowARcXwM sJowARcXwM) {
        Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(new Recomposer$broadcastFrameClock$1(this));
        this.broadcastFrameClock = wja3o2vx62;
        C8397Ooooo00 ooooo00 = new C8397Ooooo00((C8395OoooOoO) sJowARcXwM.get(C8362OooOOo0.o0000OO));
        ooooo00.Oooo000(new Recomposer$effectJob$1$1(this));
        this.effectJob = ooooo00;
        this.effectCoroutineContext = sJowARcXwM.plus(wja3o2vx62).plus(ooooo00);
        this.recomposerInfo = new Object();
    }

    public static final Object OooO(C0347OooO0o0 oooO0o0, C9872eyd3OXAZgV eyd3oxazgv) {
        C8347OooO0O0 oooO0O0;
        if (oooO0o0.OoooO()) {
            return Unit.INSTANCE;
        }
        C8347OooO0O0 oooO0O02 = new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv));
        oooO0O02.OooOO0();
        synchronized (oooO0o0.stateLock) {
            if (oooO0o0.OoooO()) {
                oooO0O0 = oooO0O02;
            } else {
                oooO0o0.workContinuation = oooO0O02;
                oooO0O0 = null;
            }
        }
        if (oooO0O0 != null) {
            oooO0O0.resumeWith(Result.m4391constructorimpl(Unit.INSTANCE));
        }
        Object OooO = oooO0O02.OooO();
        return OooO == CoroutineSingletons.COROUTINE_SUSPENDED ? OooO : Unit.INSTANCE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: kotlin.collections.EmptyList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v11, resolved type: kotlin.collections.EmptyList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v12, resolved type: kotlin.collections.EmptyList} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void OooOO0(androidx.compose.runtime.C0347OooO0o0 r9) {
        /*
            java.lang.Object r0 = r9.stateLock
            monitor-enter(r0)
            java.util.Map<oOOO0O0O.o00oO0o.Oooo0O0, java.util.List<oOOO0O0O.o00oO0o.Oooo0o0>> r1 = r9.compositionValuesRemoved     // Catch:{ all -> 0x0060 }
            boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x0060 }
            r1 = r1 ^ 1
            r2 = 0
            if (r1 == 0) goto L_0x0068
            java.util.Map<oOOO0O0O.o00oO0o.Oooo0O0, java.util.List<oOOO0O0O.o00oO0o.Oooo0o0>> r1 = r9.compositionValuesRemoved     // Catch:{ all -> 0x0060 }
            java.util.Collection r1 = r1.values()     // Catch:{ all -> 0x0060 }
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch:{ all -> 0x0060 }
            java.lang.String r3 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r3)     // Catch:{ all -> 0x0060 }
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ all -> 0x0060 }
            r3.<init>()     // Catch:{ all -> 0x0060 }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x0060 }
        L_0x0024:
            boolean r4 = r1.hasNext()     // Catch:{ all -> 0x0060 }
            if (r4 == 0) goto L_0x0034
            java.lang.Object r4 = r1.next()     // Catch:{ all -> 0x0060 }
            java.lang.Iterable r4 = (java.lang.Iterable) r4     // Catch:{ all -> 0x0060 }
            oOOO0O0O.oO0oO0.C8182OooOOOo.o0OOO0o(r4, r3)     // Catch:{ all -> 0x0060 }
            goto L_0x0024
        L_0x0034:
            java.util.Map<oOOO0O0O.o00oO0o.Oooo0O0, java.util.List<oOOO0O0O.o00oO0o.Oooo0o0>> r1 = r9.compositionValuesRemoved     // Catch:{ all -> 0x0060 }
            r1.clear()     // Catch:{ all -> 0x0060 }
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch:{ all -> 0x0060 }
            int r4 = r3.size()     // Catch:{ all -> 0x0060 }
            r1.<init>(r4)     // Catch:{ all -> 0x0060 }
            int r4 = r3.size()     // Catch:{ all -> 0x0060 }
            r5 = r2
        L_0x0047:
            if (r5 >= r4) goto L_0x0062
            java.lang.Object r6 = r3.get(r5)     // Catch:{ all -> 0x0060 }
            oOOO0O0O.o00oO0o.Oooo0o0 r6 = (oOOO0O0O.o00oO0o.C3035Oooo0o0) r6     // Catch:{ all -> 0x0060 }
            java.util.Map<oOOO0O0O.o00oO0o.Oooo0o0, oOOO0O0O.o00oO0o.Oooo0OO> r7 = r9.compositionValueStatesAvailable     // Catch:{ all -> 0x0060 }
            java.lang.Object r7 = r7.get(r6)     // Catch:{ all -> 0x0060 }
            kotlin.Pair r8 = new kotlin.Pair     // Catch:{ all -> 0x0060 }
            r8.<init>(r6, r7)     // Catch:{ all -> 0x0060 }
            r1.add(r8)     // Catch:{ all -> 0x0060 }
            int r5 = r5 + 1
            goto L_0x0047
        L_0x0060:
            r9 = move-exception
            goto L_0x0087
        L_0x0062:
            java.util.Map<oOOO0O0O.o00oO0o.Oooo0o0, oOOO0O0O.o00oO0o.Oooo0OO> r9 = r9.compositionValueStatesAvailable     // Catch:{ all -> 0x0060 }
            r9.clear()     // Catch:{ all -> 0x0060 }
            goto L_0x006a
        L_0x0068:
            kotlin.collections.EmptyList r1 = kotlin.collections.EmptyList.INSTANCE     // Catch:{ all -> 0x0060 }
        L_0x006a:
            monitor-exit(r0)
            int r9 = r1.size()
        L_0x006f:
            if (r2 >= r9) goto L_0x0086
            java.lang.Object r0 = r1.get(r2)
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.lang.Object r3 = r0.component1()
            oOOO0O0O.o00oO0o.Oooo0o0 r3 = (oOOO0O0O.o00oO0o.C3035Oooo0o0) r3
            java.lang.Object r0 = r0.component2()
            oOOO0O0O.o00oO0o.Oooo0OO r0 = (oOOO0O0O.o00oO0o.C3033Oooo0OO) r0
            int r2 = r2 + 1
            goto L_0x006f
        L_0x0086:
            return
        L_0x0087:
            monitor-exit(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.C0347OooO0o0.OooOO0(androidx.compose.runtime.OooO0o0):void");
    }

    public static final boolean OooOOo(C0347OooO0o0 oooO0o0) {
        return (oooO0o0.compositionsAwaitingApply.isEmpty() ^ true) || oooO0o0.OoooO0O();
    }

    public static final boolean OooOOo0(C0347OooO0o0 oooO0o0) {
        boolean OoooO0O;
        synchronized (oooO0o0.stateLock) {
            OoooO0O = oooO0o0.OoooO0O();
        }
        return OoooO0O;
    }

    public static final boolean OooOo0(C0347OooO0o0 oooO0o0) {
        boolean z;
        synchronized (oooO0o0.stateLock) {
            z = !oooO0o0.isClosed;
        }
        if (z) {
            return true;
        }
        C8311OooO0O0 HISPj7KHQ72 = C8315OooO0o0.HISPj7KHQ7((Function2) ((OyIbF7L6XB) oooO0o0.effectJob).OooOooO().Wja3o2vx62);
        while (HISPj7KHQ72.hasNext()) {
            if (((C8395OoooOoO) HISPj7KHQ72.next()).isActive()) {
                return true;
            }
        }
        return false;
    }

    public static final boolean OooOoo(C0347OooO0o0 oooO0o0) {
        List OoooOO0;
        boolean z = true;
        synchronized (oooO0o0.stateLock) {
            if (!oooO0o0.snapshotInvalidations.Wja3o2vx62()) {
                HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(oooO0o0.snapshotInvalidations);
                oooO0o0.snapshotInvalidations = new C0781OooOO0O();
                synchronized (oooO0o0.stateLock) {
                    OoooOO0 = oooO0o0.OoooOO0();
                }
                try {
                    int size = OoooOO0.size();
                    for (int i = 0; i < size; i++) {
                        ((C3005OooO0oO) ((C3013OooOOOo) OoooOO0.get(i))).OooOo0(hISPj7KHQ7);
                        if (((Recomposer$State) ((C7031OooOo0o) oooO0o0._state).getValue()).compareTo(Recomposer$State.ShuttingDown) <= 0) {
                            break;
                        }
                    }
                    synchronized (oooO0o0.stateLock) {
                        oooO0o0.snapshotInvalidations = new C0781OooOO0O();
                        Unit unit = Unit.INSTANCE;
                    }
                    synchronized (oooO0o0.stateLock) {
                        if (oooO0o0.Oooo() != null) {
                            throw new IllegalStateException("called outside of runRecomposeAndApplyChanges".toString());
                        } else if (!oooO0o0.compositionInvalidations.OooO0oO() && !oooO0o0.OoooO0O()) {
                            z = false;
                        }
                    }
                } catch (Throwable th) {
                    synchronized (oooO0o0.stateLock) {
                        C0781OooOO0O oooOO0O = oooO0o0.snapshotInvalidations;
                        oooOO0O.getClass();
                        Iterator it2 = hISPj7KHQ7.iterator();
                        while (true) {
                            C8311OooO0O0 oooO0O0 = (C8311OooO0O0) it2;
                            if (oooO0O0.hasNext()) {
                                Object next = oooO0O0.next();
                                oooOO0O.Wja3o2vx62[oooOO0O.R7N8DF4OVS(next)] = next;
                            } else {
                                throw th;
                            }
                        }
                    }
                }
            } else if (!oooO0o0.compositionInvalidations.OooO0oO() && !oooO0o0.OoooO0O()) {
                z = false;
            }
        }
        return z;
    }

    public static final C3005OooO0oO OooOoo0(C0347OooO0o0 oooO0o0, C3013OooOOOo oooOOOo, C0781OooOO0O oooOO0O) {
        oOOO0O0O.o000000.Wja3o2vx62 Oooo000;
        SJowARcXwM OooO0OO;
        oooO0o0.getClass();
        C3005OooO0oO oooO0oO = (C3005OooO0oO) oooOOOo;
        if (oooO0oO.OooOOOo() || oooO0oO.isDisposed()) {
            return null;
        }
        Set<C3013OooOOOo> set = oooO0o0.compositionsRemoved;
        if (set != null && set.contains(oooO0oO)) {
            return null;
        }
        Recomposer$readObserverOf$1 recomposer$readObserverOf$1 = new Recomposer$readObserverOf$1(oooO0oO);
        Recomposer$writeObserverOf$1 recomposer$writeObserverOf$1 = new Recomposer$writeObserverOf$1(oooO0oO, oooOO0O);
        SJowARcXwM OooOOO0 = eyd3OXAZgV.OooOOO0();
        oOOO0O0O.o000000.Wja3o2vx62 wja3o2vx62 = OooOOO0 instanceof oOOO0O0O.o000000.Wja3o2vx62 ? (oOOO0O0O.o000000.Wja3o2vx62) OooOOO0 : null;
        if (wja3o2vx62 == null || (Oooo000 = wja3o2vx62.Oooo000(recomposer$readObserverOf$1, recomposer$writeObserverOf$1)) == null) {
            throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot".toString());
        }
        try {
            OooO0OO = Oooo000.OooO0OO();
            if (oooOO0O != null) {
                if (oooOO0O.eyd3OXAZgV()) {
                    oooO0oO.OooOOoo(new Recomposer$performRecompose$1$1(oooOO0O, oooO0oO));
                }
            }
            boolean OooOo00 = oooO0oO.OooOo00();
            SJowARcXwM.OooOO0(OooO0OO);
            Oooo0o(Oooo000);
            if (!OooOo00) {
                oooO0oO = null;
            }
            return oooO0oO;
        } catch (Throwable th) {
            Oooo0o(Oooo000);
            throw th;
        }
    }

    public static final void OooOooO(C0347OooO0o0 oooO0o0, C8395OoooOoO ooooOoO) {
        synchronized (oooO0o0.stateLock) {
            Throwable th = oooO0o0.closeCause;
            if (th != null) {
                throw th;
            } else if (((Recomposer$State) ((C7031OooOo0o) oooO0o0._state).getValue()).compareTo(Recomposer$State.ShuttingDown) <= 0) {
                throw new IllegalStateException("Recomposer shut down".toString());
            } else if (oooO0o0.runnerJob == null) {
                oooO0o0.runnerJob = ooooOoO;
                oooO0o0.Oooo();
            } else {
                throw new IllegalStateException("Recomposer already running".toString());
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x00a0, code lost:
        if (r2.o0Oo0oo(r9, r0) != r1) goto L_0x0040;
     */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.coroutines.intrinsics.CoroutineSingletons OooOooo(androidx.compose.runtime.C0347OooO0o0 r6, oOOO0O0O.o00oO0o.Oooo0 r7, oOOO0O0O.o00oO0o.o000oOoO r8, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r9) {
        /*
            r6.getClass()
            boolean r0 = r9 instanceof androidx.compose.runtime.Recomposer$runFrameLoop$1
            if (r0 == 0) goto L_0x0016
            r0 = r9
            androidx.compose.runtime.Recomposer$runFrameLoop$1 r0 = (androidx.compose.runtime.Recomposer$runFrameLoop$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            androidx.compose.runtime.Recomposer$runFrameLoop$1 r0 = new androidx.compose.runtime.Recomposer$runFrameLoop$1
            r0.<init>(r6, r9)
        L_0x001b:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0065
            if (r2 == r4) goto L_0x004d
            if (r2 != r3) goto L_0x0045
            java.lang.Object r6 = r0.L$4
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r7 = r0.L$3
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r8 = r0.L$2
            oOOO0O0O.o00oO0o.o000oOoO r8 = (oOOO0O0O.o00oO0o.o000oOoO) r8
            java.lang.Object r2 = r0.L$1
            oOOO0O0O.o00oO0o.Oooo0 r2 = (oOOO0O0O.o00oO0o.Oooo0) r2
            java.lang.Object r5 = r0.L$0
            androidx.compose.runtime.OooO0o0 r5 = (androidx.compose.runtime.C0347OooO0o0) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
        L_0x0040:
            r9 = r7
            r7 = r2
            r2 = r6
            r6 = r5
            goto L_0x0072
        L_0x0045:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x004d:
            java.lang.Object r6 = r0.L$4
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r7 = r0.L$3
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r8 = r0.L$2
            oOOO0O0O.o00oO0o.o000oOoO r8 = (oOOO0O0O.o00oO0o.o000oOoO) r8
            java.lang.Object r2 = r0.L$1
            oOOO0O0O.o00oO0o.Oooo0 r2 = (oOOO0O0O.o00oO0o.Oooo0) r2
            java.lang.Object r5 = r0.L$0
            androidx.compose.runtime.OooO0o0 r5 = (androidx.compose.runtime.C0347OooO0o0) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x008b
        L_0x0065:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L_0x0072:
            java.lang.Object r5 = r6.stateLock
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r8
            r0.L$3 = r9
            r0.L$4 = r2
            r0.label = r4
            java.lang.Object r5 = r8.HISPj7KHQ7(r5, r0)
            if (r5 != r1) goto L_0x0087
            goto L_0x00a2
        L_0x0087:
            r5 = r6
            r6 = r2
            r2 = r7
            r7 = r9
        L_0x008b:
            androidx.compose.runtime.Recomposer$runFrameLoop$2 r9 = new androidx.compose.runtime.Recomposer$runFrameLoop$2
            r9.<init>(r5, r7, r6, r8)
            r0.L$0 = r5
            r0.L$1 = r2
            r0.L$2 = r8
            r0.L$3 = r7
            r0.L$4 = r6
            r0.label = r3
            java.lang.Object r9 = r2.o0Oo0oo(r9, r0)
            if (r9 != r1) goto L_0x0040
        L_0x00a2:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.C0347OooO0o0.OooOooo(androidx.compose.runtime.OooO0o0, oOOO0O0O.o00oO0o.Oooo0, oOOO0O0O.o00oO0o.o000oOoO, oOOO0O0O.oOo00OoO.eyd3OXAZgV):kotlin.coroutines.intrinsics.CoroutineSingletons");
    }

    public static void Oooo0o(oOOO0O0O.o000000.Wja3o2vx62 wja3o2vx62) {
        try {
            if (wja3o2vx62.OooOOoo() instanceof oOOO0O0O.o000000.OyIbF7L6XB) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.".toString());
            }
        } finally {
            wja3o2vx62.DxDJysLV5r();
        }
    }

    public static final void OoooOOo(ArrayList arrayList, C0347OooO0o0 oooO0o0, C3013OooOOOo oooOOOo) {
        arrayList.clear();
        synchronized (oooO0o0.stateLock) {
            try {
                Iterator<C3035Oooo0o0> it2 = oooO0o0.compositionValuesAwaitingInsert.iterator();
                while (it2.hasNext()) {
                    C3035Oooo0o0 next = it2.next();
                    if (C8255OooO0o0.OooO0o(next.Wja3o2vx62(), oooOOOo)) {
                        arrayList.add(next);
                        it2.remove();
                    }
                }
                Unit unit = Unit.INSTANCE;
            } finally {
            }
        }
    }

    public static /* synthetic */ void OoooOoo(C0347OooO0o0 oooO0o0, Exception exc, boolean z, int i) {
        if ((i & 4) != 0) {
            z = false;
        }
        oooO0o0.OoooOoO(exc, (C3013OooOOOo) null, z);
    }

    public final boolean BsUTWEAMAI() {
        return false;
    }

    public final boolean DxDJysLV5r() {
        return false;
    }

    public final void HISPj7KHQ7(C3013OooOOOo oooOOOo, androidx.compose.runtime.internal.HISPj7KHQ7 hISPj7KHQ7) {
        oOOO0O0O.o000000.Wja3o2vx62 Oooo000;
        SJowARcXwM OooO0OO;
        C3005OooO0oO oooO0oO = (C3005OooO0oO) oooOOOo;
        boolean OooOOOo = oooO0oO.OooOOOo();
        try {
            Recomposer$readObserverOf$1 recomposer$readObserverOf$1 = new Recomposer$readObserverOf$1(oooO0oO);
            Recomposer$writeObserverOf$1 recomposer$writeObserverOf$1 = new Recomposer$writeObserverOf$1(oooO0oO, (C0781OooOO0O) null);
            SJowARcXwM OooOOO0 = eyd3OXAZgV.OooOOO0();
            oOOO0O0O.o000000.Wja3o2vx62 wja3o2vx62 = OooOOO0 instanceof oOOO0O0O.o000000.Wja3o2vx62 ? (oOOO0O0O.o000000.Wja3o2vx62) OooOOO0 : null;
            if (wja3o2vx62 == null || (Oooo000 = wja3o2vx62.Oooo000(recomposer$readObserverOf$1, recomposer$writeObserverOf$1)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot".toString());
            }
            try {
                OooO0OO = Oooo000.OooO0OO();
                oooO0oO.OooO0o0(hISPj7KHQ7);
                Unit unit = Unit.INSTANCE;
                SJowARcXwM.OooOO0(OooO0OO);
                Oooo0o(Oooo000);
                if (!OooOOOo) {
                    eyd3OXAZgV.OooOOO0().OooO0o();
                }
                synchronized (this.stateLock) {
                    if (((Recomposer$State) ((C7031OooOo0o) this._state).getValue()).compareTo(Recomposer$State.ShuttingDown) > 0 && !OoooOO0().contains(oooO0oO)) {
                        this._knownCompositions.add(oooO0oO);
                        this._knownCompositionsCache = null;
                    }
                }
                try {
                    OoooOOO(oooO0oO);
                    try {
                        oooO0oO.OyIbF7L6XB();
                        oooO0oO.OooO0O0();
                        if (!OooOOOo) {
                            eyd3OXAZgV.OooOOO0().OooO0o();
                        }
                    } catch (Exception e) {
                        OoooOoo(this, e, false, 6);
                    }
                } catch (Exception e2) {
                    OoooOoO(e2, oooO0oO, true);
                }
            } catch (Throwable th) {
                Oooo0o(Oooo000);
                throw th;
            }
        } catch (Exception e3) {
            OoooOoO(e3, oooO0oO, true);
        }
    }

    public final void OooO00o(C3013OooOOOo oooOOOo) {
        C8346OooO00o oooO00o;
        synchronized (this.stateLock) {
            if (!this.compositionInvalidations.OyIbF7L6XB(oooOOOo)) {
                this.compositionInvalidations.Wja3o2vx62(oooOOOo);
                oooO00o = Oooo();
            } else {
                oooO00o = null;
            }
        }
        if (oooO00o != null) {
            oooO00o.resumeWith(Result.m4391constructorimpl(Unit.INSTANCE));
        }
    }

    public final C3033Oooo0OO OooO0O0(C3035Oooo0o0 oooo0o0) {
        C3033Oooo0OO remove;
        synchronized (this.stateLock) {
            remove = this.compositionValueStatesAvailable.remove(oooo0o0);
        }
        return remove;
    }

    public final void OooO0OO(Set set) {
    }

    public final void OooO0o0(C3013OooOOOo oooOOOo) {
        synchronized (this.stateLock) {
            try {
                Set set = this.compositionsRemoved;
                if (set == null) {
                    set = new LinkedHashSet();
                    this.compositionsRemoved = set;
                }
                set.add(oooOOOo);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void OooO0oo(C3013OooOOOo oooOOOo) {
        synchronized (this.stateLock) {
            this._knownCompositions.remove(oooOOOo);
            this._knownCompositionsCache = null;
            this.compositionInvalidations.OooO(oooOOOo);
            this.compositionsAwaitingApply.remove(oooOOOo);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final C8346OooO00o Oooo() {
        Recomposer$State recomposer$State;
        if (((Recomposer$State) ((C7031OooOo0o) this._state).getValue()).compareTo(Recomposer$State.ShuttingDown) <= 0) {
            this._knownCompositions.clear();
            this._knownCompositionsCache = EmptyList.INSTANCE;
            this.snapshotInvalidations = new C0781OooOO0O();
            this.compositionInvalidations.SJowARcXwM();
            this.compositionsAwaitingApply.clear();
            this.compositionValuesAwaitingInsert.clear();
            this.failedCompositions = null;
            C8346OooO00o oooO00o = this.workContinuation;
            if (oooO00o != null) {
                oooO00o.DxDJysLV5r((Throwable) null);
            }
            this.workContinuation = null;
            this.errorState = null;
            return null;
        }
        if (this.errorState != null) {
            recomposer$State = Recomposer$State.Inactive;
        } else if (this.runnerJob == null) {
            this.snapshotInvalidations = new C0781OooOO0O();
            this.compositionInvalidations.SJowARcXwM();
            recomposer$State = OoooO0O() ? Recomposer$State.InactivePendingWork : Recomposer$State.Inactive;
        } else {
            recomposer$State = (this.compositionInvalidations.OooO0oO() || this.snapshotInvalidations.eyd3OXAZgV() || (this.compositionsAwaitingApply.isEmpty() ^ true) || (this.compositionValuesAwaitingInsert.isEmpty() ^ true) || this.concurrentCompositionsOutstanding > 0 || OoooO0O()) ? Recomposer$State.PendingWork : Recomposer$State.Idle;
        }
        ((C7031OooOo0o) this._state).OooO0Oo(recomposer$State);
        if (recomposer$State != Recomposer$State.PendingWork) {
            return null;
        }
        C8346OooO00o oooO00o2 = this.workContinuation;
        this.workContinuation = null;
        return oooO00o2;
    }

    public final void Oooo0oO() {
        synchronized (this.stateLock) {
            try {
                if (((Recomposer$State) ((C7031OooOo0o) this._state).getValue()).compareTo(Recomposer$State.Idle) >= 0) {
                    ((C7031OooOo0o) this._state).OooO0Oo(Recomposer$State.ShuttingDown);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        ((OyIbF7L6XB) this.effectJob).Wja3o2vx62((CancellationException) null);
    }

    public final void Oooo0oo() {
        C8397Ooooo00 ooooo00 = (C8397Ooooo00) this.effectJob;
        ooooo00.getClass();
        if (ooooo00.OoooOOO(Unit.INSTANCE)) {
            synchronized (this.stateLock) {
                this.isClosed = true;
            }
        }
    }

    public final boolean OoooO() {
        boolean z;
        synchronized (this.stateLock) {
            z = this.snapshotInvalidations.eyd3OXAZgV() || this.compositionInvalidations.OooO0oO() || OoooO0O();
        }
        return z;
    }

    public final C8491OoooOO0 OoooO0() {
        return this._state;
    }

    public final long OoooO00() {
        return this.changeCount;
    }

    public final boolean OoooO0O() {
        return !this.frameClockPaused && this.broadcastFrameClock.BsUTWEAMAI();
    }

    public final List OoooOO0() {
        List<? extends C3013OooOOOo> list = this._knownCompositionsCache;
        if (list == null) {
            List<C3013OooOOOo> list2 = this._knownCompositions;
            list = list2.isEmpty() ? EmptyList.INSTANCE : new ArrayList<>(list2);
            this._knownCompositionsCache = list;
        }
        return list;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002d, code lost:
        if ((!r0.isEmpty()) == false) goto L_0x0037;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002f, code lost:
        OoooOo0(r0, (oOOO0O0O.OoooOo0.C0781OooOO0O) null);
        OoooOOo(r0, r5, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0037, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001f, code lost:
        r0 = new java.util.ArrayList();
        OoooOOo(r0, r5, r6);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OoooOOO(oOOO0O0O.o00oO0o.C3013OooOOOo r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.stateLock
            monitor-enter(r0)
            java.util.List<oOOO0O0O.o00oO0o.Oooo0o0> r1 = r5.compositionValuesAwaitingInsert     // Catch:{ all -> 0x0038 }
            int r2 = r1.size()     // Catch:{ all -> 0x0038 }
            r3 = 0
        L_0x000a:
            if (r3 >= r2) goto L_0x003d
            java.lang.Object r4 = r1.get(r3)     // Catch:{ all -> 0x0038 }
            oOOO0O0O.o00oO0o.Oooo0o0 r4 = (oOOO0O0O.o00oO0o.C3035Oooo0o0) r4     // Catch:{ all -> 0x0038 }
            oOOO0O0O.o00oO0o.OooOOOo r4 = r4.Wja3o2vx62()     // Catch:{ all -> 0x0038 }
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r6)     // Catch:{ all -> 0x0038 }
            if (r4 == 0) goto L_0x003a
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0038 }
            monitor-exit(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            OoooOOo(r0, r5, r6)
        L_0x0027:
            boolean r1 = r0.isEmpty()
            r1 = r1 ^ 1
            if (r1 == 0) goto L_0x0037
            r1 = 0
            r5.OoooOo0(r0, r1)
            OoooOOo(r0, r5, r6)
            goto L_0x0027
        L_0x0037:
            return
        L_0x0038:
            r6 = move-exception
            goto L_0x003f
        L_0x003a:
            int r3 = r3 + 1
            goto L_0x000a
        L_0x003d:
            monitor-exit(r0)
            return
        L_0x003f:
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.C0347OooO0o0.OoooOOO(oOOO0O0O.o00oO0o.OooOOOo):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00e1, code lost:
        r3 = r10.size();
        r4 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00e6, code lost:
        if (r4 >= r3) goto L_0x0154;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00f2, code lost:
        if (((kotlin.Pair) r10.get(r4)).getSecond() == null) goto L_0x00f7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00f4, code lost:
        r4 = r4 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00f7, code lost:
        r3 = new java.util.ArrayList(r10.size());
        r4 = r10.size();
        r9 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0105, code lost:
        if (r9 >= r4) goto L_0x011f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0107, code lost:
        r11 = (kotlin.Pair) r10.get(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0111, code lost:
        if (r11.getSecond() != null) goto L_0x011c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0113, code lost:
        r11 = (oOOO0O0O.o00oO0o.C3035Oooo0o0) r11.getFirst();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x011a, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x011c, code lost:
        r9 = r9 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x011f, code lost:
        r4 = r1.stateLock;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0121, code lost:
        monitor-enter(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:?, code lost:
        oOOO0O0O.oO0oO0.C8182OooOOOo.o0OOO0o(r3, r1.compositionValuesAwaitingInsert);
        r3 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:?, code lost:
        monitor-exit(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x012c, code lost:
        r3 = new java.util.ArrayList(r10.size());
        r4 = r10.size();
        r9 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x013a, code lost:
        if (r9 >= r4) goto L_0x014f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x013c, code lost:
        r11 = r10.get(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0147, code lost:
        if (((kotlin.Pair) r11).getSecond() == null) goto L_0x014c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0149, code lost:
        r3.add(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x014c, code lost:
        r9 = r9 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x014f, code lost:
        r10 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:?, code lost:
        oOOO0O0O.o000000.SJowARcXwM.OooOO0(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0166, code lost:
        throw r0;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List OoooOo0(java.util.List r19, oOOO0O0O.OoooOo0.C0781OooOO0O r20) {
        /*
            r18 = this;
            r1 = r18
            java.util.HashMap r0 = new java.util.HashMap
            int r2 = r19.size()
            r0.<init>(r2)
            int r2 = r19.size()
            r4 = 0
        L_0x0010:
            if (r4 >= r2) goto L_0x0035
            r5 = r19
            java.lang.Object r6 = r5.get(r4)
            r7 = r6
            oOOO0O0O.o00oO0o.Oooo0o0 r7 = (oOOO0O0O.o00oO0o.C3035Oooo0o0) r7
            oOOO0O0O.o00oO0o.OooOOOo r7 = r7.Wja3o2vx62()
            java.lang.Object r8 = r0.get(r7)
            if (r8 != 0) goto L_0x002d
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r0.put(r7, r8)
        L_0x002d:
            java.util.ArrayList r8 = (java.util.ArrayList) r8
            r8.add(r6)
            int r4 = r4 + 1
            goto L_0x0010
        L_0x0035:
            java.util.Set r2 = r0.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L_0x003d:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x0178
            java.lang.Object r4 = r2.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            oOOO0O0O.o00oO0o.OooOOOo r5 = (oOOO0O0O.o00oO0o.C3013OooOOOo) r5
            java.lang.Object r4 = r4.getValue()
            java.util.List r4 = (java.util.List) r4
            oOOO0O0O.o00oO0o.OooO0oO r5 = (oOOO0O0O.o00oO0o.C3005OooO0oO) r5
            boolean r6 = r5.OooOOOo()
            r6 = r6 ^ 1
            oOOO0O0O.o00oO0o.C3000OooO0O0.OooO0Oo(r6)
            androidx.compose.runtime.Recomposer$readObserverOf$1 r6 = new androidx.compose.runtime.Recomposer$readObserverOf$1
            r6.<init>(r5)
            androidx.compose.runtime.Recomposer$writeObserverOf$1 r7 = new androidx.compose.runtime.Recomposer$writeObserverOf$1
            r8 = r20
            r7.<init>(r5, r8)
            oOOO0O0O.o000000.SJowARcXwM r9 = androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOOO0()
            boolean r10 = r9 instanceof oOOO0O0O.o000000.Wja3o2vx62
            r11 = 0
            if (r10 == 0) goto L_0x0078
            oOOO0O0O.o000000.Wja3o2vx62 r9 = (oOOO0O0O.o000000.Wja3o2vx62) r9
            goto L_0x0079
        L_0x0078:
            r9 = r11
        L_0x0079:
            if (r9 == 0) goto L_0x016c
            oOOO0O0O.o000000.Wja3o2vx62 r6 = r9.Oooo000(r6, r7)
            if (r6 == 0) goto L_0x016c
            oOOO0O0O.o000000.SJowARcXwM r7 = r6.OooO0OO()     // Catch:{ all -> 0x0167 }
            java.lang.Object r9 = r1.stateLock     // Catch:{ all -> 0x011a }
            monitor-enter(r9)     // Catch:{ all -> 0x011a }
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch:{ all -> 0x00c7 }
            int r12 = r4.size()     // Catch:{ all -> 0x00c7 }
            r10.<init>(r12)     // Catch:{ all -> 0x00c7 }
            int r12 = r4.size()     // Catch:{ all -> 0x00c7 }
            r13 = 0
        L_0x0096:
            if (r13 >= r12) goto L_0x00ca
            java.lang.Object r14 = r4.get(r13)     // Catch:{ all -> 0x00c7 }
            oOOO0O0O.o00oO0o.Oooo0o0 r14 = (oOOO0O0O.o00oO0o.C3035Oooo0o0) r14     // Catch:{ all -> 0x00c7 }
            java.util.Map<oOOO0O0O.o00oO0o.Oooo0O0, java.util.List<oOOO0O0O.o00oO0o.Oooo0o0>> r15 = r1.compositionValuesRemoved     // Catch:{ all -> 0x00c7 }
            r14.getClass()     // Catch:{ all -> 0x00c7 }
            java.lang.Object r16 = r15.get(r11)     // Catch:{ all -> 0x00c7 }
            java.util.List r16 = (java.util.List) r16     // Catch:{ all -> 0x00c7 }
            if (r16 == 0) goto L_0x00bb
            java.lang.Object r17 = oOOO0O0O.oO0oO0.C8182OooOOOo.o0O0O00(r16)     // Catch:{ all -> 0x00c7 }
            boolean r16 = r16.isEmpty()     // Catch:{ all -> 0x00c7 }
            if (r16 == 0) goto L_0x00b8
            r15.remove(r11)     // Catch:{ all -> 0x00c7 }
        L_0x00b8:
            r15 = r17
            goto L_0x00bc
        L_0x00bb:
            r15 = r11
        L_0x00bc:
            kotlin.Pair r3 = new kotlin.Pair     // Catch:{ all -> 0x00c7 }
            r3.<init>(r14, r15)     // Catch:{ all -> 0x00c7 }
            r10.add(r3)     // Catch:{ all -> 0x00c7 }
            int r13 = r13 + 1
            goto L_0x0096
        L_0x00c7:
            r0 = move-exception
            goto L_0x0161
        L_0x00ca:
            monitor-exit(r9)     // Catch:{ all -> 0x011a }
            int r3 = r10.size()     // Catch:{ all -> 0x011a }
            r4 = 0
        L_0x00d0:
            if (r4 >= r3) goto L_0x0154
            java.lang.Object r9 = r10.get(r4)     // Catch:{ all -> 0x011a }
            kotlin.Pair r9 = (kotlin.Pair) r9     // Catch:{ all -> 0x011a }
            java.lang.Object r9 = r9.getSecond()     // Catch:{ all -> 0x011a }
            if (r9 != 0) goto L_0x00e1
            int r4 = r4 + 1
            goto L_0x00d0
        L_0x00e1:
            int r3 = r10.size()     // Catch:{ all -> 0x011a }
            r4 = 0
        L_0x00e6:
            if (r4 >= r3) goto L_0x0154
            java.lang.Object r9 = r10.get(r4)     // Catch:{ all -> 0x011a }
            kotlin.Pair r9 = (kotlin.Pair) r9     // Catch:{ all -> 0x011a }
            java.lang.Object r9 = r9.getSecond()     // Catch:{ all -> 0x011a }
            if (r9 == 0) goto L_0x00f7
            int r4 = r4 + 1
            goto L_0x00e6
        L_0x00f7:
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ all -> 0x011a }
            int r4 = r10.size()     // Catch:{ all -> 0x011a }
            r3.<init>(r4)     // Catch:{ all -> 0x011a }
            int r4 = r10.size()     // Catch:{ all -> 0x011a }
            r9 = 0
        L_0x0105:
            if (r9 >= r4) goto L_0x011f
            java.lang.Object r11 = r10.get(r9)     // Catch:{ all -> 0x011a }
            kotlin.Pair r11 = (kotlin.Pair) r11     // Catch:{ all -> 0x011a }
            java.lang.Object r12 = r11.getSecond()     // Catch:{ all -> 0x011a }
            if (r12 != 0) goto L_0x011c
            java.lang.Object r11 = r11.getFirst()     // Catch:{ all -> 0x011a }
            oOOO0O0O.o00oO0o.Oooo0o0 r11 = (oOOO0O0O.o00oO0o.C3035Oooo0o0) r11     // Catch:{ all -> 0x011a }
            goto L_0x011c
        L_0x011a:
            r0 = move-exception
            goto L_0x0163
        L_0x011c:
            int r9 = r9 + 1
            goto L_0x0105
        L_0x011f:
            java.lang.Object r4 = r1.stateLock     // Catch:{ all -> 0x011a }
            monitor-enter(r4)     // Catch:{ all -> 0x011a }
            java.util.List<oOOO0O0O.o00oO0o.Oooo0o0> r9 = r1.compositionValuesAwaitingInsert     // Catch:{ all -> 0x0151 }
            java.util.Collection r9 = (java.util.Collection) r9     // Catch:{ all -> 0x0151 }
            oOOO0O0O.oO0oO0.C8182OooOOOo.o0OOO0o(r3, r9)     // Catch:{ all -> 0x0151 }
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0151 }
            monitor-exit(r4)     // Catch:{ all -> 0x011a }
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ all -> 0x011a }
            int r4 = r10.size()     // Catch:{ all -> 0x011a }
            r3.<init>(r4)     // Catch:{ all -> 0x011a }
            int r4 = r10.size()     // Catch:{ all -> 0x011a }
            r9 = 0
        L_0x013a:
            if (r9 >= r4) goto L_0x014f
            java.lang.Object r11 = r10.get(r9)     // Catch:{ all -> 0x011a }
            r12 = r11
            kotlin.Pair r12 = (kotlin.Pair) r12     // Catch:{ all -> 0x011a }
            java.lang.Object r12 = r12.getSecond()     // Catch:{ all -> 0x011a }
            if (r12 == 0) goto L_0x014c
            r3.add(r11)     // Catch:{ all -> 0x011a }
        L_0x014c:
            int r9 = r9 + 1
            goto L_0x013a
        L_0x014f:
            r10 = r3
            goto L_0x0154
        L_0x0151:
            r0 = move-exception
            monitor-exit(r4)     // Catch:{ all -> 0x011a }
            throw r0     // Catch:{ all -> 0x011a }
        L_0x0154:
            r5.OooOO0o(r10)     // Catch:{ all -> 0x011a }
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x011a }
            oOOO0O0O.o000000.SJowARcXwM.OooOO0(r7)     // Catch:{ all -> 0x0167 }
            Oooo0o(r6)
            goto L_0x003d
        L_0x0161:
            monitor-exit(r9)     // Catch:{ all -> 0x011a }
            throw r0     // Catch:{ all -> 0x011a }
        L_0x0163:
            oOOO0O0O.o000000.SJowARcXwM.OooOO0(r7)     // Catch:{ all -> 0x0167 }
            throw r0     // Catch:{ all -> 0x0167 }
        L_0x0167:
            r0 = move-exception
            Oooo0o(r6)
            throw r0
        L_0x016c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "Cannot create a mutable snapshot of an read-only snapshot"
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L_0x0178:
            java.util.Set r0 = r0.keySet()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.List r0 = oOOO0O0O.oO0oO0.OooOO0.o0000oo0(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.C0347OooO0o0.OoooOo0(java.util.List, oOOO0O0O.OoooOo0.OooOO0O):java.util.List");
    }

    public final void OoooOoO(Exception exc, C3013OooOOOo oooOOOo, boolean z) {
        if (!_hotReloadEnabled.get().booleanValue() || (exc instanceof ComposeRuntimeError)) {
            synchronized (this.stateLock) {
                C3050OooooO0 oooooO0 = this.errorState;
                if (oooooO0 == null) {
                    this.errorState = new C3050OooooO0(exc, false);
                    Unit unit = Unit.INSTANCE;
                } else {
                    throw oooooO0.HISPj7KHQ7();
                }
            }
            throw exc;
        }
        synchronized (this.stateLock) {
            try {
                int i = HISPj7KHQ7.HISPj7KHQ7;
                Log.e("ComposeInternal", "Error was captured in composition while live edit was enabled.", exc);
                this.compositionsAwaitingApply.clear();
                this.compositionInvalidations.SJowARcXwM();
                this.snapshotInvalidations = new C0781OooOO0O();
                this.compositionValuesAwaitingInsert.clear();
                this.compositionValuesRemoved.clear();
                this.compositionValueStatesAvailable.clear();
                this.errorState = new C3050OooooO0(exc, z);
                if (oooOOOo != null) {
                    Ooooo00(oooOOOo);
                }
                Oooo();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void Ooooo00(C3013OooOOOo oooOOOo) {
        List list = this.failedCompositions;
        if (list == null) {
            list = new ArrayList();
            this.failedCompositions = list;
        }
        if (!list.contains(oooOOOo)) {
            list.add(oooOOOo);
        }
        this._knownCompositions.remove(oooOOOo);
        this._knownCompositionsCache = null;
    }

    public final Object Ooooo0o(C9872eyd3OXAZgV eyd3oxazgv) {
        Object OooO0Oo = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(this.broadcastFrameClock, new Recomposer$recompositionRunner$2(this, new Recomposer$runRecomposeAndApplyChanges$2(this, (C9872eyd3OXAZgV<? super Recomposer$runRecomposeAndApplyChanges$2>) null), oOOO0O0O.o00O00O.HISPj7KHQ7.OooOOOo(eyd3oxazgv.getContext()), (C9872eyd3OXAZgV<? super Recomposer$recompositionRunner$2>) null), eyd3oxazgv);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (OooO0Oo != coroutineSingletons) {
            OooO0Oo = Unit.INSTANCE;
        }
        return OooO0Oo == coroutineSingletons ? OooO0Oo : Unit.INSTANCE;
    }

    public final C9869SJowARcXwM OyIbF7L6XB() {
        return EmptyCoroutineContext.INSTANCE;
    }

    public final C9869SJowARcXwM SJowARcXwM() {
        return this.effectCoroutineContext;
    }

    public final int cWbN6pumKk() {
        return 1000;
    }

    public final boolean eyd3OXAZgV() {
        return _hotReloadEnabled.get().booleanValue();
    }

    public final Object o000oOoO(C9872eyd3OXAZgV eyd3oxazgv) {
        Object OooO00o = kotlinx.coroutines.flow.BsUTWEAMAI.OooO00o(this._state, new Recomposer$join$2((C9872eyd3OXAZgV<? super Recomposer$join$2>) null), eyd3oxazgv);
        return OooO00o == CoroutineSingletons.COROUTINE_SUSPENDED ? OooO00o : Unit.INSTANCE;
    }
}
