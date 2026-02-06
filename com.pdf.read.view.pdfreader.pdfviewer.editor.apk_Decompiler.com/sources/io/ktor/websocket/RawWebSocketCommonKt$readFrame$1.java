package io.ktor.websocket;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "io.ktor.websocket.RawWebSocketCommonKt", f = "RawWebSocketCommon.kt", l = {212, 213, 232, 233, 241, 249}, m = "readFrame")
final class RawWebSocketCommonKt$readFrame$1 extends ContinuationImpl {
    byte B$0;
    byte B$1;
    int I$0;
    int I$1;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public RawWebSocketCommonKt$readFrame$1(C9872eyd3OXAZgV<? super RawWebSocketCommonKt$readFrame$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v8, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v9, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v18, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v19, resolved type: byte} */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x020a, code lost:
        r21 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x0216, code lost:
        throw new io.ktor.websocket.FrameTooBigException(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x021c, code lost:
        throw new kotlin.NoWhenBranchMatchedException();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x0228, code lost:
        throw new java.lang.IllegalStateException(oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.cWbN6pumKk(r13, "Unsupported opcode: "));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:?, code lost:
        return com.moloco.sdk.internal.publisher.C6887OooO0oo.OooO0oO(r16, r17, r18, r19, r20, r21);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:?, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:?, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:?, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:?, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x00ba, code lost:
        r2 = ((java.lang.Number) r2).byteValue();
        r4 = r10 & 15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x00c2, code lost:
        if (r4 != 0) goto L_0x00cf;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x00c4, code lost:
        if (r9 == 0) goto L_0x00c7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x00ce, code lost:
        throw new io.ktor.websocket.ProtocolViolationException("Can't continue finished frames");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x00cf, code lost:
        if (r4 != 0) goto L_0x00d3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00d1, code lost:
        r13 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00d3, code lost:
        r13 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00d4, code lost:
        io.ktor.websocket.FrameType.Companion.getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00d9, code lost:
        if (r13 < 0) goto L_0x00e8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00df, code lost:
        if (r13 > io.ktor.websocket.FrameType.maxOpcode) goto L_0x00e8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00e1, code lost:
        r15 = io.ktor.websocket.FrameType.byOpcodeArray[r13];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00e8, code lost:
        r15 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00e9, code lost:
        if (r15 == null) goto L_0x021d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00eb, code lost:
        if (r4 == 0) goto L_0x00fe;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00ed, code lost:
        if (r9 == 0) goto L_0x00fe;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00f3, code lost:
        if (r15.getControlFrame() == false) goto L_0x00f6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00fd, code lost:
        throw new io.ktor.websocket.ProtocolViolationException("Can't start new data frame before finishing previous one");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0100, code lost:
        if ((r10 & 128) == 0) goto L_0x0104;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0102, code lost:
        r4 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0104, code lost:
        r4 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0109, code lost:
        if (r15.getControlFrame() == false) goto L_0x0116;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x010b, code lost:
        if (r4 == 0) goto L_0x010e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0115, code lost:
        throw new io.ktor.websocket.ProtocolViolationException("control frames can't be fragmented");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0116, code lost:
        r9 = r2 & Byte.MAX_VALUE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x011a, code lost:
        if (r9 == 126) goto L_0x0151;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x011e, code lost:
        if (r9 == Byte.MAX_VALUE) goto L_0x012a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0120, code lost:
        r12 = r11;
        r11 = r10;
        r9 = (long) r9;
        r22 = r15;
        r15 = r14;
        r14 = r22;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x012a, code lost:
        r1.L$0 = r14;
        r1.L$1 = r15;
        r1.J$0 = r11;
        r1.B$0 = r10;
        r1.B$1 = r2;
        r1.I$0 = r4;
        r1.label = 4;
        r6 = r14.OooOo00(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x013d, code lost:
        if (r6 != r3) goto L_0x0141;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0141, code lost:
        r9 = r2;
        r2 = r6;
        r13 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0144, code lost:
        r6 = ((java.lang.Number) r2).longValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x014a, code lost:
        r2 = r9;
        r15 = r14;
        r14 = r13;
        r12 = r11;
        r11 = r10;
        r9 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0151, code lost:
        r1.L$0 = r14;
        r1.L$1 = r15;
        r1.J$0 = r11;
        r1.B$0 = r10;
        r1.B$1 = r2;
        r1.I$0 = r4;
        r1.label = 3;
        r6 = r14.OooOOOo(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0164, code lost:
        if (r6 != r3) goto L_0x0168;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0168, code lost:
        r9 = r2;
        r2 = r6;
        r13 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x016b, code lost:
        r6 = ((long) ((java.lang.Number) r2).shortValue()) & okhttp3.internal.ws.WebSocketProtocol.PAYLOAD_SHORT_MAX;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x017c, code lost:
        if (r14.getControlFrame() == false) goto L_0x018d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0182, code lost:
        if (r9 > 125) goto L_0x0185;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x018c, code lost:
        throw new io.ktor.websocket.ProtocolViolationException("control frames can't be larger than 125 bytes");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x018f, code lost:
        if ((r2 & 128) == 0) goto L_0x0193;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0191, code lost:
        r2 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0193, code lost:
        r2 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0194, code lost:
        if (r2 != true) goto L_0x01b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0196, code lost:
        r1.L$0 = r15;
        r1.L$1 = r14;
        r1.J$0 = r12;
        r1.B$0 = r11;
        r1.I$0 = r4;
        r1.J$1 = r9;
        r1.label = 5;
        r2 = r15.OyIbF7L6XB(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x01a9, code lost:
        if (r2 != r3) goto L_0x01ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x01ad, code lost:
        r2 = ((java.lang.Number) r2).intValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x01b4, code lost:
        if (r2 != false) goto L_0x0217;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x01b6, code lost:
        r2 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x01bc, code lost:
        if (r9 > 2147483647L) goto L_0x0211;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x01c0, code lost:
        if (r9 > r12) goto L_0x0211;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x01c2, code lost:
        r1.L$0 = r14;
        r1.L$1 = null;
        r1.B$0 = r11;
        r1.I$0 = r4;
        r1.I$1 = r2;
        r1.label = 6;
        r1 = r15.SJowARcXwM((int) r9, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x01d4, code lost:
        if (r1 != r3) goto L_0x01d7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x01d7, code lost:
        r3 = r2;
        r5 = r11;
        r17 = r14;
        r2 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x01dc, code lost:
        r2 = (oOOO0O0O.oO0O0ooO.C7737BsUTWEAMAI) r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x01df, code lost:
        if (r3 != -1) goto L_0x01e2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x01e2, code lost:
        r2 = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOOO(r2, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x01e6, code lost:
        if (r4 == 0) goto L_0x01eb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x01e8, code lost:
        r16 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x01eb, code lost:
        r16 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x01ed, code lost:
        r18 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.Oooo0(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x01f3, code lost:
        if ((r5 & 64) == 0) goto L_0x01f8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01f5, code lost:
        r19 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x01f8, code lost:
        r19 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x01fc, code lost:
        if ((r5 & 32) == 0) goto L_0x0201;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x01fe, code lost:
        r20 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x0201, code lost:
        r20 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0205, code lost:
        if ((r5 & 16) == 0) goto L_0x020a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0207, code lost:
        r21 = true;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r25) {
        /*
            r24 = this;
            r0 = r24
            r1 = r25
            r0.result = r1
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 | r2
            r0.label = r1
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            r1 = r0
            goto L_0x001b
        L_0x0016:
            io.ktor.websocket.RawWebSocketCommonKt$readFrame$1 r1 = new io.ktor.websocket.RawWebSocketCommonKt$readFrame$1
            r1.<init>(r0)
        L_0x001b:
            java.lang.Object r2 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r1.label
            r5 = 0
            r8 = 1
            switch(r4) {
                case 0: goto L_0x0229;
                case 1: goto L_0x008f;
                case 2: goto L_0x007e;
                case 3: goto L_0x0069;
                case 4: goto L_0x0054;
                case 5: goto L_0x003f;
                case 6: goto L_0x002e;
                default: goto L_0x0026;
            }
        L_0x0026:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x002e:
            int r3 = r1.I$1
            int r4 = r1.I$0
            byte r5 = r1.B$0
            java.lang.Object r1 = r1.L$0
            io.ktor.websocket.FrameType r1 = (io.ktor.websocket.FrameType) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            r17 = r1
            goto L_0x01dc
        L_0x003f:
            long r9 = r1.J$1
            int r4 = r1.I$0
            byte r11 = r1.B$0
            long r12 = r1.J$0
            java.lang.Object r14 = r1.L$1
            io.ktor.websocket.FrameType r14 = (io.ktor.websocket.FrameType) r14
            java.lang.Object r15 = r1.L$0
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r15 = (oOOO0O0O.oO0O0oo0.R7N8DF4OVS) r15
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            goto L_0x01ad
        L_0x0054:
            int r4 = r1.I$0
            byte r9 = r1.B$1
            byte r10 = r1.B$0
            long r11 = r1.J$0
            java.lang.Object r13 = r1.L$1
            io.ktor.websocket.FrameType r13 = (io.ktor.websocket.FrameType) r13
            java.lang.Object r14 = r1.L$0
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r14 = (oOOO0O0O.oO0O0oo0.R7N8DF4OVS) r14
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            goto L_0x0144
        L_0x0069:
            int r4 = r1.I$0
            byte r9 = r1.B$1
            byte r10 = r1.B$0
            long r11 = r1.J$0
            java.lang.Object r13 = r1.L$1
            io.ktor.websocket.FrameType r13 = (io.ktor.websocket.FrameType) r13
            java.lang.Object r14 = r1.L$0
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r14 = (oOOO0O0O.oO0O0oo0.R7N8DF4OVS) r14
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            goto L_0x016b
        L_0x007e:
            byte r4 = r1.B$0
            int r9 = r1.I$0
            long r10 = r1.J$0
            java.lang.Object r12 = r1.L$0
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r12 = (oOOO0O0O.oO0O0oo0.R7N8DF4OVS) r12
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            r14 = r12
            r11 = r10
            r10 = r4
            goto L_0x00ba
        L_0x008f:
            int r9 = r1.I$0
            long r10 = r1.J$0
            java.lang.Object r4 = r1.L$0
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r4 = (oOOO0O0O.oO0O0oo0.R7N8DF4OVS) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            java.lang.Number r2 = (java.lang.Number) r2
            byte r2 = r2.byteValue()
            r1.L$0 = r4
            r1.J$0 = r10
            r1.I$0 = r9
            r1.B$0 = r2
            r12 = 2
            r1.label = r12
            java.lang.Object r12 = r4.OooO0OO(r1)
            if (r12 != r3) goto L_0x00b3
            goto L_0x0210
        L_0x00b3:
            r14 = r4
            r22 = r10
            r10 = r2
            r2 = r12
            r11 = r22
        L_0x00ba:
            java.lang.Number r2 = (java.lang.Number) r2
            byte r2 = r2.byteValue()
            r4 = r10 & 15
            if (r4 != 0) goto L_0x00cf
            if (r9 == 0) goto L_0x00c7
            goto L_0x00cf
        L_0x00c7:
            io.ktor.websocket.ProtocolViolationException r1 = new io.ktor.websocket.ProtocolViolationException
            java.lang.String r2 = "Can't continue finished frames"
            r1.<init>(r2)
            throw r1
        L_0x00cf:
            if (r4 != 0) goto L_0x00d3
            r13 = r9
            goto L_0x00d4
        L_0x00d3:
            r13 = r4
        L_0x00d4:
            oOOO0O0O.oO0OO0O.OooO0OO r15 = io.ktor.websocket.FrameType.Companion
            r15.getClass()
            if (r13 < 0) goto L_0x00e8
            int r15 = io.ktor.websocket.FrameType.maxOpcode
            if (r13 > r15) goto L_0x00e8
            io.ktor.websocket.FrameType[] r15 = io.ktor.websocket.FrameType.byOpcodeArray
            r15 = r15[r13]
            goto L_0x00e9
        L_0x00e8:
            r15 = r5
        L_0x00e9:
            if (r15 == 0) goto L_0x021d
            if (r4 == 0) goto L_0x00fe
            if (r9 == 0) goto L_0x00fe
            boolean r4 = r15.getControlFrame()
            if (r4 == 0) goto L_0x00f6
            goto L_0x00fe
        L_0x00f6:
            io.ktor.websocket.ProtocolViolationException r1 = new io.ktor.websocket.ProtocolViolationException
            java.lang.String r2 = "Can't start new data frame before finishing previous one"
            r1.<init>(r2)
            throw r1
        L_0x00fe:
            r4 = r10 & 128(0x80, float:1.794E-43)
            if (r4 == 0) goto L_0x0104
            r4 = r8
            goto L_0x0105
        L_0x0104:
            r4 = 0
        L_0x0105:
            boolean r9 = r15.getControlFrame()
            if (r9 == 0) goto L_0x0116
            if (r4 == 0) goto L_0x010e
            goto L_0x0116
        L_0x010e:
            io.ktor.websocket.ProtocolViolationException r1 = new io.ktor.websocket.ProtocolViolationException
            java.lang.String r2 = "control frames can't be fragmented"
            r1.<init>(r2)
            throw r1
        L_0x0116:
            r9 = r2 & 127(0x7f, float:1.78E-43)
            r13 = 126(0x7e, float:1.77E-43)
            if (r9 == r13) goto L_0x0151
            r13 = 127(0x7f, float:1.78E-43)
            if (r9 == r13) goto L_0x012a
            long r6 = (long) r9
            r12 = r11
            r11 = r10
            r9 = r6
            r22 = r15
            r15 = r14
            r14 = r22
            goto L_0x0178
        L_0x012a:
            r1.L$0 = r14
            r1.L$1 = r15
            r1.J$0 = r11
            r1.B$0 = r10
            r1.B$1 = r2
            r1.I$0 = r4
            r6 = 4
            r1.label = r6
            java.lang.Object r6 = r14.OooOo00(r1)
            if (r6 != r3) goto L_0x0141
            goto L_0x0210
        L_0x0141:
            r9 = r2
            r2 = r6
            r13 = r15
        L_0x0144:
            java.lang.Number r2 = (java.lang.Number) r2
            long r6 = r2.longValue()
        L_0x014a:
            r2 = r9
            r15 = r14
            r14 = r13
            r12 = r11
            r11 = r10
            r9 = r6
            goto L_0x0178
        L_0x0151:
            r1.L$0 = r14
            r1.L$1 = r15
            r1.J$0 = r11
            r1.B$0 = r10
            r1.B$1 = r2
            r1.I$0 = r4
            r6 = 3
            r1.label = r6
            java.lang.Object r6 = r14.OooOOOo(r1)
            if (r6 != r3) goto L_0x0168
            goto L_0x0210
        L_0x0168:
            r9 = r2
            r2 = r6
            r13 = r15
        L_0x016b:
            java.lang.Number r2 = (java.lang.Number) r2
            short r2 = r2.shortValue()
            long r6 = (long) r2
            r16 = 65535(0xffff, double:3.23786E-319)
            long r6 = r6 & r16
            goto L_0x014a
        L_0x0178:
            boolean r6 = r14.getControlFrame()
            if (r6 == 0) goto L_0x018d
            r6 = 125(0x7d, double:6.2E-322)
            int r6 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r6 > 0) goto L_0x0185
            goto L_0x018d
        L_0x0185:
            io.ktor.websocket.ProtocolViolationException r1 = new io.ktor.websocket.ProtocolViolationException
            java.lang.String r2 = "control frames can't be larger than 125 bytes"
            r1.<init>(r2)
            throw r1
        L_0x018d:
            r2 = r2 & 128(0x80, float:1.794E-43)
            if (r2 == 0) goto L_0x0193
            r2 = r8
            goto L_0x0194
        L_0x0193:
            r2 = 0
        L_0x0194:
            if (r2 != r8) goto L_0x01b4
            r1.L$0 = r15
            r1.L$1 = r14
            r1.J$0 = r12
            r1.B$0 = r11
            r1.I$0 = r4
            r1.J$1 = r9
            r2 = 5
            r1.label = r2
            java.lang.Object r2 = r15.OyIbF7L6XB(r1)
            if (r2 != r3) goto L_0x01ad
            goto L_0x0210
        L_0x01ad:
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            goto L_0x01b7
        L_0x01b4:
            if (r2 != 0) goto L_0x0217
            r2 = -1
        L_0x01b7:
            r6 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r6 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r6 > 0) goto L_0x0211
            int r6 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r6 > 0) goto L_0x0211
            int r6 = (int) r9
            r1.L$0 = r14
            r1.L$1 = r5
            r1.B$0 = r11
            r1.I$0 = r4
            r1.I$1 = r2
            r5 = 6
            r1.label = r5
            java.lang.Object r1 = r15.SJowARcXwM(r6, r1)
            if (r1 != r3) goto L_0x01d7
            goto L_0x0210
        L_0x01d7:
            r3 = r2
            r5 = r11
            r17 = r14
            r2 = r1
        L_0x01dc:
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r2 = (oOOO0O0O.oO0O0ooO.C7737BsUTWEAMAI) r2
            r1 = -1
            if (r3 != r1) goto L_0x01e2
            goto L_0x01e6
        L_0x01e2:
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r2 = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOOO(r2, r3)
        L_0x01e6:
            if (r4 == 0) goto L_0x01eb
            r16 = r8
            goto L_0x01ed
        L_0x01eb:
            r16 = 0
        L_0x01ed:
            byte[] r18 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.Oooo0(r2)
            r1 = r5 & 64
            if (r1 == 0) goto L_0x01f8
            r19 = r8
            goto L_0x01fa
        L_0x01f8:
            r19 = 0
        L_0x01fa:
            r1 = r5 & 32
            if (r1 == 0) goto L_0x0201
            r20 = r8
            goto L_0x0203
        L_0x0201:
            r20 = 0
        L_0x0203:
            r1 = r5 & 16
            if (r1 == 0) goto L_0x020a
            r21 = r8
            goto L_0x020c
        L_0x020a:
            r21 = 0
        L_0x020c:
            oOOO0O0O.oO0OO0O.OooO0O0 r3 = com.moloco.sdk.internal.publisher.C6887OooO0oo.OooO0oO(r16, r17, r18, r19, r20, r21)
        L_0x0210:
            return r3
        L_0x0211:
            io.ktor.websocket.FrameTooBigException r1 = new io.ktor.websocket.FrameTooBigException
            r1.<init>(r9)
            throw r1
        L_0x0217:
            kotlin.NoWhenBranchMatchedException r1 = new kotlin.NoWhenBranchMatchedException
            r1.<init>()
            throw r1
        L_0x021d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Unsupported opcode: "
            java.lang.String r2 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.cWbN6pumKk(r13, r2)
            r1.<init>(r2)
            throw r1
        L_0x0229:
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            r1.L$0 = r5
            r2 = 0
            r1.J$0 = r2
            r2 = 0
            r1.I$0 = r2
            r1.label = r8
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.RawWebSocketCommonKt$readFrame$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
