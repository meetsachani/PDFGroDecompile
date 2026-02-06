package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class mk {
    @NotNull
    public static final mk a = new mk();

    private mk() {
    }

    public static final <T> T a(@Nullable T t, T t2) {
        return t == null ? t2 : t;
    }

    public static final boolean a(@Nullable Object obj) {
        return a(obj, (String) null, false, 6, (Object) null);
    }

    public static final boolean a(@Nullable Object obj, @NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "errorMessage");
        return a(obj, str, false, 4, (Object) null);
    }

    public static final boolean a(@Nullable Object obj, @NotNull String str, boolean z) {
        C8255OooO0o0.OooOOO0(str, "errorMessage");
        if (obj != null) {
            return true;
        }
        if (z) {
            throw new NullPointerException(str);
        } else if (!z) {
            IronLog.API.error(str);
            return false;
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    public static /* synthetic */ boolean a(Object obj, String str, boolean z, int i, Object obj2) {
        if ((i & 2) != 0) {
            str = "reference is null";
        }
        if ((i & 4) != 0) {
            z = false;
        }
        return a(obj, str, z);
    }
}
