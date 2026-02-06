package com.bykv.vk.openvk.preload.falconx.loader;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.geckox.f.b;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import java.io.File;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public class a implements ILoader {
    private b a;

    /* renamed from: b  reason: collision with root package name */
    private AtomicBoolean f4028b = new AtomicBoolean(false);

    public a(Context context, String str, File file) {
        if (context == null) {
            throw new RuntimeException("context == null");
        } else if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("access key empty");
        } else if (file != null) {
            this.a = new b(context, str, file);
        } else {
            throw new RuntimeException("resRootDir == null");
        }
    }

    public final int a(String str) throws Exception {
        if (!this.f4028b.get()) {
            return this.a.b(str);
        }
        throw new RuntimeException("released!");
    }

    public boolean exist(String str) throws Exception {
        if (!this.f4028b.get()) {
            return this.a.c(str);
        }
        throw new RuntimeException("released!");
    }

    public Map<String, Long> getChannelVersion() {
        return this.a.b();
    }

    public InputStream getInputStream(String str) throws Exception {
        if (!this.f4028b.get()) {
            GeckoLogger.d("WebOffline-falcon", "GeckoResLoader ready to load, file:", str);
            return this.a.a(str);
        }
        throw new RuntimeException("released!");
    }

    public String getResRootDir() {
        return this.a.a();
    }

    public void release() throws Exception {
        if (!this.f4028b.getAndSet(true)) {
            this.a.c();
        }
    }
}
