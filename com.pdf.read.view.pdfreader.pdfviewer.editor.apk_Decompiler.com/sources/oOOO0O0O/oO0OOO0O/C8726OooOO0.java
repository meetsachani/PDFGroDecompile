package oOOO0O0O.oO0ooO0O;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO0O.OooOO0  reason: case insensitive filesystem */
public final class C8726OooOO0 extends C8748eyd3OXAZgV {
    @NotNull
    private final Wja3o2vx62 value;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C8726OooOO0(C8639Wja3o2vx62 wja3o2vx62, Wja3o2vx62 wja3o2vx622) {
        super(wja3o2vx62, wja3o2vx622);
        C8255OooO0o0.OooOOO0(wja3o2vx62, "json");
        C8255OooO0o0.OooOOO0(wja3o2vx622, "value");
        this.value = wja3o2vx622;
        Oooo0("primitive");
    }

    public final int OooO0Oo(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return 0;
    }

    public final Wja3o2vx62 Oooo0O0(String str) {
        C8255OooO0o0.OooOOO0(str, "tag");
        if (str == "primitive") {
            return this.value;
        }
        throw new IllegalArgumentException("This input can only handle primitives with 'primitive' tag".toString());
    }

    public final Wja3o2vx62 Oooo0oo() {
        return this.value;
    }
}
