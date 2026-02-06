package oOOO0O0O.oO0ooO00;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0oo.C8603BsUTWEAMAI;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.OooOOo0  reason: case insensitive filesystem */
public final class C8662OooOOo0 implements KSerializer {
    public static final C8662OooOOo0 HISPj7KHQ7 = new Object();
    @NotNull
    private static final SerialDescriptor descriptor = new C8695OooooO0("kotlin.Double", C8603BsUTWEAMAI.DxDJysLV5r);

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        return Double.valueOf(decoder.OooOO0());
    }

    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public final void serialize(Encoder encoder, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        encoder.R7N8DF4OVS(doubleValue);
    }
}
