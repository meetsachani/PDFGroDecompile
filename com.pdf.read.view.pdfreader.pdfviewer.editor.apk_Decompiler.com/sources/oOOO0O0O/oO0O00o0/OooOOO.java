package oOOO0O0O.oO0O00o0;

import io.ktor.client.request.Wja3o2vx62;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OooOOO {
    @Nullable
    private final Throwable cause;
    @NotNull
    private final Wja3o2vx62 request;
    @Nullable
    private final C9972eyd3OXAZgV response;
    private final int retryCount;

    public OooOOO(int i, Wja3o2vx62 wja3o2vx62, Throwable th, C9972eyd3OXAZgV eyd3oxazgv) {
        this.request = wja3o2vx62;
        this.response = eyd3oxazgv;
        this.cause = th;
        this.retryCount = i;
    }

    public final Wja3o2vx62 HISPj7KHQ7() {
        return this.request;
    }

    public final int Wja3o2vx62() {
        return this.retryCount;
    }
}
