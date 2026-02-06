package oOOO0O0O.oO0ooO0O;

import java.util.List;
import kotlin.collections.HISPj7KHQ7;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.DxDJysLV5r;
import kotlinx.serialization.json.Wja3o2vx62;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO0.C8636OyIbF7L6XB;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO0O.OooOOo0  reason: case insensitive filesystem */
public final class C8734OooOOo0 extends C8730OooOOO0 {
    @NotNull
    private final List<String> keys;
    private int position = -1;
    private final int size;
    @NotNull
    private final DxDJysLV5r value;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C8734OooOOo0(C8639Wja3o2vx62 wja3o2vx62, DxDJysLV5r dxDJysLV5r) {
        super(wja3o2vx62, dxDJysLV5r, (String) null, (SerialDescriptor) null);
        C8255OooO0o0.OooOOO0(wja3o2vx62, "json");
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "value");
        this.value = dxDJysLV5r;
        List<String> o0000oo0 = OooOO0.o0000oo0(dxDJysLV5r.keySet());
        this.keys = o0000oo0;
        this.size = o0000oo0.size() * 2;
    }

    public final int OooO0Oo(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        int i = this.position;
        if (i >= this.size - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.position = i2;
        return i2;
    }

    public final Wja3o2vx62 Oooo0O0(String str) {
        C8255OooO0o0.OooOOO0(str, "tag");
        return this.position % 2 == 0 ? C8636OyIbF7L6XB.Wja3o2vx62(str) : (Wja3o2vx62) HISPj7KHQ7.R7N8DF4OVS(str, this.value);
    }

    public final String Oooo0o0(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return this.keys.get(i / 2);
    }

    public final Wja3o2vx62 Oooo0oo() {
        return this.value;
    }

    public final DxDJysLV5r OoooO00() {
        return this.value;
    }

    public final void eyd3OXAZgV(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
    }
}
