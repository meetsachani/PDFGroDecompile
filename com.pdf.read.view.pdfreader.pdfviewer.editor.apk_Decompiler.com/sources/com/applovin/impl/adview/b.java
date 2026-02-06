package com.applovin.impl.adview;

import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebSettings;
import com.applovin.impl.a2;
import com.applovin.impl.a7;
import com.applovin.impl.b7;
import com.applovin.impl.b8;
import com.applovin.impl.e7;
import com.applovin.impl.f0;
import com.applovin.impl.h4;
import com.applovin.impl.j7;
import com.applovin.impl.k0;
import com.applovin.impl.l4;
import com.applovin.impl.s;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.facebook.internal.C3570OooOOo0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o00ooOOo.C3411Wja3o2vx62;

public class b extends f0 {
    private static final Set j = Collections.newSetFromMap(new WeakHashMap());
    private static final Object k = new Object();
    private final o c;
    private final k d;
    private com.applovin.impl.sdk.ad.b e;
    private boolean f;
    private boolean g;
    private final List h = new ArrayList();
    private final Object i = new Object();

    public class a extends h4 {
        public a() {
        }

        public Map a() {
            return CollectionUtils.hashMap("name", "AdWebView");
        }
    }

    public b(c cVar, k kVar, Context context) {
        super(context);
        if (kVar != null) {
            this.d = kVar;
            this.c = kVar.O();
            Integer num = (Integer) kVar.a(l4.c6);
            if (num.intValue() > 0) {
                synchronized (k) {
                    Set set = j;
                    set.add(this);
                    a7.a("AdWebView", set.size(), num.intValue(), kVar.E());
                }
            }
            setBackgroundColor(0);
            WebSettings settings = getSettings();
            settings.setSupportMultipleWindows(false);
            settings.setJavaScriptEnabled(true);
            setWebViewClient(cVar != null ? cVar : new a());
            setWebChromeClient(new s(cVar != null ? cVar.d() : null, kVar));
            setVerticalScrollBarEnabled(false);
            setHorizontalScrollBarEnabled(false);
            setScrollBarStyle(33554432);
            if (k0.i() && ((Boolean) kVar.a(l4.x5)).booleanValue()) {
                setWebViewRenderProcessClient(new d(kVar).a());
            }
            setOnTouchListener(new C3570OooOOo0(2));
            setOnLongClickListener(new C3411Wja3o2vx62(this));
            return;
        }
        throw new IllegalArgumentException("No sdk specified.");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean a(View view, MotionEvent motionEvent) {
        if (view.hasFocus()) {
            return false;
        }
        view.requestFocus();
        return false;
    }

    private void b() {
        synchronized (this.i) {
            try {
                for (String a2 : this.h) {
                    b8.a(this, a2, "AdWebView", this.d);
                }
                this.h.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void computeScroll() {
    }

    public void destroy() {
        this.f = true;
        this.g = false;
        super.destroy();
    }

    public com.applovin.impl.sdk.ad.b getCurrentAd() {
        return this.e;
    }

    public void onScrollChanged(int i2, int i3, int i4, int i5) {
    }

    public void scrollTo(int i2, int i3) {
    }

    public void setAdHtmlLoaded(boolean z) {
        this.g = z;
        if (z && ((Boolean) this.d.a(l4.U5)).booleanValue()) {
            b();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean a(View view) {
        if (!o.a()) {
            return true;
        }
        this.c.a("AdWebView", "Received a LongClick event.");
        return true;
    }

    public void a(com.applovin.impl.sdk.ad.b bVar) {
        String str;
        if (!this.f) {
            this.e = bVar;
            try {
                applySettings(bVar);
                if (a7.a(bVar.getSize())) {
                    setVisibility(0);
                }
                if (bVar instanceof com.applovin.impl.sdk.ad.a) {
                    loadDataWithBaseURL(bVar.k(), ((com.applovin.impl.sdk.ad.a) bVar).o1(), "text/html", (String) null, "");
                    if (o.a()) {
                        this.c.a("AdWebView", "AppLovinAd rendered");
                    }
                } else if (bVar instanceof b7) {
                    b7 b7Var = (b7) bVar;
                    e7 o1 = b7Var.o1();
                    if (o1 != null) {
                        j7 e2 = o1.e();
                        Uri c2 = e2.c();
                        if (c2 != null) {
                            str = c2.toString();
                        } else {
                            str = "";
                        }
                        String str2 = str;
                        String b2 = e2.b();
                        String q1 = b7Var.q1();
                        if (!StringUtils.isValidString(str2)) {
                            if (!StringUtils.isValidString(b2)) {
                                if (o.a()) {
                                    this.c.b("AdWebView", "Unable to load companion ad. No resources provided.");
                                    return;
                                }
                                return;
                            }
                        }
                        if (e2.d() == j7.a.STATIC) {
                            if (o.a()) {
                                this.c.a("AdWebView", "Rendering WebView for static VAST ad");
                            }
                            String a2 = a((String) this.d.a(l4.o4), str2);
                            if (b7Var.F1() && b7Var.isOpenMeasurementEnabled() && b7Var.G1()) {
                                a2 = this.d.d0().a(a2, a2.a((AppLovinAdImpl) bVar));
                            }
                            loadDataWithBaseURL(bVar.k(), a2, "text/html", (String) null, "");
                        } else if (e2.d() == j7.a.HTML) {
                            if (StringUtils.isValidString(b2)) {
                                String a3 = a(q1, b2);
                                String str3 = StringUtils.isValidString(a3) ? a3 : b2;
                                if (o.a()) {
                                    o oVar = this.c;
                                    oVar.a("AdWebView", "Rendering WebView for HTML VAST ad with resourceContents: " + str3);
                                }
                                loadDataWithBaseURL(bVar.k(), str3, "text/html", (String) null, "");
                            } else if (StringUtils.isValidString(str2)) {
                                if (o.a()) {
                                    this.c.a("AdWebView", "Preparing to load HTML VAST ad resourceUri");
                                }
                                a(str2, bVar.k(), q1, this.d, b7Var);
                            }
                        } else if (e2.d() == j7.a.IFRAME) {
                            if (StringUtils.isValidString(str2)) {
                                if (o.a()) {
                                    this.c.a("AdWebView", "Preparing to load iFrame VAST ad resourceUri");
                                }
                                a(str2, bVar.k(), q1, this.d, b7Var);
                            } else if (StringUtils.isValidString(b2)) {
                                String a4 = a(q1, b2);
                                String str4 = StringUtils.isValidString(a4) ? a4 : b2;
                                if (o.a()) {
                                    o oVar2 = this.c;
                                    oVar2.a("AdWebView", "Rendering WebView for iFrame VAST ad with resourceContents: " + str4);
                                }
                                loadDataWithBaseURL(bVar.k(), str4, "text/html", (String) null, "");
                            }
                        } else if (o.a()) {
                            this.c.b("AdWebView", "Failed to render VAST companion ad of invalid type");
                        }
                    } else if (o.a()) {
                        this.c.a("AdWebView", "No companion ad provided.");
                    }
                }
            } catch (Throwable th) {
                String valueOf = bVar != null ? String.valueOf(bVar.getAdIdNumber()) : "null";
                throw new RuntimeException("Unable to render AppLovin ad (" + valueOf + ") - " + th);
            }
        } else {
            o.h("AdWebView", "Ad can not be loaded in a destroyed webview");
        }
    }

    public void a(String str) {
        if (!((Boolean) this.d.a(l4.U5)).booleanValue()) {
            b8.a(this, str, "AdWebView", this.d);
        } else if (this.g) {
            b8.a(this, str, "AdWebView", this.d);
        } else {
            synchronized (this.h) {
                this.h.add(str);
            }
        }
    }

    private void a(String str, String str2, String str3, k kVar, b7 b7Var) {
        String a2 = a(str3, str);
        if (StringUtils.isValidString(a2)) {
            if (o.a()) {
                C3038OoooO.OooOOO0("Rendering webview for VAST ad with resourceContents : ", a2, this.c, "AdWebView");
            }
            loadDataWithBaseURL(str2, a2, "text/html", (String) null, "");
            return;
        }
        String a3 = a((String) kVar.a(l4.p4), str);
        if (StringUtils.isValidString(a3)) {
            if (b7Var.F1() && b7Var.isOpenMeasurementEnabled()) {
                a3 = kVar.d0().a(a3, a2.a((AppLovinAdImpl) b7Var));
            }
            String str4 = a3;
            if (o.a()) {
                C3038OoooO.OooOOO0("Rendering webview for VAST ad with resourceContents : ", str4, this.c, "AdWebView");
            }
            loadDataWithBaseURL(str2, str4, "text/html", (String) null, "");
            return;
        }
        if (o.a()) {
            C3038OoooO.OooOOO0("Rendering webview for VAST ad with resourceURL : ", str, this.c, "AdWebView");
        }
        loadUrl(str);
    }

    private String a(String str, String str2) {
        if (StringUtils.isValidString(str)) {
            return str.replace("{SOURCE}", str2);
        }
        return null;
    }
}
