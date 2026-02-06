package oOOO0O0O.oOOOOoo;

import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;
import okhttp3.Cache;
import okhttp3.OkHttpClient;

/* renamed from: oOOO0O0O.oOOOOoo.o0000Oo0  reason: case insensitive filesystem */
public final class C9393o0000Oo0 implements C2954HISPj7KHQ7 {
    private final C2954HISPj7KHQ7 acceptHeaderInterceptorProvider;
    private final C2954HISPj7KHQ7 accessInterceptorProvider;
    private final C2954HISPj7KHQ7 authHeaderInterceptorProvider;
    private final C2954HISPj7KHQ7 cacheProvider;
    private final C2954HISPj7KHQ7 okHttpClientProvider;
    private final C2954HISPj7KHQ7 settingsInterceptorProvider;
    private final C2954HISPj7KHQ7 unauthorizedInterceptorProvider;

    public C9393o0000Oo0(C2954HISPj7KHQ7 hISPj7KHQ7, C2954HISPj7KHQ7 hISPj7KHQ72, C2954HISPj7KHQ7 hISPj7KHQ73, C2954HISPj7KHQ7 hISPj7KHQ74, C2954HISPj7KHQ7 hISPj7KHQ75, C2954HISPj7KHQ7 hISPj7KHQ76, C2954HISPj7KHQ7 hISPj7KHQ77) {
        this.okHttpClientProvider = hISPj7KHQ7;
        this.accessInterceptorProvider = hISPj7KHQ72;
        this.unauthorizedInterceptorProvider = hISPj7KHQ73;
        this.authHeaderInterceptorProvider = hISPj7KHQ74;
        this.settingsInterceptorProvider = hISPj7KHQ75;
        this.acceptHeaderInterceptorProvider = hISPj7KHQ76;
        this.cacheProvider = hISPj7KHQ77;
    }

    public final Object get() {
        Object obj = this.accessInterceptorProvider.get();
        Object obj2 = this.unauthorizedInterceptorProvider.get();
        Object obj3 = this.authHeaderInterceptorProvider.get();
        Object obj4 = this.settingsInterceptorProvider.get();
        Object obj5 = this.acceptHeaderInterceptorProvider.get();
        OkHttpClient build = ((OkHttpClient) this.okHttpClientProvider.get()).newBuilder().addInterceptor((C9413o000OOoO) obj4).addInterceptor((C9446o00O0O) obj).addInterceptor((o000000) obj3).addInterceptor((C9445o000ooO0) obj2).addInterceptor((C9318HISPj7KHQ7) obj5).cache((Cache) this.cacheProvider.get()).build();
        HISPj7KHQ7.OooO0Oo(build);
        return build;
    }
}
