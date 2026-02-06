package com.apm.insight.f;

import android.text.TextUtils;
import com.apm.insight.CrashType;
import com.apm.insight.entity.a;
import com.apm.insight.entity.c;
import com.apm.insight.k.g;
import com.apm.insight.runtime.a.f;
import com.apm.insight.runtime.m;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public final class b {
    private String a;

    /* renamed from: b  reason: collision with root package name */
    private JSONObject f3181b;
    private String c;
    private boolean d;
    private String e;
    private String f;
    private String g;
    private List<String> h;

    public final JSONObject b() {
        return this.f3181b;
    }

    public final String c() {
        return this.c;
    }

    public final String d() {
        return this.e;
    }

    public final String e() {
        return this.f;
    }

    public final String f() {
        return this.g;
    }

    public final List<String> g() {
        return this.h;
    }

    public static void a(final Throwable th, final String str, final String str2) {
        try {
            m.a().a((Runnable) new Runnable() {
                private /* synthetic */ boolean c = true;
                private /* synthetic */ Map d = null;

                public final void run() {
                    b.a((Object) null, th, str, this.c, (Map<String, String>) null, "EnsureNotReachHere", str2);
                }
            });
        } catch (Throwable unused) {
        }
    }

    public final void b(String str) {
        this.c = str;
    }

    public final void c(String str) {
        this.e = str;
    }

    public final void d(String str) {
        this.f = str;
    }

    public final void e(String str) {
        this.g = str;
    }

    public static void a(Object obj, Throwable th, String str, String str2, String str3) {
        try {
            final Object obj2 = obj;
            final Throwable th2 = th;
            final String str4 = str;
            final String str5 = str2;
            final String str6 = str3;
            m.a().a((Runnable) new Runnable() {
                private /* synthetic */ boolean d = true;
                private /* synthetic */ Map e = null;

                public final void run() {
                    b.a(obj2, th2, str4, this.d, (Map<String, String>) null, str5, str6);
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* access modifiers changed from: private */
    public static void a(Object obj, Throwable th, String str, boolean z, Map<String, String> map, String str2, String str3) {
        if (th != null) {
            try {
                StackTraceElement[] stackTrace = th.getStackTrace();
                StackTraceElement stackTraceElement = stackTrace[0];
                if (stackTraceElement != null) {
                    String a2 = com.apm.insight.l.m.a(th);
                    if (!TextUtils.isEmpty(a2)) {
                        c a3 = c.a(stackTraceElement, a2, str, Thread.currentThread().getName(), z, str2, str3);
                        if (obj != null) {
                            a3.a("exception_line_num", (Object) com.apm.insight.entity.b.a(obj, th, stackTrace));
                        }
                        a((Map<String, String>) null, a3);
                        f.a().a(CrashType.ENSURE, (a) a3);
                        g.a(obj, a3);
                        com.apm.insight.a.b((Object) "[reportException] ".concat(String.valueOf(str)));
                    }
                }
            } catch (Throwable th2) {
                com.apm.insight.a.b(th2);
            }
        }
    }

    public static void a(final StackTraceElement[] stackTraceElementArr, final String str, final String str2) {
        try {
            m.a().a((Runnable) new Runnable() {

                /* renamed from: b  reason: collision with root package name */
                private /* synthetic */ int f3184b = 5;
                private /* synthetic */ Map e;

                {
                    this.e = null;
                }

                public final void run() {
                    b.a(stackTraceElementArr, this.f3184b, str, str2, "core_exception_monitor", (Map) null);
                }
            });
        } catch (Throwable unused) {
        }
    }

    private static void a(Map<String, String> map, c cVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (map != null) {
                for (String next : map.keySet()) {
                    jSONObject.put(next, map.get(next));
                }
                cVar.a("custom", (Object) jSONObject);
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void a(StackTraceElement[] stackTraceElementArr, int i, String str, String str2, String str3, Map map) {
        String str4;
        if (stackTraceElementArr != null) {
            try {
                if (stackTraceElementArr.length > i + 1) {
                    StackTraceElement stackTraceElement = stackTraceElementArr[i];
                    if (stackTraceElement != null) {
                        if (stackTraceElementArr.length <= 0) {
                            str4 = null;
                        } else {
                            StringBuilder sb = new StringBuilder();
                            while (i < stackTraceElementArr.length) {
                                com.apm.insight.l.m.a(stackTraceElementArr[i], sb);
                                i++;
                            }
                            str4 = sb.toString();
                        }
                        if (!TextUtils.isEmpty(str4)) {
                            c a2 = c.a(stackTraceElement, str4, str, Thread.currentThread().getName(), true, str2, str3);
                            a((Map<String, String>) null, a2);
                            f.a().a(CrashType.ENSURE, (a) a2);
                            g.a(a2);
                            com.apm.insight.a.b((Object) "[report] ".concat(String.valueOf(str)));
                        }
                    }
                }
            } catch (Throwable th) {
                com.apm.insight.a.b(th);
            }
        }
    }

    public final String a() {
        return this.a;
    }

    public final void a(String str) {
        this.a = str;
    }

    public final void a(JSONObject jSONObject) {
        this.f3181b = jSONObject;
    }

    public final void a(boolean z) {
        this.d = z;
    }

    public final void a(List<String> list) {
        this.h = list;
    }
}
