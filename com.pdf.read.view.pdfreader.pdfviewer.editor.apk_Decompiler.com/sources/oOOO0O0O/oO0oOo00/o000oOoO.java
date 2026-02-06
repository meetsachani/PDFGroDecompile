package oOOO0O0O.oO0ooO00;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class o000oOoO implements KSerializer {
    @NotNull
    private final SerialDescriptor descriptor;
    @NotNull
    private final KSerializer serializer;

    public o000oOoO(KSerializer kSerializer) {
        C8255OooO0o0.OooOOO0(kSerializer, "serializer");
        this.serializer = kSerializer;
        this.descriptor = new C8699Oooooo0(kSerializer.getDescriptor());
    }

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        if (decoder.OooOo00()) {
            return decoder.OooOOoo(this.serializer);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && o000oOoO.class == obj.getClass() && C8255OooO0o0.OooO0o(this.serializer, ((o000oOoO) obj).serializer);
    }

    public final SerialDescriptor getDescriptor() {
        return this.descriptor;
    }

    public final int hashCode() {
        return this.serializer.hashCode();
    }

    public final void serialize(Encoder encoder, Object obj) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        if (obj != null) {
            encoder.OooO0Oo(this.serializer, obj);
        } else {
            encoder.OooO0oo();
        }
    }
}
