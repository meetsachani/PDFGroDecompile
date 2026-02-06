package oOOO0O0O.oO0ooO0;

import com.itextpdf.text.pdf.PdfBoolean;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.Wja3o2vx62;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import oOOO0O0O.oO0oO00o.C8209OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oO0oOo00.C8335OooOOOo;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0ooO00.o0OOO0o;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO0.OooO0o  reason: case insensitive filesystem */
public final class C8627OooO0o implements KSerializer {
    public static final C8627OooO0o HISPj7KHQ7 = new Object();
    @NotNull
    private static final SerialDescriptor descriptor = Wja3o2vx62.HISPj7KHQ7("kotlinx.serialization.json.JsonLiteral");

    public final Object deserialize(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "decoder");
        kotlinx.serialization.json.Wja3o2vx62 cWbN6pumKk = C6887OooO0oo.OooO0Oo(decoder).cWbN6pumKk();
        if (cWbN6pumKk instanceof C8628OooO0o0) {
            return (C8628OooO0o0) cWbN6pumKk;
        }
        throw oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.DxDJysLV5r(-1, "Unexpected JSON element, expected JsonLiteral, had " + C8256OooO0oO.Wja3o2vx62(cWbN6pumKk.getClass()), cWbN6pumKk.toString());
    }

    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    public final void serialize(Encoder encoder, Object obj) {
        C8628OooO0o0 oooO0o0 = (C8628OooO0o0) obj;
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(oooO0o0, "value");
        C6887OooO0oo.OooO0o0(encoder);
        if (oooO0o0.BsUTWEAMAI()) {
            encoder.OooOo0o(oooO0o0.HISPj7KHQ7());
        } else if (oooO0o0.DxDJysLV5r() != null) {
            encoder.OooO0OO(oooO0o0.DxDJysLV5r()).OooOo0o(oooO0o0.HISPj7KHQ7());
        } else {
            Long o0OOO0o = C8337OooOOo0.o0OOO0o(oooO0o0.HISPj7KHQ7());
            if (o0OOO0o != null) {
                encoder.OooO0o0(o0OOO0o.longValue());
                return;
            }
            C8209OooOO0 OooOooo = C8258OooOO0.OooOooo(oooO0o0.HISPj7KHQ7());
            if (OooOooo != null) {
                encoder.OooO0OO(o0OOO0o.HISPj7KHQ7.getDescriptor()).OooO0o0(OooOooo.HISPj7KHQ7());
                return;
            }
            Double OoooooO = C8335OooOOOo.OoooooO(oooO0o0.HISPj7KHQ7());
            if (OoooooO != null) {
                encoder.R7N8DF4OVS(OoooooO.doubleValue());
                return;
            }
            String HISPj7KHQ72 = oooO0o0.HISPj7KHQ7();
            C8255OooO0o0.OooOOO0(HISPj7KHQ72, "<this>");
            Boolean bool = HISPj7KHQ72.equals("true") ? Boolean.TRUE : HISPj7KHQ72.equals(PdfBoolean.FALSE) ? Boolean.FALSE : null;
            if (bool != null) {
                encoder.OooOO0O(bool.booleanValue());
            } else {
                encoder.OooOo0o(oooO0o0.HISPj7KHQ7());
            }
        }
    }
}
