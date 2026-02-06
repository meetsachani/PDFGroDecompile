package com.mbridge.msdk.video.signal.impl;

import android.app.Activity;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.ironsource.d9;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.video.signal.a;
import com.mbridge.msdk.video.signal.d;
import com.mbridge.msdk.videocommon.setting.c;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public abstract class a implements d {
    protected boolean a = false;

    /* renamed from: b  reason: collision with root package name */
    protected boolean f6231b = false;
    protected int c = 0;
    protected int d = 0;
    protected int e = 0;
    protected int f = 0;
    protected int g = 0;
    protected int h = 1;
    protected int i = -1;
    protected String j;
    protected c k;
    protected com.mbridge.msdk.click.a l;
    public a.C0256a m = new C0257a();
    protected int n = 2;
    protected int o = 2;
    private AdSession p = null;
    private MediaEvents q = null;
    private AdEvents r = null;

    /* renamed from: com.mbridge.msdk.video.signal.impl.a$a  reason: collision with other inner class name */
    public static class C0257a implements a.C0256a {
        public void a(boolean z) {
            o0.a("DefaultJSCommon", "onStartInstall");
        }

        public void onDismissLoading(Campaign campaign) {
            o0.a("DefaultJSCommon", "onDismissLoading,campaign:" + campaign);
        }

        public void onDownloadFinish(Campaign campaign) {
            o0.a("DefaultJSCommon", "onDownloadFinish,campaign:" + campaign);
        }

        public void onDownloadProgress(int i) {
            o0.a("DefaultJSCommon", "onDownloadProgress,progress:" + i);
        }

        public void onDownloadStart(Campaign campaign) {
            o0.a("DefaultJSCommon", "onDownloadStart,campaign:" + campaign);
        }

        public void onFinishRedirection(Campaign campaign, String str) {
            o0.a("DefaultJSCommon", "onFinishRedirection,campaign:" + campaign + ",url:" + str);
        }

        public void onInitSuccess() {
            o0.a("DefaultJSCommon", "onInitSuccess");
        }

        public boolean onInterceptDefaultLoadingDialog() {
            o0.a("DefaultJSCommon", "onInterceptDefaultLoadingDialog");
            return false;
        }

        public void onRedirectionFailed(Campaign campaign, String str) {
            o0.a("DefaultJSCommon", "onFinishRedirection,campaign:" + campaign + ",url:" + str);
        }

        public void onShowLoading(Campaign campaign) {
            o0.a("DefaultJSCommon", "onShowLoading,campaign:" + campaign);
        }

        public void onStartRedirection(Campaign campaign, String str) {
            o0.a("DefaultJSCommon", "onStartRedirection,campaign:" + campaign + ",url:" + str);
        }

        public void a(int i, String str) {
            o0.a("DefaultJSCommon", "onH5Error,code:" + i + "，msg:" + str);
        }

        public void a() {
            o0.a("DefaultJSCommon", "videoLocationReady");
        }
    }

    public void a(boolean z) {
        o0.a("DefaultJSCommon", "setIsShowingTransparent:" + z);
        this.f6231b = z;
    }

    public void b(int i2) {
        this.c = i2;
    }

    public void c(int i2) {
        this.e = i2;
    }

    public void click(int i2, String str) {
        o0.a("DefaultJSCommon", "click:type" + i2 + ",pt:" + str);
    }

    public void d(int i2) {
        o0.a("DefaultJSCommon", "setAlertDialogRole " + i2);
        this.h = i2;
    }

    public void e(int i2) {
        this.d = i2;
    }

    public String f(int i2) {
        o0.a("DefaultJSCommon", "getSDKInfo");
        return JsonUtils.EMPTY_JSON;
    }

    public void g(int i2) {
        this.n = i2;
    }

    public void h() {
    }

    public void handlerH5Exception(int i2, String str) {
        o0.a("DefaultJSCommon", "handlerH5Exception,code=" + i2 + ",msg:" + str);
    }

    public int i() {
        return this.i;
    }

    public AdEvents j() {
        return this.r;
    }

    public AdSession k() {
        return this.p;
    }

    public int l() {
        if (this.c == 0 && this.f6231b) {
            this.c = 1;
        }
        return this.c;
    }

    public int m() {
        if (this.d == 0 && this.f6231b) {
            this.d = 1;
        }
        return this.d;
    }

    public int n() {
        if (this.e == 0 && this.f6231b) {
            this.e = 1;
        }
        return this.e;
    }

    public MediaEvents o() {
        return this.q;
    }

    public boolean p() {
        return this.f6231b;
    }

    public void release() {
        o0.a("DefaultJSCommon", "release");
        com.mbridge.msdk.click.a aVar = this.l;
        if (aVar != null) {
            aVar.a(false);
            this.l.a((NativeListener.NativeTrackingListener) null);
            this.l.c();
        }
    }

    public void setActivity(Activity activity) {
        o0.a("DefaultJSCommon", "setActivity ");
    }

    public void setAdEvents(AdEvents adEvents) {
        this.r = adEvents;
    }

    public void setAdSession(AdSession adSession) {
        this.p = adSession;
    }

    public void setRewardUnitSetting(c cVar) {
        o0.a("DefaultJSCommon", "setSetting:" + cVar);
        this.k = cVar;
    }

    public void setUnitId(String str) {
        C5436HISPj7KHQ7.OooO("setUnitId:", str, "DefaultJSCommon");
        this.j = str;
    }

    public void setVideoEvents(MediaEvents mediaEvents) {
        this.q = mediaEvents;
    }

    public void setWebViewFront(int i2) {
        this.g = i2;
    }

    public static class b implements a.C0256a {
        private d a;

        /* renamed from: b  reason: collision with root package name */
        private a.C0256a f6232b;

        public b(d dVar, a.C0256a aVar) {
            this.a = dVar;
            this.f6232b = aVar;
        }

        public void a(boolean z) {
            a.C0256a aVar = this.f6232b;
            if (aVar != null) {
                aVar.a(z);
            }
        }

        public void onDismissLoading(Campaign campaign) {
            a.C0256a aVar = this.f6232b;
            if (aVar != null) {
                aVar.onDismissLoading(campaign);
            }
        }

        public void onDownloadFinish(Campaign campaign) {
            a.C0256a aVar = this.f6232b;
            if (aVar != null) {
                aVar.onDownloadFinish(campaign);
            }
        }

        public void onDownloadProgress(int i) {
            a.C0256a aVar = this.f6232b;
            if (aVar != null) {
                aVar.onDownloadProgress(i);
            }
        }

        public void onDownloadStart(Campaign campaign) {
            a.C0256a aVar = this.f6232b;
            if (aVar != null) {
                aVar.onDownloadStart(campaign);
            }
        }

        public void onFinishRedirection(Campaign campaign, String str) {
            a.C0256a aVar = this.f6232b;
            if (aVar != null) {
                aVar.onFinishRedirection(campaign, str);
            }
            d dVar = this.a;
            if (dVar != null) {
                dVar.f();
            }
        }

        public void onInitSuccess() {
            a.C0256a aVar = this.f6232b;
            if (aVar != null) {
                aVar.onInitSuccess();
            }
        }

        public boolean onInterceptDefaultLoadingDialog() {
            a.C0256a aVar = this.f6232b;
            return aVar != null && aVar.onInterceptDefaultLoadingDialog();
        }

        public void onRedirectionFailed(Campaign campaign, String str) {
            a.C0256a aVar = this.f6232b;
            if (aVar != null) {
                aVar.onRedirectionFailed(campaign, str);
            }
            d dVar = this.a;
            if (dVar != null) {
                dVar.f();
            }
        }

        public void onShowLoading(Campaign campaign) {
            a.C0256a aVar = this.f6232b;
            if (aVar != null) {
                aVar.onShowLoading(campaign);
            }
        }

        public void onStartRedirection(Campaign campaign, String str) {
            a.C0256a aVar = this.f6232b;
            if (aVar != null) {
                aVar.onStartRedirection(campaign, str);
            }
        }

        public void a(int i, String str) {
            a.C0256a aVar = this.f6232b;
            if (aVar != null) {
                aVar.a(i, str);
            }
        }

        public void a() {
            a.C0256a aVar = this.f6232b;
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    public int b() {
        return this.g;
    }

    public String c() {
        o0.a("DefaultJSCommon", d9.a.f);
        return JsonUtils.EMPTY_JSON;
    }

    public String e() {
        o0.a("DefaultJSCommon", "getNotchArea");
        return null;
    }

    public String g() {
        return JsonUtils.EMPTY_JSON;
    }

    public boolean a() {
        return this.a;
    }

    public void b(boolean z) {
        this.a = z;
    }

    public int d() {
        o0.a("DefaultJSCommon", "getAlertDialogRole " + this.h);
        return this.h;
    }

    public void f() {
        o0.a("DefaultJSCommon", "finish");
    }

    public void a(a.C0256a aVar) {
        o0.a("DefaultJSCommon", "setTrackingListener:" + aVar);
        this.m = aVar;
    }

    public void a(int i2, String str) {
        o0.a("DefaultJSCommon", "statistics,type:" + i2 + ",json:" + str);
    }

    public void a(int i2) {
        this.i = i2;
    }

    public void a(String str) {
        o0.a("DefaultJSCommon", "setNotchArea");
    }
}
