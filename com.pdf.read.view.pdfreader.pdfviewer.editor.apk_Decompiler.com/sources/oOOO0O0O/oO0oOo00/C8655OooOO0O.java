package oOOO0O0O.oO0ooO00;

import java.util.Iterator;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo.C8534HISPj7KHQ7;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.OooOO0O  reason: case insensitive filesystem */
public abstract class C8655OooOO0O extends C8644HISPj7KHQ7 {
    @NotNull
    private final KSerializer elementSerializer;

    public C8655OooOO0O(KSerializer kSerializer) {
        this.elementSerializer = kSerializer;
    }

    public abstract void OyIbF7L6XB(int i, Object obj, Object obj2);

    public void R7N8DF4OVS(C8534HISPj7KHQ7 hISPj7KHQ7, int i, Object obj, boolean z) {
        OyIbF7L6XB(i, obj, hISPj7KHQ7.OooOOO0(getDescriptor(), i, this.elementSerializer, (Object) null));
    }

    public void serialize(Encoder encoder, Object obj) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        int DxDJysLV5r = DxDJysLV5r(obj);
        SerialDescriptor descriptor = getDescriptor();
        C8535Wja3o2vx62 OooO00o = encoder.OooO00o(descriptor, DxDJysLV5r);
        Iterator eyd3OXAZgV = eyd3OXAZgV(obj);
        for (int i = 0; i < DxDJysLV5r; i++) {
            OooO00o.cWbN6pumKk(getDescriptor(), i, this.elementSerializer, eyd3OXAZgV.next());
        }
        OooO00o.eyd3OXAZgV(descriptor);
    }
}
