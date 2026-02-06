package com.mbridge.msdk.video.signal.container;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.widget.FrameLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.mbridge.msdk.video.signal.b;
import com.mbridge.msdk.video.signal.d;
import com.mbridge.msdk.video.signal.factory.IJSFactory;
import com.mbridge.msdk.video.signal.factory.a;
import com.mbridge.msdk.video.signal.g;
import com.mbridge.msdk.video.signal.i;
import com.mbridge.msdk.video.signal.impl.k;
import com.mbridge.msdk.video.signal.j;
import com.mbridge.msdk.videocommon.a;
import com.mbridge.msdk.videocommon.setting.c;
import org.json.JSONObject;

public abstract class AbstractJSContainer extends FrameLayout implements IJSFactory {
    private int a = 0;

    /* renamed from: b  reason: collision with root package name */
    private int f6229b = 1;
    /* access modifiers changed from: protected */
    public Activity c;
    /* access modifiers changed from: protected */
    public String d;
    /* access modifiers changed from: protected */
    public String e;
    /* access modifiers changed from: protected */
    public c f;
    protected String g;
    protected com.mbridge.msdk.videocommon.entity.c h;
    protected String i;
    protected int j = 2;
    /* access modifiers changed from: protected */
    public boolean k = false;
    protected boolean l = false;
    protected int m;
    protected int n;
    protected int o;
    /* access modifiers changed from: protected */
    public boolean p = false;
    protected IJSFactory q = new a();

    public AbstractJSContainer(Context context) {
        super(context);
    }

    private boolean i(int i2) {
        if (i2 != 1) {
            if (i2 == 2) {
                try {
                    this.c.setRequestedOrientation(11);
                    return true;
                } catch (Throwable th) {
                    o0.b("AbstractJSContainer", th.getMessage(), th);
                }
            }
            return false;
        }
        this.c.setRequestedOrientation(12);
        return true;
    }

    public void a(Object obj) {
        f.a().b(obj, h(this.a));
    }

    public void b(Object obj, String str) {
        f.a().b(obj, Base64.encodeToString(str.getBytes(), 2));
    }

    public b getActivityProxy() {
        return this.q.getActivityProxy();
    }

    public i getIJSRewardVideoV1() {
        return this.q.getIJSRewardVideoV1();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
        r0 = r1.f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String getInnerPlacementId() {
        /*
            r1 = this;
            java.lang.String r0 = r1.e
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x001d
            com.mbridge.msdk.videocommon.setting.c r0 = r1.f
            if (r0 == 0) goto L_0x001d
            java.lang.String r0 = r0.t()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x001d
            com.mbridge.msdk.videocommon.setting.c r0 = r1.f
            java.lang.String r0 = r0.t()
            return r0
        L_0x001d:
            java.lang.String r0 = r1.e
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.signal.container.AbstractJSContainer.getInnerPlacementId():java.lang.String");
    }

    public com.mbridge.msdk.video.signal.c getJSBTModule() {
        return this.q.getJSBTModule();
    }

    public d getJSCommon() {
        return this.q.getJSCommon();
    }

    public com.mbridge.msdk.video.signal.f getJSContainerModule() {
        return this.q.getJSContainerModule();
    }

    public g getJSNotifyProxy() {
        return this.q.getJSNotifyProxy();
    }

    public j getJSVideoModule() {
        return this.q.getJSVideoModule();
    }

    public String getPlacementId() {
        return this.e;
    }

    public String getUnitId() {
        return this.d;
    }

    public String h(int i2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i2);
            String jSONObject2 = jSONObject.toString();
            if (!TextUtils.isEmpty(jSONObject2)) {
                return Base64.encodeToString(jSONObject2.getBytes(), 2);
            }
        } catch (Throwable unused) {
            o0.b("AbstractJSContainer", "code to string is error");
        }
        return "";
    }

    public void onConfigurationChanged(Configuration configuration) {
        if (getJSCommon().a()) {
            getActivityProxy().a(configuration);
        }
    }

    public void onDestroy() {
        if (getJSCommon().a()) {
            getActivityProxy().b();
        }
    }

    public void onPause() {
        if (getJSCommon().a()) {
            getActivityProxy().g();
        }
        getActivityProxy().a(1);
    }

    public void onRestart() {
        if (getJSCommon().a()) {
            getActivityProxy().f();
        }
        getActivityProxy().a(4);
    }

    public void onResume() {
        if (!com.mbridge.msdk.foundation.feedback.b.f) {
            if (getJSCommon().a()) {
                getActivityProxy().d();
            }
            getActivityProxy().a(0);
        }
    }

    public void onStart() {
        if (getJSCommon().a()) {
            getActivityProxy().h();
        }
        getActivityProxy().a(2);
    }

    public void onStop() {
        if (getJSCommon().a()) {
            getActivityProxy().c();
        }
        getActivityProxy().a(3);
    }

    public void registerJsFactory(IJSFactory iJSFactory) {
        this.q = iJSFactory;
    }

    public void setActivity(Activity activity) {
        this.c = activity;
    }

    public void setBidCampaign(boolean z) {
        this.l = z;
    }

    public void setBigOffer(boolean z) {
        this.p = z;
    }

    public void setIV(boolean z) {
        this.k = z;
    }

    public void setIVRewardEnable(int i2, int i3, int i4) {
        this.m = i2;
        this.n = i3;
        this.o = i4;
    }

    public void setMute(int i2) {
        this.j = i2;
    }

    public void setPlacementId(String str) {
        this.e = str;
    }

    public void setReward(com.mbridge.msdk.videocommon.entity.c cVar) {
        this.h = cVar;
    }

    public void setRewardId(String str) {
        this.i = str;
    }

    public void setRewardUnitSetting(c cVar) {
        this.f = cVar;
    }

    public void setUnitId(String str) {
        this.d = str;
    }

    public void setUserId(String str) {
        this.g = str;
    }

    public void a(Object obj, String str) {
        f.a().a(obj, Base64.encodeToString(str.getBytes(), 2));
    }

    public void b(String str) {
        o0.b("AbstractJSContainer", str);
        Activity activity = this.c;
        if (activity != null) {
            activity.finish();
        }
    }

    public int a(CampaignEx campaignEx) {
        k b2 = b(campaignEx);
        if (b2 != null) {
            return b2.n();
        }
        return 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000a, code lost:
        r4 = r4.getRewardTemplateMode();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(com.mbridge.msdk.videocommon.setting.c r3, com.mbridge.msdk.foundation.entity.CampaignEx r4) {
        /*
            r2 = this;
            int r0 = r2.a((com.mbridge.msdk.foundation.entity.CampaignEx) r4)
            r1 = 1
            if (r0 != r1) goto L_0x0008
            return
        L_0x0008:
            if (r4 == 0) goto L_0x0019
            com.mbridge.msdk.foundation.entity.CampaignEx$c r4 = r4.getRewardTemplateMode()
            if (r4 == 0) goto L_0x0019
            int r4 = r4.b()
            boolean r4 = r2.i(r4)
            goto L_0x001a
        L_0x0019:
            r4 = 0
        L_0x001a:
            if (r4 != 0) goto L_0x0027
            if (r3 == 0) goto L_0x0027
            com.mbridge.msdk.videocommon.setting.c r3 = r2.f
            int r3 = r3.y()
            r2.i(r3)
        L_0x0027:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.signal.container.AbstractJSContainer.a(com.mbridge.msdk.videocommon.setting.c, com.mbridge.msdk.foundation.entity.CampaignEx):void");
    }

    public k b(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return null;
        }
        a.C0258a a2 = com.mbridge.msdk.videocommon.a.a(this.k ? MBSupportMuteAdType.INTERSTITIAL_VIDEO : 94, campaignEx);
        if (a2 != null && a2.c()) {
            WindVaneWebView b2 = a2.b();
            if (b2.getObject() instanceof k) {
                return (k) b2.getObject();
            }
        }
        return null;
    }

    public AbstractJSContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
