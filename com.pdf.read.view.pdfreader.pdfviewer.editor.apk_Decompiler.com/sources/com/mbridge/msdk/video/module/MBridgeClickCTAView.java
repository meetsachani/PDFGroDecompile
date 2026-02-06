package com.mbridge.msdk.video.module;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.j;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.video.dynview.listener.h;
import org.json.JSONException;
import org.json.JSONObject;

public class MBridgeClickCTAView extends MBridgeClickCTAViewDiff {
    public f ctaClickCallBack;
    private ViewGroup m;
    private ImageView n;
    private TextView o;
    /* access modifiers changed from: private */
    public TextView p;
    private String q;
    private float r;
    private float s;
    private int t;
    private ObjectAnimator u;

    public class b extends com.mbridge.msdk.widget.a {
        public b() {
        }

        public void a(View view) {
            MBridgeClickCTAView.this.getClass();
            MBridgeClickCTAView.this.e();
        }
    }

    public class c extends com.mbridge.msdk.widget.a {
        public c() {
        }

        public void a(View view) {
            MBridgeClickCTAView.this.getClass();
            MBridgeClickCTAView.this.e();
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        public void onClick(View view) {
        }
    }

    public class e extends com.mbridge.msdk.video.module.listener.impl.e {
        public e(ImageView imageView, CampaignEx campaignEx, String str) {
            super(imageView, campaignEx, str);
        }

        public void onFailedLoad(String str, String str2) {
            super.onFailedLoad(str, str2);
            MBridgeClickCTAView.this.g();
        }
    }

    public interface f {
    }

    public MBridgeClickCTAView(Context context) {
        super(context);
    }

    /* access modifiers changed from: private */
    public void e() {
        JSONObject jSONObject;
        JSONException e2;
        CampaignEx campaignEx = this.f6106b;
        if (campaignEx != null && campaignEx.isDynamicView()) {
            try {
                CampaignEx.c rewardTemplateMode = this.f6106b.getRewardTemplateMode();
                String str = "";
                if (rewardTemplateMode != null) {
                    str = rewardTemplateMode.f() + str;
                }
                j.a(com.mbridge.msdk.foundation.controller.c.m().d(), "cta_click", this.f6106b.getCampaignUnitId(), this.f6106b.isBidCampaign(), this.f6106b.getRequestId(), this.f6106b.getRequestIdNotice(), this.f6106b.getId(), str);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        try {
            jSONObject = new JSONObject();
            try {
                jSONObject.put(com.mbridge.msdk.foundation.same.a.j, a(0));
            } catch (JSONException e4) {
                e2 = e4;
            }
        } catch (JSONException e5) {
            e2 = e5;
            jSONObject = null;
            e2.printStackTrace();
            this.f6106b.setTriggerClickSource(1);
            this.f6106b.setClickTempSource(1);
            this.notifyListener.a(105, jSONObject);
        }
        this.f6106b.setTriggerClickSource(1);
        this.f6106b.setClickTempSource(1);
        this.notifyListener.a(105, jSONObject);
    }

    private void f() {
        int findLayout = findLayout("mbridge_reward_clickable_cta");
        if (g0.a(findLayout)) {
            this.c.inflate(findLayout, this);
            this.e = h();
            d();
            i();
        }
    }

    /* access modifiers changed from: private */
    public void g() {
        ImageView imageView = this.n;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public boolean h() {
        this.m = (ViewGroup) findViewById(findID("mbridge_viewgroup_ctaroot"));
        this.n = (ImageView) findViewById(findID("mbridge_iv_appicon"));
        this.o = (TextView) findViewById(findID("mbridge_tv_title"));
        TextView textView = (TextView) findViewById(findID("mbridge_tv_install"));
        this.ctaTv = textView;
        return isNotNULL(this.m, this.n, this.o, textView);
    }

    private void i() {
        setWrapContent();
    }

    public void d() {
        super.d();
        if (this.e) {
            CampaignEx campaignEx = this.f6106b;
            if (campaignEx != null && campaignEx.isDynamicView()) {
                setOnClickListener(new b());
            }
            this.ctaTv.setOnClickListener(new c());
            ImageView imageView = this.n;
            if (imageView != null) {
                imageView.setOnClickListener(new d());
            }
        }
    }

    public void init(Context context) {
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ObjectAnimator objectAnimator = this.u;
        if (objectAnimator != null) {
            try {
                objectAnimator.start();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ObjectAnimator objectAnimator = this.u;
        if (objectAnimator != null) {
            try {
                objectAnimator.cancel();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.r = motionEvent.getRawX();
        this.s = motionEvent.getRawY();
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void onSelfConfigurationChanged(Configuration configuration) {
        super.onSelfConfigurationChanged(configuration);
        this.t = configuration.orientation;
    }

    public void preLoadData(com.mbridge.msdk.video.signal.factory.b bVar) {
        CampaignEx campaignEx = this.f6106b;
        if (campaignEx != null) {
            if (campaignEx.isDynamicView()) {
                a((ViewGroup) this, this.f6106b);
            } else {
                f();
            }
            if (this.e) {
                if (com.mbridge.msdk.util.b.a()) {
                    setChinaCTAData();
                }
                this.ctaTv.setText(this.f6106b.getAdCall());
                if (!TextUtils.isEmpty(this.f6106b.getIconUrl())) {
                    com.mbridge.msdk.foundation.same.image.b.a(this.a.getApplicationContext()).a(this.f6106b.getIconUrl(), new e(this.n, this.f6106b, this.q));
                } else {
                    g();
                }
                if (this.o != null && !TextUtils.isEmpty(this.f6106b.getAppName())) {
                    this.o.setText(this.f6106b.getAppName());
                }
                if (this.p != null && !TextUtils.isEmpty(this.f6106b.getAppDesc())) {
                    this.p.setText(this.f6106b.getAppDesc());
                }
            }
        }
    }

    public void setCtaClickCallBack(f fVar) {
    }

    public void setObjectAnimator(ObjectAnimator objectAnimator) {
        this.u = objectAnimator;
    }

    public void setUnitId(String str) {
        this.q = str;
    }

    public MBridgeClickCTAView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void a(ViewGroup viewGroup, CampaignEx campaignEx) {
        com.mbridge.msdk.video.dynview.b.a().a(new com.mbridge.msdk.video.dynview.wrapper.c().a((View) viewGroup, campaignEx), new a(viewGroup));
    }

    public class a implements h {
        final /* synthetic */ ViewGroup a;

        public a(ViewGroup viewGroup) {
            this.a = viewGroup;
        }

        public void a(com.mbridge.msdk.video.dynview.a aVar) {
            if (aVar != null) {
                this.a.addView(aVar.b());
                MBridgeClickCTAView mBridgeClickCTAView = MBridgeClickCTAView.this;
                mBridgeClickCTAView.e = mBridgeClickCTAView.h();
                MBridgeClickCTAView mBridgeClickCTAView2 = MBridgeClickCTAView.this;
                TextView unused = mBridgeClickCTAView2.p = (TextView) mBridgeClickCTAView2.findViewById(mBridgeClickCTAView2.findID("mbridge_tv_desc"));
                MBridgeClickCTAView.this.d();
            }
        }

        public void a(com.mbridge.msdk.video.dynview.error.a aVar) {
            o0.b(MBridgeBaseView.TAG, "errorMsg:" + aVar.c());
        }
    }
}
