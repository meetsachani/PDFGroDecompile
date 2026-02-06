package com.facebook.login;

import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class NonceUtil {
    @NotNull
    public static final NonceUtil INSTANCE = new Object();

    public static final boolean isValidNonce(@Nullable String str) {
        boolean z = false;
        if (str == null || str.length() == 0) {
            return false;
        }
        if (OooOO0.o00000OO(str, ' ', 0, false, 6) >= 0) {
            z = true;
        }
        return !z;
    }
}
