package oOOO0O0O.oOOOOoo;

import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;
import oOOO0O0O.oOOOOo0o.C9294OoooO00;
import okhttp3.OkHttpClient;

/* renamed from: oOOO0O0O.oOOOOoo.o0000Oo  reason: case insensitive filesystem */
public final class C9392o0000Oo implements C2954HISPj7KHQ7 {
    private final C2954HISPj7KHQ7 coreOkHttpClientProvider;
    private final C2954HISPj7KHQ7 mediaOkHttpClientProvider;
    private final C2954HISPj7KHQ7 retrofitProvider;
    private final C2954HISPj7KHQ7 standardOkHttpClientProvider;

    public C9392o0000Oo(C2954HISPj7KHQ7 hISPj7KHQ7, C2954HISPj7KHQ7 hISPj7KHQ72, C2954HISPj7KHQ7 hISPj7KHQ73, C2954HISPj7KHQ7 hISPj7KHQ74) {
        this.retrofitProvider = hISPj7KHQ7;
        this.mediaOkHttpClientProvider = hISPj7KHQ72;
        this.standardOkHttpClientProvider = hISPj7KHQ73;
        this.coreOkHttpClientProvider = hISPj7KHQ74;
    }

    public final Object get() {
        return new o000OOO((C9294OoooO00) this.retrofitProvider.get(), (OkHttpClient) this.mediaOkHttpClientProvider.get(), (OkHttpClient) this.standardOkHttpClientProvider.get(), (OkHttpClient) this.coreOkHttpClientProvider.get());
    }
}
