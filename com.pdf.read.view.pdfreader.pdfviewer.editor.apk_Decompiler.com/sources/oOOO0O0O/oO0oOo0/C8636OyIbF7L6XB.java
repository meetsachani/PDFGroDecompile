package oOOO0O0O.oO0ooO0;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.BsUTWEAMAI;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.Wja3o2vx62;
import kotlinx.serialization.json.internal.JsonDecodingException;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.o00O0O;
import oOOO0O0O.oO0ooO0O.C8741OooOoOO;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO0.OyIbF7L6XB  reason: case insensitive filesystem */
public abstract class C8636OyIbF7L6XB {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    @NotNull
    private static final SerialDescriptor jsonUnquotedLiteralDescriptor = C8691OoooOoO.HISPj7KHQ7("kotlinx.serialization.json.JsonUnquotedLiteral", o00O0O.HISPj7KHQ7);

    public static final SerialDescriptor BsUTWEAMAI() {
        return jsonUnquotedLiteralDescriptor;
    }

    public static final int DxDJysLV5r(BsUTWEAMAI bsUTWEAMAI) {
        try {
            long SJowARcXwM = new C8741OooOoOO(bsUTWEAMAI.HISPj7KHQ7()).SJowARcXwM();
            if (-2147483648L <= SJowARcXwM && SJowARcXwM <= 2147483647L) {
                return (int) SJowARcXwM;
            }
            throw new NumberFormatException(bsUTWEAMAI.HISPj7KHQ7() + " is not an Int");
        } catch (JsonDecodingException e) {
            throw new NumberFormatException(e.getMessage());
        }
    }

    public static final BsUTWEAMAI HISPj7KHQ7(Number number) {
        return new C8628OooO0o0(number, false, (SerialDescriptor) null);
    }

    public static final BsUTWEAMAI Wja3o2vx62(String str) {
        return str == null ? JsonNull.INSTANCE : new C8628OooO0o0(str, true, (SerialDescriptor) null);
    }

    public static final void eyd3OXAZgV(String str, Wja3o2vx62 wja3o2vx62) {
        throw new IllegalArgumentException("Element " + C8256OooO0oO.Wja3o2vx62(wja3o2vx62.getClass()) + " is not a " + str);
    }
}
