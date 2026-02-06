package oOOO0O0O.o0O0oOo0;

import android.net.Uri;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.squareup.picasso.j;
import com.squareup.picasso.q;
import java.io.IOException;
import okhttp3.Cache;
import okhttp3.CacheControl;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* renamed from: oOOO0O0O.o0O0oOo0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C3940HISPj7KHQ7 implements j {
    private final Call.Factory a;

    /* renamed from: b  reason: collision with root package name */
    private final Cache f4133b;

    public C3940HISPj7KHQ7(OkHttpClient okHttpClient) {
        this.a = okHttpClient;
        this.f4133b = okHttpClient.cache();
    }

    public final j.a a(Uri uri, int i) {
        CacheControl cacheControl;
        if (i == 0) {
            cacheControl = null;
        } else if (q.c(i)) {
            cacheControl = CacheControl.FORCE_CACHE;
        } else {
            CacheControl.Builder builder = new CacheControl.Builder();
            if (!q.a(i)) {
                builder.noCache();
            }
            if (!q.b(i)) {
                builder.noStore();
            }
            cacheControl = builder.build();
        }
        Request.Builder url = new Request.Builder().url(uri.toString());
        if (cacheControl != null) {
            url.cacheControl(cacheControl);
        }
        Response execute = this.a.newCall(url.build()).execute();
        int code = execute.code();
        if (code < 300) {
            boolean z = execute.cacheResponse() != null;
            ResponseBody body = execute.body();
            return new j.a(body.byteStream(), z, body.contentLength());
        }
        execute.body().close();
        throw new j.b(code + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + execute.message(), i, code);
    }

    public final void a() {
        Cache cache = this.f4133b;
        if (cache != null) {
            try {
                cache.close();
            } catch (IOException unused) {
            }
        }
    }
}
