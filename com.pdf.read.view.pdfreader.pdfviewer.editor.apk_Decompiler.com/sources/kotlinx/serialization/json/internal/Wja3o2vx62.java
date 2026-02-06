package kotlinx.serialization.json.internal;

import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO00.OooOo00;
import org.jetbrains.annotations.NotNull;

public final class Wja3o2vx62 {
    private boolean isUnmarkedNull;
    @NotNull
    private final OooOo00 origin;

    public Wja3o2vx62(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        this.origin = new OooOo00(serialDescriptor, new JsonElementMarker$origin$1(this));
    }

    public static final boolean HISPj7KHQ7(Wja3o2vx62 wja3o2vx62, SerialDescriptor serialDescriptor, int i) {
        wja3o2vx62.getClass();
        boolean z = !serialDescriptor.OyIbF7L6XB(i) && serialDescriptor.cWbN6pumKk(i).Wja3o2vx62();
        wja3o2vx62.isUnmarkedNull = z;
        return z;
    }

    public final int DxDJysLV5r() {
        return this.origin.Wja3o2vx62();
    }

    public final boolean Wja3o2vx62() {
        return this.isUnmarkedNull;
    }

    public final void eyd3OXAZgV(int i) {
        this.origin.HISPj7KHQ7(i);
    }
}
