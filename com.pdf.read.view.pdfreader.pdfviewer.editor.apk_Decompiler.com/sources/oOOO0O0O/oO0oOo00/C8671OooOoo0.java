package oOOO0O0O.oO0ooO00;

import java.util.Arrays;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO0ooO00.OooOoo0  reason: case insensitive filesystem */
public final class C8671OooOoo0 extends PluginGeneratedSerialDescriptor {
    private final boolean isInline = true;

    public C8671OooOoo0(String str, C8670OooOoo oooOoo) {
        super(str, oooOoo, 1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8671OooOoo0) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
            if (C8255OooO0o0.OooO0o(SJowARcXwM(), serialDescriptor.SJowARcXwM())) {
                C8671OooOoo0 oooOoo0 = (C8671OooOoo0) obj;
                if (oooOoo0.isInline && Arrays.equals(OooO0OO(), oooOoo0.OooO0OO()) && DxDJysLV5r() == serialDescriptor.DxDJysLV5r()) {
                    int DxDJysLV5r = DxDJysLV5r();
                    int i = 0;
                    while (i < DxDJysLV5r) {
                        if (C8255OooO0o0.OooO0o(cWbN6pumKk(i).SJowARcXwM(), serialDescriptor.cWbN6pumKk(i).SJowARcXwM()) && C8255OooO0o0.OooO0o(cWbN6pumKk(i).getKind(), serialDescriptor.cWbN6pumKk(i).getKind())) {
                            i++;
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return super.hashCode() * 31;
    }

    public final boolean isInline() {
        return this.isInline;
    }
}
