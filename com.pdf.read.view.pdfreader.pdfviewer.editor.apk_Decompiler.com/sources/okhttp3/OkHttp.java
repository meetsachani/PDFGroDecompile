package okhttp3;

import org.jetbrains.annotations.NotNull;

public final class OkHttp {
    @NotNull
    public static final OkHttp INSTANCE = new OkHttp();
    @NotNull
    public static final String VERSION = "4.11.0";

    private OkHttp() {
    }
}
