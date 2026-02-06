package com.mbridge.msdk.splash.view;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.google.android.gms.ads.AdError;
import com.ironsource.d9;
import com.mbridge.msdk.dycreator.listener.DyCountDownListener;
import com.mbridge.msdk.foundation.tools.b0;
import com.mbridge.msdk.foundation.tools.c1;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONException;
import org.json.JSONObject;

public class MBSplashView extends RelativeLayout {
    /* access modifiers changed from: private */
    public static String r = "MBSplashView";
    private int a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public MBSplashWebview f5892b;
    private a c;
    private ViewGroup d;
    private View e;
    private View f;
    private int g;
    private boolean h;
    private boolean i;
    private boolean j;
    private ViewGroup k;
    private View l;
    private boolean m;
    private boolean n;
    private RelativeLayout.LayoutParams o;
    private com.mbridge.msdk.splash.signal.b p;
    private DyCountDownListener q;

    public class a implements Runnable {
        public a() {
        }

        public void run() {
            try {
                o0.a(MBSplashView.r, "webviewshow");
                String str = "";
                try {
                    int[] iArr = new int[2];
                    MBSplashView.this.f5892b.getLocationOnScreen(iArr);
                    String a2 = MBSplashView.r;
                    o0.b(a2, "coordinate:" + iArr[0] + "--" + iArr[1]);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("startX", t0.b(com.mbridge.msdk.foundation.controller.c.m().d(), (float) iArr[0]));
                    jSONObject.put("startY", t0.b(com.mbridge.msdk.foundation.controller.c.m().d(), (float) iArr[1]));
                    str = jSONObject.toString();
                } catch (Throwable th) {
                    o0.b(MBSplashView.r, th.getMessage(), th);
                }
                int[] iArr2 = new int[2];
                MBSplashView.this.f5892b.getLocationInWindow(iArr2);
                MBSplashView.transInfoForMraid(MBSplashView.this.f5892b, iArr2[0], iArr2[1], MBSplashView.this.f5892b.getWidth(), MBSplashView.this.f5892b.getHeight());
                f.a().a((WebView) MBSplashView.this.f5892b, "webviewshow", Base64.encodeToString(str.toString().getBytes(), 2));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public class b implements View.OnTouchListener {
        final /* synthetic */ boolean a;

        public b(boolean z) {
            this.a = z;
        }

        public boolean onTouch(View view, MotionEvent motionEvent) {
            return !this.a;
        }
    }

    public class c implements View.OnTouchListener {
        final /* synthetic */ boolean a;

        public c(boolean z) {
            this.a = z;
        }

        public boolean onTouch(View view, MotionEvent motionEvent) {
            return !this.a;
        }
    }

    public MBSplashView(Context context) {
        this(context, (AttributeSet) null);
    }

    private void b() {
        setBackgroundColor(0);
        this.a = getResources().getConfiguration().orientation;
    }

    private void c() {
        View view;
        View view2;
        View view3;
        if (this.f != null) {
            if (this.d == null) {
                RelativeLayout relativeLayout = new RelativeLayout(getContext());
                this.d = relativeLayout;
                relativeLayout.setId(2147482647);
            }
            if (this.a == 2) {
                this.g = t0.g(getContext());
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.addRule(0, this.d.getId());
                if (!this.m || (view2 = this.l) == null) {
                    MBSplashWebview mBSplashWebview = this.f5892b;
                    if (mBSplashWebview != null && mBSplashWebview.getParent() == null) {
                        addView(this.f5892b, layoutParams);
                    }
                    d();
                } else {
                    if (view2.getParent() != null) {
                        c1.a(this.l);
                    }
                    addView(this.l, layoutParams);
                }
                ViewGroup viewGroup = this.d;
                if (viewGroup != null && viewGroup.getParent() == null) {
                    int i2 = this.o.width;
                    c1.a(this.f);
                    int i3 = this.g / 4;
                    if (i2 > i3) {
                        this.d.addView(this.f, i3, -1);
                        i2 = i3;
                    } else {
                        this.d.addView(this.f, i2, -1);
                    }
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i2, -1);
                    layoutParams2.addRule(11);
                    layoutParams2.addRule(13);
                    addView(this.d, layoutParams2);
                }
            } else {
                this.g = t0.f(getContext());
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams3.addRule(2, this.d.getId());
                if (!this.m || (view = this.l) == null) {
                    MBSplashWebview mBSplashWebview2 = this.f5892b;
                    if (mBSplashWebview2 != null && mBSplashWebview2.getParent() == null) {
                        addView(this.f5892b, layoutParams3);
                    }
                    d();
                } else {
                    if (view.getParent() != null) {
                        c1.a(this.l);
                    }
                    addView(this.l, layoutParams3);
                }
                ViewGroup viewGroup2 = this.d;
                if (viewGroup2 != null && viewGroup2.getParent() == null) {
                    int i4 = this.o.height;
                    int i5 = this.g / 4;
                    if (i4 > i5) {
                        i4 = i5;
                    }
                    c1.a(this.f);
                    this.d.addView(this.f, -1, i4);
                    addView(this.d, C3038OoooO.BsUTWEAMAI(-1, i4, 12));
                }
            }
        } else if (!this.m || (view3 = this.l) == null) {
            MBSplashWebview mBSplashWebview3 = this.f5892b;
            if (mBSplashWebview3 != null && mBSplashWebview3.getParent() == null) {
                addView(this.f5892b, new ViewGroup.LayoutParams(-1, -1));
            }
            d();
        } else {
            if (view3.getParent() != null) {
                c1.a(this.l);
            }
            addView(this.l, new ViewGroup.LayoutParams(-1, -1));
        }
        View view4 = this.e;
        if (view4 == null) {
            return;
        }
        if (view4.getParent() == null) {
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(t0.a(getContext(), 100.0f), t0.a(getContext(), 30.0f));
            layoutParams4.addRule(10);
            layoutParams4.addRule(11);
            layoutParams4.rightMargin = t0.a(getContext(), 10.0f);
            layoutParams4.topMargin = t0.a(getContext(), 10.0f);
            addView(this.e, layoutParams4);
            return;
        }
        bringChildToFront(this.e);
    }

    private void d() {
        MBSplashWebview mBSplashWebview = this.f5892b;
        if (mBSplashWebview != null) {
            mBSplashWebview.setObject(this.p);
            this.f5892b.post(new a());
        }
    }

    public static void transInfoForMraid(WebView webView, int i2, int i3, int i4, int i5) {
        WebView webView2 = webView;
        o0.b(r, "transInfoForMraid");
        try {
            int i6 = com.mbridge.msdk.foundation.controller.c.m().d().getResources().getConfiguration().orientation;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(d9.h.n, i6 == 2 ? d9.h.C : i6 == 1 ? d9.h.D : AdError.UNDEFINED_DOMAIN);
            jSONObject.put("locked", "true");
            float n2 = (float) k0.n(com.mbridge.msdk.foundation.controller.c.m().d());
            float m2 = (float) k0.m(com.mbridge.msdk.foundation.controller.c.m().d());
            HashMap v = k0.v(com.mbridge.msdk.foundation.controller.c.m().d());
            int intValue = ((Integer) v.get("width")).intValue();
            int intValue2 = ((Integer) v.get("height")).intValue();
            HashMap hashMap = new HashMap();
            hashMap.put("placementType", "Interstitial");
            hashMap.put("state", "default");
            hashMap.put("viewable", "true");
            hashMap.put("currentAppOrientation", jSONObject);
            float f2 = (float) i2;
            float f3 = (float) i3;
            float f4 = (float) i4;
            float f5 = (float) i5;
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().b(webView, f2, f3, f4, f5);
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().a(webView, f2, f3, f4, f5);
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().b(webView2, n2, m2);
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().a(webView2, (float) intValue, (float) intValue2);
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().a(webView2, (Map<String, Object>) hashMap);
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().a(webView2);
        } catch (Throwable th) {
            o0.b(r, "transInfoForMraid", th);
        }
    }

    public void changeCloseBtnState(int i2) {
        View view = this.e;
        if (view == null) {
            return;
        }
        if (i2 == 2) {
            view.setVisibility(8);
        } else {
            view.setVisibility(0);
        }
    }

    public void clearResState() {
        this.j = false;
        this.i = false;
        this.h = false;
    }

    public void destroy() {
        removeAllViews();
        ViewGroup viewGroup = this.k;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        MBSplashWebview mBSplashWebview = this.f5892b;
        if (mBSplashWebview != null && !mBSplashWebview.isDestoryed()) {
            this.f5892b.finishAdSession();
            com.mbridge.msdk.splash.signal.c.a(this.f5892b, "onSystemDestory", "");
            this.f5892b.release();
            this.f5892b = null;
        }
    }

    public View getCloseView() {
        return this.e;
    }

    public ViewGroup getDevContainer() {
        return this.k;
    }

    public View getIconVg() {
        return this.f;
    }

    public com.mbridge.msdk.splash.signal.b getSplashSignalCommunicationImpl() {
        return this.p;
    }

    public MBSplashWebview getSplashWebview() {
        return this.f5892b;
    }

    public boolean isAttach() {
        return this.n;
    }

    public boolean isDynamicView() {
        return this.m;
    }

    public boolean isH5Ready() {
        return this.h;
    }

    public boolean isImageReady() {
        return this.j;
    }

    public boolean isVideoReady() {
        return this.i;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n = true;
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        b();
    }

    public void onPause() {
        View view = this.l;
        if (view != null && (view instanceof MBSplashNativeView)) {
            ((MBSplashNativeView) view).setIsPause(true);
        }
    }

    public void onResume() {
        View view = this.l;
        if (view != null && (view instanceof MBSplashNativeView)) {
            ((MBSplashNativeView) view).setIsPause(false);
        }
    }

    public void resetLoadState() {
        this.i = false;
        this.h = false;
    }

    public void setAllowClickSplash(boolean z) {
        MBSplashWebview mBSplashWebview = this.f5892b;
        if (mBSplashWebview != null) {
            mBSplashWebview.setOnTouchListener(new b(z));
        }
        setOnTouchListener(new c(z));
    }

    public void setCloseView(View view) {
        this.e = view;
        if (view != null) {
            view.setContentDescription("closeButton");
        }
    }

    public void setDevContainer(ViewGroup viewGroup) {
        this.k = viewGroup;
    }

    public void setDyCountDownListener(DyCountDownListener dyCountDownListener) {
        this.q = dyCountDownListener;
    }

    public void setDynamicView(boolean z) {
        this.m = z;
    }

    public void setH5Ready(boolean z) {
        this.h = z;
    }

    public void setIconVg(View view, RelativeLayout.LayoutParams layoutParams) {
        this.f = view;
        this.o = layoutParams;
    }

    public void setImageReady(boolean z) {
        this.j = z;
    }

    public void setNotchPadding(int i2, int i3, int i4, int i5) {
        View view = this.l;
        if (view != null && (view instanceof MBSplashNativeView)) {
            ((MBSplashNativeView) view).setNotchPadding(i2, i3, i4, i5);
        }
        if (this.f5892b != null) {
            f.a().a((WebView) this.f5892b, "oncutoutfetched", Base64.encodeToString(b0.a(-999, i2, i3, i4, i5).getBytes(), 0));
        }
    }

    public void setSplashNativeView(View view) {
        if (view != null) {
            this.l = view;
        }
    }

    public void setSplashSignalCommunicationImpl(com.mbridge.msdk.splash.signal.b bVar) {
        this.p = bVar;
        MBSplashWebview mBSplashWebview = this.f5892b;
        if (mBSplashWebview != null) {
            mBSplashWebview.setObject(bVar);
        }
    }

    public void setSplashWebView() {
        if (this.f5892b == null) {
            try {
                MBSplashWebview mBSplashWebview = new MBSplashWebview(getContext());
                this.f5892b = mBSplashWebview;
                com.mbridge.msdk.splash.signal.b bVar = this.p;
                if (bVar != null) {
                    mBSplashWebview.setObject(bVar);
                }
                a aVar = this.c;
                if (aVar != null) {
                    this.f5892b.setWebViewClient(aVar);
                    return;
                }
                a aVar2 = new a();
                this.c = aVar2;
                this.f5892b.setWebViewClient(aVar2);
            } catch (Throwable th) {
                o0.b(r, th.getMessage());
            }
        }
    }

    public void setVideoReady(boolean z) {
        this.i = z;
    }

    public void show() {
        ViewGroup viewGroup;
        if (!(this.p == null || (viewGroup = this.k) == null || !(viewGroup.getContext() instanceof Activity))) {
            this.p.a(this.k.getContext());
            a aVar = this.c;
            if (aVar != null) {
                aVar.a(this.p.a());
            }
        }
        c();
        clearResState();
    }

    public void updateCountdown(int i2) {
        DyCountDownListener dyCountDownListener;
        View view;
        if (this.f5892b != null && !this.m) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("countdown", i2);
                f.a().a((WebView) this.f5892b, "updateCountdown", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        if (this.m && (view = this.l) != null && (view instanceof MBSplashNativeView)) {
            ((MBSplashNativeView) view).updateCountDown(i2);
        }
        if (this.m && (dyCountDownListener = this.q) != null) {
            dyCountDownListener.getCountDownValue(i2);
        }
    }

    public MBSplashView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MBSplashView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        b();
    }
}
