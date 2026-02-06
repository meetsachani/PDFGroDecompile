package com.mbridge.msdk.video.module;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.mmadbridge.adsession.media.InteractionType;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.ironsource.d9;
import com.ironsource.e4;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeSegmentsProgressBar;
import com.mbridge.msdk.dycreator.baseview.cusview.SoundImageView;
import com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewBehaviourListener;
import com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewParameters;
import com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.y;
import com.mbridge.msdk.foundation.tools.y0;
import com.mbridge.msdk.foundation.tools.z0;
import com.mbridge.msdk.mbsignalcommon.commonwebview.CollapsibleWebView;
import com.mbridge.msdk.mbsignalcommon.commonwebview.CommonWebView;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener;
import com.mbridge.msdk.playercommon.PlayerView;
import com.mbridge.msdk.widget.FeedBackButton;
import com.mbridge.msdk.widget.dialog.MBAlertDialog;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONException;
import org.json.JSONObject;

public class MBridgeVideoView extends MBridgeBaseView implements com.mbridge.msdk.video.signal.j {
    private static int R0 = 0;
    private static int S0 = 0;
    private static int T0 = 0;
    private static int U0 = 0;
    private static int V0 = 0;
    /* access modifiers changed from: private */
    public static boolean W0 = false;
    /* access modifiers changed from: private */
    public static long X0;
    /* access modifiers changed from: private */
    public boolean A;
    /* access modifiers changed from: private */
    public int A0 = 5;
    /* access modifiers changed from: private */
    public FrameLayout B;
    private int B0 = 5;
    private MBridgeClickCTAView C;
    /* access modifiers changed from: private */
    public int C0 = 5;
    private com.mbridge.msdk.video.signal.factory.b D;
    private AcquireRewardPopViewParameters D0;
    /* access modifiers changed from: private */
    public int E;
    /* access modifiers changed from: private */
    public MBAcquireRewardPopView E0;
    /* access modifiers changed from: private */
    public int F;
    private boolean F0 = false;
    private RelativeLayout G;
    /* access modifiers changed from: private */
    public RelativeLayout G0;
    private boolean H = false;
    /* access modifiers changed from: private */
    public CollapsibleWebView H0;
    /* access modifiers changed from: private */
    public boolean I = false;
    /* access modifiers changed from: private */
    public RelativeLayout I0;
    /* access modifiers changed from: private */
    public boolean J = false;
    /* access modifiers changed from: private */
    public boolean J0 = false;
    private String K;
    /* access modifiers changed from: private */
    public int K0 = 0;
    /* access modifiers changed from: private */
    public int L;
    /* access modifiers changed from: private */
    public boolean L0 = false;
    private int M;
    /* access modifiers changed from: private */
    public boolean M0 = false;
    private int N;
    private w N0 = new w(this);
    private MBAlertDialog O;
    private boolean O0 = false;
    private com.mbridge.msdk.widget.dialog.b P;
    private Runnable P0 = new k();
    /* access modifiers changed from: private */
    public String Q = "";
    /* access modifiers changed from: private */
    public final Runnable Q0 = new m();
    private double R;
    private double S;
    private boolean T = false;
    private boolean U = false;
    private boolean V = false;
    private boolean W = false;
    private boolean a0 = false;
    private boolean b0 = false;
    private boolean c0 = false;
    /* access modifiers changed from: private */
    public boolean d0 = false;
    private boolean e0 = false;
    private int f0;
    /* access modifiers changed from: private */
    public boolean g0 = false;
    private int h0 = 2;
    private AdSession i0;
    /* access modifiers changed from: private */
    public MediaEvents j0;
    /* access modifiers changed from: private */
    public String k0;
    /* access modifiers changed from: private */
    public int l0;
    /* access modifiers changed from: private */
    public TextView m;
    private int m0;
    public List<CampaignEx> mCampOrderViewData;
    public int mCampaignSize = 1;
    public int mCurrPlayNum = 1;
    public int mCurrentPlayProgressTime = 0;
    public int mMuteSwitch = 0;
    public PlayerView mPlayerView;
    public SoundImageView mSoundImageView;
    /* access modifiers changed from: private */
    public View n;
    private int n0;
    /* access modifiers changed from: private */
    public RelativeLayout o;
    /* access modifiers changed from: private */
    public boolean o0 = false;
    /* access modifiers changed from: private */
    public ImageView p;
    /* access modifiers changed from: private */
    public boolean p0 = false;
    /* access modifiers changed from: private */
    public ProgressBar q;
    /* access modifiers changed from: private */
    public boolean q0 = false;
    /* access modifiers changed from: private */
    public FeedBackButton r;
    /* access modifiers changed from: private */
    public boolean r0 = true;
    /* access modifiers changed from: private */
    public ImageView s;
    /* access modifiers changed from: private */
    public boolean s0 = false;
    /* access modifiers changed from: private */
    public MBridgeSegmentsProgressBar t;
    private boolean t0 = false;
    public TextView tvFlag;
    /* access modifiers changed from: private */
    public com.mbridge.msdk.video.module.listener.a u;
    /* access modifiers changed from: private */
    public boolean u0 = false;
    /* access modifiers changed from: private */
    public u v;
    /* access modifiers changed from: private */
    public boolean v0 = false;
    /* access modifiers changed from: private */
    public boolean w = false;
    /* access modifiers changed from: private */
    public boolean w0 = false;
    /* access modifiers changed from: private */
    public com.mbridge.msdk.video.dynview.listener.a x;
    /* access modifiers changed from: private */
    public AlphaAnimation x0;
    /* access modifiers changed from: private */
    public com.mbridge.msdk.video.dynview.listener.f y;
    private MBridgeBaitClickView y0;
    /* access modifiers changed from: private */
    public int z = 0;
    /* access modifiers changed from: private */
    public int z0 = 0;

    public class a implements Runnable {
        public a() {
        }

        public void run() {
            boolean unused = MBridgeVideoView.this.d0 = true;
        }
    }

    public class b implements Runnable {
        final /* synthetic */ int a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f6125b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;

        public b(int i, int i2, int i3, int i4) {
            this.a = i;
            this.f6125b = i2;
            this.c = i3;
            this.d = i4;
        }

        public void run() {
            if (MBridgeVideoView.this.o != null) {
                MBridgeVideoView.this.o.setVisibility(0);
                CampaignEx campaignEx = MBridgeVideoView.this.f6106b;
                if (campaignEx != null && campaignEx.getAdSpaceT() != 2) {
                    MBridgeVideoView.this.o.setPadding(this.a, this.f6125b, this.c, this.d);
                    MBridgeVideoView.this.o.startAnimation(MBridgeVideoView.this.x0);
                }
            }
        }
    }

    public class c implements com.mbridge.msdk.foundation.same.image.c {

        public class a implements Runnable {
            final /* synthetic */ Bitmap a;

            /* renamed from: com.mbridge.msdk.video.module.MBridgeVideoView$c$a$a  reason: collision with other inner class name */
            public class C0254a implements Runnable {
                final /* synthetic */ Bitmap a;

                public C0254a(Bitmap bitmap) {
                    this.a = bitmap;
                }

                public void run() {
                    MBridgeVideoView.this.p.setVisibility(0);
                    MBridgeVideoView.this.p.setImageBitmap(this.a);
                }
            }

            public a(Bitmap bitmap) {
                this.a = bitmap;
            }

            public void run() {
                try {
                    MBridgeVideoView.this.p.post(new C0254a(y.a(this.a, 10)));
                } catch (Exception e) {
                    o0.b(MBridgeBaseView.TAG, e.getMessage());
                }
            }
        }

        public c() {
        }

        public void onFailedLoad(String str, String str2) {
            o0.b(MBridgeBaseView.TAG, str);
        }

        public void onSuccessLoad(Bitmap bitmap, String str) {
            if (bitmap != null) {
                try {
                    if (!bitmap.isRecycled() && MBridgeVideoView.this.p != null) {
                        com.mbridge.msdk.foundation.same.threadpool.a.a().execute(new a(bitmap));
                    }
                } catch (Throwable th) {
                    o0.b(MBridgeBaseView.TAG, th.getMessage());
                }
            }
        }
    }

    public class d implements CollapsibleWebView.e {
        public d() {
        }

        public void a(View view, Map<String, String> map) {
        }

        public void b(View view, Map<String, String> map) {
            String str;
            String str2 = "";
            if (map != null) {
                String str3 = map.get("url");
                if (str3 != null) {
                    str2 = str3;
                }
                str = map.get("description");
            } else {
                str = str2;
            }
            a(str2, str);
        }

        public void a(View view, String str) {
            JSONObject jSONObject;
            if (!MBridgeVideoView.this.J0) {
                boolean unused = MBridgeVideoView.this.J0 = true;
                if (!(MBridgeVideoView.this.G0 == null || MBridgeVideoView.this.G0.getVisibility() == 0)) {
                    MBridgeVideoView.this.G0.setVisibility(0);
                }
                Context context = MBridgeVideoView.this.getContext();
                MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                com.mbridge.msdk.click.a.a(context, mBridgeVideoView.f6106b, mBridgeVideoView.getUnitId(), MBridgeVideoView.this.f6106b.getNoticeUrl(), true, false, com.mbridge.msdk.click.retry.a.o);
                com.mbridge.msdk.video.module.report.b.a(com.mbridge.msdk.foundation.controller.c.m().d().getApplicationContext(), MBridgeVideoView.this.f6106b);
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("result", 1);
                if (MBridgeVideoView.this.u != null) {
                    try {
                        jSONObject = new JSONObject();
                        try {
                            jSONObject.put(com.mbridge.msdk.foundation.same.a.j, MBridgeVideoView.this.a(0));
                        } catch (JSONException e) {
                            e = e;
                        }
                    } catch (JSONException e2) {
                        e = e2;
                        jSONObject = null;
                        e.printStackTrace();
                        MBridgeVideoView.this.u.a(Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, jSONObject);
                        MBridgeVideoView.this.f6106b.setClickType(1);
                        MBridgeVideoView.this.f6106b.setClickTempSource(1);
                        MBridgeVideoView.this.f6106b.setTriggerClickSource(2);
                        com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000149", MBridgeVideoView.this.f6106b);
                        eVar.a("type", 9);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add("web_view");
                        eVar.a("click_path", arrayList.toString());
                        com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000150", MBridgeVideoView.this.f6106b, eVar);
                        eVar.a("url", str);
                        com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_webview_render", MBridgeVideoView.this.f6106b, eVar);
                    }
                    MBridgeVideoView.this.u.a(Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, jSONObject);
                    MBridgeVideoView.this.f6106b.setClickType(1);
                    MBridgeVideoView.this.f6106b.setClickTempSource(1);
                    MBridgeVideoView.this.f6106b.setTriggerClickSource(2);
                    com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000149", MBridgeVideoView.this.f6106b);
                    eVar.a("type", 9);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add("web_view");
                    eVar.a("click_path", arrayList2.toString());
                    com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000150", MBridgeVideoView.this.f6106b, eVar);
                }
                eVar.a("url", str);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_webview_render", MBridgeVideoView.this.f6106b, eVar);
            }
        }

        public void b(View view, String str) {
            a(str, e4.f);
        }

        private void a(String str, String str2) {
            if (!MBridgeVideoView.this.J0) {
                boolean unused = MBridgeVideoView.this.J0 = true;
                if (str == null) {
                    str = "";
                }
                if (MBridgeVideoView.this.G0 != null && MBridgeVideoView.this.G0.getVisibility() == 0) {
                    MBridgeVideoView.this.G0.setVisibility(8);
                }
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("result", 2);
                eVar.a("url", str);
                eVar.a("reason", str2);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_webview_render", MBridgeVideoView.this.f6106b, eVar);
            }
        }
    }

    public class e extends WebViewClient {
        public e() {
        }

        public void onPageFinished(WebView webView, String str) {
        }

        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        }

        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            o0.b(MBridgeBaseView.TAG, "WebView called onRenderProcessGone");
            if (webView != null) {
                try {
                    ViewGroup viewGroup = (ViewGroup) webView.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(webView);
                    }
                    if (webView instanceof WindVaneWebView) {
                        ((WindVaneWebView) webView).release();
                    } else {
                        webView.destroy();
                    }
                } catch (Throwable th) {
                    o0.b(MBridgeBaseView.TAG, th.getMessage());
                }
            }
            return true;
        }
    }

    public class f implements CommonWebView.h {
        public f() {
        }

        public void a() {
            if (MBridgeVideoView.this.I0 != null) {
                MBridgeVideoView.this.I0.setVisibility(0);
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("status", 1);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_webview_zoom", MBridgeVideoView.this.f6106b, eVar);
            }
            if (MBridgeVideoView.this.H0 != null) {
                MBridgeVideoView.this.H0.setCustomizedToolBarMarginWidthPixel(0, 0, 0, 0);
            }
            MBridgeVideoView.this.p();
        }
    }

    public class g implements CommonWebView.h {
        public g() {
        }

        public void a() {
            if (MBridgeVideoView.this.I0 != null) {
                MBridgeVideoView.this.I0.setVisibility(8);
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("status", 2);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_webview_zoom", MBridgeVideoView.this.f6106b, eVar);
            }
            if (MBridgeVideoView.this.H0 != null) {
                MBridgeVideoView.this.H0.setCustomizedToolBarMarginWidthPixel(0, MBridgeVideoView.this.K0, 0, 0);
            }
            MBridgeVideoView.this.o();
        }
    }

    public class h implements View.OnClickListener {
        public h() {
        }

        public void onClick(View view) {
            if (MBridgeVideoView.this.I0 != null) {
                MBridgeVideoView.this.I0.setVisibility(0);
            }
            if (MBridgeVideoView.this.G0 != null) {
                MBridgeVideoView.this.G0.setVisibility(8);
            }
            if (!MBridgeVideoView.this.s0) {
                MBridgeVideoView.this.p();
            }
        }
    }

    public class i implements View.OnClickListener {
        public i() {
        }

        public void onClick(View view) {
            MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
            if (mBridgeVideoView.notifyListener != null) {
                mBridgeVideoView.f6106b.setTriggerClickSource(2);
                MBridgeVideoView.this.b("bait_click_clicked");
            }
        }
    }

    public class j implements AcquireRewardPopViewBehaviourListener {
        public j() {
        }

        public void onOutOfContentClicked(float f, float f2) {
            if (MBridgeVideoView.this.u != null) {
                MBridgeVideoView.this.u.a(105, "");
            }
        }

        public void onReceivedFail(String str) {
            boolean unused = MBridgeVideoView.this.J = false;
            if (com.mbridge.msdk.util.b.b()) {
                MBridgeVideoView.this.setCover(false);
            }
            MBridgeVideoView.this.p();
            MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
            com.mbridge.msdk.foundation.same.report.j.a(mBridgeVideoView.f6106b, mBridgeVideoView.Q, MBridgeVideoView.this.z0, 2, str);
        }

        public void onReceivedSuccess(int i) {
            boolean unused = MBridgeVideoView.this.J = false;
            if (com.mbridge.msdk.util.b.b()) {
                MBridgeVideoView.this.setCover(false);
            }
            int z = MBridgeVideoView.this.getVideoCompleteTime() - i;
            MBridgeVideoView.this.f6106b.setVideoCompleteTime(z);
            MBridgeVideoView.this.p();
            com.mbridge.msdk.video.module.listener.a aVar = MBridgeVideoView.this.notifyListener;
            if (aVar != null) {
                aVar.a(130, Integer.valueOf(z));
            }
            MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
            com.mbridge.msdk.foundation.same.report.j.a(mBridgeVideoView.f6106b, mBridgeVideoView.Q, MBridgeVideoView.this.z0, 1, "");
        }
    }

    public class k implements Runnable {
        public k() {
        }

        public void run() {
            if (MBridgeVideoView.this.B != null) {
                MBridgeVideoView.this.B.setVisibility(8);
            }
        }
    }

    public class m implements Runnable {
        public m() {
        }

        public void run() {
            if (MBridgeVideoView.this.A0 <= 0) {
                MBridgeVideoView.this.showRewardPopView();
                MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                mBridgeVideoView.removeCallbacks(mBridgeVideoView.Q0);
                return;
            }
            MBridgeVideoView.W(MBridgeVideoView.this);
            MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
            mBridgeVideoView2.postDelayed(mBridgeVideoView2.Q0, 1000);
        }
    }

    public class n implements PlayerView.OnPlayerViewVisibleListener {
        public n() {
        }

        public void playerViewVisibleCallback() {
            if (!MBridgeVideoView.this.w) {
                boolean unused = MBridgeVideoView.this.w = true;
                MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                if (mBridgeVideoView.notifyListener != null && mBridgeVideoView.v != null) {
                    MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
                    mBridgeVideoView2.notifyListener.a(20, mBridgeVideoView2.v);
                }
            }
        }
    }

    public class o implements View.OnClickListener {
        public o() {
        }

        public void onClick(View view) {
            if (MBridgeVideoView.this.notifyListener != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(com.mbridge.msdk.foundation.same.a.j, MBridgeVideoView.this.mPlayerView.buildH5JsonObject(0));
                } catch (Exception e) {
                    e.printStackTrace();
                }
                MBridgeVideoView.this.f6106b.setClickTempSource(1);
                MBridgeVideoView.this.f6106b.setTriggerClickSource(2);
                MBridgeVideoView.this.notifyListener.a(1, jSONObject);
            }
            if (MBridgeVideoView.this.j0 != null) {
                try {
                    MBridgeVideoView.this.j0.adUserInteraction(InteractionType.CLICK);
                    o0.a("omsdk", "play video view:  click");
                } catch (Exception e2) {
                    o0.b("omsdk", e2.getMessage());
                }
            }
            MBridgeVideoView.this.setCTALayoutVisibleOrGone();
        }
    }

    public class p implements View.OnClickListener {
        public p() {
        }

        public void onClick(View view) {
            MBridgeVideoView.this.f6106b.setClickTempSource(1);
            MBridgeVideoView.this.f6106b.setTriggerClickSource(2);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_player_click", MBridgeVideoView.this.f6106b);
            if (MBridgeVideoView.this.notifyListener != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(com.mbridge.msdk.foundation.same.a.j, MBridgeVideoView.this.mPlayerView.buildH5JsonObject(0));
                } catch (Exception e) {
                    e.printStackTrace();
                }
                MBridgeVideoView.this.notifyListener.a(1, jSONObject);
            }
        }
    }

    public class q implements View.OnClickListener {
        public q() {
        }

        public void onClick(View view) {
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            Integer num = 2;
            PlayerView playerView = MBridgeVideoView.this.mPlayerView;
            if (playerView != null) {
                eVar.a("mute_state", Boolean.valueOf(playerView.isSilent()));
                if (MBridgeVideoView.this.mPlayerView.isSilent()) {
                    num = 1;
                }
            }
            if (num.intValue() == 1) {
                MBridgeVideoView.this.mMuteSwitch = 2;
            } else {
                MBridgeVideoView.this.mMuteSwitch = 1;
            }
            com.mbridge.msdk.video.module.listener.a aVar = MBridgeVideoView.this.notifyListener;
            if (aVar != null) {
                aVar.a(5, num);
            }
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_sound_click", MBridgeVideoView.this.f6106b, eVar);
        }
    }

    public class r implements View.OnClickListener {
        public r() {
        }

        public void onClick(View view) {
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("type", 1);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000152", eVar);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000148", MBridgeVideoView.this.f6106b, eVar);
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    e.printStackTrace();
                }
            }
            if (MBridgeVideoView.this.g0) {
                boolean unused = MBridgeVideoView.this.v0 = true;
                CampaignEx campaignEx = MBridgeVideoView.this.f6106b;
                if (campaignEx != null && campaignEx.getRewardTemplateMode() != null && MBridgeVideoView.this.f6106b.getRewardTemplateMode().f() == 5002010 && MBridgeVideoView.this.s0) {
                    MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                    if (mBridgeVideoView.notifyListener != null) {
                        boolean unused2 = mBridgeVideoView.L0 = true;
                        MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
                        mBridgeVideoView2.notifyListener.a(2, mBridgeVideoView2.c(mBridgeVideoView2.s0));
                    }
                } else if (!MBridgeVideoView.this.r0) {
                    com.mbridge.msdk.video.module.listener.a aVar = MBridgeVideoView.this.notifyListener;
                    if (aVar != null) {
                        aVar.a(Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, "");
                    }
                } else {
                    MBridgeVideoView.this.y();
                }
            } else {
                CampaignEx campaignEx2 = MBridgeVideoView.this.f6106b;
                if (campaignEx2 == null || campaignEx2.getRewardTemplateMode() == null || MBridgeVideoView.this.f6106b.getRewardTemplateMode().f() != 5002010 || !MBridgeVideoView.this.s0) {
                    MBridgeVideoView.this.y();
                    return;
                }
                MBridgeVideoView mBridgeVideoView3 = MBridgeVideoView.this;
                if (mBridgeVideoView3.notifyListener != null) {
                    boolean unused3 = mBridgeVideoView3.L0 = true;
                    MBridgeVideoView mBridgeVideoView4 = MBridgeVideoView.this;
                    mBridgeVideoView4.notifyListener.a(2, mBridgeVideoView4.c(mBridgeVideoView4.s0));
                }
            }
        }
    }

    public class s implements com.mbridge.msdk.widget.dialog.b {
        public s() {
        }

        public void a() {
            boolean unused = MBridgeVideoView.this.I = false;
            boolean unused2 = MBridgeVideoView.this.q0 = true;
            MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
            mBridgeVideoView.setShowingAlertViewCover(mBridgeVideoView.I);
            MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
            com.mbridge.msdk.foundation.same.report.j.a(mBridgeVideoView2.a, mBridgeVideoView2.f6106b, mBridgeVideoView2.k0, MBridgeVideoView.this.Q, 1, 1, 1);
            if (MBridgeVideoView.this.g0 && MBridgeVideoView.this.l0 == com.mbridge.msdk.foundation.same.a.H) {
                MBridgeVideoView mBridgeVideoView3 = MBridgeVideoView.this;
                if (mBridgeVideoView3.notifyListener != null) {
                    boolean unused3 = mBridgeVideoView3.L0 = true;
                    MBridgeVideoView mBridgeVideoView4 = MBridgeVideoView.this;
                    mBridgeVideoView4.notifyListener.a(2, mBridgeVideoView4.c(mBridgeVideoView4.s0));
                }
            } else if (!MBridgeVideoView.this.g0 || MBridgeVideoView.this.l0 != com.mbridge.msdk.foundation.same.a.I) {
                MBridgeVideoView mBridgeVideoView5 = MBridgeVideoView.this;
                if (mBridgeVideoView5.notifyListener != null) {
                    boolean unused4 = mBridgeVideoView5.L0 = true;
                    MBridgeVideoView.this.notifyListener.a(2, "");
                }
            } else {
                MBridgeVideoView.this.p();
            }
        }

        public void b() {
            boolean unused = MBridgeVideoView.this.I = false;
            MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
            mBridgeVideoView.setShowingAlertViewCover(mBridgeVideoView.I);
            if (MBridgeVideoView.this.g0 && (MBridgeVideoView.this.l0 == com.mbridge.msdk.foundation.same.a.I || MBridgeVideoView.this.l0 == com.mbridge.msdk.foundation.same.a.H)) {
                boolean unused2 = MBridgeVideoView.this.p0 = true;
                com.mbridge.msdk.video.module.listener.a aVar = MBridgeVideoView.this.notifyListener;
                if (aVar != null) {
                    aVar.a(Sdk$SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, "");
                }
                boolean unused3 = MBridgeVideoView.this.u0 = true;
                MBridgeVideoView.this.gonePlayingCloseView();
            }
            MBridgeVideoView.this.p();
            MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
            com.mbridge.msdk.foundation.same.report.j.a(mBridgeVideoView2.a, mBridgeVideoView2.f6106b, mBridgeVideoView2.k0, MBridgeVideoView.this.Q, 1, 0, 1);
        }

        public void c() {
        }
    }

    public class t implements com.mbridge.msdk.foundation.feedback.a {
        public t() {
        }

        public void a() {
            MBridgeVideoView.this.o();
        }

        public void close() {
            MBridgeVideoView.this.p();
        }

        public void a(String str) {
            MBridgeVideoView.this.p();
        }
    }

    public interface u {
        void a();
    }

    public static class v {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public int f6130b;
        public boolean c;

        public String toString() {
            StringBuilder sb = new StringBuilder("ProgressData{curPlayPosition=");
            sb.append(this.a);
            sb.append(", allDuration=");
            return C2371HISPj7KHQ7.OooO0Oo(sb, this.f6130b, '}');
        }
    }

    public static final class w extends DefaultVideoPlayerStatusListener {
        private MBridgeVideoView a;

        /* renamed from: b  reason: collision with root package name */
        private int f6131b;
        private int c;
        private int d;
        private boolean e;
        /* access modifiers changed from: private */
        public MediaEvents f;
        private v g = new v();
        private boolean h = false;
        private boolean i = false;
        private boolean j = false;
        private boolean k;
        private String l;
        private CampaignEx m;
        private int n;
        private int o;
        private boolean p = false;

        public w(MBridgeVideoView mBridgeVideoView) {
            this.a = mBridgeVideoView;
            if (mBridgeVideoView != null) {
                this.l = mBridgeVideoView.getUnitId();
                this.m = mBridgeVideoView.getCampaign();
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:24:0x0090 A[Catch:{ Exception -> 0x005e }] */
        /* JADX WARNING: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private void c() {
            /*
                r4 = this;
                java.lang.String r0 = "DefaultVideoPlayerStatusListener"
                com.mbridge.msdk.foundation.tools.q0 r1 = com.mbridge.msdk.foundation.tools.q0.a()
                java.lang.String r2 = "h_c_r_w_p_c"
                r3 = 0
                boolean r1 = r1.a((java.lang.String) r2, (boolean) r3)
                if (r1 != 0) goto L_0x0010
                return
            L_0x0010:
                int r1 = r4.n
                r2 = 100
                if (r1 == r2) goto L_0x00ab
                int r2 = r4.o
                if (r2 != 0) goto L_0x00ab
                boolean r2 = r4.p
                if (r2 != 0) goto L_0x00ab
                if (r1 == 0) goto L_0x00ab
                com.mbridge.msdk.foundation.entity.CampaignEx r1 = r4.m
                if (r1 != 0) goto L_0x0026
                goto L_0x00ab
            L_0x0026:
                int r1 = r1.getAdType()     // Catch:{ Exception -> 0x005e }
                r2 = 94
                if (r1 == r2) goto L_0x0060
                com.mbridge.msdk.foundation.entity.CampaignEx r1 = r4.m     // Catch:{ Exception -> 0x005e }
                int r1 = r1.getAdType()     // Catch:{ Exception -> 0x005e }
                r2 = 287(0x11f, float:4.02E-43)
                if (r1 != r2) goto L_0x0039
                goto L_0x0060
            L_0x0039:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x005e }
                r1.<init>()     // Catch:{ Exception -> 0x005e }
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r4.m     // Catch:{ Exception -> 0x005e }
                java.lang.String r2 = r2.getId()     // Catch:{ Exception -> 0x005e }
                r1.append(r2)     // Catch:{ Exception -> 0x005e }
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r4.m     // Catch:{ Exception -> 0x005e }
                java.lang.String r2 = r2.getVideoUrlEncode()     // Catch:{ Exception -> 0x005e }
                r1.append(r2)     // Catch:{ Exception -> 0x005e }
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r4.m     // Catch:{ Exception -> 0x005e }
                java.lang.String r2 = r2.getBidToken()     // Catch:{ Exception -> 0x005e }
                r1.append(r2)     // Catch:{ Exception -> 0x005e }
                java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x005e }
                goto L_0x0084
            L_0x005e:
                r1 = move-exception
                goto L_0x00a0
            L_0x0060:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x005e }
                r1.<init>()     // Catch:{ Exception -> 0x005e }
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r4.m     // Catch:{ Exception -> 0x005e }
                java.lang.String r2 = r2.getRequestId()     // Catch:{ Exception -> 0x005e }
                r1.append(r2)     // Catch:{ Exception -> 0x005e }
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r4.m     // Catch:{ Exception -> 0x005e }
                java.lang.String r2 = r2.getId()     // Catch:{ Exception -> 0x005e }
                r1.append(r2)     // Catch:{ Exception -> 0x005e }
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r4.m     // Catch:{ Exception -> 0x005e }
                java.lang.String r2 = r2.getVideoUrlEncode()     // Catch:{ Exception -> 0x005e }
                r1.append(r2)     // Catch:{ Exception -> 0x005e }
                java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x005e }
            L_0x0084:
                com.mbridge.msdk.videocommon.download.b r2 = com.mbridge.msdk.videocommon.download.b.getInstance()     // Catch:{ Exception -> 0x005e }
                java.lang.String r3 = r4.l     // Catch:{ Exception -> 0x005e }
                com.mbridge.msdk.videocommon.download.a r1 = r2.a((java.lang.String) r3, (java.lang.String) r1)     // Catch:{ Exception -> 0x005e }
                if (r1 == 0) goto L_0x00ab
                r1.v()     // Catch:{ Exception -> 0x005e }
                r1 = 1
                r4.p = r1     // Catch:{ Exception -> 0x005e }
                boolean r1 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch:{ Exception -> 0x005e }
                if (r1 == 0) goto L_0x00ab
                java.lang.String r1 = "CDRate is : 0  and start download when player create!"
                com.mbridge.msdk.foundation.tools.o0.b(r0, r1)     // Catch:{ Exception -> 0x005e }
                goto L_0x00ab
            L_0x00a0:
                boolean r2 = com.mbridge.msdk.MBridgeConstans.DEBUG
                if (r2 == 0) goto L_0x00ab
                java.lang.String r1 = r1.getMessage()
                com.mbridge.msdk.foundation.tools.o0.b(r0, r1)
            L_0x00ab:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.module.MBridgeVideoView.w.c():void");
        }

        private void e() {
            MBridgeVideoView mBridgeVideoView = this.a;
            if (mBridgeVideoView != null) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) mBridgeVideoView.m.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = -2;
                    layoutParams.height = C5436HISPj7KHQ7.HISPj7KHQ7(25.0f);
                    this.a.m.setLayoutParams(layoutParams);
                }
                int HISPj7KHQ7 = C5436HISPj7KHQ7.HISPj7KHQ7(5.0f);
                this.a.m.setPadding(HISPj7KHQ7, 0, HISPj7KHQ7, 0);
            }
        }

        public int b() {
            return this.d;
        }

        public void d() {
            this.a = null;
            boolean unused = MBridgeVideoView.W0 = false;
        }

        public void onBufferingEnd() {
            try {
                super.onBufferingEnd();
                MediaEvents mediaEvents = this.f;
                if (mediaEvents != null) {
                    mediaEvents.bufferFinish();
                    o0.a("omsdk", "play:  videoEvents.bufferFinish()");
                }
                this.a.notifyListener.a(14, "");
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        public void onBufferingStart(String str) {
            try {
                super.onBufferingStart(str);
                if (this.f != null) {
                    o0.a("omsdk", "play:  videoEvents.bufferStart()");
                    this.f.bufferStart();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        public void onBufferingTimeOut(String str) {
            try {
                this.a.notifyListener.a(13, "");
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        public void onPlayCompleted() {
            MBridgeVideoView mBridgeVideoView;
            super.onPlayCompleted();
            boolean unused = this.a.s0 = true;
            CampaignEx campaignEx = this.m;
            if (campaignEx != null) {
                if (!this.k || campaignEx.getRewardTemplateMode() == null || this.m.getRewardTemplateMode().f() != 5002010) {
                    this.a.m.setText(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_complete", "string"));
                } else {
                    this.a.m.setText("0");
                }
                this.m.setVideoPlayProgress(100);
                if (this.m.getAdSpaceT() == 2) {
                    this.a.n.setVisibility(4);
                    if (this.a.r != null) {
                        this.a.r.setClickable(false);
                    }
                    SoundImageView soundImageView = this.a.mSoundImageView;
                    if (soundImageView != null) {
                        soundImageView.setClickable(false);
                    }
                }
            } else {
                this.a.m.setText("0");
            }
            MediaEvents mediaEvents = this.f;
            if (mediaEvents != null) {
                mediaEvents.complete();
                o0.a("omsdk", "play:  videoEvents.complete()");
            }
            this.a.mPlayerView.setClickable(false);
            String d2 = this.a.c(true);
            CampaignEx campaignEx2 = this.m;
            if (!(campaignEx2 == null || campaignEx2.getRewardTemplateMode() == null || this.m.getRewardTemplateMode().f() != 5002010)) {
                this.a.x();
            }
            CampaignEx campaignEx3 = this.m;
            if (!(campaignEx3 == null || campaignEx3.getDynamicTempCode() != 5 || (mBridgeVideoView = this.a) == null || mBridgeVideoView.x == null)) {
                MBridgeVideoView mBridgeVideoView2 = this.a;
                if (mBridgeVideoView2.mCampaignSize > mBridgeVideoView2.mCurrPlayNum) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(d9.h.L, Integer.valueOf(this.a.mCurrPlayNum));
                    int i2 = this.a.mMuteSwitch;
                    if (i2 != 0) {
                        hashMap.put(CampaignEx.JSON_NATIVE_VIDEO_MUTE, Integer.valueOf(i2));
                    }
                    this.a.x.a(hashMap);
                    return;
                }
            }
            MBridgeVideoView mBridgeVideoView3 = this.a;
            if (mBridgeVideoView3 != null) {
                mBridgeVideoView3.notifyListener.a(Sdk$SDKError.Reason.TPAT_ERROR_VALUE, "");
                this.a.notifyListener.a(11, d2);
            }
            int i3 = this.c;
            this.f6131b = i3;
            this.a.mCurrentPlayProgressTime = i3;
            boolean unused2 = MBridgeVideoView.W0 = true;
        }

        public void onPlayError(String str) {
            C5436HISPj7KHQ7.OooOOo("errorStr", str, "DefaultVideoPlayerStatusListener");
            super.onPlayError(str);
            MBridgeVideoView mBridgeVideoView = this.a;
            if (mBridgeVideoView != null) {
                mBridgeVideoView.notifyListener.a(12, str);
            }
        }

        public void onPlayProgress(int i2, int i3) {
            CampaignEx campaignEx;
            int i4;
            super.onPlayProgress(i2, i3);
            if (MBridgeVideoView.X0 == 0) {
                long unused = MBridgeVideoView.X0 = System.currentTimeMillis();
            }
            if (!this.a.M0 && this.a.y != null) {
                boolean unused2 = this.a.M0 = true;
                this.a.y.a();
            }
            if (this.a.e) {
                CampaignEx campaignEx2 = this.m;
                if (campaignEx2 != null) {
                    i4 = campaignEx2.getVideoCompleteTime();
                    if (i4 <= 0) {
                        i4 = i3;
                    }
                    com.mbridge.msdk.foundation.feedback.b b2 = com.mbridge.msdk.foundation.feedback.b.b();
                    b2.b(this.m.getCampaignUnitId() + "_1", i2);
                } else {
                    i4 = 0;
                }
                CampaignEx campaignEx3 = this.m;
                if (campaignEx3 == null || !campaignEx3.isDynamicView() || this.m.getDynamicTempCode() != 5) {
                    a(i4, i3, i2);
                    this.g.a = i2;
                } else {
                    try {
                        b(i4, this.a.z, i2);
                    } catch (Exception e2) {
                        o0.b("DefaultVideoPlayerStatusListener", e2.getMessage());
                    }
                }
            }
            this.c = i3;
            v vVar = this.g;
            vVar.f6130b = i3;
            vVar.c = this.a.u0;
            this.f6131b = i2;
            if (this.a.s != null) {
                ImageView O = this.a.s;
                O.setTag("" + this.f6131b);
            }
            MBridgeVideoView mBridgeVideoView = this.a;
            mBridgeVideoView.mCurrentPlayProgressTime = i2;
            mBridgeVideoView.notifyListener.a(15, this.g);
            MediaEvents mediaEvents = this.f;
            if (mediaEvents != null) {
                int i5 = (i2 * 100) / i3;
                int i6 = ((i2 + 1) * 100) / i3;
                if (i5 <= 25 && 25 < i6 && !this.h) {
                    this.h = true;
                    mediaEvents.firstQuartile();
                    o0.a("omsdk", "play:  videoEvents.firstQuartile()");
                } else if (i5 <= 50 && 50 < i6 && !this.i) {
                    this.i = true;
                    mediaEvents.midpoint();
                    o0.a("omsdk", "play:  videoEvents.midpoint()");
                } else if (i5 <= 75 && 75 < i6 && !this.j) {
                    this.j = true;
                    mediaEvents.thirdQuartile();
                    o0.a("omsdk", "play:  videoEvents.thirdQuartile()");
                }
            }
            if (this.a.g0 && !this.a.o0 && this.a.l0 == com.mbridge.msdk.foundation.same.a.I) {
                this.a.y();
            }
            try {
                MBridgeVideoView mBridgeVideoView2 = this.a;
                if (!(mBridgeVideoView2 == null || mBridgeVideoView2.t == null)) {
                    int i7 = (i2 * 100) / i3;
                    this.a.t.setProgress(i7, this.a.mCurrPlayNum - 1);
                    this.m.setVideoPlayProgress(i7);
                }
                MBridgeVideoView mBridgeVideoView3 = this.a;
                if (mBridgeVideoView3 != null) {
                    int Y = mBridgeVideoView3.F != -5 ? this.a.F : this.a.E;
                    if (Y != -1 && i2 == Y && (campaignEx = this.a.f6106b) != null && campaignEx.isDynamicView()) {
                        this.a.setCTALayoutVisibleOrGone();
                    }
                }
            } catch (Throwable th) {
                o0.b("DefaultVideoPlayerStatusListener", th.getMessage());
            }
            a(i2, i3);
        }

        public void onPlaySetDataSourceError(String str) {
            super.onPlaySetDataSourceError(str);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:59:0x00da, code lost:
            r1 = r1.mPlayerView;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onPlayStarted(int r6) {
            /*
                r5 = this;
                java.lang.String r0 = "omsdk"
                super.onPlayStarted(r6)
                com.mbridge.msdk.video.module.MBridgeVideoView r1 = r5.a
                if (r1 == 0) goto L_0x000c
                r1.g()
            L_0x000c:
                boolean r1 = r5.e
                if (r1 != 0) goto L_0x0025
                com.mbridge.msdk.video.module.MBridgeVideoView r1 = r5.a
                r2 = 1
                if (r1 == 0) goto L_0x0023
                boolean unused = r1.A = r2
                com.mbridge.msdk.video.module.MBridgeVideoView r1 = r5.a
                com.mbridge.msdk.video.module.listener.a r1 = r1.notifyListener
                com.mbridge.msdk.video.module.MBridgeVideoView$v r3 = r5.g
                r4 = 10
                r1.a(r4, r3)
            L_0x0023:
                r5.e = r2
            L_0x0025:
                r5.d = r6
                com.mbridge.msdk.foundation.entity.CampaignEx r1 = r5.m
                if (r1 == 0) goto L_0x0041
                int r1 = r1.getVideoCompleteTime()
                if (r1 > 0) goto L_0x0032
                r1 = r6
            L_0x0032:
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r5.m
                boolean r2 = r2.isDynamicView()
                if (r2 == 0) goto L_0x003e
                r5.b(r1)
                goto L_0x0041
            L_0x003e:
                r5.a((int) r1)
            L_0x0041:
                com.mbridge.msdk.video.module.MBridgeVideoView r1 = r5.a
                if (r1 == 0) goto L_0x0054
                android.widget.ProgressBar r1 = r1.q
                if (r1 == 0) goto L_0x0054
                com.mbridge.msdk.video.module.MBridgeVideoView r1 = r5.a
                android.widget.ProgressBar r1 = r1.q
                r1.setMax(r6)
            L_0x0054:
                com.mbridge.msdk.video.module.MBridgeVideoView r1 = r5.a
                r2 = 0
                if (r1 == 0) goto L_0x0073
                android.widget.RelativeLayout r1 = r1.o
                if (r1 == 0) goto L_0x0073
                com.mbridge.msdk.foundation.entity.CampaignEx r1 = r5.m
                if (r1 == 0) goto L_0x0073
                int r1 = r1.getAdSpaceT()
                r3 = 2
                if (r1 != r3) goto L_0x0073
                com.mbridge.msdk.video.module.MBridgeVideoView r1 = r5.a
                android.widget.RelativeLayout r1 = r1.o
                r1.setVisibility(r2)
            L_0x0073:
                com.mbridge.msdk.video.module.MBridgeVideoView r1 = r5.a
                if (r1 == 0) goto L_0x008e
                android.widget.TextView r1 = r1.m
                if (r1 == 0) goto L_0x008e
                com.mbridge.msdk.video.module.MBridgeVideoView r1 = r5.a
                android.widget.TextView r1 = r1.m
                int r1 = r1.getVisibility()
                if (r1 != 0) goto L_0x008e
                com.mbridge.msdk.video.module.MBridgeVideoView r1 = r5.a
                r1.f()
            L_0x008e:
                boolean unused = com.mbridge.msdk.video.module.MBridgeVideoView.W0 = r2
                com.mbridge.msdk.video.module.MBridgeVideoView r1 = r5.a
                if (r1 == 0) goto L_0x00c1
                com.mbridge.msdk.foundation.entity.CampaignEx r1 = r5.m
                boolean r1 = r1.isDynamicView()
                if (r1 == 0) goto L_0x00c1
                com.mbridge.msdk.video.module.MBridgeVideoView r1 = r5.a
                int r1 = r1.F
                r2 = -5
                if (r1 == r2) goto L_0x00b4
                com.mbridge.msdk.video.module.MBridgeVideoView r1 = r5.a
                int r1 = r1.F
                if (r1 != 0) goto L_0x00c1
                com.mbridge.msdk.video.module.MBridgeVideoView r1 = r5.a
                r1.setCTALayoutVisibleOrGone()
                goto L_0x00c1
            L_0x00b4:
                com.mbridge.msdk.video.module.MBridgeVideoView r1 = r5.a
                int r1 = r1.E
                if (r1 != 0) goto L_0x00c1
                com.mbridge.msdk.video.module.MBridgeVideoView r1 = r5.a
                r1.setCTALayoutVisibleOrGone()
            L_0x00c1:
                com.mbridge.msdk.video.module.MBridgeVideoView r1 = r5.a
                if (r1 == 0) goto L_0x00d2
                r1.showMoreOfferInPlayTemplate()
                com.mbridge.msdk.video.module.MBridgeVideoView r1 = r5.a
                r1.showBaitClickView()
                com.mbridge.msdk.video.module.MBridgeVideoView r1 = r5.a
                r1.q()
            L_0x00d2:
                com.iab.omid.library.mmadbridge.adsession.media.MediaEvents r1 = r5.f
                if (r1 == 0) goto L_0x00f9
                com.mbridge.msdk.video.module.MBridgeVideoView r1 = r5.a     // Catch:{ Exception -> 0x00e3 }
                if (r1 == 0) goto L_0x00e5
                com.mbridge.msdk.playercommon.PlayerView r1 = r1.mPlayerView     // Catch:{ Exception -> 0x00e3 }
                if (r1 == 0) goto L_0x00e5
                float r1 = r1.getVolume()     // Catch:{ Exception -> 0x00e3 }
                goto L_0x00e6
            L_0x00e3:
                r6 = move-exception
                goto L_0x00f2
            L_0x00e5:
                r1 = 0
            L_0x00e6:
                com.iab.omid.library.mmadbridge.adsession.media.MediaEvents r2 = r5.f     // Catch:{ Exception -> 0x00e3 }
                float r6 = (float) r6     // Catch:{ Exception -> 0x00e3 }
                r2.start(r6, r1)     // Catch:{ Exception -> 0x00e3 }
                java.lang.String r6 = "play video view:  videoEvents.start"
                com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r0, (java.lang.String) r6)     // Catch:{ Exception -> 0x00e3 }
                goto L_0x00f9
            L_0x00f2:
                java.lang.String r6 = r6.getMessage()
                com.mbridge.msdk.foundation.tools.o0.b(r0, r6)
            L_0x00f9:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.module.MBridgeVideoView.w.onPlayStarted(int):void");
        }

        public void a(CampaignEx campaignEx) {
            this.m = campaignEx;
        }

        public void b(int i2, int i3) {
            this.n = i2;
            this.o = i3;
            c();
        }

        public void a(boolean z) {
            this.k = z;
        }

        public void a(String str) {
            this.l = str;
        }

        private void b(int i2) {
            MBridgeVideoView mBridgeVideoView = this.a;
            if (mBridgeVideoView != null && mBridgeVideoView.m != null) {
                String str = "mbridge_reward_video_time_count_num_bg";
                if (this.m.getDynamicTempCode() == 5) {
                    MBridgeVideoView mBridgeVideoView2 = this.a;
                    if (mBridgeVideoView2.mCurrPlayNum > 1 && i2 <= 0) {
                        mBridgeVideoView2.m.setBackgroundResource(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), str, "drawable"));
                        e();
                        return;
                    }
                }
                if (i2 <= 0) {
                    str = "mbridge_reward_shape_progress";
                } else if (!this.k || this.m.getDynamicTempCode() == 5) {
                    e();
                }
                CampaignEx campaignEx = this.m;
                if (campaignEx != null && campaignEx.getUseSkipTime() == 1 && this.k) {
                    e();
                }
                this.a.m.setBackgroundResource(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), str, "drawable"));
            }
        }

        public int a() {
            return this.f6131b;
        }

        private void a(int i2) {
            if (i2 > 0) {
                this.a.m.setBackgroundResource(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_time_count_num_bg", "drawable"));
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, C5436HISPj7KHQ7.HISPj7KHQ7(30.0f));
                int HISPj7KHQ7 = C5436HISPj7KHQ7.HISPj7KHQ7(5.0f);
                layoutParams.addRule(1, g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_native_endcard_feed_btn", "id"));
                layoutParams.setMargins(HISPj7KHQ7, 0, 0, 0);
                this.a.m.setPadding(HISPj7KHQ7, 0, HISPj7KHQ7, 0);
                this.a.m.setLayoutParams(layoutParams);
                return;
            }
            this.a.m.setBackgroundResource(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_shape_progress", "drawable"));
        }

        /* JADX WARNING: type inference failed for: r6v24, types: [java.lang.CharSequence] */
        /* JADX WARNING: type inference failed for: r6v30, types: [java.lang.CharSequence] */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private void b(int r6, int r7, int r8) {
            /*
                r5 = this;
                com.mbridge.msdk.video.module.MBridgeVideoView r0 = r5.a
                if (r0 != 0) goto L_0x0005
                return
            L_0x0005:
                android.content.Context r0 = r0.getContext()
                android.content.res.Resources r0 = r0.getResources()
                com.mbridge.msdk.foundation.controller.c r1 = com.mbridge.msdk.foundation.controller.c.m()
                android.content.Context r1 = r1.d()
                java.lang.String r2 = "mbridge_reward_video_view_reward_time_complete"
                java.lang.String r3 = "string"
                int r1 = com.mbridge.msdk.foundation.tools.g0.a(r1, r2, r3)
                java.lang.CharSequence r0 = r0.getText(r1)
                java.lang.String r0 = (java.lang.String) r0
                com.mbridge.msdk.video.module.MBridgeVideoView r1 = r5.a
                android.content.Context r1 = r1.getContext()
                android.content.res.Resources r1 = r1.getResources()
                com.mbridge.msdk.foundation.controller.c r2 = com.mbridge.msdk.foundation.controller.c.m()
                android.content.Context r2 = r2.d()
                java.lang.String r4 = "mbridge_reward_video_view_reward_time_left"
                int r2 = com.mbridge.msdk.foundation.tools.g0.a(r2, r4, r3)
                java.lang.CharSequence r1 = r1.getText(r2)
                java.lang.String r1 = (java.lang.String) r1
                if (r6 < 0) goto L_0x00c8
                com.mbridge.msdk.foundation.entity.CampaignEx r7 = r5.m
                int r7 = r7.getUseSkipTime()
                r2 = 1
                if (r7 != r2) goto L_0x00be
                com.mbridge.msdk.video.module.MBridgeVideoView r7 = r5.a
                int r7 = r7.L
                int r7 = java.lang.Math.min(r7, r6)
                java.lang.String r2 = "mbridge_reward_video_view_reward_time_left_skip_time"
                r4 = 4
                if (r7 >= r6) goto L_0x008e
                if (r7 <= 0) goto L_0x008e
                int r7 = r7 - r8
                if (r7 > 0) goto L_0x0070
                int r7 = r6 - r8
                boolean r6 = r5.k
                if (r6 == 0) goto L_0x00c0
                com.mbridge.msdk.video.module.MBridgeVideoView r6 = r5.a
                android.widget.TextView r6 = r6.m
                r6.setVisibility(r4)
                goto L_0x00c0
            L_0x0070:
                com.mbridge.msdk.video.module.MBridgeVideoView r6 = r5.a
                android.content.Context r6 = r6.getContext()
                android.content.res.Resources r6 = r6.getResources()
                com.mbridge.msdk.foundation.controller.c r1 = com.mbridge.msdk.foundation.controller.c.m()
                android.content.Context r1 = r1.d()
                int r1 = com.mbridge.msdk.foundation.tools.g0.a(r1, r2, r3)
                java.lang.CharSequence r6 = r6.getText(r1)
                r1 = r6
                java.lang.String r1 = (java.lang.String) r1
                goto L_0x00c0
            L_0x008e:
                int r7 = r6 - r8
                boolean r6 = r5.k
                if (r6 == 0) goto L_0x00c0
                if (r7 > 0) goto L_0x00a0
                com.mbridge.msdk.video.module.MBridgeVideoView r6 = r5.a
                android.widget.TextView r6 = r6.m
                r6.setVisibility(r4)
                goto L_0x00c0
            L_0x00a0:
                com.mbridge.msdk.video.module.MBridgeVideoView r6 = r5.a
                android.content.Context r6 = r6.getContext()
                android.content.res.Resources r6 = r6.getResources()
                com.mbridge.msdk.foundation.controller.c r1 = com.mbridge.msdk.foundation.controller.c.m()
                android.content.Context r1 = r1.d()
                int r1 = com.mbridge.msdk.foundation.tools.g0.a(r1, r2, r3)
                java.lang.CharSequence r6 = r6.getText(r1)
                r1 = r6
                java.lang.String r1 = (java.lang.String) r1
                goto L_0x00c0
            L_0x00be:
                int r7 = r6 - r8
            L_0x00c0:
                if (r7 > 0) goto L_0x00c3
                goto L_0x00dd
            L_0x00c3:
                java.lang.String r0 = oOOO0O0O.o000ooo0.OooOOO0.DxDJysLV5r(r7, r1)
                goto L_0x00dd
            L_0x00c8:
                int r7 = r7 - r8
                if (r7 > 0) goto L_0x00d0
                if (r6 > 0) goto L_0x00dd
                java.lang.String r0 = "0"
                goto L_0x00dd
            L_0x00d0:
                if (r6 > 0) goto L_0x00d9
                java.lang.String r6 = ""
                java.lang.String r0 = oOOO0O0O.o000ooo0.OooOOO0.DxDJysLV5r(r7, r6)
                goto L_0x00dd
            L_0x00d9:
                java.lang.String r0 = oOOO0O0O.o000ooo0.OooOOO0.DxDJysLV5r(r7, r1)
            L_0x00dd:
                com.mbridge.msdk.video.module.MBridgeVideoView$v r6 = r5.g
                r6.a = r8
                com.mbridge.msdk.video.module.MBridgeVideoView r6 = r5.a
                android.widget.TextView r6 = r6.m
                r6.setText(r0)
                com.mbridge.msdk.video.module.MBridgeVideoView r6 = r5.a
                android.widget.ProgressBar r6 = r6.q
                if (r6 == 0) goto L_0x0107
                com.mbridge.msdk.video.module.MBridgeVideoView r6 = r5.a
                android.widget.ProgressBar r6 = r6.q
                int r6 = r6.getVisibility()
                if (r6 != 0) goto L_0x0107
                com.mbridge.msdk.video.module.MBridgeVideoView r6 = r5.a
                android.widget.ProgressBar r6 = r6.q
                r6.setProgress(r8)
            L_0x0107:
                com.mbridge.msdk.video.module.MBridgeVideoView r6 = r5.a
                int r6 = r6.C0
                if (r7 >= r6) goto L_0x0128
                com.mbridge.msdk.video.module.MBridgeVideoView r6 = r5.a
                com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView r6 = r6.E0
                if (r6 == 0) goto L_0x0128
                com.mbridge.msdk.video.module.MBridgeVideoView r6 = r5.a
                boolean r6 = r6.J
                if (r6 == 0) goto L_0x0128
                com.mbridge.msdk.video.module.MBridgeVideoView r6 = r5.a
                com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView r6 = r6.E0
                r6.onTimeLessThanReduce(r7)
            L_0x0128:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.module.MBridgeVideoView.w.b(int, int, int):void");
        }

        private void a(int i2, int i3) {
            int i4;
            String str;
            int i5 = this.n;
            if (i5 != 100 && !this.p && i5 != 0) {
                if (this.o > i5) {
                    this.o = i5 / 2;
                }
                int i6 = this.o;
                if (i6 >= 0 && i2 >= (i4 = (i3 * i6) / 100)) {
                    if (this.m.getAdType() == 94 || this.m.getAdType() == 287) {
                        str = this.m.getRequestId() + this.m.getId() + this.m.getVideoUrlEncode();
                    } else {
                        str = this.m.getId() + this.m.getVideoUrlEncode() + this.m.getBidToken();
                    }
                    com.mbridge.msdk.videocommon.download.a a2 = com.mbridge.msdk.videocommon.download.b.getInstance().a(this.l, str);
                    if (a2 != null) {
                        a2.v();
                        this.p = true;
                        o0.b("DefaultVideoPlayerStatusListener", "CDRate is : " + i4 + " and start download !");
                    }
                }
            }
        }

        private void a(int i2, int i3, int i4) {
            String str;
            MBridgeVideoView mBridgeVideoView = this.a;
            if (mBridgeVideoView != null) {
                if (this.k) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(i3 - i4);
                    str = sb.toString();
                } else {
                    if (i2 > i3) {
                        i2 = i3;
                    }
                    int i5 = i2 <= 0 ? i3 - i4 : i2 - i4;
                    if (i5 <= 0) {
                        i5 = 0;
                        str = i2 <= 0 ? "0" : (String) mBridgeVideoView.getContext().getResources().getText(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_complete", "string"));
                    } else if (i2 <= 0) {
                        str = OooOOO0.DxDJysLV5r(i5, "");
                    } else {
                        str = i5 + ((String) this.a.getContext().getResources().getText(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_left", "string")));
                    }
                    if (i5 < this.a.C0 && this.a.E0 != null && this.a.J) {
                        this.a.E0.onTimeLessThanReduce(i5);
                    }
                }
                CampaignEx campaignEx = this.m;
                if (campaignEx != null && campaignEx.getUseSkipTime() == 1) {
                    int min = Math.min(this.a.L, i3);
                    if (min >= i2 || min < 0) {
                        int i6 = i2 - i4;
                        if (this.k) {
                            if (i6 > 0) {
                                str = i6 + ((String) this.a.getContext().getResources().getText(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_left_skip_time", "string")));
                            } else if (i6 == 0) {
                                this.a.m.setVisibility(4);
                            }
                        }
                    } else {
                        int i7 = min - i4;
                        if (i7 > 0) {
                            str = i7 + ((String) this.a.getContext().getResources().getText(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_left_skip_time", "string")));
                        } else if (this.k && i7 == 0) {
                            this.a.m.setVisibility(4);
                        }
                    }
                }
                this.a.m.setText(str);
                if (this.a.q != null && this.a.q.getVisibility() == 0) {
                    this.a.q.setProgress(i4);
                }
            }
        }
    }

    public MBridgeVideoView(Context context) {
        super(context);
    }

    public static /* synthetic */ int W(MBridgeVideoView mBridgeVideoView) {
        int i2 = mBridgeVideoView.A0;
        mBridgeVideoView.A0 = i2 - 1;
        return i2;
    }

    private int getCDRate() {
        return com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.Q, false).g();
    }

    private int getVideoAllDuration() {
        int i2 = 0;
        try {
            w wVar = this.N0;
            if (wVar != null) {
                i2 = wVar.b();
            }
            return i2 == 0 ? this.f6106b.getVideoLength() : i2;
        } catch (Throwable th) {
            o0.b(MBridgeBaseView.TAG, th.getMessage());
            return 0;
        }
    }

    /* access modifiers changed from: private */
    public int getVideoCompleteTime() {
        int i2 = 0;
        try {
            int videoAllDuration = getVideoAllDuration();
            CampaignEx campaignEx = this.f6106b;
            if (campaignEx == null) {
                return videoAllDuration;
            }
            i2 = campaignEx.getVideoCompleteTime();
            if (this.f6106b.getDynamicTempCode() != 5 && i2 > videoAllDuration) {
                i2 = videoAllDuration;
            }
            if (i2 <= 0) {
                return videoAllDuration;
            }
            return i2;
        } catch (Throwable th) {
            o0.b(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    private void setBlurBackgroundImage(String str) {
        com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(str, new c());
    }

    private void setPlayerViewRadius(int i2) {
        if (i2 > 0) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius((float) t0.a(getContext(), (float) i2));
            gradientDrawable.setColor(-1);
            gradientDrawable.setStroke(1, 0);
            setBackground(gradientDrawable);
            this.mPlayerView.setBackground(gradientDrawable);
            setClipToOutline(true);
            this.mPlayerView.setClipToOutline(true);
        }
    }

    private void t() {
    }

    public void addCTAView() {
        if (this.B != null) {
            if (this.C == null) {
                MBridgeClickCTAView mBridgeClickCTAView = new MBridgeClickCTAView(getContext());
                this.C = mBridgeClickCTAView;
                mBridgeClickCTAView.setCampaign(this.f6106b);
                this.C.setUnitId(this.Q);
                com.mbridge.msdk.video.module.listener.a aVar = this.u;
                if (aVar != null) {
                    this.C.setNotifyListener(new com.mbridge.msdk.video.module.listener.impl.i(aVar));
                }
                this.C.preLoadData(this.D);
            }
            this.B.addView(this.C);
        }
    }

    public void alertWebViewShowed() {
        this.I = true;
        setShowingAlertViewCover(true);
    }

    public void closeVideoOperate(int i2, int i3) {
        if (i2 == 1) {
            this.v0 = true;
            if (getVisibility() == 0) {
                y();
            }
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("type", 1);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000152", eVar);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000148", this.f6106b, eVar);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000134", this.f6106b);
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    th.printStackTrace();
                }
            }
        }
        if (i3 == 1) {
            gonePlayingCloseView();
        } else if (i3 != 2) {
        } else {
            if (!this.u0 || getVisibility() != 0) {
                x();
            }
        }
    }

    public void defaultShow() {
        super.defaultShow();
        this.T = true;
        showVideoLocation(0, 0, t0.g(this.a), t0.f(this.a), 0, 0, 0, 0, 0);
        videoOperate(1);
        if (this.L == 0) {
            closeVideoOperate(-1, 2);
        }
    }

    public void dismissAllAlert() {
        MBAlertDialog mBAlertDialog = this.O;
        if (mBAlertDialog != null) {
            mBAlertDialog.dismiss();
        }
        com.mbridge.msdk.video.module.listener.a aVar = this.notifyListener;
        if (aVar != null) {
            aVar.a(Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, "");
        }
    }

    public int getBorderViewHeight() {
        return V0;
    }

    public int getBorderViewLeft() {
        return T0;
    }

    public int getBorderViewRadius() {
        return R0;
    }

    public int getBorderViewTop() {
        return S0;
    }

    public int getBorderViewWidth() {
        return U0;
    }

    public int getBufferTimeout() {
        return this.M;
    }

    public int getCloseAlert() {
        return this.N;
    }

    public String getCurrentProgress() {
        try {
            int a2 = this.N0.a();
            CampaignEx campaignEx = this.f6106b;
            int videoLength = campaignEx != null ? campaignEx.getVideoLength() : 0;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(NotificationCompat.CATEGORY_PROGRESS, a(a2, videoLength));
            jSONObject.put("time", a2);
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, videoLength + "");
            return jSONObject.toString();
        } catch (Throwable th) {
            o0.b(MBridgeBaseView.TAG, th.getMessage(), th);
            return JsonUtils.EMPTY_JSON;
        }
    }

    public int getMute() {
        return this.h0;
    }

    public String getPlayURL() {
        return this.K;
    }

    public String getUnitId() {
        return this.Q;
    }

    public int getVideoSkipTime() {
        return this.L;
    }

    public void gonePlayingCloseView() {
        if (this.e && this.n.getVisibility() != 8) {
            this.n.setVisibility(8);
            this.a0 = false;
        }
        i();
    }

    public void hideAlertView(int i2) {
        if (this.I) {
            this.I = false;
            this.o0 = true;
            setShowingAlertViewCover(false);
            com.mbridge.msdk.foundation.same.report.j.a(this.a, this.f6106b, com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.Q, false).c(), this.Q, 1, i2, 1);
            if (i2 == 0) {
                p();
                if (this.g0) {
                    int i3 = this.l0;
                    if (i3 == com.mbridge.msdk.foundation.same.a.I || i3 == com.mbridge.msdk.foundation.same.a.H) {
                        this.p0 = true;
                        com.mbridge.msdk.video.module.listener.a aVar = this.notifyListener;
                        if (aVar != null) {
                            aVar.a(Sdk$SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, "");
                        }
                        CampaignEx campaignEx = this.f6106b;
                        if (campaignEx == null || campaignEx.getRewardTemplateMode() == null || this.f6106b.getRewardTemplateMode().f() != 5002010) {
                            this.u0 = true;
                            gonePlayingCloseView();
                            return;
                        }
                        x();
                        return;
                    }
                    return;
                }
                return;
            }
            this.q0 = true;
            boolean z2 = this.g0;
            if (z2 && this.l0 == com.mbridge.msdk.foundation.same.a.I) {
                p();
            } else if (!z2 || this.l0 != com.mbridge.msdk.foundation.same.a.H) {
                com.mbridge.msdk.video.module.listener.a aVar2 = this.notifyListener;
                if (aVar2 != null) {
                    this.L0 = true;
                    aVar2.a(2, "");
                }
            } else {
                com.mbridge.msdk.video.module.listener.a aVar3 = this.notifyListener;
                if (aVar3 != null) {
                    this.L0 = true;
                    aVar3.a(2, c(this.s0));
                }
            }
        }
    }

    public void init(Context context) {
    }

    public boolean isH5Canvas() {
        return getLayoutParams().height < t0.f(this.a.getApplicationContext());
    }

    public boolean isInstDialogShowing() {
        return this.F0;
    }

    public boolean isMiniCardShowing() {
        return this.W;
    }

    public boolean isRewardPopViewShowing() {
        return this.J;
    }

    public boolean isShowingAlertView() {
        return this.I;
    }

    public boolean isShowingTransparent() {
        return this.e0;
    }

    public boolean isfront() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return false;
        }
        int indexOfChild = viewGroup.indexOfChild(this);
        int childCount = viewGroup.getChildCount();
        int i2 = indexOfChild + 1;
        boolean z2 = false;
        while (i2 <= childCount - 1) {
            if (viewGroup.getChildAt(i2).getVisibility() == 0 && this.W) {
                return false;
            }
            i2++;
            z2 = true;
        }
        return z2;
    }

    public void notifyCloseBtn(int i2) {
        if (i2 == 0) {
            this.b0 = true;
            this.d0 = false;
        } else if (i2 == 1) {
            this.c0 = true;
        }
    }

    public void notifyVideoClose() {
        this.L0 = true;
        this.notifyListener.a(2, "");
    }

    public void onActivityPause() {
        try {
            MBAcquireRewardPopView mBAcquireRewardPopView = this.E0;
            if (mBAcquireRewardPopView != null) {
                mBAcquireRewardPopView.onPause();
            }
        } catch (Throwable th) {
            o0.b(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    public void onActivityResume() {
        try {
            MBAcquireRewardPopView mBAcquireRewardPopView = this.E0;
            if (mBAcquireRewardPopView != null) {
                mBAcquireRewardPopView.onResume();
            }
        } catch (Throwable th) {
            o0.b(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    public void onActivityStop() {
        try {
            MBAcquireRewardPopView mBAcquireRewardPopView = this.E0;
            if (mBAcquireRewardPopView != null) {
                mBAcquireRewardPopView.onStop();
            }
        } catch (Throwable th) {
            o0.b(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    public void onBackPress() {
        boolean z2;
        if (!this.W && !this.I && !this.p0) {
            CampaignEx campaignEx = this.f6106b;
            if (campaignEx != null && campaignEx.getRewardTemplateMode() != null && this.f6106b.getRewardTemplateMode().f() == 5002010 && (z2 = this.s0)) {
                com.mbridge.msdk.video.module.listener.a aVar = this.notifyListener;
                if (aVar != null) {
                    this.L0 = true;
                    aVar.a(2, c(z2));
                }
            } else if (this.a0) {
                y();
            } else {
                boolean z3 = this.b0;
                if (z3 && this.c0) {
                    y();
                } else if (!z3 && this.d0) {
                    y();
                }
            }
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        CampaignEx campaignEx = this.f6106b;
        if ((campaignEx == null || !campaignEx.isDynamicView()) && this.e && this.T) {
            u();
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            if (this.P0 != null) {
                getHandler().removeCallbacks(this.P0);
            }
            if (this.z0 != 0) {
                removeCallbacks(this.Q0);
            }
        } catch (Throwable th) {
            o0.b(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    public void preLoadData(com.mbridge.msdk.video.signal.factory.b bVar) {
        this.D = bVar;
        if (!this.e) {
            com.mbridge.msdk.video.module.listener.a aVar = this.notifyListener;
            if (aVar != null) {
                aVar.a(12, "MBridgeVideoView initSuccess false");
            }
        } else if (!TextUtils.isEmpty(this.K) && this.f6106b != null) {
            AdSession adSession = this.i0;
            if (adSession != null) {
                adSession.registerAdView(this.mPlayerView);
                SoundImageView soundImageView = this.mSoundImageView;
                if (soundImageView != null) {
                    this.i0.addFriendlyObstruction(soundImageView, FriendlyObstructionPurpose.OTHER, (String) null);
                }
                this.i0.addFriendlyObstruction(this.m, FriendlyObstructionPurpose.OTHER, (String) null);
                this.i0.addFriendlyObstruction(this.n, FriendlyObstructionPurpose.VIDEO_CONTROLS, (String) null);
            }
            k();
            this.mPlayerView.initBufferIngParam(this.M);
            this.mPlayerView.initVFPData(this.K, this.f6106b.getVideoUrlEncode(), this.N0);
            soundOperate(this.h0, -1, (String) null);
        }
        W0 = false;
    }

    public void progressBarOperate(int i2) {
        ProgressBar progressBar;
        if (!this.e) {
            return;
        }
        if (i2 == 1) {
            ProgressBar progressBar2 = this.q;
            if (progressBar2 != null) {
                progressBar2.setVisibility(8);
            }
        } else if (i2 == 2 && (progressBar = this.q) != null) {
            progressBar.setVisibility(0);
        }
    }

    public void progressOperate(int i2, int i3) {
        if (this.e) {
            o0.c(MBridgeBaseView.TAG, "progressOperate progress:" + i2);
            CampaignEx campaignEx = this.f6106b;
            int videoLength = campaignEx != null ? campaignEx.getVideoLength() : 0;
            if (i2 > 0 && i2 <= videoLength && this.mPlayerView != null) {
                o0.c(MBridgeBaseView.TAG, "progressOperate progress:" + i2);
                this.mPlayerView.seekTo(i2 * 1000);
            }
            if (i3 == 1) {
                this.m.setVisibility(8);
            } else if (i3 == 2) {
                this.m.setVisibility(0);
            }
            if (this.m.getVisibility() == 0) {
                f();
            }
        }
    }

    public void releasePlayer() {
        try {
            PlayerView playerView = this.mPlayerView;
            if (playerView != null && !this.V) {
                playerView.release();
                if (!TextUtils.isEmpty(this.K)) {
                    com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                    long j2 = X0;
                    if (j2 != 0) {
                        j2 = System.currentTimeMillis() - X0;
                    }
                    eVar.a(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2));
                    com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000146", this.f6106b, eVar);
                }
            }
            w wVar = this.N0;
            if (wVar != null) {
                wVar.d();
            }
            if (this.u != null) {
                this.u = null;
            }
        } catch (Exception e2) {
            o0.b(MBridgeBaseView.TAG, e2.getMessage());
        }
    }

    public void setAdSession(AdSession adSession) {
        this.i0 = adSession;
    }

    public void setBufferTimeout(int i2) {
        this.M = i2;
    }

    public void setCTALayoutVisibleOrGone() {
        CampaignEx campaignEx = this.f6106b;
        if (campaignEx != null && this.B != null) {
            if (campaignEx.getRewardTemplateMode() == null || this.f6106b.getRewardTemplateMode().f() != 902) {
                int i2 = this.F;
                if (i2 != -5) {
                    if (i2 != -3) {
                        if (this.C == null) {
                            addCTAView();
                        }
                        if (this.F == -1) {
                            if (this.B.getVisibility() != 0) {
                                this.B.setVisibility(0);
                                postDelayed(this.P0, 3000);
                            } else {
                                this.B.setVisibility(8);
                                getHandler().removeCallbacks(this.P0);
                            }
                        }
                        if (this.F >= 0) {
                            this.B.setVisibility(0);
                        }
                    }
                } else if (this.E >= -1) {
                    if (this.C == null) {
                        addCTAView();
                    }
                    int i3 = this.E;
                    if (i3 >= 0) {
                        this.B.setVisibility(0);
                    } else if (i3 != -1) {
                    } else {
                        if (this.B.getVisibility() != 0) {
                            this.B.setVisibility(0);
                            postDelayed(this.P0, 3000);
                            return;
                        }
                        this.B.setVisibility(8);
                        getHandler().removeCallbacks(this.P0);
                    }
                }
            }
        }
    }

    public void setCamPlayOrderCallback(com.mbridge.msdk.video.dynview.listener.a aVar, List<CampaignEx> list, int i2, int i3) {
        MBridgeSegmentsProgressBar mBridgeSegmentsProgressBar;
        this.x = aVar;
        this.mCampaignSize = list.size();
        this.mCurrPlayNum = i2;
        this.z = i3;
        this.mCampOrderViewData = list;
        CampaignEx campaignEx = this.f6106b;
        if (campaignEx == null || campaignEx.getDynamicTempCode() != 5) {
            CampaignEx campaignEx2 = this.f6106b;
            if (campaignEx2 != null && campaignEx2.getProgressBarShow() == 1 && (mBridgeSegmentsProgressBar = this.t) != null) {
                mBridgeSegmentsProgressBar.init(1, 3);
                this.t.setVisibility(0);
                return;
            }
            return;
        }
        MBridgeSegmentsProgressBar mBridgeSegmentsProgressBar2 = this.t;
        if (mBridgeSegmentsProgressBar2 != null && this.mCampOrderViewData != null) {
            if (this.mCampaignSize > 1) {
                mBridgeSegmentsProgressBar2.setVisibility(0);
                this.t.init(this.mCampaignSize, 2);
                for (int i4 = 0; i4 < this.mCampOrderViewData.size(); i4++) {
                    int videoPlayProgress = this.mCampOrderViewData.get(i4).getVideoPlayProgress();
                    if (videoPlayProgress > 0) {
                        this.t.setProgress(videoPlayProgress, i4);
                    }
                    if (this.mCampOrderViewData.get(i4).isRewardPopViewShowed) {
                        this.H = true;
                    }
                }
                return;
            }
            CampaignEx campaignEx3 = this.f6106b;
            if (campaignEx3 == null || campaignEx3.getProgressBarShow() != 1) {
                this.t.setVisibility(8);
                return;
            }
            MBridgeSegmentsProgressBar mBridgeSegmentsProgressBar3 = this.t;
            if (mBridgeSegmentsProgressBar3 != null) {
                mBridgeSegmentsProgressBar3.init(1, 3);
                this.t.setVisibility(0);
            }
        }
    }

    public void setCampaign(CampaignEx campaignEx) {
        super.setCampaign(campaignEx);
        w wVar = this.N0;
        if (wVar != null) {
            wVar.a(campaignEx);
            this.N0.b(a(campaignEx), getCDRate());
        }
    }

    public void setCloseAlert(int i2) {
        this.N = i2;
    }

    public void setContainerViewOnNotifyListener(com.mbridge.msdk.video.module.listener.a aVar) {
        this.u = aVar;
    }

    public void setCover(boolean z2) {
        if (this.e) {
            this.mPlayerView.setIsCovered(z2);
        }
    }

    public void setDialogRole(int i2) {
        boolean z2 = true;
        if (i2 != 1) {
            z2 = false;
        }
        this.r0 = z2;
        o0.b(MBridgeBaseView.TAG, i2 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.r0);
    }

    public void setIPlayVideoViewLayoutCallBack(com.mbridge.msdk.video.dynview.listener.f fVar) {
        this.y = fVar;
    }

    public void setIVRewardEnable(int i2, int i3, int i4) {
        this.l0 = i2;
        this.m0 = i3;
        this.n0 = i4;
    }

    public void setInstDialogState(boolean z2) {
        PlayerView playerView;
        this.F0 = z2;
        if (com.mbridge.msdk.util.b.a() && (playerView = this.mPlayerView) != null) {
            playerView.setIsCovered(z2);
        }
    }

    public void setIsIV(boolean z2) {
        this.g0 = z2;
        w wVar = this.N0;
        if (wVar != null) {
            wVar.a(z2);
        }
    }

    public void setMiniEndCardState(boolean z2) {
        this.W = z2;
    }

    public void setNotchPadding(int i2, int i3, int i4, int i5) {
        try {
            o0.b(MBridgeBaseView.TAG, "NOTCH VideoView ".concat(String.format("%1s-%2s-%3s-%4s", new Object[]{Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)})));
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
            int i6 = layoutParams.leftMargin;
            int i7 = layoutParams.rightMargin;
            int i8 = layoutParams.topMargin;
            int i9 = layoutParams.bottomMargin;
            this.K0 = i4;
            if (Math.max(Math.max(i6, i7), Math.max(i8, i9)) <= Math.max(Math.max(i2, i3), Math.max(i4, i5))) {
                RelativeLayout relativeLayout = this.o;
                if (relativeLayout != null) {
                    relativeLayout.postDelayed(new b(i2, i4, i3, i5), 200);
                }
            }
            if (this.m.getVisibility() == 0) {
                f();
            }
        } catch (Exception e2) {
            o0.b(MBridgeBaseView.TAG, e2.getMessage());
        }
    }

    public void setPlayURL(String str) {
        this.K = str;
    }

    public void setPlayerViewAttachListener(u uVar) {
        this.v = uVar;
    }

    public void setScaleFitXY(int i2) {
        this.f0 = i2;
    }

    public void setShowingAlertViewCover(boolean z2) {
        MBAcquireRewardPopView mBAcquireRewardPopView;
        if (z2 && (mBAcquireRewardPopView = this.E0) != null && this.J && this.I) {
            mBAcquireRewardPopView.onPause();
        }
        this.mPlayerView.setIsCovered(z2);
    }

    public void setShowingTransparent(boolean z2) {
        this.e0 = z2;
    }

    public void setSoundState(int i2) {
        this.h0 = i2;
    }

    public void setUnitId(String str) {
        this.Q = str;
        w wVar = this.N0;
        if (wVar != null) {
            wVar.a(str);
        }
    }

    public void setVideoEvents(MediaEvents mediaEvents) {
        this.j0 = mediaEvents;
        w wVar = this.N0;
        if (wVar != null) {
            MediaEvents unused = wVar.f = mediaEvents;
        }
        PlayerView playerView = this.mPlayerView;
        if (playerView != null) {
            playerView.setVideoEvents(mediaEvents);
        }
    }

    public void setVideoLayout(CampaignEx campaignEx) {
        if (campaignEx != null) {
            this.f6106b = campaignEx;
            this.h = campaignEx.isDynamicView();
        }
        if (this.h) {
            a((ViewGroup) this, campaignEx);
        } else {
            h();
        }
    }

    public void setVideoSkipTime(int i2) {
        this.L = i2;
    }

    public void setVisible(int i2) {
        setVisibility(i2);
    }

    public void showAlertView() {
        CampaignEx campaignEx;
        if (!this.W) {
            if (this.P == null) {
                this.P = new s();
            }
            if (this.O == null) {
                MBAlertDialog mBAlertDialog = new MBAlertDialog(getContext(), this.P);
                this.O = mBAlertDialog;
                AdSession adSession = this.i0;
                if (adSession != null) {
                    adSession.addFriendlyObstruction(mBAlertDialog.getWindow().getDecorView(), FriendlyObstructionPurpose.NOT_VISIBLE, (String) null);
                }
            }
            if (this.g0) {
                this.O.makeIVAlertView(this.l0, this.Q);
            } else {
                this.O.makeRVAlertView(this.Q);
            }
            PlayerView playerView = this.mPlayerView;
            if (playerView == null) {
                return;
            }
            if (!playerView.isComplete() || !((campaignEx = this.f6106b) == null || campaignEx.getRewardTemplateMode() == null || this.f6106b.getRewardTemplateMode().f() != 5002010)) {
                this.O.show();
                this.o0 = true;
                this.I = true;
                setShowingAlertViewCover(true);
                String c2 = com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.Q, false).c();
                this.k0 = c2;
                com.mbridge.msdk.foundation.same.report.j.a(this.a, this.f6106b, c2, this.Q, 1, 1);
            }
        }
    }

    public void showBaitClickView() {
        int parseInt;
        MBridgeBaitClickView mBridgeBaitClickView;
        CampaignEx campaignEx = this.f6106b;
        if (campaignEx != null && campaignEx.isDynamicView() && this.f6106b.getRewardTemplateMode() != null) {
            String e2 = this.f6106b.getRewardTemplateMode().e();
            if (!TextUtils.isEmpty(e2)) {
                try {
                    String a2 = z0.a(e2, "bait_click");
                    if (!TextUtils.isEmpty(a2) && (parseInt = Integer.parseInt(a2)) != 0 && (mBridgeBaitClickView = this.y0) != null) {
                        mBridgeBaitClickView.setVisibility(0);
                        this.y0.init(parseInt);
                        this.y0.startAnimation();
                        this.y0.setOnClickListener(new i());
                    }
                } catch (Exception e3) {
                    o0.b(MBridgeBaseView.TAG, e3.getMessage());
                }
            }
        }
    }

    public void showIVRewardAlertView(String str) {
        this.notifyListener.a(8, "");
    }

    public void showMoreOfferInPlayTemplate() {
        CampaignEx campaignEx = this.f6106b;
        if (campaignEx != null && this.G != null && campaignEx.isDynamicView() && this.f6106b.getRewardTemplateMode() != null) {
            String e2 = this.f6106b.getRewardTemplateMode().e();
            if (!TextUtils.isEmpty(e2)) {
                try {
                    String a2 = z0.a(e2, "mof");
                    if (!TextUtils.isEmpty(a2) && Integer.parseInt(a2) == 1) {
                        com.mbridge.msdk.video.dynview.moffer.a.a().a(this.f6106b, (ViewGroup) this, (com.mbridge.msdk.video.module.listener.a) new com.mbridge.msdk.video.module.listener.impl.i(this.u), 1);
                    }
                } catch (Exception e3) {
                    o0.b(MBridgeBaseView.TAG, e3.getMessage());
                }
            }
        }
    }

    public void showRewardPopView() {
        AcquireRewardPopViewParameters acquireRewardPopViewParameters;
        MBAcquireRewardPopView mBAcquireRewardPopView = this.E0;
        if (mBAcquireRewardPopView != null && (acquireRewardPopViewParameters = this.D0) != null) {
            try {
                mBAcquireRewardPopView.init(acquireRewardPopViewParameters);
                this.E0.setVisibility(0);
                setCover(true);
                o();
                this.J = true;
                CampaignEx campaignEx = this.f6106b;
                if (campaignEx != null) {
                    campaignEx.isRewardPopViewShowed = true;
                }
            } catch (Exception e2) {
                o0.b(MBridgeBaseView.TAG, e2.getMessage());
            }
        }
    }

    public void showVideoLocation(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        float f2;
        if (this.e) {
            this.o.setPadding(0, 0, 0, 0);
            setVisibility(0);
            if (this.o.getVisibility() != 0) {
                this.o.setVisibility(0);
            }
            if (this.m.getVisibility() == 0) {
                f();
            }
            if (!b(i4, i5) || this.T) {
                u();
                return;
            }
            S0 = i7;
            T0 = i8;
            U0 = i9 + 4;
            V0 = i10 + 4;
            float f3 = ((float) i4) / ((float) i5);
            try {
                f2 = (float) (this.R / this.S);
            } catch (Throwable th) {
                o0.b(MBridgeBaseView.TAG, th.getMessage(), th);
                f2 = 0.0f;
            }
            if (i6 > 0) {
                R0 = i6;
                setPlayerViewRadius(i6);
            }
            if (Math.abs(f3 - f2) <= 0.1f || this.f0 == 1) {
                u();
                if (this.e0) {
                    setLayoutCenter(i4, i5);
                    if (W0) {
                        this.notifyListener.a(114, "");
                    } else {
                        this.notifyListener.a(116, "");
                    }
                } else {
                    setLayoutParam(i3, i2, i4, i5);
                }
            } else {
                u();
                videoOperate(1);
            }
        }
    }

    public void soundOperate(int i2, int i3) {
        soundOperate(i2, i3, "2");
    }

    public void videoOperate(int i2) {
        o0.a(MBridgeBaseView.TAG, "VideoView videoOperate:" + i2);
        if (!this.e) {
            return;
        }
        if (i2 == 1) {
            if (getVisibility() == 0 && isfront()) {
                o0.a(MBridgeBaseView.TAG, "VideoView videoOperate:play");
                RelativeLayout relativeLayout = this.I0;
                if ((relativeLayout != null && relativeLayout.getVisibility() != 0) || this.I || com.mbridge.msdk.foundation.feedback.b.f) {
                    return;
                }
                if (!com.mbridge.msdk.util.b.a()) {
                    p();
                } else if (!this.W && !this.F0) {
                    p();
                }
            }
        } else if (i2 == 2) {
            if (getVisibility() == 0 && isfront()) {
                o0.a(MBridgeBaseView.TAG, "VideoView videoOperate:pause");
                o();
            }
        } else if (i2 == 3) {
            if (!this.V) {
                this.mPlayerView.stop();
                CampaignEx campaignEx = this.f6106b;
                if (campaignEx == null || campaignEx.getRewardTemplateMode() == null || this.f6106b.getRewardTemplateMode().f() != 5002010) {
                    this.mPlayerView.release();
                    this.V = true;
                    if (!TextUtils.isEmpty(this.K)) {
                        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                        long j2 = X0;
                        if (j2 != 0) {
                            j2 = System.currentTimeMillis() - X0;
                        }
                        eVar.a(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2));
                        com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000146", this.f6106b, eVar);
                    }
                }
            }
        } else if (i2 == 5) {
            if (com.mbridge.msdk.util.b.a()) {
                this.F0 = true;
                if (!this.V) {
                    o();
                }
            }
        } else if (i2 == 4) {
            if (com.mbridge.msdk.util.b.a()) {
                this.F0 = false;
                if (!this.V && !isMiniCardShowing()) {
                    p();
                }
            }
        } else if (i2 == 6 && !this.V) {
            this.mPlayerView.release();
            this.V = true;
            if (!TextUtils.isEmpty(this.K)) {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar2 = new com.mbridge.msdk.foundation.same.report.metrics.e();
                long j3 = X0;
                if (j3 != 0) {
                    j3 = System.currentTimeMillis() - X0;
                }
                eVar2.a(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3));
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000146", this.f6106b, eVar2);
            }
        }
    }

    /* access modifiers changed from: private */
    public void p() {
        w wVar;
        RelativeLayout relativeLayout;
        try {
            CampaignEx campaignEx = this.f6106b;
            if (campaignEx != null && campaignEx.getRewardTemplateMode() != null && this.f6106b.getRewardTemplateMode().f() == 5002010 && (relativeLayout = this.I0) != null && relativeLayout.getVisibility() != 0) {
                return;
            }
            if (!this.U) {
                boolean playVideo = this.mPlayerView.playVideo();
                CampaignEx campaignEx2 = this.f6106b;
                if (!(campaignEx2 == null || campaignEx2.getPlayable_ads_without_video() == 2 || playVideo || (wVar = this.N0) == null)) {
                    wVar.onPlayError("play video failed");
                }
                this.U = true;
                return;
            }
            MBAcquireRewardPopView mBAcquireRewardPopView = this.E0;
            if (mBAcquireRewardPopView != null && this.J) {
                mBAcquireRewardPopView.onResume();
            }
            if (this.J) {
                return;
            }
            if (!com.mbridge.msdk.util.b.a()) {
                w();
            } else if (!this.F0 && !this.I) {
                this.mPlayerView.setIsCovered(false);
                w();
            }
        } catch (Exception e2) {
            o0.b(MBridgeBaseView.TAG, e2.getMessage(), e2);
        }
    }

    /* access modifiers changed from: private */
    public void q() {
        String str;
        CampaignEx campaignEx = this.f6106b;
        if (campaignEx != null && campaignEx.isDynamicView() && !this.H) {
            if (!TextUtils.isEmpty(this.f6106b.getMof_template_url())) {
                str = this.f6106b.getMof_template_url();
            } else if (this.f6106b.getRewardTemplateMode() != null) {
                str = this.f6106b.getRewardTemplateMode().e();
            } else {
                return;
            }
            if (!TextUtils.isEmpty(str)) {
                try {
                    String a2 = z0.a(str, "guideShow");
                    String a3 = z0.a(str, "guideDelay");
                    String a4 = z0.a(str, "guideTime");
                    String a5 = z0.a(str, "guideRewardTime");
                    if (!TextUtils.isEmpty(a2)) {
                        this.z0 = Integer.parseInt(a2);
                    }
                    if (!TextUtils.isEmpty(a3)) {
                        int parseInt = Integer.parseInt(a3);
                        this.A0 = parseInt;
                        if (parseInt > 10 || parseInt < 3) {
                            this.A0 = 5;
                        }
                    }
                    if (!TextUtils.isEmpty(a4)) {
                        int parseInt2 = Integer.parseInt(a4);
                        this.B0 = parseInt2;
                        if (parseInt2 > 10 || parseInt2 < 3) {
                            this.B0 = 5;
                        }
                    }
                    if (!TextUtils.isEmpty(a5)) {
                        int parseInt3 = Integer.parseInt(a5);
                        this.C0 = parseInt3;
                        if (parseInt3 > 10 || parseInt3 < 5) {
                            this.C0 = 5;
                        }
                    }
                    int i2 = this.z0;
                    if (i2 <= 0) {
                        return;
                    }
                    if (i2 <= 2) {
                        int videoCompleteTime = getVideoCompleteTime();
                        if (videoCompleteTime == 0 || videoCompleteTime > this.A0) {
                            int i3 = videoCompleteTime - this.A0;
                            if (i3 >= 0 && this.C0 > i3) {
                                this.C0 = i3;
                            }
                            int videoAllDuration = getVideoAllDuration();
                            if (this.C0 >= videoAllDuration) {
                                this.C0 = videoAllDuration - this.A0;
                            }
                            if (this.A0 < videoAllDuration) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(this.f6106b.getAppName());
                                String str2 = "US";
                                com.mbridge.msdk.setting.g b2 = com.mbridge.msdk.setting.h.b().b(com.mbridge.msdk.foundation.controller.c.m().b());
                                if (b2 != null) {
                                    str2 = b2.k();
                                }
                                this.D0 = new AcquireRewardPopViewParameters.Builder("", this.Q, this.z0, str2).setAutoDismissTime(this.B0).setReduceTime(this.C0).setBehaviourListener(new j()).setRightAnswerList(arrayList).build();
                                postDelayed(this.Q0, 1000);
                            }
                        }
                    }
                } catch (Throwable th) {
                    o0.b(MBridgeBaseView.TAG, th.getMessage());
                }
            }
        }
    }

    private void r() {
        CampaignEx campaignEx = this.f6106b;
        if (campaignEx != null && campaignEx.getAdSpaceT() == 2 && this.tvFlag != null) {
            String language = Locale.getDefault().getLanguage();
            if (TextUtils.isEmpty(language) || !language.equals("zh")) {
                this.tvFlag.setText("AD");
            } else {
                this.tvFlag.setText("广告");
            }
        }
    }

    private void s() {
        int i2;
        int i3;
        float g2 = (float) t0.g(this.a);
        float f2 = (float) t0.f(this.a);
        double d2 = this.R;
        if (d2 > 0.0d) {
            double d3 = this.S;
            if (d3 > 0.0d && g2 > 0.0f && f2 > 0.0f) {
                double d4 = d2 / d3;
                double d5 = (double) (g2 / f2);
                o0.c(MBridgeBaseView.TAG, "videoWHDivide:" + d4 + "  screenWHDivide:" + d5);
                double a2 = t0.a(Double.valueOf(d4));
                double a3 = t0.a(Double.valueOf(d5));
                o0.c(MBridgeBaseView.TAG, "videoWHDivideFinal:" + a2 + "  screenWHDivideFinal:" + a3);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mPlayerView.getLayoutParams();
                if (a2 > a3) {
                    layoutParams.width = -1;
                    layoutParams.height = (int) ((((double) g2) * this.S) / this.R);
                    layoutParams.gravity = 17;
                } else if (a2 < a3) {
                    layoutParams.width = (int) (((double) f2) * d4);
                    layoutParams.height = -1;
                    layoutParams.gravity = 17;
                } else {
                    layoutParams.width = -1;
                    layoutParams.height = -1;
                }
                try {
                    CampaignEx campaignEx = this.f6106b;
                    if (campaignEx != null && campaignEx.isDynamicView()) {
                        if (this.f6106b.getRewardTemplateMode() != null) {
                            i3 = this.f6106b.getRewardTemplateMode().f();
                            i2 = this.f6106b.getRewardTemplateMode().b();
                        } else {
                            i2 = this.a.getResources().getConfiguration().orientation;
                            i3 = 904;
                        }
                        if (i3 == 102 || i3 == 202) {
                            if (i2 == 1) {
                                layoutParams.width = -1;
                                layoutParams.gravity = 17;
                                layoutParams.height = (int) (this.S / (this.R / ((double) g2)));
                            } else {
                                layoutParams.height = -1;
                                layoutParams.gravity = 17;
                                layoutParams.width = (int) (((double) f2) * d4);
                            }
                        }
                        if (i3 == 202 && !TextUtils.isEmpty(this.f6106b.getImageUrl())) {
                            setBlurBackgroundImage(this.f6106b.getImageUrl());
                        }
                        if (i3 == 302 || i3 == 802 || i3 == 5002010) {
                            double d6 = this.R;
                            double d7 = this.S;
                            if (d6 / d7 > 1.0d) {
                                layoutParams.width = -1;
                                layoutParams.height = (int) ((d7 * ((double) g2)) / d6);
                            } else {
                                int a4 = t0.a(getContext(), 220.0f);
                                layoutParams.width = (int) ((this.R * ((double) a4)) / this.S);
                                layoutParams.height = a4;
                            }
                        }
                    }
                } catch (Throwable th) {
                    o0.b(MBridgeBaseView.TAG, th.getMessage());
                }
                this.mPlayerView.setLayoutParams(layoutParams);
                setMatchParent();
                return;
            }
        }
        v();
    }

    private void u() {
        CampaignEx campaignEx = this.f6106b;
        if (campaignEx != null) {
            if (campaignEx.getAdSpaceT() == 2) {
                t();
            } else {
                s();
            }
        }
    }

    private void v() {
        try {
            setLayoutParam(0, 0, -1, -1);
            if (!isLandscape() && this.e) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mPlayerView.getLayoutParams();
                int g2 = t0.g(this.a);
                layoutParams.width = -1;
                layoutParams.height = (g2 * 9) / 16;
                layoutParams.gravity = 17;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void w() {
        if (this.s0) {
            if (!this.t0) {
                this.mPlayerView.seekToEndFrame();
            }
            this.t0 = true;
        } else {
            this.mPlayerView.onResume();
        }
        CampaignEx campaignEx = this.f6106b;
        if (campaignEx != null && !campaignEx.isRewardPopViewShowed) {
            post(this.Q0);
        }
    }

    /* access modifiers changed from: private */
    public void x() {
        if (this.e && this.n.getVisibility() != 0) {
            if (!this.h) {
                this.n.setVisibility(0);
            } else if (this.A) {
                this.n.setVisibility(0);
            }
            this.a0 = true;
        }
    }

    /* access modifiers changed from: private */
    public void y() {
        com.mbridge.msdk.video.module.listener.a aVar;
        boolean z2;
        try {
            CampaignEx campaignEx = this.f6106b;
            if (campaignEx == null || campaignEx.getRewardTemplateMode() == null || this.f6106b.getRewardTemplateMode().f() != 5002010 || !this.L0 || (z2 = this.s0)) {
                if (this.g0) {
                    int i2 = this.l0;
                    if (i2 == com.mbridge.msdk.foundation.same.a.H || i2 == com.mbridge.msdk.foundation.same.a.I) {
                        if (this.o0) {
                            if (i2 == com.mbridge.msdk.foundation.same.a.I && (aVar = this.notifyListener) != null) {
                                this.L0 = true;
                                aVar.a(2, c(this.s0));
                                return;
                            }
                            return;
                        } else if (i2 == com.mbridge.msdk.foundation.same.a.I && this.v0) {
                            com.mbridge.msdk.video.module.listener.a aVar2 = this.notifyListener;
                            if (aVar2 != null) {
                                this.L0 = true;
                                aVar2.a(2, c(this.s0));
                                return;
                            }
                            return;
                        } else if (this.r0) {
                            int curPosition = this.mPlayerView.getCurPosition() / 1000;
                            int videoLength = (int) ((((float) curPosition) / ((float) (this.mPlayerView.getDuration() == 0 ? this.f6106b.getVideoLength() : this.mPlayerView.getDuration()))) * 100.0f);
                            if (this.l0 == com.mbridge.msdk.foundation.same.a.H) {
                                o();
                                int i3 = this.m0;
                                if (i3 == com.mbridge.msdk.foundation.same.a.J && videoLength >= this.n0) {
                                    com.mbridge.msdk.video.module.listener.a aVar3 = this.notifyListener;
                                    if (aVar3 != null) {
                                        this.L0 = true;
                                        aVar3.a(2, c(this.s0));
                                        return;
                                    }
                                    return;
                                } else if (i3 != com.mbridge.msdk.foundation.same.a.K || curPosition < this.n0) {
                                    com.mbridge.msdk.video.module.listener.a aVar4 = this.notifyListener;
                                    if (aVar4 != null) {
                                        aVar4.a(8, "");
                                    }
                                } else {
                                    com.mbridge.msdk.video.module.listener.a aVar5 = this.notifyListener;
                                    if (aVar5 != null) {
                                        this.L0 = true;
                                        aVar5.a(2, c(this.s0));
                                        return;
                                    }
                                    return;
                                }
                            }
                            if (this.l0 == com.mbridge.msdk.foundation.same.a.I) {
                                int i4 = this.m0;
                                if (i4 == com.mbridge.msdk.foundation.same.a.J && videoLength >= this.n0) {
                                    o();
                                    com.mbridge.msdk.video.module.listener.a aVar6 = this.notifyListener;
                                    if (aVar6 != null) {
                                        aVar6.a(8, "");
                                        return;
                                    }
                                    return;
                                } else if (i4 == com.mbridge.msdk.foundation.same.a.K && curPosition >= this.n0) {
                                    o();
                                    com.mbridge.msdk.video.module.listener.a aVar7 = this.notifyListener;
                                    if (aVar7 != null) {
                                        aVar7.a(8, "");
                                        return;
                                    }
                                    return;
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                }
                CampaignEx campaignEx2 = this.f6106b;
                if (campaignEx2 == null || campaignEx2.getAdSpaceT() == 2) {
                    com.mbridge.msdk.video.module.listener.a aVar8 = this.notifyListener;
                    if (aVar8 != null) {
                        this.L0 = true;
                        aVar8.a(2, "");
                        return;
                    }
                    return;
                }
                boolean m2 = m();
                if (m2 && this.N == 1 && !this.e0) {
                    o();
                    com.mbridge.msdk.video.module.listener.a aVar9 = this.notifyListener;
                    if (aVar9 != null) {
                        aVar9.a(8, "");
                    }
                } else if (this.notifyListener != null) {
                    this.L0 = true;
                    if (this.f6106b.getAdType() == 94 && !m2) {
                        this.notifyListener.a(17, "");
                    }
                    this.notifyListener.a(2, c(!m2));
                }
            } else {
                com.mbridge.msdk.video.module.listener.a aVar10 = this.notifyListener;
                if (aVar10 != null) {
                    this.L0 = true;
                    aVar10.a(2, c(z2));
                }
            }
        } catch (Exception e2) {
            o0.b(MBridgeBaseView.TAG, e2.getMessage());
        }
    }

    public void soundOperate(int i2, int i3, String str) {
        com.mbridge.msdk.video.module.listener.a aVar;
        SoundImageView soundImageView;
        if (this.e) {
            this.h0 = i2;
            if (i2 == 1) {
                this.D.getJSCommon().g(i2);
                SoundImageView soundImageView2 = this.mSoundImageView;
                if (soundImageView2 != null) {
                    soundImageView2.setSoundStatus(false);
                }
                this.mPlayerView.closeSound();
                try {
                    MediaEvents mediaEvents = this.j0;
                    if (mediaEvents != null) {
                        mediaEvents.volumeChange(0.0f);
                        o0.a("omsdk", "play video view:  mute");
                    }
                } catch (Exception e2) {
                    o0.a("OMSDK", e2.getMessage());
                }
            } else if (i2 == 2) {
                this.D.getJSCommon().g(i2);
                SoundImageView soundImageView3 = this.mSoundImageView;
                if (soundImageView3 != null) {
                    soundImageView3.setSoundStatus(true);
                }
                this.mPlayerView.openSound();
                try {
                    MediaEvents mediaEvents2 = this.j0;
                    if (mediaEvents2 != null) {
                        mediaEvents2.volumeChange(1.0f);
                        o0.a("omsdk", "play video view:  unmute");
                    }
                } catch (Exception e3) {
                    o0.a("OMSDK", e3.getMessage());
                }
            }
            CampaignEx campaignEx = this.f6106b;
            if (campaignEx != null && campaignEx.isDynamicView()) {
                SoundImageView soundImageView4 = this.mSoundImageView;
                if (soundImageView4 != null) {
                    soundImageView4.setVisibility(0);
                }
            } else if (i3 == 1) {
                SoundImageView soundImageView5 = this.mSoundImageView;
                if (soundImageView5 != null) {
                    soundImageView5.setVisibility(8);
                }
            } else if (i3 == 2 && (soundImageView = this.mSoundImageView) != null) {
                soundImageView.setVisibility(0);
            }
        }
        if (str != null && str.equals("2") && (aVar = this.notifyListener) != null) {
            aVar.a(7, Integer.valueOf(i2));
        }
    }

    /* access modifiers changed from: private */
    public String c(boolean z2) {
        if (!this.g0) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (!this.o0) {
                jSONObject.put("Alert_window_status", com.mbridge.msdk.foundation.same.a.F);
            }
            if (this.q0) {
                jSONObject.put("Alert_window_status", com.mbridge.msdk.foundation.same.a.D);
            }
            if (this.p0) {
                jSONObject.put("Alert_window_status", com.mbridge.msdk.foundation.same.a.E);
            }
            jSONObject.put("complete_info", z2 ? 1 : 2);
            return jSONObject.toString();
        } catch (Exception unused) {
            o0.b(MBridgeBaseView.TAG, "getIVRewardStatusString ERROR");
            return "";
        }
    }

    /* access modifiers changed from: private */
    public void f() {
        CampaignEx campaignEx = this.f6106b;
        if (campaignEx != null) {
            campaignEx.setCampaignUnitId(this.Q);
            com.mbridge.msdk.foundation.feedback.b.b().a(C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.Q, "_1"), this.f6106b);
        }
        if (!com.mbridge.msdk.foundation.feedback.b.b().a()) {
            FeedBackButton feedBackButton = this.r;
            if (feedBackButton != null) {
                feedBackButton.setVisibility(8);
            }
        } else if (this.r != null) {
            com.mbridge.msdk.foundation.feedback.b.b().a(C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.Q, "_1"), this.r);
        }
    }

    /* access modifiers changed from: private */
    public void g() {
        CollapsibleWebView collapsibleWebView = this.H0;
        if (collapsibleWebView != null && this.f6106b != null && TextUtils.isEmpty(collapsibleWebView.getUrl())) {
            this.H0.loadUrl(this.f6106b.getClickURL());
            this.H0.setToolBarTitle(this.f6106b.getAppName());
            com.mbridge.msdk.setting.g DxDJysLV5r = C5436HISPj7KHQ7.DxDJysLV5r(com.mbridge.msdk.setting.h.b());
            if (DxDJysLV5r == null) {
                DxDJysLV5r = com.mbridge.msdk.setting.h.b().a();
            }
            this.H0.setPageLoadTimtout((int) DxDJysLV5r.o0());
            this.H0.setPageLoadListener(new d());
            this.H0.setWebViewClient(new e());
            this.H0.setCollapseListener(new f());
            this.H0.setExpandListener(new g());
            this.H0.setExitsClickListener(new h());
        }
    }

    private void h() {
        int findLayout = findLayout("mbridge_reward_videoview_item");
        if (g0.a(findLayout)) {
            this.c.inflate(findLayout, this);
            n();
        }
        W0 = false;
        r();
    }

    private void i() {
        if (!this.O0 && !this.d0 && !this.b0) {
            this.O0 = true;
            int i2 = this.L;
            if (i2 >= 0) {
                if (i2 == 0) {
                    this.d0 = true;
                } else {
                    new Handler().postDelayed(new a(), (long) (this.L * 1000));
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public void j() {
        CampaignEx campaignEx = this.f6106b;
        if (campaignEx != null && campaignEx.isDynamicView() && this.B != null) {
            if (this.C == null) {
                addCTAView();
            }
            if (this.B.getVisibility() != 0) {
                this.B.setVisibility(0);
                postDelayed(this.P0, 3000);
                return;
            }
            this.B.setVisibility(8);
            getHandler().removeCallbacks(this.P0);
        }
    }

    private void k() {
        CampaignEx campaignEx = this.f6106b;
        if (campaignEx != null && y0.b(campaignEx.getVideoResolution())) {
            String videoResolution = this.f6106b.getVideoResolution();
            o0.c(MBridgeBaseView.TAG, "MBridgeBaseView videoResolution:" + videoResolution);
            String[] split = videoResolution.split("x");
            if (split.length == 2) {
                if (t0.m(split[0]) > 0.0d) {
                    this.R = t0.m(split[0]);
                }
                if (t0.m(split[1]) > 0.0d) {
                    this.S = t0.m(split[1]);
                }
                o0.c(MBridgeBaseView.TAG, "MBridgeBaseView mVideoW:" + this.R + "  mVideoH:" + this.S);
            }
            if (this.R <= 0.0d) {
                this.R = 1280.0d;
            }
            if (this.S <= 0.0d) {
                this.S = 720.0d;
            }
        }
    }

    private boolean l() {
        try {
            this.mPlayerView = (PlayerView) findViewById(filterFindViewId(this.w0, "mbridge_vfpv"));
            this.mSoundImageView = (SoundImageView) findViewById(filterFindViewId(this.w0, "mbridge_sound_switch"));
            this.m = (TextView) findViewById(filterFindViewId(this.w0, "mbridge_tv_count"));
            View findViewById = findViewById(filterFindViewId(this.w0, "mbridge_rl_playing_close"));
            this.n = findViewById;
            if (findViewById != null) {
                findViewById.setVisibility(4);
            }
            this.o = (RelativeLayout) findViewById(filterFindViewId(this.w0, "mbridge_top_control"));
            this.p = (ImageView) findViewById(filterFindViewId(this.w0, "mbridge_videoview_bg"));
            this.q = (ProgressBar) findViewById(filterFindViewId(this.w0, "mbridge_video_progress_bar"));
            this.r = (FeedBackButton) findViewById(filterFindViewId(this.w0, "mbridge_native_endcard_feed_btn"));
            this.s = (ImageView) findViewById(filterFindViewId(this.w0, "mbridge_iv_link"));
            this.G0 = (RelativeLayout) findViewById(filterFindViewId(this.w0, "mbridge_reward_scale_webview_layout"));
            this.I0 = (RelativeLayout) findViewById(filterFindViewId(this.w0, "mbridge_reward_header_layout"));
            if (this.G0 != null) {
                CollapsibleWebView collapsibleWebView = new CollapsibleWebView(getContext());
                this.H0 = collapsibleWebView;
                this.G0.addView(collapsibleWebView, new RelativeLayout.LayoutParams(-1, -1));
            }
            t0.a(1, this.s, this.f6106b, this.a, false, new t());
            this.t = (MBridgeSegmentsProgressBar) findViewById(filterFindViewId(this.w0, "mbridge_reward_segment_progressbar"));
            this.B = (FrameLayout) findViewById(filterFindViewId(this.w0, "mbridge_reward_cta_layout"));
            this.y0 = (MBridgeBaitClickView) findViewById(filterFindViewId(this.w0, "mbridge_animation_click_view"));
            this.G = (RelativeLayout) findViewById(filterFindViewId(this.w0, "mbridge_reward_moreoffer_layout"));
            this.E0 = (MBAcquireRewardPopView) findViewById(filterFindViewId(this.w0, "mbridge_reward_popview"));
            this.tvFlag = (TextView) findViewById(filterFindViewId(this.w0, "mbridge_tv_flag"));
            return isNotNULL(this.mPlayerView, this.mSoundImageView, this.m, this.n);
        } catch (Throwable th) {
            o0.b(MBridgeBaseView.TAG, th.getMessage(), th);
            return false;
        }
    }

    private boolean m() {
        int videoCompleteTime = getVideoCompleteTime();
        int curPosition = (this.mPlayerView.getCurPosition() / 1000) + 1;
        if (this.f6106b.getDynamicTempCode() != 5 || this.mCurrPlayNum <= 1) {
            if ((videoCompleteTime <= 0 || curPosition >= videoCompleteTime) && videoCompleteTime != 0) {
                return false;
            }
            return true;
        } else if (videoCompleteTime != 0 && videoCompleteTime > 0 && curPosition < videoCompleteTime) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public void n() {
        PlayerView playerView;
        boolean l2 = l();
        this.e = l2;
        if (!l2) {
            o0.b(MBridgeBaseView.TAG, "MBridgeVideoView init fail");
        }
        if (q0.a().a("i_l_s_t_r_i", false) && (playerView = this.mPlayerView) != null) {
            playerView.setNotifyListener(new n());
        }
        d();
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 100.0f);
        this.x0 = alphaAnimation;
        alphaAnimation.setDuration(200);
    }

    /* access modifiers changed from: private */
    public void o() {
        boolean z2;
        try {
            PlayerView playerView = this.mPlayerView;
            if (playerView != null) {
                playerView.onPause();
                CampaignEx campaignEx = this.f6106b;
                if (campaignEx != null && !campaignEx.isRewardPopViewShowed) {
                    removeCallbacks(this.Q0);
                }
                if (com.mbridge.msdk.util.b.a()) {
                    PlayerView playerView2 = this.mPlayerView;
                    if (!this.F0 && !this.I) {
                        if (!this.J) {
                            z2 = false;
                            playerView2.setIsCovered(z2);
                        }
                    }
                    z2 = true;
                    playerView2.setIsCovered(z2);
                }
                CampaignEx campaignEx2 = this.f6106b;
                if (campaignEx2 != null && campaignEx2.getNativeVideoTracking() != null && !this.f6106b.isHasReportAdTrackPause()) {
                    this.f6106b.setHasReportAdTrackPause(true);
                    Context d2 = com.mbridge.msdk.foundation.controller.c.m().d();
                    CampaignEx campaignEx3 = this.f6106b;
                    com.mbridge.msdk.click.a.a(d2, campaignEx3, this.Q, campaignEx3.getNativeVideoTracking().n(), false, false);
                }
            }
        } catch (Throwable th) {
            o0.b(MBridgeBaseView.TAG, th.getMessage(), th);
        }
    }

    public void d() {
        super.d();
        if (this.e) {
            if (!this.h) {
                this.mPlayerView.setOnClickListener(new p());
            } else if (com.mbridge.msdk.video.dynview.util.a.b(this.f6106b) == -1 || com.mbridge.msdk.video.dynview.util.a.b(this.f6106b) == 100) {
                this.mPlayerView.setOnClickListener(new o());
            }
            SoundImageView soundImageView = this.mSoundImageView;
            if (soundImageView != null) {
                soundImageView.setOnClickListener(new q());
            }
            this.n.setOnClickListener(new r());
        }
    }

    private boolean b(int i2, int i3) {
        return i2 > 0 && i3 > 0 && t0.g(this.a) >= i2 && t0.f(this.a) >= i3;
    }

    private void a(ViewGroup viewGroup, CampaignEx campaignEx) {
        com.mbridge.msdk.video.dynview.c b2 = new com.mbridge.msdk.video.dynview.wrapper.c().b((View) viewGroup, campaignEx);
        com.mbridge.msdk.video.dynview.b.a().a(b2, new l(viewGroup, b2));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x007e A[SYNTHETIC, Splitter:B:26:0x007e] */
    /* JADX WARNING: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(java.lang.String r9) {
        /*
            r8 = this;
            com.mbridge.msdk.video.module.listener.a r0 = r8.u
            if (r0 == 0) goto L_0x009a
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r8.f6106b
            if (r0 == 0) goto L_0x0055
            r1 = 1
            r0.setClickTempSource(r1)
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r8.f6106b     // Catch:{ Exception -> 0x002b }
            com.mbridge.msdk.foundation.entity.CampaignEx$c r0 = r0.getRewardTemplateMode()     // Catch:{ Exception -> 0x002b }
            java.lang.String r1 = ""
            if (r0 == 0) goto L_0x0029
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x002b }
            r2.<init>()     // Catch:{ Exception -> 0x002b }
            int r0 = r0.f()     // Catch:{ Exception -> 0x002b }
            r2.append(r0)     // Catch:{ Exception -> 0x002b }
            r2.append(r1)     // Catch:{ Exception -> 0x002b }
            java.lang.String r1 = r2.toString()     // Catch:{ Exception -> 0x002b }
        L_0x0029:
            r7 = r1
            goto L_0x002d
        L_0x002b:
            r9 = move-exception
            goto L_0x0052
        L_0x002d:
            android.content.Context r0 = r8.a     // Catch:{ Exception -> 0x002b }
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = r8.f6106b     // Catch:{ Exception -> 0x002b }
            java.lang.String r2 = r1.getCampaignUnitId()     // Catch:{ Exception -> 0x002b }
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = r8.f6106b     // Catch:{ Exception -> 0x002b }
            boolean r3 = r1.isBidCampaign()     // Catch:{ Exception -> 0x002b }
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = r8.f6106b     // Catch:{ Exception -> 0x002b }
            java.lang.String r4 = r1.getRequestId()     // Catch:{ Exception -> 0x002b }
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = r8.f6106b     // Catch:{ Exception -> 0x002b }
            java.lang.String r5 = r1.getRequestIdNotice()     // Catch:{ Exception -> 0x002b }
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = r8.f6106b     // Catch:{ Exception -> 0x002b }
            java.lang.String r6 = r1.getId()     // Catch:{ Exception -> 0x002b }
            r1 = r9
            com.mbridge.msdk.foundation.same.report.j.a(r0, r1, r2, r3, r4, r5, r6, r7)     // Catch:{ Exception -> 0x002b }
            goto L_0x0055
        L_0x0052:
            r9.printStackTrace()
        L_0x0055:
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0067 }
            r9.<init>()     // Catch:{ JSONException -> 0x0067 }
            java.lang.String r0 = com.mbridge.msdk.foundation.same.a.j     // Catch:{ JSONException -> 0x0065 }
            r1 = 0
            org.json.JSONObject r1 = r8.a(r1)     // Catch:{ JSONException -> 0x0065 }
            r9.put(r0, r1)     // Catch:{ JSONException -> 0x0065 }
            goto L_0x006d
        L_0x0065:
            r0 = move-exception
            goto L_0x006a
        L_0x0067:
            r9 = move-exception
            r0 = r9
            r9 = 0
        L_0x006a:
            r0.printStackTrace()
        L_0x006d:
            com.mbridge.msdk.video.module.listener.a r0 = r8.u
            r1 = 105(0x69, float:1.47E-43)
            r0.a(r1, r9)
            com.mbridge.msdk.foundation.controller.c r9 = com.mbridge.msdk.foundation.controller.c.m()
            android.content.Context r9 = r9.d()
            if (r9 == 0) goto L_0x009a
            com.mbridge.msdk.foundation.controller.c r9 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x0090 }
            android.content.Context r9 = r9.d()     // Catch:{ Exception -> 0x0090 }
            android.content.Context r9 = r9.getApplicationContext()     // Catch:{ Exception -> 0x0090 }
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r8.f6106b     // Catch:{ Exception -> 0x0090 }
            com.mbridge.msdk.video.module.report.b.a((android.content.Context) r9, (com.mbridge.msdk.foundation.entity.CampaignEx) r0)     // Catch:{ Exception -> 0x0090 }
            goto L_0x009a
        L_0x0090:
            r9 = move-exception
            java.lang.String r9 = r9.getMessage()
            java.lang.String r0 = "MBridgeBaseView"
            com.mbridge.msdk.foundation.tools.o0.b(r0, r9)
        L_0x009a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.module.MBridgeVideoView.b(java.lang.String):void");
    }

    private String a(int i2, int i3) {
        if (i3 != 0) {
            double d2 = (double) (((float) i2) / ((float) i3));
            try {
                return t0.a(Double.valueOf(d2)) + "";
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return OooOOO0.DxDJysLV5r(i3, "");
    }

    public class l implements com.mbridge.msdk.video.dynview.listener.h {
        final /* synthetic */ ViewGroup a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.video.dynview.c f6128b;

        public class a extends com.mbridge.msdk.widget.a {
            public a() {
            }

            public void a(View view) {
                if (view instanceof TextView) {
                    MBridgeVideoView.this.f6106b.setTriggerClickSource(1);
                } else {
                    MBridgeVideoView.this.f6106b.setTriggerClickSource(2);
                }
                if (MBridgeVideoView.this.f6106b.getRewardTemplateMode() == null || MBridgeVideoView.this.f6106b.getRewardTemplateMode().f() != 902) {
                    MBridgeVideoView.this.b("video_play_click");
                } else {
                    MBridgeVideoView.this.j();
                }
            }
        }

        public l(ViewGroup viewGroup, com.mbridge.msdk.video.dynview.c cVar) {
            this.a = viewGroup;
            this.f6128b = cVar;
        }

        public void a(com.mbridge.msdk.video.dynview.a aVar) {
            if (aVar != null) {
                if (!(this.a == null || aVar.b() == null)) {
                    aVar.b().setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                    this.a.addView(aVar.b());
                }
                if (aVar.a() != null) {
                    for (View onClickListener : aVar.a()) {
                        onClickListener.setOnClickListener(new a());
                    }
                }
                boolean unused = MBridgeVideoView.this.w0 = aVar.c();
                MBridgeVideoView.this.n();
                boolean unused2 = MBridgeVideoView.W0 = false;
                MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                CampaignEx campaignEx = mBridgeVideoView.f6106b;
                if (campaignEx != null) {
                    campaignEx.setTemplateRenderSucc(mBridgeVideoView.w0);
                }
                int unused3 = MBridgeVideoView.this.E = this.f6128b.j();
                int unused4 = MBridgeVideoView.this.F = this.f6128b.e();
            }
        }

        public void a(com.mbridge.msdk.video.dynview.error.a aVar) {
            o0.b(MBridgeBaseView.TAG, "errorMsg：" + aVar.c());
        }
    }

    private int a(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.Q, false).w();
        }
        if (campaignEx.getReady_rate() != -1) {
            return campaignEx.getReady_rate();
        }
        return com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.Q, false).w();
    }

    public MBridgeVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
