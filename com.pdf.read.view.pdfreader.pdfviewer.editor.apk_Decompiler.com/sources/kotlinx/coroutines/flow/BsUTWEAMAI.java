package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.DxDJysLV5r;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OOOOOo.C4022HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8362OooOOo0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oOoO0.o0ooOOo;
import oOOO0O0O.oO0oOoo.C8440Wja3o2vx62;
import oOOO0O0O.oO0oOoo.OooO00o;
import oOOO0O0O.oO0oOoo.SJowARcXwM;
import oOOO0O0O.oO0oOoo0.C8465OooOo0;
import oOOO0O0O.oO0oOoo0.C8491OoooOO0;
import oOOO0O0O.oO0oOoo0.C8492OoooOOO;
import oOOO0O0O.oO0oOoo0.C8499OooooO0;
import oOOO0O0O.oO0oOoo0.C8500OooooOO;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oO0oOoo0.C8513o0OoOo0;
import oOOO0O0O.oO0oOooo.C8515BsUTWEAMAI;
import oOOO0O0O.oO0oOooo.C8516DxDJysLV5r;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class BsUTWEAMAI {
    public static final Wja3o2vx62 BsUTWEAMAI(Function2 function2) {
        return new Wja3o2vx62(function2, EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND);
    }

    public static C8507R7N8DF4OVS DxDJysLV5r(C8507R7N8DF4OVS r7n8df4ovs, int i) {
        BufferOverflow bufferOverflow = BufferOverflow.SUSPEND;
        if (i >= 0 || i == -2 || i == -1) {
            if (i == -1) {
                bufferOverflow = BufferOverflow.DROP_OLDEST;
                i = 0;
            }
            int i2 = i;
            BufferOverflow bufferOverflow2 = bufferOverflow;
            return r7n8df4ovs instanceof SJowARcXwM ? C8440Wja3o2vx62.HISPj7KHQ7((SJowARcXwM) r7n8df4ovs, (C9869SJowARcXwM) null, i2, bufferOverflow2, 1) : new oOOO0O0O.oO0oOoo.BsUTWEAMAI(r7n8df4ovs, (C9869SJowARcXwM) null, i2, bufferOverflow2, 2);
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ").toString());
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.coroutines.intrinsics.CoroutineSingletons HISPj7KHQ7(oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk r4, java.lang.Object r5, java.lang.Object r6, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            boolean r0 = r7 instanceof kotlinx.coroutines.flow.FlowKt__LimitKt$emitAbort$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            kotlinx.coroutines.flow.FlowKt__LimitKt$emitAbort$1 r0 = (kotlinx.coroutines.flow.FlowKt__LimitKt$emitAbort$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.flow.FlowKt__LimitKt$emitAbort$1 r0 = new kotlinx.coroutines.flow.FlowKt__LimitKt$emitAbort$1
            r0.<init>(r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 == r3) goto L_0x002b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x002b:
            java.lang.Object r6 = r0.L$0
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x003f
        L_0x0031:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r4 = r4.emit(r5, r0)
            if (r4 != r1) goto L_0x003f
            return r1
        L_0x003f:
            kotlinx.coroutines.flow.internal.AbortFlowException r4 = new kotlinx.coroutines.flow.internal.AbortFlowException
            r4.<init>(r6)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.BsUTWEAMAI.HISPj7KHQ7(oOOO0O0O.oO0oOoo0.cWbN6pumKk, java.lang.Object, java.lang.Object, oOOO0O0O.oOo00OoO.eyd3OXAZgV):kotlin.coroutines.intrinsics.CoroutineSingletons");
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object OooO00o(oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS r5, kotlin.jvm.functions.Function2 r6, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            boolean r0 = r7 instanceof kotlinx.coroutines.flow.FlowKt__ReduceKt$first$3
            if (r0 == 0) goto L_0x0013
            r0 = r7
            kotlinx.coroutines.flow.FlowKt__ReduceKt$first$3 r0 = (kotlinx.coroutines.flow.FlowKt__ReduceKt$first$3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.flow.FlowKt__ReduceKt$first$3 r0 = new kotlinx.coroutines.flow.FlowKt__ReduceKt$first$3
            r0.<init>(r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            oOOO0O0O.oO0oo00O.OooOOOo r3 = oOOO0O0O.oO0oOoo.C8440Wja3o2vx62.Wja3o2vx62
            r4 = 1
            if (r2 == 0) goto L_0x003f
            if (r2 != r4) goto L_0x0037
            java.lang.Object r5 = r0.L$2
            kotlinx.coroutines.flow.OooOOO0 r5 = (kotlinx.coroutines.flow.OooOOO0) r5
            java.lang.Object r6 = r0.L$1
            kotlin.jvm.internal.Ref$ObjectRef r6 = (kotlin.jvm.internal.Ref$ObjectRef) r6
            java.lang.Object r0 = r0.L$0
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)     // Catch:{ AbortFlowException -> 0x0035 }
            goto L_0x0065
        L_0x0035:
            r7 = move-exception
            goto L_0x0061
        L_0x0037:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x003f:
            kotlin.jvm.internal.Ref$ObjectRef r7 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOOOO(r7)
            r7.element = r3
            kotlinx.coroutines.flow.OooOOO0 r2 = new kotlinx.coroutines.flow.OooOOO0
            r2.<init>(r6, r7)
            r0.L$0 = r6     // Catch:{ AbortFlowException -> 0x005c }
            r0.L$1 = r7     // Catch:{ AbortFlowException -> 0x005c }
            r0.L$2 = r2     // Catch:{ AbortFlowException -> 0x005c }
            r0.label = r4     // Catch:{ AbortFlowException -> 0x005c }
            java.lang.Object r5 = r5.collect(r2, r0)     // Catch:{ AbortFlowException -> 0x005c }
            if (r5 != r1) goto L_0x0059
            goto L_0x0069
        L_0x0059:
            r0 = r6
            r6 = r7
            goto L_0x0065
        L_0x005c:
            r5 = move-exception
            r0 = r6
            r6 = r7
            r7 = r5
            r5 = r2
        L_0x0061:
            java.lang.Object r1 = r7.owner
            if (r1 != r5) goto L_0x007e
        L_0x0065:
            T r1 = r6.element
            if (r1 == r3) goto L_0x006a
        L_0x0069:
            return r1
        L_0x006a:
            java.util.NoSuchElementException r5 = new java.util.NoSuchElementException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Expected at least one element matching the predicate "
            r6.<init>(r7)
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L_0x007e:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.BsUTWEAMAI.OooO00o(oOOO0O0O.oO0oOoo0.R7N8DF4OVS, kotlin.jvm.functions.Function2, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object OooO0O0(oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            boolean r0 = r6 instanceof kotlinx.coroutines.flow.FlowKt__ReduceKt$first$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            kotlinx.coroutines.flow.FlowKt__ReduceKt$first$1 r0 = (kotlinx.coroutines.flow.FlowKt__ReduceKt$first$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.flow.FlowKt__ReduceKt$first$1 r0 = new kotlinx.coroutines.flow.FlowKt__ReduceKt$first$1
            r0.<init>(r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            oOOO0O0O.oO0oo00O.OooOOOo r3 = oOOO0O0O.oO0oOoo.C8440Wja3o2vx62.Wja3o2vx62
            r4 = 1
            if (r2 == 0) goto L_0x003b
            if (r2 != r4) goto L_0x0033
            java.lang.Object r5 = r0.L$1
            oOOO0O0O.oO0oOoo0.OooOo0O r5 = (oOOO0O0O.oO0oOoo0.C8467OooOo0O) r5
            java.lang.Object r0 = r0.L$0
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref$ObjectRef) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)     // Catch:{ AbortFlowException -> 0x0031 }
            goto L_0x005d
        L_0x0031:
            r6 = move-exception
            goto L_0x0059
        L_0x0033:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x003b:
            kotlin.jvm.internal.Ref$ObjectRef r6 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOOOO(r6)
            r6.element = r3
            oOOO0O0O.oO0oOoo0.OooOo0O r2 = new oOOO0O0O.oO0oOoo0.OooOo0O
            r2.<init>(r6)
            r0.L$0 = r6     // Catch:{ AbortFlowException -> 0x0055 }
            r0.L$1 = r2     // Catch:{ AbortFlowException -> 0x0055 }
            r0.label = r4     // Catch:{ AbortFlowException -> 0x0055 }
            java.lang.Object r5 = r5.collect(r2, r0)     // Catch:{ AbortFlowException -> 0x0055 }
            if (r5 != r1) goto L_0x0053
            goto L_0x0061
        L_0x0053:
            r0 = r6
            goto L_0x005d
        L_0x0055:
            r5 = move-exception
            r0 = r6
            r6 = r5
            r5 = r2
        L_0x0059:
            java.lang.Object r1 = r6.owner
            if (r1 != r5) goto L_0x006a
        L_0x005d:
            T r1 = r0.element
            if (r1 == r3) goto L_0x0062
        L_0x0061:
            return r1
        L_0x0062:
            java.util.NoSuchElementException r5 = new java.util.NoSuchElementException
            java.lang.String r6 = "Expected at least one element"
            r5.<init>(r6)
            throw r5
        L_0x006a:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.BsUTWEAMAI.OooO0O0(oOOO0O0O.oO0oOoo0.R7N8DF4OVS, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object OooO0OO(oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS r4, kotlin.jvm.functions.Function2 r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            boolean r0 = r6 instanceof kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$3
            if (r0 == 0) goto L_0x0013
            r0 = r6
            kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$3 r0 = (kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$3 r0 = new kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$3
            r0.<init>(r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0039
            if (r2 != r3) goto L_0x0031
            java.lang.Object r4 = r0.L$1
            kotlinx.coroutines.flow.OooOOO r4 = (kotlinx.coroutines.flow.OooOOO) r4
            java.lang.Object r5 = r0.L$0
            kotlin.jvm.internal.Ref$ObjectRef r5 = (kotlin.jvm.internal.Ref$ObjectRef) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)     // Catch:{ AbortFlowException -> 0x002f }
            goto L_0x0059
        L_0x002f:
            r6 = move-exception
            goto L_0x0055
        L_0x0031:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0039:
            kotlin.jvm.internal.Ref$ObjectRef r6 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOOOO(r6)
            kotlinx.coroutines.flow.OooOOO r2 = new kotlinx.coroutines.flow.OooOOO
            r2.<init>(r5, r6)
            r0.L$0 = r6     // Catch:{ AbortFlowException -> 0x0051 }
            r0.L$1 = r2     // Catch:{ AbortFlowException -> 0x0051 }
            r0.label = r3     // Catch:{ AbortFlowException -> 0x0051 }
            java.lang.Object r4 = r4.collect(r2, r0)     // Catch:{ AbortFlowException -> 0x0051 }
            if (r4 != r1) goto L_0x004f
            goto L_0x005b
        L_0x004f:
            r5 = r6
            goto L_0x0059
        L_0x0051:
            r4 = move-exception
            r5 = r6
            r6 = r4
            r4 = r2
        L_0x0055:
            java.lang.Object r0 = r6.owner
            if (r0 != r4) goto L_0x005c
        L_0x0059:
            T r1 = r5.element
        L_0x005b:
            return r1
        L_0x005c:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.BsUTWEAMAI.OooO0OO(oOOO0O0O.oO0oOoo0.R7N8DF4OVS, kotlin.jvm.functions.Function2, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object OooO0Oo(oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS r4, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r5) {
        /*
            boolean r0 = r5 instanceof kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$1
            if (r0 == 0) goto L_0x0013
            r0 = r5
            kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$1 r0 = (kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$1 r0 = new kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$1
            r0.<init>(r5)
        L_0x0018:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0039
            if (r2 != r3) goto L_0x0031
            java.lang.Object r4 = r0.L$1
            oOOO0O0O.oO0oOoo0.OooOo0o r4 = (oOOO0O0O.oO0oOoo0.C8468OooOo0o) r4
            java.lang.Object r0 = r0.L$0
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref$ObjectRef) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r5)     // Catch:{ AbortFlowException -> 0x002f }
            goto L_0x0059
        L_0x002f:
            r5 = move-exception
            goto L_0x0055
        L_0x0031:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0039:
            kotlin.jvm.internal.Ref$ObjectRef r5 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOOOO(r5)
            oOOO0O0O.oO0oOoo0.OooOo0o r2 = new oOOO0O0O.oO0oOoo0.OooOo0o
            r2.<init>(r5)
            r0.L$0 = r5     // Catch:{ AbortFlowException -> 0x0051 }
            r0.L$1 = r2     // Catch:{ AbortFlowException -> 0x0051 }
            r0.label = r3     // Catch:{ AbortFlowException -> 0x0051 }
            java.lang.Object r4 = r4.collect(r2, r0)     // Catch:{ AbortFlowException -> 0x0051 }
            if (r4 != r1) goto L_0x004f
            goto L_0x005b
        L_0x004f:
            r0 = r5
            goto L_0x0059
        L_0x0051:
            r4 = move-exception
            r0 = r5
            r5 = r4
            r4 = r2
        L_0x0055:
            java.lang.Object r1 = r5.owner
            if (r1 != r4) goto L_0x005c
        L_0x0059:
            T r1 = r0.element
        L_0x005b:
            return r1
        L_0x005c:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.BsUTWEAMAI.OooO0Oo(oOOO0O0O.oO0oOoo0.R7N8DF4OVS, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public static final o0ooOOo OooO0o(C8507R7N8DF4OVS r7n8df4ovs, C8365OooOo0 oooOo0) {
        return HISPj7KHQ7.SJowARcXwM(oooOo0, (C9869SJowARcXwM) null, (CoroutineStart) null, new FlowKt__CollectKt$launchIn$1(r7n8df4ovs, (C9872eyd3OXAZgV<? super FlowKt__CollectKt$launchIn$1>) null), 3);
    }

    public static final C8507R7N8DF4OVS OooO0o0(C8507R7N8DF4OVS r7n8df4ovs, C9869SJowARcXwM sJowARcXwM) {
        if (sJowARcXwM.get(C8362OooOOo0.o0000OO) == null) {
            return sJowARcXwM.equals(EmptyCoroutineContext.INSTANCE) ? r7n8df4ovs : r7n8df4ovs instanceof SJowARcXwM ? C8440Wja3o2vx62.HISPj7KHQ7((SJowARcXwM) r7n8df4ovs, sJowARcXwM, 0, (BufferOverflow) null, 6) : new oOOO0O0O.oO0oOoo.BsUTWEAMAI(r7n8df4ovs, sJowARcXwM, 0, (BufferOverflow) null, 12);
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + sJowARcXwM).toString());
    }

    public static final DxDJysLV5r OooO0oO(C8507R7N8DF4OVS r7n8df4ovs, Function2 function2) {
        int i = C8465OooOo0.HISPj7KHQ7;
        return new DxDJysLV5r(new FlowKt__MergeKt$mapLatest$1(function2, (C9872eyd3OXAZgV<? super FlowKt__MergeKt$mapLatest$1>) null), r7n8df4ovs, EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND);
    }

    public static final C8492OoooOOO OooO0oo(C8507R7N8DF4OVS r7n8df4ovs, C8365OooOo0 oooOo0, C8500OooooOO oooooOO, Object obj) {
        C4022HISPj7KHQ7 hISPj7KHQ7;
        kotlinx.coroutines.flow.internal.HISPj7KHQ7 hISPj7KHQ72;
        C8507R7N8DF4OVS cWbN6pumKk;
        C8515BsUTWEAMAI.OooOo0o.getClass();
        C8516DxDJysLV5r.HISPj7KHQ7();
        if (!(r7n8df4ovs instanceof kotlinx.coroutines.flow.internal.HISPj7KHQ7) || (cWbN6pumKk = hISPj7KHQ72.cWbN6pumKk()) == null) {
            BufferOverflow bufferOverflow = BufferOverflow.SUSPEND;
            hISPj7KHQ7 = new C4022HISPj7KHQ7(11, r7n8df4ovs, EmptyCoroutineContext.INSTANCE);
        } else {
            int i = (hISPj7KHQ72 = (kotlinx.coroutines.flow.internal.HISPj7KHQ7) r7n8df4ovs).o0000OO;
            if (i == -3 || i == -2 || i == 0) {
                BufferOverflow bufferOverflow2 = BufferOverflow.SUSPEND;
            }
            hISPj7KHQ7 = new C4022HISPj7KHQ7(11, cWbN6pumKk, hISPj7KHQ72.o0000OO0);
        }
        C7031OooOo0o HISPj7KHQ7 = C8503Oooooo0.HISPj7KHQ7(obj);
        return new C8492OoooOOO(HISPj7KHQ7, HISPj7KHQ7.cWbN6pumKk(oooOo0, (C9869SJowARcXwM) hISPj7KHQ7.o0000OOO, C8255OooO0o0.OooO0o(oooooOO, C8499OooooO0.Wja3o2vx62()) ? CoroutineStart.DEFAULT : CoroutineStart.UNDISPATCHED, new FlowKt__ShareKt$launchSharing$1(oooooOO, (C8507R7N8DF4OVS) hISPj7KHQ7.o0000OO, HISPj7KHQ7, obj, (C9872eyd3OXAZgV<? super FlowKt__ShareKt$launchSharing$1>) null)));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:39:0x009d, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x009e, code lost:
        if (r8 != false) goto L_0x00a0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00a0, code lost:
        kotlinx.coroutines.channels.Wja3o2vx62.DxDJysLV5r(r7, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00a3, code lost:
        throw r9;
     */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0071 A[Catch:{ all -> 0x009d }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0072 A[Catch:{ all -> 0x009d }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x007e A[Catch:{ all -> 0x009d }] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object OyIbF7L6XB(oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk r6, oOOO0O0O.oO0oOooo.C8525OooO0oO r7, boolean r8, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r9) {
        /*
            boolean r0 = r9 instanceof kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1 r0 = (kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1 r0 = new kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1
            r0.<init>(r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0056
            if (r2 == r4) goto L_0x0044
            if (r2 != r3) goto L_0x003c
            boolean r8 = r0.Z$0
            java.lang.Object r6 = r0.L$2
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r6 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r6
            java.lang.Object r7 = r0.L$1
            oOOO0O0O.oO0oOooo.OooO0oO r7 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r7
            java.lang.Object r2 = r0.L$0
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r2 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)     // Catch:{ all -> 0x003a }
        L_0x0037:
            r9 = r6
            r6 = r2
            goto L_0x0061
        L_0x003a:
            r6 = move-exception
            goto L_0x009c
        L_0x003c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0044:
            boolean r8 = r0.Z$0
            java.lang.Object r6 = r0.L$2
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r6 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r6
            java.lang.Object r7 = r0.L$1
            oOOO0O0O.oO0oOooo.OooO0oO r7 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r7
            java.lang.Object r2 = r0.L$0
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r2 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)     // Catch:{ all -> 0x003a }
            goto L_0x0076
        L_0x0056:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            boolean r9 = r6 instanceof oOOO0O0O.oO0oOoo0.C8513o0OoOo0
            if (r9 != 0) goto L_0x00a4
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r9 = r7.iterator()     // Catch:{ all -> 0x003a }
        L_0x0061:
            r0.L$0 = r6     // Catch:{ all -> 0x003a }
            r0.L$1 = r7     // Catch:{ all -> 0x003a }
            r0.L$2 = r9     // Catch:{ all -> 0x003a }
            r0.Z$0 = r8     // Catch:{ all -> 0x003a }
            r0.label = r4     // Catch:{ all -> 0x003a }
            java.lang.Object r2 = r9.Wja3o2vx62(r0)     // Catch:{ all -> 0x003a }
            if (r2 != r1) goto L_0x0072
            return r1
        L_0x0072:
            r5 = r2
            r2 = r6
            r6 = r9
            r9 = r5
        L_0x0076:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch:{ all -> 0x003a }
            boolean r9 = r9.booleanValue()     // Catch:{ all -> 0x003a }
            if (r9 == 0) goto L_0x0093
            java.lang.Object r9 = r6.eyd3OXAZgV()     // Catch:{ all -> 0x003a }
            r0.L$0 = r2     // Catch:{ all -> 0x003a }
            r0.L$1 = r7     // Catch:{ all -> 0x003a }
            r0.L$2 = r6     // Catch:{ all -> 0x003a }
            r0.Z$0 = r8     // Catch:{ all -> 0x003a }
            r0.label = r3     // Catch:{ all -> 0x003a }
            java.lang.Object r9 = r2.emit(r9, r0)     // Catch:{ all -> 0x003a }
            if (r9 != r1) goto L_0x0037
            return r1
        L_0x0093:
            if (r8 == 0) goto L_0x0099
            r6 = 0
            r7.Wja3o2vx62(r6)
        L_0x0099:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L_0x009c:
            throw r6     // Catch:{ all -> 0x009d }
        L_0x009d:
            r9 = move-exception
            if (r8 == 0) goto L_0x00a3
            kotlinx.coroutines.channels.Wja3o2vx62.DxDJysLV5r(r7, r6)
        L_0x00a3:
            throw r9
        L_0x00a4:
            oOOO0O0O.oO0oOoo0.o0OoOo0 r6 = (oOOO0O0O.oO0oOoo0.C8513o0OoOo0) r6
            java.lang.Throwable r6 = r6.o0000OO0
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.BsUTWEAMAI.OyIbF7L6XB(oOOO0O0O.oO0oOoo0.cWbN6pumKk, oOOO0O0O.oO0oOooo.OooO0oO, boolean, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.io.Serializable R7N8DF4OVS(oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS r4, oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            boolean r0 = r6 instanceof kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$1 r0 = (kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$1 r0 = new kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$1
            r0.<init>(r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            java.lang.Object r4 = r0.L$0
            kotlin.jvm.internal.Ref$ObjectRef r4 = (kotlin.jvm.internal.Ref$ObjectRef) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)     // Catch:{ all -> 0x002b }
            goto L_0x004a
        L_0x002b:
            r5 = move-exception
            r1 = r5
            goto L_0x004f
        L_0x002e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0036:
            kotlin.jvm.internal.Ref$ObjectRef r6 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOOOO(r6)
            kotlinx.coroutines.flow.OooO0o0 r2 = new kotlinx.coroutines.flow.OooO0o0     // Catch:{ all -> 0x004c }
            r2.<init>(r5, r6)     // Catch:{ all -> 0x004c }
            r0.L$0 = r6     // Catch:{ all -> 0x004c }
            r0.label = r3     // Catch:{ all -> 0x004c }
            java.lang.Object r4 = r4.collect(r2, r0)     // Catch:{ all -> 0x004c }
            if (r4 != r1) goto L_0x004a
            goto L_0x0080
        L_0x004a:
            r1 = 0
            goto L_0x0080
        L_0x004c:
            r4 = move-exception
            r1 = r4
            r4 = r6
        L_0x004f:
            T r4 = r4.element
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            if (r4 == 0) goto L_0x005b
            boolean r5 = r4.equals(r1)
            if (r5 != 0) goto L_0x007d
        L_0x005b:
            oOOO0O0O.oOo00OoO.SJowARcXwM r5 = r0.getContext()
            oOOO0O0O.oO0oOoO0.OooOOo0 r6 = oOOO0O0O.oO0oOoO0.C8362OooOOo0.o0000OO
            oOOO0O0O.oOo00OoO.R7N8DF4OVS r5 = r5.get(r6)
            oOOO0O0O.oO0oOoO0.OoooOoO r5 = (oOOO0O0O.oO0oOoO0.C8395OoooOoO) r5
            if (r5 == 0) goto L_0x007e
            boolean r6 = r5.o00000o0()
            if (r6 != 0) goto L_0x0070
            goto L_0x007e
        L_0x0070:
            java.util.concurrent.CancellationException r5 = r5.OooOOoo()
            if (r5 == 0) goto L_0x007e
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L_0x007d
            goto L_0x007e
        L_0x007d:
            throw r1
        L_0x007e:
            if (r4 != 0) goto L_0x0081
        L_0x0080:
            return r1
        L_0x0081:
            boolean r5 = r1 instanceof java.util.concurrent.CancellationException
            if (r5 == 0) goto L_0x0089
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooO0O0(r4, r1)
            throw r4
        L_0x0089:
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooO0O0(r1, r4)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.BsUTWEAMAI.R7N8DF4OVS(oOOO0O0O.oO0oOoo0.R7N8DF4OVS, oOOO0O0O.oO0oOoo0.cWbN6pumKk, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.io.Serializable");
    }

    public static final Object SJowARcXwM(C8507R7N8DF4OVS r7n8df4ovs, C8510cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV eyd3oxazgv) {
        if (!(cwbn6pumkk instanceof C8513o0OoOo0)) {
            Object collect = r7n8df4ovs.collect(cwbn6pumkk, eyd3oxazgv);
            return collect == CoroutineSingletons.COROUTINE_SUSPENDED ? collect : Unit.INSTANCE;
        }
        throw ((C8513o0OoOo0) cwbn6pumkk).o0000OO0;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: java.lang.Throwable} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object Wja3o2vx62(oOOO0O0O.oO0oOoo0.C8513o0OoOo0 r4, kotlin.jvm.functions.Function3 r5, java.lang.Throwable r6, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            boolean r0 = r7 instanceof kotlinx.coroutines.flow.FlowKt__EmittersKt$invokeSafely$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            kotlinx.coroutines.flow.FlowKt__EmittersKt$invokeSafely$1 r0 = (kotlinx.coroutines.flow.FlowKt__EmittersKt$invokeSafely$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.flow.FlowKt__EmittersKt$invokeSafely$1 r0 = new kotlinx.coroutines.flow.FlowKt__EmittersKt$invokeSafely$1
            r0.<init>(r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            java.lang.Object r4 = r0.L$0
            r6 = r4
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)     // Catch:{ all -> 0x002c }
            goto L_0x0044
        L_0x002c:
            r4 = move-exception
            goto L_0x0047
        L_0x002e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0036:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            r0.L$0 = r6     // Catch:{ all -> 0x002c }
            r0.label = r3     // Catch:{ all -> 0x002c }
            java.lang.Object r4 = r5.invoke(r4, r6, r0)     // Catch:{ all -> 0x002c }
            if (r4 != r1) goto L_0x0044
            goto L_0x0046
        L_0x0044:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x0046:
            return r1
        L_0x0047:
            if (r6 == 0) goto L_0x004e
            if (r6 == r4) goto L_0x004e
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooO0O0(r4, r6)
        L_0x004e:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.BsUTWEAMAI.Wja3o2vx62(oOOO0O0O.oO0oOoo0.o0OoOo0, kotlin.jvm.functions.Function3, java.lang.Throwable, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public static final Object cWbN6pumKk(C8507R7N8DF4OVS r7n8df4ovs, Function2 function2, C9872eyd3OXAZgV eyd3oxazgv) {
        Object collect = DxDJysLV5r(OooO0oO(r7n8df4ovs, function2), 0).collect(OooO00o.o0000OO0, eyd3oxazgv);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (collect != coroutineSingletons) {
            collect = Unit.INSTANCE;
        }
        return collect == coroutineSingletons ? collect : Unit.INSTANCE;
    }

    public static final C8492OoooOOO eyd3OXAZgV(C8491OoooOO0 ooooOO0) {
        return new C8492OoooOOO(ooooOO0, (C8395OoooOoO) null);
    }
}
