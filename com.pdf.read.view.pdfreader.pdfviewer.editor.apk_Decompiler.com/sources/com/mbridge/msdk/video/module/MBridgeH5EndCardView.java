package com.mbridge.msdk.video.module;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.artifex.sonui.editor.R;
import com.google.android.gms.ads.AdError;
import com.ironsource.d9;
import com.ironsource.e4;
import com.itextpdf.text.pdf.PdfBoolean;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.download.download.HTMLResourceManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.m;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.s0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.y0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import org.json.JSONObject;

public class MBridgeH5EndCardView extends MBridgeH5EndCardViewDiff {
    /* access modifiers changed from: private */
    public int A = 1;
    /* access modifiers changed from: private */
    public long B = 0;
    /* access modifiers changed from: private */
    public boolean C = false;
    /* access modifiers changed from: private */
    public boolean D = false;
    private boolean E = false;
    private boolean F = false;
    /* access modifiers changed from: private */
    public boolean G = false;
    /* access modifiers changed from: private */
    public boolean H = false;
    /* access modifiers changed from: private */
    public boolean I = false;
    private boolean J = false;
    /* access modifiers changed from: private */
    public String K = "";
    Handler L = new a(Looper.getMainLooper());
    private boolean M = false;
    private boolean N = false;
    boolean O = false;
    protected View m;
    protected RelativeLayout n;
    protected ImageView o;
    protected WindVaneWebView p;
    private boolean q = false;
    protected Handler r = new Handler();
    protected String s;
    protected boolean t = false;
    protected boolean u = false;
    private boolean v = false;
    private int w = 1;
    private int x = 1;
    /* access modifiers changed from: private */
    public boolean y = false;
    /* access modifiers changed from: private */
    public boolean z = false;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 100) {
                if (MBridgeH5EndCardView.this.C) {
                    MBridgeH5EndCardView.this.notifyListener.a(Sdk$SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, "");
                }
                MBridgeH5EndCardView.this.notifyListener.a(103, "");
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        public void onClick(View view) {
            MBridgeH5EndCardView.this.onCloseViewClick();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        public void run() {
            String str;
            try {
                o0.a(MBridgeBaseView.TAG, "webviewshow");
                try {
                    int[] iArr = new int[2];
                    MBridgeH5EndCardView.this.p.getLocationOnScreen(iArr);
                    o0.b(MBridgeBaseView.TAG, "coordinate:" + iArr[0] + "--" + iArr[1]);
                    JSONObject jSONObject = new JSONObject();
                    Context d = com.mbridge.msdk.foundation.controller.c.m().d();
                    if (d != null) {
                        jSONObject.put("startX", t0.b(d, (float) iArr[0]));
                        jSONObject.put("startY", t0.b(d, (float) iArr[1]));
                        jSONObject.put(com.mbridge.msdk.foundation.same.a.l, (double) t0.d(d));
                    }
                    str = jSONObject.toString();
                } catch (Throwable th) {
                    o0.b(MBridgeBaseView.TAG, th.getMessage(), th);
                    str = "";
                }
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeH5EndCardView.this.p, "webviewshow", Base64.encodeToString(str.toString().getBytes(), 2));
                MBridgeH5EndCardView.this.notifyListener.a(109, "");
                MBridgeH5EndCardView.this.i();
                MBridgeH5EndCardView.this.startCounterEndCardShowTimer();
                com.mbridge.msdk.mbsignalcommon.windvane.f a2 = com.mbridge.msdk.mbsignalcommon.windvane.f.a();
                MBridgeH5EndCardView mBridgeH5EndCardView = MBridgeH5EndCardView.this;
                a2.a((WebView) mBridgeH5EndCardView.p, "oncutoutfetched", Base64.encodeToString(mBridgeH5EndCardView.K.getBytes(), 0));
                MBridgeH5EndCardView.this.e();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public class f implements Runnable {
        private MBridgeH5EndCardView a;

        public f(MBridgeH5EndCardView mBridgeH5EndCardView) {
            this.a = mBridgeH5EndCardView;
        }

        public void run() {
            Handler handler;
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                o0.b("CloseRunnable", e.getMessage());
            }
            MBridgeH5EndCardView mBridgeH5EndCardView = this.a;
            if (mBridgeH5EndCardView != null && (handler = mBridgeH5EndCardView.L) != null) {
                handler.sendEmptyMessage(100);
            }
        }
    }

    public class g implements Runnable {
        private MBridgeH5EndCardView a;

        public g(MBridgeH5EndCardView mBridgeH5EndCardView) {
            this.a = mBridgeH5EndCardView;
        }

        public void run() {
            MBridgeH5EndCardView mBridgeH5EndCardView = this.a;
            if (mBridgeH5EndCardView != null && !mBridgeH5EndCardView.z) {
                boolean unused = this.a.z = true;
                this.a.t = false;
                MBridgeH5EndCardView.this.reportRenderResult(e4.f, 5);
                this.a.notifyListener.a(127, "");
                o0.a(MBridgeBaseView.TAG, "notify TYPE_NOTIFY_SHOW_NATIVE_ENDCARD");
            }
        }
    }

    public static class h implements Runnable {
        private MBridgeH5EndCardView a;

        /* renamed from: b  reason: collision with root package name */
        private int f6116b;

        public h(MBridgeH5EndCardView mBridgeH5EndCardView, int i) {
            this.a = mBridgeH5EndCardView;
            this.f6116b = i;
        }

        /* JADX WARNING: Removed duplicated region for block: B:23:0x0085 A[Catch:{ Exception -> 0x008b, all -> 0x0016 }] */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x008d A[Catch:{ Exception -> 0x008b, all -> 0x0016 }] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r13 = this;
                java.lang.String r0 = "MBridgeBaseView"
                com.mbridge.msdk.video.module.MBridgeH5EndCardView r1 = r13.a
                if (r1 == 0) goto L_0x00e9
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r1.f6106b
                if (r2 == 0) goto L_0x00e9
                boolean r1 = r1.y     // Catch:{ all -> 0x0016 }
                if (r1 == 0) goto L_0x0019
                java.lang.String r1 = "insertEndCardReadyState hasInsertLoadEndCardReport true return"
                com.mbridge.msdk.foundation.tools.o0.c(r0, r1)     // Catch:{ all -> 0x0016 }
                return
            L_0x0016:
                r1 = move-exception
                goto L_0x00e2
            L_0x0019:
                com.mbridge.msdk.video.module.MBridgeH5EndCardView r1 = r13.a     // Catch:{ all -> 0x0016 }
                r2 = 1
                boolean unused = r1.y = r2     // Catch:{ all -> 0x0016 }
                com.mbridge.msdk.video.module.MBridgeH5EndCardView r1 = r13.a     // Catch:{ all -> 0x0016 }
                com.mbridge.msdk.foundation.entity.CampaignEx r1 = r1.f6106b     // Catch:{ all -> 0x0016 }
                java.lang.String r1 = r1.getendcard_url()     // Catch:{ all -> 0x0016 }
                boolean r1 = com.mbridge.msdk.foundation.tools.y0.b(r1)     // Catch:{ all -> 0x0016 }
                java.lang.String r2 = "1"
                java.lang.String r3 = "2"
                if (r1 == 0) goto L_0x0043
                com.mbridge.msdk.video.module.MBridgeH5EndCardView r1 = r13.a     // Catch:{ all -> 0x0016 }
                com.mbridge.msdk.foundation.entity.CampaignEx r1 = r1.f6106b     // Catch:{ all -> 0x0016 }
                java.lang.String r1 = r1.getendcard_url()     // Catch:{ all -> 0x0016 }
                java.lang.String r4 = ".zip"
                boolean r1 = r1.contains(r4)     // Catch:{ all -> 0x0016 }
                if (r1 == 0) goto L_0x0043
                r12 = r2
                goto L_0x0044
            L_0x0043:
                r12 = r3
            L_0x0044:
                java.lang.String r11 = "ready timeout"
                com.mbridge.msdk.foundation.entity.m r1 = new com.mbridge.msdk.foundation.entity.m     // Catch:{ all -> 0x0016 }
                java.lang.String r5 = "m_download_end"
                java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0016 }
                r4.<init>()     // Catch:{ all -> 0x0016 }
                int r6 = r13.f6116b     // Catch:{ all -> 0x0016 }
                int r6 = r6 * 1000
                r4.append(r6)     // Catch:{ all -> 0x0016 }
                java.lang.String r6 = ""
                r4.append(r6)     // Catch:{ all -> 0x0016 }
                java.lang.String r7 = r4.toString()     // Catch:{ all -> 0x0016 }
                com.mbridge.msdk.video.module.MBridgeH5EndCardView r4 = r13.a     // Catch:{ all -> 0x0016 }
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r4.f6106b     // Catch:{ all -> 0x0016 }
                java.lang.String r8 = r4.getendcard_url()     // Catch:{ all -> 0x0016 }
                com.mbridge.msdk.video.module.MBridgeH5EndCardView r4 = r13.a     // Catch:{ all -> 0x0016 }
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r4.f6106b     // Catch:{ all -> 0x0016 }
                java.lang.String r9 = r4.getId()     // Catch:{ all -> 0x0016 }
                com.mbridge.msdk.video.module.MBridgeH5EndCardView r4 = r13.a     // Catch:{ all -> 0x0016 }
                java.lang.String r10 = r4.unitId     // Catch:{ all -> 0x0016 }
                r6 = 12
                r4 = r1
                r4.<init>((java.lang.String) r5, (int) r6, (java.lang.String) r7, (java.lang.String) r8, (java.lang.String) r9, (java.lang.String) r10, (java.lang.String) r11, (java.lang.String) r12)     // Catch:{ all -> 0x0016 }
                com.mbridge.msdk.video.module.MBridgeH5EndCardView r4 = r13.a     // Catch:{ Exception -> 0x008b }
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r4.f6106b     // Catch:{ Exception -> 0x008b }
                int r4 = r4.getAdType()     // Catch:{ Exception -> 0x008b }
                r5 = 287(0x11f, float:4.02E-43)
                if (r4 != r5) goto L_0x008d
                java.lang.String r2 = "3"
                r1.a((java.lang.String) r2)     // Catch:{ Exception -> 0x008b }
                goto L_0x00b0
            L_0x008b:
                r2 = move-exception
                goto L_0x00ad
            L_0x008d:
                com.mbridge.msdk.video.module.MBridgeH5EndCardView r4 = r13.a     // Catch:{ Exception -> 0x008b }
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r4.f6106b     // Catch:{ Exception -> 0x008b }
                int r4 = r4.getAdType()     // Catch:{ Exception -> 0x008b }
                r5 = 94
                if (r4 != r5) goto L_0x009d
                r1.a((java.lang.String) r2)     // Catch:{ Exception -> 0x008b }
                goto L_0x00b0
            L_0x009d:
                com.mbridge.msdk.video.module.MBridgeH5EndCardView r2 = r13.a     // Catch:{ Exception -> 0x008b }
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r2.f6106b     // Catch:{ Exception -> 0x008b }
                int r2 = r2.getAdType()     // Catch:{ Exception -> 0x008b }
                r4 = 42
                if (r2 != r4) goto L_0x00b0
                r1.a((java.lang.String) r3)     // Catch:{ Exception -> 0x008b }
                goto L_0x00b0
            L_0x00ad:
                r2.printStackTrace()     // Catch:{ all -> 0x0016 }
            L_0x00b0:
                com.mbridge.msdk.video.module.MBridgeH5EndCardView r2 = r13.a     // Catch:{ all -> 0x0016 }
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r2.f6106b     // Catch:{ all -> 0x0016 }
                java.lang.String r2 = r2.getRequestId()     // Catch:{ all -> 0x0016 }
                r1.n(r2)     // Catch:{ all -> 0x0016 }
                com.mbridge.msdk.video.module.MBridgeH5EndCardView r2 = r13.a     // Catch:{ all -> 0x0016 }
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r2.f6106b     // Catch:{ all -> 0x0016 }
                java.lang.String r2 = r2.getCurrentLocalRid()     // Catch:{ all -> 0x0016 }
                r1.k(r2)     // Catch:{ all -> 0x0016 }
                com.mbridge.msdk.video.module.MBridgeH5EndCardView r2 = r13.a     // Catch:{ all -> 0x0016 }
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r2.f6106b     // Catch:{ all -> 0x0016 }
                java.lang.String r2 = r2.getRequestIdNotice()     // Catch:{ all -> 0x0016 }
                r1.o(r2)     // Catch:{ all -> 0x0016 }
                com.mbridge.msdk.video.module.MBridgeH5EndCardView r2 = r13.a     // Catch:{ all -> 0x0016 }
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r2.f6106b     // Catch:{ all -> 0x0016 }
                int r2 = r2.getAdSpaceT()     // Catch:{ all -> 0x0016 }
                r1.a((int) r2)     // Catch:{ all -> 0x0016 }
                com.mbridge.msdk.video.module.MBridgeH5EndCardView r1 = r13.a     // Catch:{ all -> 0x0016 }
                r1.isLoadSuccess()     // Catch:{ all -> 0x0016 }
                goto L_0x00e9
            L_0x00e2:
                java.lang.String r2 = r1.getMessage()
                com.mbridge.msdk.foundation.tools.o0.b(r0, r2, r1)
            L_0x00e9:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.module.MBridgeH5EndCardView.h.run():void");
        }
    }

    public class i implements Runnable {
        private MBridgeH5EndCardView a;

        public i(MBridgeH5EndCardView mBridgeH5EndCardView) {
            this.a = mBridgeH5EndCardView;
        }

        public void run() {
            MBridgeH5EndCardView mBridgeH5EndCardView = this.a;
            if (mBridgeH5EndCardView != null) {
                boolean unused = mBridgeH5EndCardView.G = true;
            }
        }
    }

    public class j implements Runnable {
        private MBridgeH5EndCardView a;

        public j(MBridgeH5EndCardView mBridgeH5EndCardView) {
            this.a = mBridgeH5EndCardView;
        }

        public void run() {
            MBridgeH5EndCardView mBridgeH5EndCardView = this.a;
            if (mBridgeH5EndCardView != null) {
                boolean unused = mBridgeH5EndCardView.H = true;
            }
        }
    }

    public class k implements Runnable {
        private MBridgeH5EndCardView a;

        public k(MBridgeH5EndCardView mBridgeH5EndCardView) {
            this.a = mBridgeH5EndCardView;
        }

        public void run() {
            MBridgeH5EndCardView mBridgeH5EndCardView = this.a;
            if (mBridgeH5EndCardView != null) {
                if (!mBridgeH5EndCardView.I) {
                    MBridgeH5EndCardView.this.setCloseVisible(0);
                }
                boolean unused = this.a.D = true;
            }
        }
    }

    public MBridgeH5EndCardView(Context context) {
        super(context);
    }

    /* access modifiers changed from: private */
    public void i() {
        CampaignEx campaignEx = this.f6106b;
        if (campaignEx != null && campaignEx.isMraid()) {
            int i2 = getResources().getConfiguration().orientation;
            String str = AdError.UNDEFINED_DOMAIN;
            if (i2 != 0) {
                if (i2 == 1) {
                    str = d9.h.D;
                } else if (i2 == 2) {
                    str = d9.h.C;
                }
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(d9.h.n, str);
                jSONObject.put("locked", "true");
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            HashMap hashMap = new HashMap();
            hashMap.put("placementType", "Interstitial");
            hashMap.put("state", "default");
            hashMap.put("viewable", "true");
            hashMap.put("currentAppOrientation", jSONObject);
            if (getContext() instanceof Activity) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                ((Activity) getContext()).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                com.mbridge.msdk.mbsignalcommon.mraid.a.a().b(this.p, (float) k0.n(getContext()), (float) k0.m(getContext()));
                com.mbridge.msdk.mbsignalcommon.mraid.a.a().a((WebView) this.p, (float) displayMetrics.widthPixels, (float) displayMetrics.heightPixels);
            }
            com.mbridge.msdk.mbsignalcommon.mraid.a a2 = com.mbridge.msdk.mbsignalcommon.mraid.a.a();
            WindVaneWebView windVaneWebView = this.p;
            a2.b(windVaneWebView, (float) windVaneWebView.getLeft(), (float) this.p.getTop(), (float) this.p.getWidth(), (float) this.p.getHeight());
            com.mbridge.msdk.mbsignalcommon.mraid.a a3 = com.mbridge.msdk.mbsignalcommon.mraid.a.a();
            WindVaneWebView windVaneWebView2 = this.p;
            a3.a(windVaneWebView2, (float) windVaneWebView2.getLeft(), (float) this.p.getTop(), (float) this.p.getWidth(), (float) this.p.getHeight());
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().a((WebView) this.p, (Map<String, Object>) hashMap);
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().a((WebView) this.p, com.mbridge.msdk.mbsignalcommon.mraid.d.f);
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().a(this.p);
        }
    }

    public boolean canBackPress() {
        ImageView imageView = this.o;
        return imageView != null && imageView.getVisibility() == 0;
    }

    public void close() {
        try {
            onCloseViewClick();
        } catch (Exception e2) {
            o0.b(MBridgeBaseView.TAG, e2.getMessage());
        }
    }

    public void defaultShow() {
        super.defaultShow();
    }

    public void excuteEndCardShowTask(int i2) {
        this.r.postDelayed(new h(this, i2), (long) (i2 * 1000));
    }

    public void excuteTask() {
        if (!this.v && this.w > -1) {
            this.r.postDelayed(new k(this), (long) (this.w * 1000));
        }
    }

    public void executeEndCardShow(int i2) {
        this.r.postDelayed(new g(this), (long) (i2 * 1000));
    }

    public void expand(String str, boolean z2) {
    }

    public RelativeLayout.LayoutParams getContentLayoutParams() {
        return new RelativeLayout.LayoutParams(-1, -1);
    }

    public CampaignEx getMraidCampaign() {
        return this.f6106b;
    }

    public String getURL() {
        String endScreenUrl;
        CampaignEx campaignEx = this.f6106b;
        if (campaignEx != null) {
            this.C = true;
            if (campaignEx.isMraid()) {
                this.v = false;
                String mraid = this.f6106b.getMraid();
                if (TextUtils.isEmpty(mraid)) {
                    return this.f6106b.getEndScreenUrl();
                }
                File file = new File(mraid);
                try {
                    if (!file.exists() || !file.isFile() || !file.canRead()) {
                        endScreenUrl = this.f6106b.getEndScreenUrl();
                    } else {
                        endScreenUrl = "file:////" + mraid;
                    }
                    return endScreenUrl;
                } catch (Throwable th) {
                    if (!MBridgeConstans.DEBUG) {
                        return mraid;
                    }
                    th.printStackTrace();
                    return mraid;
                }
            } else {
                String str = this.f6106b.getendcard_url();
                if (!y0.a(str)) {
                    this.v = true;
                    String h5ResAddress = H5DownLoadManager.getInstance().getH5ResAddress(str);
                    if (TextUtils.isEmpty(h5ResAddress)) {
                        try {
                            String path = Uri.parse(str).getPath();
                            if (!TextUtils.isEmpty(path) && path.toLowerCase().endsWith(".zip")) {
                                String endScreenUrl2 = this.f6106b.getEndScreenUrl();
                                if (TextUtils.isEmpty(endScreenUrl2)) {
                                    return null;
                                }
                                this.v = false;
                                excuteTask();
                                return endScreenUrl2;
                            }
                        } catch (Throwable th2) {
                            o0.b(MBridgeBaseView.TAG, th2.getMessage());
                        }
                        StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, "&native_adtype=");
                        OooOO0o.append(this.f6106b.getAdType());
                        return OooOO0o.toString();
                    }
                    StringBuilder OooOO0o2 = C2371HISPj7KHQ7.OooOO0o(h5ResAddress, "&native_adtype=");
                    OooOO0o2.append(this.f6106b.getAdType());
                    return OooOO0o2.toString();
                }
                this.v = false;
                return this.f6106b.getEndScreenUrl();
            }
        } else {
            this.C = false;
            return null;
        }
    }

    public void handlerPlayableException(String str) {
        if (!this.u) {
            this.u = true;
            this.t = false;
            if (this.f6106b != null) {
                m mVar = new m();
                mVar.n(this.f6106b.getRequestId());
                mVar.o(this.f6106b.getRequestIdNotice());
                mVar.b(this.f6106b.getId());
                mVar.m(str);
                com.mbridge.msdk.foundation.same.report.g.a(mVar, this.a.getApplicationContext(), this.unitId);
            }
        }
    }

    public void init(Context context) {
        int findLayout = findLayout("mbridge_reward_endcard_h5");
        if (g0.a(findLayout)) {
            View inflate = this.c.inflate(findLayout, (ViewGroup) null);
            this.m = inflate;
            try {
                this.e = a(inflate);
            } catch (Exception unused) {
                this.e = false;
            }
            addView(this.m, getContentLayoutParams());
            d();
            j();
        }
    }

    public void install(CampaignEx campaignEx) {
    }

    public boolean isLoadSuccess() {
        return this.t;
    }

    public boolean isPlayable() {
        return this.v;
    }

    public void j() {
        if (this.e) {
            setMatchParent();
        }
    }

    public void notifyCloseBtn(int i2) {
        if (i2 == 0) {
            this.E = true;
        } else if (i2 == 1) {
            this.F = true;
        }
    }

    public void onBackPress() {
        boolean z2;
        if (this.D || ((z2 && this.F) || ((!(z2 = this.E) && this.G && !this.O) || (!z2 && this.H && this.O)))) {
            onCloseViewClick();
        }
    }

    public void onCloseViewClick() {
        try {
            if (this.p != null) {
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.p, "onSystemDestory", "");
                new Thread(new f(this)).start();
            } else {
                this.notifyListener.a(103, "");
                this.notifyListener.a(119, "webview is null when closing webview");
            }
        } catch (Exception e2) {
            this.notifyListener.a(103, "");
            com.mbridge.msdk.video.module.listener.a aVar = this.notifyListener;
            aVar.a(119, "close webview exception" + e2.getMessage());
            o0.a(MBridgeBaseView.TAG, e2.getMessage());
        }
        try {
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("type", 2);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000152", eVar);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000134", this.f6106b);
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                th.printStackTrace();
            }
        }
    }

    public void onFinishRedirection(Campaign campaign, String str) {
        if (campaign != null) {
            s0.a(campaign, this);
        }
    }

    public void onRedirectionFailed(Campaign campaign, String str) {
        if (campaign != null) {
            s0.a(campaign, this);
        }
    }

    public void onSelfConfigurationChanged(Configuration configuration) {
        super.onSelfConfigurationChanged(configuration);
        orientation(configuration);
    }

    public void onStartRedirection(Campaign campaign, String str) {
        s0.b(campaign, this);
    }

    public void onVisibilityChanged(View view, int i2) {
        super.onVisibilityChanged(view, i2);
        if (i2 == 0 && !this.J) {
            this.J = true;
            setFocusableInTouchMode(true);
            requestFocus();
            requestFocusFromTouch();
        }
    }

    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        CampaignEx campaignEx = this.f6106b;
        if (campaignEx != null && campaignEx.isMraid()) {
            if (z2) {
                com.mbridge.msdk.mbsignalcommon.mraid.a.a().c(this.p, "true");
            } else {
                com.mbridge.msdk.mbsignalcommon.mraid.a.a().c(this.p, PdfBoolean.FALSE);
            }
        }
    }

    public void open(String str) {
        super.open(str);
    }

    public void orientation(Configuration configuration) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (configuration.orientation == 2) {
                jSONObject.put(d9.h.n, d9.h.C);
            } else {
                jSONObject.put(d9.h.n, d9.h.D);
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.p, d9.h.n, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void preLoadData(com.mbridge.msdk.video.signal.factory.b bVar) {
        String url = getURL();
        if (!this.e || this.f6106b == null || TextUtils.isEmpty(url) || this.p == null) {
            reportRenderResult("PL URL IS NULL", 3);
            this.notifyListener.a(127, "");
            this.notifyListener.a(129, "");
        } else {
            this.B = System.currentTimeMillis();
            try {
                reportRenderResult("start", 0);
            } catch (Exception unused) {
            }
            com.mbridge.msdk.foundation.same.webview.a aVar = new com.mbridge.msdk.foundation.same.webview.a(this.f6106b);
            aVar.a(this.f6106b.getAppName());
            this.p.setDownloadListener(aVar);
            this.p.setCampaignId(this.f6106b.getId());
            this.p.setTempTypeForMetrics(3);
            CampaignEx campaignEx = this.f6106b;
            if (campaignEx != null) {
                this.p.setCampaignEx(campaignEx);
            }
            setCloseVisible(8);
            this.p.setApiManagerJSFactory(bVar);
            if (this.f6106b.isMraid()) {
                this.p.setMraidObject(this);
            }
            this.p.setWebViewListener(new c(url.contains("wfr=1") || url.contains("wfl=1")));
            if (TextUtils.isEmpty(this.f6106b.getMraid())) {
                h();
            }
            setHtmlSource(HTMLResourceManager.getInstance().getHtmlContentFromUrl(url));
            if (TextUtils.isEmpty(this.s)) {
                this.p.loadUrl(url);
            } else {
                this.p.loadDataWithBaseURL(url, this.s, "text/html", C.UTF8_NAME, (String) null);
            }
        }
        this.O = false;
    }

    public void readyStatus(int i2) {
    }

    public void release() {
        Handler handler = this.r;
        if (handler != null) {
            handler.removeCallbacksAndMessages((Object) null);
            this.r = null;
        }
        Handler handler2 = this.L;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages((Object) null);
            this.L = null;
        }
        this.n.removeAllViews();
        this.p.release();
        this.p = null;
    }

    public void reportOpen(String str) {
        CampaignEx mraidCampaign = getMraidCampaign();
        if (mraidCampaign != null) {
            new com.mbridge.msdk.foundation.same.report.h(getContext()).a(mraidCampaign.getRequestId(), mraidCampaign.getRequestIdNotice(), mraidCampaign.getId(), this.unitId, str, this.f6106b.isBidCampaign());
        }
    }

    public void reportRenderResult(String str, int i2) {
        if (this.f6106b != null && !this.u) {
            m mVar = new m();
            mVar.n(this.f6106b.getRequestId());
            mVar.o(this.f6106b.getRequestIdNotice());
            mVar.b(this.f6106b.getId());
            mVar.d(i2);
            mVar.e(String.valueOf(System.currentTimeMillis() - this.B));
            mVar.m(str);
            String str2 = "2";
            if (this.f6106b.getAdType() == 287) {
                mVar.a(C7804OooO0Oo.AD_VISIBILITY_VISIBLE_LATER);
            } else if (this.f6106b.getAdType() == 94) {
                mVar.a("1");
            } else if (this.f6106b.getAdType() == 42) {
                mVar.a(str2);
            }
            if (this.f6106b.isMraid()) {
                mVar.b(m.N);
            } else {
                mVar.g(this.f6106b.getendcard_url());
                if (y0.b(this.f6106b.getendcard_url()) && this.f6106b.getendcard_url().contains(".zip")) {
                    str2 = "1";
                }
                mVar.f(str2);
                mVar.b(m.O);
            }
            com.mbridge.msdk.foundation.same.report.g.b(mVar, this.unitId, this.f6106b);
        }
    }

    public void setCloseDelayShowTime(int i2) {
        this.w = i2;
    }

    public void setCloseVisible(int i2) {
        if (this.e) {
            this.o.setVisibility(i2);
        }
    }

    public void setCloseVisibleForMraid(int i2) {
        if (this.e) {
            this.I = true;
            if (i2 == 4) {
                this.o.setImageDrawable(new ColorDrawable(16711680));
            } else {
                this.o.setImageResource(findDrawable("mbridge_reward_close"));
            }
            this.o.setVisibility(0);
        }
    }

    public void setError(boolean z2) {
        this.u = z2;
    }

    public void setHtmlSource(String str) {
        this.s = str;
    }

    public void setLoadPlayable(boolean z2) {
        this.O = z2;
    }

    public void setNotchValue(String str, int i2, int i3, int i4, int i5) {
        if (!TextUtils.isEmpty(str)) {
            this.K = str;
        }
        CampaignEx campaignEx = this.f6106b;
        if (campaignEx != null && campaignEx.getAdSpaceT() != 2) {
            o0.b(MBridgeBaseView.TAG, "NOTCH H5ENDCARD ".concat(String.format("%1s-%2s-%3s-%4s", new Object[]{Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)})));
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.o.getLayoutParams();
            int a2 = t0.a(getContext(), 20.0f);
            layoutParams.setMargins(i2 + a2, i4 + a2, i3 + a2, i5 + a2);
            this.o.setLayoutParams(layoutParams);
        }
    }

    public void setPlayCloseBtnTm(int i2) {
        this.x = i2;
    }

    public void setUnitId(String str) {
        this.unitId = str;
    }

    public void startCounterEndCardShowTimer() {
        try {
            String str = this.f6106b.getendcard_url();
            if (y0.b(str) && str.contains("wfl=1")) {
                String[] split = str.split(d9.i.c);
                int i2 = 15;
                if (split != null && split.length > 0) {
                    for (String str2 : split) {
                        if (y0.b(str2) && str2.contains(e4.f) && str2.split(d9.i.f4696b) != null && str2.split(d9.i.f4696b).length > 0) {
                            i2 = t0.a((Object) str2.split(d9.i.f4696b)[1]);
                        }
                    }
                }
                executeEndCardShow(i2);
            }
        } catch (Throwable th) {
            o0.a(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    public void toggleCloseBtn(int i2) {
        int visibility = this.o.getVisibility();
        if (i2 == 1) {
            this.D = true;
            visibility = 0;
        } else if (i2 == 2) {
            this.D = false;
            if (this.O) {
                g();
            } else {
                f();
            }
            visibility = 8;
        }
        setCloseVisible(visibility);
    }

    public void unload() {
        close();
    }

    public void useCustomClose(boolean z2) {
        try {
            setCloseVisibleForMraid(z2 ? 4 : 0);
        } catch (Exception e2) {
            o0.b(MBridgeBaseView.TAG, e2.getMessage());
        }
    }

    public void volumeChange(double d2) {
        com.mbridge.msdk.mbsignalcommon.mraid.a.a().a((WebView) this.p, d2);
    }

    public void webviewshow() {
        WindVaneWebView windVaneWebView = this.p;
        if (windVaneWebView != null) {
            windVaneWebView.post(new d());
        }
    }

    private void f() {
        if (!this.M && !this.E) {
            this.M = true;
            int i2 = this.w;
            if (i2 == 0) {
                this.G = true;
                return;
            }
            this.G = false;
            if (i2 > -1) {
                this.r.postDelayed(new i(this), (long) (this.w * 1000));
            }
        }
    }

    private void g() {
        if (!this.N && !this.E) {
            this.N = true;
            int i2 = this.x;
            if (i2 == 0) {
                this.H = true;
                return;
            }
            this.H = false;
            if (i2 > -1) {
                this.r.postDelayed(new j(this), (long) (this.x * 1000));
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x0090 A[Catch:{ all -> 0x003b }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0094 A[Catch:{ all -> 0x003b }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void h() {
        /*
            r7 = this;
            java.lang.String r0 = "wfr=1"
            java.lang.String r1 = "="
            long r2 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x003b }
            r7.B = r2     // Catch:{ all -> 0x003b }
            com.mbridge.msdk.foundation.entity.CampaignEx r2 = r7.f6106b     // Catch:{ all -> 0x003b }
            java.lang.String r2 = r2.getendcard_url()     // Catch:{ all -> 0x003b }
            com.mbridge.msdk.videocommon.setting.b r3 = com.mbridge.msdk.videocommon.setting.b.b()     // Catch:{ all -> 0x003b }
            com.mbridge.msdk.foundation.controller.c r4 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ all -> 0x003b }
            java.lang.String r4 = r4.b()     // Catch:{ all -> 0x003b }
            java.lang.String r5 = r7.unitId     // Catch:{ all -> 0x003b }
            com.mbridge.msdk.videocommon.setting.c r3 = r3.c(r4, r5)     // Catch:{ all -> 0x003b }
            boolean r4 = r7.v     // Catch:{ all -> 0x003b }
            if (r4 == 0) goto L_0x00a1
            boolean r4 = com.mbridge.msdk.foundation.tools.y0.b(r2)     // Catch:{ all -> 0x003b }
            if (r4 == 0) goto L_0x00a1
            boolean r4 = r2.contains(r0)     // Catch:{ all -> 0x003b }
            if (r4 != 0) goto L_0x003d
            if (r3 == 0) goto L_0x00a1
            int r4 = r3.v()     // Catch:{ all -> 0x003b }
            if (r4 <= 0) goto L_0x00a1
            goto L_0x003d
        L_0x003b:
            r0 = move-exception
            goto L_0x0098
        L_0x003d:
            boolean r0 = r2.contains(r0)     // Catch:{ all -> 0x003b }
            r4 = 20
            if (r0 == 0) goto L_0x0080
            java.lang.String r0 = "&"
            java.lang.String[] r0 = r2.split(r0)     // Catch:{ all -> 0x003b }
            if (r0 == 0) goto L_0x008d
            int r2 = r0.length     // Catch:{ all -> 0x003b }
            if (r2 <= 0) goto L_0x008d
            int r2 = r0.length     // Catch:{ all -> 0x003b }
            r3 = 0
        L_0x0052:
            if (r3 >= r2) goto L_0x008d
            r5 = r0[r3]     // Catch:{ all -> 0x003b }
            boolean r6 = com.mbridge.msdk.foundation.tools.y0.b(r5)     // Catch:{ all -> 0x003b }
            if (r6 == 0) goto L_0x007d
            java.lang.String r6 = "to"
            boolean r6 = r5.contains(r6)     // Catch:{ all -> 0x003b }
            if (r6 == 0) goto L_0x007d
            java.lang.String[] r6 = r5.split(r1)     // Catch:{ all -> 0x003b }
            if (r6 == 0) goto L_0x007d
            java.lang.String[] r6 = r5.split(r1)     // Catch:{ all -> 0x003b }
            int r6 = r6.length     // Catch:{ all -> 0x003b }
            if (r6 <= 0) goto L_0x007d
            java.lang.String[] r0 = r5.split(r1)     // Catch:{ all -> 0x003b }
            r1 = 1
            r0 = r0[r1]     // Catch:{ all -> 0x003b }
            int r0 = com.mbridge.msdk.foundation.tools.t0.a((java.lang.Object) r0)     // Catch:{ all -> 0x003b }
            goto L_0x008e
        L_0x007d:
            int r3 = r3 + 1
            goto L_0x0052
        L_0x0080:
            if (r3 == 0) goto L_0x008d
            int r0 = r3.v()     // Catch:{ all -> 0x003b }
            if (r0 <= 0) goto L_0x008d
            int r0 = r3.v()     // Catch:{ all -> 0x003b }
            goto L_0x008e
        L_0x008d:
            r0 = r4
        L_0x008e:
            if (r0 < 0) goto L_0x0094
            r7.excuteEndCardShowTask(r0)     // Catch:{ all -> 0x003b }
            goto L_0x00a1
        L_0x0094:
            r7.excuteEndCardShowTask(r4)     // Catch:{ all -> 0x003b }
            goto L_0x00a1
        L_0x0098:
            java.lang.String r1 = r0.getMessage()
            java.lang.String r2 = "MBridgeBaseView"
            com.mbridge.msdk.foundation.tools.o0.b(r2, r1, r0)
        L_0x00a1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.module.MBridgeH5EndCardView.h():void");
    }

    /* access modifiers changed from: private */
    public void e() {
        try {
            CampaignEx campaignEx = this.f6106b;
            if (campaignEx != null) {
                campaignEx.setCampaignUnitId(this.unitId);
                com.mbridge.msdk.foundation.feedback.b b2 = com.mbridge.msdk.foundation.feedback.b.b();
                b2.d(this.unitId + "_1");
                com.mbridge.msdk.foundation.feedback.b b3 = com.mbridge.msdk.foundation.feedback.b.b();
                b3.a(this.unitId + "_2", this.f6106b);
            }
            CampaignEx campaignEx2 = this.f6106b;
            if (campaignEx2 != null && campaignEx2.isMraid()) {
                ImageView imageView = new ImageView(com.mbridge.msdk.foundation.controller.c.m().d());
                imageView.setBackgroundResource(g0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_notice", "drawable"));
                ImageView imageView2 = this.o;
                RelativeLayout.LayoutParams layoutParams = imageView2 != null ? (RelativeLayout.LayoutParams) imageView2.getLayoutParams() : null;
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(t0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 12.0f), t0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 12.0f));
                layoutParams2.addRule(9);
                layoutParams2.addRule(10);
                if (layoutParams != null) {
                    layoutParams2.leftMargin = layoutParams.rightMargin;
                    layoutParams2.topMargin = layoutParams.topMargin;
                    layoutParams2.width = layoutParams.width;
                    layoutParams2.height = layoutParams.height;
                } else {
                    layoutParams2.leftMargin = t0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 12.0f);
                    layoutParams2.topMargin = t0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 12.0f);
                }
                addView(imageView, layoutParams2);
                t0.a(4, imageView, this.f6106b, com.mbridge.msdk.foundation.controller.c.m().d(), false, new e());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void d() {
        super.d();
        if (this.e) {
            this.o.setOnClickListener(new b());
        }
    }

    private boolean a(View view) {
        this.o = (ImageView) view.findViewById(findID("mbridge_windwv_close"));
        this.n = (RelativeLayout) view.findViewById(findID("mbridge_windwv_content_rl"));
        WindVaneWebView windVaneWebView = new WindVaneWebView(getContext());
        this.p = windVaneWebView;
        CampaignEx campaignEx = this.f6106b;
        if (campaignEx != null) {
            windVaneWebView.setLocalRequestId(campaignEx.getCurrentLocalRid());
        }
        this.p.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.n.addView(this.p);
        return isNotNULL(this.o, this.p);
    }

    public class e implements com.mbridge.msdk.foundation.feedback.a {
        public e() {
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
                o0.b(MBridgeBaseView.TAG, th.getMessage(), th);
                str = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeH5EndCardView.this.p, "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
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
                o0.b(MBridgeBaseView.TAG, th.getMessage(), th);
                str = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeH5EndCardView.this.p, "onFeedbackAlertStatusNotify", Base64.encodeToString(str.getBytes(), 2));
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
                o0.b(MBridgeBaseView.TAG, th.getMessage(), th);
                str2 = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeH5EndCardView.this.p, "onFeedbackAlertStatusNotify", Base64.encodeToString(str2.getBytes(), 2));
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0033 A[Catch:{ NullPointerException -> 0x008e, all -> 0x002a }] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0038 A[Catch:{ NullPointerException -> 0x008e, all -> 0x002a }] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0088 A[Catch:{ NullPointerException -> 0x008e, all -> 0x002a }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0090 A[Catch:{ NullPointerException -> 0x008e, all -> 0x002a }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00e1 A[Catch:{ NullPointerException -> 0x008e, all -> 0x002a }] */
    /* JADX WARNING: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(long r18, boolean r20) {
        /*
            r17 = this;
            r1 = r17
            boolean r0 = r1.y     // Catch:{ all -> 0x002a }
            if (r0 == 0) goto L_0x0007
            return
        L_0x0007:
            r2 = 1
            r1.y = r2     // Catch:{ all -> 0x002a }
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r1.f6106b     // Catch:{ all -> 0x002a }
            java.lang.String r0 = r0.getendcard_url()     // Catch:{ all -> 0x002a }
            boolean r0 = com.mbridge.msdk.foundation.tools.y0.b(r0)     // Catch:{ all -> 0x002a }
            java.lang.String r3 = "1"
            java.lang.String r4 = "2"
            if (r0 == 0) goto L_0x002d
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r1.f6106b     // Catch:{ all -> 0x002a }
            java.lang.String r0 = r0.getendcard_url()     // Catch:{ all -> 0x002a }
            java.lang.String r5 = ".zip"
            boolean r0 = r0.contains(r5)     // Catch:{ all -> 0x002a }
            if (r0 == 0) goto L_0x002d
            r14 = r3
            goto L_0x002e
        L_0x002a:
            r0 = move-exception
            goto L_0x0120
        L_0x002d:
            r14 = r4
        L_0x002e:
            java.lang.String r0 = "ready yes"
            r5 = 2
            if (r20 == 0) goto L_0x0038
            java.lang.String r0 = "ready timeout"
            r6 = 12
            goto L_0x0041
        L_0x0038:
            int r6 = r1.A     // Catch:{ all -> 0x002a }
            if (r6 != r5) goto L_0x0045
            java.lang.String r0 = "ready no"
            r5 = 3
            r6 = 11
        L_0x0041:
            r15 = r0
            r13 = r5
            r7 = r6
            goto L_0x004a
        L_0x0045:
            r5 = 10
            r15 = r0
            r13 = r2
            r7 = r5
        L_0x004a:
            com.mbridge.msdk.foundation.entity.m r12 = new com.mbridge.msdk.foundation.entity.m     // Catch:{ all -> 0x002a }
            java.lang.String r6 = "m_download_end"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x002a }
            r0.<init>()     // Catch:{ all -> 0x002a }
            r10 = r18
            r0.append(r10)     // Catch:{ all -> 0x002a }
            java.lang.String r5 = ""
            r0.append(r5)     // Catch:{ all -> 0x002a }
            java.lang.String r8 = r0.toString()     // Catch:{ all -> 0x002a }
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r1.f6106b     // Catch:{ all -> 0x002a }
            java.lang.String r9 = r0.getendcard_url()     // Catch:{ all -> 0x002a }
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r1.f6106b     // Catch:{ all -> 0x002a }
            java.lang.String r0 = r0.getId()     // Catch:{ all -> 0x002a }
            java.lang.String r5 = r1.unitId     // Catch:{ all -> 0x002a }
            r16 = r5
            r5 = r12
            r10 = r0
            r11 = r16
            r2 = r12
            r12 = r15
            r20 = r15
            r15 = r13
            r13 = r14
            r5.<init>((java.lang.String) r6, (int) r7, (java.lang.String) r8, (java.lang.String) r9, (java.lang.String) r10, (java.lang.String) r11, (java.lang.String) r12, (java.lang.String) r13)     // Catch:{ all -> 0x002a }
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r1.f6106b     // Catch:{ NullPointerException -> 0x008e }
            int r0 = r0.getAdType()     // Catch:{ NullPointerException -> 0x008e }
            r5 = 287(0x11f, float:4.02E-43)
            if (r0 != r5) goto L_0x0090
            java.lang.String r0 = "3"
            r2.a((java.lang.String) r0)     // Catch:{ NullPointerException -> 0x008e }
            goto L_0x00af
        L_0x008e:
            r0 = move-exception
            goto L_0x00ac
        L_0x0090:
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r1.f6106b     // Catch:{ NullPointerException -> 0x008e }
            int r0 = r0.getAdType()     // Catch:{ NullPointerException -> 0x008e }
            r5 = 94
            if (r0 != r5) goto L_0x009e
            r2.a((java.lang.String) r3)     // Catch:{ NullPointerException -> 0x008e }
            goto L_0x00af
        L_0x009e:
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r1.f6106b     // Catch:{ NullPointerException -> 0x008e }
            int r0 = r0.getAdType()     // Catch:{ NullPointerException -> 0x008e }
            r3 = 42
            if (r0 != r3) goto L_0x00af
            r2.a((java.lang.String) r4)     // Catch:{ NullPointerException -> 0x008e }
            goto L_0x00af
        L_0x00ac:
            r0.printStackTrace()     // Catch:{ all -> 0x002a }
        L_0x00af:
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r1.f6106b     // Catch:{ all -> 0x002a }
            java.lang.String r0 = r0.getRequestId()     // Catch:{ all -> 0x002a }
            r2.n(r0)     // Catch:{ all -> 0x002a }
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r1.f6106b     // Catch:{ all -> 0x002a }
            java.lang.String r0 = r0.getCurrentLocalRid()     // Catch:{ all -> 0x002a }
            r2.k(r0)     // Catch:{ all -> 0x002a }
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r1.f6106b     // Catch:{ all -> 0x002a }
            java.lang.String r0 = r0.getRequestIdNotice()     // Catch:{ all -> 0x002a }
            r2.o(r0)     // Catch:{ all -> 0x002a }
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r1.f6106b     // Catch:{ all -> 0x002a }
            int r0 = r0.getAdSpaceT()     // Catch:{ all -> 0x002a }
            r2.a((int) r0)     // Catch:{ all -> 0x002a }
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r1.f6106b     // Catch:{ all -> 0x002a }
            a((com.mbridge.msdk.foundation.entity.m) r2, (com.mbridge.msdk.foundation.entity.CampaignEx) r0)     // Catch:{ all -> 0x002a }
            boolean r0 = r17.isLoadSuccess()     // Catch:{ all -> 0x002a }
            if (r0 != 0) goto L_0x0129
            r3 = 1
            if (r15 != r3) goto L_0x0129
            r2.d((int) r15)     // Catch:{ all -> 0x002a }
            java.lang.String r0 = java.lang.String.valueOf(r18)     // Catch:{ all -> 0x002a }
            r2.e((java.lang.String) r0)     // Catch:{ all -> 0x002a }
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r1.f6106b     // Catch:{ all -> 0x002a }
            java.lang.String r0 = r0.getId()     // Catch:{ all -> 0x002a }
            r2.b((java.lang.String) r0)     // Catch:{ all -> 0x002a }
            r3 = r20
            r2.m(r3)     // Catch:{ all -> 0x002a }
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r1.f6106b     // Catch:{ all -> 0x002a }
            boolean r0 = r0.isMraid()     // Catch:{ all -> 0x002a }
            if (r0 == 0) goto L_0x0107
            int r0 = com.mbridge.msdk.foundation.entity.m.N     // Catch:{ all -> 0x002a }
            r2.b((int) r0)     // Catch:{ all -> 0x002a }
            goto L_0x0118
        L_0x0107:
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r1.f6106b     // Catch:{ all -> 0x002a }
            java.lang.String r0 = r0.getendcard_url()     // Catch:{ all -> 0x002a }
            r2.g(r0)     // Catch:{ all -> 0x002a }
            r2.f(r14)     // Catch:{ all -> 0x002a }
            int r0 = com.mbridge.msdk.foundation.entity.m.O     // Catch:{ all -> 0x002a }
            r2.b((int) r0)     // Catch:{ all -> 0x002a }
        L_0x0118:
            java.lang.String r0 = r1.unitId     // Catch:{ all -> 0x002a }
            com.mbridge.msdk.foundation.entity.CampaignEx r3 = r1.f6106b     // Catch:{ all -> 0x002a }
            com.mbridge.msdk.foundation.same.report.g.b((com.mbridge.msdk.foundation.entity.m) r2, (java.lang.String) r0, (com.mbridge.msdk.foundation.entity.CampaignEx) r3)     // Catch:{ all -> 0x002a }
            goto L_0x0129
        L_0x0120:
            java.lang.String r2 = r0.getMessage()
            java.lang.String r3 = "MBridgeBaseView"
            com.mbridge.msdk.foundation.tools.o0.b(r3, r2, r0)
        L_0x0129:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.module.MBridgeH5EndCardView.a(long, boolean):void");
    }

    public MBridgeH5EndCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public class c extends com.mbridge.msdk.mbsignalcommon.listener.b {
        final /* synthetic */ boolean a;

        public c(boolean z) {
            this.a = z;
        }

        public void a(WebView webView, String str) {
            super.a(webView, str);
            MBridgeH5EndCardView mBridgeH5EndCardView = MBridgeH5EndCardView.this;
            if (!mBridgeH5EndCardView.u) {
                mBridgeH5EndCardView.t = true;
                mBridgeH5EndCardView.notifyListener.a(100, "");
                if (MBridgeH5EndCardView.this.f6106b != null) {
                    m mVar = new m();
                    mVar.n(MBridgeH5EndCardView.this.f6106b.getRequestId());
                    mVar.o(MBridgeH5EndCardView.this.f6106b.getRequestIdNotice());
                    mVar.b(MBridgeH5EndCardView.this.f6106b.getId());
                    mVar.d(1);
                    mVar.e(String.valueOf(System.currentTimeMillis() - MBridgeH5EndCardView.this.B));
                    mVar.m("onPageFinished");
                    String str2 = "2";
                    if (MBridgeH5EndCardView.this.f6106b.getAdType() == 287) {
                        mVar.a(C7804OooO0Oo.AD_VISIBILITY_VISIBLE_LATER);
                    } else if (MBridgeH5EndCardView.this.f6106b.getAdType() == 94) {
                        mVar.a("1");
                    } else if (MBridgeH5EndCardView.this.f6106b.getAdType() == 42) {
                        mVar.a(str2);
                    }
                    if (MBridgeH5EndCardView.this.f6106b.isMraid()) {
                        mVar.b(m.N);
                    } else {
                        mVar.g(MBridgeH5EndCardView.this.f6106b.getendcard_url());
                        if (y0.b(MBridgeH5EndCardView.this.f6106b.getendcard_url()) && MBridgeH5EndCardView.this.f6106b.getendcard_url().contains(".zip")) {
                            str2 = "1";
                        }
                        mVar.f(str2);
                        mVar.b(m.O);
                    }
                    MBridgeH5EndCardView mBridgeH5EndCardView2 = MBridgeH5EndCardView.this;
                    com.mbridge.msdk.foundation.same.report.g.b(mVar, mBridgeH5EndCardView2.unitId, mBridgeH5EndCardView2.f6106b);
                }
                MBridgeH5EndCardView.this.notifyListener.a(R.styleable.AppCompatTheme_windowNoTitle, "");
                if (!this.a) {
                    try {
                        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                        eVar.a("type", 3);
                        eVar.a("result", 1);
                        com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000155", MBridgeH5EndCardView.this.f6106b, eVar);
                    } catch (Throwable th) {
                        o0.b("WindVaneWebView", th.getMessage());
                    }
                }
            }
        }

        public void b(WebView webView, int i) {
            super.b(webView, i);
            int unused = MBridgeH5EndCardView.this.A = i;
            if (!MBridgeH5EndCardView.this.z) {
                boolean unused2 = MBridgeH5EndCardView.this.z = true;
                if (i == 1) {
                    MBridgeH5EndCardView.this.reportRenderResult("success", 4);
                    return;
                }
                MBridgeH5EndCardView.this.notifyListener.a(127, "");
                MBridgeH5EndCardView.this.reportRenderResult(d9.h.t, 6);
            }
        }

        public void a(WebView webView, int i, String str, String str2) {
            super.a(webView, i, str, str2);
            MBridgeH5EndCardView mBridgeH5EndCardView = MBridgeH5EndCardView.this;
            if (!mBridgeH5EndCardView.u) {
                com.mbridge.msdk.video.module.listener.a aVar = mBridgeH5EndCardView.notifyListener;
                aVar.a(118, "onReceivedError " + i + str);
                MBridgeH5EndCardView.this.reportRenderResult(str, 3);
                MBridgeH5EndCardView.this.notifyListener.a(127, "");
                MBridgeH5EndCardView.this.notifyListener.a(129, "");
                MBridgeH5EndCardView.this.u = true;
            }
        }

        public void a(WebView webView, int i) {
            super.a(webView, i);
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "h5EncardView readyStatus:", "- isError");
            OooOO0.append(MBridgeH5EndCardView.this.u);
            o0.c("WindVaneWebView", OooOO0.toString());
            int unused = MBridgeH5EndCardView.this.A = i;
            if (!MBridgeH5EndCardView.this.u) {
                MBridgeH5EndCardView.this.a(System.currentTimeMillis() - MBridgeH5EndCardView.this.B, false);
            }
            if (this.a) {
                try {
                    com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                    eVar.a("type", 3);
                    eVar.a("result", Integer.valueOf(i));
                    com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000155", MBridgeH5EndCardView.this.f6106b, eVar);
                } catch (Throwable th) {
                    o0.b("WindVaneWebView", th.getMessage());
                }
            }
        }

        public void a(WebView webView) {
            super.a(webView);
            MBridgeH5EndCardView.this.setCloseVisible(0);
        }
    }

    private static void a(m mVar, CampaignEx campaignEx) {
        try {
            com.mbridge.msdk.videocommon.setting.c c2 = com.mbridge.msdk.videocommon.setting.b.b().c(com.mbridge.msdk.foundation.controller.c.m().b(), campaignEx.getCampaignUnitId());
            if (c2 != null) {
                mVar.s(c2.x());
            }
            com.mbridge.msdk.videocommon.setting.a c3 = com.mbridge.msdk.videocommon.setting.b.b().c();
            if (c3 != null) {
                mVar.r(c3.f());
            }
        } catch (Exception e2) {
            o0.b(MBridgeBaseView.TAG, e2.getMessage());
        }
    }
}
