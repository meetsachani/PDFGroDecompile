package oOOO0O0O.oO0ooO00;

import kotlin.Unit;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class o0O0O00 implements KSerializer {
    public static final o0O0O00 HISPj7KHQ7 = new o0O0O00();
    private final /* synthetic */ DxDJysLV5r $$delegate_0 = new DxDJysLV5r(Unit.INSTANCE);

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        this.$$delegate_0.deserialize(decoder);
        return Unit.INSTANCE;
    }

    public final SerialDescriptor getDescriptor() {
        return this.$$delegate_0.getDescriptor();
    }

    public final void serialize(Encoder encoder, Object obj) {
        Unit unit = (Unit) obj;
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(unit, "value");
        this.$$delegate_0.serialize(encoder, unit);
    }
}
