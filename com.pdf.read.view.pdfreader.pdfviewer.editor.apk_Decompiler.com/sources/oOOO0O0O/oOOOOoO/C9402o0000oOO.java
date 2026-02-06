package oOOO0O0O.oOOOOoo;

import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* renamed from: oOOO0O0O.oOOOOoo.o0000oOO  reason: case insensitive filesystem */
public final class C9402o0000oOO implements Interceptor {
    private final String oauthId;

    public C9402o0000oOO(String str) {
        this.oauthId = str;
    }

    public final Response intercept(Interceptor.Chain chain) {
        Request.Builder newBuilder = chain.request().newBuilder();
        if (C7545DxDJysLV5r.HISPj7KHQ7(this.oauthId)) {
            newBuilder.addHeader("Client-Identifier", this.oauthId);
        }
        return chain.proceed(newBuilder.build());
    }
}
