package com.facebook.internal;

import android.net.Uri;
import com.facebook.LoggingBehavior;
import com.facebook.internal.FileLruCache;
import com.facebook.internal.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ImageResponseCache {
    @NotNull
    public static final ImageResponseCache INSTANCE = new Object();
    private static final String TAG = "ImageResponseCache";
    private static FileLruCache imageCache;

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0003, code lost:
        r3 = r3.getHost();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean HISPj7KHQ7(android.net.Uri r3) {
        /*
            r0 = 0
            if (r3 == 0) goto L_0x002c
            java.lang.String r3 = r3.getHost()
            if (r3 == 0) goto L_0x002c
            java.lang.String r1 = "fbcdn.net"
            boolean r1 = r3.equals(r1)
            r2 = 1
            if (r1 != 0) goto L_0x002b
            java.lang.String r1 = ".fbcdn.net"
            boolean r1 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00O0O(r3, r1, r0)
            if (r1 == 0) goto L_0x001b
            goto L_0x002b
        L_0x001b:
            java.lang.String r1 = "fbcdn"
            boolean r1 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r3, r1, r0)
            if (r1 == 0) goto L_0x002c
            java.lang.String r1 = ".akamaihd.net"
            boolean r3 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00O0O(r3, r1, r0)
            if (r3 == 0) goto L_0x002c
        L_0x002b:
            return r2
        L_0x002c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.ImageResponseCache.HISPj7KHQ7(android.net.Uri):boolean");
    }

    public static final void clearCache() {
        try {
            getCache().clearCache();
        } catch (IOException e) {
            Logger.Companion companion = Logger.Companion;
            LoggingBehavior loggingBehavior = LoggingBehavior.CACHE;
            String str = TAG;
            C8255OooO0o0.OooOO0o(str, "TAG");
            companion.log(loggingBehavior, 5, str, C2371HISPj7KHQ7.SJowARcXwM(e, new StringBuilder("clearCache failed ")));
        }
    }

    @NotNull
    public static final synchronized FileLruCache getCache() throws IOException {
        FileLruCache fileLruCache;
        synchronized (ImageResponseCache.class) {
            try {
                if (imageCache == null) {
                    String str = TAG;
                    C8255OooO0o0.OooOO0o(str, "TAG");
                    imageCache = new FileLruCache(str, new FileLruCache.Limits());
                }
                fileLruCache = imageCache;
                if (fileLruCache == null) {
                    C8255OooO0o0.Ooooo00("imageCache");
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return fileLruCache;
    }

    @Nullable
    public static final InputStream getCachedImageStream(@Nullable Uri uri) {
        if (uri == null) {
            return null;
        }
        INSTANCE.getClass();
        if (!HISPj7KHQ7(uri)) {
            return null;
        }
        try {
            FileLruCache cache = getCache();
            String uri2 = uri.toString();
            C8255OooO0o0.OooOO0o(uri2, "uri.toString()");
            return FileLruCache.get$default(cache, uri2, (String) null, 2, (Object) null);
        } catch (IOException e) {
            Logger.Companion companion = Logger.Companion;
            LoggingBehavior loggingBehavior = LoggingBehavior.CACHE;
            String str = TAG;
            C8255OooO0o0.OooOO0o(str, "TAG");
            companion.log(loggingBehavior, 5, str, e.toString());
            return null;
        }
    }

    @Nullable
    public static final InputStream interceptAndCacheImageStream(@NotNull HttpURLConnection httpURLConnection) throws IOException {
        C8255OooO0o0.OooOOO0(httpURLConnection, "connection");
        if (httpURLConnection.getResponseCode() != 200) {
            return null;
        }
        Uri parse = Uri.parse(httpURLConnection.getURL().toString());
        InputStream inputStream = httpURLConnection.getInputStream();
        try {
            INSTANCE.getClass();
            if (!HISPj7KHQ7(parse)) {
                return inputStream;
            }
            FileLruCache cache = getCache();
            String uri = parse.toString();
            C8255OooO0o0.OooOO0o(uri, "uri.toString()");
            return cache.interceptAndPut(uri, new OooO(inputStream, httpURLConnection));
        } catch (IOException unused) {
            return inputStream;
        }
    }

    public final String getTAG() {
        return TAG;
    }
}
