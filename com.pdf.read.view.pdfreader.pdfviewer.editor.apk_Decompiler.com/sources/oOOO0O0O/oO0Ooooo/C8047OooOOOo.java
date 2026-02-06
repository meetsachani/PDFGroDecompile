package oOOO0O0O.oO0OoooO;

import java.io.IOException;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.C8780OooOOO;
import oOOO0O0O.oO0oooOO.C8792OooOoO;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0OoooO.OooOOOo  reason: case insensitive filesystem */
public final class C8047OooOOOo implements Interceptor {
    @NotNull
    private static final String CONTENT_ENCODING = "Content-Encoding";
    @NotNull
    public static final OooOOO Companion = new OooOOO((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String GZIP = "gzip";

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    private final RequestBody gzip(RequestBody requestBody) throws IOException {
        ? obj = new Object();
        C8792OooOoO OooO0OO = SJowARcXwM.OooO0OO(new C8780OooOOO(obj));
        requestBody.writeTo(OooO0OO);
        OooO0OO.close();
        return new OooOOOO(requestBody, obj);
    }

    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws IOException {
        C8255OooO0o0.OooOOO0(chain, "chain");
        Request request = chain.request();
        RequestBody body = request.body();
        return (body == null || request.header(CONTENT_ENCODING) != null) ? chain.proceed(request) : chain.proceed(request.newBuilder().header(CONTENT_ENCODING, GZIP).method(request.method(), gzip(body)).build());
    }
}
