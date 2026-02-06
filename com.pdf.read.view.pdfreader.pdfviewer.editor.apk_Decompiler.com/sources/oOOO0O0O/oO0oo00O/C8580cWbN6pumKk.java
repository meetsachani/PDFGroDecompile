package oOOO0O0O.oO0oo00O;

import java.util.Arrays;
import java.util.Collection;
import java.util.ServiceConfigurationError;
import kotlinx.coroutines.android.AndroidExceptionPreHandler;
import oOOO0O0O.oO0oOOoo.C8313OooO0Oo;
import oOOO0O0O.oO0oOoO0.C8361OooOOo;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oo00O.cWbN6pumKk  reason: case insensitive filesystem */
public abstract class C8580cWbN6pumKk {
    @NotNull
    private static final Collection<C8361OooOOo> platformExceptionHandlers = C8313OooO0Oo.OooO0O0(C8313OooO0Oo.Wja3o2vx62(Arrays.asList(new C8361OooOOo[]{new AndroidExceptionPreHandler()}).iterator()));

    static {
        try {
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    public static final Collection HISPj7KHQ7() {
        return platformExceptionHandlers;
    }
}
