package com.mbridge.msdk.mbbanner.controll;

import android.text.TextUtils;
import android.view.View;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.b1;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.mbbanner.common.manager.c;
import com.mbridge.msdk.out.BannerAdListener;
import com.mbridge.msdk.out.BannerSize;
import com.mbridge.msdk.out.MBBannerView;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.j;
import com.mbridge.msdk.setting.l;
import java.util.List;

public class a {
    /* access modifiers changed from: private */
    public static String x = "BannerController";
    /* access modifiers changed from: private */
    public String a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public String f5696b;
    private String c;
    /* access modifiers changed from: private */
    public MBridgeIds d;
    private boolean e;
    private int f;
    /* access modifiers changed from: private */
    public MBBannerView g;
    /* access modifiers changed from: private */
    public int h;
    /* access modifiers changed from: private */
    public int i;
    /* access modifiers changed from: private */
    public int j;
    private int k = -1;
    /* access modifiers changed from: private */
    public BannerAdListener l;
    /* access modifiers changed from: private */
    public CampaignUnit m;
    /* access modifiers changed from: private */
    public c n;
    private l o;
    private j p;
    private boolean q;
    private boolean r;
    private boolean s;
    /* access modifiers changed from: private */
    public boolean t;
    /* access modifiers changed from: private */
    public boolean u;
    private com.mbridge.msdk.mbbanner.common.listener.c v = new C0192a();
    /* access modifiers changed from: private */
    public com.mbridge.msdk.mbbanner.common.listener.b w = new b();

    public a(MBBannerView mBBannerView, BannerSize bannerSize, String str, String str2) {
        this.g = mBBannerView;
        if (bannerSize != null) {
            this.h = bannerSize.getHeight();
            this.i = bannerSize.getWidth();
        }
        this.a = str2;
        str = TextUtils.isEmpty(str) ? "" : str;
        this.f5696b = str;
        this.d = new MBridgeIds(str, this.a);
        f();
    }

    private int a(int i2) {
        if (i2 <= 0) {
            return i2;
        }
        int i3 = 10;
        if (i2 >= 10) {
            i3 = 180;
            if (i2 <= 180) {
                return i2;
            }
        }
        return i3;
    }

    private void l() {
        l e2 = h.b().e(com.mbridge.msdk.foundation.controller.c.m().b(), this.a);
        this.o = e2;
        if (e2 == null) {
            this.o = l.i(this.a);
        }
        if (this.k == -1) {
            this.j = a(this.o.D());
        }
        if (this.f == 0) {
            boolean z = true;
            if (this.o.g() != 1) {
                z = false;
            }
            this.e = z;
            c cVar = this.n;
            if (cVar != null) {
                cVar.c(z);
            }
        }
    }

    public class b implements com.mbridge.msdk.mbbanner.common.listener.b {
        public b() {
        }

        public void a(String str, CampaignUnit campaignUnit, boolean z) {
            CampaignUnit unused = a.this.m = campaignUnit;
            a.this.a(1, (com.mbridge.msdk.foundation.error.b) null);
        }

        public void b(com.mbridge.msdk.foundation.error.b bVar) {
            a.this.a(bVar.f(), bVar);
            a.this.c();
        }

        public void a(com.mbridge.msdk.foundation.error.b bVar) {
            a.this.a(2, bVar);
            a.this.a(bVar.f(), bVar);
            a.this.c();
        }

        public void a(String str, int i, boolean z) {
            if (a.this.g != null) {
                boolean unused = a.this.t = true;
                a.this.j();
            }
        }
    }

    private boolean a(View view) {
        return true;
    }

    private void f() {
        b(com.mbridge.msdk.foundation.controller.c.m().b(), com.mbridge.msdk.foundation.controller.c.m().c());
        l();
    }

    /* access modifiers changed from: private */
    public void j() {
        if (!this.s && this.t) {
            if (!a((View) this.g)) {
                a(new com.mbridge.msdk.foundation.error.b(880044));
            } else if (this.m != null) {
                if (this.n == null) {
                    this.n = new c(this.g, this.v, this.f5696b, this.a, this.e, this.o);
                }
                this.n.a(this.c);
                this.n.b(this.q);
                this.n.d(this.r);
                this.n.a(this.e, this.f);
                this.n.b(this.m);
            } else {
                a(new com.mbridge.msdk.foundation.error.b(880043));
            }
            this.t = false;
        }
    }

    private void k() {
        MBBannerView mBBannerView = this.g;
        if (mBBannerView != null) {
            if (!this.q || !this.r || this.u || b1.a((View) mBBannerView, 1)) {
                com.mbridge.msdk.mbbanner.common.manager.a.b().a(2, this.f5696b, this.a, (com.mbridge.msdk.mbbanner.common.data.a) null, (com.mbridge.msdk.mbbanner.common.listener.b) null);
            } else {
                com.mbridge.msdk.mbbanner.common.manager.a b2 = com.mbridge.msdk.mbbanner.common.manager.a.b();
                String str = this.f5696b;
                String str2 = this.a;
                b2.a(3, str, str2, new com.mbridge.msdk.mbbanner.common.data.a(this.i + "x" + this.h, this.j * 1000), this.w);
            }
            if (!this.q) {
                com.mbridge.msdk.mbbanner.common.manager.a.b().a(4, this.f5696b, this.a, (com.mbridge.msdk.mbbanner.common.data.a) null, (com.mbridge.msdk.mbbanner.common.listener.b) null);
                com.mbridge.msdk.mbbanner.common.manager.a.b().b(this.a);
            }
        }
    }

    public void c() {
        if (!this.s) {
            k();
            l();
            com.mbridge.msdk.mbbanner.common.data.a aVar = new com.mbridge.msdk.mbbanner.common.data.a(this.i + "x" + this.h, this.j * 1000);
            aVar.c(this.f5696b);
            aVar.a(true);
            aVar.b(com.mbridge.msdk.mbbanner.common.report.a.b(""));
            com.mbridge.msdk.mbbanner.common.manager.a.b().a(this.f5696b, this.a, aVar, this.w);
        }
    }

    public String d() {
        CampaignUnit campaignUnit = this.m;
        if (campaignUnit != null) {
            return com.mbridge.msdk.foundation.same.c.b((List<CampaignEx>) campaignUnit.getAds());
        }
        return "";
    }

    public String e() {
        CampaignUnit campaignUnit = this.m;
        if (campaignUnit == null || campaignUnit.getRequestId() == null) {
            return "";
        }
        return this.m.getRequestId();
    }

    public void g() {
        com.mbridge.msdk.mbbanner.common.manager.a b2 = com.mbridge.msdk.mbbanner.common.manager.a.b();
        String str = this.f5696b;
        String str2 = this.a;
        b2.a(4, str, str2, new com.mbridge.msdk.mbbanner.common.data.a(this.i + "x" + this.h, this.j * 1000), this.w);
    }

    public void h() {
        com.mbridge.msdk.mbbanner.common.manager.a b2 = com.mbridge.msdk.mbbanner.common.manager.a.b();
        String str = this.f5696b;
        String str2 = this.a;
        b2.a(3, str, str2, new com.mbridge.msdk.mbbanner.common.data.a(this.i + "x" + this.h, this.j * 1000), this.w);
    }

    public void i() {
        this.s = true;
        if (this.l != null) {
            this.l = null;
        }
        if (this.w != null) {
            this.w = null;
        }
        if (this.v != null) {
            this.v = null;
        }
        if (this.g != null) {
            this.g = null;
        }
        com.mbridge.msdk.mbbanner.common.manager.a.b().a(4, this.f5696b, this.a, (com.mbridge.msdk.mbbanner.common.data.a) null, (com.mbridge.msdk.mbbanner.common.listener.b) null);
        com.mbridge.msdk.mbbanner.common.manager.a.b().b(this.a);
        com.mbridge.msdk.mbbanner.common.manager.a.b().c();
        c cVar = this.n;
        if (cVar != null) {
            cVar.h();
        }
    }

    public void b(int i2) {
        int a2 = a(i2);
        this.k = a2;
        this.j = a2;
    }

    private void b(String str, String str2) {
        if (this.p == null) {
            this.p = new j();
        }
        this.p.a(com.mbridge.msdk.foundation.controller.c.m().d(), str, str2, this.a);
    }

    public void b(boolean z) {
        this.q = z;
        b();
        j();
    }

    /* renamed from: com.mbridge.msdk.mbbanner.controll.a$a  reason: collision with other inner class name */
    public class C0192a implements com.mbridge.msdk.mbbanner.common.listener.c {
        public C0192a() {
        }

        public void a(List<CampaignEx> list) {
            o0.b(a.x, "onShowSuccessed:");
            if (a.this.l != null) {
                a.this.l.onLoadSuccessed(a.this.d);
            }
            try {
                com.mbridge.msdk.foundation.same.report.metrics.c a2 = com.mbridge.msdk.mbbanner.common.report.a.a(a.this.a, list.get(0).getLocalRequestId());
                a2.b(list);
                int i = 1;
                a2.g(1);
                if (TextUtils.isEmpty(list.get(0).getBannerUrl())) {
                    i = 2;
                }
                a2.d(i);
                com.mbridge.msdk.mbbanner.common.report.a.a("2000048", a2, (e) null);
            } catch (Exception e) {
                o0.b(a.x, e.getMessage());
            }
        }

        public void b() {
            if (a.this.l != null) {
                a.this.l.onCloseBanner(a.this.d);
            }
        }

        public void c() {
            if (a.this.l != null) {
                a.this.l.onClick(a.this.d);
            }
        }

        public void d() {
            if (a.this.l != null) {
                a.this.l.closeFullScreen(a.this.d);
                boolean unused = a.this.u = false;
                com.mbridge.msdk.mbbanner.common.manager.a b2 = com.mbridge.msdk.mbbanner.common.manager.a.b();
                String j = a.this.f5696b;
                String g = a.this.a;
                b2.a(3, j, g, new com.mbridge.msdk.mbbanner.common.data.a(a.this.i + "x" + a.this.h, a.this.j * 1000), a.this.w);
            }
        }

        public void onLeaveApp() {
            if (a.this.l != null) {
                a.this.l.onLeaveApp(a.this.d);
            }
        }

        public void a(CampaignEx campaignEx) {
            a.this.c();
            if (a.this.l != null) {
                a.this.l.onLogImpression(a.this.d);
            }
            try {
                com.mbridge.msdk.foundation.same.report.metrics.c a2 = com.mbridge.msdk.mbbanner.common.report.a.a(a.this.a, campaignEx.getLocalRequestId());
                a2.a(campaignEx);
                a2.g(campaignEx.isBidCampaign() ? "1" : "2");
                int i = 1;
                a2.g(a.this.n != null ? a.this.n.c() : 1);
                if (a.this.j != 0) {
                    i = 2;
                }
                a2.b(i);
                a2.c(a.this.j);
                com.mbridge.msdk.mbbanner.common.report.a.a("2000128", a2, (e) null);
                com.mbridge.msdk.mbbanner.common.report.a.a("2000130", a2, (e) null);
            } catch (Exception e) {
                o0.b(a.x, e.getMessage());
            }
        }

        public void a(com.mbridge.msdk.foundation.error.b bVar) {
            a.this.a(bVar);
        }

        public void a() {
            if (a.this.l != null) {
                a.this.l.showFullScreen(a.this.d);
                boolean unused = a.this.u = true;
                com.mbridge.msdk.mbbanner.common.manager.a.b().a(2, a.this.f5696b, a.this.a, (com.mbridge.msdk.mbbanner.common.data.a) null, (com.mbridge.msdk.mbbanner.common.listener.b) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public void a(String str, com.mbridge.msdk.foundation.error.b bVar) {
        CampaignUnit campaignUnit;
        String str2 = "";
        if (bVar != null) {
            try {
                str2 = bVar.g();
                if (TextUtils.isEmpty(str)) {
                    str = bVar.f();
                }
            } catch (Throwable th) {
                o0.b(x, th.getMessage());
            }
        }
        if (TextUtils.isEmpty(str) && (campaignUnit = this.m) != null) {
            str = campaignUnit.getLocalRequestId();
        }
        com.mbridge.msdk.foundation.same.report.metrics.c a2 = com.mbridge.msdk.mbbanner.common.report.a.a(this.a, str);
        CampaignUnit campaignUnit2 = this.m;
        a2.b((List<CampaignEx>) campaignUnit2 != null ? campaignUnit2.getAds() : null);
        a2.a(bVar);
        CampaignUnit campaignUnit3 = this.m;
        if (campaignUnit3 != null && !campaignUnit3.getAds().isEmpty()) {
            a2.d(TextUtils.isEmpty(this.m.getAds().get(0).getBannerUrl()) ? 1 : 2);
        }
        a2.b(true);
        com.mbridge.msdk.mbbanner.common.report.a.a("2000047", a2, (e) null);
        BannerAdListener bannerAdListener = this.l;
        if (bannerAdListener != null) {
            bannerAdListener.onLoadFailed(this.d, str2);
        }
    }

    public void b() {
        k();
        c cVar = this.n;
        if (cVar != null) {
            cVar.b(this.q);
            this.n.d(this.r);
        }
    }

    public void c(boolean z) {
        this.r = z;
        b();
    }

    /* access modifiers changed from: private */
    public void a(int i2, com.mbridge.msdk.foundation.error.b bVar) {
        try {
            com.mbridge.msdk.foundation.same.report.metrics.c a2 = com.mbridge.msdk.mbbanner.common.report.a.a(this.a, bVar == null ? this.m.getLocalRequestId() : bVar.f());
            e eVar = new e();
            eVar.a("result", Integer.valueOf(i2));
            CampaignUnit campaignUnit = this.m;
            if (campaignUnit != null && !campaignUnit.getAds().isEmpty()) {
                CampaignEx campaignEx = this.m.getAds().get(0);
                if (campaignEx != null) {
                    a2.d(TextUtils.isEmpty(campaignEx.getBannerUrl()) ? 2 : 1);
                }
                a2.b((List<CampaignEx>) this.m.getAds());
            }
            if (bVar != null) {
                a2.a(bVar);
            }
            com.mbridge.msdk.mbbanner.common.report.a.a("2000126", a2, eVar);
        } catch (Exception e2) {
            o0.b(x, e2.getMessage());
        }
    }

    public void a(BannerSize bannerSize) {
        if (bannerSize != null) {
            this.h = bannerSize.getHeight();
            this.i = bannerSize.getWidth();
        }
    }

    public void a(boolean z) {
        this.e = z;
        this.f = z ? 1 : 2;
    }

    public void a(String str, String str2) {
        boolean z;
        if (this.h < 1 || this.i < 1) {
            a(str2, new com.mbridge.msdk.foundation.error.b(880037));
            return;
        }
        try {
            z = com.mbridge.msdk.mbsignalcommon.webEnvCheck.a.b(com.mbridge.msdk.foundation.controller.c.m().d());
        } catch (Exception e2) {
            o0.b(x, e2.getMessage());
            z = false;
        }
        if (!z) {
            a(str2, new com.mbridge.msdk.foundation.error.b(880029));
            return;
        }
        this.c = str2;
        com.mbridge.msdk.mbbanner.common.data.a aVar = new com.mbridge.msdk.mbbanner.common.data.a(this.i + "x" + this.h, this.j * 1000);
        aVar.a(str);
        aVar.c(this.f5696b);
        aVar.b(str2);
        com.mbridge.msdk.mbbanner.common.manager.a.b().b(this.f5696b, this.a, aVar, this.w);
        com.mbridge.msdk.mbbanner.common.manager.a.b().a(1, this.f5696b, this.a, aVar, this.w);
    }

    public void a(BannerAdListener bannerAdListener) {
        this.l = bannerAdListener;
    }

    /* access modifiers changed from: private */
    public void a(com.mbridge.msdk.foundation.error.b bVar) {
        a(this.c, bVar);
        c();
    }

    public void a(int i2, int i3, int i4, int i5) {
        c cVar = this.n;
        if (cVar != null) {
            cVar.a(i2, i3, i4, i5);
        }
    }
}
