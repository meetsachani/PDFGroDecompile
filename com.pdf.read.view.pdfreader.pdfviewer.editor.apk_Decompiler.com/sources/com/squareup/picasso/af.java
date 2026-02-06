package com.squareup.picasso;

import android.content.Context;
import android.net.Uri;
import android.net.http.HttpResponseCache;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.squareup.picasso.j;
import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

public class af implements j {
    static volatile Object a;

    /* renamed from: b  reason: collision with root package name */
    private static final Object f6858b = new Object();
    private static final ThreadLocal<StringBuilder> c = new ThreadLocal<StringBuilder>() {
        /* renamed from: a */
        public StringBuilder initialValue() {
            return new StringBuilder();
        }
    };
    private final Context d;

    public static class a {
        public static Object a(Context context) throws IOException {
            File b2 = ag.b(context);
            HttpResponseCache installed = HttpResponseCache.getInstalled();
            return installed == null ? HttpResponseCache.install(b2, ag.a(b2)) : installed;
        }

        public static void a(Object obj) {
            try {
                ((HttpResponseCache) obj).close();
            } catch (IOException unused) {
            }
        }
    }

    public af(Context context) {
        this.d = context.getApplicationContext();
    }

    public j.a a(Uri uri, int i) throws IOException {
        String str;
        a(this.d);
        HttpURLConnection a2 = a(uri);
        a2.setUseCaches(true);
        if (i != 0) {
            if (q.c(i)) {
                str = "only-if-cached,max-age=2147483647";
            } else {
                StringBuilder sb = c.get();
                sb.setLength(0);
                if (!q.a(i)) {
                    sb.append("no-cache");
                }
                if (!q.b(i)) {
                    if (sb.length() > 0) {
                        sb.append(',');
                    }
                    sb.append("no-store");
                }
                str = sb.toString();
            }
            a2.setRequestProperty("Cache-Control", str);
        }
        int responseCode = a2.getResponseCode();
        if (responseCode < 300) {
            long headerFieldInt = (long) a2.getHeaderFieldInt("Content-Length", -1);
            return new j.a(a2.getInputStream(), ag.a(a2.getHeaderField("X-Android-Response-Source")), headerFieldInt);
        }
        a2.disconnect();
        throw new j.b(responseCode + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + a2.getResponseMessage(), i, responseCode);
    }

    public HttpURLConnection a(Uri uri) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(uri.toString()).openConnection();
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(20000);
        return httpURLConnection;
    }

    public void a() {
        if (a != null) {
            a.a(a);
        }
    }

    private static void a(Context context) {
        if (a == null) {
            try {
                synchronized (f6858b) {
                    if (a == null) {
                        a = a.a(context);
                    }
                }
            } catch (IOException unused) {
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
