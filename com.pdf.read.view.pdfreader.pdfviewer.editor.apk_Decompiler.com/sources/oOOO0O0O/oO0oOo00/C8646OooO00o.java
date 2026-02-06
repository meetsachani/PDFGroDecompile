package oOOO0O0O.oO0ooO00;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0oo.C8603BsUTWEAMAI;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.OooO00o  reason: case insensitive filesystem */
public final class C8646OooO00o implements KSerializer {
    public static final C8646OooO00o HISPj7KHQ7 = new Object();
    @NotNull
    private static final SerialDescriptor descriptor = new C8695OooooO0("kotlin.Byte", C8603BsUTWEAMAI.Wja3o2vx62);

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        return Byte.valueOf(decoder.OooOo0o());
    }

    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public final void serialize(Encoder encoder, Object obj) {
        byte byteValue = ((Number) obj).byteValue();
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        encoder.SJowARcXwM(byteValue);
    }
}
