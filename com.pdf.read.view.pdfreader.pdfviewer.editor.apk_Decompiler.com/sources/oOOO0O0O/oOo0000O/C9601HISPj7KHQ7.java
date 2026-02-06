package oOOO0O0O.oOo0000O;

import java.io.IOException;
import oOOO0O0O.o0Oooo.C5440R7N8DF4OVS;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7566OooOOOO;
import oOOO0O0O.oO00ooOo.o0OO00O;
import oOOO0O0O.oO00oooo.C7661HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOo0000O.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9601HISPj7KHQ7 implements o00O0O {
    public final /* synthetic */ eyd3OXAZgV HISPj7KHQ7;
    private boolean closed;
    private o0OO00O headers;
    private byte[] payload;
    private final o00O0OOO statsTraceCtx;

    public C9601HISPj7KHQ7(eyd3OXAZgV eyd3oxazgv, o0OO00O o0oo00o, o00O0OOO o00o0ooo) {
        this.HISPj7KHQ7 = eyd3oxazgv;
        C5505OooOOO0.OoooO0O(o0oo00o, "headers");
        this.headers = o0oo00o;
        this.statsTraceCtx = o00o0ooo;
    }

    public final o00O0O BsUTWEAMAI(C7566OooOOOO oooOOOO) {
        return this;
    }

    public final void R7N8DF4OVS(int i) {
    }

    public final void cWbN6pumKk(C7661HISPj7KHQ7 hISPj7KHQ7) {
        C5505OooOOO0.OoooOoO(this.payload == null, "writePayload should not be called multiple times");
        try {
            this.payload = C5440R7N8DF4OVS.Wja3o2vx62(hISPj7KHQ7);
            this.statsTraceCtx.SJowARcXwM(0);
            o00O0OOO o00o0ooo = this.statsTraceCtx;
            byte[] bArr = this.payload;
            o00o0ooo.OyIbF7L6XB(0, (long) bArr.length, (long) bArr.length);
            this.statsTraceCtx.OooO00o((long) this.payload.length);
            this.statsTraceCtx.OooO0O0((long) this.payload.length);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public final void close() {
        boolean z = true;
        this.closed = true;
        if (this.payload == null) {
            z = false;
        }
        C5505OooOOO0.OoooOoO(z, "Lack of request message. GET request is only supported for unary requests");
        this.HISPj7KHQ7.OooO0oO().HISPj7KHQ7(this.headers, this.payload);
        this.payload = null;
        this.headers = null;
    }

    public final void flush() {
    }

    public final boolean isClosed() {
        return this.closed;
    }
}
