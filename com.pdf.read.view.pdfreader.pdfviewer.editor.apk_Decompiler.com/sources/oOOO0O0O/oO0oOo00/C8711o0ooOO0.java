package oOOO0O0O.oO0ooO00;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import oOOO0O0O.oO0oO00o.C8207OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.o0ooOO0  reason: case insensitive filesystem */
public final class C8711o0ooOO0 implements KSerializer {
    public static final C8711o0ooOO0 HISPj7KHQ7 = new Object();
    @NotNull
    private static final SerialDescriptor descriptor = C8691OoooOoO.HISPj7KHQ7("kotlin.UInt", Oooo000.HISPj7KHQ7);

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        return new C8207OooO0oO(decoder.OooO0o0(descriptor).SJowARcXwM());
    }

    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public final void serialize(Encoder encoder, Object obj) {
        int HISPj7KHQ72 = ((C8207OooO0oO) obj).HISPj7KHQ7();
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        encoder.OooO0OO(descriptor).OooOOoo(HISPj7KHQ72);
    }
}
