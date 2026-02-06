package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOooo.C8522OooO0Oo;
import oOOO0O0O.oO0oOooo.C8525OooO0oO;
import oOOO0O0O.oO0oOooo.C8526OooO0oo;
import oOOO0O0O.oO0oOooo.C8528OyIbF7L6XB;
import oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS;
import oOOO0O0O.oO0oOooo.C8530SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class Wja3o2vx62 {
    /* JADX WARNING: type inference failed for: r6v3, types: [oOOO0O0O.oOo00OoO.eyd3OXAZgV, oOOO0O0O.oO0oOooo.OooO0Oo, oOOO0O0O.oO0oOooo.R7N8DF4OVS, java.lang.Object] */
    public static C8522OooO0Oo BsUTWEAMAI(C8365OooOo0 oooOo0, int i, Function2 function2, int i2) {
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        if ((i2 & 2) != 0) {
            i = 0;
        }
        BufferOverflow bufferOverflow = BufferOverflow.SUSPEND;
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        ? r7n8df4ovs = new C8529R7N8DF4OVS(kotlinx.coroutines.Wja3o2vx62.Wja3o2vx62(oooOo0, emptyCoroutineContext), C4651Wja3o2vx62.HISPj7KHQ7(i, 4, bufferOverflow));
        coroutineStart.invoke(function2, r7n8df4ovs, r7n8df4ovs);
        return r7n8df4ovs;
    }

    public static final void DxDJysLV5r(C8525OooO0oO oooO0oO, Throwable th) {
        CancellationException cancellationException = null;
        if (th != null) {
            if (th instanceof CancellationException) {
                cancellationException = (CancellationException) th;
            }
            if (cancellationException == null) {
                cancellationException = eyd3OXAZgV.HISPj7KHQ7("Channel was consumed, consumer had failed", th);
            }
        }
        oooO0oO.Wja3o2vx62(cancellationException);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v3, resolved type: oOOO0O0O.oO0oOooo.OooO0oo} */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x005e, code lost:
        if (kotlinx.coroutines.HISPj7KHQ7.DxDJysLV5r(r8, r0) == r1) goto L_0x007d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x007b, code lost:
        if (kotlinx.coroutines.HISPj7KHQ7.DxDJysLV5r(r6, r0) != r1) goto L_0x0032;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.coroutines.intrinsics.CoroutineSingletons HISPj7KHQ7(long r6, long r8, oOOO0O0O.oO0oOooo.C8526OooO0oo r10, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r11) {
        /*
            boolean r0 = r11 instanceof kotlinx.coroutines.channels.TickerChannelsKt$fixedDelayTicker$1
            if (r0 == 0) goto L_0x0013
            r0 = r11
            kotlinx.coroutines.channels.TickerChannelsKt$fixedDelayTicker$1 r0 = (kotlinx.coroutines.channels.TickerChannelsKt$fixedDelayTicker$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.channels.TickerChannelsKt$fixedDelayTicker$1 r0 = new kotlinx.coroutines.channels.TickerChannelsKt$fixedDelayTicker$1
            r0.<init>(r11)
        L_0x0018:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x0051
            if (r2 == r5) goto L_0x0046
            if (r2 == r4) goto L_0x003c
            if (r2 != r3) goto L_0x0034
            long r6 = r0.J$0
            java.lang.Object r8 = r0.L$0
            oOOO0O0O.oO0oOooo.OooO0oo r8 = (oOOO0O0O.oO0oOooo.C8526OooO0oo) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
        L_0x0032:
            r10 = r8
            goto L_0x0061
        L_0x0034:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x003c:
            long r6 = r0.J$0
            java.lang.Object r8 = r0.L$0
            oOOO0O0O.oO0oOooo.OooO0oo r8 = (oOOO0O0O.oO0oOooo.C8526OooO0oo) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x0071
        L_0x0046:
            long r6 = r0.J$0
            java.lang.Object r8 = r0.L$0
            r10 = r8
            oOOO0O0O.oO0oOooo.OooO0oo r10 = (oOOO0O0O.oO0oOooo.C8526OooO0oo) r10
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x0061
        L_0x0051:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            r0.L$0 = r10
            r0.J$0 = r6
            r0.label = r5
            java.lang.Object r8 = kotlinx.coroutines.HISPj7KHQ7.DxDJysLV5r(r8, r0)
            if (r8 != r1) goto L_0x0061
            goto L_0x007d
        L_0x0061:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            r0.L$0 = r10
            r0.J$0 = r6
            r0.label = r4
            java.lang.Object r8 = r10.OooO0Oo(r8, r0)
            if (r8 != r1) goto L_0x0070
            goto L_0x007d
        L_0x0070:
            r8 = r10
        L_0x0071:
            r0.L$0 = r8
            r0.J$0 = r6
            r0.label = r3
            java.lang.Object r9 = kotlinx.coroutines.HISPj7KHQ7.DxDJysLV5r(r6, r0)
            if (r9 != r1) goto L_0x0032
        L_0x007d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.Wja3o2vx62.HISPj7KHQ7(long, long, oOOO0O0O.oO0oOooo.OooO0oo, oOOO0O0O.oOo00OoO.eyd3OXAZgV):kotlin.coroutines.intrinsics.CoroutineSingletons");
    }

    /* JADX WARNING: Incorrect type for immutable var: ssa=oOOO0O0O.oO0oOooo.OooO0o0, code=oOOO0O0O.oO0oOooo.OooO0oo, for r7v0, types: [oOOO0O0O.oO0oOooo.OooO0o0] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0076 A[Catch:{ all -> 0x0039 }] */
    /* JADX WARNING: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object R7N8DF4OVS(oOOO0O0O.oO0oOooo.C8525OooO0oO r6, oOOO0O0O.oO0oOooo.C8526OooO0oo r7, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r8) {
        /*
            boolean r0 = r8 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toChannel$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toChannel$1 r0 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toChannel$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toChannel$1 r0 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toChannel$1
            r0.<init>(r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0053
            if (r2 == r4) goto L_0x0043
            if (r2 != r3) goto L_0x003b
            java.lang.Object r6 = r0.L$2
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r6 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r6
            java.lang.Object r7 = r0.L$1
            oOOO0O0O.oO0oOooo.OooO0oO r7 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r7
            java.lang.Object r2 = r0.L$0
            oOOO0O0O.oO0oOooo.OooO0oo r2 = (oOOO0O0O.oO0oOooo.C8526OooO0oo) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)     // Catch:{ all -> 0x0039 }
        L_0x0035:
            r8 = r6
            r6 = r7
            r7 = r2
            goto L_0x005a
        L_0x0039:
            r6 = move-exception
            goto L_0x0097
        L_0x003b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0043:
            java.lang.Object r6 = r0.L$2
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r6 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r6
            java.lang.Object r7 = r0.L$1
            oOOO0O0O.oO0oOooo.OooO0oO r7 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r7
            java.lang.Object r2 = r0.L$0
            oOOO0O0O.oO0oOooo.OooO0oo r2 = (oOOO0O0O.oO0oOooo.C8526OooO0oo) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)     // Catch:{ all -> 0x0039 }
            goto L_0x006e
        L_0x0053:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r8 = r6.iterator()     // Catch:{ all -> 0x0095 }
        L_0x005a:
            r0.L$0 = r7     // Catch:{ all -> 0x0095 }
            r0.L$1 = r6     // Catch:{ all -> 0x0095 }
            r0.L$2 = r8     // Catch:{ all -> 0x0095 }
            r0.label = r4     // Catch:{ all -> 0x0095 }
            java.lang.Object r2 = r8.Wja3o2vx62(r0)     // Catch:{ all -> 0x0095 }
            if (r2 != r1) goto L_0x0069
            goto L_0x0090
        L_0x0069:
            r5 = r7
            r7 = r6
            r6 = r8
            r8 = r2
            r2 = r5
        L_0x006e:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch:{ all -> 0x0039 }
            boolean r8 = r8.booleanValue()     // Catch:{ all -> 0x0039 }
            if (r8 == 0) goto L_0x0089
            java.lang.Object r8 = r6.eyd3OXAZgV()     // Catch:{ all -> 0x0039 }
            r0.L$0 = r2     // Catch:{ all -> 0x0039 }
            r0.L$1 = r7     // Catch:{ all -> 0x0039 }
            r0.L$2 = r6     // Catch:{ all -> 0x0039 }
            r0.label = r3     // Catch:{ all -> 0x0039 }
            java.lang.Object r8 = r2.OooO0Oo(r8, r0)     // Catch:{ all -> 0x0039 }
            if (r8 != r1) goto L_0x0035
            goto L_0x0090
        L_0x0089:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0039 }
            r6 = 0
            r7.Wja3o2vx62(r6)
            r1 = r2
        L_0x0090:
            return r1
        L_0x0091:
            r5 = r7
            r7 = r6
            r6 = r5
            goto L_0x0097
        L_0x0095:
            r7 = move-exception
            goto L_0x0091
        L_0x0097:
            throw r6     // Catch:{ all -> 0x0098 }
        L_0x0098:
            r8 = move-exception
            DxDJysLV5r(r7, r6)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.Wja3o2vx62.R7N8DF4OVS(oOOO0O0O.oO0oOooo.OooO0oO, oOOO0O0O.oO0oOooo.OooO0o0, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00e2, code lost:
        if (kotlinx.coroutines.HISPj7KHQ7.DxDJysLV5r(r13 / 1000000, r1) != r2) goto L_0x0042;
     */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00b9  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00d4  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.coroutines.intrinsics.CoroutineSingletons Wja3o2vx62(long r21, long r23, oOOO0O0O.oO0oOooo.C8526OooO0oo r25, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r26) {
        /*
            r0 = r26
            boolean r1 = r0 instanceof kotlinx.coroutines.channels.TickerChannelsKt$fixedPeriodTicker$1
            if (r1 == 0) goto L_0x0015
            r1 = r0
            kotlinx.coroutines.channels.TickerChannelsKt$fixedPeriodTicker$1 r1 = (kotlinx.coroutines.channels.TickerChannelsKt$fixedPeriodTicker$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0015
            int r2 = r2 - r3
            r1.label = r2
            goto L_0x001a
        L_0x0015:
            kotlinx.coroutines.channels.TickerChannelsKt$fixedPeriodTicker$1 r1 = new kotlinx.coroutines.channels.TickerChannelsKt$fixedPeriodTicker$1
            r1.<init>(r0)
        L_0x001a:
            java.lang.Object r0 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            if (r3 == 0) goto L_0x0063
            if (r3 == r7) goto L_0x0055
            if (r3 == r6) goto L_0x0049
            if (r3 == r5) goto L_0x0037
            if (r3 != r4) goto L_0x002f
            goto L_0x0037
        L_0x002f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0037:
            long r7 = r1.J$1
            long r9 = r1.J$0
            java.lang.Object r3 = r1.L$0
            oOOO0O0O.oO0oOooo.OooO0oo r3 = (oOOO0O0O.oO0oOooo.C8526OooO0oo) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
        L_0x0042:
            r0 = r3
            r19 = r7
            r7 = r9
            r9 = r19
            goto L_0x0089
        L_0x0049:
            long r7 = r1.J$1
            long r9 = r1.J$0
            java.lang.Object r3 = r1.L$0
            oOOO0O0O.oO0oOooo.OooO0oo r3 = (oOOO0O0O.oO0oOooo.C8526OooO0oo) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            goto L_0x00a1
        L_0x0055:
            long r7 = r1.J$1
            long r9 = r1.J$0
            java.lang.Object r3 = r1.L$0
            oOOO0O0O.oO0oOooo.OooO0oo r3 = (oOOO0O0O.oO0oOooo.C8526OooO0oo) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            r0 = r3
            r10 = r9
            goto L_0x0085
        L_0x0063:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            long r8 = java.lang.System.nanoTime()
            long r10 = oOOO0O0O.oO0oOoO0.C8376Oooo.eyd3OXAZgV(r23)
            long r8 = r8 + r10
            r0 = r25
            r1.L$0 = r0
            r10 = r21
            r1.J$0 = r10
            r1.J$1 = r8
            r1.label = r7
            r12 = r23
            java.lang.Object r3 = kotlinx.coroutines.HISPj7KHQ7.DxDJysLV5r(r12, r1)
            if (r3 != r2) goto L_0x0084
            goto L_0x00e4
        L_0x0084:
            r7 = r8
        L_0x0085:
            long r9 = oOOO0O0O.oO0oOoO0.C8376Oooo.eyd3OXAZgV(r10)
        L_0x0089:
            long r7 = r7 + r9
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            r1.L$0 = r0
            r1.J$0 = r7
            r1.J$1 = r9
            r1.label = r6
            java.lang.Object r3 = r0.OooO0Oo(r3, r1)
            if (r3 != r2) goto L_0x009b
            goto L_0x00e4
        L_0x009b:
            r3 = r0
            r19 = r7
            r7 = r9
            r9 = r19
        L_0x00a1:
            long r11 = java.lang.System.nanoTime()
            long r13 = r9 - r11
            r15 = 0
            int r0 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r0 >= 0) goto L_0x00ae
            r13 = r15
        L_0x00ae:
            int r0 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            r17 = 1000000(0xf4240, double:4.940656E-318)
            if (r0 != 0) goto L_0x00d4
            int r0 = (r7 > r15 ? 1 : (r7 == r15 ? 0 : -1))
            if (r0 == 0) goto L_0x00d4
            long r9 = r11 - r9
            long r9 = r9 % r7
            long r9 = r7 - r9
            long r11 = r11 + r9
            long r9 = r9 / r17
            r1.L$0 = r3
            r1.J$0 = r11
            r1.J$1 = r7
            r1.label = r5
            java.lang.Object r0 = kotlinx.coroutines.HISPj7KHQ7.DxDJysLV5r(r9, r1)
            if (r0 != r2) goto L_0x00d0
            goto L_0x00e4
        L_0x00d0:
            r0 = r3
            r9 = r7
            r7 = r11
            goto L_0x0089
        L_0x00d4:
            long r13 = r13 / r17
            r1.L$0 = r3
            r1.J$0 = r9
            r1.J$1 = r7
            r1.label = r4
            java.lang.Object r0 = kotlinx.coroutines.HISPj7KHQ7.DxDJysLV5r(r13, r1)
            if (r0 != r2) goto L_0x0042
        L_0x00e4:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.Wja3o2vx62.Wja3o2vx62(long, long, oOOO0O0O.oO0oOooo.OooO0oo, oOOO0O0O.oOo00OoO.eyd3OXAZgV):kotlin.coroutines.intrinsics.CoroutineSingletons");
    }

    public static final void cWbN6pumKk(C8526OooO0oo oooO0oo, Object obj) {
        Object SJowARcXwM = oooO0oo.SJowARcXwM(obj);
        if (!(SJowARcXwM instanceof C8530SJowARcXwM)) {
            Unit unit = (Unit) SJowARcXwM;
            Unit unit2 = Unit.INSTANCE;
            return;
        }
        ((C8528OyIbF7L6XB) HISPj7KHQ7.OyIbF7L6XB(EmptyCoroutineContext.INSTANCE, new ChannelsKt__ChannelsKt$trySendBlocking$2(oooO0oo, obj, (C9872eyd3OXAZgV<? super ChannelsKt__ChannelsKt$trySendBlocking$2>) null))).getClass();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v6, resolved type: kotlin.jvm.functions.Function0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object eyd3OXAZgV(oOOO0O0O.oO0oOooo.C8524OooO0o0 r4, kotlin.jvm.functions.Function0 r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            boolean r0 = r6 instanceof kotlinx.coroutines.channels.ProduceKt$awaitClose$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            kotlinx.coroutines.channels.ProduceKt$awaitClose$1 r0 = (kotlinx.coroutines.channels.ProduceKt$awaitClose$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.channels.ProduceKt$awaitClose$1 r0 = new kotlinx.coroutines.channels.ProduceKt$awaitClose$1
            r0.<init>(r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x003a
            if (r2 != r3) goto L_0x0032
            java.lang.Object r4 = r0.L$1
            r5 = r4
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            java.lang.Object r4 = r0.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r4 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)     // Catch:{ all -> 0x0030 }
            goto L_0x006c
        L_0x0030:
            r4 = move-exception
            goto L_0x0072
        L_0x0032:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x003a:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            oOOO0O0O.oOo00OoO.SJowARcXwM r6 = r0.getContext()
            oOOO0O0O.oO0oOoO0.OooOOo0 r2 = oOOO0O0O.oO0oOoO0.C8362OooOOo0.o0000OO
            oOOO0O0O.oOo00OoO.R7N8DF4OVS r6 = r6.get(r2)
            if (r6 != r4) goto L_0x0076
            r0.L$0 = r4     // Catch:{ all -> 0x0030 }
            r0.L$1 = r5     // Catch:{ all -> 0x0030 }
            r0.label = r3     // Catch:{ all -> 0x0030 }
            oOOO0O0O.oO0oOoO0.OooO0O0 r6 = new oOOO0O0O.oO0oOoO0.OooO0O0     // Catch:{ all -> 0x0030 }
            oOOO0O0O.oOo00OoO.eyd3OXAZgV r0 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo0o0(r0)     // Catch:{ all -> 0x0030 }
            r6.<init>(r3, r0)     // Catch:{ all -> 0x0030 }
            r6.OooOO0()     // Catch:{ all -> 0x0030 }
            kotlinx.coroutines.channels.ProduceKt$awaitClose$4$1 r0 = new kotlinx.coroutines.channels.ProduceKt$awaitClose$4$1     // Catch:{ all -> 0x0030 }
            r0.<init>(r6)     // Catch:{ all -> 0x0030 }
            oOOO0O0O.oO0oOooo.R7N8DF4OVS r4 = (oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS) r4     // Catch:{ all -> 0x0030 }
            r4.HISPj7KHQ7(r0)     // Catch:{ all -> 0x0030 }
            java.lang.Object r4 = r6.OooO()     // Catch:{ all -> 0x0030 }
            if (r4 != r1) goto L_0x006c
            return r1
        L_0x006c:
            r5.invoke()
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L_0x0072:
            r5.invoke()
            throw r4
        L_0x0076:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "awaitClose() can only be invoked from the producer context"
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.Wja3o2vx62.eyd3OXAZgV(oOOO0O0O.oO0oOooo.OooO0o0, kotlin.jvm.functions.Function0, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
