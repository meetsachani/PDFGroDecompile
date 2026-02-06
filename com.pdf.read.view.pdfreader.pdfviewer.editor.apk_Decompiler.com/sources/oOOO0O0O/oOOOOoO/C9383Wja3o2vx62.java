package oOOO0O0O.oOOOOoo;

import android.content.Context;
import java.util.Locale;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;
import oOOO0O0O.oO00ooOO.C7548eyd3OXAZgV;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* renamed from: oOOO0O0O.oOOOOoo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C9383Wja3o2vx62 implements Interceptor {
    private Context context;

    public C9383Wja3o2vx62(Context context2) {
        this.context = context2;
    }

    public final Response intercept(Interceptor.Chain chain) {
        Request request = chain.request();
        Locale HISPj7KHQ7 = C9349OooOooo.HISPj7KHQ7(this.context);
        return (!C7545DxDJysLV5r.eyd3OXAZgV(request.header("Accept-Language")) || HISPj7KHQ7 == null) ? chain.proceed(request) : chain.proceed(request.newBuilder().addHeader("Accept-Language", C7548eyd3OXAZgV.Wja3o2vx62(HISPj7KHQ7)).build());
    }
}
