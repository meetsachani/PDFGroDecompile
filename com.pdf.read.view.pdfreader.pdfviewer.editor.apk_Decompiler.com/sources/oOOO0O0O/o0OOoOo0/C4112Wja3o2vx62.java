package oOOO0O0O.o0OOOoo0;

import java.util.Arrays;
import oOOO0O0O.o0OOOoOo.OooOO0;

/* renamed from: oOOO0O0O.o0OOOoo0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4112Wja3o2vx62 {
    private final Iterable<OooOO0> events;
    private final byte[] extras;

    public C4112Wja3o2vx62(Iterable iterable, byte[] bArr) {
        this.events = iterable;
        this.extras = bArr;
    }

    public final Iterable HISPj7KHQ7() {
        return this.events;
    }

    public final byte[] Wja3o2vx62() {
        return this.extras;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4112Wja3o2vx62)) {
            return false;
        }
        C4112Wja3o2vx62 wja3o2vx62 = (C4112Wja3o2vx62) obj;
        return this.events.equals(wja3o2vx62.events) && Arrays.equals(this.extras, wja3o2vx62.extras);
    }

    public final int hashCode() {
        return ((this.events.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.extras);
    }

    public final String toString() {
        return "BackendRequest{events=" + this.events + ", extras=" + Arrays.toString(this.extras) + "}";
    }
}
