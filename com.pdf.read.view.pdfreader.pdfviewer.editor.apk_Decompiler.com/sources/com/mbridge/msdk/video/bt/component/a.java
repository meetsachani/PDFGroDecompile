package com.mbridge.msdk.video.bt.component;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.ironsource.d9;
import com.ironsource.s;
import com.ironsource.vc;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.j;
import com.mbridge.msdk.foundation.db.m;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.l;
import com.mbridge.msdk.foundation.tools.b0;
import com.mbridge.msdk.foundation.tools.c1;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.s0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.video.bt.module.BTBaseView;
import com.mbridge.msdk.video.bt.module.MBTempContainer;
import com.mbridge.msdk.video.bt.module.MBridgeBTContainer;
import com.mbridge.msdk.video.bt.module.MBridgeBTLayout;
import com.mbridge.msdk.video.bt.module.MBridgeBTNativeEC;
import com.mbridge.msdk.video.bt.module.MBridgeBTVideoView;
import com.mbridge.msdk.video.bt.module.MBridgeBTWebView;
import com.mbridge.msdk.video.signal.impl.k;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class a {
    private static ConcurrentHashMap<String, LinkedHashMap<String, View>> a = new ConcurrentHashMap<>();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static LinkedHashMap<String, String> f6045b = new LinkedHashMap<>();
    private static LinkedHashMap<String, CampaignEx> c = new LinkedHashMap<>();
    private static LinkedHashMap<String, com.mbridge.msdk.videocommon.setting.c> d = new LinkedHashMap<>();
    private static LinkedHashMap<String, String> e = new LinkedHashMap<>();
    private static LinkedHashMap<String, Integer> f = new LinkedHashMap<>();
    private static LinkedHashMap<String, Activity> g = new LinkedHashMap<>();
    private static volatile int h = 10000;
    private static int i = 0;
    private static int j = 1;
    private static String k = "";
    private static int l;
    private static int m;
    private static int n;
    private static int o;
    private static int p;

    /* renamed from: com.mbridge.msdk.video.bt.component.a$a  reason: collision with other inner class name */
    public class C0241a implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6046b;
        final /* synthetic */ Rect c;
        final /* synthetic */ int d;
        final /* synthetic */ int e;

        public C0241a(Object obj, String str, Rect rect, int i, int i2) {
            this.a = obj;
            this.f6046b = str;
            this.c = rect;
            this.d = i;
            this.e = i2;
        }

        public void run() {
            String str;
            WindVaneWebView windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) this.a).f5750b;
            if (windVaneWebView != null) {
                str = windVaneWebView.getRid();
            } else {
                str = "";
                windVaneWebView = null;
            }
            LinkedHashMap<String, View> b2 = a.this.b(this.f6046b, str);
            String b3 = a.this.b();
            a.f6045b.put(b3, str);
            MBridgeBTLayout mBridgeBTLayout = new MBridgeBTLayout(com.mbridge.msdk.foundation.controller.c.m().d());
            b2.put(b3, mBridgeBTLayout);
            mBridgeBTLayout.setInstanceId(b3);
            mBridgeBTLayout.setUnitId(this.f6046b);
            mBridgeBTLayout.setWebView(windVaneWebView);
            mBridgeBTLayout.setRect(this.c);
            int i = this.d;
            if (i > 0 || this.e > 0) {
                mBridgeBTLayout.setLayout(i, this.e);
            }
            a.this.b(this.a, b3);
            o0.a("OperateViews", "create view instanceId = " + b3);
        }
    }

    public class b implements Runnable {
        final /* synthetic */ Object a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6047b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ Rect f;
        final /* synthetic */ int g;
        final /* synthetic */ int h;

        public b(Object obj, String str, String str2, String str3, String str4, Rect rect, int i2, int i3) {
            this.a = obj;
            this.f6047b = str;
            this.c = str2;
            this.d = str3;
            this.e = str4;
            this.f = rect;
            this.g = i2;
            this.h = i3;
        }

        public void run() {
            String str;
            WindVaneWebView windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) this.a).f5750b;
            if (windVaneWebView != null) {
                str = windVaneWebView.getRid();
            } else {
                str = "";
                windVaneWebView = null;
            }
            LinkedHashMap<String, View> b2 = a.this.b(this.f6047b, str);
            String b3 = a.this.b();
            a.f6045b.put(b3, str);
            MBridgeBTWebView mBridgeBTWebView = new MBridgeBTWebView(com.mbridge.msdk.foundation.controller.c.m().d());
            b2.put(b3, mBridgeBTWebView);
            mBridgeBTWebView.setInstanceId(b3);
            mBridgeBTWebView.setUnitId(this.f6047b);
            mBridgeBTWebView.setFileURL(this.c);
            mBridgeBTWebView.setFilePath(this.d);
            mBridgeBTWebView.setHtml(this.e);
            mBridgeBTWebView.setRect(this.f);
            mBridgeBTWebView.setWebViewRid(str);
            mBridgeBTWebView.setCreateWebView(windVaneWebView);
            int i2 = this.g;
            if (i2 > 0 || this.h > 0) {
                mBridgeBTWebView.setLayout(i2, this.h);
            }
            mBridgeBTWebView.preload();
            a.this.b(this.a, b3);
            o0.a("OperateViews", "createWebview instanceId = " + b3);
        }
    }

    public class c implements Runnable {
        final /* synthetic */ CampaignEx a;

        public c(CampaignEx campaignEx) {
            this.a = campaignEx;
        }

        public void run() {
            try {
                j a2 = j.a((f) g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
                if (a2 != null) {
                    if (!a2.a(this.a.getId())) {
                        com.mbridge.msdk.foundation.entity.g gVar = new com.mbridge.msdk.foundation.entity.g();
                        gVar.a(this.a.getId());
                        gVar.b(this.a.getFca());
                        gVar.c(this.a.getFcb());
                        gVar.a(0);
                        gVar.d(1);
                        gVar.a(System.currentTimeMillis());
                        a2.b(gVar);
                    } else {
                        a2.b(this.a.getId());
                    }
                }
                a.this.a(this.a.getCampaignUnitId(), this.a);
            } catch (Throwable th) {
                o0.b("OperateViews", th.getMessage(), th);
            }
        }
    }

    public void A(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String e2 = e(optString2);
            if (TextUtils.isEmpty(e2) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b) != null) {
                e2 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                a(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> b2 = b(optString, e2);
            if (b2.containsKey(optString2)) {
                View view = b2.get(optString2);
                if (!(view instanceof MBridgeBTVideoView)) {
                    a(obj, "instanceId is not player");
                    o0.a("OperateViews", "playerUnmute failed: instanceId is not player");
                } else if (((MBridgeBTVideoView) view).playUnMute()) {
                    b(obj, optString2);
                    a(obj, "onUnmute", optString2);
                    o0.a("OperateViews", "playerUnmute successed");
                } else {
                    b(obj, "set unmute failed");
                    o0.a("OperateViews", "playerUnmute failed: set unmute failed");
                }
            } else {
                a(obj, "instanceId not exit");
                o0.a("OperateViews", "playerUnmute failed: instanceId not exit");
            }
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "playerUnmute failed: "), th, "OperateViews");
        }
    }

    public void B(Object obj, JSONObject jSONObject) {
        try {
            jSONObject.optString("unitId");
            if (jSONObject.optJSONObject("data") == null) {
                a(obj, "data is empty");
            }
        } catch (Throwable th) {
            a(obj, th.getMessage());
        }
    }

    public void C(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String e2 = e(optString2);
            if (TextUtils.isEmpty(e2) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b) != null) {
                e2 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                a(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> b2 = b(optString, e2);
            if (b2.containsKey(optString2)) {
                View view = b2.get(optString2);
                if (view instanceof MBTempContainer) {
                    ((MBTempContainer) view).preload();
                    b(obj, optString2);
                    return;
                }
                a(obj, "view not exist");
                return;
            }
            a(obj, "instanceId not exist");
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "preloadSubPlayTemplateView failed: "), th, "OperateViews");
        }
    }

    public void D(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String e2 = e(optString2);
            if (TextUtils.isEmpty(e2) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b) != null) {
                e2 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                a(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> b2 = b(optString, e2);
            if (b2.containsKey(optString2)) {
                View view = b2.get(optString2);
                if (view == null || view.getParent() == null) {
                    a(obj, "view is null");
                    o0.a("OperateViews", "removeFromSuperView failed: view is null instanceId = " + optString2);
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(view);
                    b(obj, optString2);
                    a(obj, "onRemoveFromView", optString2);
                    o0.a("OperateViews", "removeFromSuperView instanceId = " + optString2);
                    return;
                }
                a(obj, "parent is null");
                o0.a("OperateViews", "removeFromSuperView failed: parent is null instanceId = " + optString2);
                return;
            }
            a(obj, "params not enough");
            o0.a("OperateViews", "removeFromSuperView failed: params not enough instanceId = " + optString2);
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "removeFromSuperView failed: "), th, "OperateViews");
        }
    }

    public void E(Object obj, JSONObject jSONObject) {
        String str;
        com.mbridge.msdk.videocommon.entity.c cVar;
        Object obj2 = obj;
        JSONObject jSONObject2 = jSONObject;
        try {
            WindVaneWebView windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj2).f5750b;
            String str2 = "";
            String rid = windVaneWebView != null ? windVaneWebView.getRid() : str2;
            String optString = jSONObject2.optString("unitId");
            String optString2 = jSONObject2.optString("id");
            JSONObject optJSONObject = jSONObject2.optJSONObject("data");
            String optString3 = optJSONObject.optString("userId");
            boolean optBoolean = optJSONObject.optBoolean("expired");
            JSONObject optJSONObject2 = optJSONObject.optJSONObject(s.j);
            String optString4 = optJSONObject.optString("extra");
            if (optJSONObject2 != null) {
                str = "setSubPlayTemplateInfo failed: unitId not exist instanceId = ";
                com.mbridge.msdk.videocommon.entity.c cVar2 = new com.mbridge.msdk.videocommon.entity.c(optJSONObject2.optString("name"), optJSONObject2.optInt("amount"));
                str2 = optJSONObject2.optString("id");
                cVar = cVar2;
            } else {
                str = "setSubPlayTemplateInfo failed: unitId not exist instanceId = ";
                cVar = null;
            }
            LinkedHashMap<String, View> b2 = b(optString, rid);
            if (b2.size() <= 0 || !e.containsKey(optString2)) {
                a(obj2, "unitId not exist");
                o0.a("OperateViews", str + optString2);
                return;
            }
            View view = b2.get(optString2);
            if (view instanceof MBTempContainer) {
                MBTempContainer mBTempContainer = (MBTempContainer) view;
                mBTempContainer.setReward(cVar);
                mBTempContainer.setUserId(optString3);
                mBTempContainer.setRewardId(str2);
                mBTempContainer.setCampaignExpired(optBoolean);
                if (!TextUtils.isEmpty(optString4)) {
                    mBTempContainer.setDeveloperExtraData(optString4);
                }
                b(obj2, optString2);
                o0.a("OperateViews", "setSubPlayTemplateInfo success instanceId = " + optString2);
                return;
            }
            a(obj2, "instanceId not exist");
            o0.a("OperateViews", "setSubPlayTemplateInfo failed: instanceId not exist instanceId = " + optString2);
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj2, "setSubPlayTemplateInfo failed: "), th, "OperateViews");
        }
    }

    public void F(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String e2 = e(optString2);
            if (TextUtils.isEmpty(e2) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b) != null) {
                e2 = windVaneWebView.getRid();
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject == null) {
                a(obj, "data is empty");
                return;
            }
            double optDouble = optJSONObject.optDouble("alpha", 1.0d);
            LinkedHashMap<String, View> b2 = b(optString, e2);
            if (b2.containsKey(optString2)) {
                View view = b2.get(optString2);
                if (view != null) {
                    view.setAlpha((float) optDouble);
                    b(obj, optString2);
                    a(obj, "onViewAlphaChanged", optString2);
                    o0.a("OperateViews", "setViewAlpha instanceId = " + optString2);
                    return;
                }
                a(obj, "view not exist");
                o0.a("OperateViews", "setViewAlpha failed: view not exist instanceId = " + optString2);
                return;
            }
            a(obj, "instanceId not exist");
            o0.a("OperateViews", "setViewAlpha failed: instanceId not exist instanceId = " + optString2);
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "setViewAlpha failed: "), th, "OperateViews");
        }
    }

    public void G(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String e2 = e(optString2);
            if (TextUtils.isEmpty(e2) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b) != null) {
                e2 = windVaneWebView.getRid();
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject == null) {
                a(obj, "data is empty");
                return;
            }
            String optString3 = optJSONObject.optString("color");
            if (TextUtils.isEmpty(optString3)) {
                a(obj, "color is not exist");
                return;
            }
            LinkedHashMap<String, View> b2 = b(optString, e2);
            if (b2.containsKey(optString2)) {
                View view = b2.get(optString2);
                if (view != null) {
                    b(obj, optString2);
                    view.setBackgroundColor(Color.parseColor(optString3));
                    a(obj, "onViewBgColorChanged", optString2);
                    o0.a("OperateViews", "setViewBgColor instanceId = " + optString2);
                    return;
                }
                a(obj, "view not exist");
                o0.a("OperateViews", "setViewBgColor failed: view not exist instanceId = " + optString2);
                return;
            }
            a(obj, "instanceId not exist");
            o0.a("OperateViews", "setViewBgColor failed: instanceId not exist instanceId = " + optString2);
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "setViewBgColor failed: "), th, "OperateViews");
        }
    }

    public void H(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String e2 = e(optString2);
            if (TextUtils.isEmpty(e2) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b) != null) {
                e2 = windVaneWebView.getRid();
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject == null) {
                a(obj, "data is empty");
                return;
            }
            JSONObject optJSONObject2 = optJSONObject.optJSONObject("rect");
            if (optJSONObject2 == null) {
                a(obj, "rect not exist");
                return;
            }
            LinkedHashMap<String, View> b2 = b(optString, e2);
            Rect rect = new Rect(optJSONObject2.optInt("left", -999), optJSONObject2.optInt(ViewHierarchyConstants.DIMENSION_TOP_KEY, -999), optJSONObject2.optInt(TtmlNode.RIGHT, -999), optJSONObject2.optInt("bottom", -999));
            int optInt = optJSONObject2.optInt("width");
            int optInt2 = optJSONObject2.optInt("height");
            if (b2.containsKey(optString2)) {
                View view = b2.get(optString2);
                if (view != null) {
                    if (view.getParent() != null) {
                        view.setLayoutParams(a(view.getLayoutParams(), rect, optInt, optInt2));
                        view.requestLayout();
                    } else {
                        if (view instanceof MBridgeBTWebView) {
                            ((MBridgeBTWebView) view).setRect(rect);
                            ((MBridgeBTWebView) view).setLayout(optInt, optInt2);
                        }
                        if (view instanceof MBridgeBTVideoView) {
                            ((MBridgeBTVideoView) view).setRect(rect);
                            ((MBridgeBTVideoView) view).setLayout(optInt, optInt2);
                        }
                    }
                    b(obj, optString2);
                    a(obj, "onViewRectChanged", optString2);
                    o0.a("OperateViews", "setViewRect instanceId = " + optString2);
                    return;
                }
                a(obj, "view is null");
                o0.a("OperateViews", "setViewRect failed: view is null");
                return;
            }
            a(obj, "instanceId not exist");
            o0.a("OperateViews", "setViewRect failed: instanceId not exist");
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "setViewRect failed: "), th, "OperateViews");
        }
    }

    public void I(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String e2 = e(optString2);
            if (TextUtils.isEmpty(e2) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b) != null) {
                e2 = windVaneWebView.getRid();
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject == null) {
                a(obj, "data is empty");
                return;
            }
            double optDouble = optJSONObject.optDouble("vertical", 1.0d);
            double optDouble2 = optJSONObject.optDouble("horizon", 1.0d);
            LinkedHashMap<String, View> b2 = b(optString, e2);
            if (b2.containsKey(optString2)) {
                View view = b2.get(optString2);
                if (view != null) {
                    view.setScaleX((float) optDouble2);
                    view.setScaleY((float) optDouble);
                    b(obj, optString2);
                    a(obj, "onViewScaleChanged", optString2);
                    o0.a("OperateViews", "setViewScale instanceId = " + optString2);
                    return;
                }
                a(obj, "view not exist");
                o0.a("OperateViews", "setViewScale failed: view not exist instanceId = " + optString2);
                return;
            }
            a(obj, "instanceId not exist");
            o0.a("OperateViews", "setViewScale failed: instanceId not exist instanceId = " + optString2);
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "setViewScale failed: "), th, "OperateViews");
        }
    }

    public void J(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String e2 = e(optString2);
            if (TextUtils.isEmpty(e2) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b) != null) {
                e2 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                a(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> b2 = b(optString, e2);
            if (b2.containsKey(optString2)) {
                View view = b2.get(optString2);
                if (view != null) {
                    view.setVisibility(0);
                    b(obj, optString2);
                    a(obj, "onShowView", optString2);
                    o0.a("OperateViews", "showView instanceId = " + optString2);
                    return;
                }
                a(obj, "view not exist");
                o0.a("OperateViews", "showView failed: view not exist instanceId = " + optString2);
                return;
            }
            a(obj, "instanceId not exist");
            o0.a("OperateViews", "showView failed: instanceId not exist instanceId = " + optString2);
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "showView failed: "), th, "OperateViews");
        }
    }

    public void K(Object obj, JSONObject jSONObject) {
        try {
            String str = "";
            WindVaneWebView windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b;
            if (windVaneWebView != null) {
                str = windVaneWebView.getRid();
            }
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            String optString3 = optJSONObject.optString(d9.h.j0);
            JSONObject optJSONObject2 = optJSONObject.optJSONObject("eventData");
            if (optJSONObject2 == null) {
                optJSONObject2 = new JSONObject();
            }
            LinkedHashMap<String, View> b2 = b(optString, str);
            if (b2.size() > 0) {
                View view = b2.get(optString2);
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = viewGroup.getChildAt(i2);
                        if (childAt instanceof WindVaneWebView) {
                            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) (WindVaneWebView) childAt, optString3, Base64.encodeToString(optJSONObject2.toString().getBytes(), 2));
                            b(obj, optString2);
                            o0.a("OperateViews", "webviewFireEvent instanceId = " + optString2);
                            return;
                        }
                    }
                }
                a(obj, "instanceId not exist");
                o0.a("OperateViews", "webviewFireEvent failed: instanceId not exist instanceId = " + optString2);
                return;
            }
            a(obj, "unitId not exist");
            o0.a("OperateViews", "webviewFireEvent failed: unitId not exist");
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "webviewFireEvent failed: "), th, "OperateViews");
        }
    }

    public void L(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String e2 = e(optString2);
            if (TextUtils.isEmpty(e2) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b) != null) {
                e2 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                a(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> b2 = b(optString, e2);
            if (b2.containsKey(optString2)) {
                View view = b2.get(optString2);
                if (!(view instanceof MBridgeBTWebView)) {
                    a(obj, "view not exist");
                    o0.a("OperateViews", "webviewGoBack failed view not exist instanceId = " + optString2);
                } else if (((MBridgeBTWebView) view).webviewGoBack()) {
                    b(obj, optString2);
                    o0.a("OperateViews", "webviewGoBack instanceId = " + optString2);
                } else {
                    a(obj, "webviewGoBack failed");
                    o0.a("OperateViews", "webviewGoBack failed instanceId = " + optString2);
                }
            } else {
                a(obj, "instanceId not exist");
                o0.a("OperateViews", "webviewGoBack failed instanceId not exist instanceId = " + optString2);
            }
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "webviewGoBack failed: "), th, "OperateViews");
        }
    }

    public void M(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String e2 = e(optString2);
            if (TextUtils.isEmpty(e2) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b) != null) {
                e2 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                a(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> b2 = b(optString, e2);
            if (b2.containsKey(optString2)) {
                View view = b2.get(optString2);
                if (!(view instanceof MBridgeBTWebView)) {
                    a(obj, "view not exist");
                    o0.a("OperateViews", "webviewGoForward failed view not exist instanceId = " + optString2);
                } else if (((MBridgeBTWebView) view).webviewGoForward()) {
                    b(obj, optString2);
                    o0.a("OperateViews", "webviewGoForward instanceId = " + optString2);
                } else {
                    a(obj, "webviewGoForward failed");
                    o0.a("OperateViews", "webviewGoForward failed instanceId = " + optString2);
                }
            } else {
                a(obj, "instanceId not exist");
                o0.a("OperateViews", "webviewGoForward failed instanceId not exist instanceId = " + optString2);
            }
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "webviewGoForward failed: "), th, "OperateViews");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v9, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v6, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v9, resolved type: org.json.JSONObject} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v18, resolved type: android.graphics.Rect} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v20, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v13, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void N(java.lang.Object r19, org.json.JSONObject r20) {
        /*
            r18 = this;
            r1 = r18
            r2 = r19
            r0 = r20
            java.lang.String r3 = "unitId"
            java.lang.String r4 = "OperateViews"
            java.lang.String r5 = r0.optString(r3)     // Catch:{ all -> 0x002a }
            java.lang.String r6 = "id"
            java.lang.String r6 = r0.optString(r6)     // Catch:{ all -> 0x002a }
            java.lang.String r7 = r1.e(r6)     // Catch:{ all -> 0x002a }
            boolean r8 = android.text.TextUtils.isEmpty(r7)     // Catch:{ all -> 0x002a }
            if (r8 == 0) goto L_0x002e
            r8 = r2
            com.mbridge.msdk.mbsignalcommon.windvane.a r8 = (com.mbridge.msdk.mbsignalcommon.windvane.a) r8     // Catch:{ all -> 0x002a }
            com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView r8 = r8.f5750b     // Catch:{ all -> 0x002a }
            if (r8 == 0) goto L_0x002e
            java.lang.String r7 = r8.getRid()     // Catch:{ all -> 0x002a }
            goto L_0x002e
        L_0x002a:
            r0 = move-exception
            r3 = r4
            goto L_0x0194
        L_0x002e:
            java.lang.String r8 = "data"
            org.json.JSONObject r8 = r0.optJSONObject(r8)     // Catch:{ all -> 0x002a }
            if (r8 != 0) goto L_0x003c
            java.lang.String r0 = "data is empty"
            r1.a((java.lang.Object) r2, (java.lang.String) r0)     // Catch:{ all -> 0x002a }
            return
        L_0x003c:
            java.lang.String r9 = "content"
            org.json.JSONObject r8 = r8.optJSONObject(r9)     // Catch:{ all -> 0x002a }
            if (r8 != 0) goto L_0x004a
            java.lang.String r0 = "content is empty"
            r1.a((java.lang.Object) r2, (java.lang.String) r0)     // Catch:{ all -> 0x002a }
            return
        L_0x004a:
            java.lang.String r9 = "fileURL"
            java.lang.String r9 = r8.optString(r9)     // Catch:{ all -> 0x002a }
            java.lang.String r10 = "filePath"
            java.lang.String r10 = r8.optString(r10)     // Catch:{ all -> 0x002a }
            java.lang.String r11 = "html"
            java.lang.String r11 = r8.optString(r11)     // Catch:{ all -> 0x002a }
            boolean r12 = android.text.TextUtils.isEmpty(r9)     // Catch:{ all -> 0x002a }
            if (r12 == 0) goto L_0x0074
            boolean r12 = android.text.TextUtils.isEmpty(r10)     // Catch:{ all -> 0x002a }
            if (r12 == 0) goto L_0x0074
            boolean r12 = android.text.TextUtils.isEmpty(r11)     // Catch:{ all -> 0x002a }
            if (r12 == 0) goto L_0x0074
            java.lang.String r0 = "url is empty"
            r1.a((java.lang.Object) r2, (java.lang.String) r0)     // Catch:{ all -> 0x002a }
            return
        L_0x0074:
            java.lang.String r12 = "campaigns"
            org.json.JSONArray r12 = r8.optJSONArray(r12)     // Catch:{ all -> 0x002a }
            java.util.ArrayList r13 = new java.util.ArrayList     // Catch:{ all -> 0x002a }
            r13.<init>()     // Catch:{ all -> 0x002a }
            if (r12 == 0) goto L_0x00a5
            int r15 = r12.length()     // Catch:{ all -> 0x002a }
            if (r15 <= 0) goto L_0x00a5
            int r15 = r12.length()     // Catch:{ all -> 0x002a }
            r14 = 0
        L_0x008c:
            if (r14 >= r15) goto L_0x00a5
            org.json.JSONObject r16 = r12.getJSONObject(r14)     // Catch:{ all -> 0x002a }
            r17 = r12
            com.mbridge.msdk.foundation.entity.CampaignEx r12 = com.mbridge.msdk.foundation.entity.CampaignEx.parseCampaignWithBackData(r16)     // Catch:{ all -> 0x002a }
            if (r12 == 0) goto L_0x00a0
            r12.setCampaignUnitId(r5)     // Catch:{ all -> 0x002a }
            r13.add(r12)     // Catch:{ all -> 0x002a }
        L_0x00a0:
            int r14 = r14 + 1
            r12 = r17
            goto L_0x008c
        L_0x00a5:
            java.lang.String r3 = r8.optString(r3)     // Catch:{ all -> 0x002a }
            java.lang.String r12 = "unitSetting"
            org.json.JSONObject r12 = r8.optJSONObject(r12)     // Catch:{ all -> 0x002a }
            com.mbridge.msdk.videocommon.setting.c r12 = com.mbridge.msdk.videocommon.setting.c.a((org.json.JSONObject) r12)     // Catch:{ all -> 0x002a }
            if (r12 == 0) goto L_0x00b8
            r12.h((java.lang.String) r3)     // Catch:{ all -> 0x002a }
        L_0x00b8:
            java.lang.String r3 = "rect"
            org.json.JSONObject r0 = r0.optJSONObject(r3)     // Catch:{ all -> 0x002a }
            android.graphics.Rect r3 = new android.graphics.Rect     // Catch:{ all -> 0x002a }
            r14 = -999(0xfffffffffffffc19, float:NaN)
            r3.<init>(r14, r14, r14, r14)     // Catch:{ all -> 0x002a }
            if (r0 == 0) goto L_0x00ff
            java.lang.String r3 = "left"
            int r3 = r0.optInt(r3, r14)     // Catch:{ all -> 0x00fb }
            java.lang.String r15 = "top"
            int r15 = r0.optInt(r15, r14)     // Catch:{ all -> 0x00fb }
            r16 = r4
            java.lang.String r4 = "right"
            int r4 = r0.optInt(r4, r14)     // Catch:{ all -> 0x00f4 }
            java.lang.String r2 = "bottom"
            int r2 = r0.optInt(r2, r14)     // Catch:{ all -> 0x00f4 }
            android.graphics.Rect r14 = new android.graphics.Rect     // Catch:{ all -> 0x00f4 }
            r14.<init>(r3, r15, r4, r2)     // Catch:{ all -> 0x00f4 }
            java.lang.String r2 = "width"
            int r2 = r0.optInt(r2)     // Catch:{ all -> 0x00f4 }
            java.lang.String r3 = "height"
            int r0 = r0.optInt(r3)     // Catch:{ all -> 0x00f4 }
            r3 = r14
            goto L_0x0103
        L_0x00f4:
            r0 = move-exception
        L_0x00f5:
            r2 = r19
        L_0x00f7:
            r3 = r16
            goto L_0x0194
        L_0x00fb:
            r0 = move-exception
            r16 = r4
            goto L_0x00f5
        L_0x00ff:
            r16 = r4
            r0 = 0
            r2 = 0
        L_0x0103:
            java.lang.String r4 = "refreshCache"
            r14 = 0
            int r4 = r8.optInt(r4, r14)     // Catch:{ all -> 0x00f4 }
            java.util.LinkedHashMap r5 = r1.b((java.lang.String) r5, (java.lang.String) r7)     // Catch:{ all -> 0x00f4 }
            boolean r7 = r5.containsKey(r6)     // Catch:{ all -> 0x00f4 }
            if (r7 == 0) goto L_0x0176
            java.lang.Object r5 = r5.get(r6)     // Catch:{ all -> 0x00f4 }
            android.view.View r5 = (android.view.View) r5     // Catch:{ all -> 0x00f4 }
            boolean r7 = r5 instanceof com.mbridge.msdk.video.bt.module.MBridgeBTWebView     // Catch:{ all -> 0x00f4 }
            if (r7 == 0) goto L_0x0158
            com.mbridge.msdk.video.bt.module.MBridgeBTWebView r5 = (com.mbridge.msdk.video.bt.module.MBridgeBTWebView) r5     // Catch:{ all -> 0x00f4 }
            r5.setHtml(r11)     // Catch:{ all -> 0x00f4 }
            r5.setFilePath(r10)     // Catch:{ all -> 0x00f4 }
            r5.setFileURL(r9)     // Catch:{ all -> 0x00f4 }
            r5.setRect(r3)     // Catch:{ all -> 0x00f4 }
            r5.setLayout(r2, r0)     // Catch:{ all -> 0x00f4 }
            r5.setCampaigns(r13)     // Catch:{ all -> 0x00f4 }
            r5.setRewardUnitSetting(r12)     // Catch:{ all -> 0x00f4 }
            r5.webviewLoad(r4)     // Catch:{ all -> 0x00f4 }
            r2 = r19
            r1.b((java.lang.Object) r2, (java.lang.String) r6)     // Catch:{ all -> 0x0156 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x0156 }
            r0.<init>()     // Catch:{ all -> 0x0156 }
            java.lang.String r3 = "webviewLoad instanceId = "
            r0.append(r3)     // Catch:{ all -> 0x0156 }
            r0.append(r6)     // Catch:{ all -> 0x0156 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0156 }
            r3 = r16
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r3, (java.lang.String) r0)     // Catch:{ all -> 0x0154 }
            goto L_0x019d
        L_0x0154:
            r0 = move-exception
            goto L_0x0194
        L_0x0156:
            r0 = move-exception
            goto L_0x00f7
        L_0x0158:
            r2 = r19
            r3 = r16
            java.lang.String r0 = "view not exist"
            r1.a((java.lang.Object) r2, (java.lang.String) r0)     // Catch:{ all -> 0x0154 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x0154 }
            r0.<init>()     // Catch:{ all -> 0x0154 }
            java.lang.String r4 = "webviewLoad failed: view not exist instanceId = "
            r0.append(r4)     // Catch:{ all -> 0x0154 }
            r0.append(r6)     // Catch:{ all -> 0x0154 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0154 }
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r3, (java.lang.String) r0)     // Catch:{ all -> 0x0154 }
            goto L_0x019d
        L_0x0176:
            r2 = r19
            r3 = r16
            java.lang.String r0 = "instanceId not exist"
            r1.a((java.lang.Object) r2, (java.lang.String) r0)     // Catch:{ all -> 0x0154 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x0154 }
            r0.<init>()     // Catch:{ all -> 0x0154 }
            java.lang.String r4 = "webviewLoad failed: instanceId not exist instanceId = "
            r0.append(r4)     // Catch:{ all -> 0x0154 }
            r0.append(r6)     // Catch:{ all -> 0x0154 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0154 }
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r3, (java.lang.String) r0)     // Catch:{ all -> 0x0154 }
            goto L_0x019d
        L_0x0194:
            java.lang.String r4 = "webviewLoad failed: "
            java.lang.StringBuilder r2 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.OooO00o(r0, r1, r2, r4)
            oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.OooOOO0(r2, r0, r3)
        L_0x019d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.bt.component.a.N(java.lang.Object, org.json.JSONObject):void");
    }

    public void O(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String e2 = e(optString2);
            if (TextUtils.isEmpty(e2) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b) != null) {
                e2 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                a(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> b2 = b(optString, e2);
            if (b2.containsKey(optString2)) {
                View view = b2.get(optString2);
                if (!(view instanceof MBridgeBTWebView)) {
                    a(obj, "view not exist");
                    o0.a("OperateViews", "webviewReload failed view not exist instanceId = " + optString2);
                } else if (((MBridgeBTWebView) view).webviewReload()) {
                    b(obj, optString2);
                    o0.a("OperateViews", "webviewReload instanceId = " + optString2);
                } else {
                    a(obj, "reload failed");
                    o0.a("OperateViews", "webviewReload failed reload failed instanceId = " + optString2);
                }
            } else {
                a(obj, "instanceId not exist");
                o0.a("OperateViews", "webviewReload failed instanceId not exist instanceId = " + optString2);
            }
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "webviewReload failed: "), th, "OperateViews");
        }
    }

    public String b() {
        h++;
        return String.valueOf(h);
    }

    public CampaignEx c(String str) {
        if (c.containsKey(str)) {
            return c.get(str);
        }
        return null;
    }

    public void d(String str, String str2) {
        f6045b.put(str, str2);
    }

    public String e(String str) {
        if (f6045b.containsKey(str)) {
            return f6045b.get(str);
        }
        return "";
    }

    public String f(String str) {
        if (e.containsKey(str)) {
            return e.get(str);
        }
        return "";
    }

    public int g(String str) {
        if (f.containsKey(str)) {
            return f.get(str).intValue();
        }
        return 2;
    }

    public void h(String str) {
        g.remove(str);
    }

    public void i(Object obj, JSONObject jSONObject) {
        int i2;
        int i3;
        Rect rect;
        try {
            String optString = jSONObject.optString("unitId");
            if (TextUtils.isEmpty(optString)) {
                a(obj, "unitId is empty");
                return;
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            int optInt = optJSONObject.optInt("delay", 0);
            optJSONObject.optString("fileURL");
            optJSONObject.optString(vc.c.c);
            optJSONObject.optString("html");
            JSONObject optJSONObject2 = optJSONObject.optJSONObject("rect");
            Rect rect2 = new Rect(-999, -999, -999, -999);
            if (optJSONObject2 != null) {
                Rect rect3 = new Rect(optJSONObject2.optInt("left", -999), optJSONObject2.optInt(ViewHierarchyConstants.DIMENSION_TOP_KEY, -999), optJSONObject2.optInt(TtmlNode.RIGHT, -999), optJSONObject2.optInt("bottom", -999));
                int optInt2 = optJSONObject2.optInt("width");
                i2 = optJSONObject2.optInt("height");
                rect = rect3;
                i3 = optInt2;
            } else {
                i3 = 0;
                i2 = 0;
                rect = rect2;
            }
            new Handler(Looper.getMainLooper()).postDelayed(new C0241a(obj, optString, rect, i3, i2), (long) optInt);
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "create view failed："), th, "OperateViews");
        }
    }

    public void j(Object obj, JSONObject jSONObject) {
        int i2;
        int i3;
        Rect rect;
        try {
            String optString = jSONObject.optString("unitId");
            if (TextUtils.isEmpty(optString)) {
                a(obj, "unitId is empty");
                return;
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            int optInt = optJSONObject.optInt("delay", 0);
            String optString2 = optJSONObject.optString("fileURL");
            String optString3 = optJSONObject.optString(vc.c.c);
            String optString4 = optJSONObject.optString("html");
            JSONObject optJSONObject2 = optJSONObject.optJSONObject("rect");
            Rect rect2 = new Rect(-999, -999, -999, -999);
            if (optJSONObject2 != null) {
                Rect rect3 = new Rect(optJSONObject2.optInt("left", -999), optJSONObject2.optInt(ViewHierarchyConstants.DIMENSION_TOP_KEY, -999), optJSONObject2.optInt(TtmlNode.RIGHT, -999), optJSONObject2.optInt("bottom", -999));
                int optInt2 = optJSONObject2.optInt("width");
                i2 = optJSONObject2.optInt("height");
                rect = rect3;
                i3 = optInt2;
            } else {
                i3 = 0;
                i2 = 0;
                rect = rect2;
            }
            new Handler(Looper.getMainLooper()).postDelayed(new b(obj, optString, optString2, optString3, optString4, rect, i3, i2), (long) optInt);
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "createWebview failed："), th, "OperateViews");
        }
    }

    public void k(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            if (jSONObject.optJSONObject("data") != null) {
                if (!TextUtils.isEmpty(optString)) {
                    String e2 = e(optString2);
                    if (TextUtils.isEmpty(e2) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b) != null) {
                        e2 = windVaneWebView.getRid();
                    }
                    LinkedHashMap<String, View> b2 = b(optString, e2);
                    if (b2 == null || !b2.containsKey(optString2)) {
                        a(obj, "unitId or instanceId not exist");
                        o0.a("OperateViews", "destroyComponent failed");
                        return;
                    }
                    View view = b2.get(optString2);
                    b2.remove(optString2);
                    if (!(view == null || view.getParent() == null)) {
                        ViewGroup viewGroup = (ViewGroup) view.getParent();
                        if (viewGroup != null) {
                            viewGroup.removeView(view);
                        }
                        if (view instanceof ViewGroup) {
                            ViewGroup viewGroup2 = (ViewGroup) view;
                            if (viewGroup2.getChildCount() > 0) {
                                int childCount = viewGroup2.getChildCount();
                                for (int i2 = 0; i2 < childCount; i2++) {
                                    View childAt = viewGroup2.getChildAt(i2);
                                    if (childAt instanceof MBridgeBTWebView) {
                                        b2.remove(((MBridgeBTWebView) childAt).getInstanceId());
                                        ((MBridgeBTWebView) childAt).onDestory();
                                    } else if (childAt instanceof MBridgeBTVideoView) {
                                        b2.remove(((MBridgeBTVideoView) childAt).getInstanceId());
                                        ((MBridgeBTVideoView) childAt).onDestory();
                                    } else if (childAt instanceof MBTempContainer) {
                                        b2.remove(((MBTempContainer) childAt).getInstanceId());
                                        ((MBTempContainer) childAt).onDestroy();
                                    }
                                }
                            }
                        }
                    }
                    if (view instanceof MBTempContainer) {
                        ((MBTempContainer) view).onDestroy();
                    }
                    if (view instanceof MBridgeBTWebView) {
                        ((MBridgeBTWebView) view).onDestory();
                    }
                    if (view instanceof MBridgeBTVideoView) {
                        ((MBridgeBTVideoView) view).onDestory();
                    }
                    b(obj, optString2);
                    a(obj, "onComponentDestroy", optString2);
                    o0.a("OperateViews", "destroyComponent instanceId = " + optString2);
                    return;
                }
            }
            a(obj, "unidId or data is empty");
        } catch (Throwable th) {
            a(obj, th.getMessage());
            o0.a("OperateViews", "destroyComponent failed");
        }
    }

    public void l(Object obj, JSONObject jSONObject) {
        try {
            jSONObject.optString("unitId");
            String optString = jSONObject.optString("id");
            if (jSONObject.optJSONObject("data") == null) {
                a(obj, "data is empty");
            } else {
                b(obj, optString);
            }
        } catch (Throwable th) {
            a(obj, th.getMessage());
        }
    }

    public void m(Object obj, JSONObject jSONObject) {
        String str;
        String str2;
        String str3;
        String str4;
        int i2;
        boolean z;
        String str5;
        Object obj2 = obj;
        JSONObject jSONObject2 = jSONObject;
        JSONObject jSONObject3 = new JSONObject();
        String str6 = "message";
        String str7 = "code";
        int i3 = 1;
        if (jSONObject2 == null) {
            try {
                jSONObject3.put(str7, 1);
                jSONObject3.put(str6, "params is null");
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj2, Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
            } catch (JSONException e2) {
                o0.a("OperateViews", e2.getMessage());
            }
        } else {
            try {
                jSONObject3.put(str7, 0);
                jSONObject3.put(str6, "");
                JSONArray jSONArray = jSONObject2.getJSONArray("resource");
                if (jSONArray != null) {
                    try {
                        if (jSONArray.length() > 0) {
                            JSONArray jSONArray2 = new JSONArray();
                            int length = jSONArray.length();
                            int i4 = 0;
                            while (i4 < length) {
                                JSONObject jSONObject4 = jSONArray.getJSONObject(i4);
                                String optString = jSONObject4.optString("ref", "");
                                int i5 = jSONObject4.getInt("type");
                                JSONObject jSONObject5 = new JSONObject();
                                JSONArray jSONArray3 = jSONArray;
                                if (i5 == i3) {
                                    if (!TextUtils.isEmpty(optString)) {
                                        JSONObject jSONObject6 = new JSONObject();
                                        l b2 = m.a((f) g.a(com.mbridge.msdk.foundation.controller.c.m().d())).b(optString);
                                        if (b2 != null) {
                                            i2 = length;
                                            o0.a("OperateViews", "VideoBean not null");
                                            jSONObject6.put("type", 1);
                                            str3 = str6;
                                            try {
                                                jSONObject6.put("videoDataLength", b2.d());
                                                String e3 = b2.e();
                                                str4 = str7;
                                                if (TextUtils.isEmpty(e3)) {
                                                    o0.a("OperateViews", "VideoPath null");
                                                    jSONObject6.put("path", "");
                                                    jSONObject6.put("path4Web", "");
                                                } else {
                                                    o0.a("OperateViews", "VideoPath not null");
                                                    jSONObject6.put("path", e3);
                                                    jSONObject6.put("path4Web", e3);
                                                }
                                                if (b2.b() == 5) {
                                                    jSONObject6.put("downloaded", 1);
                                                    z = false;
                                                } else {
                                                    z = false;
                                                    jSONObject6.put("downloaded", 0);
                                                }
                                                jSONObject5.put(optString, jSONObject6);
                                                jSONArray2.put(jSONObject5);
                                            } catch (Throwable th) {
                                                th = th;
                                                str = str3;
                                                str2 = str4;
                                                jSONObject3.put(str2, 1);
                                                jSONObject3.put(str, th.getLocalizedMessage());
                                                com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj2, Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
                                            }
                                        } else {
                                            str3 = str6;
                                            str4 = str7;
                                            i2 = length;
                                            z = false;
                                            o0.a("OperateViews", "VideoBean null");
                                        }
                                        i4++;
                                        jSONArray = jSONArray3;
                                        boolean z2 = z;
                                        length = i2;
                                        str6 = str3;
                                        str7 = str4;
                                        i3 = 1;
                                    }
                                }
                                str3 = str6;
                                str4 = str7;
                                i2 = length;
                                z = false;
                                if (i5 == 2 && !TextUtils.isEmpty(optString)) {
                                    JSONObject jSONObject7 = new JSONObject();
                                    jSONObject7.put("type", 2);
                                    jSONObject7.put("path", H5DownLoadManager.getInstance().getH5ResAddress(optString) == null ? "" : H5DownLoadManager.getInstance().getH5ResAddress(optString));
                                    jSONObject5.put(optString, jSONObject7);
                                    jSONArray2.put(jSONObject5);
                                    i4++;
                                    jSONArray = jSONArray3;
                                    boolean z22 = z;
                                    length = i2;
                                    str6 = str3;
                                    str7 = str4;
                                    i3 = 1;
                                } else if (i5 != 3 || TextUtils.isEmpty(optString)) {
                                    if (i5 == 4 && !TextUtils.isEmpty(optString)) {
                                        JSONObject jSONObject8 = new JSONObject();
                                        jSONObject8.put("type", 4);
                                        jSONObject8.put("path", s0.a(optString) == null ? "" : s0.a(optString));
                                        jSONObject5.put(optString, jSONObject8);
                                        jSONArray2.put(jSONObject5);
                                    }
                                    i4++;
                                    jSONArray = jSONArray3;
                                    boolean z222 = z;
                                    length = i2;
                                    str6 = str3;
                                    str7 = str4;
                                    i3 = 1;
                                } else {
                                    try {
                                        File file = new File(optString);
                                        if (file.exists() && file.isFile() && file.canRead()) {
                                            o0.a("OperateViews", "getFileInfo Mraid file " + optString);
                                            str5 = "file:////" + optString;
                                            JSONObject jSONObject9 = new JSONObject();
                                            jSONObject9.put("type", 3);
                                            jSONObject9.put("path", str5);
                                            jSONObject5.put(optString, jSONObject9);
                                            jSONArray2.put(jSONObject5);
                                            i4++;
                                            jSONArray = jSONArray3;
                                            boolean z2222 = z;
                                            length = i2;
                                            str6 = str3;
                                            str7 = str4;
                                            i3 = 1;
                                        }
                                    } catch (Throwable th2) {
                                        if (MBridgeConstans.DEBUG) {
                                            th2.printStackTrace();
                                        }
                                    }
                                    str5 = "";
                                    JSONObject jSONObject92 = new JSONObject();
                                    jSONObject92.put("type", 3);
                                    jSONObject92.put("path", str5);
                                    jSONObject5.put(optString, jSONObject92);
                                    jSONArray2.put(jSONObject5);
                                    i4++;
                                    jSONArray = jSONArray3;
                                    boolean z22222 = z;
                                    length = i2;
                                    str6 = str3;
                                    str7 = str4;
                                    i3 = 1;
                                }
                            }
                            String str8 = str6;
                            String str9 = str7;
                            jSONObject3.put("resource", jSONArray2);
                            com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj2, Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
                            return;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        str3 = str6;
                        str4 = str7;
                        str = str3;
                        str2 = str4;
                        jSONObject3.put(str2, 1);
                        jSONObject3.put(str, th.getLocalizedMessage());
                        com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj2, Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
                    }
                }
                String str10 = str6;
                str2 = str7;
                try {
                    jSONObject3.put(str2, 1);
                    str = str10;
                    try {
                        jSONObject3.put(str, "resource is null");
                        com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj2, Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
                    } catch (JSONException e4) {
                        e = e4;
                    }
                } catch (JSONException e5) {
                    e = e5;
                    str = str10;
                    try {
                        o0.a("OperateViews", e.getMessage());
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    str = str10;
                    jSONObject3.put(str2, 1);
                    jSONObject3.put(str, th.getLocalizedMessage());
                    com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj2, Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
                }
            } catch (Throwable th6) {
                th = th6;
                str = str6;
                str2 = str7;
                jSONObject3.put(str2, 1);
                jSONObject3.put(str, th.getLocalizedMessage());
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj2, Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
            }
        }
    }

    public void n(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String e2 = e(optString2);
            if (TextUtils.isEmpty(e2) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b) != null) {
                e2 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                a(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> b2 = b(optString, e2);
            if (b2.containsKey(optString2)) {
                View view = b2.get(optString2);
                if (view != null) {
                    view.setVisibility(8);
                    b(obj, optString2);
                    a(obj, "onHideView", optString2);
                    o0.a("OperateViews", "hideView instanceId = " + optString2);
                    return;
                }
                a(obj, "view not exist");
                o0.a("OperateViews", "hideView failed: view not exist");
                return;
            }
            a(obj, "instanceId not exist");
            o0.a("OperateViews", "hideView failed: instanceId not exist");
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "hideView failed: + "), th, "OperateViews");
        }
    }

    public void o(Object obj, JSONObject jSONObject) {
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject == null) {
                a(obj, "data is empty");
                return;
            }
            CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(optJSONObject);
            if (parseCampaignWithBackData == null) {
                a(obj, "data camapign is empty");
                return;
            }
            a(parseCampaignWithBackData);
            b(obj, "");
        } catch (Throwable th) {
            a(obj, th.getMessage());
        }
    }

    public void p(Object obj, JSONObject jSONObject) {
        Rect rect;
        int i2;
        int i3;
        WindVaneWebView windVaneWebView;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String e2 = e(optString2);
            if (TextUtils.isEmpty(e2) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b) != null) {
                e2 = windVaneWebView.getRid();
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject == null) {
                a(obj, "data is empty");
                return;
            }
            String optString3 = optJSONObject.optString("id");
            LinkedHashMap<String, View> b2 = b(optString, e2);
            if (!b2.containsKey(optString3) || !b2.containsKey(optString2)) {
                a(obj, "instanceId is not exist");
                o0.a("OperateViews", "appendSubView failed: instanceId is not exist");
                return;
            }
            ViewGroup viewGroup = (ViewGroup) b2.get(optString2);
            View view = b2.get(optString3);
            if (viewGroup != null) {
                if (view != null) {
                    JSONObject optJSONObject2 = optJSONObject.optJSONObject("rect");
                    if (view instanceof MBTempContainer) {
                        o0.b("OperateViews", "OperateViews setNotchString = ".concat(String.format("%1$s-%2$s-%3$s-%4$s-%5$s", new Object[]{Integer.valueOf(l), Integer.valueOf(m), Integer.valueOf(n), Integer.valueOf(o), Integer.valueOf(p)})));
                        ((MBTempContainer) view).setNotchPadding(l, m, n, o, p);
                        Iterator<View> it2 = b2.values().iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            View next = it2.next();
                            if (next instanceof MBridgeBTContainer) {
                                c1.a(view);
                                ((MBridgeBTContainer) next).appendSubView((MBridgeBTContainer) next, (MBTempContainer) view, optJSONObject2);
                                break;
                            }
                        }
                    } else {
                        if (optJSONObject2 != null) {
                            Rect rect2 = new Rect(optJSONObject2.optInt("left", -999), optJSONObject2.optInt(ViewHierarchyConstants.DIMENSION_TOP_KEY, -999), optJSONObject2.optInt(TtmlNode.RIGHT, -999), optJSONObject2.optInt("bottom", -999));
                            i3 = optJSONObject2.optInt("width");
                            i2 = optJSONObject2.optInt("height");
                            rect = rect2;
                        } else if (view instanceof BTBaseView) {
                            rect = ((BTBaseView) view).getRect();
                            i3 = ((BTBaseView) view).getViewWidth();
                            i2 = ((BTBaseView) view).getViewHeight();
                        } else {
                            i3 = 0;
                            rect = null;
                            i2 = 0;
                        }
                        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                        if (viewGroup instanceof FrameLayout) {
                            layoutParams = new FrameLayout.LayoutParams(-1, -1);
                        } else if (viewGroup instanceof RelativeLayout) {
                            layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                        } else if (viewGroup instanceof LinearLayout) {
                            layoutParams = new LinearLayout.LayoutParams(-1, -1);
                        }
                        viewGroup.addView(view, a(layoutParams, rect, i3, i2));
                    }
                    b(obj, optString2);
                    a(obj, "onAppendView", optString2);
                    o0.a("OperateViews", "appendSubView parentId = " + optString2 + " childId = " + optString3);
                    return;
                }
            }
            a(obj, "view is not exist");
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "appendSubView failed: "), th, "OperateViews");
        }
    }

    public void q(Object obj, JSONObject jSONObject) {
        Rect rect;
        int i2;
        int i3;
        WindVaneWebView windVaneWebView;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String e2 = e(optString2);
            if (TextUtils.isEmpty(e2) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b) != null) {
                e2 = windVaneWebView.getRid();
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject != null) {
                if (!TextUtils.isEmpty(optString)) {
                    String optString3 = optJSONObject.optString("id");
                    LinkedHashMap<String, View> b2 = b(optString, e2);
                    if (!b2.containsKey(optString2) || !b2.containsKey(optString3)) {
                        a(obj, "instanceId is not exist");
                        o0.a("OperateViews", "appendViewTo failed: instanceId is not exist");
                        return;
                    }
                    ViewGroup viewGroup = (ViewGroup) b2.get(optString3);
                    View view = b2.get(optString2);
                    if (viewGroup != null) {
                        if (view != null) {
                            JSONObject optJSONObject2 = optJSONObject.optJSONObject("rect");
                            if (view instanceof MBTempContainer) {
                                Iterator<View> it2 = b2.values().iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    View next = it2.next();
                                    if (next instanceof MBridgeBTContainer) {
                                        c1.a(view);
                                        ((MBridgeBTContainer) next).appendSubView((MBridgeBTContainer) next, (MBTempContainer) view, optJSONObject2);
                                        break;
                                    }
                                }
                            } else {
                                if (optJSONObject2 != null) {
                                    Rect rect2 = new Rect(optJSONObject2.optInt("left", -999), optJSONObject2.optInt(ViewHierarchyConstants.DIMENSION_TOP_KEY, -999), optJSONObject2.optInt(TtmlNode.RIGHT, -999), optJSONObject2.optInt("bottom", -999));
                                    i3 = optJSONObject2.optInt("width");
                                    i2 = optJSONObject2.optInt("height");
                                    rect = rect2;
                                } else if (view instanceof BTBaseView) {
                                    rect = ((BTBaseView) view).getRect();
                                    i3 = ((BTBaseView) view).getViewWidth();
                                    i2 = ((BTBaseView) view).getViewHeight();
                                } else {
                                    i3 = 0;
                                    rect = null;
                                    i2 = 0;
                                }
                                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                                if (viewGroup instanceof FrameLayout) {
                                    layoutParams = new FrameLayout.LayoutParams(-1, -1);
                                } else if (viewGroup instanceof RelativeLayout) {
                                    layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                                } else if (viewGroup instanceof LinearLayout) {
                                    layoutParams = new LinearLayout.LayoutParams(-1, -1);
                                }
                                viewGroup.addView(view, a(layoutParams, rect, i3, i2));
                            }
                            b(obj, optString2);
                            a(obj, "onAppendViewTo", optString2);
                            o0.a("OperateViews", "appendViewTo parentId = " + optString3 + " childId = " + optString2);
                            return;
                        }
                    }
                    a(obj, "view is not exist");
                    return;
                }
            }
            a(obj, "unitId or data is empty");
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "appendViewTo failed: "), th, "OperateViews");
        }
    }

    public void r(Object obj, JSONObject jSONObject) {
        Rect rect;
        int i2;
        int i3;
        WindVaneWebView windVaneWebView;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String e2 = e(optString2);
            if (TextUtils.isEmpty(e2) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b) != null) {
                e2 = windVaneWebView.getRid();
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject == null) {
                a(obj, "data is empty");
                return;
            }
            String optString3 = optJSONObject.optString("targetComponentId");
            JSONObject optJSONObject2 = optJSONObject.optJSONObject("rect");
            LinkedHashMap<String, View> b2 = b(optString, e2);
            if (!b2.containsKey(optString2) || !b2.containsKey(optString3)) {
                a(obj, "instanceId not exist");
                o0.a("OperateViews", "insertViewAbove failed: instanceId not exist instanceId = " + optString2);
                return;
            }
            View view = b2.get(optString2);
            View view2 = b2.get(optString3);
            if (view2 == null || view2.getParent() == null) {
                a(obj, "view not exist");
                o0.a("OperateViews", "insertViewAbove failed: view not exist instanceId = " + optString2);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view2.getParent();
            int indexOfChild = viewGroup.indexOfChild(view2);
            if (optJSONObject2 != null) {
                Rect rect2 = new Rect(optJSONObject2.optInt("left", -999), optJSONObject2.optInt(ViewHierarchyConstants.DIMENSION_TOP_KEY, -999), optJSONObject2.optInt(TtmlNode.RIGHT, -999), optJSONObject2.optInt("bottom", -999));
                i3 = optJSONObject2.optInt("width");
                i2 = optJSONObject2.optInt("height");
                rect = rect2;
            } else if (view instanceof BTBaseView) {
                rect = ((BTBaseView) view).getRect();
                i3 = ((BTBaseView) view).getViewWidth();
                i2 = ((BTBaseView) view).getViewHeight();
            } else {
                i3 = 0;
                rect = null;
                i2 = 0;
            }
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (viewGroup instanceof FrameLayout) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            } else if (viewGroup instanceof RelativeLayout) {
                layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            } else if (viewGroup instanceof LinearLayout) {
                layoutParams = new LinearLayout.LayoutParams(-1, -1);
            }
            viewGroup.addView(view, indexOfChild + 1, a(layoutParams, rect, i3, i2));
            b(obj, optString2);
            a(obj, "onInsertViewAbove", optString2);
            o0.a("OperateViews", "insertViewAbove instanceId = " + optString2 + " brotherId = " + optString3);
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "insertViewAbove failed: "), th, "OperateViews");
        }
    }

    public void s(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String e2 = e(optString2);
            if (TextUtils.isEmpty(e2) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b) != null) {
                e2 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                a(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> b2 = b(optString, e2);
            if (b2.containsKey(optString2)) {
                View view = b2.get(optString2);
                if (view instanceof MBridgeBTVideoView) {
                    int mute = ((MBridgeBTVideoView) view).getMute();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", i);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("id", optString2);
                    jSONObject3.put(CampaignEx.JSON_NATIVE_VIDEO_MUTE, mute);
                    jSONObject2.put("data", jSONObject3);
                    com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                    o0.a("OperateViews", "playerGetMuteState successed mute = " + mute);
                    return;
                }
                a(obj, "instanceId is not player");
                o0.a("OperateViews", "playerGetMuteState failed instanceId is not player");
                return;
            }
            a(obj, "instanceId not exist");
            o0.a("OperateViews", "playerGetMuteState failed instanceId not exist");
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "playerGetMuteState failed: "), th, "OperateViews");
        }
    }

    public void t(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String e2 = e(optString2);
            if (TextUtils.isEmpty(e2) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b) != null) {
                e2 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                a(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> b2 = b(optString, e2);
            if (b2.containsKey(optString2)) {
                View view = b2.get(optString2);
                if (!(view instanceof MBridgeBTVideoView)) {
                    a(obj, "instanceId is not player");
                    o0.a("OperateViews", "playerMute failed: instanceId is not player");
                } else if (((MBridgeBTVideoView) view).playMute()) {
                    b(obj, optString2);
                    o0.a("OperateViews", "playerMute success");
                } else {
                    a(obj, "set mute failed");
                    o0.a("OperateViews", "playerMute failed set mute failed");
                }
            } else {
                a(obj, "instanceId not exist");
                o0.a("OperateViews", "playerMute failed: instanceId is not exist");
            }
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "playerMute failed: "), th, "OperateViews");
        }
    }

    public void u(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String e2 = e(optString2);
            if (TextUtils.isEmpty(e2) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b) != null) {
                e2 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                a(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> b2 = b(optString, e2);
            if (b2.containsKey(optString2)) {
                View view = b2.get(optString2);
                if (view instanceof MBridgeBTVideoView) {
                    ((MBridgeBTVideoView) view).pause();
                    b(obj, optString2);
                    o0.a("OperateViews", "playerPause success");
                    return;
                }
                a(obj, "instanceId is not player");
                o0.a("OperateViews", "playerPause failed instanceId is not player instanceId = " + optString2);
                return;
            }
            a(obj, "instanceId not exit");
            o0.a("OperateViews", "playerPause failed instanceId not exit instanceId = " + optString2);
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "playerPause failed: "), th, "OperateViews");
        }
    }

    public void v(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String e2 = e(optString2);
            if (TextUtils.isEmpty(e2) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b) != null) {
                e2 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                a(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> b2 = b(optString, e2);
            if (b2.containsKey(optString2)) {
                View view = b2.get(optString2);
                if (view instanceof MBridgeBTVideoView) {
                    MBridgeBTVideoView mBridgeBTVideoView = (MBridgeBTVideoView) view;
                    MBridgeBTContainer a2 = a(optString, e2);
                    if (a2 != null) {
                        mBridgeBTVideoView.setAdEvents(a2.getAdEvents());
                        mBridgeBTVideoView.setAdSession(a2.getAdSession());
                        mBridgeBTVideoView.setVideoEvents(a2.getVideoEvents());
                    }
                    mBridgeBTVideoView.play();
                    b(obj, optString2);
                    o0.a("OperateViews", "playerPlay success");
                    return;
                }
                a(obj, "instanceId is not player");
                o0.a("OperateViews", "playerPlay failed instanceId is not player instanceId = " + optString2);
                return;
            }
            a(obj, "instanceId not exit");
            o0.a("OperateViews", "playerPlay failed instanceId not exit instanceId = " + optString2);
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "playerPlay failed: "), th, "OperateViews");
        }
    }

    public void w(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String e2 = e(optString2);
            if (TextUtils.isEmpty(e2) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b) != null) {
                e2 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                a(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> b2 = b(optString, e2);
            if (b2.containsKey(optString2)) {
                View view = b2.get(optString2);
                if (view instanceof MBridgeBTVideoView) {
                    ((MBridgeBTVideoView) view).resume();
                    b(obj, optString2);
                    o0.a("OperateViews", "playerResume success");
                    return;
                }
                a(obj, "instanceId is not player");
                o0.a("OperateViews", "playerResume failed instanceId is not player instanceId = " + optString2);
                return;
            }
            a(obj, "instanceId not exit");
            o0.a("OperateViews", "playerResume failed instanceId not exit instanceId = " + optString2);
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "playerResume failed: "), th, "OperateViews");
        }
    }

    public void x(Object obj, JSONObject jSONObject) {
        try {
            jSONObject.optString("unitId");
            jSONObject.optString("id");
            if (jSONObject.optJSONObject("data") == null) {
                a(obj, "data is empty");
            } else {
                a(obj, "android mediaPlayer not support setScaleType");
            }
        } catch (Throwable th) {
            a(obj, th.getMessage());
        }
    }

    public void y(Object obj, JSONObject jSONObject) {
        try {
            jSONObject.optString("unitId");
            if (jSONObject.optJSONObject("data") == null) {
                a(obj, "data is empty");
            }
        } catch (Throwable th) {
            a(obj, th.getMessage());
        }
    }

    public void z(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String e2 = e(optString2);
            if (TextUtils.isEmpty(e2) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b) != null) {
                e2 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                a(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> b2 = b(optString, e2);
            if (b2.containsKey(optString2)) {
                View view = b2.get(optString2);
                if (view instanceof MBridgeBTVideoView) {
                    ((MBridgeBTVideoView) view).stop();
                    b(obj, optString2);
                    o0.a("OperateViews", "playerStop success");
                    return;
                }
                a(obj, "instanceId is not player");
                o0.a("OperateViews", "playerStop failed instanceId is not player instanceId = " + optString2);
                return;
            }
            a(obj, "instanceId not exit");
            o0.a("OperateViews", "playerStop failed instanceId not exit instanceId = " + optString2);
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "playerStop failed: "), th, "OperateViews");
        }
    }

    public com.mbridge.msdk.videocommon.setting.c d(String str) {
        if (d.containsKey(str)) {
            return d.get(str);
        }
        return null;
    }

    public void h(Object obj, JSONObject jSONObject) {
        String str;
        WindVaneWebView windVaneWebView;
        Object obj2 = obj;
        JSONObject jSONObject2 = jSONObject;
        String str2 = "OperateViews";
        try {
            String optString = jSONObject2.optString("unitId");
            JSONObject optJSONObject = jSONObject2.optJSONObject("data");
            if (optJSONObject != null) {
                if (!TextUtils.isEmpty(optString)) {
                    int optInt = optJSONObject.optInt(CampaignEx.JSON_NATIVE_VIDEO_MUTE);
                    String str3 = "";
                    CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(optJSONObject.optJSONObject("campaign"));
                    if (parseCampaignWithBackData != null && !TextUtils.isEmpty(optString)) {
                        parseCampaignWithBackData.setCampaignUnitId(optString);
                        str3 = parseCampaignWithBackData.getRequestId();
                    }
                    com.mbridge.msdk.videocommon.setting.c a2 = com.mbridge.msdk.videocommon.setting.c.a(optJSONObject.optJSONObject("unitSetting"));
                    if (a2 != null) {
                        a2.h(optString);
                    }
                    String optString2 = optJSONObject.optString("userId");
                    if (TextUtils.isEmpty(str3) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj2).f5750b) != null) {
                        str3 = windVaneWebView.getRid();
                    }
                    LinkedHashMap<String, View> b2 = b(optString, str3);
                    String b3 = b();
                    f6045b.put(b3, str3);
                    MBTempContainer mBTempContainer = new MBTempContainer(com.mbridge.msdk.foundation.controller.c.m().d());
                    k kVar = (k) ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj2).f5750b.getObject();
                    mBTempContainer.setAdEvents(kVar.j());
                    mBTempContainer.setAdSession(kVar.k());
                    mBTempContainer.setVideoEvents(kVar.o());
                    mBTempContainer.setInstanceId(b3);
                    mBTempContainer.setUnitId(optString);
                    mBTempContainer.setCampaign(parseCampaignWithBackData);
                    mBTempContainer.setRewardUnitSetting(a2);
                    mBTempContainer.setBigOffer(true);
                    if (!TextUtils.isEmpty(optString2)) {
                        mBTempContainer.setUserId(optString2);
                    }
                    JSONObject optJSONObject2 = optJSONObject.optJSONObject(s.j);
                    if (optJSONObject2 != null) {
                        try {
                            String optString3 = optJSONObject2.optString("id");
                            str = str2;
                            com.mbridge.msdk.videocommon.entity.c cVar = new com.mbridge.msdk.videocommon.entity.c(optJSONObject2.optString("name"), optJSONObject2.optInt("amount"));
                            if (!TextUtils.isEmpty(optString3)) {
                                mBTempContainer.setRewardId(optString3);
                            }
                            if (!TextUtils.isEmpty(cVar.c())) {
                                mBTempContainer.setReward(cVar);
                            }
                        } catch (Throwable th) {
                            th = th;
                            str2 = str;
                            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj2, "createSubPlayTemplateView failed："), th, str2);
                        }
                    } else {
                        str = str2;
                    }
                    String optString4 = optJSONObject.optString("extra");
                    if (!TextUtils.isEmpty(optString4)) {
                        mBTempContainer.setDeveloperExtraData(optString4);
                    }
                    mBTempContainer.setMute(optInt);
                    b2.put(b3, mBTempContainer);
                    e.put(b3, optString);
                    c.put(b3, parseCampaignWithBackData);
                    d.put(b3, a2);
                    b(obj2, b3);
                    str2 = str;
                    o0.a(str2, "createSubPlayTemplateView instanceId = " + b3);
                    return;
                }
            }
            a(obj2, "unitId or data is empty");
        } catch (Exception e2) {
            o0.b(str2, e2.getMessage());
        } catch (Throwable th2) {
            th = th2;
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj2, "createSubPlayTemplateView failed："), th, str2);
        }
    }

    public void a(String str, Activity activity) {
        g.put(str, activity);
    }

    public void b(String str) {
        if (f.containsKey(str)) {
            f.remove(str);
        }
    }

    public void c(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String e2 = e(optString2);
            if (TextUtils.isEmpty(e2) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b) != null) {
                e2 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                a(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> b2 = b(optString, e2);
            if (b2.containsKey(optString2)) {
                View view = b2.get(optString2);
                if (view == null || view.getParent() == null) {
                    a(obj, "view is null");
                    o0.a("OperateViews", "bringViewToFront failed: view is null");
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    viewGroup.bringChildToFront(view);
                    b(obj, optString2);
                    a(obj, "onBringViewToFront", optString2);
                    o0.a("OperateViews", "bringViewToFront instanceId = " + optString2);
                    return;
                }
                a(obj, "parent is null");
                o0.a("OperateViews", "bringViewToFront failed: parent is null");
                return;
            }
            a(obj, "instanceId is not exist");
            o0.a("OperateViews", "bringViewToFront failed: instanceId is not exist");
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "bringViewToFront failed: "), th, "OperateViews");
        }
    }

    public void g(Object obj, JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("unitId");
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject != null) {
                if (!TextUtils.isEmpty(optString)) {
                    String str = "";
                    CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(optJSONObject.optJSONObject("campaign"));
                    if (parseCampaignWithBackData != null && !TextUtils.isEmpty(optString)) {
                        parseCampaignWithBackData.setCampaignUnitId(optString);
                        str = parseCampaignWithBackData.getRequestId();
                    }
                    int optInt = optJSONObject.optInt("show_time", 0);
                    int optInt2 = optJSONObject.optInt("show_mute", 0);
                    int optInt3 = optJSONObject.optInt("show_close", 0);
                    int optInt4 = optJSONObject.optInt(d9.h.n, 1);
                    int optInt5 = optJSONObject.optInt("show_pgb", 0);
                    MBridgeBTVideoView mBridgeBTVideoView = new MBridgeBTVideoView(com.mbridge.msdk.foundation.controller.c.m().d());
                    k kVar = (k) ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b.getObject();
                    mBridgeBTVideoView.setAdEvents(kVar.j());
                    mBridgeBTVideoView.setAdSession(kVar.k());
                    mBridgeBTVideoView.setVideoEvents(kVar.o());
                    mBridgeBTVideoView.setCampaign(parseCampaignWithBackData);
                    mBridgeBTVideoView.setUnitId(optString);
                    mBridgeBTVideoView.setShowMute(optInt2);
                    mBridgeBTVideoView.setShowTime(optInt);
                    mBridgeBTVideoView.setShowClose(optInt3);
                    mBridgeBTVideoView.setOrientation(optInt4);
                    mBridgeBTVideoView.setProgressBarState(optInt5);
                    WindVaneWebView windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b;
                    if (windVaneWebView != null) {
                        str = windVaneWebView.getRid();
                        mBridgeBTVideoView.setCreateWebView(windVaneWebView);
                    }
                    LinkedHashMap<String, View> b2 = b(optString, str);
                    String b3 = b();
                    f6045b.put(b3, str);
                    mBridgeBTVideoView.setInstanceId(b3);
                    b2.put(b3, mBridgeBTVideoView);
                    mBridgeBTVideoView.preLoadData();
                    if (parseCampaignWithBackData == null) {
                        a(obj, "campaign is null");
                        o0.a("OperateViews", "createPlayerView failed");
                    } else {
                        b(obj, b3);
                        o0.a("OperateViews", "createPlayerView instanceId = " + b3);
                    }
                    b.a().a(b3, mBridgeBTVideoView);
                    return;
                }
            }
            a(obj, "unitId or data is empty");
        } catch (Exception e2) {
            o0.b("OperateViews", e2.getMessage());
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "createPlayerView failed："), th, "OperateViews");
        }
    }

    public void a(String str, int i2) {
        f.put(str, Integer.valueOf(i2));
    }

    public void d(Object obj, JSONObject jSONObject) {
        String str;
        try {
            WindVaneWebView windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b;
            if (windVaneWebView != null) {
                str = windVaneWebView.getRid();
            } else {
                str = "";
            }
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString(d9.h.j0);
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            LinkedHashMap<String, View> b2 = b(optString, str);
            if (b2 == null || b2.size() <= 0) {
                a(obj, "unitId not exist");
                return;
            }
            for (View next : b2.values()) {
                if (next instanceof MBridgeBTWebView) {
                    ((MBridgeBTWebView) next).broadcast(optString2, optJSONObject);
                }
                if (next instanceof MBridgeBTLayout) {
                    ((MBridgeBTLayout) next).broadcast(optString2, optJSONObject);
                }
            }
            b(obj, "");
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "broadcast failed: "), th, "OperateViews");
        }
    }

    /* JADX WARNING: type inference failed for: r6v2, types: [android.view.View] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e(java.lang.Object r10, org.json.JSONObject r11) {
        /*
            r9 = this;
            java.lang.String r0 = "OperateViews"
            java.lang.String r1 = "closeAd failed: unitId or instanceId not exist unitId = "
            java.lang.String r2 = "unitId"
            java.lang.String r2 = r11.optString(r2)     // Catch:{ all -> 0x0026 }
            java.lang.String r3 = "id"
            java.lang.String r3 = r11.optString(r3)     // Catch:{ all -> 0x0026 }
            java.lang.String r4 = r9.e(r3)     // Catch:{ all -> 0x0026 }
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch:{ all -> 0x0026 }
            if (r5 == 0) goto L_0x0029
            r5 = r10
            com.mbridge.msdk.mbsignalcommon.windvane.a r5 = (com.mbridge.msdk.mbsignalcommon.windvane.a) r5     // Catch:{ all -> 0x0026 }
            com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView r5 = r5.f5750b     // Catch:{ all -> 0x0026 }
            if (r5 == 0) goto L_0x0029
            java.lang.String r4 = r5.getRid()     // Catch:{ all -> 0x0026 }
            goto L_0x0029
        L_0x0026:
            r11 = move-exception
            goto L_0x00d4
        L_0x0029:
            java.lang.String r5 = "data"
            org.json.JSONObject r11 = r11.optJSONObject(r5)     // Catch:{ all -> 0x0026 }
            if (r11 != 0) goto L_0x0037
            java.lang.String r11 = "data is empty"
            r9.a((java.lang.Object) r10, (java.lang.String) r11)     // Catch:{ all -> 0x0026 }
            return
        L_0x0037:
            java.util.LinkedHashMap r11 = r9.b((java.lang.String) r2, (java.lang.String) r4)     // Catch:{ all -> 0x0026 }
            int r5 = r11.size()     // Catch:{ all -> 0x0026 }
            if (r5 <= 0) goto L_0x00bf
            java.util.Collection r1 = r11.values()     // Catch:{ all -> 0x0026 }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x0026 }
            r5 = 0
        L_0x004a:
            boolean r6 = r1.hasNext()     // Catch:{ all -> 0x0026 }
            if (r6 == 0) goto L_0x008a
            java.lang.Object r6 = r1.next()     // Catch:{ all -> 0x0026 }
            android.view.View r6 = (android.view.View) r6     // Catch:{ all -> 0x0026 }
            boolean r7 = r6 instanceof com.mbridge.msdk.video.bt.module.MBridgeBTContainer     // Catch:{ all -> 0x0026 }
            if (r7 == 0) goto L_0x005e
            r5 = r6
            com.mbridge.msdk.video.bt.module.MBridgeBTContainer r5 = (com.mbridge.msdk.video.bt.module.MBridgeBTContainer) r5     // Catch:{ all -> 0x0026 }
            goto L_0x004a
        L_0x005e:
            boolean r7 = r6 instanceof com.mbridge.msdk.video.bt.module.MBridgeBTWebView     // Catch:{ all -> 0x0026 }
            if (r7 == 0) goto L_0x0068
            com.mbridge.msdk.video.bt.module.MBridgeBTWebView r6 = (com.mbridge.msdk.video.bt.module.MBridgeBTWebView) r6     // Catch:{ all -> 0x0026 }
            r6.onDestory()     // Catch:{ all -> 0x0026 }
            goto L_0x004a
        L_0x0068:
            boolean r7 = r6 instanceof com.mbridge.msdk.video.bt.module.MBridgeBTVideoView     // Catch:{ all -> 0x0026 }
            if (r7 == 0) goto L_0x0080
            r7 = r6
            com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r7 = (com.mbridge.msdk.video.bt.module.MBridgeBTVideoView) r7     // Catch:{ all -> 0x0026 }
            java.lang.String r7 = r7.getInstanceId()     // Catch:{ all -> 0x0026 }
            com.mbridge.msdk.video.bt.component.b r8 = com.mbridge.msdk.video.bt.component.b.a()     // Catch:{ all -> 0x0026 }
            r8.a(r7)     // Catch:{ all -> 0x0026 }
            com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r6 = (com.mbridge.msdk.video.bt.module.MBridgeBTVideoView) r6     // Catch:{ all -> 0x0026 }
            r6.onDestory()     // Catch:{ all -> 0x0026 }
            goto L_0x004a
        L_0x0080:
            boolean r7 = r6 instanceof com.mbridge.msdk.video.bt.module.MBTempContainer     // Catch:{ all -> 0x0026 }
            if (r7 == 0) goto L_0x004a
            com.mbridge.msdk.video.bt.module.MBTempContainer r6 = (com.mbridge.msdk.video.bt.module.MBTempContainer) r6     // Catch:{ all -> 0x0026 }
            r6.onDestroy()     // Catch:{ all -> 0x0026 }
            goto L_0x004a
        L_0x008a:
            if (r5 == 0) goto L_0x00b4
            r5.onAdClose()     // Catch:{ all -> 0x0026 }
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.LinkedHashMap<java.lang.String, android.view.View>> r1 = a     // Catch:{ all -> 0x0026 }
            r1.remove(r11)     // Catch:{ all -> 0x0026 }
            r11.clear()     // Catch:{ all -> 0x0026 }
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.LinkedHashMap<java.lang.String, android.view.View>> r11 = a     // Catch:{ all -> 0x0026 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0026 }
            r1.<init>()     // Catch:{ all -> 0x0026 }
            r1.append(r2)     // Catch:{ all -> 0x0026 }
            java.lang.String r2 = "_"
            r1.append(r2)     // Catch:{ all -> 0x0026 }
            r1.append(r4)     // Catch:{ all -> 0x0026 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x0026 }
            r11.remove(r1)     // Catch:{ all -> 0x0026 }
            r9.b((java.lang.Object) r10, (java.lang.String) r3)     // Catch:{ all -> 0x0026 }
            return
        L_0x00b4:
            java.lang.String r11 = "not found MBridgeBTContainer"
            r9.a((java.lang.Object) r10, (java.lang.String) r11)     // Catch:{ all -> 0x0026 }
            java.lang.String r11 = "closeAd successed"
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r0, (java.lang.String) r11)     // Catch:{ all -> 0x0026 }
            goto L_0x00dd
        L_0x00bf:
            java.lang.String r11 = "unitId or instanceId not exist"
            r9.a((java.lang.Object) r10, (java.lang.String) r11)     // Catch:{ all -> 0x0026 }
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ all -> 0x0026 }
            r11.<init>(r1)     // Catch:{ all -> 0x0026 }
            r11.append(r2)     // Catch:{ all -> 0x0026 }
            java.lang.String r11 = r11.toString()     // Catch:{ all -> 0x0026 }
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r0, (java.lang.String) r11)     // Catch:{ all -> 0x0026 }
            goto L_0x00dd
        L_0x00d4:
            java.lang.String r1 = "closeAd failed: "
            java.lang.StringBuilder r10 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.OooO00o(r11, r9, r10, r1)
            oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.OooOOO0(r10, r11, r0)
        L_0x00dd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.bt.component.a.e(java.lang.Object, org.json.JSONObject):void");
    }

    public void f(Object obj, JSONObject jSONObject) {
        o0.a("OperateViews", "createNativeEC:" + jSONObject);
        try {
            String optString = jSONObject.optString("unitId");
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject != null) {
                if (!TextUtils.isEmpty(optString)) {
                    String str = "";
                    CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(optJSONObject.optJSONObject("campaign"));
                    if (parseCampaignWithBackData != null && !TextUtils.isEmpty(optString)) {
                        parseCampaignWithBackData.setCampaignUnitId(optString);
                        str = parseCampaignWithBackData.getRequestId();
                    }
                    com.mbridge.msdk.videocommon.setting.c a2 = com.mbridge.msdk.videocommon.setting.c.a(optJSONObject.optJSONObject("unitSetting"));
                    if (a2 != null) {
                        a2.h(optString);
                    }
                    MBridgeBTNativeEC mBridgeBTNativeEC = new MBridgeBTNativeEC(com.mbridge.msdk.foundation.controller.c.m().d());
                    mBridgeBTNativeEC.setCampaign(parseCampaignWithBackData);
                    k kVar = new k((Activity) null, parseCampaignWithBackData);
                    kVar.setUnitId(optString);
                    mBridgeBTNativeEC.setJSCommon(kVar);
                    mBridgeBTNativeEC.setUnitId(optString);
                    mBridgeBTNativeEC.setRewardUnitSetting(a2);
                    WindVaneWebView windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b;
                    if (windVaneWebView != null) {
                        str = windVaneWebView.getRid();
                        mBridgeBTNativeEC.setCreateWebView(windVaneWebView);
                    }
                    LinkedHashMap<String, View> b2 = b(optString, str);
                    String b3 = b();
                    f6045b.put(b3, str);
                    mBridgeBTNativeEC.setInstanceId(b3);
                    b2.put(b3, mBridgeBTNativeEC);
                    mBridgeBTNativeEC.preLoadData();
                    if (parseCampaignWithBackData == null) {
                        a(obj, "campaign is null");
                        o0.a("OperateViews", "createNativeEC failed");
                        return;
                    }
                    b(obj, b3);
                    o0.a("OperateViews", "createNativeEC instanceId = " + b3);
                    return;
                }
            }
            a(obj, "unitId or data is empty");
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "createNativeEC failed："), th, "OperateViews");
        }
    }

    public void a(String str) {
        if (e.containsKey(str)) {
            e.remove(str);
        }
        if (d.containsKey(str)) {
            d.remove(str);
        }
        if (c.containsKey(str)) {
            c.remove(str);
        }
        if (f6045b.containsKey(str)) {
            f6045b.remove(str);
        }
    }

    public synchronized LinkedHashMap<String, View> b(String str, String str2) {
        ConcurrentHashMap<String, LinkedHashMap<String, View>> concurrentHashMap = a;
        if (concurrentHashMap.containsKey(str + "_" + str2)) {
            ConcurrentHashMap<String, LinkedHashMap<String, View>> concurrentHashMap2 = a;
            return concurrentHashMap2.get(str + "_" + str2);
        }
        LinkedHashMap<String, View> linkedHashMap = new LinkedHashMap<>();
        ConcurrentHashMap<String, LinkedHashMap<String, View>> concurrentHashMap3 = a;
        concurrentHashMap3.put(str + "_" + str2, linkedHashMap);
        return linkedHashMap;
    }

    public void b(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", str);
            jSONObject.put("data", jSONObject2);
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            a(obj, e2.getMessage());
            o0.a("OperateViews", e2.getMessage());
        }
    }

    public void a(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", j);
            jSONObject.put("message", str);
            jSONObject.put("data", new JSONObject());
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            o0.a("OperateViews", e2.getMessage());
        }
    }

    public void b(Object obj, JSONObject jSONObject) {
        Rect rect;
        int i2;
        int i3;
        WindVaneWebView windVaneWebView;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String e2 = e(optString2);
            if (TextUtils.isEmpty(e2) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b) != null) {
                e2 = windVaneWebView.getRid();
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject != null) {
                if (!TextUtils.isEmpty(optString)) {
                    String optString3 = optJSONObject.optString("id");
                    LinkedHashMap<String, View> b2 = b(optString, e2);
                    if (!b2.containsKey(optString2) || !b2.containsKey(optString3)) {
                        a(obj, "instanceId is not exist");
                        o0.a("OperateViews", "appendViewTo failed: instanceId is not exist");
                        return;
                    }
                    ViewGroup viewGroup = (ViewGroup) b2.get(optString3);
                    View view = b2.get(optString2);
                    c1.a(view);
                    if (viewGroup != null) {
                        if (view != null) {
                            JSONObject optJSONObject2 = optJSONObject.optJSONObject("rect");
                            if (view instanceof MBTempContainer) {
                                Iterator<View> it2 = b2.values().iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    View next = it2.next();
                                    if (next instanceof MBridgeBTContainer) {
                                        c1.a(view);
                                        ((MBridgeBTContainer) next).appendSubView((MBridgeBTContainer) next, (MBTempContainer) view, optJSONObject2);
                                        break;
                                    }
                                }
                            } else {
                                if (optJSONObject2 != null) {
                                    Rect rect2 = new Rect(optJSONObject2.optInt("left", -999), optJSONObject2.optInt(ViewHierarchyConstants.DIMENSION_TOP_KEY, -999), optJSONObject2.optInt(TtmlNode.RIGHT, -999), optJSONObject2.optInt("bottom", -999));
                                    i3 = optJSONObject2.optInt("width");
                                    i2 = optJSONObject2.optInt("height");
                                    rect = rect2;
                                } else if (view instanceof BTBaseView) {
                                    rect = ((BTBaseView) view).getRect();
                                    i3 = ((BTBaseView) view).getViewWidth();
                                    i2 = ((BTBaseView) view).getViewHeight();
                                } else {
                                    i3 = 0;
                                    rect = null;
                                    i2 = 0;
                                }
                                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                                if (viewGroup instanceof FrameLayout) {
                                    layoutParams = new FrameLayout.LayoutParams(-1, -1);
                                } else if (viewGroup instanceof RelativeLayout) {
                                    layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                                } else if (viewGroup instanceof LinearLayout) {
                                    layoutParams = new LinearLayout.LayoutParams(-1, -1);
                                }
                                ViewGroup.LayoutParams a2 = a(layoutParams, rect, i3, i2);
                                c1.a(view);
                                viewGroup.addView(view, a2);
                            }
                            b(obj, optString2);
                            a(obj, "onAppendViewTo", optString2);
                            o0.a("OperateViews", "appendViewTo parentId = " + optString3 + " childId = " + optString2);
                            return;
                        }
                    }
                    a(obj, "view is not exist");
                    return;
                }
            }
            a(obj, "unitId or data is empty");
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "appendViewTo failed: "), th, "OperateViews");
        }
    }

    public void a(WebView webView, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", j);
            jSONObject.put("message", str);
            jSONObject.put("data", new JSONObject());
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(webView, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            o0.a("OperateViews", e2.getMessage());
        }
    }

    public void a(Object obj, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", str2);
            jSONObject.put("data", jSONObject2);
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(obj, str, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            a(obj, e2.getMessage());
            o0.a("OperateViews", e2.getMessage());
        }
    }

    public void a(WebView webView, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", str2);
            jSONObject.put("data", jSONObject2);
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(webView, str, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            a(webView, e2.getMessage());
            o0.a("OperateViews", e2.getMessage());
        }
    }

    public void c(Object obj, String str) {
        String str2 = str;
        o0.a("OperateViews", "reportUrls:" + str2);
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str2);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    int optInt = jSONObject.optInt("type");
                    String a2 = t0.a(jSONObject.optString("url"), "&tun=", k0.y() + "");
                    int optInt2 = jSONObject.optInt("report");
                    if (optInt2 == 0) {
                        com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), (CampaignEx) null, "", a2, false, optInt != 0);
                    } else {
                        com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), (CampaignEx) null, "", a2, false, optInt != 0, optInt2);
                    }
                }
                try {
                    b(obj, "");
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable th2) {
                th = th2;
                o0.b("OperateViews", "reportUrls", th);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v2, resolved type: android.widget.LinearLayout$LayoutParams} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v5, resolved type: android.widget.LinearLayout$LayoutParams} */
    /* JADX WARNING: type inference failed for: r5v1, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.ViewGroup.LayoutParams a(android.view.ViewGroup.LayoutParams r5, android.graphics.Rect r6, int r7, int r8) {
        /*
            r4 = this;
            r0 = -999(0xfffffffffffffc19, float:NaN)
            if (r6 != 0) goto L_0x0009
            android.graphics.Rect r6 = new android.graphics.Rect
            r6.<init>(r0, r0, r0, r0)
        L_0x0009:
            com.mbridge.msdk.foundation.controller.c r1 = com.mbridge.msdk.foundation.controller.c.m()
            android.content.Context r1 = r1.d()
            if (r1 != 0) goto L_0x0014
            return r5
        L_0x0014:
            boolean r2 = r5 instanceof android.widget.FrameLayout.LayoutParams
            r3 = -1
            if (r2 == 0) goto L_0x005d
            android.widget.FrameLayout$LayoutParams r5 = new android.widget.FrameLayout$LayoutParams
            r5.<init>(r3, r3)
            int r2 = r6.left
            if (r2 == r0) goto L_0x0029
            float r2 = (float) r2
            int r2 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r1, (float) r2)
            r5.leftMargin = r2
        L_0x0029:
            int r2 = r6.top
            if (r2 == r0) goto L_0x0034
            float r2 = (float) r2
            int r2 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r1, (float) r2)
            r5.topMargin = r2
        L_0x0034:
            int r2 = r6.right
            if (r2 == r0) goto L_0x003f
            float r2 = (float) r2
            int r2 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r1, (float) r2)
            r5.rightMargin = r2
        L_0x003f:
            int r6 = r6.bottom
            if (r6 == r0) goto L_0x004a
            float r6 = (float) r6
            int r6 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r1, (float) r6)
            r5.bottomMargin = r6
        L_0x004a:
            if (r7 <= 0) goto L_0x0053
            float r6 = (float) r7
            int r6 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r1, (float) r6)
            r5.width = r6
        L_0x0053:
            if (r8 <= 0) goto L_0x005c
            float r6 = (float) r8
            int r6 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r1, (float) r6)
            r5.height = r6
        L_0x005c:
            return r5
        L_0x005d:
            boolean r2 = r5 instanceof android.widget.RelativeLayout.LayoutParams
            if (r2 == 0) goto L_0x00a5
            android.widget.RelativeLayout$LayoutParams r5 = new android.widget.RelativeLayout$LayoutParams
            r5.<init>(r3, r3)
            int r2 = r6.left
            if (r2 == r0) goto L_0x0071
            float r2 = (float) r2
            int r2 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r1, (float) r2)
            r5.leftMargin = r2
        L_0x0071:
            int r2 = r6.top
            if (r2 == r0) goto L_0x007c
            float r2 = (float) r2
            int r2 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r1, (float) r2)
            r5.topMargin = r2
        L_0x007c:
            int r2 = r6.right
            if (r2 == r0) goto L_0x0087
            float r2 = (float) r2
            int r2 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r1, (float) r2)
            r5.rightMargin = r2
        L_0x0087:
            int r6 = r6.bottom
            if (r6 == r0) goto L_0x0092
            float r6 = (float) r6
            int r6 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r1, (float) r6)
            r5.bottomMargin = r6
        L_0x0092:
            if (r7 <= 0) goto L_0x009b
            float r6 = (float) r7
            int r6 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r1, (float) r6)
            r5.width = r6
        L_0x009b:
            if (r8 <= 0) goto L_0x00a4
            float r6 = (float) r8
            int r6 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r1, (float) r6)
            r5.height = r6
        L_0x00a4:
            return r5
        L_0x00a5:
            boolean r2 = r5 instanceof android.widget.LinearLayout.LayoutParams
            if (r2 == 0) goto L_0x00ec
            android.widget.LinearLayout$LayoutParams r5 = new android.widget.LinearLayout$LayoutParams
            r5.<init>(r3, r3)
            int r2 = r6.left
            if (r2 == r0) goto L_0x00b9
            float r2 = (float) r2
            int r2 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r1, (float) r2)
            r5.leftMargin = r2
        L_0x00b9:
            int r2 = r6.top
            if (r2 == r0) goto L_0x00c4
            float r2 = (float) r2
            int r2 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r1, (float) r2)
            r5.topMargin = r2
        L_0x00c4:
            int r2 = r6.right
            if (r2 == r0) goto L_0x00cf
            float r2 = (float) r2
            int r2 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r1, (float) r2)
            r5.rightMargin = r2
        L_0x00cf:
            int r6 = r6.bottom
            if (r6 == r0) goto L_0x00da
            float r6 = (float) r6
            int r6 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r1, (float) r6)
            r5.bottomMargin = r6
        L_0x00da:
            if (r7 <= 0) goto L_0x00e3
            float r6 = (float) r7
            int r6 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r1, (float) r6)
            r5.width = r6
        L_0x00e3:
            if (r8 <= 0) goto L_0x00ec
            float r6 = (float) r8
            int r6 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r1, (float) r6)
            r5.height = r6
        L_0x00ec:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.bt.component.a.a(android.view.ViewGroup$LayoutParams, android.graphics.Rect, int, int):android.view.ViewGroup$LayoutParams");
    }

    public void c(String str, String str2) {
        try {
            LinkedHashMap<String, View> b2 = b(str, str2);
            if (b2 == null) {
                return;
            }
            if (!b2.isEmpty()) {
                for (View next : b2.values()) {
                    if (next instanceof MBridgeBTContainer) {
                        ((MBridgeBTContainer) next).addNativeCloseButtonWhenWebViewCrash();
                    }
                }
            }
        } catch (Throwable th) {
            o0.b("OperateViews", th.getMessage());
        }
    }

    public void b(Object obj, JSONObject jSONObject, boolean z) {
        Rect rect;
        int i2;
        int i3;
        WindVaneWebView windVaneWebView;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String e2 = e(optString2);
            if (TextUtils.isEmpty(e2) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b) != null) {
                e2 = windVaneWebView.getRid();
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject == null) {
                a(obj, "data is empty");
                return;
            }
            String optString3 = optJSONObject.optString("targetComponentId");
            JSONObject optJSONObject2 = optJSONObject.optJSONObject("rect");
            LinkedHashMap<String, View> b2 = b(optString, e2);
            if (!b2.containsKey(optString2) || !b2.containsKey(optString3)) {
                a(obj, "instanceId not exist");
                o0.a("OperateViews", "insertViewBelow failed: instanceId not exist instanceId = " + optString2);
                return;
            }
            View view = b2.get(optString2);
            View view2 = b2.get(optString3);
            if (view2 == null || view2.getParent() == null) {
                a(obj, "view not exist");
                o0.a("OperateViews", "insertViewBelow failed: view not exist instanceId = " + optString2);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view2.getParent();
            int indexOfChild = viewGroup.indexOfChild(view2);
            int i4 = 0;
            if (optJSONObject2 != null) {
                Rect rect2 = new Rect(optJSONObject2.optInt("left", -999), optJSONObject2.optInt(ViewHierarchyConstants.DIMENSION_TOP_KEY, -999), optJSONObject2.optInt(TtmlNode.RIGHT, -999), optJSONObject2.optInt("bottom", -999));
                i3 = optJSONObject2.optInt("width");
                i2 = optJSONObject2.optInt("height");
                rect = rect2;
            } else if (view instanceof BTBaseView) {
                rect = ((BTBaseView) view).getRect();
                i3 = ((BTBaseView) view).getViewWidth();
                i2 = ((BTBaseView) view).getViewHeight();
            } else {
                rect = null;
                i3 = 0;
                i2 = 0;
            }
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (viewGroup instanceof FrameLayout) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            } else if (viewGroup instanceof RelativeLayout) {
                layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            } else if (viewGroup instanceof LinearLayout) {
                layoutParams = new LinearLayout.LayoutParams(-1, -1);
            }
            ViewGroup.LayoutParams a2 = a(layoutParams, rect, i3, i2);
            if (z) {
                c1.a(view);
            }
            int i5 = indexOfChild - 1;
            if (i5 > -1) {
                i4 = i5;
            }
            viewGroup.addView(view, i4, a2);
            b(obj, optString2);
            a(obj, "onInsertViewBelow", optString2);
            o0.a("OperateViews", "insertViewBelow instanceId = " + optString2);
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "insertViewBelow failed: "), th, "OperateViews");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00c1, code lost:
        com.mbridge.msdk.foundation.tools.c1.a(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:?, code lost:
        r2 = (com.mbridge.msdk.video.bt.module.MBTempContainer) r6;
        r5 = (com.mbridge.msdk.video.signal.impl.k) ((com.mbridge.msdk.mbsignalcommon.windvane.a) r14).f5750b.getObject();
        r2.setAdEvents(r5.j());
        r2.setAdSession(r5.k());
        r2.setVideoEvents(r5.o());
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(java.lang.Object r14, org.json.JSONObject r15) {
        /*
            r13 = this;
            java.lang.String r0 = "id"
            java.lang.String r1 = "OperateViews"
            java.lang.String r2 = "OperateViews setNotchString = "
            java.lang.String r3 = "unitId"
            java.lang.String r3 = r15.optString(r3)     // Catch:{ all -> 0x0026 }
            java.lang.String r4 = r15.optString(r0)     // Catch:{ all -> 0x0026 }
            java.lang.String r5 = r13.e(r4)     // Catch:{ all -> 0x0026 }
            boolean r6 = android.text.TextUtils.isEmpty(r5)     // Catch:{ all -> 0x0026 }
            if (r6 == 0) goto L_0x0029
            r6 = r14
            com.mbridge.msdk.mbsignalcommon.windvane.a r6 = (com.mbridge.msdk.mbsignalcommon.windvane.a) r6     // Catch:{ all -> 0x0026 }
            com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView r6 = r6.f5750b     // Catch:{ all -> 0x0026 }
            if (r6 == 0) goto L_0x0029
            java.lang.String r5 = r6.getRid()     // Catch:{ all -> 0x0026 }
            goto L_0x0029
        L_0x0026:
            r15 = move-exception
            goto L_0x01ab
        L_0x0029:
            java.lang.String r6 = "data"
            org.json.JSONObject r15 = r15.optJSONObject(r6)     // Catch:{ all -> 0x0026 }
            if (r15 != 0) goto L_0x0037
            java.lang.String r15 = "data is empty"
            r13.a((java.lang.Object) r14, (java.lang.String) r15)     // Catch:{ all -> 0x0026 }
            return
        L_0x0037:
            java.lang.String r0 = r15.optString(r0)     // Catch:{ all -> 0x0026 }
            java.util.LinkedHashMap r3 = r13.b((java.lang.String) r3, (java.lang.String) r5)     // Catch:{ all -> 0x0026 }
            boolean r5 = r3.containsKey(r0)     // Catch:{ all -> 0x0026 }
            if (r5 == 0) goto L_0x01a0
            boolean r5 = r3.containsKey(r4)     // Catch:{ all -> 0x0026 }
            if (r5 == 0) goto L_0x01a0
            java.lang.Object r5 = r3.get(r4)     // Catch:{ all -> 0x0026 }
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5     // Catch:{ all -> 0x0026 }
            java.lang.Object r6 = r3.get(r0)     // Catch:{ all -> 0x0026 }
            android.view.View r6 = (android.view.View) r6     // Catch:{ all -> 0x0026 }
            com.mbridge.msdk.foundation.tools.c1.a((android.view.View) r6)     // Catch:{ all -> 0x0026 }
            if (r5 == 0) goto L_0x019a
            if (r6 != 0) goto L_0x0060
            goto L_0x019a
        L_0x0060:
            java.lang.String r7 = "rect"
            org.json.JSONObject r15 = r15.optJSONObject(r7)     // Catch:{ all -> 0x0026 }
            boolean r7 = r6 instanceof com.mbridge.msdk.video.bt.module.MBTempContainer     // Catch:{ all -> 0x0026 }
            if (r7 == 0) goto L_0x00fc
            java.lang.String r5 = "%1$s-%2$s-%3$s-%4$s-%5$s"
            int r7 = l     // Catch:{ all -> 0x0026 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x0026 }
            int r8 = m     // Catch:{ all -> 0x0026 }
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x0026 }
            int r9 = n     // Catch:{ all -> 0x0026 }
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0026 }
            int r10 = o     // Catch:{ all -> 0x0026 }
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x0026 }
            int r11 = p     // Catch:{ all -> 0x0026 }
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch:{ all -> 0x0026 }
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r8, r9, r10, r11}     // Catch:{ all -> 0x0026 }
            java.lang.String r5 = java.lang.String.format(r5, r7)     // Catch:{ all -> 0x0026 }
            java.lang.String r2 = r2.concat(r5)     // Catch:{ all -> 0x0026 }
            com.mbridge.msdk.foundation.tools.o0.b(r1, r2)     // Catch:{ all -> 0x0026 }
            r7 = r6
            com.mbridge.msdk.video.bt.module.MBTempContainer r7 = (com.mbridge.msdk.video.bt.module.MBTempContainer) r7     // Catch:{ all -> 0x0026 }
            int r8 = l     // Catch:{ all -> 0x0026 }
            int r9 = m     // Catch:{ all -> 0x0026 }
            int r10 = n     // Catch:{ all -> 0x0026 }
            int r11 = o     // Catch:{ all -> 0x0026 }
            int r12 = p     // Catch:{ all -> 0x0026 }
            r7.setNotchPadding(r8, r9, r10, r11, r12)     // Catch:{ all -> 0x0026 }
            java.util.Collection r2 = r3.values()     // Catch:{ all -> 0x0026 }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x0026 }
        L_0x00b1:
            boolean r3 = r2.hasNext()     // Catch:{ all -> 0x0026 }
            if (r3 == 0) goto L_0x0175
            java.lang.Object r3 = r2.next()     // Catch:{ all -> 0x0026 }
            android.view.View r3 = (android.view.View) r3     // Catch:{ all -> 0x0026 }
            boolean r5 = r3 instanceof com.mbridge.msdk.video.bt.module.MBridgeBTContainer     // Catch:{ all -> 0x0026 }
            if (r5 == 0) goto L_0x00b1
            com.mbridge.msdk.foundation.tools.c1.a((android.view.View) r6)     // Catch:{ all -> 0x0026 }
            r2 = r6
            com.mbridge.msdk.video.bt.module.MBTempContainer r2 = (com.mbridge.msdk.video.bt.module.MBTempContainer) r2     // Catch:{ Exception -> 0x00e8 }
            r5 = r14
            com.mbridge.msdk.mbsignalcommon.windvane.a r5 = (com.mbridge.msdk.mbsignalcommon.windvane.a) r5     // Catch:{ Exception -> 0x00e8 }
            com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView r5 = r5.f5750b     // Catch:{ Exception -> 0x00e8 }
            java.lang.Object r5 = r5.getObject()     // Catch:{ Exception -> 0x00e8 }
            com.mbridge.msdk.video.signal.impl.k r5 = (com.mbridge.msdk.video.signal.impl.k) r5     // Catch:{ Exception -> 0x00e8 }
            com.iab.omid.library.mmadbridge.adsession.AdEvents r7 = r5.j()     // Catch:{ Exception -> 0x00e8 }
            r2.setAdEvents(r7)     // Catch:{ Exception -> 0x00e8 }
            com.iab.omid.library.mmadbridge.adsession.AdSession r7 = r5.k()     // Catch:{ Exception -> 0x00e8 }
            r2.setAdSession(r7)     // Catch:{ Exception -> 0x00e8 }
            com.iab.omid.library.mmadbridge.adsession.media.MediaEvents r5 = r5.o()     // Catch:{ Exception -> 0x00e8 }
            r2.setVideoEvents(r5)     // Catch:{ Exception -> 0x00e8 }
            goto L_0x00f0
        L_0x00e8:
            r2 = move-exception
            java.lang.String r2 = r2.getMessage()     // Catch:{ all -> 0x0026 }
            com.mbridge.msdk.foundation.tools.o0.b(r1, r2)     // Catch:{ all -> 0x0026 }
        L_0x00f0:
            r2 = r3
            com.mbridge.msdk.video.bt.module.MBridgeBTContainer r2 = (com.mbridge.msdk.video.bt.module.MBridgeBTContainer) r2     // Catch:{ all -> 0x0026 }
            com.mbridge.msdk.video.bt.module.MBridgeBTContainer r3 = (com.mbridge.msdk.video.bt.module.MBridgeBTContainer) r3     // Catch:{ all -> 0x0026 }
            com.mbridge.msdk.video.bt.module.MBTempContainer r6 = (com.mbridge.msdk.video.bt.module.MBTempContainer) r6     // Catch:{ all -> 0x0026 }
            r2.appendSubView(r3, r6, r15)     // Catch:{ all -> 0x0026 }
            goto L_0x0175
        L_0x00fc:
            if (r15 != 0) goto L_0x011c
            boolean r15 = r6 instanceof com.mbridge.msdk.video.bt.module.BTBaseView     // Catch:{ all -> 0x0026 }
            if (r15 == 0) goto L_0x0118
            r15 = r6
            com.mbridge.msdk.video.bt.module.BTBaseView r15 = (com.mbridge.msdk.video.bt.module.BTBaseView) r15     // Catch:{ all -> 0x0026 }
            android.graphics.Rect r15 = r15.getRect()     // Catch:{ all -> 0x0026 }
            r2 = r6
            com.mbridge.msdk.video.bt.module.BTBaseView r2 = (com.mbridge.msdk.video.bt.module.BTBaseView) r2     // Catch:{ all -> 0x0026 }
            int r2 = r2.getViewWidth()     // Catch:{ all -> 0x0026 }
            r3 = r6
            com.mbridge.msdk.video.bt.module.BTBaseView r3 = (com.mbridge.msdk.video.bt.module.BTBaseView) r3     // Catch:{ all -> 0x0026 }
            int r3 = r3.getViewHeight()     // Catch:{ all -> 0x0026 }
            goto L_0x0148
        L_0x0118:
            r2 = 0
            r15 = 0
            r3 = r2
            goto L_0x0148
        L_0x011c:
            java.lang.String r2 = "left"
            r3 = -999(0xfffffffffffffc19, float:NaN)
            int r2 = r15.optInt(r2, r3)     // Catch:{ all -> 0x0026 }
            java.lang.String r7 = "top"
            int r7 = r15.optInt(r7, r3)     // Catch:{ all -> 0x0026 }
            java.lang.String r8 = "right"
            int r8 = r15.optInt(r8, r3)     // Catch:{ all -> 0x0026 }
            java.lang.String r9 = "bottom"
            int r3 = r15.optInt(r9, r3)     // Catch:{ all -> 0x0026 }
            android.graphics.Rect r9 = new android.graphics.Rect     // Catch:{ all -> 0x0026 }
            r9.<init>(r2, r7, r8, r3)     // Catch:{ all -> 0x0026 }
            java.lang.String r2 = "width"
            int r2 = r15.optInt(r2)     // Catch:{ all -> 0x0026 }
            java.lang.String r3 = "height"
            int r3 = r15.optInt(r3)     // Catch:{ all -> 0x0026 }
            r15 = r9
        L_0x0148:
            android.view.ViewGroup$LayoutParams r7 = new android.view.ViewGroup$LayoutParams     // Catch:{ all -> 0x0026 }
            r8 = -1
            r7.<init>(r8, r8)     // Catch:{ all -> 0x0026 }
            boolean r9 = r5 instanceof android.widget.FrameLayout     // Catch:{ all -> 0x0026 }
            if (r9 == 0) goto L_0x0158
            android.widget.FrameLayout$LayoutParams r7 = new android.widget.FrameLayout$LayoutParams     // Catch:{ all -> 0x0026 }
            r7.<init>(r8, r8)     // Catch:{ all -> 0x0026 }
            goto L_0x016b
        L_0x0158:
            boolean r9 = r5 instanceof android.widget.RelativeLayout     // Catch:{ all -> 0x0026 }
            if (r9 == 0) goto L_0x0162
            android.widget.RelativeLayout$LayoutParams r7 = new android.widget.RelativeLayout$LayoutParams     // Catch:{ all -> 0x0026 }
            r7.<init>(r8, r8)     // Catch:{ all -> 0x0026 }
            goto L_0x016b
        L_0x0162:
            boolean r9 = r5 instanceof android.widget.LinearLayout     // Catch:{ all -> 0x0026 }
            if (r9 == 0) goto L_0x016b
            android.widget.LinearLayout$LayoutParams r7 = new android.widget.LinearLayout$LayoutParams     // Catch:{ all -> 0x0026 }
            r7.<init>(r8, r8)     // Catch:{ all -> 0x0026 }
        L_0x016b:
            android.view.ViewGroup$LayoutParams r15 = r13.a(r7, r15, r2, r3)     // Catch:{ all -> 0x0026 }
            com.mbridge.msdk.foundation.tools.c1.a((android.view.View) r6)     // Catch:{ all -> 0x0026 }
            r5.addView(r6, r15)     // Catch:{ all -> 0x0026 }
        L_0x0175:
            r13.b((java.lang.Object) r14, (java.lang.String) r4)     // Catch:{ all -> 0x0026 }
            java.lang.String r15 = "onAppendView"
            r13.a((java.lang.Object) r14, (java.lang.String) r15, (java.lang.String) r4)     // Catch:{ all -> 0x0026 }
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch:{ all -> 0x0026 }
            r15.<init>()     // Catch:{ all -> 0x0026 }
            java.lang.String r2 = "appendSubView parentId = "
            r15.append(r2)     // Catch:{ all -> 0x0026 }
            r15.append(r4)     // Catch:{ all -> 0x0026 }
            java.lang.String r2 = " childId = "
            r15.append(r2)     // Catch:{ all -> 0x0026 }
            r15.append(r0)     // Catch:{ all -> 0x0026 }
            java.lang.String r15 = r15.toString()     // Catch:{ all -> 0x0026 }
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r1, (java.lang.String) r15)     // Catch:{ all -> 0x0026 }
            goto L_0x01b4
        L_0x019a:
            java.lang.String r15 = "view is not exist"
            r13.a((java.lang.Object) r14, (java.lang.String) r15)     // Catch:{ all -> 0x0026 }
            return
        L_0x01a0:
            java.lang.String r15 = "instanceId is not exist"
            r13.a((java.lang.Object) r14, (java.lang.String) r15)     // Catch:{ all -> 0x0026 }
            java.lang.String r15 = "appendSubView failed: instanceId is not exist"
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r1, (java.lang.String) r15)     // Catch:{ all -> 0x0026 }
            goto L_0x01b4
        L_0x01ab:
            java.lang.String r0 = "appendSubView failed: "
            java.lang.StringBuilder r14 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.OooO00o(r15, r13, r14, r0)
            oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.OooOOO0(r14, r15, r1)
        L_0x01b4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.bt.component.a.a(java.lang.Object, org.json.JSONObject):void");
    }

    public void a(Object obj, JSONObject jSONObject, boolean z) {
        Rect rect;
        int i2;
        int i3;
        WindVaneWebView windVaneWebView;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String e2 = e(optString2);
            if (TextUtils.isEmpty(e2) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b) != null) {
                e2 = windVaneWebView.getRid();
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject == null) {
                a(obj, "data is empty");
                return;
            }
            String optString3 = optJSONObject.optString("targetComponentId");
            JSONObject optJSONObject2 = optJSONObject.optJSONObject("rect");
            LinkedHashMap<String, View> b2 = b(optString, e2);
            if (!b2.containsKey(optString2) || !b2.containsKey(optString3)) {
                a(obj, "instanceId not exist");
                o0.a("OperateViews", "insertViewAbove failed: instanceId not exist instanceId = " + optString2);
                return;
            }
            View view = b2.get(optString2);
            View view2 = b2.get(optString3);
            if (view2 == null || view2.getParent() == null) {
                a(obj, "view not exist");
                o0.a("OperateViews", "insertViewAbove failed: view not exist instanceId = " + optString2);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view2.getParent();
            int indexOfChild = viewGroup.indexOfChild(view2);
            if (optJSONObject2 != null) {
                Rect rect2 = new Rect(optJSONObject2.optInt("left", -999), optJSONObject2.optInt(ViewHierarchyConstants.DIMENSION_TOP_KEY, -999), optJSONObject2.optInt(TtmlNode.RIGHT, -999), optJSONObject2.optInt("bottom", -999));
                i3 = optJSONObject2.optInt("width");
                i2 = optJSONObject2.optInt("height");
                rect = rect2;
            } else if (view instanceof BTBaseView) {
                rect = ((BTBaseView) view).getRect();
                i3 = ((BTBaseView) view).getViewWidth();
                i2 = ((BTBaseView) view).getViewHeight();
            } else {
                i3 = 0;
                rect = null;
                i2 = 0;
            }
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (viewGroup instanceof FrameLayout) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            } else if (viewGroup instanceof RelativeLayout) {
                layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            } else if (viewGroup instanceof LinearLayout) {
                layoutParams = new LinearLayout.LayoutParams(-1, -1);
            }
            ViewGroup.LayoutParams a2 = a(layoutParams, rect, i3, i2);
            if (z) {
                c1.a(view);
            }
            viewGroup.addView(view, indexOfChild + 1, a2);
            b(obj, optString2);
            a(obj, "onInsertViewAbove", optString2);
            o0.a("OperateViews", "insertViewAbove instanceId = " + optString2 + " brotherId = " + optString3);
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOOO0(C5436HISPj7KHQ7.OooO00o(th, this, obj, "insertViewAbove failed: "), th, "OperateViews");
        }
    }

    private MBridgeBTContainer a(String str, String str2) {
        LinkedHashMap<String, View> b2 = b(str, str2);
        if (b2.size() > 0) {
            for (View next : b2.values()) {
                if (next instanceof MBridgeBTContainer) {
                    return (MBridgeBTContainer) next;
                }
            }
        }
        return null;
    }

    private void a(CampaignEx campaignEx) {
        new Thread(new c(campaignEx)).start();
    }

    /* access modifiers changed from: private */
    public void a(String str, CampaignEx campaignEx) {
        if (com.mbridge.msdk.foundation.same.buffer.b.k != null && !TextUtils.isEmpty(campaignEx.getId())) {
            com.mbridge.msdk.foundation.same.buffer.b.a(str, campaignEx, s.j);
        }
    }

    public void a(int i2, int i3, int i4, int i5, int i6) {
        o0.a("OperateViews", "OperateViews setNotchString = ".concat(String.format("%1$s-%2$s-%3$s-%4$s-%5$s", new Object[]{Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)})));
        k = b0.a(i2, i3, i4, i5, i6);
        l = i2;
        m = i3;
        n = i4;
        o = i5;
        p = i6;
    }
}
