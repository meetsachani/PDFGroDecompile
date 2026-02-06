package okhttp3.internal;

import javax.net.ssl.SSLSocket;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import okhttp3.Cache;
import okhttp3.ConnectionSpec;
import okhttp3.Cookie;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Internal {
    @NotNull
    public static final Headers.Builder addHeaderLenient(@NotNull Headers.Builder builder, @NotNull String str) {
        C8255OooO0o0.OooOOO0(builder, "builder");
        C8255OooO0o0.OooOOO0(str, "line");
        return builder.addLenient$okhttp(str);
    }

    public static final void applyConnectionSpec(@NotNull ConnectionSpec connectionSpec, @NotNull SSLSocket sSLSocket, boolean z) {
        C8255OooO0o0.OooOOO0(connectionSpec, "connectionSpec");
        C8255OooO0o0.OooOOO0(sSLSocket, "sslSocket");
        connectionSpec.apply$okhttp(sSLSocket, z);
    }

    @Nullable
    public static final Response cacheGet(@NotNull Cache cache, @NotNull Request request) {
        C8255OooO0o0.OooOOO0(cache, "cache");
        C8255OooO0o0.OooOOO0(request, "request");
        return cache.get$okhttp(request);
    }

    @NotNull
    public static final String cookieToString(@NotNull Cookie cookie, boolean z) {
        C8255OooO0o0.OooOOO0(cookie, "cookie");
        return cookie.toString$okhttp(z);
    }

    @Nullable
    public static final Cookie parseCookie(long j, @NotNull HttpUrl httpUrl, @NotNull String str) {
        C8255OooO0o0.OooOOO0(httpUrl, "url");
        C8255OooO0o0.OooOOO0(str, "setCookie");
        return Cookie.Companion.parse$okhttp(j, httpUrl, str);
    }

    @NotNull
    public static final Headers.Builder addHeaderLenient(@NotNull Headers.Builder builder, @NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(builder, "builder");
        C8255OooO0o0.OooOOO0(str, "name");
        C8255OooO0o0.OooOOO0(str2, "value");
        return builder.addLenient$okhttp(str, str2);
    }
}
