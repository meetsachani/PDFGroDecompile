package oOOO0O0O.oO0O00o0;

import io.ktor.client.request.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OooOOOO {
    @Nullable
    private final Throwable cause;
    @NotNull
    private final Wja3o2vx62 request;
    @Nullable
    private final C9972eyd3OXAZgV response;
    private final int retryCount;

    public OooOOOO(int i, Wja3o2vx62 wja3o2vx62, Throwable th, C9972eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "request");
        this.request = wja3o2vx62;
        this.retryCount = i;
        this.response = eyd3oxazgv;
        this.cause = th;
    }

    public final int DxDJysLV5r() {
        return this.retryCount;
    }

    public final Throwable HISPj7KHQ7() {
        return this.cause;
    }

    public final Wja3o2vx62 Wja3o2vx62() {
        return this.request;
    }

    public final C9972eyd3OXAZgV eyd3OXAZgV() {
        return this.response;
    }
}
