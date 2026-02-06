package oOOO0O0O.oO0ooO00;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0oo.C8603BsUTWEAMAI;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.OooO0oO  reason: case insensitive filesystem */
public final class C8652OooO0oO implements KSerializer {
    public static final C8652OooO0oO HISPj7KHQ7 = new Object();
    @NotNull
    private static final SerialDescriptor descriptor = new C8695OooooO0("kotlin.Char", C8603BsUTWEAMAI.eyd3OXAZgV);

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        return Character.valueOf(decoder.OooOO0o());
    }

    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public final void serialize(Encoder encoder, Object obj) {
        char charValue = ((Character) obj).charValue();
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        encoder.OooOOOO(charValue);
    }
}
