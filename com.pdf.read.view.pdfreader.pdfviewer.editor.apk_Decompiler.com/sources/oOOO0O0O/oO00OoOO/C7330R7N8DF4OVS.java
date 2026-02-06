package oOOO0O0O.oO00OOoo;

import java.util.concurrent.ExecutionException;

/* renamed from: oOOO0O0O.oO00OOoo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C7330R7N8DF4OVS extends C7333cWbN6pumKk {
    private final Throwable thrown;

    public C7330R7N8DF4OVS(Throwable th) {
        this.thrown = th;
    }

    public final Object get() {
        throw new ExecutionException(this.thrown);
    }
}
