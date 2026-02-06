package okhttp3.internal.http;

import com.ironsource.ko;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class HttpMethod {
    @NotNull
    public static final HttpMethod INSTANCE = new HttpMethod();

    private HttpMethod() {
    }

    public static final boolean permitsRequestBody(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "method");
        return !str.equals(ko.a) && !str.equals("HEAD");
    }

    public static final boolean requiresRequestBody(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "method");
        return str.equals(ko.f4878b) || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT");
    }

    public final boolean invalidatesCache(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "method");
        return str.equals(ko.f4878b) || str.equals("PATCH") || str.equals("PUT") || str.equals("DELETE") || str.equals("MOVE");
    }

    public final boolean redirectsToGet(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "method");
        return !str.equals("PROPFIND");
    }

    public final boolean redirectsWithBody(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "method");
        return str.equals("PROPFIND");
    }
}
