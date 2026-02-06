package oOOO0O0O.oO000;

import java.net.CookieManager;
import java.net.CookiePolicy;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0oooo.C7098Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oOOOO0O.C9244HISPj7KHQ7;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import org.jetbrains.annotations.NotNull;

public abstract class R7N8DF4OVS {
    @NotNull
    private static final C9244HISPj7KHQ7 networkModule;

    static {
        C7098Wja3o2vx62 wja3o2vx62 = new C7098Wja3o2vx62(13);
        C9244HISPj7KHQ7 hISPj7KHQ7 = new C9244HISPj7KHQ7(false);
        wja3o2vx62.invoke(hISPj7KHQ7);
        networkModule = hISPj7KHQ7;
    }

    /* JADX WARNING: type inference failed for: r4v0, types: [okhttp3.Interceptor, java.lang.Object] */
    public static final OkHttpClient HISPj7KHQ7(long j, TimeUnit timeUnit) {
        C8255OooO0o0.OooOOO0(timeUnit, "unit");
        new CookieManager().setCookiePolicy(CookiePolicy.ACCEPT_ALL);
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor((HttpLoggingInterceptor.Logger) null, 1, (C8263OyIbF7L6XB) null);
        httpLoggingInterceptor.level(HttpLoggingInterceptor.Level.NONE);
        return new OkHttpClient.Builder().connectTimeout(j, timeUnit).readTimeout(j, timeUnit).addInterceptor(httpLoggingInterceptor).addInterceptor(new Object()).cookieJar(new DxDJysLV5r()).build();
    }

    public static final C9244HISPj7KHQ7 eyd3OXAZgV() {
        return networkModule;
    }
}
