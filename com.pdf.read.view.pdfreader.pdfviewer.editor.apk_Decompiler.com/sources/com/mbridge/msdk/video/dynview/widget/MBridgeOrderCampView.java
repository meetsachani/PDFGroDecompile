package com.mbridge.msdk.video.dynview.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.video.bt.module.orglistener.f;
import com.mbridge.msdk.video.module.MBridgeBaseView;
import com.mbridge.msdk.widget.FeedBackButton;
import java.util.HashMap;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class MBridgeOrderCampView extends MBridgeBaseView {
    /* access modifiers changed from: private */
    public MBridgeOrderCampView m;
    /* access modifiers changed from: private */
    public List<CampaignEx> n;
    private int o;
    private int p;
    private int q;
    private int r;
    private String s;
    private FeedBackButton t;
    private ImageView u;
    /* access modifiers changed from: private */
    public boolean v = false;
    private com.mbridge.msdk.video.dynview.listener.c w = new a();
    /* access modifiers changed from: private */
    public com.mbridge.msdk.video.dynview.listener.b x;
    private boolean y = false;

    public class a implements com.mbridge.msdk.video.dynview.listener.c {
        public a() {
        }

        public void a(CampaignEx campaignEx, int i) {
            if (campaignEx != null) {
                try {
                    MBridgeOrderCampView.this.setCampaign(campaignEx);
                    campaignEx.setClickTempSource(2);
                    campaignEx.setTriggerClickSource(2);
                    MBridgeOrderCampView.this.a(campaignEx, 0, i);
                } catch (Exception e) {
                    o0.b(MBridgeBaseView.TAG, e.getMessage());
                }
            }
        }

        public void close() {
            MBridgeOrderCampView.this.g();
        }
    }

    public class c implements com.mbridge.msdk.foundation.feedback.a {
        public c() {
        }

        public void a() {
        }

        public void close() {
        }

        public void a(String str) {
        }
    }

    public class d implements View.OnClickListener {
        final /* synthetic */ String a;

        public d(String str) {
            this.a = str;
        }

        public void onClick(View view) {
            com.mbridge.msdk.click.c.e(MBridgeOrderCampView.this.a, this.a);
        }
    }

    public MBridgeOrderCampView(Context context) {
        super(context);
    }

    private void f() {
        if (this.u != null) {
            g DxDJysLV5r = C5436HISPj7KHQ7.DxDJysLV5r(h.b());
            if (DxDJysLV5r != null) {
                String c2 = DxDJysLV5r.c();
                if (TextUtils.isEmpty(c2)) {
                    this.u.setVisibility(8);
                }
                this.u.setOnClickListener(new d(c2));
                return;
            }
            this.u.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public void g() {
        try {
            e eVar = new e();
            eVar.a("type", 2);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000152", eVar);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000134", this.f6106b);
        } catch (Throwable th) {
            o0.a(MBridgeBaseView.TAG, th.getMessage());
        }
        try {
            com.mbridge.msdk.video.dynview.moffer.a.a().b();
        } catch (Exception e) {
            o0.b(MBridgeBaseView.TAG, e.getMessage());
        }
        com.mbridge.msdk.video.module.listener.a aVar = this.notifyListener;
        if (aVar != null) {
            aVar.a(104, "");
        }
    }

    public void createView(ViewGroup viewGroup) {
        if (this.n == null) {
            com.mbridge.msdk.video.dynview.listener.b bVar = this.x;
            if (bVar != null) {
                bVar.b();
                return;
            }
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("order_view_callback", this.w);
        com.mbridge.msdk.video.dynview.b.a().a(new com.mbridge.msdk.video.dynview.wrapper.c().b(com.mbridge.msdk.foundation.controller.c.m().d(), this.n), new b(viewGroup), hashMap);
    }

    public void init(Context context) {
        this.m = this;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0028  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x002d A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onAttachedToWindow() {
        /*
            r4 = this;
            super.onAttachedToWindow()
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r0 = r4.n
            if (r0 != 0) goto L_0x0008
            return
        L_0x0008:
            r0 = 0
        L_0x0009:
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r1 = r4.n
            int r1 = r1.size()
            if (r0 >= r1) goto L_0x0030
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ JSONException -> 0x001e }
            r1.<init>()     // Catch:{ JSONException -> 0x001e }
            java.lang.String r2 = "camp_position"
            r1.put(r2, r0)     // Catch:{ JSONException -> 0x001c }
            goto L_0x0024
        L_0x001c:
            r2 = move-exception
            goto L_0x0021
        L_0x001e:
            r1 = move-exception
            r2 = r1
            r1 = 0
        L_0x0021:
            r2.printStackTrace()
        L_0x0024:
            com.mbridge.msdk.video.module.listener.a r2 = r4.notifyListener
            if (r2 == 0) goto L_0x002d
            r3 = 110(0x6e, float:1.54E-43)
            r2.a(r3, r1)
        L_0x002d:
            int r0 = r0 + 1
            goto L_0x0009
        L_0x0030:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.dynview.widget.MBridgeOrderCampView.onAttachedToWindow():void");
    }

    public void setCampOrderViewBuildCallback(com.mbridge.msdk.video.dynview.listener.b bVar) {
        this.x = bVar;
    }

    public void setCampaignExes(List<CampaignEx> list) {
        this.n = list;
    }

    public void setNotchPadding(int i, int i2, int i3, int i4) {
        this.o = i;
        this.p = i2;
        this.q = i3;
        this.r = i4;
        setViewStatus();
    }

    public void setRewarded(boolean z) {
        this.y = z;
    }

    public void setViewStatus() {
        MBridgeOrderCampView mBridgeOrderCampView = this.m;
        if (mBridgeOrderCampView != null && this.y) {
            RelativeLayout relativeLayout = (RelativeLayout) mBridgeOrderCampView.findViewById(filterFindViewId(this.v, "mbridge_native_order_camp_controller"));
            this.t = (FeedBackButton) this.m.findViewById(filterFindViewId(this.v, "mbridge_native_order_camp_feed_btn"));
            this.u = (ImageView) this.m.findViewById(filterFindViewId(this.v, "mbridge_iv_link"));
            if (relativeLayout != null) {
                relativeLayout.setPadding(this.o, this.q, this.p, this.r);
            }
            if (this.t != null) {
                try {
                    e();
                } catch (Exception e) {
                    o0.b(MBridgeBaseView.TAG, e.getMessage());
                }
            }
            if (this.u != null) {
                try {
                    f();
                } catch (Exception e2) {
                    o0.b(MBridgeBaseView.TAG, e2.getMessage());
                }
            }
        }
    }

    public void startAlphaAnimation() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(500);
        this.m.startAnimation(alphaAnimation);
    }

    public void startTranslateAnimation() {
        TranslateAnimation translateAnimation = new TranslateAnimation(2, 1.0f, 2, 0.0f, 2, 0.0f, 2, 0.0f);
        translateAnimation.setDuration(500);
        this.m.startAnimation(translateAnimation);
    }

    private void e() {
        List<CampaignEx> list = this.n;
        if (list == null || list.get(0) == null) {
            FeedBackButton feedBackButton = this.t;
            if (feedBackButton != null) {
                feedBackButton.setVisibility(8);
                return;
            }
            return;
        }
        this.s = this.n.get(0).getCampaignUnitId();
        this.f6106b = this.n.get(0);
        com.mbridge.msdk.foundation.feedback.b.b().a(C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.s, "_2"), this.f6106b);
        if (this.t != null) {
            if (com.mbridge.msdk.foundation.feedback.b.b().a()) {
                com.mbridge.msdk.foundation.feedback.b.b().a(C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.s, "_2"), (com.mbridge.msdk.foundation.feedback.a) new c());
                com.mbridge.msdk.foundation.feedback.b.b().a(C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.s, "_2"), this.t);
                return;
            }
            this.t.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(com.mbridge.msdk.foundation.entity.CampaignEx r9, int r10, int r11) {
        /*
            r8 = this;
            java.lang.String r0 = "order_view_click"
            if (r9 == 0) goto L_0x0065
            boolean r1 = r9.isDynamicView()
            if (r1 == 0) goto L_0x0065
            com.mbridge.msdk.foundation.entity.CampaignEx$c r1 = r9.getRewardTemplateMode()     // Catch:{ Exception -> 0x0027 }
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x0025
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0027 }
            r3.<init>()     // Catch:{ Exception -> 0x0027 }
            int r1 = r1.f()     // Catch:{ Exception -> 0x0027 }
            r3.append(r1)     // Catch:{ Exception -> 0x0027 }
            r3.append(r2)     // Catch:{ Exception -> 0x0027 }
            java.lang.String r2 = r3.toString()     // Catch:{ Exception -> 0x0027 }
        L_0x0025:
            r7 = r2
            goto L_0x0029
        L_0x0027:
            r9 = move-exception
            goto L_0x005c
        L_0x0029:
            com.mbridge.msdk.foundation.controller.c r1 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x0027 }
            android.content.Context r1 = r1.d()     // Catch:{ Exception -> 0x0027 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0027 }
            r2.<init>(r0)     // Catch:{ Exception -> 0x0027 }
            r2.append(r7)     // Catch:{ Exception -> 0x0027 }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x0027 }
            java.lang.String r3 = r9.getCampaignUnitId()     // Catch:{ Exception -> 0x0027 }
            boolean r4 = r9.isBidCampaign()     // Catch:{ Exception -> 0x0027 }
            java.lang.String r5 = r9.getRequestId()     // Catch:{ Exception -> 0x0027 }
            java.lang.String r6 = r9.getRequestIdNotice()     // Catch:{ Exception -> 0x0027 }
            java.lang.String r9 = r9.getId()     // Catch:{ Exception -> 0x0027 }
            r0 = r1
            r1 = r2
            r2 = r3
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r9
            com.mbridge.msdk.foundation.same.report.j.a(r0, r1, r2, r3, r4, r5, r6, r7)     // Catch:{ Exception -> 0x0027 }
            goto L_0x0065
        L_0x005c:
            java.lang.String r9 = r9.getMessage()
            java.lang.String r0 = "MBridgeBaseView"
            com.mbridge.msdk.foundation.tools.o0.b(r0, r9)
        L_0x0065:
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch:{ JSONException -> 0x007b }
            r9.<init>()     // Catch:{ JSONException -> 0x007b }
            java.lang.String r0 = com.mbridge.msdk.foundation.same.a.j     // Catch:{ JSONException -> 0x0079 }
            org.json.JSONObject r10 = r8.a(r10)     // Catch:{ JSONException -> 0x0079 }
            r9.put(r0, r10)     // Catch:{ JSONException -> 0x0079 }
            java.lang.String r10 = "camp_position"
            r9.put(r10, r11)     // Catch:{ JSONException -> 0x0079 }
            goto L_0x0081
        L_0x0079:
            r10 = move-exception
            goto L_0x007e
        L_0x007b:
            r9 = move-exception
            r10 = r9
            r9 = 0
        L_0x007e:
            r10.printStackTrace()
        L_0x0081:
            com.mbridge.msdk.video.module.listener.a r10 = r8.notifyListener
            if (r10 == 0) goto L_0x008a
            r11 = 105(0x69, float:1.47E-43)
            r10.a(r11, r9)
        L_0x008a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.dynview.widget.MBridgeOrderCampView.a(com.mbridge.msdk.foundation.entity.CampaignEx, int, int):void");
    }

    public MBridgeOrderCampView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public class b implements com.mbridge.msdk.video.dynview.listener.h {
        final /* synthetic */ ViewGroup a;

        public b(ViewGroup viewGroup) {
            this.a = viewGroup;
        }

        public void a(com.mbridge.msdk.video.dynview.a aVar) {
            if (aVar != null) {
                try {
                    MBridgeOrderCampView.this.m.addView(aVar.b());
                    boolean unused = MBridgeOrderCampView.this.v = aVar.c();
                    this.a.removeAllViews();
                    this.a.addView(MBridgeOrderCampView.this.m);
                    f.a(com.mbridge.msdk.foundation.controller.c.m().d(), (List<CampaignEx>) MBridgeOrderCampView.this.n, ((CampaignEx) MBridgeOrderCampView.this.n.get(0)).getCampaignUnitId());
                    MBridgeOrderCampView.this.setViewStatus();
                    if (MBridgeOrderCampView.this.x != null) {
                        MBridgeOrderCampView.this.x.a();
                    }
                } catch (Exception e) {
                    o0.b(MBridgeBaseView.TAG, e.getMessage());
                }
            }
        }

        public void a(com.mbridge.msdk.video.dynview.error.a aVar) {
            try {
                f.a(com.mbridge.msdk.foundation.controller.c.m().d(), (List<CampaignEx>) MBridgeOrderCampView.this.n, ((CampaignEx) MBridgeOrderCampView.this.n.get(0)).getCampaignUnitId(), aVar.c());
                if (MBridgeOrderCampView.this.x != null) {
                    MBridgeOrderCampView.this.x.b();
                }
            } catch (Exception e) {
                o0.b(MBridgeBaseView.TAG, e.getMessage());
            }
        }
    }
}
