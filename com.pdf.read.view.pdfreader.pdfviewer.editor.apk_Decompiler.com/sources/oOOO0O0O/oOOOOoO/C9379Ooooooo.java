package oOOO0O0O.oOOOOoo;

import android.os.Build;
import com.mbridge.msdk.foundation.download.Command;
import java.util.Locale;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* renamed from: oOOO0O0O.oOOOOoo.Ooooooo  reason: case insensitive filesystem */
public final class C9379Ooooooo implements Interceptor {
    private final String userAgent;
    private final String version;
    private final String zendeskClient;

    public C9379Ooooooo(String str, String str2) {
        Locale locale = Locale.US;
        int i = Build.VERSION.SDK_INT;
        this.userAgent = "Zendesk-SDK/" + str + " Android/" + i + " Variant/" + str2;
        this.zendeskClient = C0810OooO0o.OooO0o("mobile/android/sdk/", str2.toLowerCase());
        this.version = str;
    }

    public final Response intercept(Interceptor.Chain chain) {
        Request.Builder newBuilder = chain.request().newBuilder();
        newBuilder.removeHeader(Command.HTTP_HEADER_USER_AGENT);
        newBuilder.addHeader(Command.HTTP_HEADER_USER_AGENT, this.userAgent);
        newBuilder.removeHeader("X-Zendesk-Client");
        newBuilder.addHeader("X-Zendesk-Client", this.zendeskClient);
        newBuilder.removeHeader("X-Zendesk-Client-Version");
        newBuilder.addHeader("X-Zendesk-Client-Version", this.version);
        return chain.proceed(newBuilder.build());
    }
}
