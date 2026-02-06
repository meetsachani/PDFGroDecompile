package oOOO0O0O.o00000Oo;

import androidx.compose.ui.graphics.colorspace.HISPj7KHQ7;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o00000o0.C1125DxDJysLV5r;
import oOOO0O0O.o00000o0.C1133cWbN6pumKk;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import okhttp3.internal.ws.WebSocketProtocol;

public final class OooOO0O {
    /* access modifiers changed from: private */
    public static final long Black = C6676OooO0o.OooOoO(4278190080L);
    /* access modifiers changed from: private */
    public static final long Blue = C6676OooO0o.OooOoO(4278190335L);
    private static final long Cyan = C6676OooO0o.OooOoO(4278255615L);
    private static final long DarkGray = C6676OooO0o.OooOoO(4282664004L);
    /* access modifiers changed from: private */
    public static final long Gray = C6676OooO0o.OooOoO(4287137928L);
    private static final long Green = C6676OooO0o.OooOoO(4278255360L);
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final long LightGray = C6676OooO0o.OooOoO(4291611852L);
    private static final long Magenta = C6676OooO0o.OooOoO(4294902015L);
    /* access modifiers changed from: private */
    public static final long Red = C6676OooO0o.OooOoO(4294901760L);
    /* access modifiers changed from: private */
    public static final long Transparent = C6676OooO0o.OooOoO0(0);
    /* access modifiers changed from: private */
    public static final long Unspecified = C6676OooO0o.OooOo(0.0f, 0.0f, 0.0f, 0.0f, HISPj7KHQ7.OooOO0o());
    /* access modifiers changed from: private */
    public static final long White = C6676OooO0o.OooOoO(4294967295L);
    private static final long Yellow = C6676OooO0o.OooOoO(4294967040L);
    private final long value;

    public /* synthetic */ OooOO0O(long j) {
        this.value = j;
    }

    public static final boolean OooO00o(long j, long j2) {
        return j == j2;
    }

    public static final float OooO0O0(long j) {
        float OoooOoo;
        float f;
        if ((63 & j) == 0) {
            OoooOoo = (float) Wja3o2vx62.OoooOoo((j >>> 56) & 255);
            f = 255.0f;
        } else {
            OoooOoo = (float) Wja3o2vx62.OoooOoo((j >>> 6) & 1023);
            f = 1023.0f;
        }
        return OoooOoo / f;
    }

    public static final float OooO0OO(long j) {
        return (63 & j) == 0 ? ((float) Wja3o2vx62.OoooOoo((j >>> 32) & 255)) / 255.0f : OooOOO.Wja3o2vx62((short) ((int) ((j >>> 16) & WebSocketProtocol.PAYLOAD_SHORT_MAX)));
    }

    public static final C1125DxDJysLV5r OooO0Oo(long j) {
        return HISPj7KHQ7.SJowARcXwM()[(int) (j & 63)];
    }

    public static final float OooO0o(long j) {
        return (63 & j) == 0 ? ((float) Wja3o2vx62.OoooOoo((j >>> 48) & 255)) / 255.0f : OooOOO.Wja3o2vx62((short) ((int) ((j >>> 48) & WebSocketProtocol.PAYLOAD_SHORT_MAX)));
    }

    public static final float OooO0o0(long j) {
        return (63 & j) == 0 ? ((float) Wja3o2vx62.OoooOoo((j >>> 40) & 255)) / 255.0f : OooOOO.Wja3o2vx62((short) ((int) ((j >>> 32) & WebSocketProtocol.PAYLOAD_SHORT_MAX)));
    }

    public static String OooO0oO(long j) {
        return "Color(" + OooO0o(j) + ", " + OooO0o0(j) + ", " + OooO0OO(j) + ", " + OooO0O0(j) + ", " + OooO0Oo(j).cWbN6pumKk() + ')';
    }

    public static long OyIbF7L6XB(long j, float f) {
        return C6676OooO0o.OooOo(OooO0o(j), OooO0o0(j), OooO0OO(j), f, OooO0Oo(j));
    }

    public static final long SJowARcXwM(long j, C1125DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "colorSpace");
        if (dxDJysLV5r.equals(OooO0Oo(j))) {
            return j;
        }
        C1133cWbN6pumKk OooOO0O = C8259OooOO0O.OooOO0O(OooO0Oo(j), dxDJysLV5r, 2);
        float[] fArr = {OooO0o(j), OooO0o0(j), OooO0OO(j), OooO0O0(j)};
        OooOO0O.HISPj7KHQ7(fArr);
        return C6676OooO0o.OooOo(fArr[0], fArr[1], fArr[2], fArr[3], dxDJysLV5r);
    }

    public final /* synthetic */ long OooO0oo() {
        return this.value;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof OooOO0O) && this.value == ((OooOO0O) obj).value;
    }

    public final int hashCode() {
        return Long.hashCode(this.value);
    }

    public final String toString() {
        return OooO0oO(this.value);
    }
}
