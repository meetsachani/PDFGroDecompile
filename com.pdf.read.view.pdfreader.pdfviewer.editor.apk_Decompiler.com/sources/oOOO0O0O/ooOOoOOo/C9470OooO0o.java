package oOOO0O0O.oOOOOooO;

import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;
import okhttp3.Interceptor;
import okhttp3.Response;

/* renamed from: oOOO0O0O.oOOOOooO.OooO0o  reason: case insensitive filesystem */
public final class C9470OooO0o implements Interceptor {
    public final Response intercept(Interceptor.Chain chain) {
        Response proceed = chain.proceed(chain.request());
        return C7545DxDJysLV5r.HISPj7KHQ7(proceed.headers().get("X-ZD-Cache-Control")) ? proceed.newBuilder().header("Cache-Control", proceed.header("X-ZD-Cache-Control")).build() : proceed;
    }
}
