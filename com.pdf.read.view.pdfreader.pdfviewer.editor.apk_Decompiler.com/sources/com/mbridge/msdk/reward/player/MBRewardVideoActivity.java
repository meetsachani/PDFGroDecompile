package com.mbridge.msdk.reward.player;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.ironsource.d9;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.mbridge.msdk.scheme.applet.AppletModelManager;
import com.mbridge.msdk.video.bt.module.MBTempContainer;
import com.mbridge.msdk.video.bt.module.MBridgeBTContainer;
import com.mbridge.msdk.video.bt.module.orglistener.h;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.signal.activity.AbstractJSActivity;
import com.mbridge.msdk.videocommon.a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class MBRewardVideoActivity extends AbstractJSActivity {
    public static String INTENT_EXTRADATA = "extraData";
    public static String INTENT_ISBID = "isBid";
    public static String INTENT_ISBIG_OFFER = "isBigOffer";
    public static String INTENT_ISIV = "isIV";
    public static String INTENT_IVREWARD_MODETYPE = "ivRewardMode";
    public static String INTENT_IVREWARD_VALUE = "ivRewardValue";
    public static String INTENT_IVREWARD_VALUETYPE = "ivRewardValueType";
    public static String INTENT_LOCAL_REQUEST_ID = "lRid";
    public static String INTENT_MUTE = "mute";
    public static String INTENT_REWARD = "reward";
    public static String INTENT_UNITID = "unitId";
    public static String INTENT_USERID = "userId";
    public static String SAVE_STATE_KEY_REPORT = "hasRelease";
    /* access modifiers changed from: private */
    public MBridgeBTContainer A;
    private WindVaneWebView B;
    private com.mbridge.msdk.video.bt.module.listener.a C;
    private String D;
    private String E;
    private boolean F;
    /* access modifiers changed from: private */
    public int G = 1;
    private int H = 0;
    /* access modifiers changed from: private */
    public int I = 0;
    /* access modifiers changed from: private */
    public int J = 0;
    /* access modifiers changed from: private */
    public int K = 0;
    /* access modifiers changed from: private */
    public int L = 0;
    /* access modifiers changed from: private */
    public int M = 0;
    private String N;
    /* access modifiers changed from: private */
    public com.mbridge.msdk.foundation.same.report.metrics.c O;
    private boolean P = false;
    private boolean Q;
    private AdSession R = null;
    private MediaEvents S = null;
    private AdEvents T = null;
    private long U = 0;
    private String V = "";
    private Boolean W = null;
    private int X = 0;
    private boolean Y = false;
    private boolean Z = false;
    private com.mbridge.msdk.video.dynview.listener.a a0 = new a();
    private com.mbridge.msdk.video.dynview.listener.d b0 = new b();
    private String f;
    private String g;
    private String h;
    private com.mbridge.msdk.videocommon.entity.c i;
    /* access modifiers changed from: private */
    public int j = 2;
    private boolean k = false;
    private boolean l = false;
    private int m;
    private int n;
    private int o;
    /* access modifiers changed from: private */
    public boolean p = false;
    private boolean q = false;
    /* access modifiers changed from: private */
    public h r;
    private com.mbridge.msdk.videocommon.setting.c s;
    private boolean t = false;
    private boolean u = false;
    private com.mbridge.msdk.videocommon.download.a v;
    /* access modifiers changed from: private */
    public CampaignEx w;
    private List<com.mbridge.msdk.videocommon.download.a> x;
    /* access modifiers changed from: private */
    public List<CampaignEx> y;
    /* access modifiers changed from: private */
    public MBTempContainer z;

    public class a implements com.mbridge.msdk.video.dynview.listener.a {
        public a() {
        }

        public void a(Map<String, Object> map) {
            if (map != null) {
                if (map.containsKey(CampaignEx.JSON_NATIVE_VIDEO_MUTE)) {
                    int unused = MBRewardVideoActivity.this.j = ((Integer) map.get(CampaignEx.JSON_NATIVE_VIDEO_MUTE)).intValue();
                }
                if (map.containsKey(d9.h.L)) {
                    int intValue = ((Integer) map.get(d9.h.L)).intValue();
                    if (MBRewardVideoActivity.this.y != null && MBRewardVideoActivity.this.y.size() > 0 && intValue >= 1) {
                        MBRewardVideoActivity mBRewardVideoActivity = MBRewardVideoActivity.this;
                        CampaignEx unused2 = mBRewardVideoActivity.w = (CampaignEx) mBRewardVideoActivity.y.get(intValue);
                        MBRewardVideoActivity.m(MBRewardVideoActivity.this);
                        int i = intValue - 1;
                        if (MBRewardVideoActivity.this.y.get(i) != null) {
                            MBRewardVideoActivity mBRewardVideoActivity2 = MBRewardVideoActivity.this;
                            MBRewardVideoActivity.b(mBRewardVideoActivity2, ((CampaignEx) mBRewardVideoActivity2.y.get(i)).getVideoLength());
                        }
                        MBRewardVideoActivity mBRewardVideoActivity3 = MBRewardVideoActivity.this;
                        MBRewardVideoActivity.this.w.setVideoCompleteTime(mBRewardVideoActivity3.a(mBRewardVideoActivity3.w.getVideoCompleteTime(), MBRewardVideoActivity.this.G));
                        MBRewardVideoActivity.this.w.setShowIndex(MBRewardVideoActivity.this.G);
                        MBRewardVideoActivity.this.w.setShowType(1);
                        MBRewardVideoActivity mBRewardVideoActivity4 = MBRewardVideoActivity.this;
                        mBRewardVideoActivity4.c(mBRewardVideoActivity4.w);
                    }
                }
            }
        }
    }

    public class d implements com.mbridge.msdk.foundation.feedback.a {
        public d() {
        }

        public void a() {
            MBRewardVideoActivity.this.onPause();
        }

        public void close() {
            MBRewardVideoActivity.this.onResume();
        }

        public void a(String str) {
            MBRewardVideoActivity.this.onResume();
        }
    }

    public static final class e implements Runnable {
        private final List<com.mbridge.msdk.videocommon.download.a> a;

        /* renamed from: b  reason: collision with root package name */
        private final String f5826b;
        private final String c;

        public e(List<com.mbridge.msdk.videocommon.download.a> list, String str, String str2) {
            this.a = list;
            this.f5826b = str;
            this.c = str2;
        }

        public void run() {
            try {
                List<com.mbridge.msdk.videocommon.download.a> list = this.a;
                if (list != null && list.size() > 0) {
                    for (com.mbridge.msdk.videocommon.download.a next : this.a) {
                        if (!(next == null || next.c() == null)) {
                            CampaignEx c2 = next.c();
                            try {
                                AppletModelManager.getInstance().remove(c2);
                            } catch (Exception e) {
                                if (MBridgeConstans.DEBUG) {
                                    o0.b("MBRewardVideoActivity", "AppletModelManager remove error", e);
                                }
                            }
                            com.mbridge.msdk.videocommon.download.b.getInstance().c(this.f5826b, c2.getRequestId() + c2.getId() + c2.getVideoUrlEncode());
                            if (c2.getRewardTemplateMode() != null) {
                                if (!TextUtils.isEmpty(c2.getRewardTemplateMode().e())) {
                                    com.mbridge.msdk.videocommon.a.e(this.f5826b + "_" + c2.getId() + "_" + this.c + "_" + c2.getRewardTemplateMode().e());
                                    com.mbridge.msdk.videocommon.a.b(c2.getAdType(), c2);
                                }
                                if (!TextUtils.isEmpty(c2.getCMPTEntryUrl())) {
                                    com.mbridge.msdk.videocommon.a.e(this.f5826b + "_" + this.c + "_" + c2.getCMPTEntryUrl());
                                }
                                com.mbridge.msdk.videocommon.cache.a.a().a(this.f5826b, c2);
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                o0.a("MBRewardVideoActivity", e2.getMessage());
            }
        }
    }

    public static final class f implements Runnable {
        private final List<com.mbridge.msdk.videocommon.download.a> a;

        /* renamed from: b  reason: collision with root package name */
        private final String f5827b;

        public f(String str, List<com.mbridge.msdk.videocommon.download.a> list) {
            this.a = list;
            this.f5827b = str;
        }

        public void run() {
            try {
                List<com.mbridge.msdk.videocommon.download.a> list = this.a;
                if (list != null && list.size() > 0) {
                    for (com.mbridge.msdk.videocommon.download.a next : this.a) {
                        if (!(next == null || next.c() == null)) {
                            com.mbridge.msdk.videocommon.cache.a.a().a(next.c(), this.f5827b);
                        }
                    }
                }
            } catch (Throwable th) {
                o0.b("MBRewardVideoActivity", th.getMessage());
            }
        }
    }

    public static /* synthetic */ int m(MBRewardVideoActivity mBRewardVideoActivity) {
        int i2 = mBRewardVideoActivity.G;
        mBRewardVideoActivity.G = i2 + 1;
        return i2;
    }

    public void changeHalfScreenPadding(int i2) {
        int i3;
        int i4;
        float f2;
        int i5;
        int f3;
        try {
            CampaignEx campaignEx = this.w;
            if (campaignEx != null && campaignEx.getAdSpaceT() == 2) {
                getWindow().getDecorView().setBackgroundColor(-1728053248);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.z.getLayoutParams();
                layoutParams.gravity = 17;
                if (this.w.getRewardTemplateMode().b() == 0) {
                    if (i2 == 2) {
                        i3 = (int) (((float) t0.f((Context) this)) * 0.6f);
                        i5 = t0.g((Context) this);
                    } else {
                        f3 = (int) (((float) t0.f((Context) this)) * 0.6f);
                        i4 = t0.g((Context) this);
                        f2 = ((float) i4) * 0.7f;
                        int i6 = (int) f2;
                        layoutParams.height = i3;
                        layoutParams.width = i6;
                        this.z.setLayoutParams(layoutParams);
                    }
                } else if (this.w.getRewardTemplateMode().b() == 2) {
                    i3 = (int) (((float) t0.f((Context) this)) * 0.6f);
                    i5 = t0.g((Context) this);
                } else {
                    f3 = (int) (((float) t0.f((Context) this)) * 0.6f);
                    i4 = t0.g((Context) this);
                    f2 = ((float) i4) * 0.7f;
                    int i62 = (int) f2;
                    layoutParams.height = i3;
                    layoutParams.width = i62;
                    this.z.setLayoutParams(layoutParams);
                }
                f2 = ((float) i5) * 0.6f;
                int i622 = (int) f2;
                layoutParams.height = i3;
                layoutParams.width = i622;
                this.z.setLayoutParams(layoutParams);
            }
        } catch (Throwable th) {
            o0.b("MBRewardVideoActivity", th.getMessage());
        }
    }

    public int findID(String str) {
        return g0.a(getApplicationContext(), str, "id");
    }

    public int findLayout(String str) {
        return g0.a(getApplicationContext(), str, TtmlNode.TAG_LAYOUT);
    }

    public void finish() {
        this.Y = true;
        com.mbridge.msdk.foundation.controller.c.m().b(0);
        MBTempContainer mBTempContainer = this.z;
        if (mBTempContainer != null) {
            mBTempContainer.onDestroy();
            this.z = null;
        }
        com.mbridge.msdk.foundation.feedback.b.b().d(this.f);
        if (this.R != null) {
            o0.b("omsdk", "mbrewardvideoac finish");
            this.R.removeAllFriendlyObstructions();
            this.R.finish();
            this.R = null;
        }
        MBridgeBTContainer mBridgeBTContainer = this.A;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onDestroy();
            this.A = null;
        }
        super.finish();
    }

    public void onBackPressed() {
        this.Z = true;
        super.onBackPressed();
        MBTempContainer mBTempContainer = this.z;
        if (mBTempContainer != null) {
            mBTempContainer.onBackPressed();
        }
        MBridgeBTContainer mBridgeBTContainer = this.A;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onBackPressed();
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.z != null) {
            changeHalfScreenPadding(configuration.orientation);
            this.z.onConfigurationChanged(configuration);
        }
        MBridgeBTContainer mBridgeBTContainer = this.A;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onConfigurationChanged(configuration);
        }
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onCreate(android.os.Bundle r14) {
        /*
            r13 = this;
            java.lang.String r0 = "_"
            java.lang.String r1 = ""
            java.lang.String r2 = "anim"
            java.lang.String r3 = "进入 show，大模板 "
            super.onCreate(r14)
            r4 = 1
            com.mbridge.msdk.MBridgeConstans.isRewardActivityShowing = r4
            com.mbridge.msdk.foundation.controller.c r5 = com.mbridge.msdk.foundation.controller.c.m()
            r5.a((android.content.Context) r13)
            long r5 = android.os.SystemClock.elapsedRealtime()
            r13.U = r5
            java.lang.String r5 = r13.V
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 == 0) goto L_0x0026
            java.lang.String r5 = "onCreate"
            goto L_0x0033
        L_0x0026:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = r13.V
            java.lang.String r7 = "_onCreate"
            java.lang.String r5 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO0oO(r5, r6, r7)
        L_0x0033:
            r13.V = r5
            android.content.Intent r5 = r13.getIntent()     // Catch:{ all -> 0x00a8 }
            java.lang.String r6 = INTENT_UNITID     // Catch:{ all -> 0x00a8 }
            java.lang.String r6 = r5.getStringExtra(r6)     // Catch:{ all -> 0x00a8 }
            r13.f = r6     // Catch:{ all -> 0x00a8 }
            java.lang.String r6 = com.mbridge.msdk.MBridgeConstans.PLACEMENT_ID     // Catch:{ all -> 0x00a8 }
            java.lang.String r6 = r5.getStringExtra(r6)     // Catch:{ all -> 0x00a8 }
            r13.g = r6     // Catch:{ all -> 0x00a8 }
            java.lang.String r6 = INTENT_REWARD     // Catch:{ all -> 0x00a8 }
            java.lang.String r6 = r5.getStringExtra(r6)     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.videocommon.entity.c r6 = com.mbridge.msdk.videocommon.entity.c.a((java.lang.String) r6)     // Catch:{ all -> 0x00a8 }
            r13.i = r6     // Catch:{ all -> 0x00a8 }
            java.lang.String r6 = INTENT_USERID     // Catch:{ all -> 0x00a8 }
            java.lang.String r6 = r5.getStringExtra(r6)     // Catch:{ all -> 0x00a8 }
            r13.h = r6     // Catch:{ all -> 0x00a8 }
            java.lang.String r6 = INTENT_MUTE     // Catch:{ all -> 0x00a8 }
            r7 = 2
            int r6 = r5.getIntExtra(r6, r7)     // Catch:{ all -> 0x00a8 }
            r13.j = r6     // Catch:{ all -> 0x00a8 }
            java.lang.String r6 = INTENT_ISIV     // Catch:{ all -> 0x00a8 }
            r7 = 0
            boolean r6 = r5.getBooleanExtra(r6, r7)     // Catch:{ all -> 0x00a8 }
            r13.k = r6     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.foundation.controller.c r6 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ all -> 0x00a8 }
            boolean r8 = r13.k     // Catch:{ all -> 0x00a8 }
            r9 = 94
            r10 = 287(0x11f, float:4.02E-43)
            if (r8 == 0) goto L_0x007d
            r8 = r10
            goto L_0x007e
        L_0x007d:
            r8 = r9
        L_0x007e:
            r6.b((int) r8)     // Catch:{ all -> 0x00a8 }
            java.lang.String r6 = INTENT_ISBID     // Catch:{ all -> 0x00a8 }
            boolean r6 = r5.getBooleanExtra(r6, r7)     // Catch:{ all -> 0x00a8 }
            r13.l = r6     // Catch:{ all -> 0x00a8 }
            java.lang.String r6 = INTENT_EXTRADATA     // Catch:{ all -> 0x00a8 }
            java.lang.String r6 = r5.getStringExtra(r6)     // Catch:{ all -> 0x00a8 }
            r13.E = r6     // Catch:{ all -> 0x00a8 }
            java.lang.String r6 = "is_refactor"
            boolean r6 = r5.getBooleanExtra(r6, r7)     // Catch:{ all -> 0x00a8 }
            r13.P = r6     // Catch:{ all -> 0x00a8 }
            if (r6 == 0) goto L_0x00ab
            java.util.Map<java.lang.String, com.mbridge.msdk.video.bt.module.orglistener.h> r6 = com.mbridge.msdk.newreward.function.common.MBridgeGlobalCommon.showRewardListenerMap     // Catch:{ all -> 0x00a8 }
            java.lang.String r8 = r13.f     // Catch:{ all -> 0x00a8 }
            java.lang.Object r6 = r6.get(r8)     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.video.bt.module.orglistener.h r6 = (com.mbridge.msdk.video.bt.module.orglistener.h) r6     // Catch:{ all -> 0x00a8 }
            r13.r = r6     // Catch:{ all -> 0x00a8 }
            goto L_0x00b7
        L_0x00a8:
            r14 = move-exception
            goto L_0x03b2
        L_0x00ab:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mbridge.msdk.reward.controller.a$i> r6 = com.mbridge.msdk.reward.controller.a.f0     // Catch:{ all -> 0x00a8 }
            java.lang.String r8 = r13.f     // Catch:{ all -> 0x00a8 }
            java.lang.Object r6 = r6.get(r8)     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.video.bt.module.orglistener.h r6 = (com.mbridge.msdk.video.bt.module.orglistener.h) r6     // Catch:{ all -> 0x00a8 }
            r13.r = r6     // Catch:{ all -> 0x00a8 }
        L_0x00b7:
            boolean r6 = r13.k     // Catch:{ all -> 0x00a8 }
            if (r6 == 0) goto L_0x00d3
            java.lang.String r6 = INTENT_IVREWARD_MODETYPE     // Catch:{ all -> 0x00a8 }
            int r6 = r5.getIntExtra(r6, r7)     // Catch:{ all -> 0x00a8 }
            r13.m = r6     // Catch:{ all -> 0x00a8 }
            java.lang.String r6 = INTENT_IVREWARD_VALUETYPE     // Catch:{ all -> 0x00a8 }
            int r6 = r5.getIntExtra(r6, r7)     // Catch:{ all -> 0x00a8 }
            r13.n = r6     // Catch:{ all -> 0x00a8 }
            java.lang.String r6 = INTENT_IVREWARD_VALUE     // Catch:{ all -> 0x00a8 }
            int r6 = r5.getIntExtra(r6, r7)     // Catch:{ all -> 0x00a8 }
            r13.o = r6     // Catch:{ all -> 0x00a8 }
        L_0x00d3:
            java.lang.String r6 = INTENT_ISBIG_OFFER     // Catch:{ all -> 0x00a8 }
            boolean r5 = r5.getBooleanExtra(r6, r7)     // Catch:{ all -> 0x00a8 }
            r13.p = r5     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.videocommon.download.b r5 = com.mbridge.msdk.videocommon.download.b.getInstance()     // Catch:{ all -> 0x00a8 }
            java.lang.String r6 = r13.f     // Catch:{ all -> 0x00a8 }
            java.util.concurrent.CopyOnWriteArrayList r5 = r5.a((java.lang.String) r6)     // Catch:{ all -> 0x00a8 }
            r13.x = r5     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.videocommon.download.b r5 = com.mbridge.msdk.videocommon.download.b.getInstance()     // Catch:{ all -> 0x00a8 }
            java.lang.String r6 = r13.f     // Catch:{ all -> 0x00a8 }
            java.util.concurrent.CopyOnWriteArrayList r5 = r5.b((java.lang.String) r6)     // Catch:{ all -> 0x00a8 }
            r13.y = r5     // Catch:{ all -> 0x00a8 }
            java.lang.String r5 = "mbridge_more_offer_activity"
            int r5 = r13.findLayout(r5)     // Catch:{ all -> 0x00a8 }
            boolean r6 = com.mbridge.msdk.foundation.tools.g0.a((int) r5)     // Catch:{ all -> 0x00a8 }
            if (r6 != 0) goto L_0x0105
            java.lang.String r14 = "no mbridge_more_offer_activity layout"
            r13.b((java.lang.String) r14)     // Catch:{ all -> 0x00a8 }
            return
        L_0x0105:
            r13.setContentView(r5)     // Catch:{ all -> 0x00a8 }
            java.lang.String r5 = r13.f     // Catch:{ all -> 0x00a8 }
            boolean r5 = android.text.TextUtils.isEmpty(r5)     // Catch:{ all -> 0x00a8 }
            java.lang.String r6 = "data empty error"
            if (r5 == 0) goto L_0x0116
            r13.b((java.lang.String) r6)     // Catch:{ all -> 0x00a8 }
            return
        L_0x0116:
            com.mbridge.msdk.video.signal.factory.b r5 = new com.mbridge.msdk.video.signal.factory.b     // Catch:{ all -> 0x00a8 }
            r5.<init>(r13)     // Catch:{ all -> 0x00a8 }
            r13.jsFactory = r5     // Catch:{ all -> 0x00a8 }
            r13.registerJsFactory(r5)     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.video.bt.module.orglistener.h r5 = r13.r     // Catch:{ all -> 0x00a8 }
            if (r5 != 0) goto L_0x012a
            java.lang.String r14 = "showRewardListener is null"
            r13.b((java.lang.String) r14)     // Catch:{ all -> 0x00a8 }
            return
        L_0x012a:
            int r5 = r5.hashCode()     // Catch:{ all -> 0x00a8 }
            r13.X = r5     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.reward.adapter.RewardUnitCacheManager r5 = com.mbridge.msdk.reward.adapter.RewardUnitCacheManager.getInstance()     // Catch:{ all -> 0x00a8 }
            java.lang.String r8 = r13.g     // Catch:{ all -> 0x00a8 }
            java.lang.String r11 = r13.f     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.videocommon.setting.c r5 = r5.get(r8, r11)     // Catch:{ all -> 0x00a8 }
            r13.s = r5     // Catch:{ all -> 0x00a8 }
            if (r5 != 0) goto L_0x016c
            com.mbridge.msdk.videocommon.setting.b r5 = com.mbridge.msdk.videocommon.setting.b.b()     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.foundation.controller.c r8 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ all -> 0x00a8 }
            java.lang.String r8 = r8.b()     // Catch:{ all -> 0x00a8 }
            java.lang.String r11 = r13.f     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.videocommon.setting.c r5 = r5.c(r8, r11)     // Catch:{ all -> 0x00a8 }
            r13.s = r5     // Catch:{ all -> 0x00a8 }
            if (r5 != 0) goto L_0x016c
            com.mbridge.msdk.videocommon.setting.b r5 = com.mbridge.msdk.videocommon.setting.b.b()     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.foundation.controller.c r8 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ all -> 0x00a8 }
            java.lang.String r8 = r8.b()     // Catch:{ all -> 0x00a8 }
            java.lang.String r11 = r13.f     // Catch:{ all -> 0x00a8 }
            boolean r12 = r13.k     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.videocommon.setting.c r5 = r5.a((java.lang.String) r8, (java.lang.String) r11, (boolean) r12)     // Catch:{ all -> 0x00a8 }
            r13.s = r5     // Catch:{ all -> 0x00a8 }
        L_0x016c:
            com.mbridge.msdk.videocommon.setting.c r5 = r13.s     // Catch:{ all -> 0x00a8 }
            if (r5 == 0) goto L_0x0184
            com.mbridge.msdk.videocommon.entity.c r8 = r13.i     // Catch:{ all -> 0x00a8 }
            int r5 = r5.d()     // Catch:{ all -> 0x00a8 }
            r8.a((int) r5)     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.videocommon.entity.c r5 = r13.i     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.videocommon.setting.c r8 = r13.s     // Catch:{ all -> 0x00a8 }
            java.lang.String r8 = r8.s()     // Catch:{ all -> 0x00a8 }
            r5.b(r8)     // Catch:{ all -> 0x00a8 }
        L_0x0184:
            com.mbridge.msdk.videocommon.entity.c r5 = r13.i     // Catch:{ all -> 0x00a8 }
            if (r5 == 0) goto L_0x0193
            int r5 = r5.a()     // Catch:{ all -> 0x00a8 }
            if (r5 > 0) goto L_0x0193
            com.mbridge.msdk.videocommon.entity.c r5 = r13.i     // Catch:{ all -> 0x00a8 }
            r5.a((int) r4)     // Catch:{ all -> 0x00a8 }
        L_0x0193:
            java.lang.String r5 = "mbridge_reward_activity_open"
            int r5 = com.mbridge.msdk.foundation.tools.g0.a(r13, r5, r2)     // Catch:{ all -> 0x00a8 }
            java.lang.String r8 = "mbridge_reward_activity_stay"
            int r2 = com.mbridge.msdk.foundation.tools.g0.a(r13, r8, r2)     // Catch:{ all -> 0x00a8 }
            boolean r8 = com.mbridge.msdk.foundation.tools.g0.a((int) r5)     // Catch:{ all -> 0x00a8 }
            if (r8 == 0) goto L_0x01ae
            boolean r8 = com.mbridge.msdk.foundation.tools.g0.a((int) r2)     // Catch:{ all -> 0x00a8 }
            if (r8 == 0) goto L_0x01ae
            r13.overridePendingTransition(r5, r2)     // Catch:{ all -> 0x00a8 }
        L_0x01ae:
            if (r14 == 0) goto L_0x01bd
            java.lang.String r2 = SAVE_STATE_KEY_REPORT     // Catch:{ Exception -> 0x01b9 }
            boolean r14 = r14.getBoolean(r2)     // Catch:{ Exception -> 0x01b9 }
            r13.u = r14     // Catch:{ Exception -> 0x01b9 }
            goto L_0x01bd
        L_0x01b9:
            r14 = move-exception
            r14.printStackTrace()     // Catch:{ all -> 0x00a8 }
        L_0x01bd:
            java.lang.String r14 = "DynamicViewCampaignResourceDownloader"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x00a8 }
            r2.<init>(r3)     // Catch:{ all -> 0x00a8 }
            boolean r3 = r13.p     // Catch:{ all -> 0x00a8 }
            r2.append(r3)     // Catch:{ all -> 0x00a8 }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r14, (java.lang.String) r2)     // Catch:{ all -> 0x00a8 }
            boolean r14 = r13.p     // Catch:{ all -> 0x00a8 }
            if (r14 != 0) goto L_0x025f
            java.util.List<com.mbridge.msdk.videocommon.download.a> r14 = r13.x     // Catch:{ all -> 0x00a8 }
            if (r14 == 0) goto L_0x01e8
            int r14 = r14.size()     // Catch:{ all -> 0x00a8 }
            if (r14 <= 0) goto L_0x01e8
            java.util.List<com.mbridge.msdk.videocommon.download.a> r14 = r13.x     // Catch:{ all -> 0x00a8 }
            java.lang.Object r14 = r14.get(r7)     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.videocommon.download.a r14 = (com.mbridge.msdk.videocommon.download.a) r14     // Catch:{ all -> 0x00a8 }
            r13.v = r14     // Catch:{ all -> 0x00a8 }
        L_0x01e8:
            com.mbridge.msdk.videocommon.download.a r14 = r13.v     // Catch:{ all -> 0x00a8 }
            if (r14 == 0) goto L_0x022f
            com.mbridge.msdk.foundation.entity.CampaignEx r14 = r14.c()     // Catch:{ all -> 0x00a8 }
            r13.w = r14     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.videocommon.download.a r14 = r13.v     // Catch:{ all -> 0x00a8 }
            r14.b((boolean) r4)     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.videocommon.download.a r14 = r13.v     // Catch:{ all -> 0x00a8 }
            r14.d((boolean) r7)     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.foundation.entity.CampaignEx r14 = r13.w     // Catch:{ all -> 0x00a8 }
            if (r14 == 0) goto L_0x022f
            java.lang.String r14 = r14.getCurrentLocalRid()     // Catch:{ all -> 0x00a8 }
            r13.N = r14     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.foundation.entity.CampaignEx r14 = r13.w     // Catch:{ all -> 0x00a8 }
            r14.setShowIndex(r4)     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.foundation.entity.CampaignEx r14 = r13.w     // Catch:{ all -> 0x00a8 }
            r14.setShowType(r4)     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.foundation.entity.CampaignEx r14 = r13.w     // Catch:{ all -> 0x00a8 }
            java.lang.String r14 = r14.getEcppv()     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.reward.controller.a.b0 = r14     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.foundation.controller.c r14 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ all -> 0x00a8 }
            android.content.Context r14 = r14.d()     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r13.w     // Catch:{ all -> 0x00a8 }
            int r0 = r0.getMaitve()     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = r13.w     // Catch:{ all -> 0x00a8 }
            java.lang.String r1 = r1.getMaitve_src()     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.click.c.a((android.content.Context) r14, (int) r0, (java.lang.String) r1)     // Catch:{ all -> 0x00a8 }
        L_0x022f:
            com.mbridge.msdk.videocommon.download.a r14 = r13.v     // Catch:{ all -> 0x00a8 }
            if (r14 == 0) goto L_0x025b
            com.mbridge.msdk.foundation.entity.CampaignEx r14 = r13.w     // Catch:{ all -> 0x00a8 }
            if (r14 == 0) goto L_0x025b
            com.mbridge.msdk.videocommon.entity.c r14 = r13.i     // Catch:{ all -> 0x00a8 }
            if (r14 != 0) goto L_0x023c
            goto L_0x025b
        L_0x023c:
            java.util.ArrayList r14 = new java.util.ArrayList     // Catch:{ all -> 0x00a8 }
            r14.<init>()     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r13.w     // Catch:{ all -> 0x00a8 }
            r14.add(r0)     // Catch:{ all -> 0x00a8 }
            r13.a((java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx>) r14)     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.foundation.entity.CampaignEx r14 = r13.w     // Catch:{ all -> 0x00a8 }
            r13.b((com.mbridge.msdk.foundation.entity.CampaignEx) r14)     // Catch:{ all -> 0x00a8 }
            r13.j()     // Catch:{ all -> 0x00a8 }
            boolean r14 = com.mbridge.msdk.util.b.a()     // Catch:{ all -> 0x00a8 }
            if (r14 != 0) goto L_0x025a
            r13.e()     // Catch:{ all -> 0x00a8 }
        L_0x025a:
            return
        L_0x025b:
            r13.b((java.lang.String) r6)     // Catch:{ all -> 0x00a8 }
            return
        L_0x025f:
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r14 = r13.y     // Catch:{ all -> 0x00a8 }
            r13.a((java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx>) r14)     // Catch:{ all -> 0x00a8 }
            r13.D = r1     // Catch:{ all -> 0x00a8 }
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r14 = r13.y     // Catch:{ all -> 0x00a8 }
            if (r14 == 0) goto L_0x02a4
            int r14 = r14.size()     // Catch:{ all -> 0x00a8 }
            if (r14 <= 0) goto L_0x02a4
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r14 = r13.y     // Catch:{ all -> 0x00a8 }
            java.lang.Object r14 = r14.get(r7)     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.foundation.entity.CampaignEx r14 = (com.mbridge.msdk.foundation.entity.CampaignEx) r14     // Catch:{ all -> 0x00a8 }
            r13.b((com.mbridge.msdk.foundation.entity.CampaignEx) r14)     // Catch:{ all -> 0x00a8 }
            java.lang.String r1 = r14.getCMPTEntryUrl()     // Catch:{ all -> 0x00a8 }
            java.lang.String r2 = r14.getRequestId()     // Catch:{ all -> 0x00a8 }
            r13.D = r2     // Catch:{ all -> 0x00a8 }
            java.lang.String r2 = r14.getCurrentLocalRid()     // Catch:{ all -> 0x00a8 }
            r13.N = r2     // Catch:{ all -> 0x00a8 }
            java.lang.String r2 = r14.getEcppv()     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.reward.controller.a.b0 = r2     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.foundation.controller.c r2 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ all -> 0x00a8 }
            android.content.Context r2 = r2.d()     // Catch:{ all -> 0x00a8 }
            int r3 = r14.getMaitve()     // Catch:{ all -> 0x00a8 }
            java.lang.String r14 = r14.getMaitve_src()     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.click.c.a((android.content.Context) r2, (int) r3, (java.lang.String) r14)     // Catch:{ all -> 0x00a8 }
        L_0x02a4:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ all -> 0x00a8 }
            r14.<init>()     // Catch:{ all -> 0x00a8 }
            java.lang.String r2 = r13.f     // Catch:{ all -> 0x00a8 }
            r14.append(r2)     // Catch:{ all -> 0x00a8 }
            r14.append(r0)     // Catch:{ all -> 0x00a8 }
            java.lang.String r2 = r13.D     // Catch:{ all -> 0x00a8 }
            r14.append(r2)     // Catch:{ all -> 0x00a8 }
            r14.append(r0)     // Catch:{ all -> 0x00a8 }
            r14.append(r1)     // Catch:{ all -> 0x00a8 }
            java.lang.String r14 = r14.toString()     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView r14 = r13.a((java.lang.String) r14)     // Catch:{ all -> 0x00a8 }
            r13.B = r14     // Catch:{ all -> 0x00a8 }
            if (r14 != 0) goto L_0x0371
            com.mbridge.msdk.videocommon.download.a r14 = r13.v     // Catch:{ all -> 0x00a8 }
            if (r14 != 0) goto L_0x02e0
            java.util.List<com.mbridge.msdk.videocommon.download.a> r14 = r13.x     // Catch:{ all -> 0x00a8 }
            if (r14 == 0) goto L_0x02e0
            int r14 = r14.size()     // Catch:{ all -> 0x00a8 }
            if (r14 <= 0) goto L_0x02e0
            java.util.List<com.mbridge.msdk.videocommon.download.a> r14 = r13.x     // Catch:{ all -> 0x00a8 }
            java.lang.Object r14 = r14.get(r7)     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.videocommon.download.a r14 = (com.mbridge.msdk.videocommon.download.a) r14     // Catch:{ all -> 0x00a8 }
            r13.v = r14     // Catch:{ all -> 0x00a8 }
        L_0x02e0:
            com.mbridge.msdk.videocommon.download.a r14 = r13.v     // Catch:{ all -> 0x00a8 }
            if (r14 != 0) goto L_0x02f7
            com.mbridge.msdk.videocommon.download.b r14 = com.mbridge.msdk.videocommon.download.b.getInstance()     // Catch:{ all -> 0x00a8 }
            boolean r0 = r13.k     // Catch:{ all -> 0x00a8 }
            if (r0 == 0) goto L_0x02ed
            r9 = r10
        L_0x02ed:
            java.lang.String r0 = r13.f     // Catch:{ all -> 0x00a8 }
            boolean r1 = r13.l     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.videocommon.download.a r14 = r14.a((int) r9, (java.lang.String) r0, (boolean) r1)     // Catch:{ all -> 0x00a8 }
            r13.v = r14     // Catch:{ all -> 0x00a8 }
        L_0x02f7:
            com.mbridge.msdk.videocommon.download.a r14 = r13.v     // Catch:{ all -> 0x00a8 }
            if (r14 == 0) goto L_0x030b
            com.mbridge.msdk.foundation.entity.CampaignEx r14 = r14.c()     // Catch:{ all -> 0x00a8 }
            r13.w = r14     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.videocommon.download.a r14 = r13.v     // Catch:{ all -> 0x00a8 }
            r14.b((boolean) r4)     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.videocommon.download.a r14 = r13.v     // Catch:{ all -> 0x00a8 }
            r14.d((boolean) r7)     // Catch:{ all -> 0x00a8 }
        L_0x030b:
            com.mbridge.msdk.videocommon.download.a r14 = r13.v     // Catch:{ all -> 0x00a8 }
            if (r14 == 0) goto L_0x036d
            com.mbridge.msdk.foundation.entity.CampaignEx r14 = r13.w     // Catch:{ all -> 0x00a8 }
            if (r14 == 0) goto L_0x036d
            com.mbridge.msdk.videocommon.entity.c r14 = r13.i     // Catch:{ all -> 0x00a8 }
            if (r14 != 0) goto L_0x0318
            goto L_0x036d
        L_0x0318:
            r13.p = r7     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.videocommon.cache.a r14 = com.mbridge.msdk.videocommon.cache.a.a()     // Catch:{ all -> 0x00a8 }
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r0 = r13.y     // Catch:{ all -> 0x00a8 }
            java.util.List r14 = r14.a((java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx>) r0)     // Catch:{ all -> 0x00a8 }
            java.lang.String r0 = "no available campaign"
            if (r14 != 0) goto L_0x032c
            r13.b((java.lang.String) r0)     // Catch:{ all -> 0x00a8 }
            return
        L_0x032c:
            int r1 = r14.size()     // Catch:{ all -> 0x00a8 }
            if (r1 != 0) goto L_0x0336
            r13.b((java.lang.String) r0)     // Catch:{ all -> 0x00a8 }
            return
        L_0x0336:
            java.lang.Object r0 = r14.get(r7)     // Catch:{ all -> 0x00a8 }
            if (r0 == 0) goto L_0x0369
            java.lang.Object r0 = r14.get(r7)     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = (com.mbridge.msdk.foundation.entity.CampaignEx) r0     // Catch:{ all -> 0x00a8 }
            boolean r0 = r0.isDynamicView()     // Catch:{ all -> 0x00a8 }
            if (r0 == 0) goto L_0x0369
            if (r1 != r4) goto L_0x0365
            java.lang.Object r14 = r14.get(r7)     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.foundation.entity.CampaignEx r14 = (com.mbridge.msdk.foundation.entity.CampaignEx) r14     // Catch:{ all -> 0x00a8 }
            r13.w = r14     // Catch:{ all -> 0x00a8 }
            if (r14 == 0) goto L_0x035f
            java.lang.String r14 = r14.getCurrentLocalRid()     // Catch:{ all -> 0x00a8 }
            r13.N = r14     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.foundation.entity.CampaignEx r14 = r13.w     // Catch:{ all -> 0x00a8 }
            r14.setCampaignIsFiltered(r4)     // Catch:{ all -> 0x00a8 }
        L_0x035f:
            com.mbridge.msdk.foundation.entity.CampaignEx r14 = r13.w     // Catch:{ all -> 0x00a8 }
            r13.c((com.mbridge.msdk.foundation.entity.CampaignEx) r14)     // Catch:{ all -> 0x00a8 }
            goto L_0x03a8
        L_0x0365:
            r13.b((java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx>) r14)     // Catch:{ all -> 0x00a8 }
            goto L_0x03a8
        L_0x0369:
            r13.j()     // Catch:{ all -> 0x00a8 }
            goto L_0x03a8
        L_0x036d:
            r13.b((java.lang.String) r6)     // Catch:{ all -> 0x00a8 }
            return
        L_0x0371:
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r14 = r13.y     // Catch:{ all -> 0x00a8 }
            java.lang.Object r14 = r14.get(r7)     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.foundation.entity.CampaignEx r14 = (com.mbridge.msdk.foundation.entity.CampaignEx) r14     // Catch:{ all -> 0x00a8 }
            r13.b((com.mbridge.msdk.foundation.entity.CampaignEx) r14)     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView r14 = r13.B     // Catch:{ all -> 0x00a8 }
            if (r14 == 0) goto L_0x03a5
            java.lang.Object r14 = r14.getObject()     // Catch:{ Exception -> 0x039b }
            com.mbridge.msdk.video.signal.impl.k r14 = (com.mbridge.msdk.video.signal.impl.k) r14     // Catch:{ Exception -> 0x039b }
            com.iab.omid.library.mmadbridge.adsession.AdEvents r0 = r13.T     // Catch:{ Exception -> 0x039b }
            r14.setAdEvents(r0)     // Catch:{ Exception -> 0x039b }
            com.iab.omid.library.mmadbridge.adsession.AdSession r0 = r13.R     // Catch:{ Exception -> 0x039b }
            r14.setAdSession(r0)     // Catch:{ Exception -> 0x039b }
            com.iab.omid.library.mmadbridge.adsession.media.MediaEvents r0 = r13.S     // Catch:{ Exception -> 0x039b }
            r14.setVideoEvents(r0)     // Catch:{ Exception -> 0x039b }
            com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView r0 = r13.B     // Catch:{ Exception -> 0x039b }
            r0.setObject(r14)     // Catch:{ Exception -> 0x039b }
            goto L_0x03a5
        L_0x039b:
            r14 = move-exception
            java.lang.String r0 = "MBRewardVideoActivity"
            java.lang.String r14 = r14.getMessage()     // Catch:{ all -> 0x00a8 }
            com.mbridge.msdk.foundation.tools.o0.b(r0, r14)     // Catch:{ all -> 0x00a8 }
        L_0x03a5:
            r13.k()     // Catch:{ all -> 0x00a8 }
        L_0x03a8:
            boolean r14 = com.mbridge.msdk.util.b.a()     // Catch:{ all -> 0x00a8 }
            if (r14 != 0) goto L_0x03c8
            r13.e()     // Catch:{ all -> 0x00a8 }
            goto L_0x03c8
        L_0x03b2:
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r0 = r13.y
            r13.a((java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx>) r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "onCreate error"
            r0.<init>(r1)
            r0.append(r14)
            java.lang.String r14 = r0.toString()
            r13.b((java.lang.String) r14)
        L_0x03c8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.player.MBRewardVideoActivity.onCreate(android.os.Bundle):void");
    }

    public void onDestroy() {
        this.V = TextUtils.isEmpty(this.V) ? "onDestroy" : C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.V, "_onDestroy");
        super.onDestroy();
        f();
        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
        eVar.a("activity_life_cycle", TextUtils.isEmpty(this.V) ? "unKnown" : this.V);
        eVar.a("activity_duration", Long.valueOf(SystemClock.elapsedRealtime() - this.U));
        Boolean bool = this.W;
        int i2 = 0;
        eVar.a("is_unexpected_destroy", Integer.valueOf(bool == null ? 0 : bool.booleanValue() ? 1 : 2));
        eVar.a("is_listener_null", Integer.valueOf(this.r == null ? 1 : 2));
        eVar.a("is_called_finish", Integer.valueOf(this.Y ? 1 : 2));
        eVar.a("is_back_pressed", Integer.valueOf(this.Z ? 1 : 2));
        h hVar = this.r;
        if (hVar != null) {
            i2 = hVar.hashCode() == this.X ? 1 : 2;
        }
        eVar.a("is_listener_change", Integer.valueOf(i2));
        com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000151", this.w, eVar);
        g();
        com.mbridge.msdk.video.module.report.b.a(this.f);
        h();
        MBTempContainer mBTempContainer = this.z;
        if (mBTempContainer != null) {
            mBTempContainer.onDestroy();
            this.z = null;
        }
        MBridgeBTContainer mBridgeBTContainer = this.A;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onDestroy();
            this.A = null;
        }
        this.a0 = null;
        this.b0 = null;
        com.mbridge.msdk.foundation.feedback.b b2 = com.mbridge.msdk.foundation.feedback.b.b();
        b2.d(this.f + "_1");
        com.mbridge.msdk.foundation.feedback.b b3 = com.mbridge.msdk.foundation.feedback.b.b();
        b3.d(this.f + "_2");
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new e(this.x, this.f, this.D));
    }

    public void onPause() {
        super.onPause();
        this.V = TextUtils.isEmpty(this.V) ? d9.h.t0 : C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.V, "_onPause");
        MBTempContainer mBTempContainer = this.z;
        if (mBTempContainer != null) {
            mBTempContainer.onPause();
        }
        MBridgeBTContainer mBridgeBTContainer = this.A;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onPause();
        }
    }

    public void onRestart() {
        super.onRestart();
        this.V = TextUtils.isEmpty(this.V) ? "onRestart" : C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.V, "_onRestart");
        MBTempContainer mBTempContainer = this.z;
        if (mBTempContainer != null) {
            mBTempContainer.onRestart();
        }
        MBridgeBTContainer mBridgeBTContainer = this.A;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onRestart();
        }
    }

    public void onResume() {
        MBridgeVideoView mBridgeVideoView;
        super.onResume();
        this.V = TextUtils.isEmpty(this.V) ? d9.h.u0 : C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.V, "_onResume");
        if (com.mbridge.msdk.foundation.feedback.b.f) {
            MBTempContainer mBTempContainer = this.z;
            if (mBTempContainer != null && (mBridgeVideoView = mBTempContainer.mbridgeVideoView) != null) {
                mBridgeVideoView.setCover(false);
                return;
            }
            return;
        }
        com.mbridge.msdk.foundation.controller.c.m().a((Context) this);
        try {
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new f(this.f, this.x));
        } catch (Throwable th) {
            o0.b("MBRewardVideoActivity", th.getMessage());
        }
        MBTempContainer mBTempContainer2 = this.z;
        if (mBTempContainer2 != null) {
            mBTempContainer2.onResume();
        }
        MBridgeBTContainer mBridgeBTContainer = this.A;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onResume();
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean(SAVE_STATE_KEY_REPORT, this.u);
        super.onSaveInstanceState(bundle);
    }

    public void onStart() {
        super.onStart();
        this.V = TextUtils.isEmpty(this.V) ? "onStart" : C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.V, "_onStart");
        if (!com.mbridge.msdk.foundation.feedback.b.f) {
            new d();
            MBTempContainer mBTempContainer = this.z;
            if (mBTempContainer != null) {
                mBTempContainer.onStart();
                this.w.setCampaignUnitId(this.f);
                com.mbridge.msdk.foundation.feedback.b.b().a(C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.f, "_1"), this.w);
            }
            MBridgeBTContainer mBridgeBTContainer = this.A;
            if (mBridgeBTContainer != null) {
                mBridgeBTContainer.onStart();
                List<CampaignEx> list = this.y;
                if (list != null && list.size() > 0) {
                    CampaignEx campaignEx = this.y.get(0);
                    campaignEx.setCampaignUnitId(this.f);
                    com.mbridge.msdk.foundation.feedback.b b2 = com.mbridge.msdk.foundation.feedback.b.b();
                    b2.a(this.f + "_1", campaignEx);
                }
            }
            if (!this.F) {
                com.mbridge.msdk.foundation.feedback.b b3 = com.mbridge.msdk.foundation.feedback.b.b();
                b3.a(this.f + "_1", 1);
                com.mbridge.msdk.foundation.feedback.b b4 = com.mbridge.msdk.foundation.feedback.b.b();
                b4.d(this.f + "_2");
                this.F = true;
            }
        }
    }

    public void onStop() {
        this.V = TextUtils.isEmpty(this.V) ? "onStop" : C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.V, "_onStop");
        MBridgeConstans.isRewardActivityShowing = false;
        super.onStop();
        MBTempContainer mBTempContainer = this.z;
        if (mBTempContainer != null) {
            mBTempContainer.onStop();
        }
        MBridgeBTContainer mBridgeBTContainer = this.A;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onStop();
        }
    }

    public void setTheme(int i2) {
        super.setTheme(g0.a(this, "mbridge_transparent_theme", "style"));
    }

    public void setTopControllerPadding(int i2, int i3, int i4, int i5, int i6) {
        this.I = i3;
        this.K = i4;
        this.J = i5;
        this.L = i6;
        this.M = i2;
        MBTempContainer mBTempContainer = this.z;
        if (mBTempContainer != null) {
            mBTempContainer.setNotchPadding(i2, i3, i4, i5, i6);
        }
        MBridgeBTContainer mBridgeBTContainer = this.A;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.setNotchPadding(i2, i3, i4, i5, i6);
        }
        com.mbridge.msdk.video.dynview.constant.a.a(i2, i3, i4, i5, i6);
    }

    public class c implements com.mbridge.msdk.video.bt.module.listener.a {
        public c() {
        }

        public void a() {
            if (MBRewardVideoActivity.this.r != null) {
                MBRewardVideoActivity.this.r.a(MBRewardVideoActivity.this.O);
            }
        }

        public void b(String str, String str2) {
            if (MBRewardVideoActivity.this.r != null) {
                MBRewardVideoActivity.this.r.b(str, str2);
            }
        }

        public void a(boolean z, com.mbridge.msdk.videocommon.entity.c cVar) {
            if (MBRewardVideoActivity.this.r != null) {
                MBRewardVideoActivity.this.r.a(MBRewardVideoActivity.this.O, z, cVar);
            }
        }

        public void a(boolean z, int i) {
            if (MBRewardVideoActivity.this.r != null) {
                MBRewardVideoActivity.this.r.a(z, i);
            }
        }

        public void a(String str) {
            if (MBRewardVideoActivity.this.r != null) {
                MBRewardVideoActivity.this.r.a(MBRewardVideoActivity.this.O, str);
            }
        }

        public void a(boolean z, String str, String str2) {
            if (MBRewardVideoActivity.this.r != null) {
                MBRewardVideoActivity.this.r.a(z, str, str2);
            }
        }

        public void a(String str, String str2) {
            if (MBRewardVideoActivity.this.r != null) {
                MBRewardVideoActivity.this.r.a(str, str2);
            }
        }

        public void a(int i, String str, String str2) {
            if (MBRewardVideoActivity.this.r != null) {
                MBRewardVideoActivity.this.r.a(i, str, str2);
            }
        }
    }

    public static /* synthetic */ int b(MBRewardVideoActivity mBRewardVideoActivity, int i2) {
        int i3 = mBRewardVideoActivity.H - i2;
        mBRewardVideoActivity.H = i3;
        return i3;
    }

    /* access modifiers changed from: private */
    public void c(CampaignEx campaignEx) {
        CampaignEx c2;
        try {
            List<com.mbridge.msdk.videocommon.download.a> list = this.x;
            if (list != null && list.size() > 0) {
                for (com.mbridge.msdk.videocommon.download.a next : this.x) {
                    if (next != null && (c2 = next.c()) != null && TextUtils.equals(c2.getId(), campaignEx.getId()) && TextUtils.equals(c2.getRequestId(), campaignEx.getRequestId())) {
                        this.v = next;
                    }
                }
            }
            this.p = true;
            j();
            MBTempContainer mBTempContainer = this.z;
            if (mBTempContainer != null) {
                mBTempContainer.setNotchPadding(this.M, this.I, this.K, this.J, this.L);
            }
        } catch (Exception e2) {
            o0.b("MBRewardVideoActivity", e2.getMessage());
            b("more offer to one offer exception");
        }
    }

    private void d(CampaignEx campaignEx) {
        a.a(this, campaignEx, this.s, this.f);
    }

    private void e() {
        try {
            ViewGroup viewGroup = (ViewGroup) getWindow().getDecorView();
            BitmapDrawable a2 = com.mbridge.msdk.foundation.controller.c.m().a(this.f, this.k ? MBSupportMuteAdType.INTERSTITIAL_VIDEO : 94);
            if (a2 != null) {
                ImageView imageView = new ImageView(com.mbridge.msdk.foundation.controller.c.m().d());
                t0.a(imageView, a2, getResources().getDisplayMetrics());
                ((ViewGroup) ((ViewGroup) ((ViewGroup) viewGroup.getChildAt(0)).getChildAt(1)).getChildAt(0)).addView(imageView, new ViewGroup.LayoutParams(-1, -1));
                AdSession adSession = this.R;
                if (adSession != null) {
                    adSession.addFriendlyObstruction(imageView, FriendlyObstructionPurpose.OTHER, (String) null);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void f() {
        h hVar = this.r;
        if (hVar != null && (hVar instanceof com.mbridge.msdk.video.bt.module.orglistener.b)) {
            try {
                com.mbridge.msdk.video.bt.module.orglistener.b bVar = (com.mbridge.msdk.video.bt.module.orglistener.b) hVar;
                Boolean d2 = bVar.d();
                Boolean c2 = bVar.c();
                if (d2 == null && c2 == null) {
                    this.W = null;
                    return;
                }
                Boolean bool = Boolean.FALSE;
                this.W = Boolean.valueOf(bool.equals(d2) && bool.equals(c2));
            } catch (Throwable th) {
                o0.b("MBRewardVideoActivity", th.getMessage());
            }
        }
    }

    private void g() {
        try {
            Boolean bool = this.W;
            if (bool != null) {
                if (!bool.booleanValue()) {
                    return;
                }
            }
            h hVar = this.r;
            if (hVar != null) {
                hVar.a(this.O, "show fail : unexpected destroy");
            }
        } catch (Throwable th) {
            o0.b("MBRewardVideoActivity", th.getMessage());
        }
    }

    private void h() {
        try {
            List<CampaignEx> list = this.y;
            if (list != null && list.size() > 0) {
                for (CampaignEx a2 : this.y) {
                    a(a2);
                }
            }
            CampaignEx campaignEx = this.w;
            if (campaignEx != null) {
                a(campaignEx);
            }
        } catch (Throwable th) {
            o0.b("MBRewardVideoActivity", th.getMessage());
        }
    }

    private com.mbridge.msdk.video.bt.module.listener.a i() {
        if (this.C == null) {
            this.C = new c();
        }
        return this.C;
    }

    /* access modifiers changed from: private */
    public void j() {
        CampaignEx campaignEx;
        RewardPlus rewardPlus;
        List<CampaignEx> list;
        List<CampaignEx> list2;
        int findID = findID("mbridge_temp_container");
        if (!g0.a(findID)) {
            b("no id mbridge_bt_container in mbridge_more_offer_activity layout");
        }
        MBTempContainer mBTempContainer = (MBTempContainer) findViewById(findID);
        this.z = mBTempContainer;
        if (mBTempContainer == null) {
            b("env error");
        }
        List<CampaignEx> list3 = this.y;
        if (list3 == null || list3.size() <= 0 || !this.y.get(0).isDynamicView()) {
            this.z.setVisibility(0);
        } else {
            new com.mbridge.msdk.video.dynview.ui.b().a((View) this.z, 500);
        }
        changeHalfScreenPadding(-1);
        this.z.setActivity(this);
        this.z.setBidCampaign(this.l);
        this.z.setBigOffer(this.p);
        this.z.setUnitId(this.f);
        this.z.setCampaign(this.w);
        if (this.w.getDynamicTempCode() == 5 && (list2 = this.y) != null && list2.size() > 1) {
            View findViewById = findViewById(findID("mbridge_reward_root_container"));
            if (findViewById != null) {
                findViewById.setBackgroundColor(-16777216);
            }
            this.z.removeAllViews();
            this.z.setCampOrderViewData(this.y, this.H);
            this.z.setCamPlayOrderCallback(this.a0, this.G);
        }
        this.z.setCampaignDownLoadTask(this.v);
        this.z.setIV(this.k);
        CampaignEx campaignEx2 = this.w;
        if (campaignEx2 == null || campaignEx2.getAdSpaceT() != 2) {
            this.z.setIVRewardEnable(this.m, this.n, this.o);
        } else {
            this.z.setIVRewardEnable(0, 0, 0);
        }
        this.z.setMute(this.j);
        CampaignEx campaignEx3 = this.w;
        if (!((campaignEx3 == null || (rewardPlus = campaignEx3.getRewardPlus()) == null) && ((list = this.y) == null || list.size() <= 0 || this.y.get(0) == null || (rewardPlus = this.y.get(0).getRewardPlus()) == null)) && !TextUtils.isEmpty(rewardPlus.getName()) && rewardPlus.getAmount() > 0) {
            com.mbridge.msdk.videocommon.entity.c cVar = new com.mbridge.msdk.videocommon.entity.c(rewardPlus.getName(), rewardPlus.getAmount());
            if (cVar.a() < 0) {
                cVar.a(1);
            }
            this.i = cVar;
        }
        this.z.setReward(this.i);
        this.z.setRewardUnitSetting(this.s);
        this.z.setPlacementId(this.g);
        this.z.setUserId(this.h);
        this.z.setShowRewardListener(this.r);
        this.z.setDeveloperExtraData(this.E);
        this.z.init(this);
        this.z.setAdSession(this.R);
        this.z.setAdEvents(this.T);
        this.z.setVideoEvents(this.S);
        this.z.onCreate();
        if (com.mbridge.msdk.util.b.a() && (campaignEx = this.w) != null) {
            d(campaignEx);
        }
    }

    private void k() {
        List<CampaignEx> list;
        RewardPlus rewardPlus;
        int findID = findID("mbridge_bt_container");
        if (!g0.a(findID)) {
            b("no mbridge_webview_framelayout in mbridge_more_offer_activity layout");
        }
        MBridgeBTContainer mBridgeBTContainer = (MBridgeBTContainer) findViewById(findID);
        this.A = mBridgeBTContainer;
        if (mBridgeBTContainer == null) {
            b("env error");
        }
        this.A.setVisibility(0);
        com.mbridge.msdk.video.bt.module.listener.a i2 = i();
        this.C = i2;
        this.A.setBTContainerCallback(i2);
        this.A.setShowRewardVideoListener(this.r);
        this.A.setChoiceOneCallback(this.b0);
        this.A.setCampaigns(this.y);
        this.A.setCampaignDownLoadTasks(this.x);
        this.A.setRewardUnitSetting(this.s);
        this.A.setUnitId(this.f);
        this.A.setPlacementId(this.g);
        this.A.setUserId(this.h);
        this.A.setActivity(this);
        CampaignEx campaignEx = this.w;
        if (!((campaignEx == null || (rewardPlus = campaignEx.getRewardPlus()) == null) && (this.y.get(0) == null || (rewardPlus = this.y.get(0).getRewardPlus()) == null)) && !TextUtils.isEmpty(rewardPlus.getName()) && rewardPlus.getAmount() > 0) {
            com.mbridge.msdk.videocommon.entity.c cVar = new com.mbridge.msdk.videocommon.entity.c(rewardPlus.getName(), rewardPlus.getAmount());
            if (cVar.a() < 0) {
                cVar.a(1);
            }
            this.i = cVar;
        }
        this.A.setReward(this.i);
        this.A.setIVRewardEnable(this.m, this.n, this.o);
        this.A.setIV(this.k);
        this.A.setMute(this.j);
        this.A.setJSFactory((com.mbridge.msdk.video.signal.factory.b) this.jsFactory);
        this.A.setDeveloperExtraData(this.E);
        this.A.init(this);
        this.A.setAdSession(this.R);
        this.A.setVideoEvents(this.S);
        this.A.setAdEvents(this.T);
        this.A.onCreate(this.P);
        if (com.mbridge.msdk.util.b.a() && (list = this.y) != null && list.size() > 0 && this.y.get(0) != null) {
            d(this.y.get(0));
        }
    }

    private void b(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                if (campaignEx.isActiveOm() && this.R == null) {
                    AdSession a2 = com.mbridge.msdk.omsdk.b.a(getApplicationContext(), false, campaignEx.getOmid(), campaignEx.getRequestId(), campaignEx.getId(), this.f, campaignEx.getVideoUrlEncode(), campaignEx.getRequestIdNotice());
                    this.R = a2;
                    if (a2 != null) {
                        this.T = AdEvents.createAdEvents(a2);
                        this.S = MediaEvents.createMediaEvents(this.R);
                    }
                }
            } catch (Throwable th) {
                o0.b("MBRewardVideoActivity", th.getMessage());
            }
        }
    }

    public class b implements com.mbridge.msdk.video.dynview.listener.d {
        public b() {
        }

        public void a(CampaignEx campaignEx) {
            if (campaignEx != null) {
                if (MBRewardVideoActivity.this.A != null) {
                    new com.mbridge.msdk.video.dynview.ui.b().b((View) MBRewardVideoActivity.this.A, 500);
                }
                CampaignEx unused = MBRewardVideoActivity.this.w = campaignEx;
                MBRewardVideoActivity.this.w.setShowType(2);
                MBRewardVideoActivity mBRewardVideoActivity = MBRewardVideoActivity.this;
                mBRewardVideoActivity.c(mBRewardVideoActivity.w);
                return;
            }
            MBRewardVideoActivity.this.b("campaign is null");
        }

        public void a() {
            if (MBRewardVideoActivity.this.A != null) {
                new com.mbridge.msdk.video.dynview.ui.b().b((View) MBRewardVideoActivity.this.A, 500);
            }
            boolean unused = MBRewardVideoActivity.this.p = true;
            MBRewardVideoActivity.this.j();
            if (MBRewardVideoActivity.this.z != null) {
                MBRewardVideoActivity.this.z.setNotchPadding(MBRewardVideoActivity.this.M, MBRewardVideoActivity.this.I, MBRewardVideoActivity.this.K, MBRewardVideoActivity.this.J, MBRewardVideoActivity.this.L);
            }
        }
    }

    private WindVaneWebView a(String str) {
        a.C0258a b2 = com.mbridge.msdk.videocommon.a.b(str);
        if (b2 != null) {
            return b2.b();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public int a(int i2, int i3) {
        List<CampaignEx> list = this.y;
        if (list == null || list.size() == 0) {
            return i2;
        }
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < this.y.size(); i6++) {
            if (this.y.get(0) != null) {
                if (i6 == 0) {
                    i5 = this.y.get(0).getVideoCompleteTime();
                }
                i4 += this.y.get(i6).getVideoLength();
            }
        }
        if (i3 == 1) {
            if (i2 == 0) {
                if (i4 >= 45) {
                    return 45;
                }
            } else if (i4 > i2) {
                if (i2 > 45) {
                    return 45;
                }
                return i2;
            }
            return i4;
        }
        int i7 = 0;
        for (int i8 = 0; i8 < i3 - 1; i8++) {
            if (this.y.get(i8) != null) {
                i7 += this.y.get(i8).getVideoLength();
            }
        }
        if (i5 > i7) {
            return i5 - i7;
        }
        return 0;
    }

    private void e(CampaignEx campaignEx) {
        if (campaignEx != null) {
            int a2 = a(campaignEx.getVideoCompleteTime(), this.G);
            this.w = campaignEx;
            campaignEx.setCampaignIsFiltered(true);
            this.G = 1;
            this.w.setVideoCompleteTime(a2);
            this.w.setShowIndex(this.G);
            this.w.setShowType(1);
            c(this.w);
            return;
        }
        b("campaign is less");
    }

    private void b(List<CampaignEx> list) {
        int i2;
        if (list == null) {
            b("no available campaign");
        } else if (list.size() == 0) {
            b("no available campaign");
        } else {
            if (list.get(0) != null) {
                i2 = list.get(0).getDynamicTempCode();
                this.N = list.get(0).getCurrentLocalRid();
            } else {
                i2 = 0;
            }
            if (i2 != 5) {
                k();
                return;
            }
            for (CampaignEx next : list) {
                if (next != null) {
                    this.H = next.getVideoLength() + this.H;
                }
            }
            e(list.get(0));
        }
    }

    private void a(CampaignEx campaignEx) {
        if (campaignEx != null) {
            if (!TextUtils.isEmpty(campaignEx.getImageUrl())) {
                com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(campaignEx.getImageUrl());
            }
            if (!TextUtils.isEmpty(campaignEx.getIconUrl())) {
                com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(campaignEx.getIconUrl());
            }
        }
    }

    private void a(List<CampaignEx> list) {
        CampaignEx campaignEx;
        if (!this.Q) {
            ArrayList arrayList = list;
            if (list == null) {
                try {
                    if (this.p) {
                        arrayList = this.y;
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        List<com.mbridge.msdk.videocommon.download.a> list2 = this.x;
                        arrayList = arrayList2;
                        if (list2 != null) {
                            arrayList = arrayList2;
                            if (list2.get(0) != null) {
                                arrayList = arrayList2;
                                if (this.x.get(0).c() != null) {
                                    arrayList2.add(this.x.get(0).c());
                                    arrayList = arrayList2;
                                }
                            }
                        }
                    }
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        e2.printStackTrace();
                        return;
                    }
                    return;
                }
            }
            String str = "";
            if (!(arrayList == null || arrayList.isEmpty() || (campaignEx = arrayList.get(0)) == null)) {
                str = campaignEx.getCurrentLocalRid();
            }
            if (!TextUtils.isEmpty(str)) {
                this.O = com.mbridge.msdk.foundation.same.report.metrics.d.b().a(str);
            }
            if (this.O == null) {
                this.O = new com.mbridge.msdk.foundation.same.report.metrics.c();
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a(MBridgeConstans.PROPERTIES_UNIT_ID, this.f);
                eVar.a(CampaignEx.JSON_KEY_HB, Integer.valueOf(this.l ? 1 : 0));
                eVar.a("adtp", Integer.valueOf(this.k ? MBSupportMuteAdType.INTERSTITIAL_VIDEO : 94));
                eVar.a("lrid", this.N);
                eVar.a("his_reason", "show campaign is null");
                this.O.a("2000129", eVar);
            }
            if (arrayList != null) {
                this.O.b(arrayList);
            }
            this.Q = true;
            com.mbridge.msdk.reward.report.metrics.a.a().a("2000129", this.O);
        }
    }

    /* access modifiers changed from: private */
    public void b(String str) {
        o0.b("MBRewardVideoActivity", str);
        a(this.y);
        h hVar = this.r;
        if (hVar != null) {
            hVar.a(this.O, str);
        }
        finish();
    }
}
