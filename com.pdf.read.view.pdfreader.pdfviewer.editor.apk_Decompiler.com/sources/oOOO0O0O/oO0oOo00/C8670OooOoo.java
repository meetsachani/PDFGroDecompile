package oOOO0O0O.oO0ooO00;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO0ooO00.OooOoo  reason: case insensitive filesystem */
public final class C8670OooOoo implements OooOo {
    public final /* synthetic */ KSerializer HISPj7KHQ7;

    public C8670OooOoo(KSerializer kSerializer) {
        this.HISPj7KHQ7 = kSerializer;
    }

    public final KSerializer[] childSerializers() {
        return new KSerializer[]{this.HISPj7KHQ7};
    }

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        throw new IllegalStateException("unsupported".toString());
    }

    public final SerialDescriptor getDescriptor() {
        throw new IllegalStateException("unsupported".toString());
    }

    public final void serialize(Encoder encoder, Object obj) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        throw new IllegalStateException("unsupported".toString());
    }

    public final KSerializer[] typeParametersSerializers() {
        return C8691OoooOoO.HISPj7KHQ7;
    }
}
