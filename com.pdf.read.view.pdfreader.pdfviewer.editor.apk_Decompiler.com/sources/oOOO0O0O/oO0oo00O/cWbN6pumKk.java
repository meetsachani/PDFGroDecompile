package oOOO0O0O.oO0OO00O;

import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class cWbN6pumKk {
    @NotNull
    public static final R7N8DF4OVS Companion = new R7N8DF4OVS((C8263OyIbF7L6XB) null);
    private static final long OPERATION_TIMEOUT = TimeUnit.SECONDS.toMillis(4);

    public final long getTimeout() {
        if (C7756OooOOOo.INSTANCE.isMainThread()) {
            return OPERATION_TIMEOUT;
        }
        return Long.MAX_VALUE;
    }
}
