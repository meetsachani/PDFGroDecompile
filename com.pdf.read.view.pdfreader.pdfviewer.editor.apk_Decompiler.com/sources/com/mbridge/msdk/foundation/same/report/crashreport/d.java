package com.mbridge.msdk.foundation.same.report.crashreport;

import android.text.TextUtils;
import com.google.android.gms.common.internal.AccountType;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.report.c;
import com.mbridge.msdk.foundation.same.report.f;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.tracker.e;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONException;
import org.json.JSONObject;

public class d {
    /* access modifiers changed from: private */
    public static long a;

    public static final class a implements a {

        /* renamed from: com.mbridge.msdk.foundation.same.report.crashreport.d$a$a  reason: collision with other inner class name */
        public class C0178a implements Runnable {
            final /* synthetic */ String a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ StackTraceElement[] f5595b;

            public C0178a(String str, StackTraceElement[] stackTraceElementArr) {
                this.a = str;
                this.f5595b = stackTraceElementArr;
            }

            public void run() {
                a.c(this.a, this.f5595b);
            }
        }

        /* access modifiers changed from: private */
        public static void c(String str, StackTraceElement[] stackTraceElementArr) {
            try {
                d.b(str, stackTraceElementArr);
            } catch (Exception e) {
                o0.b("AnrMonitorManager", "handler anr failed", e);
            }
        }

        public void a() {
        }

        public void a(String str, StackTraceElement[] stackTraceElementArr) {
            if (MBridgeConstans.DEBUG) {
                C5436HISPj7KHQ7.OooO("onAnrHappened: ", str, "AnrMonitorManager");
            }
            if (!d.b(str)) {
                o0.a("AnrMonitorManager", "onAnrHappened: can track false");
                return;
            }
            long unused = d.a = System.currentTimeMillis();
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new C0178a(str, stackTraceElementArr));
        }
    }

    public static String b(StackTraceElement[] stackTraceElementArr) {
        if (!(stackTraceElementArr == null || stackTraceElementArr.length == 0)) {
            try {
                StringBuilder sb = new StringBuilder();
                for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                    if (stackTraceElement != null) {
                        sb.append(stackTraceElement.toString());
                        sb.append("\r\n");
                    }
                }
                return sb.toString();
            } catch (Exception unused) {
            }
        }
        return "";
    }

    private static JSONObject c(String str) throws JSONException {
        JSONObject a2 = b.a(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(System.currentTimeMillis())));
        a2.put("crashinfo", str);
        return a2;
    }

    private static boolean d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains(MBridgeConstans.APPLICATION_STACK_COM_ANDROID) || str.contains(AccountType.GOOGLE) || str.contains("java.lang") || str.contains(MBridgeConstans.APPLICATION_STACK_ANDROID_OS) || str.contains(MBridgeConstans.APPLICATION_STACK_ANDROID_APP);
    }

    public static String a(StackTraceElement[] stackTraceElementArr) {
        return c(stackTraceElementArr) ? "1" : "0";
    }

    public static boolean c(StackTraceElement[] stackTraceElementArr) {
        if (!(stackTraceElementArr == null || stackTraceElementArr.length == 0)) {
            try {
                ArrayList arrayList = new ArrayList();
                for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                    if (stackTraceElement != null) {
                        if (!TextUtils.isEmpty(stackTraceElement.toString())) {
                            String stackTraceElement2 = stackTraceElement.toString();
                            if (!d(stackTraceElement2)) {
                                arrayList.add(stackTraceElement2);
                            }
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    return false;
                }
                return b((String) arrayList.get(0));
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("AnrMonitorManager", "isMBridgeFirst exception", e);
                }
            }
        }
        return false;
    }

    private static int a() {
        try {
            int b2 = q0.a().b("anr_check_timeout", 5000);
            if (b2 <= 0) {
                return 5000;
            }
            return b2;
        } catch (Exception e) {
            o0.b("AnrMonitorManager", "get anr check timeout failed", e);
            return 5000;
        }
    }

    /* access modifiers changed from: private */
    public static void b(String str, StackTraceElement[] stackTraceElementArr) throws JSONException {
        try {
            JSONObject c = c(str);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("exception", c.toString());
            jSONObject.put("crash_first_index_from_mtg", a(stackTraceElementArr));
            e eVar = new e("m_anr_report");
            eVar.a(jSONObject);
            eVar.a(c.d());
            eVar.b(0);
            eVar.a(1);
            f.a().b().c(eVar);
        } catch (JSONException e) {
            o0.b("AnrMonitorManager", "reportANRByEventLibrary anr failed", e);
        }
    }

    public static void c() {
        if (!b()) {
            o0.a("AnrMonitorManager", "anr monitor is not available");
            return;
        }
        try {
            c.a().a(a(), new a()).start();
        } catch (Exception e) {
            o0.b("AnrMonitorManager", "start anr monitor failed", e);
        }
    }

    /* access modifiers changed from: private */
    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            for (String next : b.a()) {
                if (!TextUtils.isEmpty(next)) {
                    if (str.contains(next)) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    private static boolean b() {
        try {
            return q0.a().a("anr_monitor_available", false);
        } catch (Exception e) {
            o0.b("AnrMonitorManager", "get anr monitor available failed", e);
            return false;
        }
    }
}
