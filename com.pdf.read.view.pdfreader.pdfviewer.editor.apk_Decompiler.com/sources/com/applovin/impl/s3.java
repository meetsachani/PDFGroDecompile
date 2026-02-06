package com.applovin.impl;

import android.view.View;
import android.webkit.WebView;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import com.facebook.bolts.SJowARcXwM;
import com.iab.omid.library.applovin.adsession.AdEvents;
import com.iab.omid.library.applovin.adsession.AdSession;
import com.iab.omid.library.applovin.adsession.AdSessionConfiguration;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.ErrorType;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00ooOO.C3392OooOo0O;
import oOOO0O0O.o00ooOO.C3406SJowARcXwM;

public abstract class s3 {
    protected final AppLovinAdBase a;

    /* renamed from: b  reason: collision with root package name */
    protected final k f3468b;
    protected final o c;
    protected final String d;
    protected boolean e;
    protected AdSession f;
    protected AdEvents g;

    public s3(AppLovinAdBase appLovinAdBase) {
        this.a = appLovinAdBase;
        this.f3468b = appLovinAdBase.getSdk();
        this.c = appLovinAdBase.getSdk().O();
        String str = "AdEventTracker:" + appLovinAdBase.getAdIdNumber();
        if (StringUtils.isValidString(appLovinAdBase.getDspName())) {
            StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, ":");
            OooOO0o.append(appLovinAdBase.getDspName());
            str = OooOO0o.toString();
        }
        this.d = str;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(WebView webView) {
        AdSessionContext a2;
        if (!this.a.isOpenMeasurementEnabled()) {
            if (o.a()) {
                this.c.d(this.d, "Skip starting session - Open Measurement disabled");
            }
        } else if (this.f == null) {
            if (o.a()) {
                this.c.a(this.d, "Starting session");
            }
            AdSessionConfiguration a3 = a();
            if (a3 != null && (a2 = a(webView)) != null) {
                try {
                    AdSession createAdSession = AdSession.createAdSession(a3, a2);
                    this.f = createAdSession;
                    try {
                        this.g = AdEvents.createAdEvents(createAdSession);
                        a(this.f);
                        this.f.start();
                        this.e = true;
                        if (o.a()) {
                            this.c.a(this.d, "Session started");
                        }
                    } catch (Throwable th) {
                        if (o.a()) {
                            this.c.a(this.d, "Failed to create ad events", th);
                        }
                    }
                } catch (Throwable th2) {
                    if (o.a()) {
                        this.c.a(this.d, "Failed to create session", th2);
                    }
                }
            }
        } else if (o.a()) {
            o oVar = this.c;
            String str = this.d;
            oVar.k(str, "Attempting to start session again for ad: " + this.a);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d() {
        this.g.loaded();
    }

    public abstract AdSessionConfiguration a();

    public abstract AdSessionContext a(WebView webView);

    public void a(AdSession adSession) {
    }

    public void c(WebView webView) {
        AppLovinSdkUtils.runOnUiThread(new C3406SJowARcXwM(14, this, webView));
    }

    public void e() {
        c((WebView) null);
    }

    public void f() {
        b("stop session", (Runnable) new C3392OooOo0O(this, 0));
    }

    public void g() {
        b("track impression event", (Runnable) new C3392OooOo0O(this, 2));
    }

    public void h() {
        b("track loaded", (Runnable) new C3392OooOo0O(this, 1));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c() {
        this.g.impressionOccurred();
    }

    public void a(View view) {
        b(view, Collections.emptyList());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(View view, List list) {
        this.f.registerAdView(view);
        this.f.removeAllFriendlyObstructions();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            u3 u3Var = (u3) it2.next();
            if (u3Var.c() != null) {
                try {
                    this.f.addFriendlyObstruction(u3Var.c(), u3Var.b(), u3Var.a());
                } catch (Throwable th) {
                    if (o.a()) {
                        o oVar = this.c;
                        String str = this.d;
                        oVar.a(str, "Failed to add friendly obstruction (" + u3Var + ")", th);
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(String str) {
        this.f.error(ErrorType.VIDEO, str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(String str, Runnable runnable) {
        try {
            if (this.e) {
                if (o.a()) {
                    o oVar = this.c;
                    String str2 = this.d;
                    oVar.a(str2, "Running operation: " + str);
                }
                runnable.run();
            }
        } catch (Throwable th) {
            if (o.a()) {
                o oVar2 = this.c;
                String str3 = this.d;
                oVar2.a(str3, "Failed to run operation: " + str, th);
            }
        }
    }

    public void b(View view, List list) {
        b("update main view: " + view, (Runnable) new SJowARcXwM(this, 20, view, list));
    }

    public void b(String str) {
        b("track error", (Runnable) new C3406SJowARcXwM(13, this, str));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b() {
        this.e = false;
        this.f.finish();
        this.f = null;
        this.g = null;
    }

    public void b(String str, Runnable runnable) {
        AppLovinSdkUtils.runOnUiThread(new SJowARcXwM(this, 19, str, runnable));
    }
}
