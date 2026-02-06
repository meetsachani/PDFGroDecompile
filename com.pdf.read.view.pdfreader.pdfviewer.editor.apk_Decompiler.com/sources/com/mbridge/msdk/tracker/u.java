package com.mbridge.msdk.tracker;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.HashMap;
import org.json.JSONObject;

public class u {
    private static volatile u g;
    private m a;

    /* renamed from: b  reason: collision with root package name */
    private x f6039b;
    private volatile boolean c = false;
    private int d = 30000;
    private final HashMap<String, String> e = new HashMap<>();
    Handler f = new a(Looper.getMainLooper());

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 1) {
                try {
                    u.this.b();
                    u.this.f.removeMessages(1);
                    u.this.d();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private u() {
    }

    /* access modifiers changed from: private */
    public void d() {
        try {
            this.f.sendEmptyMessageDelayed(1, (long) this.d);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void b() {
        m[] b2 = m.b();
        if (b2.length != 0) {
            try {
                for (m mVar : b2) {
                    String f2 = mVar.f();
                    if (!"monitor".equals(f2)) {
                        String d2 = mVar.d();
                        long[] e2 = mVar.e();
                        long j = e2[1];
                        if (j != 0) {
                            long j2 = e2[0];
                            if (this.e.containsKey(f2)) {
                                if ((j2 + "").equals(this.e.get(f2))) {
                                }
                            }
                            this.e.put(f2, j2 + "");
                            if (this.a != null) {
                                try {
                                    e eVar = new e("event_lib_monitor");
                                    eVar.a(1);
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("key", "m_report_rate");
                                    jSONObject.put("task_name", f2);
                                    jSONObject.put("task_count", j);
                                    jSONObject.put("task_session_id", d2);
                                    jSONObject.put("task_ts", j2);
                                    eVar.a(jSONObject);
                                    this.a.d(eVar);
                                } catch (Exception e3) {
                                    e3.printStackTrace();
                                }
                            }
                        }
                    }
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
    }

    public synchronized void c() {
        if (!this.c) {
            this.c = true;
            d();
        }
    }

    public void a(Context context, x xVar, int i, JSONObject jSONObject) {
        this.f6039b = xVar;
        this.d = i;
        m a2 = m.a("monitor", context, xVar);
        this.a = a2;
        if (a2 != null) {
            a2.a(jSONObject);
            this.a.h();
        }
        c();
    }

    public static u a() {
        if (g == null) {
            synchronized (u.class) {
                try {
                    if (g == null) {
                        g = new u();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return g;
    }
}
