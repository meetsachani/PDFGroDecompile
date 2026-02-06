package com.inmobi.media;

import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.core.app.NotificationCompat;
import com.facebook.internal.OooO0o;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.mbridge.msdk.foundation.entity.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00o0Oo.C2815SJowARcXwM;
import oOOO0O0O.o0oo0OOO.C6520OooO00o;
import oOOO0O0O.o0oo0OOO.C6530OooOO0o;
import oOOO0O0O.o0oo0OOO.C6564OoooOO0;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.inmobi.media.u2  reason: case insensitive filesystem */
public final class C6027u2 implements J2 {
    public static final C6027u2 a = new C6027u2();

    /* renamed from: b  reason: collision with root package name */
    public static ThreadPoolExecutor f4573b;
    public static C5912m2 c;
    public static HandlerThread d;
    public static List e = new ArrayList();
    public static final AtomicBoolean f = new AtomicBoolean(false);
    public static AdConfig.ImaiConfig g;
    public static final AtomicBoolean h = new AtomicBoolean(true);
    public static final Object i = new Object();
    public static final LinkedHashMap j = new LinkedHashMap();
    public static final C5985r2 k = C5985r2.a;
    public static final C8218SJowARcXwM l = HISPj7KHQ7.Wja3o2vx62(C5999s2.a);
    public static final C6013t2 m = new C6013t2();

    static {
        Kb.a((Runnable) new C6520OooO00o(4));
    }

    public static final HashMap a(C6027u2 u2Var, C5852i2 i2Var) {
        u2Var.getClass();
        HashMap hashMap = new HashMap();
        try {
            AdConfig.ImaiConfig imaiConfig = g;
            int maxRetries = ((imaiConfig != null ? imaiConfig.getMaxRetries() : 0) - i2Var.f) + 1;
            if (maxRetries > 0) {
                hashMap.put("X-im-retry-count", String.valueOf(maxRetries));
            }
        } catch (Exception unused) {
        }
        return hashMap;
    }

    public static final /* synthetic */ String f() {
        return "u2";
    }

    public static void i() {
        try {
            AtomicBoolean atomicBoolean = f;
            atomicBoolean.set(false);
            synchronized (i) {
                if (!atomicBoolean.get()) {
                    HandlerThread handlerThread = d;
                    if (handlerThread != null) {
                        handlerThread.getLooper().quit();
                        handlerThread.interrupt();
                    }
                    d = null;
                    c = null;
                }
                Unit unit = Unit.INSTANCE;
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean g() {
        return ((Boolean) l.getValue()).booleanValue();
    }

    public final void h() {
        HandlerThread handlerThread;
        try {
            if (C5964p9.a(false) == null) {
                synchronized (i) {
                    AtomicBoolean atomicBoolean = f;
                    if (atomicBoolean.compareAndSet(false, true)) {
                        if (d == null) {
                            HandlerThread handlerThread2 = new HandlerThread("pingHandlerThread");
                            d = handlerThread2;
                            C5974q4.a(handlerThread2, "pingHandlerThread");
                        }
                        if (c == null && (handlerThread = d) != null) {
                            Looper looper = handlerThread.getLooper();
                            C8255OooO0o0.OooOO0o(looper, "getLooper(...)");
                            c = new C5912m2(looper);
                        }
                        C5867j2 b2 = Db.b();
                        if (b2 != null) {
                            if (R1.a((R1) b2) != 0) {
                                Message obtain = Message.obtain();
                                obtain.what = 1;
                                C5912m2 m2Var = c;
                                if (m2Var != null) {
                                    m2Var.sendMessage(obtain);
                                }
                            }
                        }
                        atomicBoolean.set(false);
                        i();
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            throw th;
        }
    }

    public static final void b(C6027u2 u2Var, C5852i2 i2Var) {
        u2Var.getClass();
        LinkedHashMap linkedHashMap = j;
        X1 x1 = (X1) linkedHashMap.get(Integer.valueOf(i2Var.a));
        if (x1 != null) {
            x1.a(i2Var);
        }
        linkedHashMap.remove(Integer.valueOf(i2Var.a));
    }

    public static final void c(C6027u2 u2Var, C5852i2 i2Var) {
        u2Var.getClass();
        int i2 = i2Var.f;
        if (i2 > 0) {
            i2Var.f = i2 - 1;
            i2Var.g = System.currentTimeMillis();
            C5867j2 b2 = Db.b();
            b2.getClass();
            b2.b(i2Var, "id = ?", new String[]{String.valueOf(i2Var.a)});
        }
    }

    public static final /* synthetic */ void a(C6027u2 u2Var) {
        u2Var.getClass();
        i();
    }

    public static final void a() {
        C6027u2 u2Var = a;
        try {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 5, 5, TimeUnit.SECONDS, new LinkedBlockingQueue(), new C5960p5("u2"));
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            f4573b = threadPoolExecutor;
            HandlerThread handlerThread = new HandlerThread("pingHandlerThread");
            d = handlerThread;
            C5974q4.a(handlerThread, "pingHandlerThread");
            HandlerThread handlerThread2 = d;
            C8255OooO0o0.OooOO0(handlerThread2);
            Looper looper = handlerThread2.getLooper();
            C8255OooO0o0.OooOO0o(looper, "getLooper(...)");
            c = new C5912m2(looper);
            LinkedHashMap linkedHashMap = K2.a;
            Config a2 = I2.a(b.JSON_KEY_ADS, Kb.b(), u2Var);
            C8255OooO0o0.OooOO0O(a2, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig");
            g = ((AdConfig) a2).getImaiConfig();
            Kb.f().a(new int[]{10, 11, 2, 1}, (Function1) k);
        } catch (Exception unused) {
        }
    }

    public static /* synthetic */ void b(C6027u2 u2Var, String str, boolean z, X1 x1, C5810f5 f5Var, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            x1 = null;
        }
        u2Var.b(str, z, x1, f5Var);
    }

    public final void b(@NotNull String str, boolean z, @Nullable X1 x1, @Nullable C5810f5 f5Var) {
        C8255OooO0o0.OooOOO0(str, "url");
        W9 w9 = C6041v2.a;
        C6041v2.a(new C6564OoooOO0(str, z, f5Var, x1, 1), V9.f4431b);
    }

    public static final void c(String str, boolean z, C5810f5 f5Var) {
        C8255OooO0o0.OooOOO0(str, "$url");
        try {
            if (a.g()) {
                AdConfig.ImaiConfig imaiConfig = g;
                C5852i2 i2Var = new C5852i2(str, (Map) null, z, true, (imaiConfig != null ? imaiConfig.getMaxRetries() : 0) + 1, 197);
                if (f5Var != null) {
                    ((C5825g5) f5Var).c("u2", "Received click (" + str + ") for pinging in WebView");
                }
                a(i2Var, (X1) null, f5Var);
            }
        } catch (Exception e2) {
            if (f5Var != null) {
                ((C5825g5) f5Var).b("u2", Ed.a(e2, C5871j6.a("u2", "TAG", "SDK encountered unexpected error in pinging click over WebView; ")));
            }
        }
    }

    public static final void b(String str, boolean z, C5810f5 f5Var, X1 x1) {
        C8255OooO0o0.OooOOO0(str, "$url");
        try {
            if (a.g()) {
                AdConfig.ImaiConfig imaiConfig = g;
                C5852i2 i2Var = new C5852i2(str, (Map) null, z, false, (imaiConfig != null ? imaiConfig.getMaxRetries() : 0) + 1, 197);
                if (f5Var != null) {
                    ((C5825g5) f5Var).a("u2", "Received click (" + str + ") for pinging over HTTP");
                }
                a(i2Var, x1, f5Var);
            }
        } catch (Exception e2) {
            if (f5Var != null) {
                ((C5825g5) f5Var).b("u2", Ed.a(e2, C5871j6.a("u2", "TAG", "SDK encountered unexpected error in pinging click; ")));
            }
        }
    }

    public final void b(@NotNull String str, boolean z, @Nullable C5810f5 f5Var) {
        C8255OooO0o0.OooOOO0(str, "url");
        W9 w9 = C6041v2.a;
        C6041v2.a(new C2815SJowARcXwM((Object) str, z, (Object) f5Var, 5), V9.c);
    }

    public void a(@NotNull Config config) {
        C8255OooO0o0.OooOOO0(config, "config");
        AdConfig.ImaiConfig imaiConfig = null;
        AdConfig adConfig = config instanceof AdConfig ? (AdConfig) config : null;
        if (adConfig != null) {
            imaiConfig = adConfig.getImaiConfig();
        }
        g = imaiConfig;
    }

    public final void a(@NotNull String str, boolean z, @Nullable C5810f5 f5Var) {
        C8255OooO0o0.OooOOO0(str, "url");
        a(str, z, (X1) null, f5Var);
    }

    public static /* synthetic */ void a(C6027u2 u2Var, String str, boolean z, X1 x1, C5810f5 f5Var, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            x1 = null;
        }
        u2Var.a(str, z, x1, f5Var);
    }

    public final void a(@NotNull String str, boolean z, @Nullable X1 x1, @Nullable C5810f5 f5Var) {
        C8255OooO0o0.OooOOO0(str, "url");
        W9 w9 = C6041v2.a;
        C6041v2.a(new C6564OoooOO0(str, z, f5Var, x1, 0), V9.c);
    }

    public static final void a(String str, boolean z, C5810f5 f5Var, X1 x1) {
        C8255OooO0o0.OooOOO0(str, "$url");
        try {
            if (a.g()) {
                AdConfig.ImaiConfig imaiConfig = g;
                C5852i2 i2Var = new C5852i2(str, (Map) null, z, false, (imaiConfig != null ? imaiConfig.getMaxRetries() : 0) + 1, 197);
                if (f5Var != null) {
                    ((C5825g5) f5Var).a("u2", "Received click (" + str + ") for pinging over HTTP");
                }
                a(i2Var, x1, f5Var);
            }
        } catch (Exception e2) {
            if (f5Var != null) {
                ((C5825g5) f5Var).b("u2", Ed.a(e2, C5871j6.a("u2", "TAG", "SDK encountered unexpected error in pinging click; ")));
            }
        }
    }

    public static /* synthetic */ void a(C6027u2 u2Var, String str, Map map, boolean z, X1 x1, V9 v9, C5810f5 f5Var, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            x1 = null;
        }
        u2Var.a(str, map, z, x1, v9, f5Var);
    }

    public final void a(@NotNull String str, @Nullable Map<String, String> map, boolean z, @Nullable X1 x1, @NotNull V9 v9, @Nullable C5810f5 f5Var) {
        C8255OooO0o0.OooOOO0(str, "url");
        C8255OooO0o0.OooOOO0(v9, "priority");
        C6041v2.a(new OooO0o(2, str, map, f5Var, x1, z), v9);
    }

    public static final void a(String str, Map map, boolean z, C5810f5 f5Var, X1 x1) {
        C8255OooO0o0.OooOOO0(str, "$url");
        try {
            if (a.g()) {
                AdConfig.ImaiConfig imaiConfig = g;
                C5852i2 i2Var = new C5852i2(str, map, z, false, (imaiConfig != null ? imaiConfig.getMaxRetries() : 0) + 1, 193);
                if (f5Var != null) {
                    ((C5825g5) f5Var).a("u2", "Received click (" + str + ") for pinging over HTTP");
                }
                a(i2Var, x1, f5Var);
            }
        } catch (Exception e2) {
            if (f5Var != null) {
                ((C5825g5) f5Var).b("u2", Ed.a(e2, C5871j6.a("u2", "TAG", "SDK encountered unexpected error in pinging click; ")));
            }
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
        }
    }

    public static void a(C5852i2 i2Var, X1 x1, C5810f5 f5Var) {
        C5852i2 i2Var2;
        C5912m2 m2Var = c;
        if (m2Var != null) {
            m2Var.a = f5Var;
        }
        if (f5Var != null) {
            ((C5825g5) f5Var).c("u2", "record Click");
        }
        AdConfig.ImaiConfig imaiConfig = g;
        if (imaiConfig != null) {
            C5867j2 b2 = Db.b();
            int maxDbEvents = imaiConfig.getMaxDbEvents();
            synchronized (b2) {
                try {
                    C8255OooO0o0.OooOOO0(i2Var, "click");
                    if (R1.a((R1) b2) >= maxDbEvents && (i2Var2 = (C5852i2) b2.b("ts= (SELECT MIN(ts) FROM click LIMIT 1)", (String[]) null)) != null) {
                        a.a(i2Var, "DB_OVERLOAD");
                        b2.a("id = ?", new String[]{String.valueOf(i2Var2.a)});
                    }
                    b2.a((Object) i2Var);
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (x1 != null) {
                j.put(Integer.valueOf(i2Var.a), x1);
            }
        }
        if (C5964p9.a(false) != null) {
            if (f5Var != null) {
                ((C5825g5) f5Var).b("u2", "No network available. Saving click for later processing ...");
            }
            f.set(false);
            i();
            return;
        }
        if (f5Var != null) {
            StringBuilder a2 = C5871j6.a("u2", "TAG", "submit click - ");
            a2.append(i2Var.a);
            ((C5825g5) f5Var).a("u2", a2.toString());
        }
        ThreadPoolExecutor threadPoolExecutor = f4573b;
        if (threadPoolExecutor != null) {
            threadPoolExecutor.submit(new C6530OooOO0o(18, (Object) i2Var, (Object) f5Var));
        }
    }

    public static final void a(C5852i2 i2Var, C5810f5 f5Var) {
        C8255OooO0o0.OooOOO0(i2Var, "$click");
        SystemClock.elapsedRealtime();
        if (i2Var.e) {
            if (f5Var != null) {
                ((C5825g5) f5Var).c("u2", "ping in web view");
            }
            new C5942o2(m, f5Var).a(i2Var);
            return;
        }
        if (f5Var != null) {
            ((C5825g5) f5Var).c("u2", "ping in http executor");
        }
        new C5957p2(m, f5Var).a(i2Var);
    }

    public final void a(@NotNull C5852i2 i2Var, @NotNull String str) {
        C8255OooO0o0.OooOOO0(i2Var, "click");
        C8255OooO0o0.OooOOO0(str, "error");
        LinkedHashMap linkedHashMap = j;
        X1 x1 = (X1) linkedHashMap.get(Integer.valueOf(i2Var.a));
        if (x1 != null) {
            x1.a(i2Var, str);
        }
        linkedHashMap.remove(Integer.valueOf(i2Var.a));
    }
}
