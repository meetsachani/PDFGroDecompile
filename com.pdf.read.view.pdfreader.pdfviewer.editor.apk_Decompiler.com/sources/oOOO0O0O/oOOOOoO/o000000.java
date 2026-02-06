package oOOO0O0O.oOOOOoo;

import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

public final class o000000 implements Interceptor {
    private C9354Oooo00o identityManager;

    public o000000(C9354Oooo00o oooo00o) {
        this.identityManager = oooo00o;
    }

    public final Response intercept(Interceptor.Chain chain) {
        Request.Builder newBuilder = chain.request().newBuilder();
        String DxDJysLV5r = ((C9388o00000o0) this.identityManager).DxDJysLV5r();
        if (DxDJysLV5r != null) {
            newBuilder.addHeader("Authorization", DxDJysLV5r);
        }
        return chain.proceed(newBuilder.build());
    }
}
