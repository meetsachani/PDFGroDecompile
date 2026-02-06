package oOOO0O0O.oOOOOoo;

import com.ironsource.dc;
import okhttp3.Interceptor;
import okhttp3.Response;

/* renamed from: oOOO0O0O.oOOOOoo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9318HISPj7KHQ7 implements Interceptor {
    public final Response intercept(Interceptor.Chain chain) {
        return chain.proceed(chain.request().newBuilder().addHeader("Accept", dc.L).build());
    }
}
