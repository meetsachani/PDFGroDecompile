package oOOO0O0O.oO0OoooO;

import com.vungle.ads.internal.network.VungleApiClient;
import okhttp3.Interceptor;
import okhttp3.Response;

/* renamed from: oOOO0O0O.oO0OoooO.OooOO0o  reason: case insensitive filesystem */
public final /* synthetic */ class C8046OooOO0o implements Interceptor {
    public final /* synthetic */ VungleApiClient HISPj7KHQ7;

    public /* synthetic */ C8046OooOO0o(VungleApiClient vungleApiClient) {
        this.HISPj7KHQ7 = vungleApiClient;
    }

    public final Response intercept(Interceptor.Chain chain) {
        return VungleApiClient.m4368responseInterceptor$lambda0(this.HISPj7KHQ7, chain);
    }
}
