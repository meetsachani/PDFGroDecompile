package com.mbridge.msdk.video.bt.module;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import androidx.core.app.NotificationCompat;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.mmadbridge.adsession.media.InteractionType;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.iab.omid.library.mmadbridge.adsession.media.Position;
import com.iab.omid.library.mmadbridge.adsession.media.VastProperties;
import com.ironsource.s;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.b0;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.mbsignalcommon.mraid.d;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.mbridge.msdk.scheme.applet.AppletModelManager;
import com.mbridge.msdk.scheme.applet.AppletSchemeCallBack;
import com.mbridge.msdk.scheme.applet.AppletsModel;
import com.mbridge.msdk.video.module.MBridgeContainerView;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.signal.a;
import com.mbridge.msdk.video.signal.impl.a;
import com.mbridge.msdk.videocommon.a;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONException;
import org.json.JSONObject;

public class MBTempContainer extends MBTempContainerDiff {
    /* access modifiers changed from: private */
    public static final String s0 = "MBTempContainer";
    /* access modifiers changed from: private */
    public int A = com.mbridge.msdk.foundation.same.a.F;
    /* access modifiers changed from: private */
    public int B;
    private boolean C = false;
    private int D;
    private int E;
    private int F;
    private int G;
    private int H;
    private String I = "";
    private String J;
    private List<CampaignEx> K = new ArrayList();
    private int L = 0;
    /* access modifiers changed from: private */
    public com.mbridge.msdk.foundation.same.report.metrics.c M;
    protected boolean N = false;
    private LayoutInflater O;
    protected boolean P = false;
    protected k Q = new k.a();
    protected WindVaneWebView R;
    protected MBridgeContainerView S;
    protected Handler T = new Handler();
    /* access modifiers changed from: private */
    public int U = 0;
    private int V = 0;
    protected Runnable W = new b();
    protected Runnable a0 = new c();
    /* access modifiers changed from: private */
    public View b0;
    private boolean c0 = false;
    /* access modifiers changed from: private */
    public boolean d0 = false;
    private boolean e0 = false;
    private boolean f0;
    private boolean g0 = false;
    /* access modifiers changed from: private */
    public boolean h0 = false;
    /* access modifiers changed from: private */
    public boolean i0 = false;
    /* access modifiers changed from: private */
    public boolean j0 = false;
    /* access modifiers changed from: private */
    public boolean k0 = false;
    private boolean l0 = false;
    private com.mbridge.msdk.mbsignalcommon.mraid.d m0;
    private AdSession n0 = null;
    /* access modifiers changed from: private */
    public MediaEvents o0 = null;
    private AdEvents p0 = null;
    /* access modifiers changed from: private */
    public Runnable q0 = new f();
    private View r;
    /* access modifiers changed from: private */
    public boolean r0 = false;
    /* access modifiers changed from: private */
    public CampaignEx s;
    private com.mbridge.msdk.videocommon.download.a t;
    /* access modifiers changed from: private */
    public com.mbridge.msdk.video.bt.module.orglistener.h u;
    /* access modifiers changed from: private */
    public com.mbridge.msdk.video.bt.module.listener.b v;
    private com.mbridge.msdk.video.dynview.listener.a w;
    /* access modifiers changed from: private */
    public int x = 1;
    /* access modifiers changed from: private */
    public String y = "";
    private com.mbridge.msdk.video.signal.factory.b z;

    public class a implements Runnable {
        public a() {
        }

        public void run() {
            MBTempContainer.this.b0.setVisibility(8);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        public void run() {
            if (MBTempContainer.this.getActivityProxy().a() == 0) {
                MBTempContainer.this.defaultLoad(-1, "WebView load timeout");
            } else {
                int unused = MBTempContainer.this.U = -3;
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        public void run() {
            if (MBTempContainer.this.getActivityProxy().a() == 0) {
                MBTempContainer.this.defaultLoad(-3, "Signal Communication connect timeout");
            } else {
                int unused = MBTempContainer.this.U = -4;
            }
        }
    }

    public class d implements MBridgeVideoView.u {
        public d() {
        }

        public void a() {
            if (MBTempContainer.this.s != null) {
                MBTempContainer.this.l();
                if (!MBTempContainer.this.s.isDynamicView()) {
                    MBTempContainer.this.u.a(MBTempContainer.this.M);
                } else if (!MBTempContainer.this.p) {
                    MBTempContainer.this.u.a(MBTempContainer.this.M);
                } else if (MBTempContainer.this.s.isCampaignIsFiltered()) {
                    MBTempContainer.this.u.a(MBTempContainer.this.M);
                }
                com.mbridge.msdk.video.bt.module.orglistener.f.a(MBTempContainer.this.getContext(), MBTempContainer.this.s, MBTempContainer.this.d, MBTempContainer.this.x);
            }
        }
    }

    public class e implements com.mbridge.msdk.video.dynview.listener.f {
        public e() {
        }

        public void a() {
            MBTempContainer.this.w();
        }
    }

    public class f implements Runnable {
        public f() {
        }

        public void run() {
            if (MBTempContainer.this.b0 != null) {
                MBTempContainer.this.b0.setVisibility(8);
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        public void run() {
            if (MBTempContainer.this.c != null) {
                MBTempContainer.this.c.finish();
            }
        }
    }

    public class i implements d.b {
        public i() {
        }

        public void a(double d) {
            MBridgeContainerView mBridgeContainerView;
            String j = MBTempContainer.s0;
            o0.b(j, "volume is : " + d);
            try {
                if (MBTempContainer.this.s.isMraid() && (mBridgeContainerView = MBTempContainer.this.S) != null && mBridgeContainerView.getH5EndCardView() != null) {
                    MBTempContainer.this.S.getH5EndCardView().volumeChange(d);
                }
            } catch (Exception e) {
                o0.b(MBTempContainer.s0, e.getMessage());
            }
        }
    }

    public class j implements Runnable {
        public j() {
        }

        public void run() {
            MBTempContainer.this.b0.setBackgroundColor(0);
            MBTempContainer.this.b0.setVisibility(0);
            MBTempContainer.this.b0.bringToFront();
        }
    }

    public interface k {

        public static class a implements k {
            private boolean a = false;

            public void a(boolean z) {
                this.a = z;
            }

            public void onError(String str) {
                o0.b("ActivityErrorListener", str);
                this.a = true;
            }
        }

        void a(boolean z);

        void onError(String str);
    }

    public static final class l extends AppletSchemeCallBack {
        private CampaignEx a;

        public l(CampaignEx campaignEx) {
            this.a = campaignEx;
        }

        public void onRequestFailed(int i, String str, String str2) {
            if (MBridgeConstans.DEBUG) {
                String j = MBTempContainer.s0;
                o0.a(j, "request wx scheme failed: errorCode: " + i + " errorMessage: " + str);
            }
            try {
                CampaignEx campaignEx = this.a;
                if (campaignEx != null) {
                    campaignEx.setClickURL(str2);
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    o0.b(MBTempContainer.s0, e.getMessage());
                }
            }
        }

        public void onRequestStart() {
            if (MBridgeConstans.DEBUG) {
                o0.a(MBTempContainer.s0, "start request wx scheme");
            }
        }

        public void onRequestSuccess(String str) {
            if (MBridgeConstans.DEBUG) {
                o0.a(MBTempContainer.s0, "request wx scheme success");
            }
            try {
                CampaignEx campaignEx = this.a;
                if (campaignEx != null) {
                    campaignEx.setDeepLinkUrl(str);
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    o0.b(MBTempContainer.s0, e.getMessage());
                }
            }
        }
    }

    public final class m extends com.mbridge.msdk.video.module.listener.impl.a {
        public m(Activity activity, CampaignEx campaignEx) {
            super(activity, campaignEx);
        }

        /* JADX WARNING: Can't fix incorrect switch cases order */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void a(int r9, java.lang.Object r10) {
            /*
                r8 = this;
                boolean r0 = com.mbridge.msdk.util.b.a()
                if (r0 == 0) goto L_0x000b
                com.mbridge.msdk.video.bt.module.MBTempContainer r0 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                r0.setChinaJsCommonContext()
            L_0x000b:
                r0 = 108(0x6c, float:1.51E-43)
                java.lang.String r1 = ""
                r2 = 1
                if (r9 == r0) goto L_0x00ef
                r0 = 113(0x71, float:1.58E-43)
                if (r9 == r0) goto L_0x00d9
                r0 = 117(0x75, float:1.64E-43)
                if (r9 == r0) goto L_0x00b4
                r0 = 126(0x7e, float:1.77E-43)
                if (r9 == r0) goto L_0x009d
                r0 = 128(0x80, float:1.794E-43)
                if (r9 == r0) goto L_0x009d
                r0 = 131(0x83, float:1.84E-43)
                if (r9 == r0) goto L_0x0086
                switch(r9) {
                    case 103: goto L_0x007f;
                    case 104: goto L_0x007f;
                    case 105: goto L_0x0063;
                    case 106: goto L_0x002b;
                    default: goto L_0x0029;
                }
            L_0x0029:
                goto L_0x0127
            L_0x002b:
                boolean r0 = com.mbridge.msdk.util.b.a()
                if (r0 == 0) goto L_0x00d9
                com.mbridge.msdk.video.bt.module.MBTempContainer r0 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.video.bt.module.listener.b r1 = r0.v
                com.mbridge.msdk.video.bt.module.MBTempContainer r2 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                java.lang.String r2 = r2.y
                com.mbridge.msdk.video.bt.module.MBTempContainer r3 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.video.bt.module.orglistener.h r3 = r3.u
                com.mbridge.msdk.video.bt.module.MBTempContainer r4 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r4.s
                r0.setChinaBrowserCallBack(r1, r2, r3, r4)
                com.mbridge.msdk.video.bt.module.MBTempContainer r0 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                android.app.Activity r0 = r0.c
                if (r0 == 0) goto L_0x0127
                com.mbridge.msdk.video.bt.module.MBTempContainer r0 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.foundation.entity.CampaignEx r0 = r0.s
                if (r0 == 0) goto L_0x0127
                com.mbridge.msdk.video.bt.module.MBTempContainer r0 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                r0.onAdClose()
                goto L_0x0127
            L_0x0063:
                boolean r0 = com.mbridge.msdk.util.b.a()
                if (r0 == 0) goto L_0x006e
                com.mbridge.msdk.video.bt.module.MBTempContainer r0 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                r0.setChinaCTACallBack()
            L_0x006e:
                com.mbridge.msdk.video.bt.module.MBTempContainer r0 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.video.signal.d r0 = r0.getJSCommon()
                if (r10 == 0) goto L_0x007a
                java.lang.String r1 = r10.toString()
            L_0x007a:
                r0.click(r2, r1)
                goto L_0x0127
            L_0x007f:
                com.mbridge.msdk.video.bt.module.MBTempContainer r0 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                r0.onAdClose()
                goto L_0x0127
            L_0x0086:
                com.mbridge.msdk.video.bt.module.MBTempContainer r0 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.video.bt.module.orglistener.h r0 = r0.u
                com.mbridge.msdk.video.bt.module.MBTempContainer r1 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                java.lang.String r1 = r1.e
                com.mbridge.msdk.video.bt.module.MBTempContainer r3 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                java.lang.String r3 = r3.d
                r0.a((boolean) r2, (java.lang.String) r1, (java.lang.String) r3)
                goto L_0x0127
            L_0x009d:
                com.mbridge.msdk.video.bt.module.MBTempContainer r0 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.video.bt.module.orglistener.h r0 = r0.u
                com.mbridge.msdk.video.bt.module.MBTempContainer r1 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                java.lang.String r1 = r1.e
                com.mbridge.msdk.video.bt.module.MBTempContainer r2 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                java.lang.String r2 = r2.d
                r3 = 0
                r0.a((boolean) r3, (java.lang.String) r1, (java.lang.String) r2)
                goto L_0x0127
            L_0x00b4:
                com.mbridge.msdk.video.bt.module.MBTempContainer r0 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.video.module.MBridgeVideoView r0 = r0.mbridgeVideoView
                if (r0 == 0) goto L_0x00be
                r1 = 4
                r0.setVisible(r1)
            L_0x00be:
                com.mbridge.msdk.video.bt.module.MBTempContainer r0 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                boolean unused = r0.j0 = r2
                com.mbridge.msdk.video.bt.module.MBTempContainer r0 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.video.bt.module.orglistener.h r0 = r0.u
                com.mbridge.msdk.video.bt.module.MBTempContainer r1 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                java.lang.String r1 = r1.e
                com.mbridge.msdk.video.bt.module.MBTempContainer r2 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                java.lang.String r2 = r2.d
                r0.a((java.lang.String) r1, (java.lang.String) r2)
                goto L_0x0127
            L_0x00d9:
                com.mbridge.msdk.video.bt.module.MBTempContainer r0 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.video.bt.module.orglistener.h r0 = r0.u
                com.mbridge.msdk.video.bt.module.MBTempContainer r1 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                java.lang.String r1 = r1.e
                com.mbridge.msdk.video.bt.module.MBTempContainer r3 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                java.lang.String r3 = r3.d
                r0.a((boolean) r2, (java.lang.String) r1, (java.lang.String) r3)
                goto L_0x0127
            L_0x00ef:
                boolean r0 = com.mbridge.msdk.util.b.a()
                if (r0 == 0) goto L_0x00fc
                com.mbridge.msdk.video.bt.module.MBTempContainer r0 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView r3 = r0.R
                r0.setChinaCallBackStatus(r3)
            L_0x00fc:
                com.mbridge.msdk.video.bt.module.MBTempContainer r0 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.video.signal.d r0 = r0.getJSCommon()
                com.mbridge.msdk.video.signal.impl.a$b r3 = new com.mbridge.msdk.video.signal.impl.a$b
                com.mbridge.msdk.video.bt.module.MBTempContainer r4 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.video.signal.d r4 = r4.getJSCommon()
                com.mbridge.msdk.video.bt.module.MBTempContainer$o r5 = new com.mbridge.msdk.video.bt.module.MBTempContainer$o
                com.mbridge.msdk.video.bt.module.MBTempContainer r6 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                r7 = 0
                r5.<init>(r6, r7)
                r3.<init>(r4, r5)
                r0.a((com.mbridge.msdk.video.signal.a.C0256a) r3)
                com.mbridge.msdk.video.bt.module.MBTempContainer r0 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.video.signal.d r0 = r0.getJSCommon()
                if (r10 == 0) goto L_0x0124
                java.lang.String r1 = r10.toString()
            L_0x0124:
                r0.click(r2, r1)
            L_0x0127:
                super.a(r9, r10)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.bt.module.MBTempContainer.m.a(int, java.lang.Object):void");
        }
    }

    public final class n extends com.mbridge.msdk.video.module.listener.impl.f {
        private n() {
        }

        public void a(int i, Object obj) {
            super.a(i, obj);
            try {
                String obj2 = obj instanceof JSONObject ? obj.toString() : (String) obj;
                if (MBTempContainer.this.k && !TextUtils.isEmpty(obj2)) {
                    JSONObject jSONObject = new JSONObject(obj2);
                    int optInt = jSONObject.optInt("type");
                    int optInt2 = jSONObject.optInt(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
                    if (optInt == 2) {
                        int unused = MBTempContainer.this.A = com.mbridge.msdk.foundation.same.a.D;
                    } else if (optInt != 3) {
                        int unused2 = MBTempContainer.this.A = com.mbridge.msdk.foundation.same.a.F;
                    } else {
                        int unused3 = MBTempContainer.this.A = com.mbridge.msdk.foundation.same.a.E;
                    }
                    int unused4 = MBTempContainer.this.B = optInt2;
                }
            } catch (Exception unused5) {
                o0.b("NotifyListener", "PlayableResultListener ERROR");
            }
            if (i != 120) {
                String str = "";
                if (i == 131) {
                    com.mbridge.msdk.video.signal.d jSCommon = MBTempContainer.this.getJSCommon();
                    if (obj != null) {
                        str = obj.toString();
                    }
                    jSCommon.click(4, str);
                } else if (i == 126) {
                    MBTempContainer.this.u.a(false, MBTempContainer.this.e, MBTempContainer.this.d);
                } else if (i != 127) {
                    switch (i) {
                        case 100:
                            boolean unused6 = MBTempContainer.this.k0 = true;
                            MBTempContainer mBTempContainer = MBTempContainer.this;
                            mBTempContainer.T.postDelayed(mBTempContainer.q0, 250);
                            MBTempContainer.this.u.a(MBTempContainer.this.M);
                            return;
                        case 101:
                        case 102:
                            MBTempContainer.this.getJSCommon().f();
                            return;
                        case 103:
                            boolean unused7 = MBTempContainer.this.d0 = true;
                            if (MBTempContainer.this.s.isMraid()) {
                                MBTempContainer.this.onAdClose();
                                return;
                            } else {
                                MBTempContainer.this.getJSCommon().f();
                                return;
                            }
                        case 104:
                            MBTempContainer.this.onAdClose();
                            return;
                        case 105:
                            if (com.mbridge.msdk.util.b.a()) {
                                MBTempContainer.this.setChinaCTACallBack();
                            }
                            com.mbridge.msdk.video.signal.d jSCommon2 = MBTempContainer.this.getJSCommon();
                            if (obj != null) {
                                str = obj.toString();
                            }
                            jSCommon2.click(1, str);
                            return;
                        default:
                            return;
                    }
                } else {
                    boolean unused8 = MBTempContainer.this.d0 = true;
                    MBTempContainer.this.u.a(MBTempContainer.this.M);
                    MBTempContainer.this.u.a(MBTempContainer.this.e, MBTempContainer.this.d);
                    MBTempContainer.this.getJSContainerModule().showEndcard(100);
                }
            } else {
                MBTempContainer.this.u.a(MBTempContainer.this.e, MBTempContainer.this.d);
            }
        }

        public /* synthetic */ n(MBTempContainer mBTempContainer, b bVar) {
            this();
        }
    }

    public class o extends a.C0257a {
        private o() {
        }

        public void a(boolean z) {
            if (MBTempContainer.this.o0 != null) {
                try {
                    MBTempContainer.this.o0.adUserInteraction(InteractionType.CLICK);
                    o0.a("omsdk", "mbtc adUserInteraction click");
                } catch (Exception e) {
                    o0.b("omsdk", e.getMessage());
                }
            }
            super.a(z);
            MBTempContainer.this.u.a(z, MBTempContainer.this.e, MBTempContainer.this.d);
        }

        public void onFinishRedirection(Campaign campaign, String str) {
            super.onFinishRedirection(campaign, str);
            boolean unused = MBTempContainer.this.h0 = true;
            MBTempContainer.this.m();
            if (campaign != null && (campaign instanceof CampaignEx)) {
                try {
                    CampaignEx campaignEx = (CampaignEx) campaign;
                    String optString = new JSONObject(MBTempContainer.this.getJSVideoModule().getCurrentProgress()).optString(NotificationCompat.CATEGORY_PROGRESS, "");
                    if (campaignEx.getLinkType() == 3 && campaignEx.getEndcard_click_result() == 2 && optString.equals("1.0") && MBTempContainer.this.c != null) {
                        if (MBTempContainer.this.p) {
                            MBTempContainer.this.onAdClose();
                        } else {
                            MBTempContainer.this.c.finish();
                        }
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
            if (MBTempContainer.this.r0) {
                MBTempContainer.this.onResume();
            }
        }

        public void onInitSuccess() {
            super.onInitSuccess();
            MBTempContainer.this.receiveSuccess();
        }

        public void onRedirectionFailed(Campaign campaign, String str) {
            super.onRedirectionFailed(campaign, str);
            MBTempContainer.this.m();
            boolean unused = MBTempContainer.this.h0 = true;
        }

        public void onStartRedirection(Campaign campaign, String str) {
            super.onStartRedirection(campaign, str);
            MBTempContainer.this.y();
            if (MBTempContainer.this.r0) {
                MBTempContainer.this.onPause();
            }
        }

        public /* synthetic */ o(MBTempContainer mBTempContainer, b bVar) {
            this();
        }

        public void a(int i, String str) {
            super.a(i, str);
            MBTempContainer.this.defaultLoad(i, str);
        }

        public void a() {
            super.a();
            MBTempContainer mBTempContainer = MBTempContainer.this;
            Handler handler = mBTempContainer.T;
            if (handler != null) {
                handler.removeCallbacks(mBTempContainer.W);
            }
        }
    }

    public final class p extends com.mbridge.msdk.video.module.listener.impl.f {
        private p() {
        }

        /* JADX WARNING: Removed duplicated region for block: B:52:0x0161  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void a(int r7, java.lang.Object r8) {
            /*
                r6 = this;
                super.a(r7, r8)
                com.mbridge.msdk.video.bt.module.MBTempContainer r0 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                boolean r0 = r0.k
                java.lang.String r1 = "NotifyListener"
                if (r0 == 0) goto L_0x003e
                boolean r0 = r8 instanceof java.lang.String     // Catch:{ Exception -> 0x0036 }
                if (r0 == 0) goto L_0x003e
                r0 = r8
                java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x0036 }
                boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch:{ Exception -> 0x0036 }
                if (r2 != 0) goto L_0x003e
                org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ Exception -> 0x0036 }
                r2.<init>(r0)     // Catch:{ Exception -> 0x0036 }
                com.mbridge.msdk.video.bt.module.MBTempContainer r0 = com.mbridge.msdk.video.bt.module.MBTempContainer.this     // Catch:{ Exception -> 0x0036 }
                java.lang.String r3 = "Alert_window_status"
                int r3 = r2.getInt(r3)     // Catch:{ Exception -> 0x0036 }
                int unused = r0.A = r3     // Catch:{ Exception -> 0x0036 }
                com.mbridge.msdk.video.bt.module.MBTempContainer r0 = com.mbridge.msdk.video.bt.module.MBTempContainer.this     // Catch:{ Exception -> 0x0036 }
                java.lang.String r3 = "complete_info"
                int r2 = r2.getInt(r3)     // Catch:{ Exception -> 0x0036 }
                int unused = r0.B = r2     // Catch:{ Exception -> 0x0036 }
                goto L_0x003e
            L_0x0036:
                r0 = move-exception
                java.lang.String r0 = r0.getMessage()
                com.mbridge.msdk.foundation.tools.o0.b(r1, r0)
            L_0x003e:
                r0 = 2
                r2 = 0
                if (r7 == r0) goto L_0x0127
                r3 = 121(0x79, float:1.7E-43)
                r4 = 1
                if (r7 == r3) goto L_0x0106
                r3 = 16
                if (r7 == r3) goto L_0x00ee
                r3 = 17
                if (r7 == r3) goto L_0x00de
                switch(r7) {
                    case 10: goto L_0x0054;
                    case 11: goto L_0x0127;
                    case 12: goto L_0x0127;
                    default: goto L_0x0052;
                }
            L_0x0052:
                goto L_0x0221
            L_0x0054:
                com.mbridge.msdk.video.bt.module.MBTempContainer r7 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                boolean unused = r7.i0 = r4
                com.mbridge.msdk.video.bt.module.MBTempContainer r7 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.foundation.entity.CampaignEx r7 = r7.s
                if (r7 == 0) goto L_0x0221
                com.mbridge.msdk.foundation.tools.q0 r7 = com.mbridge.msdk.foundation.tools.q0.a()
                java.lang.String r8 = "i_l_s_t_r_i"
                boolean r7 = r7.a((java.lang.String) r8, (boolean) r2)
                if (r7 != 0) goto L_0x0221
                com.mbridge.msdk.video.bt.module.MBTempContainer r7 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                r7.l()
                com.mbridge.msdk.video.bt.module.MBTempContainer r7 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.foundation.entity.CampaignEx r7 = r7.s
                boolean r7 = r7.isDynamicView()
                if (r7 == 0) goto L_0x00b2
                com.mbridge.msdk.video.bt.module.MBTempContainer r7 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                boolean r7 = r7.p
                if (r7 == 0) goto L_0x00a2
                com.mbridge.msdk.video.bt.module.MBTempContainer r7 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.foundation.entity.CampaignEx r7 = r7.s
                boolean r7 = r7.isCampaignIsFiltered()
                if (r7 == 0) goto L_0x00c1
                com.mbridge.msdk.video.bt.module.MBTempContainer r7 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.video.bt.module.orglistener.h r7 = r7.u
                com.mbridge.msdk.video.bt.module.MBTempContainer r8 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.foundation.same.report.metrics.c r8 = r8.M
                r7.a(r8)
                goto L_0x00c1
            L_0x00a2:
                com.mbridge.msdk.video.bt.module.MBTempContainer r7 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.video.bt.module.orglistener.h r7 = r7.u
                com.mbridge.msdk.video.bt.module.MBTempContainer r8 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.foundation.same.report.metrics.c r8 = r8.M
                r7.a(r8)
                goto L_0x00c1
            L_0x00b2:
                com.mbridge.msdk.video.bt.module.MBTempContainer r7 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.video.bt.module.orglistener.h r7 = r7.u
                com.mbridge.msdk.video.bt.module.MBTempContainer r8 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.foundation.same.report.metrics.c r8 = r8.M
                r7.a(r8)
            L_0x00c1:
                com.mbridge.msdk.video.bt.module.MBTempContainer r7 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                android.content.Context r7 = r7.getContext()
                com.mbridge.msdk.video.bt.module.MBTempContainer r8 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.foundation.entity.CampaignEx r8 = r8.s
                com.mbridge.msdk.video.bt.module.MBTempContainer r0 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                java.lang.String r0 = r0.d
                com.mbridge.msdk.video.bt.module.MBTempContainer r1 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                int r1 = r1.x
                com.mbridge.msdk.video.bt.module.orglistener.f.a((android.content.Context) r7, (com.mbridge.msdk.foundation.entity.CampaignEx) r8, (java.lang.String) r0, (int) r1)
                goto L_0x0221
            L_0x00de:
                com.mbridge.msdk.video.bt.module.MBTempContainer r7 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                boolean unused = r7.d0 = r4
                com.mbridge.msdk.video.bt.module.MBTempContainer r7 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.video.module.MBridgeContainerView r7 = r7.S
                if (r7 == 0) goto L_0x0221
                r7.setRewardStatus(r4)
                goto L_0x0221
            L_0x00ee:
                boolean r7 = com.mbridge.msdk.util.b.a()
                if (r7 == 0) goto L_0x00fb
                com.mbridge.msdk.video.bt.module.MBTempContainer r7 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                r7.onAdClose()
                goto L_0x0221
            L_0x00fb:
                com.mbridge.msdk.video.bt.module.MBTempContainer r7 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.video.signal.d r7 = r7.getJSCommon()
                r7.f()
                goto L_0x0221
            L_0x0106:
                com.mbridge.msdk.video.bt.module.MBTempContainer r7 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                boolean unused = r7.d0 = r4
                com.mbridge.msdk.video.bt.module.MBTempContainer r7 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.video.bt.module.orglistener.h r7 = r7.u
                com.mbridge.msdk.video.bt.module.MBTempContainer r8 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                java.lang.String r8 = r8.e
                com.mbridge.msdk.video.bt.module.MBTempContainer r0 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                java.lang.String r0 = r0.d
                r7.b(r8, r0)
                com.mbridge.msdk.video.bt.module.MBTempContainer r7 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                boolean unused = r7.i0 = r2
                goto L_0x0221
            L_0x0127:
                r3 = 12
                if (r7 != r3) goto L_0x01e5
                boolean r3 = r8 instanceof java.lang.String     // Catch:{ all -> 0x0134 }
                if (r3 == 0) goto L_0x013c
                java.lang.String r8 = r8.toString()     // Catch:{ all -> 0x0134 }
                goto L_0x013e
            L_0x0134:
                r8 = move-exception
                java.lang.String r8 = r8.getMessage()
                com.mbridge.msdk.foundation.tools.o0.b(r1, r8)
            L_0x013c:
                java.lang.String r8 = "Play error but has no message."
            L_0x013e:
                com.mbridge.msdk.video.bt.module.MBTempContainer r1 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                android.content.Context r1 = r1.getContext()
                com.mbridge.msdk.video.bt.module.MBTempContainer r3 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.foundation.entity.CampaignEx r3 = r3.s
                com.mbridge.msdk.video.bt.module.MBTempContainer r4 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                java.lang.String r4 = r4.d
                com.mbridge.msdk.video.bt.module.MBTempContainer r5 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                int r5 = r5.x
                com.mbridge.msdk.video.bt.module.orglistener.f.a(r1, r3, r4, r8, r5)
                com.mbridge.msdk.video.bt.module.MBTempContainer r8 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                boolean r8 = r8.i0
                if (r8 != 0) goto L_0x01e5
                com.mbridge.msdk.video.bt.module.MBTempContainer r8 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.videocommon.setting.c r8 = r8.f
                int r8 = r8.C()
                if (r8 != 0) goto L_0x0189
                com.mbridge.msdk.video.bt.module.MBTempContainer r7 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.video.bt.module.orglistener.h r7 = r7.u
                com.mbridge.msdk.video.bt.module.MBTempContainer r8 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.foundation.same.report.metrics.c r8 = r8.M
                java.lang.String r0 = "play error"
                r7.a((com.mbridge.msdk.foundation.same.report.metrics.c) r8, (java.lang.String) r0)
                com.mbridge.msdk.video.bt.module.MBTempContainer r7 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                boolean unused = r7.i0 = r2
                com.mbridge.msdk.video.bt.module.MBTempContainer r7 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                r7.onAdClose()
                return
            L_0x0189:
                com.mbridge.msdk.video.bt.module.MBTempContainer r8 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                r8.l()
                com.mbridge.msdk.video.bt.module.MBTempContainer r8 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.foundation.entity.CampaignEx r8 = r8.s
                if (r8 == 0) goto L_0x01d6
                com.mbridge.msdk.video.bt.module.MBTempContainer r8 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.foundation.entity.CampaignEx r8 = r8.s
                boolean r8 = r8.isDynamicView()
                if (r8 == 0) goto L_0x01d6
                com.mbridge.msdk.video.bt.module.MBTempContainer r8 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                boolean r8 = r8.p
                if (r8 == 0) goto L_0x01c6
                com.mbridge.msdk.video.bt.module.MBTempContainer r8 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.foundation.entity.CampaignEx r8 = r8.s
                boolean r8 = r8.isCampaignIsFiltered()
                if (r8 == 0) goto L_0x01e5
                com.mbridge.msdk.video.bt.module.MBTempContainer r8 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.video.bt.module.orglistener.h r8 = r8.u
                com.mbridge.msdk.video.bt.module.MBTempContainer r1 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.foundation.same.report.metrics.c r1 = r1.M
                r8.a(r1)
                goto L_0x01e5
            L_0x01c6:
                com.mbridge.msdk.video.bt.module.MBTempContainer r8 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.video.bt.module.orglistener.h r8 = r8.u
                com.mbridge.msdk.video.bt.module.MBTempContainer r1 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.foundation.same.report.metrics.c r1 = r1.M
                r8.a(r1)
                goto L_0x01e5
            L_0x01d6:
                com.mbridge.msdk.video.bt.module.MBTempContainer r8 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.video.bt.module.orglistener.h r8 = r8.u
                com.mbridge.msdk.video.bt.module.MBTempContainer r1 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.foundation.same.report.metrics.c r1 = r1.M
                r8.a(r1)
            L_0x01e5:
                com.mbridge.msdk.video.bt.module.MBTempContainer r8 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.mbridge.msdk.video.signal.j r8 = r8.getJSVideoModule()
                if (r7 != r0) goto L_0x01ef
                r1 = 6
                goto L_0x01f0
            L_0x01ef:
                r1 = 3
            L_0x01f0:
                r8.videoOperate(r1)
                com.mbridge.msdk.video.bt.module.MBTempContainer r8 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                boolean unused = r8.i0 = r2
                com.mbridge.msdk.video.bt.module.MBTempContainer r8 = com.mbridge.msdk.video.bt.module.MBTempContainer.this
                com.iab.omid.library.mmadbridge.adsession.media.MediaEvents r8 = r8.o0
                if (r8 == 0) goto L_0x0221
                if (r7 != r0) goto L_0x0221
                java.lang.String r7 = "mbtc skip"
                java.lang.String r8 = "omsdk"
                com.mbridge.msdk.foundation.tools.o0.b(r8, r7)
                com.mbridge.msdk.video.bt.module.MBTempContainer r7 = com.mbridge.msdk.video.bt.module.MBTempContainer.this     // Catch:{ Exception -> 0x0219 }
                com.iab.omid.library.mmadbridge.adsession.media.MediaEvents r7 = r7.o0     // Catch:{ Exception -> 0x0219 }
                r7.skipped()     // Catch:{ Exception -> 0x0219 }
                com.mbridge.msdk.video.bt.module.MBTempContainer r7 = com.mbridge.msdk.video.bt.module.MBTempContainer.this     // Catch:{ Exception -> 0x0219 }
                r0 = 0
                com.iab.omid.library.mmadbridge.adsession.media.MediaEvents unused = r7.o0 = r0     // Catch:{ Exception -> 0x0219 }
                goto L_0x0221
            L_0x0219:
                r7 = move-exception
                java.lang.String r7 = r7.getMessage()
                com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r8, (java.lang.String) r7)
            L_0x0221:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.bt.module.MBTempContainer.p.a(int, java.lang.Object):void");
        }

        public /* synthetic */ p(MBTempContainer mBTempContainer, b bVar) {
            this();
        }
    }

    public MBTempContainer(Context context) {
        super(context);
        init(context);
    }

    private int getBufferTimeout() {
        try {
            com.mbridge.msdk.videocommon.setting.a c2 = com.mbridge.msdk.videocommon.setting.b.b().c();
            if (c2 == null) {
                com.mbridge.msdk.videocommon.setting.b.b().a();
            }
            if (c2 != null) {
                return (int) c2.i();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return 5;
    }

    private int getCloseBtnTime() {
        CampaignEx campaignEx = this.s;
        if (campaignEx == null) {
            return 1;
        }
        boolean a2 = t0.a(MBridgeConstans.DYNAMIC_VIEW_KEY_CLOSE_BTN_DELATE, campaignEx.getendcard_url());
        int c2 = t0.c(this.s.getendcard_url(), MBridgeConstans.DYNAMIC_VIEW_KEY_CLOSE_BTN_DELATE);
        return (!a2 || c2 < 0) ? this.s.getCbd() > -2 ? this.s.getCbd() : this.f.i() : c2;
    }

    /* access modifiers changed from: private */
    public void onAdClose() {
        int i2;
        try {
            com.mbridge.msdk.video.bt.module.listener.b bVar = this.v;
            if (bVar != null) {
                if (this.k && ((i2 = this.m) == com.mbridge.msdk.foundation.same.a.H || i2 == com.mbridge.msdk.foundation.same.a.I)) {
                    boolean z2 = true;
                    if (this.B != 1) {
                        z2 = false;
                    }
                    bVar.a(z2, this.A);
                }
                this.v.a(this.y, this.d0, this.h);
                return;
            }
            Activity activity = this.c;
            if (activity != null) {
                activity.finish();
            }
        } catch (Exception unused) {
            Activity activity2 = this.c;
            if (activity2 != null) {
                activity2.finish();
            }
        }
    }

    public boolean canBackPress() {
        MBridgeContainerView mBridgeContainerView = this.S;
        return mBridgeContainerView == null || mBridgeContainerView.canBackPress();
    }

    public void defaultLoad(int i2, String str) {
        int i3;
        superDefaultLoad(i2, str);
        CampaignEx campaignEx = this.s;
        if (campaignEx != null && !campaignEx.isDynamicView()) {
            this.s.setTemplateRenderSucc(false);
        }
        if (isLoadSuccess()) {
            if (this.s.getPlayable_ads_without_video() == 2) {
                this.S.setCampaign(this.s);
                this.S.addOrderViewData(this.K);
                this.S.setUnitID(this.d);
                this.S.setCloseDelayTime(getCloseBtnTime());
                this.S.setPlayCloseBtnTm(this.f.u());
                this.S.setNotifyListener(new com.mbridge.msdk.video.module.listener.impl.h(this.s, this.t, this.h, getInnerPlacementId(), this.d, new n(this, (b) null), this.f.A(), this.p));
                this.S.preLoadData(this.z);
                this.z.getJSCommon().g(this.j);
                this.S.showPlayableView();
            } else {
                b(i2, str);
                this.b0.setVisibility(8);
                loadModuleDatas();
                int E2 = this.f.E();
                int h5CloseType = getH5CloseType();
                int i4 = h5CloseType != 0 ? h5CloseType : E2;
                CampaignEx campaignEx2 = this.s;
                if (campaignEx2 != null && campaignEx2.isDynamicView()) {
                    this.mbridgeVideoView.setContainerViewOnNotifyListener(new m(this.c, this.s));
                }
                CampaignEx campaignEx3 = this.s;
                int F2 = (campaignEx3 == null || campaignEx3.getVst() <= -2) ? this.f.F() : this.s.getVst();
                CampaignEx campaignEx4 = this.s;
                if (campaignEx4 != null && campaignEx4.getDynamicTempCode() == 5 && (i3 = this.x) > 1) {
                    F2 = a(F2, i3);
                    this.s.setVst(F2);
                }
                int i5 = F2;
                this.mbridgeVideoView.setVideoSkipTime(i5);
                MBridgeVideoView mBridgeVideoView = this.mbridgeVideoView;
                mBridgeVideoView.setNotifyListener(new com.mbridge.msdk.video.module.listener.impl.m(mBridgeVideoView, this.S, this.s, this.h, this.t, getInnerPlacementId(), this.d, i4, i5, new p(this, (b) null), this.f.A(), this.p, this.f.C()));
                this.mbridgeVideoView.setAdSession(this.n0);
                this.mbridgeVideoView.setVideoEvents(this.o0);
                this.mbridgeVideoView.defaultShow();
                MBridgeContainerView mBridgeContainerView = this.S;
                mBridgeContainerView.setNotifyListener(new com.mbridge.msdk.video.module.listener.impl.b(this.mbridgeVideoView, mBridgeContainerView, this.s, this.h, this.t, getInnerPlacementId(), this.d, new m(this.c, this.s), this.f.A(), this.p));
                this.S.defaultShow();
            }
            q();
            return;
        }
        b(i2, str);
        Activity activity = this.c;
        if (activity != null) {
            activity.finish();
        }
    }

    public int findID(String str) {
        return g0.a(getContext(), str, "id");
    }

    public int findLayout(String str) {
        return g0.a(getContext(), str, TtmlNode.TAG_LAYOUT);
    }

    public MBridgeContainerView findMBridgeContainerView() {
        return (MBridgeContainerView) findViewById(findID("mbridge_video_templete_container"));
    }

    public MBridgeVideoView findMBridgeVideoView() {
        return (MBridgeVideoView) findViewById(findID("mbridge_video_templete_videoview"));
    }

    public WindVaneWebView findWindVaneWebView() {
        try {
            if (this.p) {
                CampaignEx campaignEx = this.s;
                if (campaignEx == null || campaignEx.getRewardTemplateMode() == null) {
                    return null;
                }
                a.C0258a b2 = com.mbridge.msdk.videocommon.a.b(this.d + "_" + this.s.getId() + "_" + this.s.getRequestId() + "_" + this.s.getRewardTemplateMode().e());
                if (b2 != null) {
                    return b2.b();
                }
                return null;
            }
            a.C0258a a2 = this.k ? com.mbridge.msdk.videocommon.a.a(MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.s) : com.mbridge.msdk.videocommon.a.a(94, this.s);
            if (a2 == null || !a2.c()) {
                return null;
            }
            if (this.k) {
                com.mbridge.msdk.videocommon.a.b(MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.s);
            } else {
                com.mbridge.msdk.videocommon.a.b(94, this.s);
            }
            WindVaneWebView b3 = a2.b();
            if (this.g0) {
                b3.setWebViewTransparent();
            }
            return b3;
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            e2.printStackTrace();
            return null;
        }
    }

    public AdEvents getAdEvents() {
        return this.p0;
    }

    public AdSession getAdSession() {
        return this.n0;
    }

    public CampaignEx getCampaign() {
        return this.s;
    }

    public RelativeLayout.LayoutParams getContentLayoutParams() {
        return new RelativeLayout.LayoutParams(-1, -1);
    }

    public int getH5CloseType() {
        com.mbridge.msdk.video.signal.impl.k b2 = b(this.s);
        if (b2 != null) {
            return b2.l();
        }
        return 0;
    }

    public int getH5DialogRole() {
        if (getJSCommon() != null) {
            return getJSCommon().d();
        }
        return 1;
    }

    public int getH5MuteState() {
        com.mbridge.msdk.video.signal.impl.k b2 = b(this.s);
        if (b2 != null) {
            return b2.m();
        }
        return 0;
    }

    public String getInstanceId() {
        return this.y;
    }

    public boolean getIsShowingTransparent() {
        com.mbridge.msdk.video.signal.impl.k b2 = b(this.s);
        if (b2 != null) {
            return b2.p();
        }
        return false;
    }

    public int getLayoutID() {
        return findLayout(this.g0 ? "mbridge_reward_activity_video_templete_transparent" : "mbridge_reward_activity_video_templete");
    }

    public MediaEvents getVideoEvents() {
        return this.o0;
    }

    public void init(Context context) {
        this.O = LayoutInflater.from(context);
    }

    public boolean initViews() {
        View findViewById = findViewById(findID("mbridge_video_templete_progressbar"));
        this.b0 = findViewById;
        return findViewById != null;
    }

    public boolean isHasDestoryed() {
        return this.C;
    }

    public boolean isLoadSuccess() {
        return this.P;
    }

    public void loadModuleDatas() {
        int i2;
        int i3;
        int h5MuteState = getH5MuteState();
        if (h5MuteState != 0) {
            this.j = h5MuteState;
        }
        int E2 = this.f.E();
        int h5CloseType = getH5CloseType();
        int i4 = h5CloseType != 0 ? h5CloseType : E2;
        this.mbridgeVideoView.setSoundState(this.j);
        this.mbridgeVideoView.setCampaign(this.s);
        this.mbridgeVideoView.setPlayURL(this.t.g());
        CampaignEx campaignEx = this.s;
        int F2 = (campaignEx == null || campaignEx.getVst() <= -2) ? this.f.F() : this.s.getVst();
        CampaignEx campaignEx2 = this.s;
        if (campaignEx2 != null && campaignEx2.getDynamicTempCode() == 5 && (i3 = this.x) > 1) {
            F2 = a(F2, i3);
            this.s.setVst(F2);
        }
        this.mbridgeVideoView.setVideoSkipTime(F2);
        this.mbridgeVideoView.setCloseAlert(this.f.h());
        this.mbridgeVideoView.setBufferTimeout(getBufferTimeout());
        MBridgeVideoView mBridgeVideoView = this.mbridgeVideoView;
        int i5 = F2;
        int i6 = F2;
        com.mbridge.msdk.video.module.listener.impl.n nVar = r3;
        com.mbridge.msdk.video.module.listener.impl.n nVar2 = new com.mbridge.msdk.video.module.listener.impl.n(this.z, this.s, this.h, this.t, getInnerPlacementId(), this.d, i4, i5, new p(this, (b) null), this.f.A(), this.p, this.f.C());
        mBridgeVideoView.setNotifyListener(nVar);
        this.mbridgeVideoView.setShowingTransparent(this.g0);
        this.mbridgeVideoView.setAdSession(this.n0);
        if (this.k && ((i2 = this.m) == com.mbridge.msdk.foundation.same.a.H || i2 == com.mbridge.msdk.foundation.same.a.I)) {
            this.mbridgeVideoView.setIVRewardEnable(i2, this.n, this.o);
            this.mbridgeVideoView.setDialogRole(getH5DialogRole());
        }
        this.S.setCampaign(this.s);
        this.S.addOrderViewData(this.K);
        this.S.setUnitID(this.d);
        this.S.setCloseDelayTime(getCloseBtnTime());
        this.S.setPlayCloseBtnTm(this.f.u());
        this.S.setVideoInteractiveType(this.f.D());
        this.S.setEndscreenType(this.f.m());
        this.S.setVideoSkipTime(i6);
        this.S.setShowingTransparent(this.g0);
        this.S.setJSFactory(this.z);
        this.z.getJSCommon().g(this.j);
        if (this.s.getPlayable_ads_without_video() == 2) {
            this.S.setNotifyListener(new com.mbridge.msdk.video.module.listener.impl.h(this.s, this.t, this.h, getInnerPlacementId(), this.d, new n(this, (b) null), this.f.A(), this.p));
            this.S.preLoadData(this.z);
            this.S.showPlayableView();
        } else {
            this.S.setNotifyListener(new com.mbridge.msdk.video.module.listener.impl.c(this.z, this.s, this.h, this.t, getInnerPlacementId(), this.d, new m(this.c, this.s), this.f.A(), this.p));
            this.S.preLoadData(this.z);
            this.mbridgeVideoView.preLoadData(this.z);
        }
        if (this.g0) {
            this.S.setMBridgeClickMiniCardViewTransparent();
        }
    }

    public void onBackPressed() {
        MBridgeContainerView mBridgeContainerView;
        MBridgeContainerView mBridgeContainerView2;
        MBridgeVideoView mBridgeVideoView;
        MBridgeVideoView mBridgeVideoView2;
        if (!this.g0 || (mBridgeVideoView2 = this.mbridgeVideoView) == null) {
            CampaignEx campaignEx = this.s;
            if (((campaignEx == null || campaignEx.getRewardTemplateMode() == null || this.s.getRewardTemplateMode().f() != 5002010) && !this.i0) || (mBridgeVideoView = this.mbridgeVideoView) == null) {
                if (!this.k0 || (mBridgeContainerView2 = this.S) == null) {
                    if (this.j0 && (mBridgeContainerView = this.S) != null) {
                        mBridgeContainerView.onEndcardBackPress();
                    }
                    if (getJSCommon().a()) {
                        if (getJSContainerModule() == null || !getJSContainerModule().miniCardShowing()) {
                            getActivityProxy().e();
                        }
                    } else if (canBackPress()) {
                        Activity activity = this.c;
                        if (activity != null && !this.p && !this.l0) {
                            this.l0 = true;
                            activity.onBackPressed();
                        }
                    } else {
                        o0.a(s0, "onBackPressed can't excute");
                    }
                } else {
                    mBridgeContainerView2.onPlayableBackPress();
                }
            } else if (mBridgeVideoView.isMiniCardShowing()) {
                MBridgeContainerView mBridgeContainerView3 = this.S;
                if (mBridgeContainerView3 != null) {
                    mBridgeContainerView3.onMiniEndcardBackPress();
                }
            } else {
                this.mbridgeVideoView.onBackPress();
            }
        } else {
            mBridgeVideoView2.notifyVideoClose();
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public void onCreate() {
        k();
        try {
            A();
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
        this.l0 = false;
        try {
            if (this.p) {
                CampaignEx campaignEx = this.s;
                if (campaignEx == null || !campaignEx.isDynamicView()) {
                    this.u = new com.mbridge.msdk.video.bt.module.orglistener.c(this.v, this.y);
                } else {
                    this.u = new com.mbridge.msdk.video.bt.module.orglistener.d(getContext(), this.k, this.f, this.s, this.u, getInnerPlacementId(), this.d);
                }
            } else {
                this.u = new com.mbridge.msdk.video.bt.module.orglistener.d(getContext(), this.k, this.f, this.s, this.u, getInnerPlacementId(), this.d);
            }
            registerErrorListener(new com.mbridge.msdk.video.bt.module.orglistener.e(this.M, this.u));
            a(this.f, this.s);
            setShowingTransparent();
            int layoutID = getLayoutID();
            if (!g0.a(layoutID)) {
                b("layoutID not found");
                return;
            }
            View inflate = this.O.inflate(layoutID, (ViewGroup) null);
            this.r = inflate;
            addView(inflate, getContentLayoutParams());
            x();
            if (!n()) {
                this.Q.onError("not found View IDS");
                Activity activity = this.c;
                if (activity != null) {
                    activity.finish();
                    return;
                }
                return;
            }
            this.P = true;
            p();
        } catch (Throwable th) {
            th.printStackTrace();
            b("onCreate error" + th);
        }
    }

    public void onDestroy() {
        if (!this.C) {
            this.C = true;
            super.onDestroy();
            try {
                if (com.mbridge.msdk.util.b.a()) {
                    setChinaDestroy();
                }
                MBridgeVideoView mBridgeVideoView = this.mbridgeVideoView;
                if (mBridgeVideoView != null) {
                    mBridgeVideoView.releasePlayer();
                }
                WindVaneWebView windVaneWebView = this.R;
                if (windVaneWebView != null) {
                    ViewGroup viewGroup = (ViewGroup) windVaneWebView.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeAllViews();
                    }
                    this.R.clearWebView();
                    this.R.release();
                }
                if (this.v != null) {
                    this.v = null;
                }
                this.T.removeCallbacks(this.W);
                this.T.removeCallbacks(this.a0);
                getJSCommon().release();
                if (this.k) {
                    com.mbridge.msdk.setting.h.b().g(this.d);
                }
                if (!this.c0) {
                    r();
                }
                if (!this.f0) {
                    s();
                }
                com.mbridge.msdk.mbsignalcommon.mraid.d dVar = this.m0;
                if (dVar != null) {
                    dVar.d();
                }
                if (this.n0 != null) {
                    o0.b("omsdk", "tc onDestroy");
                    this.n0.removeAllFriendlyObstructions();
                    this.n0.finish();
                    this.n0 = null;
                }
                if (!this.p) {
                    if (isLoadSuccess()) {
                        this.T.postDelayed(new g(), 100);
                    } else {
                        Activity activity = this.c;
                        if (activity != null) {
                            activity.finish();
                        }
                    }
                }
                if (!this.f0) {
                    s();
                }
                com.mbridge.msdk.video.bt.component.d.c().a(this.y);
            } catch (Throwable th) {
                o0.a(s0, th.getMessage());
            }
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void onPause() {
        super.onPause();
        this.e0 = true;
        try {
            getJSVideoModule().videoOperate(2);
            MBridgeContainerView mBridgeContainerView = this.S;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.setOnPause();
            }
            MBridgeVideoView mBridgeVideoView = this.mbridgeVideoView;
            if (mBridgeVideoView != null) {
                mBridgeVideoView.onActivityPause();
            }
        } catch (Throwable th) {
            o0.b(s0, th.getMessage(), th);
        }
    }

    public void onResume() {
        Activity activity;
        super.onResume();
        t();
        try {
            if (this.mbridgeVideoView != null && !o() && !this.mbridgeVideoView.isMiniCardShowing() && !com.mbridge.msdk.foundation.feedback.b.f) {
                this.mbridgeVideoView.setCover(false);
            }
            MBridgeVideoView mBridgeVideoView = this.mbridgeVideoView;
            if (mBridgeVideoView != null) {
                mBridgeVideoView.onActivityResume();
            }
            MBridgeContainerView mBridgeContainerView = this.S;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.setOnResume();
            }
            if (this.e0 && !o() && !com.mbridge.msdk.foundation.feedback.b.f) {
                getJSVideoModule().videoOperate(1);
            }
            Activity activity2 = this.c;
            if (activity2 != null) {
                t0.a(activity2.getWindow().getDecorView());
            }
            if (this.g0 && this.h0 && (activity = this.c) != null) {
                activity.finish();
            }
        } catch (Throwable th) {
            o0.b(s0, th.getMessage(), th);
        }
    }

    public void onStop() {
        super.onStop();
        MBridgeVideoView mBridgeVideoView = this.mbridgeVideoView;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.setCover(true);
            this.mbridgeVideoView.onActivityStop();
        }
    }

    public void preload() {
    }

    public void receiveSuccess() {
        o0.a(s0, "receiveSuccess ,start hybrid");
        this.T.removeCallbacks(this.a0);
        this.T.postDelayed(this.q0, 250);
    }

    public void registerErrorListener(k kVar) {
        this.Q = kVar;
    }

    public void setAdEvents(AdEvents adEvents) {
        this.p0 = adEvents;
        com.mbridge.msdk.video.signal.factory.b bVar = this.z;
        if (bVar != null && bVar.getJSCommon() != null) {
            this.z.getJSCommon().setAdEvents(adEvents);
        }
    }

    public void setAdSession(AdSession adSession) {
        this.n0 = adSession;
        com.mbridge.msdk.video.signal.factory.b bVar = this.z;
        if (!(bVar == null || bVar.getJSCommon() == null)) {
            this.z.getJSCommon().setAdSession(adSession);
        }
        MBridgeVideoView mBridgeVideoView = this.mbridgeVideoView;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.setAdSession(adSession);
        }
    }

    public void setCamPlayOrderCallback(com.mbridge.msdk.video.dynview.listener.a aVar, int i2) {
        this.w = aVar;
        this.x = i2;
    }

    public void setCampOrderViewData(List<CampaignEx> list, int i2) {
        if (list != null) {
            this.K = list;
        }
        this.L = i2;
    }

    public void setCampaign(CampaignEx campaignEx) {
        this.s = campaignEx;
        if (campaignEx != null) {
            com.mbridge.msdk.foundation.same.report.metrics.c a2 = com.mbridge.msdk.foundation.same.report.metrics.d.b().a(campaignEx.getCurrentLocalRid());
            this.M = a2;
            if (a2 == null) {
                this.M = new com.mbridge.msdk.foundation.same.report.metrics.c();
            }
            this.M.h(campaignEx.getCurrentLocalRid());
            this.M.a(campaignEx);
            if (TextUtils.isEmpty(campaignEx.getCampaignUnitId()) && !TextUtils.isEmpty(this.d)) {
                campaignEx.setCampaignUnitId(this.d);
            }
            AppletsModel appletsModel = AppletModelManager.getInstance().get(campaignEx);
            if (appletsModel != null) {
                this.r0 = appletsModel.isSupportWxScheme();
            }
            com.mbridge.msdk.foundation.feedback.b b2 = com.mbridge.msdk.foundation.feedback.b.b();
            b2.a(campaignEx.getCampaignUnitId() + "_1", campaignEx);
        }
    }

    public void setCampaignDownLoadTask(com.mbridge.msdk.videocommon.download.a aVar) {
        this.t = aVar;
    }

    public void setCampaignExpired(boolean z2) {
        try {
            CampaignEx campaignEx = this.s;
            if (campaignEx == null) {
                return;
            }
            if (z2) {
                campaignEx.setSpareOfferFlag(1);
                if (!com.mbridge.msdk.util.b.a()) {
                    com.mbridge.msdk.videocommon.setting.c cVar = this.f;
                    if (cVar == null) {
                        return;
                    }
                    if (cVar.A() == 1) {
                        this.s.setCbt(1);
                    } else {
                        this.s.setCbt(0);
                    }
                } else if (this.l) {
                    this.s.setCbt(0);
                } else {
                    com.mbridge.msdk.videocommon.setting.c cVar2 = this.f;
                    if (cVar2 == null) {
                        return;
                    }
                    if (cVar2.A() == 1) {
                        this.s.setCbt(1);
                    } else {
                        this.s.setCbt(0);
                    }
                }
            } else {
                campaignEx.setSpareOfferFlag(0);
                this.s.setCbt(0);
            }
        } catch (Exception e2) {
            o0.b(s0, e2.getMessage());
        }
    }

    public void setDeveloperExtraData(String str) {
        this.J = str;
    }

    public void setInstanceId(String str) {
        this.y = str;
    }

    public void setJSFactory(com.mbridge.msdk.video.signal.factory.b bVar) {
        this.z = bVar;
    }

    public void setMBridgeTempCallback(com.mbridge.msdk.video.bt.module.listener.b bVar) {
        this.v = bVar;
    }

    public void setMatchParent() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            return;
        }
        layoutParams.height = -1;
        layoutParams.width = -1;
    }

    public void setMediaPlayerUrl(String str) {
    }

    public void setNotchPadding(int i2, int i3, int i4, int i5, int i6) {
        this.D = i2;
        this.E = i3;
        this.F = i4;
        this.G = i5;
        this.H = i6;
        String a2 = b0.a(i2, i3, i4, i5, i6);
        this.I = a2;
        o0.b(s0, a2);
        if (getJSCommon() != null && !TextUtils.isEmpty(this.I)) {
            getJSCommon().a(this.I);
            if (this.R != null && !TextUtils.isEmpty(this.I)) {
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.R, "oncutoutfetched", Base64.encodeToString(this.I.getBytes(), 0));
            }
        }
        MBridgeVideoView mBridgeVideoView = this.mbridgeVideoView;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.setNotchPadding(i3, i4, i5, i6);
        }
        MBridgeContainerView mBridgeContainerView = this.S;
        if (mBridgeContainerView != null) {
            mBridgeContainerView.setNotchPadding(i2, i3, i4, i5, i6);
        }
    }

    public void setShowRewardListener(com.mbridge.msdk.video.bt.module.orglistener.h hVar) {
        this.u = hVar;
    }

    public void setShowingTransparent() {
        Activity activity;
        boolean isShowingTransparent = getIsShowingTransparent();
        this.g0 = isShowingTransparent;
        if (!isShowingTransparent) {
            int a2 = g0.a(getContext(), "mbridge_reward_theme", "style");
            if (g0.a(a2) && (activity = this.c) != null) {
                activity.setTheme(a2);
            }
        }
    }

    public void setVideoEvents(MediaEvents mediaEvents) {
        this.o0 = mediaEvents;
        com.mbridge.msdk.video.signal.factory.b bVar = this.z;
        if (!(bVar == null || bVar.getJSCommon() == null)) {
            this.z.getJSCommon().setVideoEvents(mediaEvents);
        }
        MBridgeVideoView mBridgeVideoView = this.mbridgeVideoView;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.setVideoEvents(mediaEvents);
        }
    }

    public void setWebViewFront(int i2) {
        this.V = i2;
    }

    public void superDefaultLoad(int i2, String str) {
        this.T.removeCallbacks(this.W);
        this.T.removeCallbacks(this.a0);
        this.Q.a(true);
        WindVaneWebView windVaneWebView = this.R;
        if (windVaneWebView != null) {
            windVaneWebView.setVisibility(8);
        }
    }

    private void A() {
        AppletsModel appletsModel;
        if (this.s != null) {
            try {
                appletsModel = AppletModelManager.getInstance().get(this.s);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
                appletsModel = null;
            }
            if (appletsModel != null) {
                try {
                    if (appletsModel.can(0)) {
                        appletsModel.setUserClick(false);
                        appletsModel.requestWxAppletsScheme(0, new l(this.s));
                    }
                } catch (Exception e3) {
                    appletsModel.clearRequestState();
                    if (MBridgeConstans.DEBUG) {
                        e3.printStackTrace();
                    }
                }
            }
        }
    }

    private void k() {
        if (this.f == null) {
            this.f = com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.d, this.k);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x004d A[Catch:{ Exception -> 0x0029 }] */
    /* JADX WARNING: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void l() {
        /*
            r5 = this;
            com.mbridge.msdk.foundation.same.report.metrics.e r0 = new com.mbridge.msdk.foundation.same.report.metrics.e     // Catch:{ Exception -> 0x0029 }
            r0.<init>()     // Catch:{ Exception -> 0x0029 }
            com.mbridge.msdk.video.module.MBridgeVideoView r1 = r5.mbridgeVideoView     // Catch:{ Exception -> 0x0029 }
            java.lang.String r2 = "notify_listener"
            if (r1 == 0) goto L_0x0041
            com.mbridge.msdk.video.module.listener.a r1 = r1.notifyListener     // Catch:{ Exception -> 0x0029 }
            if (r1 == 0) goto L_0x0041
            r1 = 1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)     // Catch:{ Exception -> 0x0029 }
            r0.a(r2, r3)     // Catch:{ Exception -> 0x0029 }
            com.mbridge.msdk.video.module.MBridgeVideoView r2 = r5.mbridgeVideoView     // Catch:{ Exception -> 0x0029 }
            com.mbridge.msdk.video.module.listener.a r2 = r2.notifyListener     // Catch:{ Exception -> 0x0029 }
            boolean r3 = r2 instanceof com.mbridge.msdk.video.module.listener.impl.n     // Catch:{ Exception -> 0x0029 }
            java.lang.String r4 = "listener_type"
            if (r3 == 0) goto L_0x002b
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ Exception -> 0x0029 }
            r0.a(r4, r1)     // Catch:{ Exception -> 0x0029 }
            goto L_0x0049
        L_0x0029:
            r0 = move-exception
            goto L_0x0053
        L_0x002b:
            boolean r1 = r2 instanceof com.mbridge.msdk.video.module.listener.impl.m     // Catch:{ Exception -> 0x0029 }
            if (r1 == 0) goto L_0x0038
            r1 = 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ Exception -> 0x0029 }
            r0.a(r4, r1)     // Catch:{ Exception -> 0x0029 }
            goto L_0x0049
        L_0x0038:
            r1 = 3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ Exception -> 0x0029 }
            r0.a(r4, r1)     // Catch:{ Exception -> 0x0029 }
            goto L_0x0049
        L_0x0041:
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ Exception -> 0x0029 }
            r0.a(r2, r1)     // Catch:{ Exception -> 0x0029 }
        L_0x0049:
            com.mbridge.msdk.foundation.same.report.metrics.c r1 = r5.M     // Catch:{ Exception -> 0x0029 }
            if (r1 == 0) goto L_0x005a
            java.lang.String r2 = "2000130"
            r1.a(r2, r0)     // Catch:{ Exception -> 0x0029 }
            goto L_0x005a
        L_0x0053:
            boolean r1 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r1 == 0) goto L_0x005a
            r0.printStackTrace()
        L_0x005a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.bt.module.MBTempContainer.l():void");
    }

    /* access modifiers changed from: private */
    public void m() {
        if (isLoadSuccess()) {
            this.c.runOnUiThread(new a());
        }
    }

    private void q() {
        AdSession adSession = this.n0;
        if (adSession != null) {
            try {
                MBridgeContainerView mBridgeContainerView = this.S;
                FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
                adSession.addFriendlyObstruction(mBridgeContainerView, friendlyObstructionPurpose, (String) null);
                View view = this.b0;
                if (view != null) {
                    this.n0.addFriendlyObstruction(view, friendlyObstructionPurpose, (String) null);
                }
                WindVaneWebView windVaneWebView = this.R;
                if (windVaneWebView != null) {
                    this.n0.addFriendlyObstruction(windVaneWebView, friendlyObstructionPurpose, (String) null);
                }
                this.mbridgeVideoView.setVideoEvents(this.o0);
                this.n0.start();
                if (this.p0 != null) {
                    VastProperties createVastPropertiesForNonSkippableMedia = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
                    o0.a("omsdk", "bt:   adEvents.loaded");
                    this.p0.loaded(createVastPropertiesForNonSkippableMedia);
                    this.p0.impressionOccurred();
                }
            } catch (Exception e2) {
                o0.a("omsdk", e2.getMessage());
            }
        }
    }

    private void r() {
        CampaignEx campaignEx;
        int i2;
        boolean z2 = true;
        try {
            this.c0 = true;
            CampaignEx campaignEx2 = this.s;
            if (campaignEx2 != null && campaignEx2.getPlayable_ads_without_video() == 2) {
                this.d0 = true;
            }
            MediaEvents mediaEvents = this.o0;
            if (mediaEvents != null && !this.d0) {
                mediaEvents.skipped();
                this.o0 = null;
            }
        } catch (Exception e2) {
            o0.a("omsdk", e2.getMessage());
        } catch (Throwable th) {
            o0.b(s0, th.getMessage(), th);
            return;
        }
        com.mbridge.msdk.video.bt.module.orglistener.h hVar = this.u;
        if (hVar != null) {
            if (this.k && ((i2 = this.m) == com.mbridge.msdk.foundation.same.a.H || i2 == com.mbridge.msdk.foundation.same.a.I)) {
                if (this.B != 1) {
                    z2 = false;
                }
                hVar.a(z2, this.A);
            }
            if (!this.d0) {
                this.h.a(0);
            }
            this.M.a(this.s);
            this.u.a(this.M, this.d0, this.h);
        }
        this.T.removeCallbacks(this.q0);
        if ((!this.k && !this.p) || ((campaignEx = this.s) != null && campaignEx.isDynamicView())) {
            u();
        }
        if (!this.p) {
            if (this.k) {
                com.mbridge.msdk.videocommon.a.b(MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.s);
            } else {
                com.mbridge.msdk.videocommon.a.b(94, this.s);
            }
        }
        MBridgeContainerView mBridgeContainerView = this.S;
        if (mBridgeContainerView != null) {
            mBridgeContainerView.release();
        }
    }

    private void s() {
        com.mbridge.msdk.foundation.same.report.h hVar = new com.mbridge.msdk.foundation.same.report.h(getContext());
        CampaignEx campaignEx = this.s;
        if (campaignEx != null) {
            hVar.b(campaignEx.getRequestId(), this.s.getRequestIdNotice(), this.s.getId(), this.d, com.mbridge.msdk.mbsignalcommon.mraid.c.b(this.s.getId()), this.s.isBidCampaign());
            com.mbridge.msdk.mbsignalcommon.mraid.c.a(this.s.getId());
            this.f0 = true;
        }
    }

    private void t() {
        Runnable runnable;
        int i2 = this.U;
        if (i2 == -3) {
            runnable = this.W;
        } else {
            runnable = i2 == -4 ? this.a0 : null;
        }
        if (runnable != null) {
            runnable.run();
            this.U = 0;
        }
    }

    private void u() {
        if (!this.d0) {
            return;
        }
        if (!com.mbridge.msdk.util.b.a() || !checkChinaSendToServerDiff(this.u)) {
            o0.a(s0, "sendToServerRewardInfo");
            com.mbridge.msdk.video.module.report.b.a(this.s, this.h, this.d, this.g, this.J);
        }
    }

    private void v() {
        getJSCommon().setAdEvents(this.p0);
        getJSCommon().setAdSession(this.n0);
        getJSCommon().setVideoEvents(this.o0);
        getJSCommon().g(this.j);
        getJSCommon().setUnitId(this.d);
        getJSCommon().setRewardUnitSetting(this.f);
        getJSCommon().a((a.C0256a) new o(this, (b) null));
        CampaignEx campaignEx = this.s;
        if (campaignEx == null) {
            return;
        }
        if (campaignEx.isMraid() || this.s.isActiveOm()) {
            com.mbridge.msdk.mbsignalcommon.mraid.d dVar = new com.mbridge.msdk.mbsignalcommon.mraid.d(getContext());
            this.m0 = dVar;
            dVar.c();
            this.m0.a();
            this.m0.a(new i());
        }
    }

    /* access modifiers changed from: private */
    public void w() {
        try {
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("temp_container", getWidth() + "x" + getHeight());
            if (this.R != null) {
                eVar.a("web_view", this.R.getWidth() + "x" + this.R.getHeight());
            }
            if (this.mbridgeVideoView != null) {
                eVar.a("mbridge_video_view", this.mbridgeVideoView.getWidth() + "x" + this.mbridgeVideoView.getHeight());
                if (this.mbridgeVideoView.mPlayerView != null) {
                    eVar.a("player_view", this.mbridgeVideoView.mPlayerView.getWidth() + "x" + this.mbridgeVideoView.mPlayerView.getHeight());
                }
            }
            com.mbridge.msdk.foundation.same.report.metrics.c cVar = this.M;
            if (cVar != null) {
                cVar.a("2000136", eVar);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    /* access modifiers changed from: private */
    public void y() {
        if (isLoadSuccess()) {
            this.c.runOnUiThread(new j());
        }
    }

    public boolean n() {
        this.R = findWindVaneWebView();
        MBridgeVideoView findMBridgeVideoView = findMBridgeVideoView();
        this.mbridgeVideoView = findMBridgeVideoView;
        findMBridgeVideoView.setVideoLayout(this.s);
        this.mbridgeVideoView.setIsIV(this.k);
        this.mbridgeVideoView.setUnitId(this.d);
        this.mbridgeVideoView.setCamPlayOrderCallback(this.w, this.K, this.x, this.L);
        if (this.p) {
            this.mbridgeVideoView.setNotchPadding(this.E, this.F, this.G, this.H);
        }
        MBridgeContainerView findMBridgeContainerView = findMBridgeContainerView();
        this.S = findMBridgeContainerView;
        if (this.p) {
            findMBridgeContainerView.setNotchPadding(this.D, this.E, this.F, this.G, this.H);
        }
        if (q0.a().a("i_l_s_t_r_i", false)) {
            this.mbridgeVideoView.setPlayerViewAttachListener(new d());
        }
        this.mbridgeVideoView.setIPlayVideoViewLayoutCallBack(new e());
        if (this.mbridgeVideoView == null || this.S == null || !initViews()) {
            return false;
        }
        return true;
    }

    public boolean o() {
        if (this.mbridgeVideoView == null) {
            return false;
        }
        if (com.mbridge.msdk.util.b.a()) {
            if (this.mbridgeVideoView.isShowingAlertView() || checkChinaShowingAlertViewState() || this.mbridgeVideoView.isRewardPopViewShowing()) {
                return true;
            }
            return false;
        } else if (this.mbridgeVideoView.isShowingAlertView() || this.mbridgeVideoView.isRewardPopViewShowing()) {
            return true;
        } else {
            return false;
        }
    }

    public void p() {
        ViewGroup viewGroup;
        List<CampaignEx> list;
        WindVaneWebView windVaneWebView = this.R;
        this.z = new com.mbridge.msdk.video.signal.factory.b(this.c, windVaneWebView, this.mbridgeVideoView, this.S, this.s, new o(this, (b) null));
        CampaignEx campaignEx = this.s;
        if (!(campaignEx == null || campaignEx.getDynamicTempCode() != 5 || (list = this.K) == null)) {
            this.z.a(list);
        }
        registerJsFactory(this.z);
        com.mbridge.msdk.foundation.feedback.b.b().a(C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.d, "_1"), (com.mbridge.msdk.foundation.feedback.a) new h());
        q();
        if (windVaneWebView != null) {
            ViewGroup viewGroup2 = (ViewGroup) this.r.findViewById(g0.a(getContext(), "mbridge_video_templete_webview_parent", "id"));
            windVaneWebView.setApiManagerJSFactory(this.z);
            if (windVaneWebView.getParent() != null) {
                defaultLoad(0, "preload template webview is null or load error");
                return;
            }
            if (windVaneWebView.getObject() instanceof com.mbridge.msdk.video.signal.impl.k) {
                v();
                getJSContainerModule().readyStatus(((com.mbridge.msdk.video.signal.impl.k) windVaneWebView.getObject()).v());
                z();
                ((com.mbridge.msdk.video.signal.impl.k) windVaneWebView.getObject()).m.onInitSuccess();
                if (this.p) {
                    getJSCommon().setWebViewFront(this.V);
                }
            }
            if (getJSCommon().b() == 1 && (viewGroup = (ViewGroup) this.r.findViewById(g0.a(getContext(), "mbridge_video_templete_webview_parent", "id"))) != null) {
                ((ViewGroup) this.r).removeView(viewGroup);
                ((ViewGroup) this.r).addView(viewGroup, 1);
            }
            viewGroup2.addView(windVaneWebView, new ViewGroup.LayoutParams(-1, -1));
            return;
        }
        defaultLoad(0, "preload template webview is null or load error");
    }

    public void x() {
        if (this.N) {
            setMatchParent();
        }
    }

    public void z() {
        int i2;
        int i3;
        try {
            if (this.R != null) {
                int i4 = getResources().getConfiguration().orientation;
                if (getIsShowingTransparent()) {
                    i3 = t0.i(getContext());
                    i2 = t0.h(getContext());
                    if (com.mbridge.msdk.foundation.tools.e.a(getContext())) {
                        int c2 = t0.c(getContext());
                        if (i4 == 2) {
                            i3 += c2;
                        } else {
                            i2 += c2;
                        }
                    }
                } else {
                    i3 = t0.g(getContext());
                    i2 = t0.f(getContext());
                }
                int b2 = this.s.getRewardTemplateMode().b();
                if (a(this.s) == 1) {
                    b2 = i4;
                }
                getJSNotifyProxy().a(i4, b2, i3, i2);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(com.mbridge.msdk.foundation.same.a.l, (double) t0.d(getContext()));
                try {
                    if (this.h != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("name", this.h.c());
                        jSONObject2.put("amount", this.h.a());
                        jSONObject2.put("id", this.i);
                        jSONObject.put("userId", this.g);
                        jSONObject.put(s.j, jSONObject2);
                        jSONObject.put("playVideoMute", this.j);
                        jSONObject.put("extra", this.J);
                    }
                } catch (JSONException e2) {
                    o0.a(s0, e2.getMessage());
                } catch (Exception e3) {
                    o0.a(s0, e3.getMessage());
                }
                String jSONObject3 = jSONObject.toString();
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("type", 2);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000133", this.s, eVar);
                getJSNotifyProxy().a((Object) jSONObject3);
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.R, "oncutoutfetched", Base64.encodeToString(this.I.getBytes(), 0));
                getJSCommon().b(true);
                if (com.mbridge.msdk.util.b.a()) {
                    setChinaCallBackStatus(this.R);
                }
                loadModuleDatas();
                this.T.postDelayed(this.W, 2000);
            }
        } catch (Exception e4) {
            if (MBridgeConstans.DEBUG) {
                e4.printStackTrace();
            }
        }
    }

    public void b(String str) {
        com.mbridge.msdk.video.bt.module.orglistener.h hVar = this.u;
        if (hVar != null) {
            hVar.a(this.M, str);
        }
        super.b(str);
    }

    private int a(int i2, int i3) {
        List<CampaignEx> list;
        if (i2 < 0 || (list = this.K) == null || list.size() == 0 || i3 <= 1) {
            return i2;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < i3 - 1; i5++) {
            if (this.K.get(i5) != null) {
                i4 += this.K.get(i5).getVideoLength();
            }
        }
        if (i2 > i4) {
            return i2 - i4;
        }
        return 0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0049 A[Catch:{ all -> 0x003a }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void b(int r4, java.lang.String r5) {
        /*
            r3 = this;
            java.lang.String r0 = "code="
            com.mbridge.msdk.foundation.entity.m r1 = new com.mbridge.msdk.foundation.entity.m     // Catch:{ all -> 0x003a }
            r1.<init>()     // Catch:{ all -> 0x003a }
            java.lang.String r2 = "2000037"
            r1.j(r2)     // Catch:{ all -> 0x003a }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x003a }
            r2.<init>(r0)     // Catch:{ all -> 0x003a }
            r2.append(r4)     // Catch:{ all -> 0x003a }
            java.lang.String r4 = ",desc="
            r2.append(r4)     // Catch:{ all -> 0x003a }
            r2.append(r5)     // Catch:{ all -> 0x003a }
            java.lang.String r4 = r2.toString()     // Catch:{ all -> 0x003a }
            r1.h(r4)     // Catch:{ all -> 0x003a }
            com.mbridge.msdk.foundation.entity.CampaignEx r4 = r3.s     // Catch:{ all -> 0x003a }
            java.lang.String r5 = ""
            if (r4 == 0) goto L_0x003c
            com.mbridge.msdk.foundation.entity.CampaignEx$c r4 = r4.getRewardTemplateMode()     // Catch:{ all -> 0x003a }
            if (r4 == 0) goto L_0x003c
            com.mbridge.msdk.foundation.entity.CampaignEx r4 = r3.s     // Catch:{ all -> 0x003a }
            com.mbridge.msdk.foundation.entity.CampaignEx$c r4 = r4.getRewardTemplateMode()     // Catch:{ all -> 0x003a }
            java.lang.String r4 = r4.e()     // Catch:{ all -> 0x003a }
            goto L_0x003d
        L_0x003a:
            r4 = move-exception
            goto L_0x0098
        L_0x003c:
            r4 = r5
        L_0x003d:
            r1.t(r4)     // Catch:{ all -> 0x003a }
            java.lang.String r4 = r3.d     // Catch:{ all -> 0x003a }
            r1.u(r4)     // Catch:{ all -> 0x003a }
            com.mbridge.msdk.foundation.entity.CampaignEx r4 = r3.s     // Catch:{ all -> 0x003a }
            if (r4 == 0) goto L_0x004d
            java.lang.String r5 = r4.getId()     // Catch:{ all -> 0x003a }
        L_0x004d:
            r1.b((java.lang.String) r5)     // Catch:{ all -> 0x003a }
            com.mbridge.msdk.foundation.entity.CampaignEx r4 = r3.s     // Catch:{ all -> 0x003a }
            if (r4 == 0) goto L_0x0067
            java.lang.String r4 = r4.getRequestId()     // Catch:{ all -> 0x003a }
            boolean r4 = android.text.TextUtils.isEmpty(r4)     // Catch:{ all -> 0x003a }
            if (r4 != 0) goto L_0x0067
            com.mbridge.msdk.foundation.entity.CampaignEx r4 = r3.s     // Catch:{ all -> 0x003a }
            java.lang.String r4 = r4.getRequestId()     // Catch:{ all -> 0x003a }
            r1.n(r4)     // Catch:{ all -> 0x003a }
        L_0x0067:
            com.mbridge.msdk.foundation.entity.CampaignEx r4 = r3.s     // Catch:{ all -> 0x003a }
            if (r4 == 0) goto L_0x007e
            java.lang.String r4 = r4.getRequestIdNotice()     // Catch:{ all -> 0x003a }
            boolean r4 = android.text.TextUtils.isEmpty(r4)     // Catch:{ all -> 0x003a }
            if (r4 != 0) goto L_0x007e
            com.mbridge.msdk.foundation.entity.CampaignEx r4 = r3.s     // Catch:{ all -> 0x003a }
            java.lang.String r4 = r4.getRequestIdNotice()     // Catch:{ all -> 0x003a }
            r1.o(r4)     // Catch:{ all -> 0x003a }
        L_0x007e:
            android.content.Context r4 = r3.getContext()     // Catch:{ all -> 0x003a }
            int r4 = com.mbridge.msdk.foundation.tools.k0.s(r4)     // Catch:{ all -> 0x003a }
            r1.c((int) r4)     // Catch:{ all -> 0x003a }
            android.content.Context r5 = r3.getContext()     // Catch:{ all -> 0x003a }
            java.lang.String r4 = com.mbridge.msdk.foundation.tools.k0.a((android.content.Context) r5, (int) r4)     // Catch:{ all -> 0x003a }
            r1.l(r4)     // Catch:{ all -> 0x003a }
            com.mbridge.msdk.foundation.same.report.o.i(r1)     // Catch:{ all -> 0x003a }
            goto L_0x00a1
        L_0x0098:
            java.lang.String r5 = s0
            java.lang.String r0 = r4.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r5, r0, r4)
        L_0x00a1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.bt.module.MBTempContainer.b(int, java.lang.String):void");
    }

    public class h implements com.mbridge.msdk.foundation.feedback.a {
        public h() {
        }

        public void a() {
            String str;
            MBTempContainer.this.onPause();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put("status", 1);
                }
                str = jSONObject.toString();
            } catch (Throwable th) {
                o0.b(MBTempContainer.s0, th.getMessage(), th);
                str = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBTempContainer.this.R, "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
        }

        public void close() {
            String str;
            MBTempContainer.this.onResume();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put("status", 2);
                }
                str = jSONObject.toString();
            } catch (Throwable th) {
                o0.b(MBTempContainer.s0, th.getMessage(), th);
                str = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBTempContainer.this.R, "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
        }

        public void a(String str) {
            String str2;
            MBTempContainer.this.onResume();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put("status", 2);
                }
                str2 = jSONObject.toString();
            } catch (Throwable th) {
                o0.b(MBTempContainer.s0, th.getMessage(), th);
                str2 = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBTempContainer.this.R, "onFeedbackAlertStatusNotify", Base64.encodeToString(str2.getBytes(), 2));
        }
    }

    public MBTempContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }
}
