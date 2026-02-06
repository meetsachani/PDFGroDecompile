package oOOO0O0O.oO0ooO0;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.DxDJysLV5r;
import kotlinx.serialization.json.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO0.OooOO0o  reason: case insensitive filesystem */
public final class C8633OooOO0o implements KSerializer {
    public static final C8633OooOO0o HISPj7KHQ7 = new Object();
    @NotNull
    private static final SerialDescriptor descriptor = C8632OooOO0O.HISPj7KHQ7;

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        C6887OooO0oo.OooO0Oo(decoder);
        o00O0O o00o0o = o00O0O.HISPj7KHQ7;
        return new DxDJysLV5r((Map) C8259OooOO0O.HISPj7KHQ7(eyd3OXAZgV.HISPj7KHQ7).deserialize(decoder));
    }

    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public final void serialize(Encoder encoder, Object obj) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) obj;
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "value");
        C6887OooO0oo.OooO0o0(encoder);
        o00O0O o00o0o = o00O0O.HISPj7KHQ7;
        C8259OooOO0O.HISPj7KHQ7(eyd3OXAZgV.HISPj7KHQ7).serialize(encoder, dxDJysLV5r);
    }
}
