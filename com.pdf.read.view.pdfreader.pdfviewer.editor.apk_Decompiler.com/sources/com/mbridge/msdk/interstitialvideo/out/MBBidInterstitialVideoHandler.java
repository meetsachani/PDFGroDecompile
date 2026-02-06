package com.mbridge.msdk.interstitialvideo.out;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.newreward.function.common.MBridgeGlobalCommon;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.mbridge.msdk.reward.controller.a;
import com.mbridge.msdk.videocommon.listener.InterVideoOutListener;

@Deprecated
public class MBBidInterstitialVideoHandler {
    private a a;

    /* renamed from: b  reason: collision with root package name */
    private String f5670b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private InterstitialVideoListener h;
    private int i = 2;
    private boolean j = false;
    private boolean k = false;
    private boolean l = false;
    private boolean m = false;
    private int n;
    private int o;
    private int p;

    public MBBidInterstitialVideoHandler(Context context, String str, String str2) {
        if (c.m().d() == null && context != null) {
            c.m().b(context);
        }
        a(str, str2);
    }

    private void a(String str, String str2) {
        String e2 = t0.e(str2);
        if (!TextUtils.isEmpty(e2)) {
            t0.b(str2, e2);
        }
        this.f5670b = str2;
        this.c = str;
        a();
    }

    private void b(String str, String str2) {
        try {
            if (this.a == null) {
                a aVar = new a();
                this.a = aVar;
                aVar.d(true);
                this.a.e(true);
                this.a.c(str, str2);
            }
        } catch (Throwable th) {
            o0.b("MBBidRewardVideoHandler", th.getMessage(), th);
        }
    }

    public void clearVideoCache() {
        try {
            a aVar = this.a;
            if (aVar != null) {
                aVar.e();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public String getCreativeIdWithUnitId() {
        a aVar = this.a;
        return aVar != null ? aVar.j() : "";
    }

    public String getRequestId() {
        a aVar = this.a;
        return aVar != null ? aVar.m() : "";
    }

    public boolean isBidReady() {
        a();
        a aVar = this.a;
        if (aVar != null) {
            return aVar.c(true);
        }
        return false;
    }

    public void loadFormSelfFilling() {
        a();
        if (this.a != null) {
            this.a.a(false, d.b().a(1, (int) MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.f5670b, true, 1));
        }
    }

    public void loadFromBid(String str) {
        a();
        if (this.a != null) {
            this.a.a(true, str, d.b().a(1, (int) MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.f5670b, true, 2));
        }
    }

    public void playVideoMute(int i2) {
        this.i = i2;
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(i2);
        }
    }

    public void setAlertDialogText(String str, String str2, String str3, String str4) {
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.k = true;
        this.l = true;
        MBridgeGlobalCommon.setAlertDialogText(this.f5670b, str, str2, str3, str4);
    }

    public void setIVRewardEnable(int i2, int i3) {
        this.n = i2;
        this.o = i3;
        this.p = com.mbridge.msdk.foundation.same.a.K;
        this.m = true;
        b();
    }

    public void setInterstitialVideoListener(InterstitialVideoListener interstitialVideoListener) {
        this.h = interstitialVideoListener;
        this.j = true;
        a aVar = this.a;
        if (aVar != null && !aVar.u()) {
            this.a.a((InterVideoOutListener) new com.mbridge.msdk.interstitialvideo.listener.a(interstitialVideoListener, this.f5670b, true));
            this.j = false;
        }
    }

    @Deprecated
    public void setRewardVideoListener(InterstitialVideoListener interstitialVideoListener) {
        this.h = interstitialVideoListener;
        this.j = true;
        a aVar = this.a;
        if (aVar != null && !aVar.u()) {
            this.a.a((InterVideoOutListener) new com.mbridge.msdk.interstitialvideo.listener.a(interstitialVideoListener, this.f5670b, true));
            this.j = false;
        }
    }

    public void showFromBid() {
        a();
        if (this.a != null) {
            this.a.a((String) null, (String) null, (String) null, d.b().a(1, (int) MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.f5670b, false, -1));
        }
    }

    public void setIVRewardEnable(int i2, double d2) {
        this.n = i2;
        this.o = (int) (d2 * 100.0d);
        this.p = com.mbridge.msdk.foundation.same.a.J;
        this.m = true;
        b();
    }

    private void a() {
        a aVar;
        if (this.a == null) {
            b(this.c, this.f5670b);
        }
        if (this.j) {
            a aVar2 = this.a;
            if (aVar2 != null) {
                aVar2.a((InterVideoOutListener) new com.mbridge.msdk.interstitialvideo.listener.a(this.h, this.f5670b, true));
            }
            this.j = false;
        }
        if (this.k) {
            a aVar3 = this.a;
            if (aVar3 != null) {
                aVar3.a(this.d, this.e, this.f, this.g);
            }
            this.k = false;
        }
        if (this.m && (aVar = this.a) != null) {
            aVar.a(this.n, this.p, this.o);
            this.m = false;
        }
    }

    private void b() {
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(this.n, this.p, this.o);
        }
    }

    public MBBidInterstitialVideoHandler(String str, String str2) {
        a(str, str2);
    }
}
