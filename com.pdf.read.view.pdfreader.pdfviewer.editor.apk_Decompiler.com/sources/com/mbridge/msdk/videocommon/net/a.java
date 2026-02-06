package com.mbridge.msdk.videocommon.net;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.d9;
import com.mbridge.msdk.foundation.same.net.utils.d;
import com.mbridge.msdk.foundation.same.net.wrapper.e;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.videocommon.setting.c;
import org.json.JSONException;
import org.json.JSONObject;

public class a {
    /* access modifiers changed from: private */
    public static final String a = "com.mbridge.msdk.videocommon.net.a";

    public void a(Context context, String str, String str2) {
        e eVar = new e();
        eVar.a("app_id", str);
        eVar.a("sign", SameMD5.getMD5(str + str2));
        try {
            com.mbridge.msdk.videocommon.setting.a d = com.mbridge.msdk.videocommon.setting.b.b().d();
            if (d == null) {
                eVar.a("vtag", "");
            } else {
                String j = d.j();
                if (TextUtils.isEmpty(j)) {
                    j = "";
                }
                eVar.a("vtag", j);
            }
        } catch (Throwable th) {
            o0.b(a, th.getMessage());
        }
        new b(context).get(1, d.h().T, eVar, (com.mbridge.msdk.foundation.same.net.b) new C0261a(str), "setting", (long) ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
        a(3, 2, "");
    }

    /* renamed from: com.mbridge.msdk.videocommon.net.a$a  reason: collision with other inner class name */
    public class C0261a extends com.mbridge.msdk.foundation.same.net.wrapper.d {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6252b;

        public C0261a(String str) {
            this.f6252b = str;
        }

        public void a(JSONObject jSONObject) {
            try {
                if (t0.a(jSONObject)) {
                    com.mbridge.msdk.videocommon.setting.b.b().b(false);
                    if (jSONObject.optInt("vtag_status", 0) == 1) {
                        String d = com.mbridge.msdk.videocommon.setting.b.b().d(this.f6252b);
                        if (!TextUtils.isEmpty(d)) {
                            jSONObject = h.b().a(new JSONObject(d), jSONObject);
                        }
                    }
                    try {
                        jSONObject.put("current_time", System.currentTimeMillis());
                        com.mbridge.msdk.videocommon.setting.b.b().f(this.f6252b, jSONObject.toString());
                    } catch (JSONException e) {
                        o0.b(a.a, e.getMessage());
                    }
                } else {
                    com.mbridge.msdk.videocommon.setting.b.b().f(this.f6252b);
                }
            } catch (Exception e2) {
                o0.b(a.a, e2.getMessage());
            } catch (Throwable th) {
                o0.b(a.a, th.getMessage());
                return;
            }
            a.this.a(1, 2, "");
        }

        public void a(String str) {
            com.mbridge.msdk.videocommon.setting.b.b().b(false);
            o0.b(a.a, str);
            a.this.a(2, 2, str);
        }
    }

    public void a(Context context, String str, String str2, String str3, c cVar) {
        e eVar = new e();
        eVar.a("app_id", str);
        eVar.a("sign", SameMD5.getMD5(str + str2));
        eVar.a("unit_ids", d9.i.d + str3 + d9.i.e);
        try {
            c d = com.mbridge.msdk.videocommon.setting.b.b().d(str, str3);
            if (d == null) {
                eVar.a("vtag", "");
            } else {
                String G = d.G();
                if (TextUtils.isEmpty(G)) {
                    G = "";
                }
                eVar.a("vtag", G);
            }
        } catch (Throwable th) {
            o0.b(a, th.getMessage());
        }
        b bVar = new b(str, cVar);
        bVar.setUnitId(str3);
        new b(context).get(1, d.h().T, eVar, (com.mbridge.msdk.foundation.same.net.b) bVar, "setting", (long) ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
        a(3, 3, "");
    }

    public class b extends com.mbridge.msdk.foundation.same.net.wrapper.d {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6253b;
        final /* synthetic */ c c;

        /* renamed from: com.mbridge.msdk.videocommon.net.a$b$a  reason: collision with other inner class name */
        public class C0262a implements Runnable {
            final /* synthetic */ JSONObject a;

            public C0262a(JSONObject jSONObject) {
                this.a = jSONObject;
            }

            public void run() {
                com.mbridge.msdk.videocommon.setting.b b2 = com.mbridge.msdk.videocommon.setting.b.b();
                b bVar = b.this;
                b2.a(bVar.f6253b, bVar.unitId, this.a.toString());
            }
        }

        public b(String str, c cVar) {
            this.f6253b = str;
            this.c = cVar;
        }

        public void a(JSONObject jSONObject) {
            try {
                com.mbridge.msdk.videocommon.setting.b.b().e(this.unitId);
            } catch (Exception e) {
                o0.b(a.a, e.getMessage());
            } catch (Throwable th) {
                o0.b(a.a, th.getMessage());
                return;
            }
            if (t0.a(jSONObject)) {
                if (jSONObject.optInt("vtag_status", 0) == 1) {
                    String b2 = com.mbridge.msdk.videocommon.setting.b.b().b(this.f6253b, this.unitId);
                    if (!TextUtils.isEmpty(b2)) {
                        try {
                            jSONObject = h.b().a(new JSONObject(b2), jSONObject);
                        } catch (Exception e2) {
                            o0.b(a.a, e2.getMessage());
                        }
                    }
                }
                if (com.mbridge.msdk.videocommon.setting.b.c(jSONObject.toString())) {
                    jSONObject.put("current_time", System.currentTimeMillis());
                    C0262a aVar = new C0262a(jSONObject);
                    if (com.mbridge.msdk.foundation.controller.d.a().e()) {
                        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(aVar);
                    } else {
                        aVar.run();
                    }
                    c cVar = this.c;
                    if (cVar != null) {
                        cVar.a("request success");
                    }
                } else {
                    c cVar2 = this.c;
                    if (cVar2 != null) {
                        cVar2.onFailed("data error");
                    }
                }
            } else {
                com.mbridge.msdk.videocommon.setting.b.b().g(this.f6253b, this.unitId);
            }
            a.this.a(1, 3, "");
        }

        public void a(String str) {
            try {
                com.mbridge.msdk.videocommon.setting.b.b().e(this.unitId);
            } catch (Exception e) {
                o0.b(a.a, e.getMessage());
            }
            if (!TextUtils.isEmpty(str)) {
                c cVar = this.c;
                if (cVar != null) {
                    cVar.onFailed(str);
                }
            } else {
                c cVar2 = this.c;
                if (cVar2 != null) {
                    cVar2.onFailed("request error");
                }
            }
            a.this.a(2, 3, str);
        }
    }

    /* access modifiers changed from: private */
    public void a(int i, int i2, String str) {
        try {
            com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("key", "2000112");
            eVar.a("st_net", Integer.valueOf(d.h().t));
            eVar.a("result", Integer.valueOf(i));
            eVar.a("type", Integer.valueOf(i2));
            eVar.a("url", d.h().s ? d.h().U : d.h().T);
            eVar.a("reason", str);
            cVar.a("2000112", eVar);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000112", cVar);
        } catch (Throwable th) {
            o0.b(a, th.getMessage());
        }
    }
}
