package io.ktor.websocket;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "io.ktor.websocket.RawWebSocketCommonKt", f = "RawWebSocketCommon.kt", l = {174, 184, 187, 188, 196, 201}, m = "writeFrame")
final class RawWebSocketCommonKt$writeFrame$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;

    public RawWebSocketCommonKt$writeFrame$1(C9872eyd3OXAZgV<? super RawWebSocketCommonKt$writeFrame$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x009f, code lost:
        if (r2 == 126) goto L_0x00bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00a1, code lost:
        if (r2 == 127) goto L_0x00a5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00a3, code lost:
        r5 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00a5, code lost:
        r13.L$0 = r10;
        r13.L$1 = r9;
        r13.Z$0 = r8;
        r13.label = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00b3, code lost:
        if (r10.OooO0oO((long) r7, r13) != r1) goto L_0x00b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00b6, code lost:
        r2 = r8;
        r4 = r9;
        r5 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00b9, code lost:
        r8 = r2;
        r9 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00bc, code lost:
        r13.L$0 = r10;
        r13.L$1 = r9;
        r13.Z$0 = r8;
        r13.label = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00ca, code lost:
        if (r10.R7N8DF4OVS((short) r7, r13) != r1) goto L_0x00b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00cd, code lost:
        r0 = r9.HISPj7KHQ7();
        r2 = java.nio.ByteBuffer.wrap(r0, 0, r0.length);
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, "wrap(array, offset, length)");
        r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.DxDJysLV5r(r2, new io.ktor.websocket.RawWebSocketCommonKt$writeFrame$$inlined$ByteReadPacket$default$1(r0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00e5, code lost:
        if (r8 != true) goto L_0x0102;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00e7, code lost:
        r2 = kotlin.random.HISPj7KHQ7.Default.nextInt();
        r13.L$0 = r5;
        r13.L$1 = r4;
        r13.I$0 = r2;
        r13.label = 5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00fa, code lost:
        if (r5.OooO0Oo(r2, r13) != r1) goto L_0x00fd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00fd, code lost:
        r4 = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOOO(r4, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0102, code lost:
        if (r8 != false) goto L_0x0115;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0104, code lost:
        r13.L$0 = null;
        r13.L$1 = null;
        r13.label = 6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x010f, code lost:
        if (r5.OooO0oo(r4, r13) != r1) goto L_0x0112;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x011a, code lost:
        throw new kotlin.NoWhenBranchMatchedException();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:?, code lost:
        return kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:?, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:?, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:?, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:?, code lost:
        return r1;
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
        /*
            r12 = this;
            r12.result = r13
            int r13 = r12.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r13 = r13 | r0
            r12.label = r13
            r1 = r13 & r0
            if (r1 == 0) goto L_0x0012
            int r13 = r13 - r0
            r12.label = r13
            r13 = r12
            goto L_0x0017
        L_0x0012:
            io.ktor.websocket.RawWebSocketCommonKt$writeFrame$1 r13 = new io.ktor.websocket.RawWebSocketCommonKt$writeFrame$1
            r13.<init>(r12)
        L_0x0017:
            java.lang.Object r0 = r13.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r13.label
            r3 = 0
            r4 = 127(0x7f, float:1.78E-43)
            r5 = 126(0x7e, float:1.77E-43)
            r6 = 0
            switch(r2) {
                case 0: goto L_0x011b;
                case 1: goto L_0x0063;
                case 2: goto L_0x0051;
                case 3: goto L_0x0042;
                case 4: goto L_0x0042;
                case 5: goto L_0x0033;
                case 6: goto L_0x002e;
                default: goto L_0x0026;
            }
        L_0x0026:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L_0x002e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            goto L_0x0112
        L_0x0033:
            int r2 = r13.I$0
            java.lang.Object r4 = r13.L$1
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r4 = (oOOO0O0O.oO0O0ooO.C7737BsUTWEAMAI) r4
            java.lang.Object r5 = r13.L$0
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r5 = (oOOO0O0O.oO0O0oo0.cWbN6pumKk) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            goto L_0x00fd
        L_0x0042:
            boolean r2 = r13.Z$0
            java.lang.Object r4 = r13.L$1
            oOOO0O0O.oO0OO0O.OooO0O0 r4 = (oOOO0O0O.oO0OO0O.OooO0O0) r4
            java.lang.Object r5 = r13.L$0
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r5 = (oOOO0O0O.oO0O0oo0.cWbN6pumKk) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            goto L_0x00b9
        L_0x0051:
            int r2 = r13.I$1
            int r7 = r13.I$0
            boolean r8 = r13.Z$0
            java.lang.Object r9 = r13.L$1
            oOOO0O0O.oO0OO0O.OooO0O0 r9 = (oOOO0O0O.oO0OO0O.OooO0O0) r9
            java.lang.Object r10 = r13.L$0
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r10 = (oOOO0O0O.oO0O0oo0.cWbN6pumKk) r10
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            goto L_0x009f
        L_0x0063:
            int r7 = r13.I$0
            boolean r2 = r13.Z$0
            java.lang.Object r8 = r13.L$1
            oOOO0O0O.oO0OO0O.OooO0O0 r8 = (oOOO0O0O.oO0OO0O.OooO0O0) r8
            java.lang.Object r9 = r13.L$0
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r9 = (oOOO0O0O.oO0O0oo0.cWbN6pumKk) r9
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            if (r7 >= r5) goto L_0x0076
            r0 = r7
            goto L_0x007e
        L_0x0076:
            r0 = 65535(0xffff, float:9.1834E-41)
            if (r7 > r0) goto L_0x007d
            r0 = r5
            goto L_0x007e
        L_0x007d:
            r0 = r4
        L_0x007e:
            if (r2 == 0) goto L_0x0083
            r10 = 128(0x80, float:1.794E-43)
            goto L_0x0084
        L_0x0083:
            r10 = r6
        L_0x0084:
            r10 = r10 | r0
            byte r10 = (byte) r10
            r13.L$0 = r9
            r13.L$1 = r8
            r13.Z$0 = r2
            r13.I$0 = r7
            r13.I$1 = r0
            r11 = 2
            r13.label = r11
            java.lang.Object r10 = r9.cWbN6pumKk(r10, r13)
            if (r10 != r1) goto L_0x009b
            goto L_0x0114
        L_0x009b:
            r10 = r9
            r9 = r8
            r8 = r2
            r2 = r0
        L_0x009f:
            if (r2 == r5) goto L_0x00bc
            if (r2 == r4) goto L_0x00a5
            r5 = r10
            goto L_0x00cd
        L_0x00a5:
            long r4 = (long) r7
            r13.L$0 = r10
            r13.L$1 = r9
            r13.Z$0 = r8
            r0 = 4
            r13.label = r0
            java.lang.Object r0 = r10.OooO0oO(r4, r13)
            if (r0 != r1) goto L_0x00b6
            goto L_0x0114
        L_0x00b6:
            r2 = r8
            r4 = r9
            r5 = r10
        L_0x00b9:
            r8 = r2
            r9 = r4
            goto L_0x00cd
        L_0x00bc:
            short r0 = (short) r7
            r13.L$0 = r10
            r13.L$1 = r9
            r13.Z$0 = r8
            r2 = 3
            r13.label = r2
            java.lang.Object r0 = r10.R7N8DF4OVS(r0, r13)
            if (r0 != r1) goto L_0x00b6
            goto L_0x0114
        L_0x00cd:
            byte[] r0 = r9.HISPj7KHQ7()
            int r2 = r0.length
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.wrap(r0, r6, r2)
            java.lang.String r4 = "wrap(array, offset, length)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r4)
            io.ktor.websocket.RawWebSocketCommonKt$writeFrame$$inlined$ByteReadPacket$default$1 r4 = new io.ktor.websocket.RawWebSocketCommonKt$writeFrame$$inlined$ByteReadPacket$default$1
            r4.<init>(r0)
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.DxDJysLV5r(r2, r4)
            r0 = 1
            if (r8 != r0) goto L_0x0102
            kotlin.random.Random$Default r0 = kotlin.random.HISPj7KHQ7.Default
            int r2 = r0.nextInt()
            r13.L$0 = r5
            r13.L$1 = r4
            r13.I$0 = r2
            r0 = 5
            r13.label = r0
            java.lang.Object r0 = r5.OooO0Oo(r2, r13)
            if (r0 != r1) goto L_0x00fd
            goto L_0x0114
        L_0x00fd:
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r4 = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOOO(r4, r2)
            goto L_0x0104
        L_0x0102:
            if (r8 != 0) goto L_0x0115
        L_0x0104:
            r13.L$0 = r3
            r13.L$1 = r3
            r0 = 6
            r13.label = r0
            java.lang.Object r13 = r5.OooO0oo(r4, r13)
            if (r13 != r1) goto L_0x0112
            goto L_0x0114
        L_0x0112:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x0114:
            return r1
        L_0x0115:
            kotlin.NoWhenBranchMatchedException r13 = new kotlin.NoWhenBranchMatchedException
            r13.<init>()
            throw r13
        L_0x011b:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.RawWebSocketCommonKt$writeFrame$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
