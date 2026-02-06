package com.mbridge.msdk.interstitial.adapter;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.inmobi.commons.core.configs.CrashConfig;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.j;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.c;
import com.mbridge.msdk.foundation.same.net.wrapper.e;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.interstitial.controller.a;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.l;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

public class a {
    /* access modifiers changed from: private */
    public Context a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public String f5659b;
    private String c;
    private int d;
    /* access modifiers changed from: private */
    public boolean e;
    private int f;
    private String g;
    /* access modifiers changed from: private */
    public a.b h;
    private l i;
    private Handler j;

    /* renamed from: com.mbridge.msdk.interstitial.adapter.a$a  reason: collision with other inner class name */
    public class C0184a extends Handler {
        public C0184a(Looper looper) {
            super(looper);
        }

        public void handleMessage(Message message) {
            Object obj;
            Object obj2;
            try {
                int i = message.what;
                if (i != 3) {
                    if (i == 4) {
                        if (a.this.h != null && (obj2 = message.obj) != null && (obj2 instanceof String)) {
                            a.this.h.a(a.this.e, (String) obj2);
                        }
                    }
                } else if (a.this.h != null && (obj = message.obj) != null && (obj instanceof String)) {
                    a.this.h.b(a.this.e, (String) obj);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public class b extends com.mbridge.msdk.interstitial.request.b {
        public b() {
        }

        public void a(CampaignUnit campaignUnit) {
            try {
                a.this.a(campaignUnit);
            } catch (Exception e) {
                e.printStackTrace();
                a.this.b("can't show because unknow error");
                a.this.m();
            }
        }

        public void b(int i, String str) {
            o0.b("IntersAdapter", str);
            a.this.b(str);
            a.this.m();
        }
    }

    public class c extends c.a {
        final /* synthetic */ CampaignEx a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f5661b;

        public c(CampaignEx campaignEx, Context context, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
            this.a = campaignEx;
            this.f5661b = context;
        }

        public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a(str, cVar, this.a, this.f5661b, (com.mbridge.msdk.foundation.same.report.metrics.callback.a) null);
        }
    }

    public class d implements Runnable {
        final /* synthetic */ List a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List f5662b;

        public d(List list, List list2) {
            this.a = list;
            this.f5662b = list2;
        }

        public void run() {
            List list = this.a;
            if (list == null || list.size() <= 0) {
                a.this.b("no ads available");
            } else {
                a aVar = a.this;
                aVar.a(aVar.f5659b, (List<CampaignEx>) a.this.a((List<CampaignEx>) this.a));
                CampaignEx campaignEx = (CampaignEx) this.a.get(0);
                a.this.c(campaignEx != null ? campaignEx.getRequestId() : "");
            }
            j.a((f) g.a(a.this.a)).a();
            List list2 = this.f5662b;
            if (list2 != null && list2.size() > 0) {
                a.this.c((List<CampaignEx>) this.f5662b);
            }
        }
    }

    public a(Context context, String str, String str2, String str3, boolean z) {
        this.a = context;
        this.f5659b = str;
        this.c = str2;
        this.g = str3;
        this.e = z;
        l e2 = h.b().e(com.mbridge.msdk.foundation.controller.c.m().b(), str);
        this.i = e2;
        if (e2 == null) {
            this.i = l.h(this.f5659b);
        }
        i();
    }

    private int g() {
        try {
            Map<String, Integer> map = com.mbridge.msdk.interstitial.controller.a.q;
            int intValue = (TextUtils.isEmpty(this.f5659b) || map == null || !map.containsKey(this.f5659b)) ? 1 : map.get(this.f5659b).intValue();
            if (intValue <= 0) {
                return 1;
            }
            return intValue;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 1;
        }
    }

    private String h() {
        try {
            if (!TextUtils.isEmpty(com.mbridge.msdk.interstitial.controller.a.o)) {
                return com.mbridge.msdk.interstitial.controller.a.o;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return "";
    }

    private void i() {
        this.j = new C0184a(Looper.getMainLooper());
    }

    private e l() {
        String b2 = com.mbridge.msdk.foundation.controller.c.m().b();
        String md5 = SameMD5.getMD5(com.mbridge.msdk.foundation.controller.c.m().b() + com.mbridge.msdk.foundation.controller.c.m().c());
        int i2 = this.e ? 3 : 2;
        int i3 = 1;
        this.f = 1;
        if (this.i.e() > 0) {
            this.f = this.i.e();
        }
        if (this.i.f() > 0) {
            i3 = this.i.f();
        }
        String a2 = com.mbridge.msdk.foundation.same.buffer.b.a(this.f5659b, "interstitial");
        this.d = b();
        String h2 = h();
        if (TextUtils.isEmpty(this.g)) {
            this.g = "0";
        }
        e eVar = new e();
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "app_id", b2);
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, MBridgeConstans.PROPERTIES_UNIT_ID, this.f5659b);
        if (!TextUtils.isEmpty(this.c)) {
            com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, MBridgeConstans.PLACEMENT_ID, this.c);
        }
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "sign", md5);
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "category", this.g);
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "req_type", i2 + "");
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "ad_num", i3 + "");
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "tnum", this.f + "");
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "only_impression", "1");
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "ping_mode", "1");
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, e.g, a2);
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, e.h, c());
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, CampaignEx.JSON_KEY_AD_SOURCE_ID, "1");
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, e.i, h2);
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "ad_type", "279");
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "offset", this.d + "");
        return eVar;
    }

    /* access modifiers changed from: private */
    public void m() {
        try {
            if (!TextUtils.isEmpty(this.f5659b)) {
                com.mbridge.msdk.interstitial.controller.a.a(this.f5659b, 0);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void n() {
        try {
            this.d += this.f;
            if (this.d > g()) {
                this.d = 0;
            }
            if (!TextUtils.isEmpty(this.f5659b)) {
                com.mbridge.msdk.interstitial.controller.a.a(this.f5659b, this.d);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public boolean f() {
        return this.e;
    }

    public void j() {
        if (this.a == null) {
            b("context is null");
        } else if (TextUtils.isEmpty(this.f5659b)) {
            b("unitid is null");
        } else {
            l lVar = this.i;
            if (lVar == null) {
                b("unitSetting is null please call load");
            } else if (lVar.f() <= 0) {
                b("controller don't request ad");
            } else {
                a();
                List<CampaignEx> e2 = e();
                if (e2 == null || e2.size() <= 0) {
                    k();
                    return;
                }
                CampaignEx campaignEx = e2.get(0);
                c(campaignEx != null ? campaignEx.getRequestId() : "");
            }
        }
    }

    public void k() {
        try {
            if (this.a == null) {
                b("context is null");
            } else if (TextUtils.isEmpty(this.f5659b)) {
                b("unitid is null");
            } else if (this.i == null) {
                b("unitSetting is null please call load");
            } else {
                e l = l();
                if (l == null) {
                    b("request parameter is null");
                    return;
                }
                String d2 = t0.d(this.f5659b);
                if (!TextUtils.isEmpty(d2)) {
                    l.a(com.mbridge.msdk.foundation.same.report.j.f5602b, d2);
                }
                com.mbridge.msdk.interstitial.request.a aVar = new com.mbridge.msdk.interstitial.request.a(this.a);
                b bVar = new b();
                bVar.setUnitId(this.f5659b);
                bVar.setPlacementId(this.c);
                bVar.setAdType(279);
                aVar.choiceV3OrV5BySetting(1, l, bVar, "", CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            b("can't show because unknow error");
            m();
        }
    }

    /* access modifiers changed from: private */
    public void c(String str) {
        if (this.j != null) {
            Message obtain = Message.obtain();
            obtain.obj = str;
            obtain.what = 3;
            this.j.sendMessage(obtain);
        }
    }

    private List<CampaignEx> e() {
        try {
            if (com.mbridge.msdk.interstitial.cache.a.a() != null) {
                return com.mbridge.msdk.interstitial.cache.a.a().a(this.f5659b, 1);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return null;
    }

    public CampaignEx d() {
        try {
            if (TextUtils.isEmpty(this.f5659b)) {
                return null;
            }
            a();
            List<CampaignEx> e2 = e();
            if (e2 != null) {
                if (e2.size() > 0) {
                    for (int i2 = 0; i2 < e2.size(); i2++) {
                        CampaignEx campaignEx = e2.get(i2);
                        if (campaignEx != null && (!TextUtils.isEmpty(campaignEx.getHtmlUrl()) || !TextUtils.isEmpty(campaignEx.getMraid()))) {
                            return campaignEx;
                        }
                    }
                    return null;
                }
            }
            return null;
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    public void b(String str) {
        try {
            if (this.j != null) {
                Message obtain = Message.obtain();
                obtain.obj = str;
                obtain.what = 4;
                this.j.sendMessage(obtain);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    public void a(String str, List<CampaignEx> list) {
        if (com.mbridge.msdk.interstitial.cache.a.a() != null) {
            com.mbridge.msdk.interstitial.cache.a.a().a(str, list);
        }
    }

    private String c() {
        String str = "";
        try {
            JSONArray b2 = t0.b(this.a, this.f5659b);
            if (b2.length() > 0) {
                str = t0.a(b2);
            }
            o0.c("IntersAdapter", "get excludes:" + str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return str;
    }

    private void a() {
        try {
            if (com.mbridge.msdk.interstitial.cache.a.a() != null) {
                com.mbridge.msdk.setting.g d2 = h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
                if (d2 == null) {
                    d2 = h.b().a();
                }
                com.mbridge.msdk.interstitial.cache.a.a().a(d2.Z() * 1000, this.f5659b);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private List<CampaignEx> b(List<CampaignEx> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            try {
                if (list.size() > 0) {
                    int e2 = this.i.e();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= list.size() || i2 >= this.f) {
                            break;
                        } else if (arrayList.size() >= e2) {
                            break;
                        } else {
                            CampaignEx campaignEx = list.get(i2);
                            int i3 = 1;
                            if (campaignEx == null || campaignEx.getOfferType() != 1 || !TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                                if (campaignEx != null && ((!TextUtils.isEmpty(campaignEx.getHtmlUrl()) || campaignEx.isMraid()) && campaignEx.getOfferType() != 99)) {
                                    if (t0.c(campaignEx)) {
                                        if (!t0.c(this.a, campaignEx.getPackageName())) {
                                            i3 = 2;
                                        }
                                        campaignEx.setRtinsType(i3);
                                    }
                                    if (com.mbridge.msdk.foundation.same.c.b(this.a, campaignEx)) {
                                        arrayList.add(campaignEx);
                                    } else {
                                        t0.a(this.f5659b, campaignEx, com.mbridge.msdk.foundation.same.a.x);
                                    }
                                    a(campaignEx, (com.mbridge.msdk.foundation.same.report.metrics.c) null, this.a, (com.mbridge.msdk.foundation.same.report.metrics.callback.a) null);
                                }
                            }
                            i2++;
                        }
                    }
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public void c(List<CampaignEx> list) {
        if (this.a != null && list != null && list.size() != 0) {
            j a2 = j.a((f) g.a(this.a));
            for (int i2 = 0; i2 < list.size(); i2++) {
                CampaignEx campaignEx = list.get(i2);
                if (!(campaignEx == null || a2 == null || a2.a(campaignEx.getId()))) {
                    com.mbridge.msdk.foundation.entity.g gVar = new com.mbridge.msdk.foundation.entity.g();
                    gVar.a(campaignEx.getId());
                    gVar.b(campaignEx.getFca());
                    gVar.c(campaignEx.getFcb());
                    gVar.a(0);
                    gVar.d(0);
                    gVar.a(System.currentTimeMillis());
                    a2.b(gVar);
                }
            }
        }
    }

    public void a(a.b bVar) {
        this.h = bVar;
    }

    /* access modifiers changed from: private */
    public void a(CampaignUnit campaignUnit) {
        if (campaignUnit == null || campaignUnit.getAds() == null || campaignUnit.getAds().size() <= 0) {
            b("no server ads available");
            return;
        }
        ArrayList<CampaignEx> ads = campaignUnit.getAds();
        List<CampaignEx> b2 = b((List<CampaignEx>) ads);
        a(campaignUnit.getSessionId());
        n();
        a((List<CampaignEx>) ads, b2);
    }

    private void a(CampaignEx campaignEx, com.mbridge.msdk.foundation.same.report.metrics.c cVar, Context context, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
        try {
            com.mbridge.msdk.foundation.same.c.a(campaignEx, this.a, cVar, new c(campaignEx, context, aVar));
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    private void a(List<CampaignEx> list, List<CampaignEx> list2) {
        new Thread(new d(list2, list)).start();
    }

    private int b() {
        int i2 = 0;
        try {
            int a2 = !TextUtils.isEmpty(this.f5659b) ? com.mbridge.msdk.interstitial.controller.a.a(this.f5659b) : 0;
            if (a2 <= g()) {
                i2 = a2;
            }
            o0.c("IntersAdapter", "getCurrentOffset:" + i2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return i2;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00cd A[SYNTHETIC, Splitter:B:33:0x00cd] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00f9 A[SYNTHETIC, Splitter:B:45:0x00f9] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> a(java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r12) {
        /*
            r11 = this;
            java.lang.String r0 = "m_download_end"
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r12.size()
            r1.<init>(r2)
            java.util.Iterator r12 = r12.iterator()
        L_0x000f:
            boolean r2 = r12.hasNext()
            if (r2 == 0) goto L_0x0107
            java.lang.Object r2 = r12.next()
            com.mbridge.msdk.foundation.entity.CampaignEx r2 = (com.mbridge.msdk.foundation.entity.CampaignEx) r2
            boolean r3 = r2.isMraid()
            if (r3 == 0) goto L_0x0102
            java.lang.String r3 = r2.getMraid()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L_0x0102
            java.lang.String r3 = r11.f5659b
            java.lang.String r4 = "m_download_start"
            java.lang.String r5 = ""
            java.lang.String r6 = "5"
            com.mbridge.msdk.foundation.same.report.g.a(r4, r2, r5, r3, r6)
            r3 = 0
            com.mbridge.msdk.foundation.same.directory.c r4 = com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_700_HTML     // Catch:{ Exception -> 0x005b }
            java.lang.String r4 = com.mbridge.msdk.foundation.same.directory.e.b(r4)     // Catch:{ Exception -> 0x005b }
            java.lang.String r7 = r2.getMraid()     // Catch:{ Exception -> 0x005b }
            java.lang.String r7 = com.mbridge.msdk.foundation.tools.z0.b(r7)     // Catch:{ Exception -> 0x005b }
            java.lang.String r7 = com.mbridge.msdk.foundation.tools.SameMD5.getMD5(r7)     // Catch:{ Exception -> 0x005b }
            boolean r8 = android.text.TextUtils.isEmpty(r7)     // Catch:{ Exception -> 0x005b }
            if (r8 == 0) goto L_0x005d
            long r7 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x005b }
            java.lang.String r7 = java.lang.String.valueOf(r7)     // Catch:{ Exception -> 0x005b }
            goto L_0x005d
        L_0x0058:
            r12 = move-exception
            goto L_0x00f6
        L_0x005b:
            r4 = move-exception
            goto L_0x00bc
        L_0x005d:
            java.lang.String r8 = ".html"
            java.lang.String r7 = r7.concat(r8)     // Catch:{ Exception -> 0x005b }
            java.io.File r8 = new java.io.File     // Catch:{ Exception -> 0x005b }
            r8.<init>(r4, r7)     // Catch:{ Exception -> 0x005b }
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x005b }
            r4.<init>(r8)     // Catch:{ Exception -> 0x005b }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            r3.<init>()     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            com.mbridge.msdk.setting.util.a r7 = com.mbridge.msdk.setting.util.a.a()     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            java.lang.String r7 = r7.b()     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            boolean r9 = android.text.TextUtils.isEmpty(r7)     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            if (r9 != 0) goto L_0x0092
            java.lang.String r9 = "<script>"
            r3.append(r9)     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            r3.append(r7)     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            java.lang.String r7 = "</script>"
            r3.append(r7)     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            goto L_0x0092
        L_0x008e:
            r12 = move-exception
            goto L_0x00f7
        L_0x0090:
            r3 = move-exception
            goto L_0x00b9
        L_0x0092:
            java.lang.String r7 = r2.getMraid()     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            r3.append(r7)     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            byte[] r3 = r3.getBytes()     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            r4.write(r3)     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            r4.flush()     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            java.lang.String r3 = r8.getAbsolutePath()     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            r2.setMraid(r3)     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            java.lang.String r3 = r11.f5659b     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            com.mbridge.msdk.foundation.same.report.g.a(r0, r2, r5, r3, r6)     // Catch:{ Exception -> 0x0090, all -> 0x008e }
            r4.close()     // Catch:{ Exception -> 0x00b7 }
            goto L_0x00d4
        L_0x00b7:
            r3 = move-exception
            goto L_0x00d1
        L_0x00b9:
            r10 = r4
            r4 = r3
            r3 = r10
        L_0x00bc:
            r4.printStackTrace()     // Catch:{ all -> 0x0058 }
            r2.setMraid(r5)     // Catch:{ all -> 0x0058 }
            java.lang.String r4 = r4.getMessage()     // Catch:{ all -> 0x0058 }
            java.lang.String r5 = r11.f5659b     // Catch:{ all -> 0x0058 }
            com.mbridge.msdk.foundation.same.report.g.a(r0, r2, r4, r5, r6)     // Catch:{ all -> 0x0058 }
            if (r3 == 0) goto L_0x00d4
            r3.close()     // Catch:{ Exception -> 0x00b7 }
            goto L_0x00d4
        L_0x00d1:
            r3.printStackTrace()
        L_0x00d4:
            java.io.File r3 = new java.io.File
            java.lang.String r4 = r2.getMraid()
            r3.<init>(r4)
            boolean r4 = r3.exists()
            if (r4 == 0) goto L_0x00ef
            boolean r4 = r3.isFile()
            if (r4 == 0) goto L_0x00ef
            boolean r3 = r3.canRead()
            if (r3 != 0) goto L_0x0102
        L_0x00ef:
            java.lang.String r2 = "mraid resource write fail"
            r11.b((java.lang.String) r2)
            goto L_0x000f
        L_0x00f6:
            r4 = r3
        L_0x00f7:
            if (r4 == 0) goto L_0x0101
            r4.close()     // Catch:{ Exception -> 0x00fd }
            goto L_0x0101
        L_0x00fd:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0101:
            throw r12
        L_0x0102:
            r1.add(r2)
            goto L_0x000f
        L_0x0107:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.interstitial.adapter.a.a(java.util.List):java.util.List");
    }

    private void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            o0.c("IntersAdapter", "onload sessionId:" + str);
            com.mbridge.msdk.interstitial.controller.a.o = str;
        }
    }
}
