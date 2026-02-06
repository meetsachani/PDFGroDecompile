package oOOO0O0O.o0OOOoo0;

import java.util.ArrayList;
import oOOO0O0O.o0OOOoOo.OooOO0;

/* renamed from: oOOO0O0O.o0OOOoo0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4111HISPj7KHQ7 {
    private Iterable<OooOO0> events;
    private byte[] extras;

    public final C4112Wja3o2vx62 HISPj7KHQ7() {
        String str = this.events == null ? " events" : "";
        if (str.isEmpty()) {
            return new C4112Wja3o2vx62(this.events, this.extras);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public final void Wja3o2vx62(ArrayList arrayList) {
        this.events = arrayList;
    }

    public final void eyd3OXAZgV(byte[] bArr) {
        this.extras = bArr;
    }
}
