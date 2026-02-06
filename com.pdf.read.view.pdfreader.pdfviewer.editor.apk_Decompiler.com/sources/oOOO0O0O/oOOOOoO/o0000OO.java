package oOOO0O0O.oOOOOoo;

import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;
import okhttp3.OkHttpClient;

public final class o0000OO implements C2954HISPj7KHQ7 {
    private final C2954HISPj7KHQ7 acceptHeaderInterceptorProvider;
    private final C2954HISPj7KHQ7 acceptLanguageHeaderInterceptorProvider;
    private final C2954HISPj7KHQ7 okHttpClientProvider;

    public o0000OO(C2954HISPj7KHQ7 hISPj7KHQ7, C2954HISPj7KHQ7 hISPj7KHQ72, C2954HISPj7KHQ7 hISPj7KHQ73) {
        this.okHttpClientProvider = hISPj7KHQ7;
        this.acceptLanguageHeaderInterceptorProvider = hISPj7KHQ72;
        this.acceptHeaderInterceptorProvider = hISPj7KHQ73;
    }

    public final Object get() {
        Object obj = this.acceptLanguageHeaderInterceptorProvider.get();
        OkHttpClient build = ((OkHttpClient) this.okHttpClientProvider.get()).newBuilder().addInterceptor((C9383Wja3o2vx62) obj).addInterceptor((C9318HISPj7KHQ7) this.acceptHeaderInterceptorProvider.get()).build();
        HISPj7KHQ7.OooO0Oo(build);
        return build;
    }
}
