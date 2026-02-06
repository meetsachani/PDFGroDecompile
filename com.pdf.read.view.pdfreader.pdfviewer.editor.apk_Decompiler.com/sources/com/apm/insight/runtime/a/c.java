package com.apm.insight.runtime.a;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import com.apm.insight.AttachUserData;
import com.apm.insight.CrashType;
import com.apm.insight.ICommonParams;
import com.apm.insight.e;
import com.apm.insight.l.n;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public abstract class c {
    protected CrashType a;

    /* renamed from: b  reason: collision with root package name */
    protected Context f3231b;
    private ICommonParams c = e.a().c();
    private b d;
    private d e;

    public interface a {
        com.apm.insight.entity.a a(int i, com.apm.insight.entity.a aVar);

        com.apm.insight.entity.a b(int i, com.apm.insight.entity.a aVar);
    }

    public c(CrashType crashType, Context context, b bVar, d dVar) {
        this.a = crashType;
        this.f3231b = context;
        this.d = bVar;
        this.e = dVar;
    }

    public int a() {
        return 6;
    }

    public boolean b() {
        return true;
    }

    public boolean c() {
        return true;
    }

    private com.apm.insight.entity.a b(com.apm.insight.entity.a aVar) {
        aVar.a(e.q(), e.r());
        if (e.n()) {
            aVar.a("is_mp", (Object) 1);
        }
        try {
            aVar.a(this.c.getPluginInfo());
        } catch (Throwable unused) {
        }
        aVar.b((Map<Integer, String>) e.p());
        e.g();
        aVar.a("process_name", (Object) com.apm.insight.l.a.b());
        return aVar;
    }

    private com.apm.insight.entity.a c(com.apm.insight.entity.a aVar) {
        b bVar;
        if (!com.apm.insight.l.a.b(e.g())) {
            aVar.a("remote_process", (Object) 1);
        }
        aVar.a("pid", (Object) Integer.valueOf(Process.myPid()));
        aVar.a(e.j());
        if (b() && (bVar = this.d) != null) {
            aVar.a(bVar);
        }
        try {
            aVar.a(this.c.getPatchInfo());
        } catch (Throwable unused) {
        }
        String k = e.k();
        if (k != null) {
            aVar.a("business", (Object) k);
        }
        aVar.a("is_background", (Object) Boolean.valueOf(!com.apm.insight.l.a.a()));
        return aVar;
    }

    public com.apm.insight.entity.a a(com.apm.insight.entity.a aVar) {
        return aVar;
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x001a */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0020 A[SYNTHETIC, Splitter:B:13:0x0020] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0039 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.apm.insight.entity.a a(com.apm.insight.entity.a r8, com.apm.insight.runtime.a.c.a r9, boolean r10) {
        /*
            r7 = this;
            if (r8 != 0) goto L_0x0007
            com.apm.insight.entity.a r8 = new com.apm.insight.entity.a
            r8.<init>()
        L_0x0007:
            r0 = 0
            r1 = r0
            r0 = r8
        L_0x000a:
            int r2 = r7.a()
            if (r1 >= r2) goto L_0x0052
            long r2 = android.os.SystemClock.uptimeMillis()
            if (r9 == 0) goto L_0x001a
            com.apm.insight.entity.a r0 = r9.a(r1, r0)     // Catch:{ all -> 0x001a }
        L_0x001a:
            com.apm.insight.entity.a r0 = r7.a(r1, r0)     // Catch:{ all -> 0x001e }
        L_0x001e:
            if (r9 == 0) goto L_0x0039
            r7.a()     // Catch:{ all -> 0x0027 }
            com.apm.insight.entity.a r0 = r9.b(r1, r0)     // Catch:{ all -> 0x0027 }
        L_0x0027:
            if (r10 == 0) goto L_0x0039
            if (r1 == 0) goto L_0x0033
            org.json.JSONObject r0 = r0.c()
            r8.c((org.json.JSONObject) r0)
            goto L_0x0034
        L_0x0033:
            r8 = r0
        L_0x0034:
            com.apm.insight.entity.a r0 = new com.apm.insight.entity.a
            r0.<init>()
        L_0x0039:
            java.lang.String r4 = "step_cost_"
            java.lang.String r5 = java.lang.String.valueOf(r1)
            java.lang.String r4 = r4.concat(r5)
            long r5 = android.os.SystemClock.uptimeMillis()
            long r5 = r5 - r2
            java.lang.String r2 = java.lang.String.valueOf(r5)
            r8.b((java.lang.String) r4, (java.lang.String) r2)
            int r1 = r1 + 1
            goto L_0x000a
        L_0x0052:
            com.apm.insight.entity.a r8 = r7.a(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.runtime.a.c.a(com.apm.insight.entity.a, com.apm.insight.runtime.a.c$a, boolean):com.apm.insight.entity.a");
    }

    public com.apm.insight.entity.a a(int i, com.apm.insight.entity.a aVar) {
        if (aVar == null) {
            aVar = new com.apm.insight.entity.a();
        }
        if (i != 0) {
            int i2 = 0;
            if (i == 1) {
                c(aVar);
                List<AttachUserData> a2 = e.b().a(this.a);
                HashMap hashMap = new HashMap();
                JSONObject optJSONObject = aVar.c().optJSONObject("custom");
                if (optJSONObject == null) {
                    optJSONObject = new JSONObject();
                    aVar.a("custom", (Object) optJSONObject);
                }
                if (a2 != null) {
                    for (int i3 = 0; i3 < a2.size(); i3++) {
                        try {
                            AttachUserData attachUserData = a2.get(i3);
                            long uptimeMillis = SystemClock.uptimeMillis();
                            com.apm.insight.entity.a.a(optJSONObject, attachUserData.getUserData(this.a));
                            hashMap.put("custom_cost_" + attachUserData.getClass().getName() + "_" + hashMap.size(), Long.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
                        } catch (Throwable th) {
                            com.apm.insight.entity.a.a(optJSONObject, th);
                        }
                    }
                }
                try {
                    optJSONObject.put("fd_count", com.apm.insight.a.f());
                } catch (Throwable unused) {
                }
                List<AttachUserData> b2 = e.b().b(this.a);
                if (b2 != null) {
                    JSONObject optJSONObject2 = aVar.c().optJSONObject("custom_long");
                    if (optJSONObject2 == null) {
                        optJSONObject2 = new JSONObject();
                        aVar.a("custom_long", (Object) optJSONObject2);
                    }
                    while (i2 < b2.size()) {
                        try {
                            AttachUserData attachUserData2 = b2.get(i2);
                            long uptimeMillis2 = SystemClock.uptimeMillis();
                            com.apm.insight.entity.a.a(optJSONObject2, attachUserData2.getUserData(this.a));
                            hashMap.put("custom_cost_" + attachUserData2.getClass().getName() + "_" + hashMap.size(), Long.valueOf(SystemClock.uptimeMillis() - uptimeMillis2));
                        } catch (Throwable th2) {
                            com.apm.insight.entity.a.a(optJSONObject2, th2);
                        }
                        i2++;
                    }
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    try {
                        optJSONObject.put((String) entry.getKey(), entry.getValue());
                    } catch (Throwable unused2) {
                    }
                }
            } else if (i == 2) {
                d dVar = this.e;
                if (dVar != null) {
                    i2 = dVar.a();
                }
                aVar.a("battery", (Object) Integer.valueOf(i2));
                aVar.c((Map<? extends String, ? extends String>) e.b().a());
            } else if (i == 5 && c()) {
                aVar.b(n.a());
            }
        } else {
            b(aVar);
        }
        return aVar;
    }
}
