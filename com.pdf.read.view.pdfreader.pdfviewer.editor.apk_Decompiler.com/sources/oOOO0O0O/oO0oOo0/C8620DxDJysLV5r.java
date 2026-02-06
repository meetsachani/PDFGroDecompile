package oOOO0O0O.oO0ooO0;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.HISPj7KHQ7;
import kotlinx.serialization.json.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO00.C8643DxDJysLV5r;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C8620DxDJysLV5r implements KSerializer {
    public static final C8620DxDJysLV5r HISPj7KHQ7 = new Object();
    @NotNull
    private static final SerialDescriptor descriptor = C8641eyd3OXAZgV.HISPj7KHQ7;

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        C6887OooO0oo.OooO0Oo(decoder);
        return new HISPj7KHQ7((List) new C8643DxDJysLV5r(eyd3OXAZgV.HISPj7KHQ7).deserialize(decoder));
    }

    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public final void serialize(Encoder encoder, Object obj) {
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) obj;
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "value");
        C6887OooO0oo.OooO0o0(encoder);
        new C8643DxDJysLV5r(eyd3OXAZgV.HISPj7KHQ7).serialize(encoder, hISPj7KHQ7);
    }
}
