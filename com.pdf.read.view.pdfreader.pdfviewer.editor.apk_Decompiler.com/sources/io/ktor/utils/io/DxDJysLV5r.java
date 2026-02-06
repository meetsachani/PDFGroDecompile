package io.ktor.utils.io;

import io.ktor.utils.io.internal.Wja3o2vx62;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import kotlinx.coroutines.eyd3OXAZgV;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0O0oo0.C7732OooO0Oo;
import oOOO0O0O.oO0O0oo0.C7733OooO0o0;
import oOOO0O0O.oO0O0oo0.OooO;
import oOOO0O0O.oO0O0oo0.OooOO0O;
import oOOO0O0O.oO0O0oo0.R7N8DF4OVS;
import oOOO0O0O.oO0O0oo0.SJowARcXwM;
import oOOO0O0O.oO0O0oo0.cWbN6pumKk;
import oOOO0O0O.oO0O0ooO.C7739HISPj7KHQ7;
import oOOO0O0O.oO0O0ooO.C7744Wja3o2vx62;
import oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.o0ooOOo;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class DxDJysLV5r {
    public static final Object BsUTWEAMAI(R7N8DF4OVS r7n8df4ovs, cWbN6pumKk cwbn6pumkk, long j, C9872eyd3OXAZgV eyd3oxazgv) {
        if (r7n8df4ovs != cwbn6pumkk) {
            return j == 0 ? new Long(0) : (!(r7n8df4ovs instanceof HISPj7KHQ7) || !(cwbn6pumkk instanceof HISPj7KHQ7)) ? (!(r7n8df4ovs instanceof Wja3o2vx62) || !(cwbn6pumkk instanceof Wja3o2vx62)) ? R7N8DF4OVS(r7n8df4ovs, cwbn6pumkk, j, eyd3oxazgv) : Wja3o2vx62.HISPj7KHQ7((Wja3o2vx62) r7n8df4ovs, (Wja3o2vx62) cwbn6pumkk, Long.MAX_VALUE, eyd3oxazgv) : ((HISPj7KHQ7) cwbn6pumkk).Oooo0O0((HISPj7KHQ7) r7n8df4ovs, j, eyd3oxazgv);
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: oOOO0O0O.oO0O0oo0.cWbN6pumKk} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object DxDJysLV5r(oOOO0O0O.oO0O0oo0.R7N8DF4OVS r4, oOOO0O0O.oO0O0oo0.cWbN6pumKk r5, long r6, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r8) {
        /*
            boolean r0 = r8 instanceof io.ktor.utils.io.ByteReadChannelKt$copyAndClose$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            io.ktor.utils.io.ByteReadChannelKt$copyAndClose$1 r0 = (io.ktor.utils.io.ByteReadChannelKt$copyAndClose$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteReadChannelKt$copyAndClose$1 r0 = new io.ktor.utils.io.ByteReadChannelKt$copyAndClose$1
            r0.<init>(r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            java.lang.Object r4 = r0.L$0
            r5 = r4
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r5 = (oOOO0O0O.oO0O0oo0.cWbN6pumKk) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0042
        L_0x002c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0034:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r8 = BsUTWEAMAI(r4, r5, r6, r0)
            if (r8 != r1) goto L_0x0042
            return r1
        L_0x0042:
            java.lang.Number r8 = (java.lang.Number) r8
            long r6 = r8.longValue()
            oOOO0O0O.o00O0O.SJowARcXwM.OooO(r5)
            java.lang.Long r4 = new java.lang.Long
            r4.<init>(r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.DxDJysLV5r.DxDJysLV5r(oOOO0O0O.oO0O0oo0.R7N8DF4OVS, oOOO0O0O.oO0O0oo0.cWbN6pumKk, long, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public static final Object HISPj7KHQ7(R7N8DF4OVS r7n8df4ovs, C7739HISPj7KHQ7 hISPj7KHQ7, int i, ContinuationImpl continuationImpl) {
        if (i >= 0) {
            boolean z = r7n8df4ovs instanceof C7732OooO0Oo;
            OooO OooOOO = z ? ((C7732OooO0Oo) r7n8df4ovs).OooOOO() : null;
            if (OooOOO != null) {
                OooOOO.OooO(i);
                if (z) {
                    ((C7732OooO0Oo) r7n8df4ovs).OooOOo();
                }
                return Unit.INSTANCE;
            } else if (!(hISPj7KHQ7 instanceof C7750eyd3OXAZgV) || hISPj7KHQ7 == C7750eyd3OXAZgV.Empty) {
                return Unit.INSTANCE;
            } else {
                ((C7750eyd3OXAZgV) hISPj7KHQ7).OooOo00(C7744Wja3o2vx62.HISPj7KHQ7());
                Object OooO0O0 = r7n8df4ovs.OooO0O0((long) i, continuationImpl);
                return OooO0O0 == CoroutineSingletons.COROUTINE_SUSPENDED ? OooO0O0 : Unit.INSTANCE;
            }
        } else {
            throw new IllegalStateException(C2371HISPj7KHQ7.cWbN6pumKk(i, "bytesRead shouldn't be negative: ").toString());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object OooO00o(oOOO0O0O.oO0O0oo0.OooO r4, int r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            boolean r0 = r6 instanceof io.ktor.utils.io.ReadSessionKt$requestBufferSuspend$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            io.ktor.utils.io.ReadSessionKt$requestBufferSuspend$1 r0 = (io.ktor.utils.io.ReadSessionKt$requestBufferSuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ReadSessionKt$requestBufferSuspend$1 r0 = new io.ktor.utils.io.ReadSessionKt$requestBufferSuspend$1
            r0.<init>(r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            java.lang.Object r4 = r0.L$0
            oOOO0O0O.oO0O0oo0.OooO r4 = (oOOO0O0O.oO0O0oo0.OooO) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x0041
        L_0x002b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0033:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r4.OooOOoo(r5, r0)
            if (r5 != r1) goto L_0x0041
            return r1
        L_0x0041:
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r4 = r4.eyd3OXAZgV(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.DxDJysLV5r.OooO00o(oOOO0O0O.oO0O0oo0.OooO, int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public static final Object OooO0O0(cWbN6pumKk cwbn6pumkk, int i, ContinuationImpl continuationImpl) {
        OooOO0O OooOO0O = cwbn6pumkk instanceof C7733OooO0o0 ? ((C7733OooO0o0) cwbn6pumkk).OooOO0O() : null;
        if (OooOO0O != null) {
            C7750eyd3OXAZgV eyd3OXAZgV = OooOO0O.eyd3OXAZgV(i);
            return eyd3OXAZgV != null ? eyd3OXAZgV : OooO0OO(OooOO0O, i, continuationImpl);
        }
        int i2 = C7750eyd3OXAZgV.HISPj7KHQ7;
        Object OooooO0 = C7744Wja3o2vx62.HISPj7KHQ7().OooooO0();
        C7750eyd3OXAZgV eyd3oxazgv = (C7750eyd3OXAZgV) OooooO0;
        eyd3oxazgv.OooOO0();
        eyd3oxazgv.OooO0o();
        return (C7739HISPj7KHQ7) OooooO0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object OooO0OO(oOOO0O0O.oO0O0oo0.OooOO0O r4, int r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            boolean r0 = r6 instanceof io.ktor.utils.io.WriterSessionKt$writeBufferSuspend$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            io.ktor.utils.io.WriterSessionKt$writeBufferSuspend$1 r0 = (io.ktor.utils.io.WriterSessionKt$writeBufferSuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.WriterSessionKt$writeBufferSuspend$1 r0 = new io.ktor.utils.io.WriterSessionKt$writeBufferSuspend$1
            r0.<init>(r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            int r5 = r0.I$0
            java.lang.Object r4 = r0.L$0
            oOOO0O0O.oO0O0oo0.OooOO0O r4 = (oOOO0O0O.oO0O0oo0.OooOO0O) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x0045
        L_0x002d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0035:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            r0.L$0 = r4
            r0.I$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.HISPj7KHQ7(r5, r0)
            if (r6 != r1) goto L_0x0045
            return r1
        L_0x0045:
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r5 = r4.eyd3OXAZgV(r5)
            if (r5 == 0) goto L_0x004c
            goto L_0x0050
        L_0x004c:
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r5 = r4.eyd3OXAZgV(r3)
        L_0x0050:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.DxDJysLV5r.OooO0OO(oOOO0O0O.oO0O0oo0.OooOO0O, int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public static final SJowARcXwM OooO0Oo(C8365OooOo0 oooOo0, C9869SJowARcXwM sJowARcXwM, boolean z, Function2 function2) {
        C8255OooO0o0.OooOOO0(oooOo0, "<this>");
        C8255OooO0o0.OooOOO0(sJowARcXwM, "coroutineContext");
        return cWbN6pumKk(oooOo0, sJowARcXwM, new HISPj7KHQ7(z), true, function2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object OyIbF7L6XB(oOOO0O0O.oO0O0oo0.R7N8DF4OVS r13, int r14, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r15) {
        /*
            boolean r0 = r15 instanceof io.ktor.utils.io.ReadSessionKt$requestBufferFallback$1
            if (r0 == 0) goto L_0x0014
            r0 = r15
            io.ktor.utils.io.ReadSessionKt$requestBufferFallback$1 r0 = (io.ktor.utils.io.ReadSessionKt$requestBufferFallback$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0014
            int r1 = r1 - r2
            r0.label = r1
        L_0x0012:
            r9 = r0
            goto L_0x001a
        L_0x0014:
            io.ktor.utils.io.ReadSessionKt$requestBufferFallback$1 r0 = new io.ktor.utils.io.ReadSessionKt$requestBufferFallback$1
            r0.<init>(r15)
            goto L_0x0012
        L_0x001a:
            java.lang.Object r15 = r9.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r9.label
            r2 = 1
            if (r1 == 0) goto L_0x0035
            if (r1 != r2) goto L_0x002d
            java.lang.Object r13 = r9.L$0
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r13 = (oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV) r13
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)
            goto L_0x006b
        L_0x002d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L_0x0035:
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)
            int r15 = oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV.HISPj7KHQ7
            oOOO0O0O.oO0OO00.BsUTWEAMAI r15 = oOOO0O0O.oO0O0ooO.C7744Wja3o2vx62.HISPj7KHQ7()
            java.lang.Object r15 = r15.OooooO0()
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r15 = (oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV) r15
            java.nio.ByteBuffer r3 = r15.SJowARcXwM()
            int r1 = r15.OooO0O0()
            long r4 = (long) r1
            long r6 = (long) r14
            int r14 = r15.cWbN6pumKk()
            int r1 = r15.OooO0O0()
            int r14 = r14 - r1
            long r10 = (long) r14
            r9.L$0 = r15
            r9.label = r2
            r1 = r13
            r2 = r3
            r3 = r4
            r5 = r6
            r7 = r10
            java.lang.Object r13 = r1.OooOOO0(r2, r3, r5, r7, r9)
            if (r13 != r0) goto L_0x0068
            return r0
        L_0x0068:
            r12 = r15
            r15 = r13
            r13 = r12
        L_0x006b:
            java.lang.Number r15 = (java.lang.Number) r15
            long r14 = r15.longValue()
            int r14 = (int) r14
            r13.HISPj7KHQ7(r14)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.DxDJysLV5r.OyIbF7L6XB(oOOO0O0O.oO0O0oo0.R7N8DF4OVS, int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v5, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v8, resolved type: oOOO0O0O.oO0O0ooo.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: oOOO0O0O.oO0O0oo0.cWbN6pumKk} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x008d A[SYNTHETIC, Splitter:B:23:0x008d] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00c2 A[Catch:{ all -> 0x0046 }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00e6 A[SYNTHETIC, Splitter:B:37:0x00e6] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object R7N8DF4OVS(oOOO0O0O.oO0O0oo0.R7N8DF4OVS r19, oOOO0O0O.oO0O0oo0.cWbN6pumKk r20, long r21, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r23) {
        /*
            r0 = r23
            boolean r1 = r0 instanceof io.ktor.utils.io.ByteReadChannelJVMKt$copyToImpl$1
            if (r1 == 0) goto L_0x0015
            r1 = r0
            io.ktor.utils.io.ByteReadChannelJVMKt$copyToImpl$1 r1 = (io.ktor.utils.io.ByteReadChannelJVMKt$copyToImpl$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0015
            int r2 = r2 - r3
            r1.label = r2
            goto L_0x001a
        L_0x0015:
            io.ktor.utils.io.ByteReadChannelJVMKt$copyToImpl$1 r1 = new io.ktor.utils.io.ByteReadChannelJVMKt$copyToImpl$1
            r1.<init>(r0)
        L_0x001a:
            java.lang.Object r0 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 0
            r6 = 2
            r7 = 1
            if (r3 == 0) goto L_0x0069
            if (r3 == r7) goto L_0x0051
            if (r3 != r6) goto L_0x0049
            int r3 = r1.I$1
            long r8 = r1.J$1
            int r10 = r1.I$0
            long r11 = r1.J$0
            java.lang.Object r13 = r1.L$2
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r13 = (oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV) r13
            java.lang.Object r14 = r1.L$1
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r14 = (oOOO0O0O.oO0O0oo0.cWbN6pumKk) r14
            java.lang.Object r15 = r1.L$0
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r15 = (oOOO0O0O.oO0O0oo0.R7N8DF4OVS) r15
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ all -> 0x0046 }
            r4 = r1
            r1 = r14
            r0 = r15
            goto L_0x00e2
        L_0x0046:
            r0 = move-exception
            goto L_0x010e
        L_0x0049:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0051:
            long r8 = r1.J$1
            int r3 = r1.I$0
            long r10 = r1.J$0
            java.lang.Object r12 = r1.L$2
            r13 = r12
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r13 = (oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV) r13
            java.lang.Object r12 = r1.L$1
            r14 = r12
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r14 = (oOOO0O0O.oO0O0oo0.cWbN6pumKk) r14
            java.lang.Object r12 = r1.L$0
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r12 = (oOOO0O0O.oO0O0oo0.R7N8DF4OVS) r12
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ all -> 0x0046 }
            goto L_0x00b9
        L_0x0069:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            int r0 = oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV.HISPj7KHQ7
            oOOO0O0O.oO0OO00.BsUTWEAMAI r0 = oOOO0O0O.oO0O0ooO.C7744Wja3o2vx62.HISPj7KHQ7()
            java.lang.Object r0 = r0.OooooO0()
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r0 = (oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV) r0
            boolean r3 = r20.OooOo0o()
            r3 = r3 ^ r7
            r8 = r21
            r13 = r0
            r10 = r3
            r11 = r4
            r0 = r19
            r3 = r1
            r1 = r20
        L_0x0087:
            long r14 = r8 - r11
            int r16 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r16 == 0) goto L_0x00fe
            int r4 = r13.R7N8DF4OVS()     // Catch:{ all -> 0x00f0 }
            long r4 = (long) r4     // Catch:{ all -> 0x00f0 }
            long r4 = java.lang.Math.min(r4, r14)     // Catch:{ all -> 0x00f0 }
            int r4 = (int) r4     // Catch:{ all -> 0x00f0 }
            r13.OooOO0O(r4)     // Catch:{ all -> 0x00f0 }
            r3.L$0 = r0     // Catch:{ all -> 0x00f0 }
            r3.L$1 = r1     // Catch:{ all -> 0x00f0 }
            r3.L$2 = r13     // Catch:{ all -> 0x00f0 }
            r3.J$0 = r8     // Catch:{ all -> 0x00f0 }
            r3.I$0 = r10     // Catch:{ all -> 0x00f0 }
            r3.J$1 = r11     // Catch:{ all -> 0x00f0 }
            r3.label = r7     // Catch:{ all -> 0x00f0 }
            java.lang.Object r4 = r0.OooO0o(r13, r3)     // Catch:{ all -> 0x00f0 }
            if (r4 != r2) goto L_0x00af
            return r2
        L_0x00af:
            r14 = r1
            r1 = r3
            r3 = r10
            r17 = r11
            r12 = r0
            r0 = r4
            r10 = r8
            r8 = r17
        L_0x00b9:
            java.lang.Number r0 = (java.lang.Number) r0     // Catch:{ all -> 0x0046 }
            int r0 = r0.intValue()     // Catch:{ all -> 0x0046 }
            r4 = -1
            if (r0 == r4) goto L_0x00fc
            r1.L$0 = r12     // Catch:{ all -> 0x0046 }
            r1.L$1 = r14     // Catch:{ all -> 0x0046 }
            r1.L$2 = r13     // Catch:{ all -> 0x0046 }
            r1.J$0 = r10     // Catch:{ all -> 0x0046 }
            r1.I$0 = r3     // Catch:{ all -> 0x0046 }
            r1.J$1 = r8     // Catch:{ all -> 0x0046 }
            r1.I$1 = r0     // Catch:{ all -> 0x0046 }
            r1.label = r6     // Catch:{ all -> 0x0046 }
            java.lang.Object r4 = r14.OooOO0(r13, r1)     // Catch:{ all -> 0x0046 }
            if (r4 != r2) goto L_0x00d9
            return r2
        L_0x00d9:
            r4 = r1
            r1 = r14
            r17 = r3
            r3 = r0
            r0 = r12
            r11 = r10
            r10 = r17
        L_0x00e2:
            long r14 = (long) r3
            long r8 = r8 + r14
            if (r10 == 0) goto L_0x00f3
            int r3 = r0.OooO00o()     // Catch:{ all -> 0x00f0 }
            if (r3 != 0) goto L_0x00f3
            r1.flush()     // Catch:{ all -> 0x00f0 }
            goto L_0x00f3
        L_0x00f0:
            r0 = move-exception
            r14 = r1
            goto L_0x010e
        L_0x00f3:
            r3 = r4
            r4 = 0
            r17 = r8
            r8 = r11
            r11 = r17
            goto L_0x0087
        L_0x00fc:
            r11 = r8
            goto L_0x00ff
        L_0x00fe:
            r14 = r1
        L_0x00ff:
            java.lang.Long r0 = new java.lang.Long     // Catch:{ all -> 0x0046 }
            r0.<init>(r11)     // Catch:{ all -> 0x0046 }
            int r1 = oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV.HISPj7KHQ7
            oOOO0O0O.oO0OO00.BsUTWEAMAI r1 = oOOO0O0O.oO0O0ooO.C7744Wja3o2vx62.HISPj7KHQ7()
            r13.OooOo00(r1)
            return r0
        L_0x010e:
            r14.BsUTWEAMAI(r0)     // Catch:{ all -> 0x0112 }
            throw r0     // Catch:{ all -> 0x0112 }
        L_0x0112:
            r0 = move-exception
            int r1 = oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV.HISPj7KHQ7
            oOOO0O0O.oO0OO00.BsUTWEAMAI r1 = oOOO0O0O.oO0O0ooO.C7744Wja3o2vx62.HISPj7KHQ7()
            r13.OooOo00(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.DxDJysLV5r.R7N8DF4OVS(oOOO0O0O.oO0O0oo0.R7N8DF4OVS, oOOO0O0O.oO0O0oo0.cWbN6pumKk, long, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public static final Object SJowARcXwM(R7N8DF4OVS r7n8df4ovs, int i, ContinuationImpl continuationImpl) {
        OooO OooOOO = r7n8df4ovs instanceof OooO ? (OooO) r7n8df4ovs : r7n8df4ovs instanceof C7732OooO0Oo ? ((C7732OooO0Oo) r7n8df4ovs).OooOOO() : null;
        if (OooOOO == null) {
            return OyIbF7L6XB(r7n8df4ovs, i, continuationImpl);
        }
        int i2 = 8;
        if (i <= 8) {
            i2 = i;
        }
        C7750eyd3OXAZgV eyd3OXAZgV = OooOOO.eyd3OXAZgV(i2);
        return eyd3OXAZgV != null ? eyd3OXAZgV : OooO00o(OooOOO, i, continuationImpl);
    }

    public static final Object Wja3o2vx62(cWbN6pumKk cwbn6pumkk, C7739HISPj7KHQ7 hISPj7KHQ7, int i, ContinuationImpl continuationImpl) {
        if (cwbn6pumkk instanceof C7733OooO0o0) {
            ((C7733OooO0o0) cwbn6pumkk).OooOO0o(i);
            return Unit.INSTANCE;
        }
        Object eyd3OXAZgV = eyd3OXAZgV(cwbn6pumkk, hISPj7KHQ7, continuationImpl);
        return eyd3OXAZgV == CoroutineSingletons.COROUTINE_SUSPENDED ? eyd3OXAZgV : Unit.INSTANCE;
    }

    public static final SJowARcXwM cWbN6pumKk(C8365OooOo0 oooOo0, C9869SJowARcXwM sJowARcXwM, HISPj7KHQ7 hISPj7KHQ7, boolean z, Function2 function2) {
        o0ooOOo SJowARcXwM = HISPj7KHQ7.SJowARcXwM(oooOo0, sJowARcXwM, (CoroutineStart) null, new CoroutinesKt$launchChannel$job$1(z, hISPj7KHQ7, function2, (eyd3OXAZgV) oooOo0.getCoroutineContext().get(eyd3OXAZgV.Key), (C9872eyd3OXAZgV<? super CoroutinesKt$launchChannel$job$1>) null), 2);
        SJowARcXwM.Oooo000(new CoroutinesKt$launchChannel$1(hISPj7KHQ7));
        return new SJowARcXwM(SJowARcXwM, hISPj7KHQ7);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v5, resolved type: oOOO0O0O.oO0O0ooO.HISPj7KHQ7} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object eyd3OXAZgV(oOOO0O0O.oO0O0oo0.cWbN6pumKk r4, oOOO0O0O.oO0O0ooO.C7739HISPj7KHQ7 r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            boolean r0 = r6 instanceof io.ktor.utils.io.WriterSessionKt$completeWritingFallback$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            io.ktor.utils.io.WriterSessionKt$completeWritingFallback$1 r0 = (io.ktor.utils.io.WriterSessionKt$completeWritingFallback$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.WriterSessionKt$completeWritingFallback$1 r0 = new io.ktor.utils.io.WriterSessionKt$completeWritingFallback$1
            r0.<init>(r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            java.lang.Object r4 = r0.L$0
            r5 = r4
            oOOO0O0O.oO0O0ooO.HISPj7KHQ7 r5 = (oOOO0O0O.oO0O0ooO.C7739HISPj7KHQ7) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x0046
        L_0x002c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0034:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            boolean r6 = r5 instanceof oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV
            if (r6 == 0) goto L_0x0054
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r4 = r4.OooOO0(r5, r0)
            if (r4 != r1) goto L_0x0046
            return r1
        L_0x0046:
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r5 = (oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV) r5
            int r4 = oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV.HISPj7KHQ7
            oOOO0O0O.oO0OO00.BsUTWEAMAI r4 = oOOO0O0O.oO0O0ooO.C7744Wja3o2vx62.HISPj7KHQ7()
            r5.OooOo00(r4)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L_0x0054:
            java.lang.UnsupportedOperationException r4 = new java.lang.UnsupportedOperationException
            java.lang.String r5 = "Only ChunkBuffer instance is supported."
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.DxDJysLV5r.eyd3OXAZgV(oOOO0O0O.oO0O0oo0.cWbN6pumKk, oOOO0O0O.oO0O0ooO.HISPj7KHQ7, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
