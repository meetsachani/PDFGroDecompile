package oOOO0O0O.oOOOOoo;

import com.google.gson.Gson;
import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;
import oOOO0O0O.oOOOOo.C9258HISPj7KHQ7;
import oOOO0O0O.oOOOOo0o.C9283Oooo;
import okhttp3.OkHttpClient;

/* renamed from: oOOO0O0O.oOOOOoo.o0000OoO  reason: case insensitive filesystem */
public final class C9394o0000OoO implements C2954HISPj7KHQ7 {
    private final C2954HISPj7KHQ7 configurationProvider;
    private final C2954HISPj7KHQ7 gsonProvider;
    private final C2954HISPj7KHQ7 okHttpClientProvider;

    public C9394o0000OoO(C2954HISPj7KHQ7 hISPj7KHQ7, C2954HISPj7KHQ7 hISPj7KHQ72, C2954HISPj7KHQ7 hISPj7KHQ73) {
        this.configurationProvider = hISPj7KHQ7;
        this.gsonProvider = hISPj7KHQ72;
        this.okHttpClientProvider = hISPj7KHQ73;
    }

    public final Object get() {
        Gson gson = (Gson) this.gsonProvider.get();
        OkHttpClient okHttpClient = (OkHttpClient) this.okHttpClientProvider.get();
        C9283Oooo oooo = new C9283Oooo();
        oooo.Wja3o2vx62(((C9321OooO0O0) this.configurationProvider.get()).eyd3OXAZgV());
        if (gson != null) {
            oooo.HISPj7KHQ7(new C9258HISPj7KHQ7(gson));
            oooo.DxDJysLV5r(okHttpClient);
            return oooo.eyd3OXAZgV();
        }
        throw new NullPointerException("gson == null");
    }
}
