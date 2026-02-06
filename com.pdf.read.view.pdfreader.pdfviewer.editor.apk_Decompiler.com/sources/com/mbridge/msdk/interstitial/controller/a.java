package com.mbridge.msdk.interstitial.controller;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.inmobi.commons.core.configs.CrashConfig;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.out.InterstitialListener;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.j;
import com.mbridge.msdk.setting.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class a {
    public static String o;
    public static Map<String, Integer> p = new HashMap();
    public static Map<String, Integer> q = new HashMap();
    public static Map<String, d> r = new HashMap();
    /* access modifiers changed from: private */
    public String a = "InterstitialController";

    /* renamed from: b  reason: collision with root package name */
    private Context f5664b;
    private String c;
    private String d;
    private String e;
    /* access modifiers changed from: private */
    public MBridgeIds f;
    /* access modifiers changed from: private */
    public Handler g;
    private l h;
    /* access modifiers changed from: private */
    public InterstitialListener i;
    public boolean j = false;
    /* access modifiers changed from: private */
    public String k = "";
    /* access modifiers changed from: private */
    public String l = "";
    private String m = "";
    private boolean n = false;

    /* renamed from: com.mbridge.msdk.interstitial.controller.a$a  reason: collision with other inner class name */
    public class C0185a extends Handler {
        public C0185a(Looper looper) {
            super(looper);
        }

        public void handleMessage(Message message) {
            if (message != null) {
                int i = message.what;
                if (i != 1) {
                    String str = "can't show because unknow error";
                    String str2 = "";
                    if (i != 2) {
                        if (i == 3) {
                            a aVar = a.this;
                            aVar.j = true;
                            if (aVar.i != null) {
                                a.this.i.onInterstitialShowSuccess(a.this.f);
                            }
                        } else if (i != 4) {
                            if (i != 6) {
                                if (i == 7) {
                                    a aVar2 = a.this;
                                    aVar2.j = false;
                                    if (aVar2.i != null) {
                                        a.this.i.onInterstitialClosed(a.this.f);
                                    }
                                }
                            } else if (a.this.i != null) {
                                a.this.i.onInterstitialAdClick(a.this.f);
                            }
                        } else if (a.this.i != null) {
                            Object obj = message.obj;
                            if (obj != null && (obj instanceof String)) {
                                str2 = (String) obj;
                            }
                            if (!TextUtils.isEmpty(str2)) {
                                str = str2;
                            }
                            a.this.i.onInterstitialShowFail(a.this.f, str);
                        }
                    } else if (a.this.i != null) {
                        Object obj2 = message.obj;
                        if (obj2 != null && (obj2 instanceof String)) {
                            str2 = (String) obj2;
                        }
                        if (!TextUtils.isEmpty(str2)) {
                            str = str2;
                        }
                        a.this.i.onInterstitialLoadFail(a.this.f, str);
                    }
                } else if (a.this.i != null) {
                    a.this.i.onInterstitialLoadSuccess(a.this.f);
                }
            }
        }
    }

    public class b {
        private com.mbridge.msdk.interstitial.adapter.a a;

        /* renamed from: b  reason: collision with root package name */
        private c f5665b;

        public b(com.mbridge.msdk.interstitial.adapter.a aVar, c cVar) {
            this.a = aVar;
            this.f5665b = cVar;
        }

        public void a(boolean z, String str) {
            try {
                com.mbridge.msdk.interstitial.adapter.a aVar = this.a;
                if (aVar != null) {
                    aVar.a((b) null);
                    this.a = null;
                }
                if (this.f5665b != null) {
                    if (a.this.g != null) {
                        a.this.g.removeCallbacks(this.f5665b);
                    }
                    if (z) {
                        if (a.this.i != null) {
                            a.this.c(str);
                        }
                    } else if (a.this.i != null) {
                        a.this.b(str);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public void b(boolean z, String str) {
            try {
                String unused = a.this.k = str;
                try {
                    ArrayList arrayList = new ArrayList();
                    com.mbridge.msdk.interstitial.adapter.a aVar = this.a;
                    if (!(aVar == null || aVar.d() == null)) {
                        arrayList.add(this.a.d());
                    }
                    String unused2 = a.this.l = com.mbridge.msdk.foundation.same.c.b((List<CampaignEx>) arrayList);
                } catch (Exception e) {
                    o0.b(a.this.a, e.getMessage());
                }
                if (this.f5665b != null) {
                    if (a.this.g != null) {
                        a.this.g.removeCallbacks(this.f5665b);
                    }
                    if (z) {
                        a.this.b(false);
                    } else if (a.this.i != null) {
                        a.this.h();
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public class c implements Runnable {
        private com.mbridge.msdk.interstitial.adapter.a a;

        public c(com.mbridge.msdk.interstitial.adapter.a aVar) {
            this.a = aVar;
        }

        public void run() {
            try {
                com.mbridge.msdk.interstitial.adapter.a aVar = this.a;
                if (aVar != null) {
                    if (aVar.f()) {
                        a.this.c("load timeout");
                    } else if (a.this.i != null) {
                        a.this.b("load timeout");
                    }
                    this.a.a((b) null);
                    this.a = null;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public a() {
        try {
            c();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    public void h() {
        Handler handler = this.g;
        if (handler != null) {
            handler.sendEmptyMessage(1);
        }
    }

    /* access modifiers changed from: private */
    public void i() {
        Handler handler = this.g;
        if (handler != null) {
            handler.sendEmptyMessage(3);
        }
    }

    public void g() {
        try {
            new j().a(this.f5664b, (String) null, (String) null, this.c);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void j() {
        try {
            if (this.f5664b == null) {
                c("context is null");
            } else if (TextUtils.isEmpty(this.c)) {
                c("unitid is null");
            } else if (!this.n) {
                c("init error");
            } else {
                e();
                b(true);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            c("can't show because unknow error");
        }
    }

    public class d {
        public d() {
        }

        public void a(String str) {
            try {
                a.this.c(str);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public void b() {
            try {
                if (a.this.g != null) {
                    a.this.g.sendEmptyMessage(7);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public void c() {
            try {
                a.this.i();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public void a() {
            try {
                if (a.this.g != null) {
                    a.this.g.sendEmptyMessage(6);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void e() {
        try {
            g();
            l e2 = h.b().e(com.mbridge.msdk.foundation.controller.c.m().b(), this.c);
            this.h = e2;
            if (e2 == null) {
                this.h = l.h(this.c);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public void f() {
        try {
            if (this.f5664b == null) {
                b("context is null");
            } else if (TextUtils.isEmpty(this.c)) {
                b("unitid is null");
            } else if (!this.n) {
                b("init error");
            } else {
                e();
                d();
                a(false);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            b("can't show because unknow error");
        }
    }

    private void c() {
        try {
            this.g = new C0185a(Looper.getMainLooper());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void d() {
        try {
            l lVar = this.h;
            if (lVar != null) {
                int e2 = lVar.e();
                int y = this.h.y();
                if (e2 <= 0) {
                    e2 = 1;
                }
                if (y <= 0) {
                    y = 1;
                }
                int i2 = y * e2;
                if (q != null && !TextUtils.isEmpty(this.c)) {
                    q.put(this.c, Integer.valueOf(i2));
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public String b() {
        if (this.j) {
            return this.m;
        }
        return this.k;
    }

    public static void a(String str, int i2) {
        try {
            if (p != null && !TextUtils.isEmpty(str)) {
                p.put(str, Integer.valueOf(i2));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    public void c(String str) {
        try {
            if (this.g != null) {
                Message obtain = Message.obtain();
                obtain.obj = str;
                obtain.what = 4;
                this.g.sendMessage(obtain);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    public void b(boolean z) {
        try {
            CampaignEx d2 = new com.mbridge.msdk.interstitial.adapter.a(this.f5664b, this.c, this.d, this.e, true).d();
            if (d2 != null) {
                a(d2);
            } else if (z) {
                a(true);
            } else {
                c("no ads available can show");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            if (this.i != null) {
                c("can't show because unknow error");
            }
        }
    }

    public static int a(String str) {
        Map<String, Integer> map;
        Integer num;
        try {
            if (TextUtils.isEmpty(str) || (map = p) == null || !map.containsKey(str) || (num = p.get(str)) == null) {
                return 0;
            }
            return num.intValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public void a(InterstitialListener interstitialListener) {
        this.i = interstitialListener;
    }

    public boolean a(Context context, Map<String, Object> map) {
        try {
            this.n = false;
            if (!(map == null || context == null || !map.containsKey(MBridgeConstans.PROPERTIES_UNIT_ID))) {
                if (map.get(MBridgeConstans.PROPERTIES_UNIT_ID) instanceof String) {
                    if (map.containsKey(MBridgeConstans.PROPERTIES_API_REUQEST_CATEGORY) && (map.get(MBridgeConstans.PROPERTIES_API_REUQEST_CATEGORY) instanceof String)) {
                        this.e = (String) map.get(MBridgeConstans.PROPERTIES_API_REUQEST_CATEGORY);
                    }
                    this.c = (String) map.get(MBridgeConstans.PROPERTIES_UNIT_ID);
                    this.f5664b = context;
                    if (map.containsKey(MBridgeConstans.PLACEMENT_ID) && map.get(MBridgeConstans.PLACEMENT_ID) != null) {
                        this.d = (String) map.get(MBridgeConstans.PLACEMENT_ID);
                    }
                    this.f = new MBridgeIds(this.d, this.c);
                    this.n = true;
                    return this.n;
                }
            }
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            this.n = false;
        }
    }

    /* access modifiers changed from: private */
    public void b(String str) {
        try {
            if (this.g != null) {
                Message obtain = Message.obtain();
                obtain.obj = str;
                obtain.what = 2;
                this.g.sendMessage(obtain);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public String a() {
        return this.l;
    }

    public void a(boolean z) {
        try {
            com.mbridge.msdk.interstitial.adapter.a aVar = new com.mbridge.msdk.interstitial.adapter.a(this.f5664b, this.c, this.d, this.e, z);
            c cVar = new c(aVar);
            aVar.a(new b(aVar, cVar));
            Handler handler = this.g;
            if (handler != null) {
                handler.postDelayed(cVar, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
            }
            aVar.j();
        } catch (Exception e2) {
            e2.printStackTrace();
            if (!z) {
                b("can't show because unknow error");
            }
        }
    }

    private void a(CampaignEx campaignEx) {
        d dVar = new d();
        if (r != null && !TextUtils.isEmpty(this.c)) {
            r.put(this.c, dVar);
        }
        Intent intent = new Intent(this.f5664b, MBInterstitialActivity.class);
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        if (!TextUtils.isEmpty(this.c)) {
            intent.putExtra("unitId", this.c);
        }
        if (campaignEx != null) {
            this.m = campaignEx.getRequestId();
            intent.putExtra("campaign", campaignEx);
        }
        Context context = this.f5664b;
        if (context != null) {
            context.startActivity(intent);
        }
    }
}
