package oOOO0O0O.oO0ooO00;

import java.util.Iterator;
import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo.C8534HISPj7KHQ7;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0oo.C8610R7N8DF4OVS;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.OoooO00  reason: case insensitive filesystem */
public abstract class C8685OoooO00 extends C8644HISPj7KHQ7 {
    @NotNull
    private final KSerializer keySerializer;
    @NotNull
    private final KSerializer valueSerializer;

    public C8685OoooO00(KSerializer kSerializer, KSerializer kSerializer2) {
        this.keySerializer = kSerializer;
        this.valueSerializer = kSerializer2;
    }

    /* renamed from: OyIbF7L6XB */
    public final void R7N8DF4OVS(C8534HISPj7KHQ7 hISPj7KHQ7, int i, Map map, boolean z) {
        int i2;
        C8255OooO0o0.OooOOO0(map, "builder");
        Object OooOOO0 = hISPj7KHQ7.OooOOO0(getDescriptor(), i, this.keySerializer, (Object) null);
        if (z) {
            i2 = hISPj7KHQ7.OooO0Oo(getDescriptor());
            if (i2 != i + 1) {
                throw new IllegalArgumentException(C8900eyd3OXAZgV.eyd3OXAZgV(i, i2, "Value must follow key in a map, index for key: ", ", returned index for value: ").toString());
            }
        } else {
            i2 = i + 1;
        }
        map.put(OooOOO0, (!map.containsKey(OooOOO0) || (this.valueSerializer.getDescriptor().getKind() instanceof C8610R7N8DF4OVS)) ? hISPj7KHQ7.OooOOO0(getDescriptor(), i2, this.valueSerializer, (Object) null) : hISPj7KHQ7.OooOOO0(getDescriptor(), i2, this.valueSerializer, C8190OooOoO0.HISPj7KHQ7(OooOOO0, map)));
    }

    public final void serialize(Encoder encoder, Object obj) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        int DxDJysLV5r = DxDJysLV5r(obj);
        SerialDescriptor descriptor = getDescriptor();
        C8535Wja3o2vx62 OooO00o = encoder.OooO00o(descriptor, DxDJysLV5r);
        Iterator eyd3OXAZgV = eyd3OXAZgV(obj);
        int i = 0;
        while (eyd3OXAZgV.hasNext()) {
            Map.Entry entry = (Map.Entry) eyd3OXAZgV.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            OooO00o.cWbN6pumKk(getDescriptor(), i, this.keySerializer, key);
            i += 2;
            OooO00o.cWbN6pumKk(getDescriptor(), i2, this.valueSerializer, value);
        }
        OooO00o.eyd3OXAZgV(descriptor);
    }
}
