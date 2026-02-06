package com.facebook.internal;

import android.net.Uri;
import com.facebook.LoggingBehavior;
import com.facebook.internal.FileLruCache;
import com.facebook.internal.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.util.HashSet;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class UrlRedirectCache {
    @NotNull
    public static final UrlRedirectCache INSTANCE = new Object();
    @NotNull
    private static final String redirectContentTag;
    @NotNull
    private static final String tag;
    @Nullable
    private static FileLruCache urlRedirectFileLruCache;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.facebook.internal.UrlRedirectCache, java.lang.Object] */
    static {
        String simpleName = C8256OooO0oO.Wja3o2vx62(UrlRedirectCache.class).getSimpleName();
        if (simpleName == null) {
            simpleName = "UrlRedirectCache";
        }
        tag = simpleName;
        redirectContentTag = simpleName.concat("_Redirect");
    }

    public static final void cacheUriRedirect(@Nullable Uri uri, @Nullable Uri uri2) {
        if (uri != null && uri2 != null) {
            OutputStream outputStream = null;
            try {
                FileLruCache cache = getCache();
                String uri3 = uri.toString();
                C8255OooO0o0.OooOO0o(uri3, "fromUri.toString()");
                outputStream = cache.openPutStream(uri3, redirectContentTag);
                String uri4 = uri2.toString();
                C8255OooO0o0.OooOO0o(uri4, "toUri.toString()");
                byte[] bytes = uri4.getBytes(eyd3OXAZgV.HISPj7KHQ7);
                C8255OooO0o0.OooOO0o(bytes, "this as java.lang.String).getBytes(charset)");
                outputStream.write(bytes);
            } catch (IOException e) {
                Logger.Companion companion = Logger.Companion;
                LoggingBehavior loggingBehavior = LoggingBehavior.CACHE;
                String str = tag;
                companion.log(loggingBehavior, 4, str, "IOException when accessing cache: " + e.getMessage());
            } catch (Throwable th) {
                Utility.closeQuietly(outputStream);
                throw th;
            }
            Utility.closeQuietly(outputStream);
        }
    }

    public static final void clearCache() {
        try {
            getCache().clearCache();
        } catch (IOException e) {
            Logger.Companion.log(LoggingBehavior.CACHE, 5, tag, C2371HISPj7KHQ7.SJowARcXwM(e, new StringBuilder("clearCache failed ")));
        }
    }

    @NotNull
    public static final synchronized FileLruCache getCache() throws IOException {
        FileLruCache fileLruCache;
        synchronized (UrlRedirectCache.class) {
            try {
                fileLruCache = urlRedirectFileLruCache;
                if (fileLruCache == null) {
                    fileLruCache = new FileLruCache(tag, new FileLruCache.Limits());
                }
                urlRedirectFileLruCache = fileLruCache;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fileLruCache;
    }

    @Nullable
    public static final Uri getRedirectedUri(@Nullable Uri uri) {
        InputStreamReader inputStreamReader;
        InputStreamReader inputStreamReader2;
        InputStreamReader inputStreamReader3 = null;
        if (uri == null) {
            return null;
        }
        String uri2 = uri.toString();
        C8255OooO0o0.OooOO0o(uri2, "uri.toString()");
        HashSet hashSet = new HashSet();
        hashSet.add(uri2);
        try {
            FileLruCache cache = getCache();
            InputStream inputStream = cache.get(uri2, redirectContentTag);
            inputStreamReader = null;
            boolean z = false;
            while (true) {
                if (inputStream == null) {
                    break;
                }
                try {
                    inputStreamReader2 = new InputStreamReader(inputStream);
                } catch (IOException e) {
                    e = e;
                    try {
                        Logger.Companion.log(LoggingBehavior.CACHE, 4, tag, "IOException when accessing cache: " + e.getMessage());
                        Utility.closeQuietly(inputStreamReader);
                        return null;
                    } catch (Throwable th) {
                        th = th;
                        inputStreamReader3 = inputStreamReader;
                    }
                }
                try {
                    char[] cArr = new char[128];
                    StringBuilder sb = new StringBuilder();
                    for (int read = inputStreamReader2.read(cArr, 0, 128); read > 0; read = inputStreamReader2.read(cArr, 0, 128)) {
                        sb.append(cArr, 0, read);
                    }
                    Utility.closeQuietly(inputStreamReader2);
                    String sb2 = sb.toString();
                    C8255OooO0o0.OooOO0o(sb2, "urlBuilder.toString()");
                    if (!hashSet.contains(sb2)) {
                        hashSet.add(sb2);
                        inputStreamReader = inputStreamReader2;
                        z = true;
                        String str = sb2;
                        inputStream = cache.get(sb2, redirectContentTag);
                        uri2 = str;
                    } else if (sb2.equals(uri2)) {
                        inputStreamReader = inputStreamReader2;
                        z = true;
                    } else {
                        Logger.Companion.log(LoggingBehavior.CACHE, 6, tag, "A loop detected in UrlRedirectCache");
                        Utility.closeQuietly(inputStreamReader2);
                        return null;
                    }
                } catch (IOException e2) {
                    e = e2;
                    inputStreamReader = inputStreamReader2;
                    Logger.Companion.log(LoggingBehavior.CACHE, 4, tag, "IOException when accessing cache: " + e.getMessage());
                    Utility.closeQuietly(inputStreamReader);
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    inputStreamReader3 = inputStreamReader2;
                    Utility.closeQuietly(inputStreamReader3);
                    throw th;
                }
            }
            if (z) {
                Uri parse = Uri.parse(uri2);
                Utility.closeQuietly(inputStreamReader);
                return parse;
            }
        } catch (IOException e3) {
            e = e3;
            inputStreamReader = null;
            Logger.Companion.log(LoggingBehavior.CACHE, 4, tag, "IOException when accessing cache: " + e.getMessage());
            Utility.closeQuietly(inputStreamReader);
            return null;
        } catch (Throwable th3) {
            th = th3;
            Utility.closeQuietly(inputStreamReader3);
            throw th;
        }
        Utility.closeQuietly(inputStreamReader);
        return null;
    }
}
