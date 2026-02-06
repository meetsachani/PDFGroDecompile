package com.mbridge.msdk.video.bt.module;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.media.InteractionType;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.iab.omid.library.mmadbridge.adsession.media.Position;
import com.iab.omid.library.mmadbridge.adsession.media.VastProperties;
import com.ironsource.d9;
import com.ironsource.s;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.b0;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.s0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.video.bt.module.orglistener.h;
import com.mbridge.msdk.video.signal.container.AbstractJSContainer;
import com.mbridge.msdk.video.signal.impl.a;
import com.mbridge.msdk.video.signal.impl.k;
import com.mbridge.msdk.videocommon.a;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class MBridgeBTContainer extends AbstractJSContainer implements com.mbridge.msdk.video.signal.c {
    /* access modifiers changed from: private */
    public static final String V = "MBridgeBTContainer";
    private boolean A = false;
    /* access modifiers changed from: private */
    public boolean B = true;
    private String C;
    private boolean D = false;
    /* access modifiers changed from: private */
    public List<CampaignEx> E;
    private List<com.mbridge.msdk.videocommon.download.a> F;
    /* access modifiers changed from: private */
    public com.mbridge.msdk.video.bt.module.listener.a G;
    /* access modifiers changed from: private */
    public h H;
    /* access modifiers changed from: private */
    public h I;
    private com.mbridge.msdk.video.bt.module.listener.b J;
    private String K;
    private String L;
    private String M;
    /* access modifiers changed from: private */
    public boolean N;
    /* access modifiers changed from: private */
    public int O;
    private String P;
    private com.mbridge.msdk.video.dynview.listener.d Q;
    private com.mbridge.msdk.foundation.same.report.metrics.c R;
    private AdSession S = null;
    /* access modifiers changed from: private */
    public MediaEvents T = null;
    private AdEvents U = null;
    private int r = 0;
    private int s = 1;
    /* access modifiers changed from: private */
    public FrameLayout t;
    private MBridgeBTLayout u;
    /* access modifiers changed from: private */
    public WindVaneWebView v;
    private LayoutInflater w;
    private Context x;
    /* access modifiers changed from: private */
    public TextView y;
    /* access modifiers changed from: private */
    public ImageView z;

    public class d implements View.OnClickListener {
        public d() {
        }

        public void onClick(View view) {
            MBridgeBTContainer.this.onAdClose();
        }
    }

    public static final class e implements Runnable {
        private List<CampaignEx> a;

        /* renamed from: b  reason: collision with root package name */
        private Context f6051b;
        private String c;
        private String d;

        public e(List<CampaignEx> list, Context context, String str, String str2) {
            this.a = list;
            this.f6051b = context;
            this.c = str;
            this.d = str2;
        }

        public void run() {
            List<CampaignEx> list = this.a;
            if (list != null && list.size() > 0) {
                try {
                    com.mbridge.msdk.foundation.db.e.a((com.mbridge.msdk.foundation.db.f) g.a(this.f6051b)).a(this.c, this.a);
                    com.mbridge.msdk.videocommon.cache.a.a().b(this.d, this.a.get(0).getAdType());
                } catch (Exception unused) {
                    o0.a(MBridgeBTContainer.V, "remove campaign failed");
                }
            }
        }
    }

    public class f extends a.C0257a {
        private f() {
        }

        public void a(boolean z) {
            super.a(z);
            if (MBridgeBTContainer.this.T != null) {
                try {
                    MBridgeBTContainer.this.T.adUserInteraction(InteractionType.CLICK);
                    o0.a("omsdk", "btc adUserInteraction click");
                } catch (Exception e) {
                    o0.a("omsdk", e.getMessage());
                }
            }
            MBridgeBTContainer.this.I.a(z, MBridgeBTContainer.this.e, MBridgeBTContainer.this.d);
        }

        public void onFinishRedirection(Campaign campaign, String str) {
            super.onFinishRedirection(campaign, str);
            s0.a(campaign, MBridgeBTContainer.this.t);
            if (campaign != null && (campaign instanceof CampaignEx)) {
                try {
                    CampaignEx campaignEx = (CampaignEx) campaign;
                    String optString = new JSONObject(MBridgeBTContainer.this.getJSVideoModule().getCurrentProgress()).optString(NotificationCompat.CATEGORY_PROGRESS, "");
                    if (campaignEx.getLinkType() == 3 && campaignEx.getEndcard_click_result() == 2 && optString.equals("1.0") && MBridgeBTContainer.this.c != null) {
                        if (MBridgeBTContainer.this.B) {
                            MBridgeBTContainer.this.onAdClose();
                        } else {
                            MBridgeBTContainer.this.c.finish();
                        }
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }

        public void onInitSuccess() {
            super.onInitSuccess();
        }

        public void onRedirectionFailed(Campaign campaign, String str) {
            super.onRedirectionFailed(campaign, str);
            s0.a(campaign, MBridgeBTContainer.this.t);
        }

        public void onStartRedirection(Campaign campaign, String str) {
            super.onStartRedirection(campaign, str);
            s0.b(campaign, MBridgeBTContainer.this.t);
        }

        public /* synthetic */ f(MBridgeBTContainer mBridgeBTContainer, a aVar) {
            this();
        }

        public void a(int i, String str) {
            super.a(i, str);
        }

        public void a() {
            super.a();
        }
    }

    public MBridgeBTContainer(Context context) {
        super(context);
        init(context);
    }

    public void addNativeCloseButtonWhenWebViewCrash() {
        try {
            ImageView imageView = new ImageView(com.mbridge.msdk.foundation.controller.c.m().d());
            int a2 = t0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 48.0f);
            int a3 = t0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 20.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a2, a2);
            layoutParams.setMargins(a3, a3, a3, a3);
            layoutParams.gravity = 5;
            imageView.setLayoutParams(layoutParams);
            imageView.setImageResource(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_close", "drawable"));
            imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            imageView.setOnClickListener(new d());
            addView(imageView);
        } catch (Throwable th) {
            o0.b(V, th.getMessage());
        }
    }

    public void appendSubView(MBridgeBTContainer mBridgeBTContainer, MBTempContainer mBTempContainer, JSONObject jSONObject) {
        try {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            if (jSONObject != null) {
                Context d2 = com.mbridge.msdk.foundation.controller.c.m().d();
                int optInt = jSONObject.optInt("left", -999);
                int optInt2 = jSONObject.optInt(ViewHierarchyConstants.DIMENSION_TOP_KEY, -999);
                int optInt3 = jSONObject.optInt(TtmlNode.RIGHT, -999);
                int optInt4 = jSONObject.optInt("bottom", -999);
                if (!(optInt == -999 || d2 == null)) {
                    layoutParams.leftMargin = t0.a(d2, (float) optInt);
                }
                if (!(optInt2 == -999 || d2 == null)) {
                    layoutParams.topMargin = t0.a(d2, (float) optInt2);
                }
                if (!(optInt3 == -999 || d2 == null)) {
                    layoutParams.rightMargin = t0.a(d2, (float) optInt3);
                }
                if (!(optInt4 == -999 || d2 == null)) {
                    layoutParams.bottomMargin = t0.a(d2, (float) optInt4);
                }
                int optInt5 = jSONObject.optInt("width");
                int optInt6 = jSONObject.optInt("height");
                if (optInt5 > 0) {
                    layoutParams.width = optInt5;
                }
                if (optInt6 > 0) {
                    layoutParams.height = optInt6;
                }
            }
            mBridgeBTContainer.addView(mBTempContainer, layoutParams);
            mBTempContainer.setActivity(this.c);
            mBTempContainer.setMute(this.j);
            mBTempContainer.setBidCampaign(this.A);
            mBTempContainer.setIV(this.k);
            mBTempContainer.setBigOffer(this.B);
            mBTempContainer.setIVRewardEnable(this.m, this.n, this.o);
            mBTempContainer.setShowRewardListener(this.I);
            mBTempContainer.setCampaignDownLoadTask(c(mBTempContainer.getCampaign()));
            mBTempContainer.setMBridgeTempCallback(k());
            mBTempContainer.setWebViewFront(getJSCommon().b());
            mBTempContainer.init(this.x);
            mBTempContainer.onCreate();
        } catch (Throwable th) {
            o0.a(V, th.getMessage());
        }
    }

    public void broadcast(String str, JSONObject jSONObject) {
        if (this.v != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", this.r);
                jSONObject2.put("id", this.C);
                jSONObject2.put(d9.h.j0, str);
                jSONObject2.put("data", jSONObject);
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.v, "broadcast", Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            } catch (Exception unused) {
                com.mbridge.msdk.video.bt.component.d.c().a((WebView) this.v, "broadcast", this.C);
            }
        }
    }

    public void click(int i, String str) {
    }

    public int findID(String str) {
        return g0.a(getContext(), str, "id");
    }

    public int findLayout(String str) {
        return g0.a(getContext(), str, TtmlNode.TAG_LAYOUT);
    }

    public AdEvents getAdEvents() {
        return this.U;
    }

    public AdSession getAdSession() {
        return this.S;
    }

    public List<CampaignEx> getCampaigns() {
        return this.E;
    }

    public MediaEvents getVideoEvents() {
        return this.T;
    }

    public void handlerH5Exception(int i, String str) {
    }

    public void init(Context context) {
        this.x = context;
        this.w = LayoutInflater.from(context);
    }

    public void onAdClose() {
        Activity activity = this.c;
        if (activity != null) {
            activity.finish();
        }
    }

    public void onBackPressed() {
        try {
            LinkedHashMap<String, View> b2 = com.mbridge.msdk.video.bt.component.d.c().b(this.d, this.L);
            if (b2 != null && b2.size() > 0) {
                for (View next : b2.values()) {
                    if (next instanceof MBTempContainer) {
                        ((MBTempContainer) next).onBackPressed();
                    } else if (next instanceof MBridgeBTWebView) {
                        ((MBridgeBTWebView) next).onBackPressed();
                    } else if (next instanceof MBridgeBTLayout) {
                        ((MBridgeBTLayout) next).onBackPressed();
                    }
                }
            }
        } catch (Throwable th) {
            o0.a(V, th.getMessage());
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        try {
            LinkedHashMap<String, View> b2 = com.mbridge.msdk.video.bt.component.d.c().b(this.d, this.L);
            if (b2 != null && b2.size() > 0) {
                for (View next : b2.values()) {
                    if (next instanceof MBTempContainer) {
                        ((MBTempContainer) next).onConfigurationChanged(configuration);
                    } else if (next instanceof MBridgeBTWebView) {
                        ((MBridgeBTWebView) next).onConfigurationChanged(configuration);
                    } else if (next instanceof MBridgeBTLayout) {
                        ((MBridgeBTLayout) next).onConfigurationChanged(configuration);
                    }
                }
            }
        } catch (Throwable th) {
            o0.a(V, th.getMessage());
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(8:28|(2:29|30)|36|37|38|39|40|41) */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:40:0x0165 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:80:0x032a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onCreate(boolean r11) {
        /*
            r10 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = "_"
            java.lang.String r2 = "_1"
            java.lang.String r3 = "_2"
            java.lang.String r4 = "mbridge_bt_container"
            int r4 = r10.findLayout(r4)     // Catch:{ all -> 0x001a }
            boolean r5 = com.mbridge.msdk.foundation.tools.g0.a((int) r4)     // Catch:{ all -> 0x001a }
            if (r5 != 0) goto L_0x001d
            java.lang.String r11 = "mbridge_bt_container layout null"
            r10.b((java.lang.String) r11)     // Catch:{ all -> 0x001a }
            return
        L_0x001a:
            r11 = move-exception
            goto L_0x0377
        L_0x001d:
            android.view.LayoutInflater r5 = r10.w     // Catch:{ all -> 0x001a }
            android.view.View r4 = r5.inflate(r4, r10)     // Catch:{ all -> 0x001a }
            android.widget.FrameLayout r4 = (android.widget.FrameLayout) r4     // Catch:{ all -> 0x001a }
            r10.t = r4     // Catch:{ all -> 0x001a }
            if (r4 != 0) goto L_0x002f
            java.lang.String r11 = "ViewIds null"
            r10.b((java.lang.String) r11)     // Catch:{ all -> 0x001a }
            return
        L_0x002f:
            r10.L = r0     // Catch:{ all -> 0x001a }
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r4 = r10.E     // Catch:{ all -> 0x001a }
            r5 = 0
            if (r4 == 0) goto L_0x0055
            int r4 = r4.size()     // Catch:{ all -> 0x001a }
            if (r4 <= 0) goto L_0x0055
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r4 = r10.E     // Catch:{ all -> 0x001a }
            java.lang.Object r4 = r4.get(r5)     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.foundation.entity.CampaignEx r4 = (com.mbridge.msdk.foundation.entity.CampaignEx) r4     // Catch:{ all -> 0x001a }
            java.lang.String r6 = r4.getCMPTEntryUrl()     // Catch:{ all -> 0x001a }
            java.lang.String r7 = r4.getRequestId()     // Catch:{ all -> 0x001a }
            r10.L = r7     // Catch:{ all -> 0x001a }
            java.lang.String r4 = r4.getCurrentLocalRid()     // Catch:{ all -> 0x001a }
            r10.M = r4     // Catch:{ all -> 0x001a }
            goto L_0x0056
        L_0x0055:
            r6 = r0
        L_0x0056:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x001a }
            r4.<init>()     // Catch:{ all -> 0x001a }
            java.lang.String r7 = r10.d     // Catch:{ all -> 0x001a }
            r4.append(r7)     // Catch:{ all -> 0x001a }
            r4.append(r1)     // Catch:{ all -> 0x001a }
            java.lang.String r7 = r10.L     // Catch:{ all -> 0x001a }
            r4.append(r7)     // Catch:{ all -> 0x001a }
            r4.append(r1)     // Catch:{ all -> 0x001a }
            r4.append(r6)     // Catch:{ all -> 0x001a }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView r4 = r10.c((java.lang.String) r4)     // Catch:{ all -> 0x001a }
            r10.v = r4     // Catch:{ all -> 0x001a }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x001a }
            r4.<init>()     // Catch:{ all -> 0x001a }
            java.lang.String r7 = r10.d     // Catch:{ all -> 0x001a }
            r4.append(r7)     // Catch:{ all -> 0x001a }
            r4.append(r1)     // Catch:{ all -> 0x001a }
            java.lang.String r7 = r10.L     // Catch:{ all -> 0x001a }
            r4.append(r7)     // Catch:{ all -> 0x001a }
            r4.append(r1)     // Catch:{ all -> 0x001a }
            r4.append(r6)     // Catch:{ all -> 0x001a }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.videocommon.a.e(r4)     // Catch:{ all -> 0x001a }
            r10.l()     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView r4 = r10.v     // Catch:{ all -> 0x001a }
            if (r4 == 0) goto L_0x034f
            com.mbridge.msdk.video.signal.factory.b r11 = new com.mbridge.msdk.video.signal.factory.b     // Catch:{ all -> 0x001a }
            android.app.Activity r6 = r10.c     // Catch:{ all -> 0x001a }
            r11.<init>(r6, r10, r4)     // Catch:{ all -> 0x001a }
            r10.registerJsFactory(r11)     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView r4 = r10.v     // Catch:{ all -> 0x001a }
            r4.setApiManagerJSFactory(r11)     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView r4 = r10.v     // Catch:{ all -> 0x001a }
            android.view.ViewParent r4 = r4.getParent()     // Catch:{ all -> 0x001a }
            if (r4 == 0) goto L_0x00bb
            java.lang.String r11 = "preload template webview is null or load error"
            r10.b((java.lang.String) r11)     // Catch:{ all -> 0x001a }
            return
        L_0x00bb:
            com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView r4 = r10.v     // Catch:{ all -> 0x001a }
            java.lang.Object r4 = r4.getObject()     // Catch:{ all -> 0x001a }
            boolean r4 = r4 instanceof com.mbridge.msdk.video.signal.impl.k     // Catch:{ all -> 0x001a }
            r6 = 0
            if (r4 == 0) goto L_0x018a
            com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView r4 = r10.v     // Catch:{ all -> 0x001a }
            java.lang.Object r4 = r4.getObject()     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.video.signal.impl.k r4 = (com.mbridge.msdk.video.signal.impl.k) r4     // Catch:{ all -> 0x001a }
            r11.a((com.mbridge.msdk.video.signal.impl.k) r4)     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView r11 = r10.v     // Catch:{ all -> 0x001a }
            if (r11 == 0) goto L_0x017f
            org.json.JSONObject r11 = new org.json.JSONObject     // Catch:{ all -> 0x001a }
            r11.<init>()     // Catch:{ all -> 0x001a }
            java.lang.String r4 = com.mbridge.msdk.foundation.same.a.l     // Catch:{ all -> 0x001a }
            android.content.Context r7 = r10.getContext()     // Catch:{ all -> 0x001a }
            float r7 = com.mbridge.msdk.foundation.tools.t0.d((android.content.Context) r7)     // Catch:{ all -> 0x001a }
            double r7 = (double) r7     // Catch:{ all -> 0x001a }
            r11.put(r4, r7)     // Catch:{ all -> 0x001a }
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0127, Exception -> 0x0125 }
            r4.<init>()     // Catch:{ JSONException -> 0x0127, Exception -> 0x0125 }
            java.lang.String r7 = "name"
            com.mbridge.msdk.videocommon.entity.c r8 = r10.h     // Catch:{ JSONException -> 0x0127, Exception -> 0x0125 }
            java.lang.String r8 = r8.c()     // Catch:{ JSONException -> 0x0127, Exception -> 0x0125 }
            r4.put(r7, r8)     // Catch:{ JSONException -> 0x0127, Exception -> 0x0125 }
            java.lang.String r7 = "amount"
            com.mbridge.msdk.videocommon.entity.c r8 = r10.h     // Catch:{ JSONException -> 0x0127, Exception -> 0x0125 }
            int r8 = r8.a()     // Catch:{ JSONException -> 0x0127, Exception -> 0x0125 }
            r4.put(r7, r8)     // Catch:{ JSONException -> 0x0127, Exception -> 0x0125 }
            java.lang.String r7 = "id"
            java.lang.String r8 = r10.i     // Catch:{ JSONException -> 0x0127, Exception -> 0x0125 }
            r4.put(r7, r8)     // Catch:{ JSONException -> 0x0127, Exception -> 0x0125 }
            java.lang.String r7 = "userId"
            java.lang.String r8 = r10.g     // Catch:{ JSONException -> 0x0127, Exception -> 0x0125 }
            r11.put(r7, r8)     // Catch:{ JSONException -> 0x0127, Exception -> 0x0125 }
            java.lang.String r7 = "reward"
            r11.put(r7, r4)     // Catch:{ JSONException -> 0x0127, Exception -> 0x0125 }
            java.lang.String r4 = "playVideoMute"
            int r7 = r10.j     // Catch:{ JSONException -> 0x0127, Exception -> 0x0125 }
            r11.put(r4, r7)     // Catch:{ JSONException -> 0x0127, Exception -> 0x0125 }
            java.lang.String r4 = "extra"
            java.lang.String r7 = r10.P     // Catch:{ JSONException -> 0x0127, Exception -> 0x0125 }
            r11.put(r4, r7)     // Catch:{ JSONException -> 0x0127, Exception -> 0x0125 }
            goto L_0x013c
        L_0x0125:
            r4 = move-exception
            goto L_0x0129
        L_0x0127:
            r4 = move-exception
            goto L_0x0133
        L_0x0129:
            java.lang.String r7 = V     // Catch:{ all -> 0x001a }
            java.lang.String r4 = r4.getMessage()     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r7, (java.lang.String) r4)     // Catch:{ all -> 0x001a }
            goto L_0x013c
        L_0x0133:
            java.lang.String r7 = V     // Catch:{ all -> 0x001a }
            java.lang.String r4 = r4.getMessage()     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r7, (java.lang.String) r4)     // Catch:{ all -> 0x001a }
        L_0x013c:
            com.mbridge.msdk.video.bt.module.orglistener.c r4 = new com.mbridge.msdk.video.bt.module.orglistener.c     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.video.bt.module.listener.b r7 = r10.k()     // Catch:{ all -> 0x001a }
            r4.<init>(r7, r0)     // Catch:{ all -> 0x001a }
            r10.I = r4     // Catch:{ all -> 0x001a }
            java.lang.String r11 = r11.toString()     // Catch:{ all -> 0x001a }
            r0 = 1
            com.mbridge.msdk.foundation.same.report.metrics.e r4 = new com.mbridge.msdk.foundation.same.report.metrics.e     // Catch:{ Exception -> 0x0165 }
            r4.<init>()     // Catch:{ Exception -> 0x0165 }
            java.lang.String r7 = "type"
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)     // Catch:{ Exception -> 0x0165 }
            r4.a(r7, r8)     // Catch:{ Exception -> 0x0165 }
            com.mbridge.msdk.foundation.same.report.metrics.d r7 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch:{ Exception -> 0x0165 }
            java.lang.String r8 = "2000133"
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r9 = r10.E     // Catch:{ Exception -> 0x0165 }
            r7.a((java.lang.String) r8, (java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx>) r9, (com.mbridge.msdk.foundation.same.report.metrics.e) r4)     // Catch:{ Exception -> 0x0165 }
        L_0x0165:
            com.mbridge.msdk.video.signal.g r4 = r10.getJSNotifyProxy()     // Catch:{ all -> 0x001a }
            r4.a((java.lang.Object) r11)     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.video.signal.d r11 = r10.getJSCommon()     // Catch:{ all -> 0x001a }
            r11.b((boolean) r0)     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.video.signal.d r11 = r10.getJSCommon()     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.video.bt.module.MBridgeBTContainer$f r0 = new com.mbridge.msdk.video.bt.module.MBridgeBTContainer$f     // Catch:{ all -> 0x001a }
            r0.<init>(r10, r6)     // Catch:{ all -> 0x001a }
            r11.a((com.mbridge.msdk.video.signal.a.C0256a) r0)     // Catch:{ all -> 0x001a }
        L_0x017f:
            com.mbridge.msdk.video.signal.d r11 = r10.getJSCommon()     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.video.signal.impl.d r11 = (com.mbridge.msdk.video.signal.impl.d) r11     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.video.signal.a$a r11 = r11.m     // Catch:{ all -> 0x001a }
            r11.onInitSuccess()     // Catch:{ all -> 0x001a }
        L_0x018a:
            com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView r11 = r10.v     // Catch:{ all -> 0x001a }
            r11.setBackgroundColor(r5)     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.video.bt.component.d r11 = com.mbridge.msdk.video.bt.component.d.c()     // Catch:{ all -> 0x001a }
            java.lang.String r0 = r10.d     // Catch:{ all -> 0x001a }
            java.lang.String r4 = r10.L     // Catch:{ all -> 0x001a }
            java.util.LinkedHashMap r11 = r11.b((java.lang.String) r0, (java.lang.String) r4)     // Catch:{ all -> 0x001a }
            if (r11 == 0) goto L_0x0349
            java.lang.String r0 = r10.C     // Catch:{ all -> 0x001a }
            boolean r0 = r11.containsKey(r0)     // Catch:{ all -> 0x001a }
            if (r0 == 0) goto L_0x0349
            java.lang.String r0 = r10.C     // Catch:{ all -> 0x001a }
            java.lang.Object r0 = r11.get(r0)     // Catch:{ all -> 0x001a }
            android.view.View r0 = (android.view.View) r0     // Catch:{ all -> 0x001a }
            boolean r4 = r0 instanceof com.mbridge.msdk.video.bt.module.MBridgeBTLayout     // Catch:{ all -> 0x001a }
            if (r4 == 0) goto L_0x02cf
            com.mbridge.msdk.video.bt.module.MBridgeBTLayout r0 = (com.mbridge.msdk.video.bt.module.MBridgeBTLayout) r0     // Catch:{ all -> 0x001a }
            r10.u = r0     // Catch:{ all -> 0x001a }
            android.webkit.WebView r0 = r0.getBtWebView()     // Catch:{ Exception -> 0x01d4 }
            com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView r0 = (com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView) r0     // Catch:{ Exception -> 0x01d4 }
            java.lang.Object r4 = r0.getObject()     // Catch:{ Exception -> 0x01d4 }
            com.mbridge.msdk.video.signal.impl.k r4 = (com.mbridge.msdk.video.signal.impl.k) r4     // Catch:{ Exception -> 0x01d4 }
            com.iab.omid.library.mmadbridge.adsession.AdEvents r7 = r10.U     // Catch:{ Exception -> 0x01d4 }
            r4.setAdEvents(r7)     // Catch:{ Exception -> 0x01d4 }
            com.iab.omid.library.mmadbridge.adsession.media.MediaEvents r7 = r10.T     // Catch:{ Exception -> 0x01d4 }
            r4.setVideoEvents(r7)     // Catch:{ Exception -> 0x01d4 }
            com.iab.omid.library.mmadbridge.adsession.AdSession r7 = r10.S     // Catch:{ Exception -> 0x01d4 }
            r4.setAdSession(r7)     // Catch:{ Exception -> 0x01d4 }
            r0.setObject(r4)     // Catch:{ Exception -> 0x01d4 }
            goto L_0x01de
        L_0x01d4:
            r0 = move-exception
            java.lang.String r4 = V     // Catch:{ all -> 0x001a }
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.foundation.tools.o0.b(r4, r0)     // Catch:{ all -> 0x001a }
        L_0x01de:
            com.mbridge.msdk.foundation.feedback.b r0 = com.mbridge.msdk.foundation.feedback.b.b()     // Catch:{ all -> 0x001a }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x001a }
            r4.<init>()     // Catch:{ all -> 0x001a }
            java.lang.String r7 = r10.d     // Catch:{ all -> 0x001a }
            r4.append(r7)     // Catch:{ all -> 0x001a }
            r4.append(r2)     // Catch:{ all -> 0x001a }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.video.bt.module.MBridgeBTContainer$a r7 = new com.mbridge.msdk.video.bt.module.MBridgeBTContainer$a     // Catch:{ all -> 0x001a }
            r7.<init>()     // Catch:{ all -> 0x001a }
            r0.a((java.lang.String) r4, (com.mbridge.msdk.foundation.feedback.a) r7)     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.video.bt.module.MBridgeBTLayout r0 = r10.u     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView r4 = r10.v     // Catch:{ all -> 0x001a }
            android.widget.FrameLayout$LayoutParams r7 = new android.widget.FrameLayout$LayoutParams     // Catch:{ all -> 0x001a }
            r8 = -1
            r7.<init>(r8, r8)     // Catch:{ all -> 0x001a }
            r0.addView(r4, r5, r7)     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.foundation.feedback.b r0 = com.mbridge.msdk.foundation.feedback.b.b()     // Catch:{ all -> 0x001a }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x001a }
            r4.<init>()     // Catch:{ all -> 0x001a }
            java.lang.String r7 = r10.d     // Catch:{ all -> 0x001a }
            r4.append(r7)     // Catch:{ all -> 0x001a }
            r4.append(r3)     // Catch:{ all -> 0x001a }
            java.lang.String r3 = r4.toString()     // Catch:{ all -> 0x001a }
            r0.d(r3)     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.foundation.feedback.b r0 = com.mbridge.msdk.foundation.feedback.b.b()     // Catch:{ all -> 0x001a }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x001a }
            r3.<init>()     // Catch:{ all -> 0x001a }
            java.lang.String r4 = r10.d     // Catch:{ all -> 0x001a }
            r3.append(r4)     // Catch:{ all -> 0x001a }
            r3.append(r2)     // Catch:{ all -> 0x001a }
            java.lang.String r2 = r3.toString()     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.widget.FeedBackButton r0 = r0.a((java.lang.String) r2)     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.foundation.feedback.b r2 = com.mbridge.msdk.foundation.feedback.b.b()     // Catch:{ all -> 0x001a }
            boolean r2 = r2.a()     // Catch:{ all -> 0x001a }
            if (r2 == 0) goto L_0x028d
            if (r0 == 0) goto L_0x028d
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()     // Catch:{ Exception -> 0x024d }
            android.widget.RelativeLayout$LayoutParams r2 = (android.widget.RelativeLayout.LayoutParams) r2     // Catch:{ Exception -> 0x024d }
            r6 = r2
            goto L_0x0251
        L_0x024d:
            r2 = move-exception
            r2.printStackTrace()     // Catch:{ all -> 0x001a }
        L_0x0251:
            if (r6 != 0) goto L_0x025c
            android.widget.RelativeLayout$LayoutParams r6 = new android.widget.RelativeLayout$LayoutParams     // Catch:{ all -> 0x001a }
            int r2 = com.mbridge.msdk.foundation.feedback.b.e     // Catch:{ all -> 0x001a }
            int r3 = com.mbridge.msdk.foundation.feedback.b.d     // Catch:{ all -> 0x001a }
            r6.<init>(r2, r3)     // Catch:{ all -> 0x001a }
        L_0x025c:
            com.mbridge.msdk.foundation.controller.c r2 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ all -> 0x001a }
            android.content.Context r2 = r2.d()     // Catch:{ all -> 0x001a }
            r3 = 1092616192(0x41200000, float:10.0)
            int r2 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r2, (float) r3)     // Catch:{ all -> 0x001a }
            r6.topMargin = r2     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.foundation.controller.c r2 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ all -> 0x001a }
            android.content.Context r2 = r2.d()     // Catch:{ all -> 0x001a }
            int r2 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r2, (float) r3)     // Catch:{ all -> 0x001a }
            r6.leftMargin = r2     // Catch:{ all -> 0x001a }
            r0.setLayoutParams(r6)     // Catch:{ all -> 0x001a }
            android.view.ViewParent r2 = r0.getParent()     // Catch:{ all -> 0x001a }
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2     // Catch:{ all -> 0x001a }
            if (r2 == 0) goto L_0x0288
            r2.removeView(r0)     // Catch:{ all -> 0x001a }
        L_0x0288:
            com.mbridge.msdk.video.bt.module.MBridgeBTLayout r2 = r10.u     // Catch:{ all -> 0x001a }
            r2.addView(r0)     // Catch:{ all -> 0x001a }
        L_0x028d:
            com.mbridge.msdk.video.bt.module.MBridgeBTLayout r0 = r10.u     // Catch:{ all -> 0x001a }
            java.lang.String r2 = r10.C     // Catch:{ all -> 0x001a }
            r0.setTag(r2)     // Catch:{ all -> 0x001a }
            java.lang.String r0 = r10.C     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.video.bt.module.MBridgeBTLayout r2 = r10.u     // Catch:{ all -> 0x001a }
            r11.put(r0, r2)     // Catch:{ all -> 0x001a }
            java.util.Collection r0 = r11.values()     // Catch:{ all -> 0x001a }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x001a }
        L_0x02a3:
            boolean r2 = r0.hasNext()     // Catch:{ all -> 0x001a }
            if (r2 == 0) goto L_0x02c5
            java.lang.Object r2 = r0.next()     // Catch:{ all -> 0x001a }
            android.view.View r2 = (android.view.View) r2     // Catch:{ all -> 0x001a }
            boolean r3 = r2 instanceof com.mbridge.msdk.video.bt.module.MBridgeBTRootLayout     // Catch:{ all -> 0x001a }
            if (r3 == 0) goto L_0x02a3
            com.mbridge.msdk.video.bt.module.MBridgeBTRootLayout r2 = (com.mbridge.msdk.video.bt.module.MBridgeBTRootLayout) r2     // Catch:{ all -> 0x001a }
            java.lang.String r0 = r2.getInstanceId()     // Catch:{ all -> 0x001a }
            r10.K = r0     // Catch:{ all -> 0x001a }
            android.widget.FrameLayout r0 = r10.t     // Catch:{ all -> 0x001a }
            android.widget.FrameLayout$LayoutParams r3 = new android.widget.FrameLayout$LayoutParams     // Catch:{ all -> 0x001a }
            r3.<init>(r8, r8)     // Catch:{ all -> 0x001a }
            r0.addView(r2, r3)     // Catch:{ all -> 0x001a }
        L_0x02c5:
            java.lang.String r0 = r10.K     // Catch:{ all -> 0x001a }
            r11.remove(r0)     // Catch:{ all -> 0x001a }
            java.lang.String r0 = r10.K     // Catch:{ all -> 0x001a }
            r11.put(r0, r10)     // Catch:{ all -> 0x001a }
        L_0x02cf:
            com.mbridge.msdk.video.bt.component.d r11 = com.mbridge.msdk.video.bt.component.d.c()     // Catch:{ all -> 0x001a }
            java.lang.String r0 = r10.d     // Catch:{ all -> 0x001a }
            int r2 = r10.j     // Catch:{ all -> 0x001a }
            r11.a((java.lang.String) r0, (int) r2)     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.video.bt.component.d r11 = com.mbridge.msdk.video.bt.component.d.c()     // Catch:{ all -> 0x001a }
            java.lang.String r0 = r10.C     // Catch:{ all -> 0x001a }
            java.lang.String r2 = r10.L     // Catch:{ all -> 0x001a }
            r11.d((java.lang.String) r0, (java.lang.String) r2)     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.video.bt.component.d r11 = com.mbridge.msdk.video.bt.component.d.c()     // Catch:{ all -> 0x001a }
            java.lang.String r0 = r10.K     // Catch:{ all -> 0x001a }
            java.lang.String r2 = r10.L     // Catch:{ all -> 0x001a }
            r11.d((java.lang.String) r0, (java.lang.String) r2)     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.video.bt.component.d r11 = com.mbridge.msdk.video.bt.component.d.c()     // Catch:{ all -> 0x001a }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x001a }
            r0.<init>()     // Catch:{ all -> 0x001a }
            java.lang.String r2 = r10.d     // Catch:{ all -> 0x001a }
            r0.append(r2)     // Catch:{ all -> 0x001a }
            r0.append(r1)     // Catch:{ all -> 0x001a }
            java.lang.String r1 = r10.L     // Catch:{ all -> 0x001a }
            r0.append(r1)     // Catch:{ all -> 0x001a }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x001a }
            android.app.Activity r1 = r10.c     // Catch:{ all -> 0x001a }
            r11.a((java.lang.String) r0, (android.app.Activity) r1)     // Catch:{ all -> 0x001a }
            android.content.Context r11 = r10.getContext()     // Catch:{ all -> 0x032a }
            android.content.Context r11 = r11.getApplicationContext()     // Catch:{ all -> 0x032a }
            java.util.concurrent.ThreadPoolExecutor r0 = com.mbridge.msdk.foundation.same.threadpool.a.b()     // Catch:{ all -> 0x032a }
            com.mbridge.msdk.video.bt.module.MBridgeBTContainer$e r1 = new com.mbridge.msdk.video.bt.module.MBridgeBTContainer$e     // Catch:{ all -> 0x032a }
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r2 = r10.E     // Catch:{ all -> 0x032a }
            java.lang.String r3 = r10.d     // Catch:{ all -> 0x032a }
            java.lang.String r4 = r10.e     // Catch:{ all -> 0x032a }
            r1.<init>(r2, r11, r3, r4)     // Catch:{ all -> 0x032a }
            r0.execute(r1)     // Catch:{ all -> 0x032a }
            goto L_0x0331
        L_0x032a:
            java.lang.String r11 = V     // Catch:{ all -> 0x001a }
            java.lang.String r0 = "remove campaign failed"
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r11, (java.lang.String) r0)     // Catch:{ all -> 0x001a }
        L_0x0331:
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r11 = r10.E     // Catch:{ all -> 0x001a }
            if (r11 == 0) goto L_0x0388
            int r11 = r11.size()     // Catch:{ all -> 0x001a }
            if (r11 <= 0) goto L_0x0388
            com.mbridge.msdk.videocommon.setting.c r11 = r10.f     // Catch:{ all -> 0x001a }
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r0 = r10.E     // Catch:{ all -> 0x001a }
            java.lang.Object r0 = r0.get(r5)     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = (com.mbridge.msdk.foundation.entity.CampaignEx) r0     // Catch:{ all -> 0x001a }
            r10.a((com.mbridge.msdk.videocommon.setting.c) r11, (com.mbridge.msdk.foundation.entity.CampaignEx) r0)     // Catch:{ all -> 0x001a }
            goto L_0x0388
        L_0x0349:
            java.lang.String r11 = "big template webviewLayout is null"
            r10.b((java.lang.String) r11)     // Catch:{ all -> 0x001a }
            return
        L_0x034f:
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r0 = r10.E     // Catch:{ all -> 0x001a }
            if (r0 == 0) goto L_0x0371
            int r0 = r0.size()     // Catch:{ all -> 0x001a }
            if (r0 <= 0) goto L_0x0371
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r0 = r10.E     // Catch:{ all -> 0x001a }
            java.lang.Object r0 = r0.get(r5)     // Catch:{ all -> 0x001a }
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = (com.mbridge.msdk.foundation.entity.CampaignEx) r0     // Catch:{ all -> 0x001a }
            if (r0 == 0) goto L_0x0371
            if (r11 != 0) goto L_0x036b
            boolean r11 = r0.isDynamicView()     // Catch:{ all -> 0x001a }
            if (r11 == 0) goto L_0x0371
        L_0x036b:
            android.content.Context r11 = r10.x     // Catch:{ all -> 0x001a }
            r10.a((android.content.Context) r11)     // Catch:{ all -> 0x001a }
            return
        L_0x0371:
            java.lang.String r11 = "big template webview is null"
            r10.b((java.lang.String) r11)     // Catch:{ all -> 0x001a }
            goto L_0x0388
        L_0x0377:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "onCreate exception "
            r0.<init>(r1)
            r0.append(r11)
            java.lang.String r11 = r0.toString()
            r10.b((java.lang.String) r11)
        L_0x0388:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.bt.module.MBridgeBTContainer.onCreate(boolean):void");
    }

    public void onDestroy() {
        if (!this.D) {
            this.D = true;
            if (this.S != null) {
                o0.b("omsdk", "btc onDestroy");
                this.S.finish();
            }
            super.onDestroy();
            com.mbridge.msdk.video.bt.component.d c2 = com.mbridge.msdk.video.bt.component.d.c();
            c2.h(this.d + "_" + this.L);
            try {
                WindVaneWebView windVaneWebView = this.v;
                if (windVaneWebView != null) {
                    ViewGroup viewGroup = (ViewGroup) windVaneWebView.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeAllViews();
                    }
                    this.v.clearWebView();
                    this.v.release();
                }
                if (this.J != null) {
                    this.J = null;
                }
                if (this.G != null) {
                    this.G = null;
                }
                if (this.x != null) {
                    this.x = null;
                }
                List<CampaignEx> list = this.E;
                if (list != null && list.size() > 0) {
                    for (CampaignEx next : this.E) {
                        if (!(next == null || next.getRewardTemplateMode() == null)) {
                            com.mbridge.msdk.videocommon.a.e(this.d + "_" + next.getRequestId() + "_" + next.getRewardTemplateMode().e());
                        }
                    }
                    com.mbridge.msdk.video.dynview.energize.a.a().d();
                }
                com.mbridge.msdk.video.bt.component.d.c().a(this.C);
                com.mbridge.msdk.video.bt.component.d.c().b(this.d);
                com.mbridge.msdk.video.bt.component.d.c().b(this.d, this.L).remove(this.C);
                com.mbridge.msdk.video.bt.component.d.c().b(this.d, this.L).remove(this.K);
                com.mbridge.msdk.video.bt.component.d.c().b(this.d, this.L).clear();
            } catch (Throwable th) {
                o0.a(V, th.getMessage());
            }
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void onPause() {
        CampaignEx campaignEx;
        super.onPause();
        List<CampaignEx> list = this.E;
        if (list != null && list.size() > 0 && (campaignEx = this.E.get(0)) != null && campaignEx.isDynamicView()) {
            com.mbridge.msdk.video.dynview.energize.a.a().b();
        }
        try {
            LinkedHashMap<String, View> b2 = com.mbridge.msdk.video.bt.component.d.c().b(this.d, this.L);
            if (b2 != null && b2.size() > 0) {
                for (View next : b2.values()) {
                    if (next instanceof MBridgeBTVideoView) {
                        ((MBridgeBTVideoView) next).onPause();
                    }
                }
            }
        } catch (Throwable th) {
            o0.a(V, th.getMessage());
        }
    }

    public void onResume() {
        CampaignEx campaignEx;
        super.onResume();
        List<CampaignEx> list = this.E;
        if (list != null && list.size() > 0 && (campaignEx = this.E.get(0)) != null && campaignEx.isDynamicView()) {
            com.mbridge.msdk.video.dynview.energize.a.a().c();
        }
        if (!com.mbridge.msdk.foundation.feedback.b.f) {
            try {
                LinkedHashMap<String, View> b2 = com.mbridge.msdk.video.bt.component.d.c().b(this.d, this.L);
                if (b2 != null && b2.size() > 0) {
                    for (View next : b2.values()) {
                        if (next instanceof MBridgeBTVideoView) {
                            ((MBridgeBTVideoView) next).onResume();
                        }
                    }
                }
            } catch (Throwable th) {
                o0.a(V, th.getMessage());
            }
        }
    }

    public void onStop() {
        CampaignEx campaignEx;
        super.onStop();
        List<CampaignEx> list = this.E;
        if (list != null && list.size() > 0 && (campaignEx = this.E.get(0)) != null && campaignEx.isDynamicView()) {
            com.mbridge.msdk.video.dynview.energize.a.a().d();
        }
        try {
            LinkedHashMap<String, View> b2 = com.mbridge.msdk.video.bt.component.d.c().b(this.d, this.L);
            if (b2 != null && b2.size() > 0) {
                for (View next : b2.values()) {
                    if (next instanceof MBridgeBTVideoView) {
                        ((MBridgeBTVideoView) next).onStop();
                    }
                }
            }
        } catch (Throwable th) {
            o0.a(V, th.getMessage());
        }
    }

    public void reactDeveloper(Object obj, String str) {
        JSONObject jSONObject;
        int i;
        if (this.G == null || TextUtils.isEmpty(str)) {
            a(obj, "listener is null");
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            int optInt = jSONObject2.optInt("type");
            String optString = jSONObject2.optString("unitId", getUnitId());
            String optString2 = jSONObject2.optString(MBridgeConstans.PLACEMENT_ID, getPlacementId());
            JSONObject optJSONObject = jSONObject2.optJSONObject("data");
            CampaignEx campaignEx = this.E.get(0);
            boolean z2 = true;
            if (optInt == 1 && optJSONObject != null) {
                boolean optBoolean = optJSONObject.optBoolean("expired");
                if (campaignEx != null) {
                    if (optBoolean) {
                        campaignEx.setSpareOfferFlag(1);
                    } else {
                        campaignEx.setSpareOfferFlag(0);
                    }
                }
            }
            setCBT(campaignEx);
            JSONObject jSONObject3 = null;
            switch (optInt) {
                case 1:
                    this.G.a();
                    this.G.a(2, optString2, optString);
                    break;
                case 2:
                    if (optJSONObject != null) {
                        jSONObject3 = optJSONObject.optJSONObject("error");
                    }
                    String str2 = "";
                    if (jSONObject3 != null) {
                        str2 = jSONObject3.optString("msg");
                    }
                    this.G.a(str2);
                    this.G.a(4, optString2, optString);
                    break;
                case 3:
                    this.G.b(optString2, optString);
                    this.G.a(5, optString2, optString);
                    break;
                case 4:
                    try {
                        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                        eVar.a("type", 2);
                        com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000147", this.E, eVar);
                    } catch (Throwable th) {
                        o0.b(V, th.getMessage());
                    }
                    this.G.a(optString2, optString);
                    this.G.a(6, optString2, optString);
                    break;
                case 5:
                    this.G.a(jSONObject2.optBoolean("isAutoClick"), optString2, optString);
                    break;
                case 6:
                    if (optJSONObject != null) {
                        if (optJSONObject.optInt("convert") != 1) {
                            z2 = false;
                        }
                        jSONObject = optJSONObject.optJSONObject(s.j);
                        String optString3 = optJSONObject.optString("extra");
                        if (!TextUtils.isEmpty(optString3)) {
                            this.P = optString3;
                        }
                    } else {
                        z2 = false;
                        jSONObject = null;
                    }
                    CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(optJSONObject.optJSONObject("campaign"));
                    com.mbridge.msdk.videocommon.entity.c a2 = com.mbridge.msdk.videocommon.entity.c.a(jSONObject);
                    if (a2 == null) {
                        a2 = this.h;
                    }
                    this.G.a(7, optString2, optString);
                    try {
                        com.mbridge.msdk.foundation.same.report.metrics.e eVar2 = new com.mbridge.msdk.foundation.same.report.metrics.e();
                        eVar2.a("type", 2);
                        com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000152", eVar2);
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            e2.printStackTrace();
                        }
                    }
                    if (this.k && ((i = this.m) == com.mbridge.msdk.foundation.same.a.H || i == com.mbridge.msdk.foundation.same.a.I)) {
                        this.G.a(this.N, this.O);
                    }
                    if (!z2) {
                        a2.a(0);
                        o0.a("omsdk", "bt videoEvents :" + this.T);
                        MediaEvents mediaEvents = this.T;
                        if (mediaEvents != null) {
                            try {
                                mediaEvents.skipped();
                                this.T = null;
                            } catch (Exception e3) {
                                o0.a("omsdk", e3.getMessage());
                            }
                        }
                    }
                    this.G.a(z2, a2);
                    o0.a(V, "sendToServerRewardInfo");
                    if (!this.k && z2) {
                        if (parseCampaignWithBackData != null) {
                            com.mbridge.msdk.video.module.report.b.a(parseCampaignWithBackData, a2, optString, this.g, this.P);
                        } else {
                            com.mbridge.msdk.video.module.report.b.a(campaignEx, a2, optString, this.g, this.P);
                        }
                    }
                    com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000134", parseCampaignWithBackData);
                    break;
            }
            a(obj);
        } catch (JSONException e4) {
            a(obj, e4.getMessage());
            o0.a(V, e4.getMessage());
        }
    }

    public void reportUrls(Object obj, String str) {
        String str2 = str;
        o0.a(V, "reportUrls:" + str2);
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str2);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    int optInt = jSONObject.optInt("type");
                    String a2 = t0.a(jSONObject.optString("url"), "&tun=", k0.y() + "");
                    int optInt2 = jSONObject.optInt("report");
                    CampaignEx campaignEx = null;
                    if (optInt2 == 0) {
                        Context d2 = com.mbridge.msdk.foundation.controller.c.m().d();
                        List<CampaignEx> list = this.E;
                        if (list != null) {
                            campaignEx = list.get(0);
                        }
                        com.mbridge.msdk.click.a.a(d2, campaignEx, "", a2, false, optInt != 0);
                    } else {
                        Context d3 = com.mbridge.msdk.foundation.controller.c.m().d();
                        List<CampaignEx> list2 = this.E;
                        if (list2 != null) {
                            campaignEx = list2.get(0);
                        }
                        com.mbridge.msdk.click.a.a(d3, campaignEx, "", a2, false, optInt != 0, optInt2);
                    }
                }
                b(obj, "");
            } catch (Throwable th) {
                o0.b(V, "reportUrls", th);
            }
        }
    }

    public void setAdEvents(AdEvents adEvents) {
        this.U = adEvents;
    }

    public void setAdSession(AdSession adSession) {
        this.S = adSession;
    }

    public void setBTContainerCallback(com.mbridge.msdk.video.bt.module.listener.a aVar) {
        this.G = aVar;
    }

    public void setCBT(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return;
        }
        if (campaignEx.getSpareOfferFlag() == 1) {
            com.mbridge.msdk.videocommon.setting.c cVar = this.f;
            if (cVar == null) {
                return;
            }
            if (cVar.A() == 1) {
                campaignEx.setCbt(1);
            } else {
                campaignEx.setCbt(0);
            }
        } else {
            campaignEx.setCbt(0);
        }
    }

    public void setCampaignDownLoadTasks(List<com.mbridge.msdk.videocommon.download.a> list) {
        this.F = list;
    }

    public void setCampaigns(List<CampaignEx> list) {
        CampaignEx campaignEx;
        this.E = list;
        String str = "";
        if (list != null) {
            try {
                if (list.size() > 0 && (campaignEx = list.get(0)) != null) {
                    str = campaignEx.getCurrentLocalRid();
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                    return;
                }
                return;
            }
        }
        if (!TextUtils.isEmpty(str)) {
            this.R = com.mbridge.msdk.foundation.same.report.metrics.d.b().a(str);
        }
        if (this.R == null) {
            this.R = new com.mbridge.msdk.foundation.same.report.metrics.c();
        }
        this.R.h(str);
        this.R.b(list);
    }

    public void setChoiceOneCallback(com.mbridge.msdk.video.dynview.listener.d dVar) {
        this.Q = dVar;
    }

    public void setDeveloperExtraData(String str) {
        this.P = str;
    }

    public void setJSFactory(com.mbridge.msdk.video.signal.factory.b bVar) {
        this.q = bVar;
    }

    public void setNotchPadding(int i, int i2, int i3, int i4, int i5) {
        int i6 = i2;
        int i7 = i3;
        int i8 = i4;
        int i9 = i5;
        try {
            String a2 = b0.a(i, i2, i3, i4, i5);
            o0.b(V, a2);
            WindVaneWebView windVaneWebView = this.v;
            if (windVaneWebView != null) {
                if ((windVaneWebView.getObject() instanceof k) && !TextUtils.isEmpty(a2)) {
                    ((k) this.v.getObject()).a(a2);
                    com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.v, "oncutoutfetched", Base64.encodeToString(a2.getBytes(), 0));
                }
            }
            a(i6, i8, i7, i9);
            com.mbridge.msdk.video.bt.component.d.c().a(i, i2, i3, i4, i5);
            LinkedHashMap<String, View> b2 = com.mbridge.msdk.video.bt.component.d.c().b(this.d, this.L);
            if (b2 != null && b2.size() > 0) {
                for (View next : b2.values()) {
                    if (next instanceof MBridgeBTVideoView) {
                        ((MBridgeBTVideoView) next).setNotchPadding(i6, i7, i8, i9);
                    }
                    if (next instanceof MBTempContainer) {
                        ((MBTempContainer) next).setNotchPadding(i, i2, i3, i4, i5);
                    }
                    if ((next instanceof WindVaneWebView) && !TextUtils.isEmpty(a2)) {
                        com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((Object) next, "oncutoutfetched", Base64.encodeToString(a2.getBytes(), 0));
                    }
                }
            }
        } catch (Throwable th) {
            o0.a(V, th.getMessage());
        }
    }

    public void setShowRewardVideoListener(h hVar) {
        this.H = hVar;
    }

    public void setVideoEvents(MediaEvents mediaEvents) {
        this.T = mediaEvents;
    }

    private WindVaneWebView c(String str) {
        a.C0258a b2 = com.mbridge.msdk.videocommon.a.b(str);
        if (b2 == null) {
            return null;
        }
        this.C = b2.a();
        String str2 = V;
        o0.a(str2, "get BT wraper.getTag = " + this.C);
        b2.a("");
        return b2.b();
    }

    /* access modifiers changed from: private */
    public void d(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                HashMap hashMap = new HashMap();
                List<com.mbridge.msdk.foundation.entity.d> a2 = com.mbridge.msdk.foundation.db.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(campaignEx.getCampaignUnitId(), campaignEx.getRequestId());
                if (a2 != null && a2.size() > 0 && a2.get(0) != null) {
                    int c2 = a2.get(0).c();
                    String b2 = a2.get(0).b();
                    if (c2 == 1) {
                        hashMap.put("encrypt_p=", "encrypt_p=" + b2);
                        hashMap.put("irlfa=", "irlfa=1");
                        for (Map.Entry entry : hashMap.entrySet()) {
                            campaignEx.setOnlyImpressionURL(campaignEx.getOnlyImpressionURL().replaceAll((String) entry.getKey(), (String) entry.getValue()));
                        }
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private com.mbridge.msdk.video.bt.module.listener.b k() {
        if (this.J == null) {
            this.J = new c();
        }
        return this.J;
    }

    private void l() {
        AdSession adSession = this.S;
        if (adSession != null) {
            try {
                adSession.registerAdView(this);
                this.S.start();
                o0.a("omsdk", "btc:  adSession.start();");
                if (this.U != null) {
                    o0.a("omsdk", "btc:   adEvents.loaded");
                    this.U.loaded(VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE));
                    o0.a("omsdk", "btc:   adEvents.impressionOccurred");
                    this.U.impressionOccurred();
                }
            } catch (Exception e2) {
                o0.a("omsdk", e2.getMessage());
            }
        }
    }

    public void b(String str) {
        h hVar = this.H;
        if (hVar != null) {
            hVar.a(this.R, str);
        }
        super.b(str);
    }

    public void e(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                List<String> pv_urls = campaignEx.getPv_urls();
                if (pv_urls != null && pv_urls.size() > 0) {
                    for (String a2 : pv_urls) {
                        CampaignEx campaignEx2 = campaignEx;
                        com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx2, this.d, a2, false, true);
                    }
                }
            } catch (Throwable th) {
                o0.b(V, th.getMessage());
            }
        }
    }

    public class a implements com.mbridge.msdk.foundation.feedback.a {
        public a() {
        }

        public void a() {
            String str;
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put("status", 1);
                }
                str = jSONObject.toString();
            } catch (Throwable th) {
                o0.b(MBridgeBTContainer.V, th.getMessage(), th);
                str = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeBTContainer.this.v, "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
        }

        public void close() {
            String str;
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put("status", 2);
                }
                str = jSONObject.toString();
            } catch (Throwable th) {
                o0.b(MBridgeBTContainer.V, th.getMessage(), th);
                str = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeBTContainer.this.v, "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
        }

        public void a(String str) {
            String str2;
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put("status", 2);
                }
                str2 = jSONObject.toString();
            } catch (Throwable th) {
                o0.b(MBridgeBTContainer.V, th.getMessage(), th);
                str2 = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeBTContainer.this.v, "onFeedbackAlertStatusNotify", Base64.encodeToString(str2.getBytes(), 2));
        }
    }

    private void a(Context context) {
        if (this.Q == null) {
            b("ChoiceOneCallback is null");
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("choice_one_callback", this.Q);
        com.mbridge.msdk.video.dynview.b.a().a(context, this.E, new b(), hashMap);
    }

    private com.mbridge.msdk.videocommon.download.a c(CampaignEx campaignEx) {
        List<com.mbridge.msdk.videocommon.download.a> list = this.F;
        if (list == null || campaignEx == null) {
            return null;
        }
        for (com.mbridge.msdk.videocommon.download.a next : list) {
            if (next.c().getId().equals(campaignEx.getId())) {
                o0.a(V, "tempContainer task initSuccess");
                return next;
            }
        }
        return null;
    }

    public class c implements com.mbridge.msdk.video.bt.module.listener.b {
        public c() {
        }

        public void a(String str) {
            if (MBridgeBTContainer.this.v != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", str);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(MBridgeConstans.PLACEMENT_ID, MBridgeBTContainer.this.e);
                    jSONObject2.put("unitId", MBridgeBTContainer.this.d);
                    jSONObject.put("data", jSONObject2);
                    String j = MBridgeBTContainer.V;
                    o0.a(j, " BT Call H5 onAdShow " + jSONObject.toString());
                } catch (JSONException e) {
                    o0.a(MBridgeBTContainer.V, e.getMessage());
                }
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeBTContainer.this.v, "onSubPlayTemplateViewPlayStart", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            }
        }

        public void b(String str, String str2, String str3) {
            if (MBridgeBTContainer.this.v != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", str);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(MBridgeConstans.PLACEMENT_ID, str2);
                    jSONObject2.put("unitId", str3);
                    jSONObject.put("data", jSONObject2);
                    String j = MBridgeBTContainer.V;
                    o0.a(j, " BT Call H5 onVideoAdClicked " + jSONObject.toString());
                } catch (JSONException e) {
                    o0.a(MBridgeBTContainer.V, e.getMessage());
                }
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeBTContainer.this.v, "onSubPlayTemplateViewClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            }
        }

        public void c(String str, String str2, String str3) {
            if (MBridgeBTContainer.this.v != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", str);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(MBridgeConstans.PLACEMENT_ID, str2);
                    jSONObject2.put("unitId", str3);
                    jSONObject.put("data", jSONObject2);
                    String j = MBridgeBTContainer.V;
                    o0.a(j, " BT Call H5 onEndcardShow " + jSONObject.toString());
                } catch (JSONException e) {
                    o0.a(MBridgeBTContainer.V, e.getMessage());
                }
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeBTContainer.this.v, "onSubPlayTemplateViewEndcardShowSuccess", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            }
        }

        public void a(String str, boolean z, com.mbridge.msdk.videocommon.entity.c cVar) {
            if (MBridgeBTContainer.this.v != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", str);
                    JSONObject jSONObject2 = new JSONObject();
                    if (cVar != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("name", cVar.c());
                        jSONObject3.put("amount", cVar.a());
                        jSONObject2.put(s.j, jSONObject3);
                    }
                    jSONObject2.put("isComplete", z);
                    jSONObject2.put("convert", z ? 1 : 2);
                    jSONObject.put("data", jSONObject2);
                    String j = MBridgeBTContainer.V;
                    o0.a(j, " BT Call H5 onAdClose " + jSONObject.toString());
                } catch (JSONException e) {
                    o0.a(MBridgeBTContainer.V, e.getMessage());
                }
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeBTContainer.this.v, "onSubPlayTemplateViewCloseBtnClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeBTContainer.this.v, "onSubPlayTemplateViewDismissed", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            }
        }

        public void a(boolean z, int i) {
            boolean unused = MBridgeBTContainer.this.N = z;
            int unused2 = MBridgeBTContainer.this.O = i;
        }

        public void a(String str, String str2) {
            if (MBridgeBTContainer.this.v != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", str);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(MBridgeConstans.PLACEMENT_ID, MBridgeBTContainer.this.e);
                    jSONObject2.put("unitId", MBridgeBTContainer.this.d);
                    jSONObject2.put("error", str2);
                    jSONObject.put("data", jSONObject2);
                    String j = MBridgeBTContainer.V;
                    o0.a(j, " BT Call H5 onShowFail " + jSONObject.toString());
                } catch (JSONException e) {
                    o0.a(MBridgeBTContainer.V, e.getMessage());
                }
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeBTContainer.this.v, "onSubPlayTemplateViewPlayFailed", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            }
        }

        public void a(String str, String str2, String str3) {
            if (MBridgeBTContainer.this.v != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", str);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("convert", true);
                    jSONObject2.put(MBridgeConstans.PLACEMENT_ID, str2);
                    jSONObject2.put("unitId", str3);
                    jSONObject.put("data", jSONObject2);
                    String j = MBridgeBTContainer.V;
                    o0.a(j, " BT Call H5 onVideoComplete " + jSONObject.toString());
                } catch (JSONException e) {
                    o0.a(MBridgeBTContainer.V, e.getMessage());
                }
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeBTContainer.this.v, "onSubPlayTemplateViewPlayCompleted", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            }
        }

        public void a(String str, int i, String str2, String str3) {
            if (MBridgeBTContainer.this.H != null) {
                MBridgeBTContainer.this.H.a(i, str2, str3);
            }
        }
    }

    public MBridgeBTContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    private void a(int i, int i2, int i3, int i4) {
        TextView textView;
        FrameLayout.LayoutParams layoutParams;
        List<CampaignEx> list = this.E;
        if (list != null && list.size() > 0) {
            try {
                if (this.E.get(0).isDynamicView() && (textView = this.y) != null && (layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams()) != null) {
                    if (i > 0) {
                        layoutParams.leftMargin = i;
                    }
                    if (i3 > 0) {
                        layoutParams.rightMargin = i3;
                    }
                    if (i2 > 0) {
                        layoutParams.topMargin = i2;
                    }
                    if (i4 > 0) {
                        layoutParams.bottomMargin = i4;
                    }
                    this.y.setLayoutParams(layoutParams);
                    if (this.z != null) {
                        try {
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(this.z.getLayoutParams());
                            layoutParams2.leftMargin = layoutParams.rightMargin;
                            layoutParams2.topMargin = layoutParams.topMargin;
                            this.z.setLayoutParams(layoutParams2);
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                }
            } catch (Exception e3) {
                o0.b(V, e3.getMessage());
            }
        }
    }

    public class b implements com.mbridge.msdk.video.dynview.listener.h {
        public b() {
        }

        public void a(com.mbridge.msdk.video.dynview.a aVar) {
            CampaignEx campaignEx;
            String sb;
            if (aVar == null) {
                return;
            }
            if (MBridgeBTContainer.this.t == null || aVar.b() == null) {
                MBridgeBTContainer.this.b("nativeview is null");
                return;
            }
            MBridgeBTContainer.this.t.removeAllViews();
            MBridgeBTContainer.this.t.addView(aVar.b());
            MBridgeBTContainer mBridgeBTContainer = MBridgeBTContainer.this;
            TextView unused = mBridgeBTContainer.y = (TextView) mBridgeBTContainer.findViewById(mBridgeBTContainer.findID("mbridge_choice_one_countdown_tv"));
            MBridgeBTContainer mBridgeBTContainer2 = MBridgeBTContainer.this;
            ImageView unused2 = mBridgeBTContainer2.z = (ImageView) mBridgeBTContainer2.findViewById(mBridgeBTContainer2.findID("mbridge_iv_link"));
            if (MBridgeBTContainer.this.G != null) {
                MBridgeBTContainer.this.G.a();
                MBridgeBTContainer.this.G.a(2, MBridgeBTContainer.this.e, MBridgeBTContainer.this.d);
            }
            if (MBridgeBTContainer.this.E != null && MBridgeBTContainer.this.E.size() > 0 && (campaignEx = (CampaignEx) MBridgeBTContainer.this.E.get(0)) != null) {
                if (campaignEx.isBidCampaign()) {
                    MBridgeBTContainer.this.d(campaignEx);
                }
                String onlyImpressionURL = campaignEx.getOnlyImpressionURL();
                com.mbridge.msdk.videocommon.setting.c c = com.mbridge.msdk.videocommon.setting.b.b().c(com.mbridge.msdk.foundation.controller.c.m().b(), MBridgeBTContainer.this.d);
                int A = c != null ? c.A() : 1;
                if (campaignEx.getSpareOfferFlag() == 1) {
                    StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(onlyImpressionURL, "&to=1&cbt=");
                    OooOO0o.append(campaignEx.getCbt());
                    OooOO0o.append("&tmorl=");
                    OooOO0o.append(A);
                    sb = OooOO0o.toString();
                } else {
                    StringBuilder OooOO0o2 = C2371HISPj7KHQ7.OooOO0o(onlyImpressionURL, "&to=0&cbt=");
                    OooOO0o2.append(campaignEx.getCbt());
                    OooOO0o2.append("&tmorl=");
                    OooOO0o2.append(A);
                    sb = OooOO0o2.toString();
                }
                com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx, MBridgeBTContainer.this.d, sb, false, true, com.mbridge.msdk.click.retry.a.n);
                com.mbridge.msdk.foundation.same.buffer.b.l.put(campaignEx.getOnlyImpressionURL(), Long.valueOf(System.currentTimeMillis()));
                MBridgeBTContainer.this.e(campaignEx);
                try {
                    com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                    eVar.a("type", "choseFromTwoShow");
                    com.mbridge.msdk.video.module.report.a.a("2000103", campaignEx, eVar);
                } catch (Exception e) {
                    if (MBridgeConstans.DEBUG) {
                        e.printStackTrace();
                    }
                }
            }
        }

        public void a(com.mbridge.msdk.video.dynview.error.a aVar) {
            String str;
            if (aVar != null) {
                str = "errorCode:" + aVar.b() + "Msg:" + aVar.c();
            } else {
                str = "";
            }
            MBridgeBTContainer.this.b("nativeview is null" + str);
        }
    }
}
