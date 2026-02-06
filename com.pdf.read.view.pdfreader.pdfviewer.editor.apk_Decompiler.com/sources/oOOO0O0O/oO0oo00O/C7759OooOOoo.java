package oOOO0O0O.oO0OO00O;

import android.webkit.URLUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OO00O.OooOOoo  reason: case insensitive filesystem */
public final class C7759OooOOoo {
    @NotNull
    public static final C7759OooOOoo INSTANCE = new C7759OooOOoo();

    private C7759OooOOoo() {
    }

    public final boolean isOSVersionInvalid() {
        return false;
    }

    public final boolean isUrlValid(@Nullable String str) {
        return (str == null || str.length() == 0 || (!URLUtil.isHttpsUrl(str) && !URLUtil.isHttpUrl(str))) ? false : true;
    }
}
