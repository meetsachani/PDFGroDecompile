package kotlinx.coroutines.selects;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8346OooO00o;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0oOoO0.C8378Oooo000;
import oOOO0O0O.oO0oOoO0.C8406OyIbF7L6XB;
import oOOO0O0O.oO0oo00O.C8566OooOOO;
import oOOO0O0O.oO0oo00O.C8569OooOOOo;
import oOOO0O0O.oO0oo0O0.C8583BsUTWEAMAI;
import oOOO0O0O.oO0oo0O0.C8584DxDJysLV5r;
import oOOO0O0O.oO0oo0O0.C8589cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class Wja3o2vx62 extends C8406OyIbF7L6XB implements C8589cWbN6pumKk {
    public static final /* synthetic */ int o0000OO0 = 0;
    private static final /* synthetic */ AtomicReferenceFieldUpdater state$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(Wja3o2vx62.class, Object.class, "state$volatile");
    @Nullable
    private List<C8583BsUTWEAMAI> clauses = new ArrayList(2);
    @NotNull
    private final C9869SJowARcXwM context;
    @Nullable
    private Object disposableHandleOrSegment;
    private int indexInSegment = -1;
    /* access modifiers changed from: private */
    @Nullable
    public Object internalResult = eyd3OXAZgV.NO_RESULT;
    private volatile /* synthetic */ Object state$volatile = eyd3OXAZgV.STATE_REG;

    public Wja3o2vx62(C9869SJowARcXwM sJowARcXwM) {
        this.context = sJowARcXwM;
    }

    public final void BsUTWEAMAI(Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = state$volatile$FU;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != eyd3OXAZgV.STATE_COMPLETED) {
                C8569OooOOOo eyd3OXAZgV = eyd3OXAZgV.STATE_CANCELLED;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, eyd3OXAZgV)) {
                        List<C8583BsUTWEAMAI> list = this.clauses;
                        if (list != null) {
                            for (C8583BsUTWEAMAI Wja3o2vx62 : list) {
                                Wja3o2vx62.Wja3o2vx62();
                            }
                            this.internalResult = eyd3OXAZgV.NO_RESULT;
                            this.clauses = null;
                            return;
                        }
                        return;
                    } else if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
            } else {
                return;
            }
        }
    }

    public final boolean DxDJysLV5r(Object obj, Object obj2) {
        return OooO0Oo(obj, obj2) == 0;
    }

    public final void HISPj7KHQ7(C8566OooOOO oooOOO, int i) {
        this.disposableHandleOrSegment = oooOOO;
        this.indexInSegment = i;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: oOOO0O0O.oO0oo0O0.BsUTWEAMAI} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: oOOO0O0O.oO0oo0O0.BsUTWEAMAI} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: oOOO0O0O.oO0oo0O0.BsUTWEAMAI} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: oOOO0O0O.oO0oo0O0.BsUTWEAMAI} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.oO0oo0O0.C8583BsUTWEAMAI OooO00o(java.lang.Object r5) {
        /*
            r4 = this;
            java.util.List<oOOO0O0O.oO0oo0O0.BsUTWEAMAI> r0 = r4.clauses
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x000c:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x001e
            java.lang.Object r2 = r0.next()
            r3 = r2
            oOOO0O0O.oO0oo0O0.BsUTWEAMAI r3 = (oOOO0O0O.oO0oo0O0.C8583BsUTWEAMAI) r3
            java.lang.Object r3 = r3.HISPj7KHQ7
            if (r3 != r5) goto L_0x000c
            r1 = r2
        L_0x001e:
            oOOO0O0O.oO0oo0O0.BsUTWEAMAI r1 = (oOOO0O0O.oO0oo0O0.C8583BsUTWEAMAI) r1
            if (r1 == 0) goto L_0x0023
            return r1
        L_0x0023:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Clause with object "
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r5 = " is not found"
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            java.lang.String r5 = r5.toString()
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.selects.Wja3o2vx62.OooO00o(java.lang.Object):oOOO0O0O.oO0oo0O0.BsUTWEAMAI");
    }

    public final void OooO0O0(C8584DxDJysLV5r dxDJysLV5r, Function2 function2) {
        OooO0OO(new C8583BsUTWEAMAI(this, dxDJysLV5r.HISPj7KHQ7(), dxDJysLV5r.DxDJysLV5r(), dxDJysLV5r.eyd3OXAZgV(), (C8569OooOOOo) null, (SuspendLambda) function2, dxDJysLV5r.Wja3o2vx62()), false);
    }

    public final void OooO0OO(C8583BsUTWEAMAI bsUTWEAMAI, boolean z) {
        if (!(state$volatile$FU.get(this) instanceof C8583BsUTWEAMAI)) {
            if (!z) {
                List<C8583BsUTWEAMAI> list = this.clauses;
                C8255OooO0o0.OooOO0(list);
                Iterable<C8583BsUTWEAMAI> iterable = list;
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    for (C8583BsUTWEAMAI bsUTWEAMAI2 : iterable) {
                        Object obj = bsUTWEAMAI2.HISPj7KHQ7;
                        Object obj2 = bsUTWEAMAI.HISPj7KHQ7;
                        if (obj == obj2) {
                            throw new IllegalStateException(C0810OooO0o.OooO0O0(obj2, "Cannot use select clauses on the same object: ").toString());
                        }
                    }
                }
            }
            if (bsUTWEAMAI.BsUTWEAMAI(this)) {
                if (!z) {
                    List<C8583BsUTWEAMAI> list2 = this.clauses;
                    C8255OooO0o0.OooOO0(list2);
                    list2.add(bsUTWEAMAI);
                }
                bsUTWEAMAI.eyd3OXAZgV = this.disposableHandleOrSegment;
                bsUTWEAMAI.DxDJysLV5r = this.indexInSegment;
                this.disposableHandleOrSegment = null;
                this.indexInSegment = -1;
                return;
            }
            state$volatile$FU.set(this, bsUTWEAMAI);
        }
    }

    public final int OooO0Oo(Object obj, Object obj2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = state$volatile$FU;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            boolean z = false;
            if (obj3 instanceof C8346OooO00o) {
                C8583BsUTWEAMAI OooO00o = OooO00o(obj);
                if (OooO00o == null) {
                    continue;
                } else {
                    Function1 HISPj7KHQ7 = OooO00o.HISPj7KHQ7(obj2, this);
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, OooO00o)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj3) {
                        }
                    }
                    C8346OooO00o oooO00o = (C8346OooO00o) obj3;
                    this.internalResult = obj2;
                    int i = eyd3OXAZgV.HISPj7KHQ7;
                    C8569OooOOOo OooO00o2 = oooO00o.OooO00o(HISPj7KHQ7, Unit.INSTANCE);
                    if (OooO00o2 == null) {
                        this.internalResult = eyd3OXAZgV.NO_RESULT;
                        return 2;
                    }
                    oooO00o.OooOoo0(OooO00o2);
                    return 0;
                }
            } else {
                if (C8255OooO0o0.OooO0o(obj3, eyd3OXAZgV.STATE_COMPLETED) ? true : obj3 instanceof C8583BsUTWEAMAI) {
                    return 3;
                }
                if (C8255OooO0o0.OooO0o(obj3, eyd3OXAZgV.STATE_CANCELLED)) {
                    return 2;
                }
                if (C8255OooO0o0.OooO0o(obj3, eyd3OXAZgV.STATE_REG)) {
                    List Oooo0o0 = C8368OooOo0o.Oooo0o0(obj);
                    while (true) {
                        if (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, Oooo0o0)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj3) {
                                break;
                            }
                        } else {
                            z = true;
                            break;
                        }
                    }
                    if (z) {
                        return 1;
                    }
                } else if (obj3 instanceof List) {
                    ArrayList o0000Oo0 = OooOO0.o0000Oo0(obj, (Collection) obj3);
                    while (true) {
                        if (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, o0000Oo0)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj3) {
                                break;
                            }
                        } else {
                            z = true;
                            break;
                        }
                    }
                    if (z) {
                        return 1;
                    }
                } else {
                    throw new IllegalStateException(("Unexpected state: " + obj3).toString());
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00d0 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00d1 A[PHI: r11 
      PHI: (r11v2 java.lang.Object) = (r11v3 java.lang.Object), (r11v1 java.lang.Object) binds: [B:44:0x00ce, B:10:0x0027] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OyIbF7L6XB(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1
            if (r0 == 0) goto L_0x0013
            r0 = r11
            kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1 r0 = (kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1 r0 = new kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1
            r0.<init>(r10, r11)
        L_0x0018:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x003d
            if (r2 == r5) goto L_0x0034
            if (r2 != r4) goto L_0x002c
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x00d1
        L_0x002c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x0034:
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.selects.Wja3o2vx62 r2 = (kotlinx.coroutines.selects.Wja3o2vx62) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x00c6
        L_0x003d:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            r0.L$0 = r10
            r0.label = r5
            oOOO0O0O.oO0oOoO0.OooO0O0 r11 = new oOOO0O0O.oO0oOoO0.OooO0O0
            oOOO0O0O.oOo00OoO.eyd3OXAZgV r2 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo0o0(r0)
            r11.<init>(r5, r2)
            r11.OooOO0()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = state$volatile$FU
        L_0x0052:
            java.lang.Object r6 = r2.get(r10)
            oOOO0O0O.oO0oo00O.OooOOOo r7 = kotlinx.coroutines.selects.eyd3OXAZgV.STATE_REG
            if (r6 != r7) goto L_0x006f
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = state$volatile$FU
        L_0x005e:
            boolean r8 = r7.compareAndSet(r10, r6, r11)
            if (r8 == 0) goto L_0x0068
            r11.cWbN6pumKk(r10)
            goto L_0x00b7
        L_0x0068:
            java.lang.Object r8 = r7.get(r10)
            if (r8 == r6) goto L_0x005e
            goto L_0x0052
        L_0x006f:
            boolean r7 = r6 instanceof java.util.List
            if (r7 == 0) goto L_0x00a6
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = state$volatile$FU
            oOOO0O0O.oO0oo00O.OooOOOo r8 = kotlinx.coroutines.selects.eyd3OXAZgV.STATE_REG
        L_0x0079:
            boolean r9 = r7.compareAndSet(r10, r6, r8)
            if (r9 == 0) goto L_0x009f
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L_0x0085:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x0052
            java.lang.Object r7 = r6.next()
            oOOO0O0O.oO0oo0O0.BsUTWEAMAI r7 = r10.OooO00o(r7)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r7)
            r7.eyd3OXAZgV = r3
            r8 = -1
            r7.DxDJysLV5r = r8
            r10.OooO0OO(r7, r5)
            goto L_0x0085
        L_0x009f:
            java.lang.Object r9 = r7.get(r10)
            if (r9 == r6) goto L_0x0079
            goto L_0x0052
        L_0x00a6:
            boolean r2 = r6 instanceof oOOO0O0O.oO0oo0O0.C8583BsUTWEAMAI
            if (r2 == 0) goto L_0x00d2
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            oOOO0O0O.oO0oo0O0.BsUTWEAMAI r6 = (oOOO0O0O.oO0oo0O0.C8583BsUTWEAMAI) r6
            java.lang.Object r5 = r10.internalResult
            kotlin.jvm.functions.Function1 r5 = r6.HISPj7KHQ7(r5, r10)
            r11.OooOO0O(r5, r2)
        L_0x00b7:
            java.lang.Object r11 = r11.OooO()
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r11 != r2) goto L_0x00c0
            goto L_0x00c2
        L_0x00c0:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
        L_0x00c2:
            if (r11 != r1) goto L_0x00c5
            return r1
        L_0x00c5:
            r2 = r10
        L_0x00c6:
            r0.L$0 = r3
            r0.label = r4
            java.lang.Object r11 = r2.cWbN6pumKk(r0)
            if (r11 != r1) goto L_0x00d1
            return r1
        L_0x00d1:
            return r11
        L_0x00d2:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "unexpected state: "
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r0.toString()
            r11.<init>(r0)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.selects.Wja3o2vx62.OyIbF7L6XB(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public Object SJowARcXwM(C9872eyd3OXAZgV eyd3oxazgv) {
        return state$volatile$FU.get(this) instanceof C8583BsUTWEAMAI ? cWbN6pumKk(eyd3oxazgv) : OyIbF7L6XB(eyd3oxazgv);
    }

    public final void Wja3o2vx62(C8378Oooo000 oooo000) {
        this.disposableHandleOrSegment = oooo000;
    }

    public final Object cWbN6pumKk(C9872eyd3OXAZgV eyd3oxazgv) {
        Object obj = state$volatile$FU.get(this);
        C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation.ClauseData<R of kotlinx.coroutines.selects.SelectImplementation>");
        C8583BsUTWEAMAI bsUTWEAMAI = (C8583BsUTWEAMAI) obj;
        Object obj2 = this.internalResult;
        List<C8583BsUTWEAMAI> list = this.clauses;
        if (list != null) {
            for (C8583BsUTWEAMAI bsUTWEAMAI2 : list) {
                if (bsUTWEAMAI2 != bsUTWEAMAI) {
                    bsUTWEAMAI2.Wja3o2vx62();
                }
            }
            state$volatile$FU.set(this, eyd3OXAZgV.STATE_COMPLETED);
            this.internalResult = eyd3OXAZgV.NO_RESULT;
            this.clauses = null;
        }
        return bsUTWEAMAI.eyd3OXAZgV(bsUTWEAMAI.DxDJysLV5r(obj2), eyd3oxazgv);
    }

    public final void eyd3OXAZgV(Object obj) {
        this.internalResult = obj;
    }

    public final C9869SJowARcXwM getContext() {
        return this.context;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        BsUTWEAMAI((Throwable) obj);
        return Unit.INSTANCE;
    }
}
