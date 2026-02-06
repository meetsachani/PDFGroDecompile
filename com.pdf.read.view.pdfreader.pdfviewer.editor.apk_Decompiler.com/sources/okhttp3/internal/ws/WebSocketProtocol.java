package okhttp3.internal.ws;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oooOO.C8771OooO0OO;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.C8805SJowARcXwM;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class WebSocketProtocol {
    @NotNull
    public static final String ACCEPT_MAGIC = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";
    public static final int B0_FLAG_FIN = 128;
    public static final int B0_FLAG_RSV1 = 64;
    public static final int B0_FLAG_RSV2 = 32;
    public static final int B0_FLAG_RSV3 = 16;
    public static final int B0_MASK_OPCODE = 15;
    public static final int B1_FLAG_MASK = 128;
    public static final int B1_MASK_LENGTH = 127;
    public static final int CLOSE_CLIENT_GOING_AWAY = 1001;
    public static final long CLOSE_MESSAGE_MAX = 123;
    public static final int CLOSE_NO_STATUS_CODE = 1005;
    @NotNull
    public static final WebSocketProtocol INSTANCE = new WebSocketProtocol();
    public static final int OPCODE_BINARY = 2;
    public static final int OPCODE_CONTINUATION = 0;
    public static final int OPCODE_CONTROL_CLOSE = 8;
    public static final int OPCODE_CONTROL_PING = 9;
    public static final int OPCODE_CONTROL_PONG = 10;
    public static final int OPCODE_FLAG_CONTROL = 8;
    public static final int OPCODE_TEXT = 1;
    public static final long PAYLOAD_BYTE_MAX = 125;
    public static final int PAYLOAD_LONG = 127;
    public static final int PAYLOAD_SHORT = 126;
    public static final long PAYLOAD_SHORT_MAX = 65535;

    private WebSocketProtocol() {
    }

    @NotNull
    public final String acceptHeader(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8771OooO0OO oooO0OO = ByteString.Companion;
        String OoooOoO = C8255OooO0o0.OoooOoO(ACCEPT_MAGIC, str);
        oooO0OO.getClass();
        return C8771OooO0OO.eyd3OXAZgV(OoooOoO).sha1().base64();
    }

    @Nullable
    public final String closeCodeExceptionMessage(int i) {
        if (i < 1000 || i >= 5000) {
            return C8255OooO0o0.OoooOoO(Integer.valueOf(i), "Code must be in range [1000,5000): ");
        }
        if ((1004 > i || i >= 1007) && (1015 > i || i >= 3000)) {
            return null;
        }
        return OooOOO0.SJowARcXwM("Code ", i, " is reserved and may not be used.");
    }

    public final void toggleMask(@NotNull C8805SJowARcXwM sJowARcXwM, @NotNull byte[] bArr) {
        long j;
        C8255OooO0o0.OooOOO0(sJowARcXwM, "cursor");
        C8255OooO0o0.OooOOO0(bArr, "key");
        int length = bArr.length;
        int i = 0;
        do {
            byte[] bArr2 = sJowARcXwM.o0000OOo;
            int i2 = sJowARcXwM.o0000Oo0;
            int i3 = sJowARcXwM.o0000Oo;
            if (bArr2 != null) {
                while (i2 < i3) {
                    int i4 = i % length;
                    bArr2[i2] = (byte) (bArr2[i2] ^ bArr[i4]);
                    i2++;
                    i = i4 + 1;
                }
            }
            long j2 = sJowARcXwM.o0000OOO;
            C8803OyIbF7L6XB oyIbF7L6XB = sJowARcXwM.o0000OO0;
            C8255OooO0o0.OooOO0(oyIbF7L6XB);
            if (j2 != oyIbF7L6XB.o000oOoO()) {
                j = sJowARcXwM.o0000OOO;
            } else {
                throw new IllegalStateException("no more bytes".toString());
            }
        } while (sJowARcXwM.eyd3OXAZgV(j == -1 ? 0 : j + ((long) (sJowARcXwM.o0000Oo - sJowARcXwM.o0000Oo0))) != -1);
    }

    public final void validateCloseCode(int i) {
        String closeCodeExceptionMessage = closeCodeExceptionMessage(i);
        if (closeCodeExceptionMessage != null) {
            C8255OooO0o0.OooOO0(closeCodeExceptionMessage);
            throw new IllegalArgumentException(closeCodeExceptionMessage.toString());
        }
    }
}
