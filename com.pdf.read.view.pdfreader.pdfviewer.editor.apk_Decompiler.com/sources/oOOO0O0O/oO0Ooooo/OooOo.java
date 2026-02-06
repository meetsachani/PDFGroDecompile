package oOOO0O0O.oO0OoooO;

import android.os.Build;
import oOOO0O0O.oO0OOOo0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OooOo {
    @NotNull
    public static final OooOo INSTANCE;
    @Nullable
    private static String appId;
    @Nullable
    private static String appVersion;
    @NotNull
    private static String headerUa;

    static {
        OooOo oooOo = new OooOo();
        INSTANCE = oooOo;
        headerUa = oooOo.defaultHeader();
    }

    private OooOo() {
    }

    private final String defaultHeader() {
        return ("Amazon".equals(Build.MANUFACTURER) ? "VungleAmazon/" : "VungleDroid/").concat(OooOO0O.VERSION_NAME);
    }

    @Nullable
    public final String getAppId() {
        return appId;
    }

    @Nullable
    public final String getAppVersion() {
        return appVersion;
    }

    @NotNull
    public final String getHeaderUa() {
        return headerUa;
    }

    public final void reset() {
        headerUa = defaultHeader();
    }

    public final void setAppId(@Nullable String str) {
        appId = str;
    }

    public final void setAppVersion(@Nullable String str) {
        appVersion = str;
    }

    public final void setHeaderUa(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        headerUa = str;
    }
}
