package oOOO0O0O.oO00o;

import com.vungle.ads.internal.ConfigManager;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OO00O.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import okhttp3.Cache;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO00o.OooO0O0  reason: case insensitive filesystem */
public final class C7403OooO0O0 {
    @NotNull
    public static final C7403OooO0O0 INSTANCE = new C7403OooO0O0();
    @Nullable
    private static OkHttpClient client;

    private C7403OooO0O0() {
    }

    @NotNull
    public final OkHttpClient createOkHttpClient(@NotNull OooOO0O oooOO0O) {
        C8255OooO0o0.OooOOO0(oooOO0O, "pathProvider");
        OkHttpClient okHttpClient = client;
        if (okHttpClient != null) {
            return okHttpClient;
        }
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder followSslRedirects = builder.readTimeout(60, timeUnit).connectTimeout(60, timeUnit).cache((Cache) null).followRedirects(true).followSslRedirects(true);
        ConfigManager configManager = ConfigManager.INSTANCE;
        if (configManager.isCleverCacheEnabled()) {
            long cleverCacheDiskSize = configManager.getCleverCacheDiskSize();
            int cleverCacheDiskPercentage = configManager.getCleverCacheDiskPercentage();
            String absolutePath = oooOO0O.getCleverCacheDir().getAbsolutePath();
            C8255OooO0o0.OooOO0o(absolutePath, "pathProvider.getCleverCacheDir().absolutePath");
            long min = Long.min(cleverCacheDiskSize, (oooOO0O.getAvailableBytes(absolutePath) * ((long) cleverCacheDiskPercentage)) / ((long) 100));
            if (min > 0) {
                followSslRedirects.cache(new Cache(oooOO0O.getCleverCacheDir(), min));
            } else {
                OooO.Companion.w("OkHttpClientWrapper", "cache disk capacity size <=0, no clever cache active.");
            }
        }
        OkHttpClient build = followSslRedirects.build();
        client = build;
        return build;
    }
}
