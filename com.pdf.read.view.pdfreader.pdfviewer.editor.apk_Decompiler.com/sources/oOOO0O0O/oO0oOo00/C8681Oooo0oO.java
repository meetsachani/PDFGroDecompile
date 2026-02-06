package oOOO0O0O.oO0ooO00;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0oo.C8603BsUTWEAMAI;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.Oooo0oO  reason: case insensitive filesystem */
public final class C8681Oooo0oO implements KSerializer {
    public static final C8681Oooo0oO HISPj7KHQ7 = new Object();
    @NotNull
    private static final SerialDescriptor descriptor = new C8695OooooO0("kotlin.Long", C8603BsUTWEAMAI.cWbN6pumKk);

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        return Long.valueOf(decoder.OooO0O0());
    }

    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public final void serialize(Encoder encoder, Object obj) {
        long longValue = ((Number) obj).longValue();
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        encoder.OooO0o0(longValue);
    }
}
