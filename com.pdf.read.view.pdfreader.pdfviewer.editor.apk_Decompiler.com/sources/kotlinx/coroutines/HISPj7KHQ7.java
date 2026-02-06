package kotlinx.coroutines;

import java.util.Collection;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.internal.eyd3OXAZgV;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7;
import oOOO0O0O.oO0oOo0.C8328eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8342BsUTWEAMAI;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oO0oOoO0.C8358OooOOO0;
import oOOO0O0O.oO0oOoO0.C8364OooOo;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8370OooOoO0;
import oOOO0O0O.oO0oOoO0.C8371OooOoOO;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.C8380Oooo00o;
import oOOO0O0O.oO0oOoO0.C8381Oooo0O0;
import oOOO0O0O.oO0oOoO0.C8405Ooooooo;
import oOOO0O0O.oO0oOoO0.C8407R7N8DF4OVS;
import oOOO0O0O.oO0oOoO0.o0O0O00;
import oOOO0O0O.oO0oOoO0.o0Oo0oo;
import oOOO0O0O.oO0oOoO0.o0ooOOo;
import oOOO0O0O.oO0oOoO0.oo0o0Oo;
import oOOO0O0O.oO0oo00O.C8567OooOOO0;
import oOOO0O0O.oOo00OoO.C9863BsUTWEAMAI;
import oOOO0O0O.oOo00OoO.C9864DxDJysLV5r;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class HISPj7KHQ7 {
    public static final C8371OooOoOO BsUTWEAMAI(C9869SJowARcXwM sJowARcXwM) {
        C9868R7N8DF4OVS r7n8df4ovs = sJowARcXwM.get(C9864DxDJysLV5r.o0000OO0);
        C8371OooOoOO oooOoOO = r7n8df4ovs instanceof C8371OooOoOO ? (C8371OooOoOO) r7n8df4ovs : null;
        return oooOoOO == null ? C8364OooOo.HISPj7KHQ7() : oooOoOO;
    }

    public static final Object DxDJysLV5r(long j, C9872eyd3OXAZgV eyd3oxazgv) {
        if (j <= 0) {
            return Unit.INSTANCE;
        }
        C8347OooO0O0 oooO0O0 = new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv));
        oooO0O0.OooOO0();
        if (j < Long.MAX_VALUE) {
            BsUTWEAMAI(oooO0O0.getContext()).eyd3OXAZgV(j, oooO0O0);
        }
        Object OooO = oooO0O0.OooO();
        return OooO == CoroutineSingletons.COROUTINE_SUSPENDED ? OooO : Unit.INSTANCE;
    }

    /* JADX WARNING: type inference failed for: r2v4, types: [oOOO0O0O.oO0oOoO0.HISPj7KHQ7] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.oO0oOoO0.C8369OooOoO HISPj7KHQ7(oOOO0O0O.oO0oOoO0.C8365OooOo0 r1, oOOO0O0O.oOo00OoO.C9869SJowARcXwM r2, kotlin.jvm.functions.Function2 r3, int r4) {
        /*
            r0 = 1
            r4 = r4 & r0
            if (r4 == 0) goto L_0x0006
            kotlin.coroutines.EmptyCoroutineContext r2 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
        L_0x0006:
            kotlinx.coroutines.CoroutineStart r4 = kotlinx.coroutines.CoroutineStart.DEFAULT
            oOOO0O0O.oOo00OoO.SJowARcXwM r1 = kotlinx.coroutines.Wja3o2vx62.Wja3o2vx62(r1, r2)
            boolean r2 = r4.isLazy()
            if (r2 == 0) goto L_0x0018
            oOOO0O0O.oO0oOoO0.o0OoOo0 r2 = new oOOO0O0O.oO0oOoO0.o0OoOo0
            r2.<init>(r1, r3)
            goto L_0x001d
        L_0x0018:
            oOOO0O0O.oO0oOoO0.OooOoO r2 = new oOOO0O0O.oO0oOoO0.OooOoO
            r2.<init>(r1, r0)
        L_0x001d:
            r4.invoke(r3, r2, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.HISPj7KHQ7.HISPj7KHQ7(oOOO0O0O.oO0oOoO0.OooOo0, oOOO0O0O.oOo00OoO.SJowARcXwM, kotlin.jvm.functions.Function2, int):oOOO0O0O.oO0oOoO0.OooOoO");
    }

    public static final Object OooO0O0(oo0o0Oo oo0o0oo, Function2 function2) {
        Object obj;
        Object OoooOOo;
        oo0o0oo.Oooo000(new C8380Oooo00o(BsUTWEAMAI(oo0o0oo.o0000OO.getContext()).DxDJysLV5r(oo0o0oo.o0000OOO, oo0o0oo, oo0o0oo.getContext())));
        try {
            if (!(function2 instanceof BaseContinuationImpl)) {
                obj = C8275HISPj7KHQ7.OoooOOO(function2, oo0o0oo, oo0o0oo);
            } else {
                C8259OooOO0O.OooO0OO(2, function2);
                obj = function2.invoke(oo0o0oo, oo0o0oo);
            }
        } catch (Throwable th) {
            obj = new C8358OooOOO0(false, th);
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (obj == coroutineSingletons || (OoooOOo = oo0o0oo.OoooOOo(obj)) == C8405Ooooooo.HISPj7KHQ7) {
            return coroutineSingletons;
        }
        if (OoooOOo instanceof C8358OooOOO0) {
            Throwable th2 = ((C8358OooOOO0) OoooOOo).HISPj7KHQ7;
            if (!(th2 instanceof TimeoutCancellationException) || ((TimeoutCancellationException) th2).coroutine != oo0o0oo) {
                throw th2;
            } else if (obj instanceof C8358OooOOO0) {
                throw ((C8358OooOOO0) obj).HISPj7KHQ7;
            }
        } else {
            obj = C8405Ooooooo.cWbN6pumKk(OoooOOo);
        }
        return obj;
    }

    public static final long OooO0OO(long j) {
        int i = C8326HISPj7KHQ7.o0000OO0;
        boolean z = j > 0;
        if (z) {
            return C8326HISPj7KHQ7.R7N8DF4OVS(C8326HISPj7KHQ7.OyIbF7L6XB(j, C8328eyd3OXAZgV.SJowARcXwM(999999, DurationUnit.NANOSECONDS)));
        }
        if (!z) {
            return 0;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: type inference failed for: r0v3, types: [oOOO0O0O.oOo00OoO.eyd3OXAZgV, java.lang.Object, oOOO0O0O.oO0oo00O.OooOOO0, kotlinx.coroutines.BsUTWEAMAI] */
    public static final Object OooO0Oo(C9869SJowARcXwM sJowARcXwM, Function2 function2, C9872eyd3OXAZgV eyd3oxazgv) {
        Object obj;
        C9869SJowARcXwM context = eyd3oxazgv.getContext();
        C9869SJowARcXwM plus = !((Boolean) sJowARcXwM.fold(Boolean.FALSE, CoroutineContextKt$hasCopyableElements$1.INSTANCE)).booleanValue() ? context.plus(sJowARcXwM) : Wja3o2vx62.HISPj7KHQ7(context, sJowARcXwM, false);
        SJowARcXwM.OooOOO0(plus);
        if (plus == context) {
            C8567OooOOO0 oooOOO0 = new C8567OooOOO0(eyd3oxazgv, plus);
            obj = C8255OooO0o0.OoooOo0(oooOOO0, oooOOO0, function2);
        } else {
            C9864DxDJysLV5r dxDJysLV5r = C9864DxDJysLV5r.o0000OO0;
            if (C8255OooO0o0.OooO0o(plus.get(dxDJysLV5r), context.get(dxDJysLV5r))) {
                o0O0O00 o0o0o00 = new o0O0O00(eyd3oxazgv, plus);
                C9869SJowARcXwM context2 = o0o0o00.getContext();
                Object eyd3OXAZgV = eyd3OXAZgV.eyd3OXAZgV(context2, (Object) null);
                try {
                    Object OoooOo0 = C8255OooO0o0.OoooOo0(o0o0o00, o0o0o00, function2);
                    eyd3OXAZgV.HISPj7KHQ7(context2, eyd3OXAZgV);
                    obj = OoooOo0;
                } catch (Throwable th) {
                    eyd3OXAZgV.HISPj7KHQ7(context2, eyd3OXAZgV);
                    throw th;
                }
            } else {
                ? oooOOO02 = new C8567OooOOO0(eyd3oxazgv, plus);
                C8253OooO0Oo.Oooo0O0(function2, oooOOO02, oooOOO02);
                obj = oooOOO02.ooOO();
            }
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return obj;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object OooO0o(long r7, kotlin.jvm.functions.Function2 r9, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r10) {
        /*
            boolean r0 = r10 instanceof kotlinx.coroutines.TimeoutKt$withTimeoutOrNull$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            kotlinx.coroutines.TimeoutKt$withTimeoutOrNull$1 r0 = (kotlinx.coroutines.TimeoutKt$withTimeoutOrNull$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.TimeoutKt$withTimeoutOrNull$1 r0 = new kotlinx.coroutines.TimeoutKt$withTimeoutOrNull$1
            r0.<init>(r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x003a
            if (r2 != r4) goto L_0x0032
            java.lang.Object r7 = r0.L$1
            kotlin.jvm.internal.Ref$ObjectRef r7 = (kotlin.jvm.internal.Ref$ObjectRef) r7
            java.lang.Object r8 = r0.L$0
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)     // Catch:{ TimeoutCancellationException -> 0x0030 }
            goto L_0x005f
        L_0x0030:
            r8 = move-exception
            goto L_0x0062
        L_0x0032:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x003a:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            r5 = 0
            int r10 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r10 > 0) goto L_0x0044
            return r3
        L_0x0044:
            kotlin.jvm.internal.Ref$ObjectRef r10 = new kotlin.jvm.internal.Ref$ObjectRef
            r10.<init>()
            r0.L$0 = r9     // Catch:{ TimeoutCancellationException -> 0x0060 }
            r0.L$1 = r10     // Catch:{ TimeoutCancellationException -> 0x0060 }
            r0.J$0 = r7     // Catch:{ TimeoutCancellationException -> 0x0060 }
            r0.label = r4     // Catch:{ TimeoutCancellationException -> 0x0060 }
            oOOO0O0O.oO0oOoO0.oo0o0Oo r2 = new oOOO0O0O.oO0oOoO0.oo0o0Oo     // Catch:{ TimeoutCancellationException -> 0x0060 }
            r2.<init>(r7, r0)     // Catch:{ TimeoutCancellationException -> 0x0060 }
            r10.element = r2     // Catch:{ TimeoutCancellationException -> 0x0060 }
            java.lang.Object r10 = OooO0O0(r2, r9)     // Catch:{ TimeoutCancellationException -> 0x0060 }
            if (r10 != r1) goto L_0x005f
            return r1
        L_0x005f:
            return r10
        L_0x0060:
            r8 = move-exception
            r7 = r10
        L_0x0062:
            oOOO0O0O.oO0oOoO0.OoooOoO r9 = r8.coroutine
            T r7 = r7.element
            if (r9 != r7) goto L_0x0069
            return r3
        L_0x0069:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.HISPj7KHQ7.OooO0o(long, kotlin.jvm.functions.Function2, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public static final Object OooO0o0(long j, Function2 function2, C9872eyd3OXAZgV eyd3oxazgv) {
        if (j > 0) {
            Object OooO0O0 = OooO0O0(new oo0o0Oo(j, eyd3oxazgv), function2);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            return OooO0O0;
        }
        throw new TimeoutCancellationException("Timed out immediately");
    }

    public static final Object OooO0oO(long j, Function2 function2, C9872eyd3OXAZgV eyd3oxazgv) {
        return OooO0o(OooO0OO(j), function2, eyd3oxazgv);
    }

    public static final Object OyIbF7L6XB(C9869SJowARcXwM sJowARcXwM, Function2 function2) {
        C9869SJowARcXwM sJowARcXwM2;
        C8381Oooo0O0 oooo0O0;
        Thread currentThread = Thread.currentThread();
        C9864DxDJysLV5r dxDJysLV5r = C9864DxDJysLV5r.o0000OO0;
        C9863BsUTWEAMAI bsUTWEAMAI = (C9863BsUTWEAMAI) sJowARcXwM.get(dxDJysLV5r);
        if (bsUTWEAMAI == null) {
            oooo0O0 = o0Oo0oo.Wja3o2vx62();
            sJowARcXwM2 = Wja3o2vx62.HISPj7KHQ7(EmptyCoroutineContext.INSTANCE, sJowARcXwM.plus(oooo0O0), true);
            if (sJowARcXwM2 != C8374OooOooO.HISPj7KHQ7() && sJowARcXwM2.get(dxDJysLV5r) == null) {
                sJowARcXwM2 = sJowARcXwM2.plus(C8374OooOooO.HISPj7KHQ7());
            }
        } else {
            if (bsUTWEAMAI instanceof C8381Oooo0O0) {
                C8381Oooo0O0 oooo0O02 = (C8381Oooo0O0) bsUTWEAMAI;
            }
            oooo0O0 = o0Oo0oo.HISPj7KHQ7();
            sJowARcXwM2 = Wja3o2vx62.HISPj7KHQ7(EmptyCoroutineContext.INSTANCE, sJowARcXwM, true);
            if (sJowARcXwM2 != C8374OooOooO.HISPj7KHQ7() && sJowARcXwM2.get(dxDJysLV5r) == null) {
                sJowARcXwM2 = sJowARcXwM2.plus(C8374OooOooO.HISPj7KHQ7());
            }
        }
        C8407R7N8DF4OVS r7n8df4ovs = new C8407R7N8DF4OVS(sJowARcXwM2, currentThread, oooo0O0);
        CoroutineStart.DEFAULT.invoke(function2, r7n8df4ovs, r7n8df4ovs);
        return r7n8df4ovs.ooOO();
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object R7N8DF4OVS(java.util.ArrayList r4, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r5) {
        /*
            boolean r0 = r5 instanceof kotlinx.coroutines.AwaitKt$joinAll$3
            if (r0 == 0) goto L_0x0013
            r0 = r5
            kotlinx.coroutines.AwaitKt$joinAll$3 r0 = (kotlinx.coroutines.AwaitKt$joinAll$3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.AwaitKt$joinAll$3 r0 = new kotlinx.coroutines.AwaitKt$joinAll$3
            r0.<init>(r5)
        L_0x0018:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            java.lang.Object r4 = r0.L$0
            java.util.Iterator r4 = (java.util.Iterator) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r5)
            goto L_0x003a
        L_0x002b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0033:
            kotlin.Wja3o2vx62.Wja3o2vx62(r5)
            java.util.Iterator r4 = r4.iterator()
        L_0x003a:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0051
            java.lang.Object r5 = r4.next()
            oOOO0O0O.oO0oOoO0.OoooOoO r5 = (oOOO0O0O.oO0oOoO0.C8395OoooOoO) r5
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r5.OoooOoO(r0)
            if (r5 != r1) goto L_0x003a
            return r1
        L_0x0051:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.HISPj7KHQ7.R7N8DF4OVS(java.util.ArrayList, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public static /* synthetic */ o0ooOOo SJowARcXwM(C8365OooOo0 oooOo0, C9869SJowARcXwM sJowARcXwM, CoroutineStart coroutineStart, Function2 function2, int i) {
        if ((i & 1) != 0) {
            sJowARcXwM = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return cWbN6pumKk(oooOo0, sJowARcXwM, coroutineStart, function2);
    }

    public static final Object Wja3o2vx62(Collection collection, C9872eyd3OXAZgV eyd3oxazgv) {
        return collection.isEmpty() ? EmptyList.INSTANCE : new C8342BsUTWEAMAI((C8370OooOoO0[]) collection.toArray(new C8370OooOoO0[0])).eyd3OXAZgV(eyd3oxazgv);
    }

    /* JADX WARNING: type inference failed for: r2v3, types: [oOOO0O0O.oO0oOoO0.HISPj7KHQ7] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final oOOO0O0O.oO0oOoO0.o0ooOOo cWbN6pumKk(oOOO0O0O.oO0oOoO0.C8365OooOo0 r1, oOOO0O0O.oOo00OoO.C9869SJowARcXwM r2, kotlinx.coroutines.CoroutineStart r3, kotlin.jvm.functions.Function2 r4) {
        /*
            oOOO0O0O.oOo00OoO.SJowARcXwM r1 = kotlinx.coroutines.Wja3o2vx62.Wja3o2vx62(r1, r2)
            boolean r2 = r3.isLazy()
            if (r2 == 0) goto L_0x0010
            oOOO0O0O.oO0oOoO0.ooOO r2 = new oOOO0O0O.oO0oOoO0.ooOO
            r2.<init>(r1, r4)
            goto L_0x0016
        L_0x0010:
            oOOO0O0O.oO0oOoO0.o0ooOOo r2 = new oOOO0O0O.oO0oOoO0.o0ooOOo
            r0 = 1
            r2.<init>(r1, r0)
        L_0x0016:
            r3.invoke(r4, r2, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.HISPj7KHQ7.cWbN6pumKk(oOOO0O0O.oO0oOoO0.OooOo0, oOOO0O0O.oOo00OoO.SJowARcXwM, kotlinx.coroutines.CoroutineStart, kotlin.jvm.functions.Function2):oOOO0O0O.oO0oOoO0.o0ooOOo");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.coroutines.intrinsics.CoroutineSingletons eyd3OXAZgV(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r4) {
        /*
            boolean r0 = r4 instanceof kotlinx.coroutines.DelayKt$awaitCancellation$1
            if (r0 == 0) goto L_0x0013
            r0 = r4
            kotlinx.coroutines.DelayKt$awaitCancellation$1 r0 = (kotlinx.coroutines.DelayKt$awaitCancellation$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.DelayKt$awaitCancellation$1 r0 = new kotlinx.coroutines.DelayKt$awaitCancellation$1
            r0.<init>(r4)
        L_0x0018:
            java.lang.Object r4 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x002f
            if (r2 == r3) goto L_0x002b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L_0x002b:
            kotlin.Wja3o2vx62.Wja3o2vx62(r4)
            goto L_0x0047
        L_0x002f:
            kotlin.Wja3o2vx62.Wja3o2vx62(r4)
            r0.label = r3
            oOOO0O0O.oO0oOoO0.OooO0O0 r4 = new oOOO0O0O.oO0oOoO0.OooO0O0
            oOOO0O0O.oOo00OoO.eyd3OXAZgV r0 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo0o0(r0)
            r4.<init>(r3, r0)
            r4.OooOO0()
            java.lang.Object r4 = r4.OooO()
            if (r4 != r1) goto L_0x0047
            return r1
        L_0x0047:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.HISPj7KHQ7.eyd3OXAZgV(oOOO0O0O.oOo00OoO.eyd3OXAZgV):kotlin.coroutines.intrinsics.CoroutineSingletons");
    }
}
