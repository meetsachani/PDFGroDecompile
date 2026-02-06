package com.squareup.picasso;

import android.content.Context;
import android.net.Uri;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.squareup.okhttp.Cache;
import com.squareup.okhttp.CacheControl;
import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import com.squareup.okhttp.ResponseBody;
import com.squareup.picasso.j;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class s implements j {
    private final OkHttpClient a;

    public s(Context context) {
        this(ag.b(context));
    }

    private static OkHttpClient b() {
        OkHttpClient okHttpClient = new OkHttpClient();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        okHttpClient.setConnectTimeout(MBInterstitialActivity.WEB_LOAD_TIME, timeUnit);
        okHttpClient.setReadTimeout(20000, timeUnit);
        okHttpClient.setWriteTimeout(20000, timeUnit);
        return okHttpClient;
    }

    public j.a a(Uri uri, int i) throws IOException {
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

    public s(OkHttpClient okHttpClient) {
        this.a = okHttpClient;
    }

    public void a() {
        Cache cache = this.a.getCache();
        if (cache != null) {
            try {
                cache.close();
            } catch (IOException unused) {
            }
        }
    }

    public s(File file) {
        this(file, ag.a(file));
    }

    public s(File file, long j) {
        this(b());
        try {
            this.a.setCache(new Cache(file, j));
        } catch (IOException unused) {
        }
    }
}
