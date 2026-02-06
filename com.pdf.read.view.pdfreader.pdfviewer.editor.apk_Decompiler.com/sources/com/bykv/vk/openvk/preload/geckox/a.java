package com.bykv.vk.openvk.preload.geckox;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.b.d;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.CheckRequestBodyModel;
import com.bykv.vk.openvk.preload.geckox.statistic.b;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import org.json.JSONObject;

public final class a {
    /* access modifiers changed from: private */
    public com.bykv.vk.openvk.preload.falconx.a.a a = new com.bykv.vk.openvk.preload.falconx.a.a();

    /* renamed from: b  reason: collision with root package name */
    private Queue<String> f4029b = new LinkedBlockingQueue();
    /* access modifiers changed from: private */
    public b c;
    /* access modifiers changed from: private */
    public File d;

    private a(b bVar) {
        new ArrayList();
        this.c = bVar;
        File n = bVar.n();
        this.d = n;
        n.mkdirs();
        b.a(this, this.c);
    }

    public static /* synthetic */ void d(a aVar) {
        new ArrayList().addAll(aVar.c.e());
        try {
            String a2 = com.bykv.vk.openvk.preload.geckox.c.b.a().b().a((Object) new com.bykv.vk.openvk.preload.geckox.a.a());
            if (aVar.c.p() != null && aVar.c.p().a()) {
                aVar.c.p();
            } else if (aVar.f4029b.size() < 10) {
                aVar.f4029b.add(a2);
            }
        } catch (Throwable unused) {
        }
    }

    public static a a(b bVar) {
        List<String> e = bVar.e();
        if (e == null || e.isEmpty()) {
            throw new IllegalArgumentException("access key empty");
        }
        bVar.a();
        return new a(bVar);
    }

    private boolean b(Map<String, List<CheckRequestBodyModel.TargetChannel>> map) {
        if (map != null && !map.isEmpty()) {
            List<String> e = this.c.e();
            for (Map.Entry next : map.entrySet()) {
                boolean z = false;
                for (String equals : e) {
                    if (TextUtils.equals(equals, (CharSequence) next.getKey())) {
                        z = true;
                    }
                }
                if (!z) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean a() {
        List<String> d2 = this.c.d();
        List<String> e = this.c.e();
        if (d2 == null || d2.isEmpty() || e == null || e.isEmpty()) {
            return false;
        }
        for (String next : e) {
            boolean z = false;
            for (String equals : d2) {
                if (TextUtils.equals(next, equals)) {
                    z = true;
                }
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    public final void a(Class<? extends d<?, ?>> cls, com.bykv.vk.openvk.preload.b.b.a aVar) {
        this.a.a(cls, aVar);
    }

    public final void a(Map<String, List<CheckRequestBodyModel.TargetChannel>> map) {
        if (TextUtils.isEmpty("default")) {
            throw new IllegalArgumentException("groupType == null");
        } else if (!a()) {
            throw new IllegalArgumentException("deployments keys not in local keys");
        } else if (b(map)) {
            final Map<String, List<CheckRequestBodyModel.TargetChannel>> map2 = map;
            b.h().execute(new Runnable("default", (com.bykv.vk.openvk.preload.geckox.e.a) null, (Map) null) {
                public final void run() {
                    com.bykv.vk.openvk.preload.geckox.a.a.b bVar;
                    JSONObject f;
                    GeckoLogger.d("gecko-debug-tag", "start check update...", "default");
                    if (a.this.c.b() != null) {
                        bVar = a.this.c.b().a();
                        bVar.a(a.this.c.b(), a.this.c.n(), a.this.c.e());
                    } else {
                        bVar = null;
                    }
                    try {
                        a.this.c.a(new JSONObject());
                        GeckoLogger.d("gecko-debug-tag", "update finished", com.bykv.vk.openvk.preload.geckox.h.a.a(null, a.this.d, a.this.c, a.this.a, null, map2, "default").a("default"));
                        if (bVar != null) {
                            bVar.a();
                        }
                        JSONObject f2 = a.this.c.f();
                        if (f2 == null) {
                            f2 = new JSONObject();
                        }
                        try {
                            f2.put("download_duration", SystemClock.elapsedRealtime() - a.this.c.s());
                        } catch (Throwable unused) {
                        }
                        a.this.c.q().upload("download_gecko_end", f2);
                        GeckoLogger.d("gecko-debug-tag", "all channel update finished");
                    } catch (Exception e2) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("success", false);
                        jSONObject.put("msg", e2.toString());
                        jSONObject.put("code", 2);
                        a.this.c.a(jSONObject);
                    } catch (Throwable unused2) {
                    }
                    a.d(a.this);
                    a.this.c.q().upload("download_gecko_end", r3);
                    GeckoLogger.d("gecko-debug-tag", "all channel update finished");
                    a.d(a.this);
                    a.this.c.q().upload("download_gecko_end", f);
                    GeckoLogger.d("gecko-debug-tag", "all channel update finished");
                    throw th;
                    try {
                        GeckoLogger.w("gecko-debug-tag", "Gecko update failed:", e2);
                        if (bVar != null) {
                            bVar.a();
                        }
                        JSONObject f3 = a.this.c.f();
                        if (f3 == null) {
                            f3 = new JSONObject();
                        }
                        f3.put("download_duration", SystemClock.elapsedRealtime() - a.this.c.s());
                        a.this.c.q().upload("download_gecko_end", f3);
                        GeckoLogger.d("gecko-debug-tag", "all channel update finished");
                        a.d(a.this);
                    } catch (Throwable unused3) {
                    }
                }
            });
        } else {
            throw new IllegalArgumentException("target keys not in deployments keys");
        }
    }
}
