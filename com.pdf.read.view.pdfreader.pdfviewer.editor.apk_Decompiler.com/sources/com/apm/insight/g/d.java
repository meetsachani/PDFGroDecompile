package com.apm.insight.g;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import com.apm.insight.CrashType;
import com.apm.insight.Npth;
import com.apm.insight.e;
import com.apm.insight.entity.a;
import com.apm.insight.l.f;
import com.apm.insight.l.j;
import com.apm.insight.l.m;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.a.b;
import com.apm.insight.runtime.a.c;
import com.apm.insight.runtime.h;
import com.itextpdf.text.pdf.PdfBoolean;
import java.io.File;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONObject;

public final class d implements c {
    /* access modifiers changed from: private */
    public Context a;

    public d(Context context) {
        this.a = context;
    }

    public final void a(long j, Thread thread, Throwable th, String str, String str2, boolean z) {
        final String str3 = str;
        final File file = new File(j.a(this.a), str3);
        a.a().a(file.getName());
        file.mkdirs();
        f.d(file);
        final boolean c = m.c(th);
        final Throwable th2 = th;
        final long j2 = j;
        final String str4 = str2;
        final boolean z2 = z;
        final Thread thread2 = thread;
        a a2 = com.apm.insight.runtime.a.f.a().a(CrashType.JAVA, (c.a) new c.a() {
            private long a = 0;

            public final a a(int i2, a aVar) {
                this.a = SystemClock.uptimeMillis();
                if (i2 == 0) {
                    aVar.a("data", (Object) m.a(th2));
                    aVar.a("isOOM", (Object) Boolean.valueOf(c));
                    aVar.a("isJava", (Object) 1);
                    aVar.a("crash_time", (Object) Long.valueOf(j2));
                    aVar.a("launch_mode", (Object) Integer.valueOf(b.b()));
                    aVar.a("launch_time", (Object) Long.valueOf(b.c()));
                    String str = str4;
                    if (str != null) {
                        aVar.a("crash_md5", (Object) str);
                        aVar.a("crash_md5", str4);
                        boolean z = z2;
                        if (z) {
                            aVar.a("has_ignore", String.valueOf(z));
                        }
                    }
                } else if (i2 == 1) {
                    Thread thread = thread2;
                    aVar.a("crash_thread_name", (Object) thread != null ? thread.getName() : "");
                    aVar.a("tid", (Object) Integer.valueOf(Process.myTid()));
                    boolean hasCrashWhenJavaCrash = Npth.hasCrashWhenJavaCrash();
                    String str2 = PdfBoolean.FALSE;
                    aVar.a("crash_after_crash", hasCrashWhenJavaCrash ? "true" : str2);
                    if (NativeImpl.e()) {
                        str2 = "true";
                    }
                    aVar.a("crash_after_native", str2);
                    a.a().a(thread2, th2, false, aVar);
                } else if (i2 == 2) {
                    if (c) {
                        com.apm.insight.l.a.a(d.this.a, aVar.c());
                    }
                    if (e.x()) {
                        JSONArray b2 = com.apm.insight.b.f.b().b();
                        long uptimeMillis = SystemClock.uptimeMillis();
                        JSONObject a2 = com.apm.insight.b.f.b().a(uptimeMillis).a();
                        JSONArray a3 = com.apm.insight.b.j.a(uptimeMillis);
                        aVar.a("history_message", (Object) b2);
                        aVar.a("current_message", (Object) a2);
                        aVar.a("pending_messages", (Object) a3);
                    }
                    aVar.a("disable_looper_monitor", String.valueOf(com.apm.insight.runtime.a.c()));
                    aVar.a("npth_force_apm_crash", String.valueOf(com.apm.insight.c.a.a()));
                } else if (i2 == 3) {
                    JSONObject b3 = m.b(Thread.currentThread().getName());
                    if (b3 != null) {
                        aVar.a("all_thread_stacks", (Object) b3);
                    }
                    aVar.a("logcat", (Object) h.a(e.f()));
                } else if (i2 != 4) {
                    if (i2 == 5) {
                        aVar.a("crash_uuid", (Object) str3);
                    }
                } else if (!c) {
                    com.apm.insight.l.a.a(d.this.a, aVar.c());
                }
                return aVar;
            }

            public final a b(int i2, a aVar) {
                try {
                    File file = file;
                    f.a(new File(file, file.getName() + "." + i2), aVar.c());
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                return aVar;
            }
        });
        long currentTimeMillis = System.currentTimeMillis() - j;
        try {
            a2.a("crash_type", "normal");
            a2.b("crash_cost", String.valueOf(currentTimeMillis));
            a2.a("crash_cost", String.valueOf(currentTimeMillis / 1000));
        } catch (Throwable th3) {
            com.apm.insight.c.a();
            com.apm.insight.runtime.j.a(th3, "NPTH_CATCH");
        }
    }
}
