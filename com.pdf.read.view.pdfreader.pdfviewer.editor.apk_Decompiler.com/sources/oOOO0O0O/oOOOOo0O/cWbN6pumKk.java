package oOOO0O0O.oOOOOo0o;

import java.util.concurrent.CompletableFuture;
import retrofit2.HttpException;

public final class cWbN6pumKk implements R7N8DF4OVS {
    private final CompletableFuture<Object> future;

    public cWbN6pumKk(OyIbF7L6XB oyIbF7L6XB) {
        this.future = oyIbF7L6XB;
    }

    public final void OooO0o0(C9300eyd3OXAZgV eyd3oxazgv, C9290Oooo0oO oooo0oO) {
        if (oooo0oO.eyd3OXAZgV()) {
            this.future.complete(oooo0oO.HISPj7KHQ7());
        } else {
            this.future.completeExceptionally(new HttpException(oooo0oO));
        }
    }

    public final void OooO0oO(C9300eyd3OXAZgV eyd3oxazgv, Throwable th) {
        this.future.completeExceptionally(th);
    }
}
