package com.mbridge.msdk.foundation.same.report.crashreport;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.tools.o0;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.util.List;
import org.json.JSONObject;

public class e implements Thread.UncaughtExceptionHandler {
    private static volatile e d;
    private final String a = "CrashHandlerUtil";

    /* renamed from: b  reason: collision with root package name */
    private Thread.UncaughtExceptionHandler f5596b;
    private final WeakReference<Context> c;

    private e(Context context) {
        this.c = new WeakReference<>(context);
    }

    public static e a(Context context) {
        if (d == null) {
            synchronized (e.class) {
                try {
                    if (d == null) {
                        d = new e(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    private void b(Thread thread, Throwable th) {
        try {
            List<String> a2 = b.a();
            StackTraceElement[] stackTrace = th.getStackTrace();
            StringBuilder sb = new StringBuilder();
            String str = th.getClass() + ": " + th.getMessage();
            sb.append(str);
            sb.append("\n");
            boolean a3 = a(a2, str);
            int i = 0;
            for (int i2 = 0; i2 < stackTrace.length; i2++) {
                String stackTraceElement = stackTrace[i2].toString();
                if (a(a2, stackTraceElement)) {
                    a3 = true;
                    if (i2 == 0) {
                        i = 1;
                    }
                }
                sb.append(stackTraceElement);
                sb.append("\n");
            }
            if (a3) {
                if (sb.length() >= 1) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key", "2000052");
                    jSONObject.put("crash_first_index_from_mtg", i);
                    JSONObject a4 = a(String.valueOf(System.currentTimeMillis()));
                    a4.put("crashinfo", sb.toString());
                    jSONObject.put("exception", a4);
                    if (jSONObject.length() > 0) {
                        d.b().a(jSONObject);
                    }
                    Thread.sleep(500);
                    return;
                }
            }
            a(thread, th);
        } catch (InterruptedException e) {
            o0.b("CrashHandlerUtil", e.getMessage());
        } catch (Throwable th2) {
            a(thread, th);
            o0.b("CrashHandlerUtil", th2.getMessage());
        }
    }

    public void uncaughtException(Thread thread, Throwable th) {
        if (th != null) {
            try {
                b(thread, th);
            } catch (Throwable th2) {
                o0.b("CrashHandlerUtil", th2.getMessage());
            }
        }
        a(thread, th);
    }

    public void a() {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        this.f5596b = defaultUncaughtExceptionHandler;
        if (!(defaultUncaughtExceptionHandler instanceof e)) {
            Thread.setDefaultUncaughtExceptionHandler(this);
        }
    }

    public JSONObject a(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.c.get() == null) {
                return jSONObject;
            }
            float f = (float) ((((double) Runtime.getRuntime().totalMemory()) * 1.0d) / 1048576.0d);
            jSONObject.put("max_memory", String.valueOf((float) ((((double) Runtime.getRuntime().maxMemory()) * 1.0d) / 1048576.0d)));
            jSONObject.put("memoryby_app", String.valueOf(f));
            jSONObject.put("remaining_memory", (double) ((float) ((((double) Runtime.getRuntime().freeMemory()) * 1.0d) / 1048576.0d)));
            jSONObject.put("crashtime", str);
            return jSONObject;
        } catch (Throwable th) {
            o0.b("CrashHandlerUtil", th.getMessage());
            return jSONObject;
        }
    }

    private boolean a(List<String> list, String str) {
        if (list != null && !list.isEmpty() && !TextUtils.isEmpty(str)) {
            for (String contains : list) {
                if (str.contains(contains)) {
                    return true;
                }
            }
        }
        return false;
    }

    private void a(Thread thread, Throwable th) {
        try {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f5596b;
            if (uncaughtExceptionHandler == null) {
                Process.killProcess(Process.myPid());
                System.exit(1);
            } else if (!(uncaughtExceptionHandler instanceof e)) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        } catch (Throwable th2) {
            o0.b("CrashHandlerUtil", th2.getMessage());
        }
    }
}
