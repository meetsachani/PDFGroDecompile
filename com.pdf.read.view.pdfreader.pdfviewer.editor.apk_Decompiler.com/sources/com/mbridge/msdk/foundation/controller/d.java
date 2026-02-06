package com.mbridge.msdk.foundation.controller;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.MBridgeSDK;
import com.mbridge.msdk.foundation.controller.a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.same.report.h;
import com.mbridge.msdk.foundation.tools.FastKV;
import com.mbridge.msdk.foundation.tools.f;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.interstitialvideo.out.MBInterstitialVideoHandler;
import com.mbridge.msdk.out.MBRewardVideoHandler;
import com.mbridge.msdk.out.MBridgeSDKFactory;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.j;
import java.util.List;
import java.util.Map;

public class d {
    private static volatile d l;
    private int a;

    /* renamed from: b  reason: collision with root package name */
    private Map<String, Object> f5529b;
    private FastKV c;
    private boolean d = false;
    /* access modifiers changed from: private */
    public String e;
    /* access modifiers changed from: private */
    public String f;
    private String g;
    /* access modifiers changed from: private */
    public Context h;
    private String i;
    private com.mbridge.msdk.preload.a j;
    private String k;

    public class a implements Runnable {
        final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        public void run() {
            k0.h(this.a);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        public void run() {
            Looper.prepare();
            d.this.g();
            d.this.d();
            Looper.loop();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        public void run() {
            d dVar = d.this;
            dVar.a(dVar.e);
            new h(d.this.h).a();
        }
    }

    /* renamed from: com.mbridge.msdk.foundation.controller.d$d  reason: collision with other inner class name */
    public class C0170d implements a.e {
        public C0170d() {
        }
    }

    public class e implements Runnable {
        final /* synthetic */ String a;

        public e(String str) {
            this.a = str;
        }

        public void run() {
            try {
                Thread.sleep(350);
            } catch (InterruptedException e) {
                o0.b("SDKController", e.getMessage());
            }
            new j().b(d.this.h, this.a, d.this.f);
        }
    }

    private d() {
    }

    /* access modifiers changed from: private */
    public void g() {
        Class<com.mbridge.msdk.timer.b> cls = com.mbridge.msdk.timer.b.class;
        try {
            cls.getDeclaredMethod("start", (Class[]) null).invoke(cls.getMethod("getInstance", (Class[]) null).invoke((Object) null, (Object[]) null), (Object[]) null);
        } catch (Throwable th) {
            o0.b("SDKController", th.getMessage(), th);
        }
    }

    public boolean e() {
        return true;
    }

    public void f() {
    }

    private void c() {
        c.m().b(this.h);
        c.m().e(this.e);
        c.m().f(this.f);
        c.m().d(this.k);
        c.m().b(this.g);
        c.m().c((a.e) new C0170d());
        try {
            com.mbridge.msdk.foundation.same.net.utils.d.h().j();
        } catch (Throwable th) {
            o0.b("SDKController", th.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void d() {
        List<com.mbridge.msdk.foundation.entity.a> g2;
        MBInterstitialVideoHandler newInstance;
        try {
            g d2 = com.mbridge.msdk.setting.h.b().d(c.m().b());
            if (d2 != null && (g2 = d2.g()) != null && g2.size() > 0) {
                for (com.mbridge.msdk.foundation.entity.a next : g2) {
                    Class<String> cls = String.class;
                    if (next.a() == 287) {
                        Class<MBInterstitialVideoHandler> cls2 = MBInterstitialVideoHandler.class;
                        if (!(this.h == null || (newInstance = cls2.getConstructor(new Class[]{cls, cls}).newInstance(new Object[]{"", next.b()})) == null)) {
                            cls2.getMethod("loadFormSelfFilling", (Class[]) null).invoke(newInstance, (Object[]) null);
                        }
                    } else if (next.a() == 94) {
                        Class<MBRewardVideoHandler> cls3 = MBRewardVideoHandler.class;
                        MBRewardVideoHandler newInstance2 = cls3.getConstructor(new Class[]{cls, cls}).newInstance(new Object[]{"", next.b()});
                        if (newInstance2 != null) {
                            cls3.getMethod("loadFormSelfFilling", (Class[]) null).invoke(newInstance2, (Object[]) null);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            o0.b("SDKController", th.getMessage());
        }
    }

    public void b() {
        a(this.h.getApplicationContext());
        try {
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new b());
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new c());
            com.mbridge.msdk.foundation.same.report.j.b();
        } catch (Exception unused) {
            o0.b("SDKController", "get app setting failed");
        }
        this.d = true;
    }

    public static d a() {
        if (l == null) {
            synchronized (d.class) {
                try {
                    if (l == null) {
                        l = new d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return l;
    }

    public void b(String str) {
        if (this.j == null) {
            this.j = new com.mbridge.msdk.preload.a();
        }
        try {
            Map<String, Object> map = this.f5529b;
            if (map != null && map.size() > 0 && this.f5529b.containsKey(MBridgeConstans.PROPERTIES_LAYOUT_TYPE)) {
                int intValue = ((Integer) this.f5529b.get(MBridgeConstans.PROPERTIES_LAYOUT_TYPE)).intValue();
                if (intValue == 0) {
                    this.j.a(this.f5529b, this.a);
                } else if (1 == intValue) {
                    this.j.a(this.f5529b);
                } else if (2 == intValue) {
                    this.j.b(this.f5529b);
                } else {
                    o0.b("SDKController", "unknow layout type in preload");
                }
            }
        } catch (Exception e2) {
            o0.b("SDKController", e2.getMessage());
        }
    }

    public void a(Map map, Context context) {
        Object obj;
        if (context != null) {
            if (!TextUtils.isEmpty(MBridgeConstans.DEVELOPER_CUSTOM_PACKAGE)) {
                c.m().c(MBridgeConstans.DEVELOPER_CUSTOM_PACKAGE);
            } else if (map.containsKey(MBridgeConstans.KEY_MBRIDGE_CUSTOM_PACKAGE_NAME) && (obj = map.get(MBridgeConstans.KEY_MBRIDGE_CUSTOM_PACKAGE_NAME)) != null) {
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    c.m().c(str);
                }
            }
            if (map != null) {
                if (map.containsKey(MBridgeConstans.ID_MBRIDGE_APPID)) {
                    this.e = (String) map.get(MBridgeConstans.ID_MBRIDGE_APPID);
                }
                if (map.containsKey(MBridgeConstans.ID_MBRIDGE_APPKEY)) {
                    this.f = (String) map.get(MBridgeConstans.ID_MBRIDGE_APPKEY);
                }
                if (map.containsKey(MBridgeConstans.ID_MBRIDGE_WX_APPID)) {
                    this.k = (String) map.get(MBridgeConstans.ID_MBRIDGE_WX_APPID);
                }
                if (map.containsKey(MBridgeConstans.PACKAGE_NAME_MANIFEST)) {
                    this.g = (String) map.get(MBridgeConstans.PACKAGE_NAME_MANIFEST);
                }
                if (map.containsKey(MBridgeConstans.ID_MBRIDGE_STARTUPCRASH)) {
                    this.i = (String) map.get(MBridgeConstans.ID_MBRIDGE_STARTUPCRASH);
                }
            }
            this.h = context.getApplicationContext();
            c();
            if (!this.d) {
                b();
                k0.l(context);
                long x0 = (long) com.mbridge.msdk.setting.h.b().b(this.e).x0();
                if (x0 != 1300) {
                    new Handler(Looper.getMainLooper()).postDelayed(new a(context), x0);
                }
            }
        }
    }

    private void a(Context context) {
        String str;
        try {
            if (e()) {
                if (this.c == null) {
                    this.c = new FastKV.Builder(com.mbridge.msdk.foundation.same.directory.e.b(com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_700_CONFIG), i0.a("H+tU+FeXHM==")).build();
                }
            }
        } catch (Exception unused) {
            this.c = null;
        } catch (Throwable th) {
            o0.b("SDKController", th.getMessage(), th);
            return;
        }
        FastKV fastKV = this.c;
        String str2 = "";
        if (fastKV != null) {
            String string = fastKV.getString(i0.a("H+tU+bfPhM=="), str2);
            String string2 = this.c.getString(i0.a("H+tU+Fz8"), str2);
            if (TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.V) && TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.g)) {
                com.mbridge.msdk.foundation.same.a.V = com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);
                com.mbridge.msdk.foundation.same.a.g = com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(a.q);
            }
            if (!TextUtils.isEmpty(string) || !TextUtils.isEmpty(string2)) {
                com.mbridge.msdk.foundation.same.a.V = string;
                com.mbridge.msdk.foundation.same.a.g = string2;
                com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, com.mbridge.msdk.foundation.same.a.V);
                com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(a.q, com.mbridge.msdk.foundation.same.a.g);
            } else if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.V) || !TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.g)) {
                this.c.putString(i0.a("H+tU+bfPhM=="), com.mbridge.msdk.foundation.same.a.V);
                this.c.putString(i0.a("H+tU+Fz8"), com.mbridge.msdk.foundation.same.a.g);
            }
        } else {
            SharedPreferences sharedPreferences = context.getSharedPreferences(i0.a("H+tU+FeXHM=="), 0);
            if (sharedPreferences != null) {
                String string3 = sharedPreferences.getString(i0.a("H+tU+bfPhM=="), str2);
                String string4 = sharedPreferences.getString(i0.a("H+tU+Fz8"), str2);
                str2 = string3;
                str = string4;
            } else {
                str = str2;
            }
            if (TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.V) && TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.g)) {
                com.mbridge.msdk.foundation.same.a.V = com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);
                com.mbridge.msdk.foundation.same.a.g = com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(a.q);
            }
            if (!TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str)) {
                com.mbridge.msdk.foundation.same.a.V = str2;
                com.mbridge.msdk.foundation.same.a.g = str;
                com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, com.mbridge.msdk.foundation.same.a.V);
                com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(a.q, com.mbridge.msdk.foundation.same.a.g);
            } else if ((!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.V) || !TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.g)) && sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putString(i0.a("H+tU+bfPhM=="), com.mbridge.msdk.foundation.same.a.V);
                edit.putString(i0.a("H+tU+Fz8"), com.mbridge.msdk.foundation.same.a.g);
                edit.apply();
            }
        }
    }

    /* access modifiers changed from: private */
    public void a(String str) {
        if (com.mbridge.msdk.setting.h.b() != null) {
            com.mbridge.msdk.setting.h b2 = com.mbridge.msdk.setting.h.b();
            if (b2 != null) {
                g d2 = b2.d(str);
                if (d2 != null) {
                    MBridgeConstans.OMID_JS_SERVICE_URL = d2.U();
                    MBridgeConstans.OMID_JS_H5_URL = d2.T();
                    if (!TextUtils.isEmpty(d2.u())) {
                        com.mbridge.msdk.foundation.same.net.utils.d.h().i = d2.u();
                        com.mbridge.msdk.foundation.same.net.utils.d.h().e();
                    }
                    if (!TextUtils.isEmpty(d2.v())) {
                        com.mbridge.msdk.foundation.same.net.utils.d.h().m = d2.v();
                        com.mbridge.msdk.foundation.same.net.utils.d.h().f();
                    }
                } else {
                    MBridgeConstans.OMID_JS_SERVICE_URL = com.mbridge.msdk.setting.net.b.f5844b;
                    MBridgeConstans.OMID_JS_H5_URL = com.mbridge.msdk.setting.net.b.a;
                }
            }
            if (com.mbridge.msdk.setting.h.b().f(str) && com.mbridge.msdk.setting.h.b().a(str, 1, (String) null)) {
                if (com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("is_first_init", 0) == 0) {
                    try {
                        com.mbridge.msdk.foundation.buffer.sharedperference.a.b().b("is_first_init", 1);
                        if (TextUtils.isEmpty(f.d())) {
                            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new e(str));
                        } else {
                            new j().b(this.h, str, this.f);
                        }
                    } catch (Throwable unused) {
                        new j().b(this.h, str, this.f);
                    }
                } else {
                    new j().b(this.h, str, this.f);
                }
            }
        }
    }

    public void a(Map<String, Object> map, int i2) {
        if (MBridgeSDKFactory.getMBridgeSDK().getStatus() != MBridgeSDK.PLUGIN_LOAD_STATUS.COMPLETED) {
            o0.b("SDKController", "preloaad failed,sdk do not inited");
            return;
        }
        this.f5529b = map;
        this.a = i2;
        String b2 = c.m().b();
        if (map != null) {
            b(b2);
        }
    }
}
