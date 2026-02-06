package com.mbridge.msdk.videocommon.setting;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.same.report.j;
import com.mbridge.msdk.foundation.tools.o0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import org.json.JSONArray;
import org.json.JSONObject;

public class b {
    private static ConcurrentHashMap<String, c> c = new ConcurrentHashMap<>();
    public static a d = null;
    private static volatile b e;
    private volatile boolean a = false;

    /* renamed from: b  reason: collision with root package name */
    private CopyOnWriteArrayList<String> f6256b = new CopyOnWriteArrayList<>();

    public class a implements H5DownLoadManager.ZipDownloadListener {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6257b;

        public a(String str, String str2) {
            this.a = str;
            this.f6257b = str2;
        }

        public void onFailed(String str, String str2) {
            j.a(c.m().d(), this.a, this.f6257b, 2, str2);
        }

        public void onSuccess(String str, String str2, boolean z) {
            j.a(c.m().d(), this.a, this.f6257b, 1, "");
        }
    }

    private b() {
    }

    public static b b() {
        if (e == null) {
            synchronized (b.class) {
                try {
                    if (e == null) {
                        e = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return e;
    }

    public void a(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                this.f6256b.add(str);
            }
        } catch (Exception unused) {
        }
    }

    public a c() {
        a aVar = d;
        if (aVar != null) {
            return aVar;
        }
        com.mbridge.msdk.foundation.buffer.sharedperference.a b2 = com.mbridge.msdk.foundation.buffer.sharedperference.a.b();
        String a2 = b2.a("reward_" + c.m().b());
        if (!TextUtils.isEmpty(a2)) {
            a a3 = a.a(a2);
            if (!a(a3)) {
                return a3;
            }
            e(c.m().b(), c.m().c());
            return a();
        }
        e(c.m().b(), c.m().c());
        return a();
    }

    public String d(String str) {
        return com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(C0810OooO0o.OooO0o("reward_", str));
    }

    public void e(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                this.f6256b.remove(str);
            }
        } catch (Exception unused) {
        }
    }

    public void f(String str, String str2) {
        com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(C0810OooO0o.OooO0o("reward_", str), str2);
        d = a.a(str2);
    }

    public void g(String str, String str2) {
        try {
            String a2 = com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("reward_" + str + "_" + str2);
            if (!TextUtils.isEmpty(a2)) {
                JSONObject jSONObject = new JSONObject(a2);
                jSONObject.put("current_time", System.currentTimeMillis());
                a(str, str2, jSONObject.toString());
            }
        } catch (Throwable th) {
            o0.b("RewardSettingManager", th.getMessage());
        }
    }

    public void a(String str, String str2, String str3, com.mbridge.msdk.videocommon.net.c cVar) {
        try {
            if (!TextUtils.isEmpty(str3)) {
                if (!this.f6256b.contains(str3)) {
                    a(str3);
                    new com.mbridge.msdk.videocommon.net.a().a(c.m().d(), str, str2, str3, cVar);
                    return;
                }
            }
            o0.a("test_reward_unit_setting", "unitID: " + str3 + " is requesting");
        } catch (Exception unused) {
        }
    }

    public void e(String str, String str2) {
        if (!this.a) {
            this.a = true;
            new com.mbridge.msdk.videocommon.net.a().a(c.m().d(), str, str2);
        }
    }

    public void b(String str) {
        if (!TextUtils.isEmpty(str)) {
            String c2 = b().a(c.m().b(), str, false).c();
            if (!TextUtils.isEmpty(c2) && TextUtils.isEmpty(H5DownLoadManager.getInstance().getH5ResAddress(c2))) {
                a(c2, str);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.mbridge.msdk.videocommon.setting.c a(java.lang.String r5, java.lang.String r6, boolean r7) {
        /*
            r4 = this;
            java.lang.String r0 = "reward_"
            java.lang.String r1 = "_"
            java.lang.String r0 = oOOO0O0O.o000ooo0.OooOOO0.OooO0O0(r0, r5, r1, r6)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mbridge.msdk.videocommon.setting.c> r1 = c
            boolean r1 = r1.containsKey(r0)
            r2 = 0
            if (r1 == 0) goto L_0x002e
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mbridge.msdk.videocommon.setting.c> r7 = c     // Catch:{ Exception -> 0x001e }
            java.lang.Object r7 = r7.get(r0)     // Catch:{ Exception -> 0x001e }
            com.mbridge.msdk.videocommon.setting.c r7 = (com.mbridge.msdk.videocommon.setting.c) r7     // Catch:{ Exception -> 0x001e }
            boolean r0 = r4.a((com.mbridge.msdk.videocommon.setting.c) r7)     // Catch:{ Exception -> 0x001f }
            goto L_0x0020
        L_0x001e:
            r7 = r2
        L_0x001f:
            r0 = 0
        L_0x0020:
            if (r0 == 0) goto L_0x002d
            com.mbridge.msdk.foundation.controller.c r0 = com.mbridge.msdk.foundation.controller.c.m()
            java.lang.String r0 = r0.c()
            r4.a(r5, r0, r6, r2)
        L_0x002d:
            return r7
        L_0x002e:
            com.mbridge.msdk.foundation.buffer.sharedperference.a r1 = com.mbridge.msdk.foundation.buffer.sharedperference.a.b()
            java.lang.String r1 = r1.a(r0)
            com.mbridge.msdk.videocommon.setting.c r1 = com.mbridge.msdk.videocommon.setting.c.a((java.lang.String) r1)
            boolean r3 = r4.a((com.mbridge.msdk.videocommon.setting.c) r1)
            if (r3 == 0) goto L_0x0053
            if (r1 != 0) goto L_0x0052
            com.mbridge.msdk.foundation.controller.c r0 = com.mbridge.msdk.foundation.controller.c.m()
            java.lang.String r0 = r0.c()
            r4.a(r5, r0, r6, r2)
            com.mbridge.msdk.videocommon.setting.c r5 = r4.a((boolean) r7)
            return r5
        L_0x0052:
            return r1
        L_0x0053:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mbridge.msdk.videocommon.setting.c> r5 = c
            r5.put(r0, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.setting.b.a(java.lang.String, java.lang.String, boolean):com.mbridge.msdk.videocommon.setting.c");
    }

    public c d(String str, String str2) {
        String OooO0O0 = OooOOO0.OooO0O0("reward_", str, "_", str2);
        if (c.containsKey(OooO0O0)) {
            return c.get(OooO0O0);
        }
        c a2 = c.a(com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(OooO0O0));
        if (a2 != null) {
            c.put(OooO0O0, a2);
        }
        return a2;
    }

    public void f(String str) {
        try {
            com.mbridge.msdk.foundation.buffer.sharedperference.a b2 = com.mbridge.msdk.foundation.buffer.sharedperference.a.b();
            String a2 = b2.a("reward_" + str);
            if (!TextUtils.isEmpty(a2)) {
                JSONObject jSONObject = new JSONObject(a2);
                jSONObject.put("current_time", System.currentTimeMillis());
                f(str, jSONObject.toString());
            }
        } catch (Throwable th) {
            o0.b("RewardSettingManager", th.getMessage());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.mbridge.msdk.videocommon.setting.c c(java.lang.String r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r0 = "reward_"
            java.lang.String r1 = "_"
            java.lang.String r0 = oOOO0O0O.o000ooo0.OooOOO0.OooO0O0(r0, r5, r1, r6)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mbridge.msdk.videocommon.setting.c> r1 = c
            boolean r1 = r1.containsKey(r0)
            r2 = 0
            if (r1 == 0) goto L_0x002e
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mbridge.msdk.videocommon.setting.c> r1 = c     // Catch:{ Exception -> 0x001e }
            java.lang.Object r0 = r1.get(r0)     // Catch:{ Exception -> 0x001e }
            com.mbridge.msdk.videocommon.setting.c r0 = (com.mbridge.msdk.videocommon.setting.c) r0     // Catch:{ Exception -> 0x001e }
            boolean r1 = r4.a((com.mbridge.msdk.videocommon.setting.c) r0)     // Catch:{ Exception -> 0x001f }
            goto L_0x0020
        L_0x001e:
            r0 = r2
        L_0x001f:
            r1 = 0
        L_0x0020:
            if (r1 == 0) goto L_0x002d
            com.mbridge.msdk.foundation.controller.c r1 = com.mbridge.msdk.foundation.controller.c.m()
            java.lang.String r1 = r1.c()
            r4.a(r5, r1, r6, r2)
        L_0x002d:
            return r0
        L_0x002e:
            com.mbridge.msdk.foundation.buffer.sharedperference.a r1 = com.mbridge.msdk.foundation.buffer.sharedperference.a.b()
            java.lang.String r1 = r1.a(r0)
            com.mbridge.msdk.videocommon.setting.c r1 = com.mbridge.msdk.videocommon.setting.c.a((java.lang.String) r1)
            boolean r3 = r4.a((com.mbridge.msdk.videocommon.setting.c) r1)
            if (r3 == 0) goto L_0x004c
            com.mbridge.msdk.foundation.controller.c r0 = com.mbridge.msdk.foundation.controller.c.m()
            java.lang.String r0 = r0.c()
            r4.a(r5, r0, r6, r2)
            return r2
        L_0x004c:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mbridge.msdk.videocommon.setting.c> r5 = c
            r5.put(r0, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.setting.b.c(java.lang.String, java.lang.String):com.mbridge.msdk.videocommon.setting.c");
    }

    public void b(boolean z) {
        this.a = z;
    }

    public String b(String str, String str2) {
        return com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(OooOOO0.OooO0O0("reward_", str, "_", str2));
    }

    public a d() {
        String str = "reward_" + c.m().b();
        if (d == null) {
            String a2 = com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(str);
            if (!TextUtils.isEmpty(a2)) {
                a a3 = a.a(a2);
                if (a3 != null) {
                    d = a3;
                }
                return a3;
            }
        }
        return d;
    }

    public boolean a(a aVar) {
        if (aVar == null) {
            return true;
        }
        return aVar.b() + aVar.d() <= System.currentTimeMillis();
    }

    public static boolean c(String str) {
        JSONArray optJSONArray;
        try {
            if (!TextUtils.isEmpty(str) && (optJSONArray = new JSONObject(str).optJSONArray("unitSetting")) != null) {
                String optString = optJSONArray.optJSONObject(0).optString("unitId");
                if (optJSONArray.length() <= 0 || TextUtils.isEmpty(optString)) {
                    return false;
                }
                return true;
            }
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public final a a() {
        a aVar = new a();
        HashMap hashMap = new HashMap(5);
        hashMap.put("1", 1000);
        hashMap.put("9", 1000);
        hashMap.put("8", 1000);
        HashMap hashMap2 = new HashMap(3);
        hashMap2.put("1", new com.mbridge.msdk.videocommon.entity.c("Virtual Item", 1));
        aVar.a((Map<String, Integer>) hashMap);
        aVar.b((Map<String, com.mbridge.msdk.videocommon.entity.c>) hashMap2);
        aVar.c(43200);
        aVar.e(5400);
        aVar.d(3600);
        aVar.b(3600);
        aVar.f(5);
        aVar.a(1);
        return aVar;
    }

    private final boolean a(c cVar) {
        a c2 = c();
        if (c2 == null || cVar == null) {
            return true;
        }
        return cVar.j() + c2.h() <= System.currentTimeMillis();
    }

    public void a(String str, String str2, String str3) {
        String OooO0O0 = OooOOO0.OooO0O0("reward_", str, "_", str2);
        com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(OooO0O0, str3);
        c a2 = c.a(str3);
        c.put(OooO0O0, a2);
        if (!com.mbridge.msdk.util.b.a() && !TextUtils.isEmpty(a2.c())) {
            a(a2.c(), str2);
        }
    }

    private void a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            j.a(c.m().d(), str, str2, 2, C0810OooO0o.OooO0o("alert url is exception ,url:", str));
        } else {
            H5DownLoadManager.getInstance().downloadH5Res(new com.mbridge.msdk.foundation.same.report.metrics.c(true), str, new a(str, str2));
        }
    }

    public c a(boolean z) {
        c cVar = new c();
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new com.mbridge.msdk.videocommon.entity.b(1, 30, (com.mbridge.msdk.videocommon.entity.a) null));
            cVar.a((List<com.mbridge.msdk.videocommon.entity.b>) arrayList);
            cVar.b(1);
            cVar.e(1);
            cVar.E(1);
            cVar.h(1);
            cVar.u(1);
            cVar.n(1);
            cVar.D(3);
            cVar.C(80);
            cVar.y(100);
            cVar.i(0);
            cVar.o(2);
            cVar.G(-1);
            cVar.p(70);
            cVar.H(2);
            if (z) {
                cVar.I(5);
            } else {
                cVar.I(-1);
            }
            cVar.m(0);
            cVar.A(0);
            cVar.k(1);
            cVar.B(1);
            cVar.f(3);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(4);
            arrayList2.add(6);
            cVar.a((ArrayList<Integer>) arrayList2);
            cVar.q(1);
            cVar.F(1);
            cVar.r(60);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return cVar;
    }
}
