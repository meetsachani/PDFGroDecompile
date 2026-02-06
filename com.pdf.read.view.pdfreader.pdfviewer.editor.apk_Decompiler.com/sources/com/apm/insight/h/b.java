package com.apm.insight.h;

import android.text.TextUtils;
import android.util.Log;
import com.apm.insight.c;
import com.apm.insight.e;
import com.apm.insight.l.f;
import com.apm.insight.l.j;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.m;
import com.apm.insight.runtime.n;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.ironsource.d9;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public final class b {
    /* access modifiers changed from: private */
    public static HashMap<String, String> a;

    /* renamed from: b  reason: collision with root package name */
    private Map<String, String> f3189b;

    public b(File file) {
        String a2;
        File c = j.c(file);
        if (c.exists() && c.length() != 0 && (a2 = NativeImpl.a(c.getAbsolutePath())) != null) {
            String[] split = a2.split("\n");
            this.f3189b = new HashMap();
            for (String split2 : split) {
                String[] split3 = split2.split(d9.i.f4696b);
                if (split3.length == 2) {
                    this.f3189b.put(split3[0], split3[1]);
                }
            }
        }
    }

    public static String a(String str) {
        return e.g().getFilesDir() + "/apminsight/selflib/lib" + str + ".so";
    }

    public static void b(final String str) {
        m.a().a((Runnable) new Runnable() {
            private boolean a = false;

            public final void run() {
                String str;
                b.b();
                if (!b.c(str)) {
                    n.a("updateSo", str);
                    File file = new File(b.a(str));
                    file.getParentFile().mkdirs();
                    if (file.exists()) {
                        file.delete();
                    }
                    String str2 = "doUnpackLibrary: " + str;
                    if (e.i().isDebugMode()) {
                        Log.w("npth", str2);
                    }
                    try {
                        str = c.a(e.g(), str, file);
                    } catch (Throwable th) {
                        n.a("updateSoError", str);
                        c.a();
                        com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                        str = null;
                    }
                    if (str == null) {
                        b.a.put(file.getName(), "2008-20250701130429");
                        try {
                            f.a(new File(e.g().getFilesDir() + "/apminsight/selflib/" + str + ".ver"), "2008-20250701130429", false);
                        } catch (Throwable unused) {
                        }
                        n.a("updateSoSuccess", str);
                    } else if (!this.a) {
                        this.a = true;
                        n.a("updateSoPostRetry", str);
                        m.a().a((Runnable) this, 3000);
                    } else {
                        n.a("updateSoFailed", str);
                    }
                }
            }
        });
    }

    public final boolean d() {
        Map<String, String> map = this.f3189b;
        return map != null && !map.isEmpty() && !TextUtils.isEmpty(this.f3189b.get("process_name")) && !TextUtils.isEmpty(this.f3189b.get("crash_thread_name")) && !TextUtils.isEmpty(this.f3189b.get("pid")) && !TextUtils.isEmpty(this.f3189b.get("tid")) && !TextUtils.isEmpty(this.f3189b.get("start_time")) && !TextUtils.isEmpty(this.f3189b.get("crash_time")) && !TextUtils.isEmpty(this.f3189b.get("signal_line"));
    }

    public final String e() {
        return this.f3189b.get("signal_line");
    }

    public final Map<String, String> f() {
        return this.f3189b;
    }

    public static String a() {
        return e.g().getFilesDir() + "/apminsight/selflib/";
    }

    public static /* synthetic */ void b() {
        if (a == null) {
            a = new HashMap<>();
            File file = new File(e.g().getFilesDir(), "/apminsight/selflib/");
            String[] list = file.list();
            if (list != null) {
                for (String str : list) {
                    if (str.endsWith(".ver")) {
                        try {
                            a.put(C0810OooO0o.SJowARcXwM(4, 0, str), f.a(file.getAbsolutePath() + RemoteSettings.FORWARD_SLASH_STRING + str, "\n"));
                        } catch (Throwable th) {
                            c.a();
                            com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                        }
                    } else if (!str.endsWith(".so")) {
                        f.a(new File(file, str));
                    }
                }
            }
        }
    }

    public static /* synthetic */ boolean c(String str) {
        if ("2008-20250701130429".equals(a.get(str)) && new File(a(str)).exists()) {
            return true;
        }
        return false;
    }
}
