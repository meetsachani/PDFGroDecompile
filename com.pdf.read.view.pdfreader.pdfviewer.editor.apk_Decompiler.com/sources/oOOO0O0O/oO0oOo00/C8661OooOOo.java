package oOOO0O0O.oO0ooO00;

import kotlin.time.DurationUnit;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO00o00.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7;
import oOOO0O0O.oO0oOo0.C8328eyd3OXAZgV;
import oOOO0O0O.oO0oo0oo.C8603BsUTWEAMAI;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.OooOOo  reason: case insensitive filesystem */
public final class C8661OooOOo implements KSerializer {
    public static final C8661OooOOo HISPj7KHQ7 = new Object();
    @NotNull
    private static final SerialDescriptor descriptor = new C8695OooooO0("kotlin.time.Duration", C8603BsUTWEAMAI.OyIbF7L6XB);

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        int i = C8326HISPj7KHQ7.o0000OO0;
        String OooOOOO = decoder.OooOOOO();
        C8255OooO0o0.OooOOO0(OooOOOO, "value");
        try {
            return new C8326HISPj7KHQ7(C8328eyd3OXAZgV.HISPj7KHQ7(OooOOOO));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(OooOOO0.OooO00o("Invalid ISO duration string format: '", OooOOOO, "'."), e);
        }
    }

    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public final void serialize(Encoder encoder, Object obj) {
        long j;
        Encoder encoder2 = encoder;
        long OooO0OO = ((C8326HISPj7KHQ7) obj).OooO0OO();
        C8255OooO0o0.OooOOO0(encoder2, "encoder");
        int i = C8326HISPj7KHQ7.o0000OO0;
        StringBuilder sb = new StringBuilder();
        int i2 = (OooO0OO > 0 ? 1 : (OooO0OO == 0 ? 0 : -1));
        if (i2 < 0) {
            sb.append('-');
        }
        sb.append("PT");
        boolean z = true;
        if (i2 < 0) {
            j = ((-(OooO0OO >> 1)) << 1) + ((long) (((int) OooO0OO) & 1));
            C8326HISPj7KHQ7.BsUTWEAMAI(j);
        } else {
            j = OooO0OO;
        }
        long OooO00o = C8326HISPj7KHQ7.OooO00o(j, DurationUnit.HOURS);
        int OooO00o2 = C8326HISPj7KHQ7.SJowARcXwM(j) ? 0 : (int) (C8326HISPj7KHQ7.OooO00o(j, DurationUnit.MINUTES) % ((long) 60));
        int OooO00o3 = C8326HISPj7KHQ7.SJowARcXwM(j) ? 0 : (int) (C8326HISPj7KHQ7.OooO00o(j, DurationUnit.SECONDS) % ((long) 60));
        int cWbN6pumKk = C8326HISPj7KHQ7.cWbN6pumKk(j);
        if (C8326HISPj7KHQ7.SJowARcXwM(OooO0OO)) {
            OooO00o = 9999999999999L;
        }
        boolean z2 = OooO00o != 0;
        boolean z3 = (OooO00o3 == 0 && cWbN6pumKk == 0) ? false : true;
        if (OooO00o2 == 0 && (!z3 || !z2)) {
            z = false;
        }
        if (z2) {
            sb.append(OooO00o);
            sb.append('H');
        }
        if (z) {
            sb.append(OooO00o2);
            sb.append('M');
        }
        if (z3 || (!z2 && !z)) {
            C8326HISPj7KHQ7.eyd3OXAZgV(sb, OooO00o3, cWbN6pumKk, 9, HISPj7KHQ7.o0000OO0, true);
        }
        encoder2.OooOo0o(sb.toString());
    }
}
