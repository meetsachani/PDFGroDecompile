package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public interface uw {
    void a() throws rs;

    void a(boolean z, @NotNull Function0<? extends IronSourceError> function0) {
        C8255OooO0o0.OooOOO0(function0, "lazyError");
        if (!z) {
            throw new rs((IronSourceError) function0.invoke());
        }
    }
}
