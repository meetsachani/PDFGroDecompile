package io.ktor.websocket;

import oOOO0O0O.oO0OO0O.OooO0OO;
import org.jetbrains.annotations.NotNull;

public enum FrameType {
    TEXT(false, 1),
    BINARY(false, 2),
    CLOSE(true, 8),
    PING(true, 9),
    PONG(true, 10);
    
    @NotNull
    public static final OooO0OO Companion = null;
    /* access modifiers changed from: private */
    @NotNull
    public static final FrameType[] byOpcodeArray = null;
    /* access modifiers changed from: private */
    public static final int maxOpcode = 0;
    private final boolean controlFrame;
    private final int opcode;

    /* JADX WARNING: type inference failed for: r0v6, types: [oOOO0O0O.oO0OO0O.OooO0OO, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0093, code lost:
        r10 = null;
     */
    static {
        /*
            io.ktor.websocket.FrameType r0 = new io.ktor.websocket.FrameType
            java.lang.String r1 = "TEXT"
            r2 = 0
            r3 = 1
            r0.<init>(r1, r2, r2, r3)
            TEXT = r0
            io.ktor.websocket.FrameType r0 = new io.ktor.websocket.FrameType
            java.lang.String r1 = "BINARY"
            r4 = 2
            r0.<init>(r1, r3, r2, r4)
            BINARY = r0
            io.ktor.websocket.FrameType r0 = new io.ktor.websocket.FrameType
            java.lang.String r1 = "CLOSE"
            r5 = 8
            r0.<init>(r1, r4, r3, r5)
            CLOSE = r0
            io.ktor.websocket.FrameType r0 = new io.ktor.websocket.FrameType
            r1 = 9
            java.lang.String r4 = "PING"
            r5 = 3
            r0.<init>(r4, r5, r3, r1)
            PING = r0
            io.ktor.websocket.FrameType r0 = new io.ktor.websocket.FrameType
            r1 = 10
            java.lang.String r4 = "PONG"
            r5 = 4
            r0.<init>(r4, r5, r3, r1)
            PONG = r0
            io.ktor.websocket.FrameType[] r0 = $values()
            $VALUES = r0
            oOOO0O0O.oO0OO0O.OooO0OO r0 = new oOOO0O0O.oO0OO0O.OooO0OO
            r0.<init>()
            Companion = r0
            io.ktor.websocket.FrameType[] r0 = values()
            int r1 = r0.length
            r4 = 0
            if (r1 != 0) goto L_0x004f
            r1 = r4
            goto L_0x0074
        L_0x004f:
            r1 = r0[r2]
            int r5 = r0.length
            int r5 = r5 - r3
            if (r5 != 0) goto L_0x0056
            goto L_0x0074
        L_0x0056:
            int r6 = r1.opcode
            oOOO0O0O.oO0oOOoO.SJowARcXwM r7 = new oOOO0O0O.oO0oOOoO.SJowARcXwM
            r7.<init>(r3, r5, r3)
            oOOO0O0O.oO0oOOoO.cWbN6pumKk r5 = r7.iterator()
        L_0x0061:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x0074
            int r7 = r5.HISPj7KHQ7()
            r7 = r0[r7]
            int r8 = r7.opcode
            if (r6 >= r8) goto L_0x0061
            r1 = r7
            r6 = r8
            goto L_0x0061
        L_0x0074:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r1)
            int r0 = r1.opcode
            maxOpcode = r0
            int r0 = r0 + r3
            io.ktor.websocket.FrameType[] r1 = new io.ktor.websocket.FrameType[r0]
            r5 = r2
        L_0x007f:
            if (r5 >= r0) goto L_0x00a2
            io.ktor.websocket.FrameType[] r6 = values()
            int r7 = r6.length
            r8 = r2
            r9 = r8
            r10 = r4
        L_0x0089:
            if (r8 >= r7) goto L_0x009a
            r11 = r6[r8]
            int r12 = r11.opcode
            if (r12 != r5) goto L_0x0097
            if (r9 == 0) goto L_0x0095
        L_0x0093:
            r10 = r4
            goto L_0x009d
        L_0x0095:
            r9 = r3
            r10 = r11
        L_0x0097:
            int r8 = r8 + 1
            goto L_0x0089
        L_0x009a:
            if (r9 != 0) goto L_0x009d
            goto L_0x0093
        L_0x009d:
            r1[r5] = r10
            int r5 = r5 + 1
            goto L_0x007f
        L_0x00a2:
            byOpcodeArray = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.FrameType.<clinit>():void");
    }

    private FrameType(boolean z, int i) {
        this.controlFrame = z;
        this.opcode = i;
    }

    public final boolean getControlFrame() {
        return this.controlFrame;
    }

    public final int getOpcode() {
        return this.opcode;
    }
}
