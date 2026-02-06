package com.bykv.vk.openvk.preload.geckox;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.geckox.a.a.c;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

public class b {
    private static IThreadPoolCallback r;
    private static ThreadPoolExecutor s;
    private final Context a;

    /* renamed from: b  reason: collision with root package name */
    private final c f4034b;
    private final IStatisticMonitor c;
    private final INetWork d;
    private final List<String> e;
    private final List<String> f;
    private final com.bykv.vk.openvk.preload.geckox.a.a.a g;
    private final Long h;
    private final String i;
    private final String j;
    private final String k;
    private final String l;
    private final String m;
    private final File n;
    private final boolean o;
    private final long p;
    private JSONObject q;

    public static class a {
        /* access modifiers changed from: private */
        public INetWork a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public List<String> f4035b;
        /* access modifiers changed from: private */
        public List<String> c;
        /* access modifiers changed from: private */
        public Context d;
        /* access modifiers changed from: private */
        public c e;
        /* access modifiers changed from: private */
        public IStatisticMonitor f;
        /* access modifiers changed from: private */
        public boolean g = true;
        /* access modifiers changed from: private */
        public com.bykv.vk.openvk.preload.geckox.a.a.a h;
        /* access modifiers changed from: private */
        public Long i;
        /* access modifiers changed from: private */
        public String j;
        /* access modifiers changed from: private */
        public String k;
        /* access modifiers changed from: private */
        public String l;
        /* access modifiers changed from: private */
        public File m;
        /* access modifiers changed from: private */
        public String n;
        /* access modifiers changed from: private */
        public String o;
        /* access modifiers changed from: private */
        public long p;

        public a(Context context) {
            this.d = context.getApplicationContext();
        }

        public final a a(String... strArr) {
            this.c = Arrays.asList(strArr);
            return this;
        }

        public final a b(String... strArr) {
            this.f4035b = Arrays.asList(strArr);
            return this;
        }

        public final a c(String str) {
            this.l = str;
            return this;
        }

        public final a a(INetWork iNetWork) {
            this.a = iNetWork;
            return this;
        }

        public final a b() {
            this.i = 38L;
            return this;
        }

        public final a a(long j2) {
            this.p = j2;
            return this;
        }

        public final a b(String str) {
            this.k = str;
            return this;
        }

        public final a a(IStatisticMonitor iStatisticMonitor) {
            this.f = iStatisticMonitor;
            return this;
        }

        public final a a() {
            this.g = false;
            return this;
        }

        public final a a(com.bykv.vk.openvk.preload.geckox.a.a.a aVar) {
            this.h = aVar;
            return this;
        }

        public final a a(String str) {
            this.j = str;
            return this;
        }

        public final a a(File file) {
            this.m = file;
            return this;
        }
    }

    public /* synthetic */ b(a aVar, byte b2) {
        this(aVar);
    }

    public static Executor g() {
        return t();
    }

    public static Executor h() {
        return t();
    }

    public static ExecutorService t() {
        IThreadPoolCallback iThreadPoolCallback = r;
        ExecutorService threadPool = iThreadPoolCallback != null ? iThreadPoolCallback.getThreadPool() : null;
        if (threadPool != null) {
            return threadPool;
        }
        if (s == null) {
            synchronized (b.class) {
                try {
                    if (s == null) {
                        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 2, 20, TimeUnit.SECONDS, new LinkedBlockingQueue());
                        s = threadPoolExecutor;
                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return s;
    }

    public final Context a() {
        return this.a;
    }

    public final com.bykv.vk.openvk.preload.geckox.a.a.a b() {
        return this.g;
    }

    public final boolean c() {
        return this.o;
    }

    public final List<String> d() {
        return this.f;
    }

    public final List<String> e() {
        return this.e;
    }

    public final JSONObject f() {
        return this.q;
    }

    public final INetWork i() {
        return this.d;
    }

    public final String j() {
        return this.k;
    }

    public final long k() {
        return this.h.longValue();
    }

    public final String l() {
        return this.m;
    }

    public final String m() {
        return this.l;
    }

    public final File n() {
        return this.n;
    }

    public final String o() {
        return this.i;
    }

    public final c p() {
        return this.f4034b;
    }

    public final IStatisticMonitor q() {
        return this.c;
    }

    public final String r() {
        return this.j;
    }

    public final long s() {
        return this.p;
    }

    private b(a aVar) {
        Context a2 = aVar.d;
        this.a = a2;
        if (a2 != null) {
            List<String> b2 = aVar.f4035b;
            this.e = b2;
            this.f = aVar.c;
            this.f4034b = aVar.e;
            this.g = aVar.h;
            Long f2 = aVar.i;
            this.h = f2;
            if (TextUtils.isEmpty(aVar.j)) {
                this.i = com.bykv.vk.openvk.preload.geckox.utils.a.a(a2);
            } else {
                this.i = aVar.j;
            }
            String h2 = aVar.k;
            this.j = h2;
            this.l = aVar.n;
            this.m = aVar.o;
            this.p = aVar.p;
            if (aVar.m == null) {
                this.n = new File(a2.getFilesDir(), "gecko_offline_res_x");
            } else {
                this.n = aVar.m;
            }
            String m2 = aVar.l;
            this.k = m2;
            if (TextUtils.isEmpty(m2)) {
                throw new IllegalArgumentException("host == null");
            } else if (b2 == null || b2.isEmpty()) {
                throw new IllegalArgumentException("access key empty");
            } else if (f2 == null) {
                throw new IllegalArgumentException("appId == null");
            } else if (!TextUtils.isEmpty(h2)) {
                this.d = aVar.a;
                this.c = aVar.f;
                this.o = aVar.g;
            } else {
                throw new IllegalArgumentException("deviceId key empty");
            }
        } else {
            throw new IllegalArgumentException("context == null");
        }
    }

    public final void a(JSONObject jSONObject) {
        this.q = jSONObject;
    }

    public static void a(IThreadPoolCallback iThreadPoolCallback) {
        r = iThreadPoolCallback;
    }
}
