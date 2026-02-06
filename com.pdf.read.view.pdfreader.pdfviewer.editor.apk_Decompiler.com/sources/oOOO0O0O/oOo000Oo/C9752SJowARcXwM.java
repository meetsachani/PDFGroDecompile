package oOOO0O0O.oOo000oo;

import java.io.Closeable;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import oOOO0O0O.oO0oooOO.C8794OooOoOO;

/* renamed from: oOOO0O0O.oOo000oo.SJowARcXwM  reason: case insensitive filesystem */
public final class C9752SJowARcXwM implements Closeable {
    private final boolean client = true;
    private final C9751R7N8DF4OVS continuation;
    public final C9755eyd3OXAZgV o0000OO0;
    private final C8770OooO0O0 source;

    public C9752SJowARcXwM(C8794OooOoOO oooOoOO) {
        this.source = oooOoOO;
        C9751R7N8DF4OVS r7n8df4ovs = new C9751R7N8DF4OVS(oooOoOO);
        this.continuation = r7n8df4ovs;
        this.o0000OO0 = new C9755eyd3OXAZgV(r7n8df4ovs);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: short} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: short} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: short} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v10, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v11, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v14, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v15, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v16, resolved type: boolean} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean Wja3o2vx62(io.grpc.okhttp.DxDJysLV5r r13) {
        /*
            r12 = this;
            r0 = 1
            r1 = 8
            r2 = 0
            oOOO0O0O.oO0oooOO.OooO0O0 r3 = r12.source     // Catch:{ IOException -> 0x02bd }
            r4 = 9
            r3.OoooO0(r4)     // Catch:{ IOException -> 0x02bd }
            oOOO0O0O.oO0oooOO.OooO0O0 r3 = r12.source
            int r9 = oOOO0O0O.oOo000oo.OooO00o.eyd3OXAZgV(r3)
            r3 = 0
            if (r9 < 0) goto L_0x02af
            r4 = 16384(0x4000, float:2.2959E-41)
            if (r9 > r4) goto L_0x02af
            oOOO0O0O.oO0oooOO.OooO0O0 r5 = r12.source
            byte r5 = r5.readByte()
            r5 = r5 & 255(0xff, float:3.57E-43)
            byte r5 = (byte) r5
            oOOO0O0O.oO0oooOO.OooO0O0 r6 = r12.source
            byte r6 = r6.readByte()
            r6 = r6 & 255(0xff, float:3.57E-43)
            byte r6 = (byte) r6
            oOOO0O0O.oO0oooOO.OooO0O0 r7 = r12.source
            int r7 = r7.readInt()
            r8 = 2147483647(0x7fffffff, float:NaN)
            r7 = r7 & r8
            java.util.logging.Logger r10 = oOOO0O0O.oOo000oo.OooO00o.logger
            java.util.logging.Level r11 = java.util.logging.Level.FINE
            boolean r10 = r10.isLoggable(r11)
            if (r10 == 0) goto L_0x004b
            java.util.logging.Logger r10 = oOOO0O0O.oOo000oo.OooO00o.logger
            java.lang.String r11 = oOOO0O0O.oOo000oo.C9754cWbN6pumKk.HISPj7KHQ7(r0, r7, r9, r5, r6)
            r10.fine(r11)
        L_0x004b:
            oOOO0O0O.oOo000oo.eyd3OXAZgV r10 = r12.o0000OO0
            r11 = 4
            switch(r5) {
                case 0: goto L_0x027d;
                case 1: goto L_0x0230;
                case 2: goto L_0x0206;
                case 3: goto L_0x01cd;
                case 4: goto L_0x013d;
                case 5: goto L_0x0102;
                case 6: goto L_0x00d2;
                case 7: goto L_0x0087;
                case 8: goto L_0x0059;
                default: goto L_0x0051;
            }
        L_0x0051:
            oOOO0O0O.oO0oooOO.OooO0O0 r13 = r12.source
            long r1 = (long) r9
            r13.skip(r1)
            goto L_0x02a6
        L_0x0059:
            if (r9 != r11) goto L_0x0079
            oOOO0O0O.oO0oooOO.OooO0O0 r1 = r12.source
            int r1 = r1.readInt()
            long r4 = (long) r1
            r8 = 2147483647(0x7fffffff, double:1.060997895E-314)
            long r4 = r4 & r8
            r8 = 0
            int r1 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r1 == 0) goto L_0x0071
            r13.SJowARcXwM(r7, r4)
            goto L_0x02a6
        L_0x0071:
            java.lang.Object[] r13 = new java.lang.Object[r2]
            java.lang.String r0 = "windowSizeIncrement was 0"
            oOOO0O0O.oOo000oo.OooO00o.BsUTWEAMAI(r0, r13)
            throw r3
        L_0x0079:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r9)
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            java.lang.String r0 = "TYPE_WINDOW_UPDATE length !=4: %s"
            oOOO0O0O.oOo000oo.OooO00o.BsUTWEAMAI(r0, r13)
            throw r3
        L_0x0087:
            if (r9 < r1) goto L_0x00c4
            if (r7 != 0) goto L_0x00bc
            oOOO0O0O.oO0oooOO.OooO0O0 r2 = r12.source
            int r2 = r2.readInt()
            oOOO0O0O.oO0oooOO.OooO0O0 r4 = r12.source
            int r4 = r4.readInt()
            int r9 = r9 - r1
            io.grpc.okhttp.internal.framed.ErrorCode r1 = io.grpc.okhttp.internal.framed.ErrorCode.fromHttp2(r4)
            if (r1 == 0) goto L_0x00ae
            okio.ByteString r3 = okio.ByteString.EMPTY
            if (r9 <= 0) goto L_0x00a9
            oOOO0O0O.oO0oooOO.OooO0O0 r3 = r12.source
            long r4 = (long) r9
            okio.ByteString r3 = r3.OoooOOO(r4)
        L_0x00a9:
            r13.Wja3o2vx62(r2, r1, r3)
            goto L_0x02a6
        L_0x00ae:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            java.lang.String r0 = "TYPE_GOAWAY unexpected error code: %d"
            oOOO0O0O.oOo000oo.OooO00o.BsUTWEAMAI(r0, r13)
            throw r3
        L_0x00bc:
            java.lang.Object[] r13 = new java.lang.Object[r2]
            java.lang.String r0 = "TYPE_GOAWAY streamId != 0"
            oOOO0O0O.oOo000oo.OooO00o.BsUTWEAMAI(r0, r13)
            throw r3
        L_0x00c4:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r9)
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            java.lang.String r0 = "TYPE_GOAWAY length < 8: %s"
            oOOO0O0O.oOo000oo.OooO00o.BsUTWEAMAI(r0, r13)
            throw r3
        L_0x00d2:
            if (r9 != r1) goto L_0x00f4
            if (r7 != 0) goto L_0x00ec
            oOOO0O0O.oO0oooOO.OooO0O0 r1 = r12.source
            int r1 = r1.readInt()
            oOOO0O0O.oO0oooOO.OooO0O0 r3 = r12.source
            int r3 = r3.readInt()
            r4 = r6 & 1
            if (r4 == 0) goto L_0x00e7
            r2 = r0
        L_0x00e7:
            r13.DxDJysLV5r(r2, r1, r3)
            goto L_0x02a6
        L_0x00ec:
            java.lang.Object[] r13 = new java.lang.Object[r2]
            java.lang.String r0 = "TYPE_PING streamId != 0"
            oOOO0O0O.oOo000oo.OooO00o.BsUTWEAMAI(r0, r13)
            throw r3
        L_0x00f4:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r9)
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            java.lang.String r0 = "TYPE_PING length != 8: %s"
            oOOO0O0O.oOo000oo.OooO00o.BsUTWEAMAI(r0, r13)
            throw r3
        L_0x0102:
            if (r7 == 0) goto L_0x0135
            r1 = r1 & r6
            if (r1 == 0) goto L_0x0110
            oOOO0O0O.oO0oooOO.OooO0O0 r1 = r12.source
            byte r1 = r1.readByte()
            r1 = r1 & 255(0xff, float:3.57E-43)
            short r2 = (short) r1
        L_0x0110:
            oOOO0O0O.oO0oooOO.OooO0O0 r1 = r12.source
            int r1 = r1.readInt()
            r1 = r1 & r8
            int r9 = r9 + -4
            int r3 = oOOO0O0O.oOo000oo.OooO00o.DxDJysLV5r(r9, r6, r2)
            oOOO0O0O.oOo000oo.R7N8DF4OVS r4 = r12.continuation
            r4.o0000OOo = r3
            r4.o0000OO0 = r3
            r4.o0000Oo0 = r2
            r4.o0000OO = r6
            r4.o0000OOO = r7
            r10.cWbN6pumKk()
            java.util.ArrayList r2 = r10.Wja3o2vx62()
            r13.BsUTWEAMAI(r2, r7, r1)
            goto L_0x02a6
        L_0x0135:
            java.lang.Object[] r13 = new java.lang.Object[r2]
            java.lang.String r0 = "PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0"
            oOOO0O0O.oOo000oo.OooO00o.BsUTWEAMAI(r0, r13)
            throw r3
        L_0x013d:
            if (r7 != 0) goto L_0x01c5
            r1 = r6 & 1
            if (r1 == 0) goto L_0x0152
            if (r9 != 0) goto L_0x014a
            r13.getClass()
            goto L_0x02a6
        L_0x014a:
            java.lang.Object[] r13 = new java.lang.Object[r2]
            java.lang.String r0 = "FRAME_SIZE_ERROR ack frame should be empty!"
            oOOO0O0O.oOo000oo.OooO00o.BsUTWEAMAI(r0, r13)
            throw r3
        L_0x0152:
            int r1 = r9 % 6
            if (r1 != 0) goto L_0x01b7
            oOOO0O0O.oOo000oo.OooO0Oo r1 = new oOOO0O0O.oOo000oo.OooO0Oo
            r1.<init>()
            r5 = r2
        L_0x015c:
            if (r5 >= r9) goto L_0x01a5
            oOOO0O0O.oO0oooOO.OooO0O0 r6 = r12.source
            short r6 = r6.readShort()
            oOOO0O0O.oO0oooOO.OooO0O0 r7 = r12.source
            int r7 = r7.readInt()
            switch(r6) {
                case 1: goto L_0x019f;
                case 2: goto L_0x0192;
                case 3: goto L_0x0190;
                case 4: goto L_0x0184;
                case 5: goto L_0x016e;
                case 6: goto L_0x019f;
                default: goto L_0x016d;
            }
        L_0x016d:
            goto L_0x01a2
        L_0x016e:
            if (r7 < r4) goto L_0x0176
            r8 = 16777215(0xffffff, float:2.3509886E-38)
            if (r7 > r8) goto L_0x0176
            goto L_0x019f
        L_0x0176:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            java.lang.String r0 = "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s"
            oOOO0O0O.oOo000oo.OooO00o.BsUTWEAMAI(r0, r13)
            throw r3
        L_0x0184:
            if (r7 < 0) goto L_0x0188
            r6 = 7
            goto L_0x019f
        L_0x0188:
            java.lang.Object[] r13 = new java.lang.Object[r2]
            java.lang.String r0 = "PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1"
            oOOO0O0O.oOo000oo.OooO00o.BsUTWEAMAI(r0, r13)
            throw r3
        L_0x0190:
            r6 = r11
            goto L_0x019f
        L_0x0192:
            if (r7 == 0) goto L_0x019f
            if (r7 != r0) goto L_0x0197
            goto L_0x019f
        L_0x0197:
            java.lang.Object[] r13 = new java.lang.Object[r2]
            java.lang.String r0 = "PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1"
            oOOO0O0O.oOo000oo.OooO00o.BsUTWEAMAI(r0, r13)
            throw r3
        L_0x019f:
            r1.BsUTWEAMAI(r6, r7)
        L_0x01a2:
            int r5 = r5 + 6
            goto L_0x015c
        L_0x01a5:
            r13.cWbN6pumKk(r1)
            int r13 = r1.Wja3o2vx62()
            if (r13 < 0) goto L_0x02a6
            int r13 = r1.Wja3o2vx62()
            r10.DxDJysLV5r(r13)
            goto L_0x02a6
        L_0x01b7:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r9)
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            java.lang.String r0 = "TYPE_SETTINGS length %% 6 != 0: %s"
            oOOO0O0O.oOo000oo.OooO00o.BsUTWEAMAI(r0, r13)
            throw r3
        L_0x01c5:
            java.lang.Object[] r13 = new java.lang.Object[r2]
            java.lang.String r0 = "TYPE_SETTINGS streamId != 0"
            oOOO0O0O.oOo000oo.OooO00o.BsUTWEAMAI(r0, r13)
            throw r3
        L_0x01cd:
            if (r9 != r11) goto L_0x01f8
            if (r7 == 0) goto L_0x01f0
            oOOO0O0O.oO0oooOO.OooO0O0 r1 = r12.source
            int r1 = r1.readInt()
            io.grpc.okhttp.internal.framed.ErrorCode r2 = io.grpc.okhttp.internal.framed.ErrorCode.fromHttp2(r1)
            if (r2 == 0) goto L_0x01e2
            r13.R7N8DF4OVS(r7, r2)
            goto L_0x02a6
        L_0x01e2:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            java.lang.String r0 = "TYPE_RST_STREAM unexpected error code: %d"
            oOOO0O0O.oOo000oo.OooO00o.BsUTWEAMAI(r0, r13)
            throw r3
        L_0x01f0:
            java.lang.Object[] r13 = new java.lang.Object[r2]
            java.lang.String r0 = "TYPE_RST_STREAM streamId == 0"
            oOOO0O0O.oOo000oo.OooO00o.BsUTWEAMAI(r0, r13)
            throw r3
        L_0x01f8:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r9)
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            java.lang.String r0 = "TYPE_RST_STREAM length: %d != 4"
            oOOO0O0O.oOo000oo.OooO00o.BsUTWEAMAI(r0, r13)
            throw r3
        L_0x0206:
            r1 = 5
            if (r9 != r1) goto L_0x0222
            if (r7 == 0) goto L_0x021a
            oOOO0O0O.oO0oooOO.OooO0O0 r1 = r12.source
            r1.readInt()
            oOOO0O0O.oO0oooOO.OooO0O0 r1 = r12.source
            r1.readByte()
            r13.getClass()
            goto L_0x02a6
        L_0x021a:
            java.lang.Object[] r13 = new java.lang.Object[r2]
            java.lang.String r0 = "TYPE_PRIORITY streamId == 0"
            oOOO0O0O.oOo000oo.OooO00o.BsUTWEAMAI(r0, r13)
            throw r3
        L_0x0222:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r9)
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            java.lang.String r0 = "TYPE_PRIORITY length: %d != 5"
            oOOO0O0O.oOo000oo.OooO00o.BsUTWEAMAI(r0, r13)
            throw r3
        L_0x0230:
            if (r7 == 0) goto L_0x0275
            r3 = r6 & 1
            if (r3 == 0) goto L_0x0238
            r3 = r0
            goto L_0x0239
        L_0x0238:
            r3 = r2
        L_0x0239:
            r1 = r1 & r6
            if (r1 == 0) goto L_0x0245
            oOOO0O0O.oO0oooOO.OooO0O0 r1 = r12.source
            byte r1 = r1.readByte()
            r1 = r1 & 255(0xff, float:3.57E-43)
            short r2 = (short) r1
        L_0x0245:
            r1 = r6 & 32
            if (r1 == 0) goto L_0x0258
            oOOO0O0O.oO0oooOO.OooO0O0 r1 = r12.source
            r1.readInt()
            oOOO0O0O.oO0oooOO.OooO0O0 r1 = r12.source
            r1.readByte()
            r13.getClass()
            int r9 = r9 + -5
        L_0x0258:
            int r1 = oOOO0O0O.oOo000oo.OooO00o.DxDJysLV5r(r9, r6, r2)
            oOOO0O0O.oOo000oo.R7N8DF4OVS r4 = r12.continuation
            r4.o0000OOo = r1
            r4.o0000OO0 = r1
            r4.o0000Oo0 = r2
            r4.o0000OO = r6
            r4.o0000OOO = r7
            r10.cWbN6pumKk()
            java.util.ArrayList r1 = r10.Wja3o2vx62()
            io.grpc.okhttp.internal.framed.HeadersMode r2 = io.grpc.okhttp.internal.framed.HeadersMode.SPDY_SYN_STREAM
            r13.eyd3OXAZgV(r7, r1, r3)
            goto L_0x02a6
        L_0x0275:
            java.lang.Object[] r13 = new java.lang.Object[r2]
            java.lang.String r0 = "PROTOCOL_ERROR: TYPE_HEADERS streamId == 0"
            oOOO0O0O.oOo000oo.OooO00o.BsUTWEAMAI(r0, r13)
            throw r3
        L_0x027d:
            r4 = r6 & 1
            if (r4 == 0) goto L_0x0283
            r5 = r0
            goto L_0x0284
        L_0x0283:
            r5 = r2
        L_0x0284:
            r4 = r6 & 32
            if (r4 != 0) goto L_0x02a7
            r1 = r1 & r6
            if (r1 == 0) goto L_0x0294
            oOOO0O0O.oO0oooOO.OooO0O0 r1 = r12.source
            byte r1 = r1.readByte()
            r1 = r1 & 255(0xff, float:3.57E-43)
            short r2 = (short) r1
        L_0x0294:
            int r8 = oOOO0O0O.oOo000oo.OooO00o.DxDJysLV5r(r9, r6, r2)
            oOOO0O0O.oO0oooOO.OooO0O0 r1 = r12.source
            r4 = r13
            r6 = r7
            r7 = r1
            r4.HISPj7KHQ7(r5, r6, r7, r8, r9)
            oOOO0O0O.oO0oooOO.OooO0O0 r13 = r12.source
            long r1 = (long) r2
            r13.skip(r1)
        L_0x02a6:
            return r0
        L_0x02a7:
            java.lang.Object[] r13 = new java.lang.Object[r2]
            java.lang.String r0 = "PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA"
            oOOO0O0O.oOo000oo.OooO00o.BsUTWEAMAI(r0, r13)
            throw r3
        L_0x02af:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r9)
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            java.lang.String r0 = "FRAME_SIZE_ERROR: %s"
            oOOO0O0O.oOo000oo.OooO00o.BsUTWEAMAI(r0, r13)
            throw r3
        L_0x02bd:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOo000oo.C9752SJowARcXwM.Wja3o2vx62(io.grpc.okhttp.DxDJysLV5r):boolean");
    }

    public final void close() {
        this.source.close();
    }
}
