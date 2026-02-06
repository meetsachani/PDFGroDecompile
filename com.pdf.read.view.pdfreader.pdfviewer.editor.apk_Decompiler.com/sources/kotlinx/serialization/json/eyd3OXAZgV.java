package kotlinx.serialization.json;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.Wja3o2vx62;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0oo.C8614eyd3OXAZgV;
import oOOO0O0O.oO0ooO0.C8620DxDJysLV5r;
import oOOO0O0O.oO0ooO0.C8633OooOO0o;
import oOOO0O0O.oO0ooO0.C8635OooOOO0;
import org.jetbrains.annotations.NotNull;

public final class eyd3OXAZgV implements KSerializer {
    public static final eyd3OXAZgV HISPj7KHQ7 = new Object();
    @NotNull
    private static final SerialDescriptor descriptor = Wja3o2vx62.eyd3OXAZgV("kotlinx.serialization.json.JsonElement", C8614eyd3OXAZgV.Wja3o2vx62, new SerialDescriptor[0], JsonElementSerializer$descriptor$1.INSTANCE);

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        return C6887OooO0oo.OooO0Oo(decoder).cWbN6pumKk();
    }

    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public final void serialize(Encoder encoder, Object obj) {
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) obj;
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "value");
        C6887OooO0oo.OooO0o0(encoder);
        if (wja3o2vx62 instanceof BsUTWEAMAI) {
            encoder.OooO0Oo(C8635OooOOO0.HISPj7KHQ7, wja3o2vx62);
        } else if (wja3o2vx62 instanceof DxDJysLV5r) {
            encoder.OooO0Oo(C8633OooOO0o.HISPj7KHQ7, wja3o2vx62);
        } else if (wja3o2vx62 instanceof HISPj7KHQ7) {
            encoder.OooO0Oo(C8620DxDJysLV5r.HISPj7KHQ7, wja3o2vx62);
        }
    }
}
