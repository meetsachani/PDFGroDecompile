package oOOO0O0O.oO0ooO0;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.Wja3o2vx62;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.BsUTWEAMAI;
import kotlinx.serialization.json.JsonNull;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oo0oo.C8603BsUTWEAMAI;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO0.OooOOO0  reason: case insensitive filesystem */
public final class C8635OooOOO0 implements KSerializer {
    public static final C8635OooOOO0 HISPj7KHQ7 = new Object();
    @NotNull
    private static final SerialDescriptor descriptor = Wja3o2vx62.eyd3OXAZgV("kotlinx.serialization.json.JsonPrimitive", C8603BsUTWEAMAI.OyIbF7L6XB, new SerialDescriptor[0], SerialDescriptorsKt$buildSerialDescriptor$1.INSTANCE);

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        kotlinx.serialization.json.Wja3o2vx62 cWbN6pumKk = C6887OooO0oo.OooO0Oo(decoder).cWbN6pumKk();
        if (cWbN6pumKk instanceof BsUTWEAMAI) {
            return (BsUTWEAMAI) cWbN6pumKk;
        }
        throw oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.DxDJysLV5r(-1, "Unexpected JSON element, expected JsonPrimitive, had " + C8256OooO0oO.Wja3o2vx62(cWbN6pumKk.getClass()), cWbN6pumKk.toString());
    }

    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public final void serialize(Encoder encoder, Object obj) {
        BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) obj;
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "value");
        C6887OooO0oo.OooO0o0(encoder);
        if (bsUTWEAMAI instanceof JsonNull) {
            encoder.OooO0Oo(C8622OooO.HISPj7KHQ7, JsonNull.INSTANCE);
        } else {
            encoder.OooO0Oo(C8627OooO0o.HISPj7KHQ7, (C8628OooO0o0) bsUTWEAMAI);
        }
    }
}
