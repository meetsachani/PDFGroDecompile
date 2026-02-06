package com.bykv.vk.openvk.preload.geckox.f;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.File;
import java.io.InputStream;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class b {
    private final Map<String, a> a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private AtomicBoolean f4043b = new AtomicBoolean(false);
    private String c;

    public b(Context context, String str, File file) {
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("access key empty");
        } else if (file == null) {
            this.c = new File(context.getFilesDir(), C2371HISPj7KHQ7.OooO0oO(new StringBuilder("gecko_offline_res_x"), File.separator, str)).getAbsolutePath();
        } else {
            this.c = new File(file, str).getAbsolutePath();
        }
    }

    private a d(String str) {
        a aVar;
        int indexOf = str.indexOf(RemoteSettings.FORWARD_SLASH_STRING);
        if (indexOf == -1) {
            new RuntimeException("channel：".concat(str));
        }
        String substring = str.substring(0, indexOf);
        synchronized (this.a) {
            try {
                aVar = this.a.get(substring);
                if (aVar == null) {
                    aVar = new a(this.c, substring);
                    this.a.put(substring, aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    public final String a() {
        return this.c;
    }

    public final int b(String str) throws Exception {
        if (this.f4043b.get()) {
            throw new RuntimeException("released");
        } else if (!TextUtils.isEmpty(str)) {
            return d(str.trim()).c(str);
        } else {
            throw new RuntimeException("relativePath empty");
        }
    }

    public final boolean c(String str) throws Exception {
        if (this.f4043b.get()) {
            throw new RuntimeException("released");
        } else if (!TextUtils.isEmpty(str)) {
            return d(str.trim()).b(str);
        } else {
            throw new RuntimeException("relativePath empty");
        }
    }

    public final InputStream a(String str) throws Exception {
        if (this.f4043b.get()) {
            throw new RuntimeException("released");
        } else if (!TextUtils.isEmpty(str)) {
            return d(str.trim()).a(str);
        } else {
            throw new RuntimeException("relativePath empty");
        }
    }

    public final Map<String, Long> b() {
        HashMap hashMap = new HashMap();
        synchronized (this.a) {
            try {
                Collection<a> values = this.a.values();
                if (values == null) {
                    return hashMap;
                }
                for (a next : values) {
                    hashMap.put(next.b(), next.a());
                }
                return hashMap;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() throws Exception {
        if (!this.f4043b.getAndSet(true)) {
            GeckoLogger.d("Loader", "release version res loader");
            synchronized (this.a) {
                try {
                    for (a c2 : this.a.values()) {
                        c2.c();
                    }
                    this.a.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
