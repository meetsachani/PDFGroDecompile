package oOOO0O0O.oOOOOoo;

import java.util.Collections;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import okhttp3.ConnectionSpec;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;
import okhttp3.TlsVersion;
import okhttp3.logging.HttpLoggingInterceptor;

public final class o0000O implements C2954HISPj7KHQ7 {
    private final C2954HISPj7KHQ7 executorServiceProvider;
    private final C2954HISPj7KHQ7 loggingInterceptorProvider;
    private final C9400o0000oO module;
    private final C2954HISPj7KHQ7 oauthIdHeaderInterceptorProvider;
    private final C2954HISPj7KHQ7 userAgentAndClientHeadersInterceptorProvider;

    public o0000O(C9400o0000oO o0000oo, C2954HISPj7KHQ7 hISPj7KHQ7, C2954HISPj7KHQ7 hISPj7KHQ72, C2954HISPj7KHQ7 hISPj7KHQ73, C2954HISPj7KHQ7 hISPj7KHQ74) {
        this.module = o0000oo;
        this.loggingInterceptorProvider = hISPj7KHQ7;
        this.oauthIdHeaderInterceptorProvider = hISPj7KHQ72;
        this.userAgentAndClientHeadersInterceptorProvider = hISPj7KHQ73;
        this.executorServiceProvider = hISPj7KHQ74;
    }

    public final Object get() {
        C9400o0000oO o0000oo = this.module;
        Object obj = this.oauthIdHeaderInterceptorProvider.get();
        Object obj2 = this.userAgentAndClientHeadersInterceptorProvider.get();
        o0000oo.getClass();
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        int i = C9376Oooooo.HISPj7KHQ7;
        C7543eyd3OXAZgV.Wja3o2vx62("Tls12SocketFactory", "Skipping TLS 1.2 patch", new Object[0]);
        builder.connectionSpecs(Collections.singletonList(new ConnectionSpec.Builder(ConnectionSpec.MODERN_TLS).tlsVersions(TlsVersion.TLS_1_2, TlsVersion.TLS_1_3).build()));
        OkHttpClient.Builder addInterceptor = builder.addInterceptor((C9402o0000oOO) obj).addInterceptor((HttpLoggingInterceptor) this.loggingInterceptorProvider.get()).addInterceptor((C9379Ooooooo) obj2);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient build = addInterceptor.connectTimeout(30, timeUnit).readTimeout(30, timeUnit).writeTimeout(30, timeUnit).dispatcher(new Dispatcher((ExecutorService) this.executorServiceProvider.get())).build();
        HISPj7KHQ7.OooO0Oo(build);
        return build;
    }
}
