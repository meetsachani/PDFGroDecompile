package oOOO0O0O.oO0ooO0O;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.HISPj7KHQ7;
import kotlinx.serialization.json.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO0O.OooOOOO  reason: case insensitive filesystem */
public final class C8731OooOOOO extends C8748eyd3OXAZgV {
    private int currentIndex = -1;
    private final int size;
    @NotNull
    private final HISPj7KHQ7 value;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C8731OooOOOO(C8639Wja3o2vx62 wja3o2vx62, HISPj7KHQ7 hISPj7KHQ7) {
        super(wja3o2vx62, hISPj7KHQ7);
        C8255OooO0o0.OooOOO0(wja3o2vx62, "json");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "value");
        this.value = hISPj7KHQ7;
        this.size = hISPj7KHQ7.size();
    }

    public final int OooO0Oo(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        int i = this.currentIndex;
        if (i >= this.size - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.currentIndex = i2;
        return i2;
    }

    public final Wja3o2vx62 Oooo0O0(String str) {
        C8255OooO0o0.OooOOO0(str, "tag");
        return this.value.get(Integer.parseInt(str));
    }

    public final String Oooo0o0(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return String.valueOf(i);
    }

    public final Wja3o2vx62 Oooo0oo() {
        return this.value;
    }
}
