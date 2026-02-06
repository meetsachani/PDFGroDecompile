package oOOO0O0O.oO00o;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO00o.DxDJysLV5r  reason: case insensitive filesystem */
public final class C7400DxDJysLV5r {
    @NotNull
    public static final C7401HISPj7KHQ7 Companion = new C7401HISPj7KHQ7((C8263OyIbF7L6XB) null);
    public static final int DEFAULT_SERVER_CODE = -1;
    @NotNull
    private final Throwable cause;
    @C7412eyd3OXAZgV
    private final int reason;
    private final int serverCode;

    public C7400DxDJysLV5r(int i, @NotNull Throwable th, int i2) {
        C8255OooO0o0.OooOOO0(th, "cause");
        this.serverCode = i;
        this.cause = th;
        this.reason = i2;
    }

    @NotNull
    public final Throwable getCause() {
        return this.cause;
    }

    public final int getReason() {
        return this.reason;
    }

    public final int getServerCode() {
        return this.serverCode;
    }
}
