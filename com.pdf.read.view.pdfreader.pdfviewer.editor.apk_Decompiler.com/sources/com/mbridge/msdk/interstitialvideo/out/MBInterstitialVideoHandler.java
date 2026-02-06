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
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.videocommon.listener.InterVideoOutListener;

@Deprecated
public class MBInterstitialVideoHandler {
    private String a;

    /* renamed from: b  reason: collision with root package name */
    private a f5671b;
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
    private int m;
    private int n;
    private int o;

    public MBInterstitialVideoHandler(Context context, String str, String str2) {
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
        this.c = str2;
        this.a = str;
        a();
    }

    private void b(String str, String str2) {
        try {
            if (this.f5671b == null) {
                a aVar = new a();
                this.f5671b = aVar;
                aVar.d(true);
                this.f5671b.c(str, str2);
                h.b().g(str2);
            }
        } catch (Throwable th) {
            o0.b("MBRewardVideoHandler", th.getMessage(), th);
        }
    }

    public void clearVideoCache() {
        try {
            a aVar = this.f5671b;
            if (aVar != null) {
                aVar.e();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public String getCreativeIdWithUnitId() {
        a aVar = this.f5671b;
        return aVar != null ? aVar.j() : "";
    }

    public String getRequestId() {
        a aVar = this.f5671b;
        return aVar != null ? aVar.m() : "";
    }

    public boolean isReady() {
        a();
        a aVar = this.f5671b;
        if (aVar != null) {
            return aVar.c(true);
        }
        return false;
    }

    public void load() {
        a();
        if (this.f5671b != null) {
            this.f5671b.a(true, d.b().a(0, (int) MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.c, true, 2));
        }
    }

    public void loadFormSelfFilling() {
        a();
        if (this.f5671b != null) {
            this.f5671b.a(false, d.b().a(0, (int) MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.c, true, 1));
        }
    }

    public void playVideoMute(int i2) {
        this.i = i2;
        a aVar = this.f5671b;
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
        MBridgeGlobalCommon.setAlertDialogText(this.c, str, str2, str3, str4);
    }

    public void setIVRewardEnable(int i2, int i3) {
        this.m = i2;
        this.n = i3;
        this.o = com.mbridge.msdk.foundation.same.a.K;
        this.l = true;
        b();
    }

    public void setInterstitialVideoListener(InterstitialVideoListener interstitialVideoListener) {
        this.h = interstitialVideoListener;
        this.j = true;
        a aVar = this.f5671b;
        if (aVar != null && !aVar.u()) {
            this.f5671b.a((InterVideoOutListener) new com.mbridge.msdk.interstitialvideo.listener.a(interstitialVideoListener));
            this.j = false;
        }
    }

    @Deprecated
    public void setRewardVideoListener(InterstitialVideoListener interstitialVideoListener) {
        this.h = interstitialVideoListener;
        this.j = true;
        a aVar = this.f5671b;
        if (aVar != null && !aVar.u()) {
            this.f5671b.a((InterVideoOutListener) new com.mbridge.msdk.interstitialvideo.listener.a(interstitialVideoListener));
            this.j = false;
        }
    }

    public void show() {
        a();
        if (this.f5671b != null) {
            this.f5671b.a((String) null, (String) null, (String) null, d.b().a(0, (int) MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.c, false, -1));
        }
    }

    public void setIVRewardEnable(int i2, double d2) {
        this.m = i2;
        this.n = (int) (d2 * 100.0d);
        this.o = com.mbridge.msdk.foundation.same.a.J;
        this.l = true;
        b();
    }

    private void a() {
        a aVar;
        if (this.f5671b == null) {
            b(this.a, this.c);
        }
        if (this.j) {
            this.f5671b.a((InterVideoOutListener) new com.mbridge.msdk.interstitialvideo.listener.a(this.h, this.c, false));
            this.j = false;
        }
        if (this.k) {
            this.f5671b.a(this.d, this.e, this.f, this.g);
            this.k = false;
        }
        if (this.l && (aVar = this.f5671b) != null) {
            aVar.a(this.m, this.o, this.n);
            this.l = false;
        }
    }

    private void b() {
        a aVar = this.f5671b;
        if (aVar != null) {
            aVar.a(this.m, this.o, this.n);
        }
    }

    public MBInterstitialVideoHandler(String str, String str2) {
        a(str, str2);
    }
}
