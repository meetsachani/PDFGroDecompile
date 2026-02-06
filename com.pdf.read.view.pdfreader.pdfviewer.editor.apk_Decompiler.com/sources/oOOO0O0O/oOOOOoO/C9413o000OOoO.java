package oOOO0O0O.oOOOOoo;

import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import okhttp3.Interceptor;
import okhttp3.Protocol;
import okhttp3.Response;

/* renamed from: oOOO0O0O.oOOOOoo.o000OOoO  reason: case insensitive filesystem */
public final class C9413o000OOoO implements Interceptor {
    private final C9367OoooOOo provider;
    private C9374OooooOO settingsStorage;

    public C9413o000OOoO(C9367OoooOOo ooooOOo, C9374OooooOO oooooOO) {
        this.provider = ooooOOo;
        this.settingsStorage = oooooOO;
    }

    public final Response intercept(Interceptor.Chain chain) {
        if (!((C9417o000Oo0o) this.settingsStorage).HISPj7KHQ7(TimeUnit.HOURS)) {
            C7543eyd3OXAZgV.Wja3o2vx62("SettingsInterceptor", "Requesting SDK settings.", new Object[0]);
            if (((C9416o000Oo0O) this.provider).R7N8DF4OVS() == null) {
                C7543eyd3OXAZgV.Wja3o2vx62("SettingsInterceptor", "Retrieved settings are null. Returning 404.", new Object[0]);
                return new Response.Builder().protocol(Protocol.HTTP_2).request(chain.request()).message(chain.request().method()).code(404).build();
            }
        }
        C7543eyd3OXAZgV.Wja3o2vx62("SettingsInterceptor", "Proceeding with chain.", new Object[0]);
        return chain.proceed(chain.request());
    }
}
