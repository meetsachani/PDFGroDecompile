package oOOO0O0O.ooOOoOo0;

import com.ironsource.qt;
import io.ktor.client.call.HISPj7KHQ7;
import oOOO0O0O.oO0O0O0.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.ooOOoOo0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9988HISPj7KHQ7 extends HISPj7KHQ7 {
    private final boolean allowDoubleReceive = true;
    @NotNull
    private final byte[] responseBody;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C9988HISPj7KHQ7(io.ktor.client.HISPj7KHQ7 hISPj7KHQ7, Wja3o2vx62 wja3o2vx62, C9972eyd3OXAZgV eyd3oxazgv, byte[] bArr) {
        super(hISPj7KHQ7);
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "client");
        C8255OooO0o0.OooOOO0(eyd3oxazgv, qt.n);
        C8255OooO0o0.OooOOO0(bArr, "responseBody");
        this.responseBody = bArr;
        this.o0000OO0 = new C9989Wja3o2vx62(this, wja3o2vx62);
        this.o0000OO = new C9990eyd3OXAZgV(this, bArr, eyd3oxazgv);
    }

    public final boolean Wja3o2vx62() {
        return this.allowDoubleReceive;
    }

    public final Object cWbN6pumKk() {
        return oOOO0O0O.o00O00O.HISPj7KHQ7.Wja3o2vx62(this.responseBody);
    }
}
