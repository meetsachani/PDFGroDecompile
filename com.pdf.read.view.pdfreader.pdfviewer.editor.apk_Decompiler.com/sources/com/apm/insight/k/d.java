package com.apm.insight.k;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.Npth;
import com.apm.insight.a;
import com.apm.insight.e;
import com.apm.insight.h.b;
import com.apm.insight.l.f;
import com.apm.insight.l.j;
import com.apm.insight.runtime.m;
import com.apm.insight.runtime.n;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public final class d {
    private static volatile d a;

    /* renamed from: b  reason: collision with root package name */
    private volatile Context f3202b;

    private d(Context context) {
        this.f3202b = context;
    }

    public static d a() {
        if (a == null) {
            a = new d(e.g());
        }
        return a;
    }

    public final void b(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() > 0) {
            try {
                String f = e.f();
                File file = new File(j.a(this.f3202b), j.c());
                f.a(file, file.getName(), f, jSONObject, e.b());
                if (e.a(f, jSONObject.toString()).a()) {
                    f.a(file);
                }
            } catch (Throwable th) {
                a.b(th);
            }
        }
    }

    public final void c(final JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() != 0) {
            m.a().a((Runnable) new Runnable() {
                public final void run() {
                    String c = e.c();
                    try {
                        jSONObject.put("upload_scene", "direct");
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    e.b(c, jSONObject.toString());
                }
            });
        }
    }

    public static boolean a(JSONObject jSONObject, File file, File file2) {
        try {
            return e.a(e.g(), jSONObject.toString(), file, file2, n.a(System.currentTimeMillis()), new File(b.a())).a();
        } catch (Throwable th) {
            a.b(th);
            return false;
        }
    }

    public final void a(JSONObject jSONObject, long j, boolean z) {
        File[] fileArr;
        if (jSONObject != null && jSONObject.length() > 0) {
            try {
                String c = e.c();
                int i = 0;
                File file = new File(j.a(this.f3202b), e.a(j, CrashType.ANR, false, false));
                f.a(file, file.getName(), c, jSONObject, e.b());
                if (!z) {
                    return;
                }
                if (!Npth.isStopUpload()) {
                    jSONObject.put("upload_scene", "direct");
                    jSONObject.put("crash_uuid", file.getName());
                    if (com.apm.insight.runtime.a.h()) {
                        HashMap<String, n.a> a2 = n.a(j, "anr_trace");
                        fileArr = new File[(a2.size() + 2)];
                        for (Map.Entry next : a2.entrySet()) {
                            if (!((String) next.getKey()).equals(com.apm.insight.l.a.b())) {
                                fileArr[i] = j.a(this.f3202b, ((n.a) next.getValue()).a);
                                i++;
                            }
                        }
                    } else {
                        fileArr = new File[2];
                    }
                    fileArr[fileArr.length - 1] = j.a(this.f3202b, e.f());
                    fileArr[fileArr.length - 2] = n.a(j);
                    if (e.a(c, jSONObject.toString(), fileArr).a()) {
                        f.a(file);
                        if (!Npth.hasCrash()) {
                            f.a(j.e(e.g()));
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final boolean a(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() > 0) {
            try {
                String c = e.c();
                File file = new File(j.a(this.f3202b), j.a(e.e()));
                f.a(file, file.getName(), c, jSONObject, e.a());
                jSONObject.put("upload_scene", "direct");
                if (!e.b(c, jSONObject.toString()).a()) {
                    return false;
                }
                f.a(file);
                return true;
            } catch (Throwable th) {
                a.b(th);
            }
        }
        return false;
    }
}
