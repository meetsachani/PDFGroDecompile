package oOOO0O0O.oOOOOooO;

import okhttp3.OkHttpClient;

/* renamed from: oOOO0O0O.oOOOOooO.OooO0oO  reason: case insensitive filesystem */
public final class C9472OooO0oO {
    private C9470OooO0o interceptor;

    public C9472OooO0oO(C9470OooO0o oooO0o) {
        this.interceptor = oooO0o;
    }

    public final void HISPj7KHQ7(OkHttpClient.Builder builder) {
        builder.addNetworkInterceptor(this.interceptor);
    }
}
