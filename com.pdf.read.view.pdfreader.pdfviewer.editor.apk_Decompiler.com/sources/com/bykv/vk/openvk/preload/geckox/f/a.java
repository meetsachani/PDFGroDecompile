package com.bykv.vk.openvk.preload.geckox.f;

import com.bykv.vk.openvk.preload.geckox.f.a.b;
import com.bykv.vk.openvk.preload.geckox.f.a.c;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.utils.g;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicBoolean;

final class a {
    private String a;

    /* renamed from: b  reason: collision with root package name */
    private String f4042b;
    private volatile File c;
    private volatile Long d;
    private volatile com.bykv.vk.openvk.preload.geckox.f.a.a e;
    private AtomicBoolean f = new AtomicBoolean(false);

    public a(String str, String str2) {
        this.a = str;
        this.f4042b = str2;
    }

    private synchronized com.bykv.vk.openvk.preload.geckox.f.a.a d(String str) throws Exception {
        if (this.e != null) {
            return this.e;
        }
        File e2 = e(str);
        if (e2 != null) {
            File file = new File(e2, "res.macv");
            File file2 = new File(e2, "res");
            if (file2.exists() && file2.isDirectory()) {
                this.e = new c(e2);
            } else if (!file.exists() || !file.isFile()) {
                throw new RuntimeException("can not find res, dir:" + e2.getAbsolutePath());
            } else {
                this.e = new b(e2);
            }
            return this.e;
        }
        throw new FileNotFoundException("channel no exist，channel:".concat(String.valueOf(str)));
    }

    private synchronized File e(String str) throws Exception {
        if (this.c != null) {
            return this.c;
        } else if (this.d != null && this.d.longValue() == -1) {
            return null;
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(this.a);
            String str2 = File.separator;
            sb.append(str2);
            sb.append(str);
            sb.append(str2);
            sb.append("select.lock");
            com.bykv.vk.openvk.preload.geckox.g.b a2 = com.bykv.vk.openvk.preload.geckox.g.b.a(sb.toString());
            try {
                if (this.d == null) {
                    this.d = g.a(new File(this.a, str));
                }
                if (this.d == null) {
                    this.d = -1L;
                    a2.a();
                    return null;
                }
                String str3 = this.a;
                File file = new File(str3, str2 + str + str2 + this.d + str2 + "using.lock");
                this.c = file.getParentFile();
                com.bykv.vk.openvk.preload.geckox.g.c.a(file.getAbsolutePath());
                File file2 = this.c;
                a2.a();
                return file2;
            } catch (Throwable th) {
                a2.a();
                throw th;
            }
        }
    }

    public final InputStream a(String str) throws Exception {
        return d(this.f4042b).a(a(this.f4042b, str));
    }

    public final boolean b(String str) throws Exception {
        return d(this.f4042b).b(a(this.f4042b, str));
    }

    public final int c(String str) {
        int length;
        try {
            File file = new File(e(str), "res");
            if (!file.exists() || !file.isDirectory() || (length = file.listFiles().length) <= 0) {
                return 0;
            }
            return length - 1;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    private static String a(String str, String str2) {
        return str2.substring(str.length() + 1);
    }

    public final String b() {
        return this.f4042b;
    }

    public final Long a() {
        return this.d;
    }

    public final void c() throws Exception {
        if (!this.f.getAndSet(true)) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.a);
            String str = File.separator;
            sb.append(str);
            sb.append(this.f4042b);
            sb.append(str);
            sb.append("select.lock");
            com.bykv.vk.openvk.preload.geckox.g.b a2 = com.bykv.vk.openvk.preload.geckox.g.b.a(sb.toString());
            GeckoLogger.d("gecko-file-lock", "channel version loader clean");
            try {
                if (this.c != null) {
                    com.bykv.vk.openvk.preload.geckox.g.c.b(this.c.getAbsolutePath() + str + "using.lock");
                    a2.a();
                    com.bykv.vk.openvk.preload.geckox.a.c.a(this.a + str + this.f4042b);
                }
            } finally {
                a2.a();
            }
        }
    }
}
