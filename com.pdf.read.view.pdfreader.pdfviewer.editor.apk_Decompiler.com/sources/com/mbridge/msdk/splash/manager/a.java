package com.mbridge.msdk.splash.manager;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.dycreator.bridge.MBSplashData;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.feedback.b;
import com.mbridge.msdk.foundation.tools.x;
import com.mbridge.msdk.splash.common.c;
import com.mbridge.msdk.splash.view.MBSplashNativeView;
import com.mbridge.msdk.splash.view.MBSplashView;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public class a {

    /* renamed from: com.mbridge.msdk.splash.manager.a$a  reason: collision with other inner class name */
    public class C0226a implements com.mbridge.msdk.foundation.feedback.a {
        final /* synthetic */ com.mbridge.msdk.splash.middle.a a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f5856b;

        public C0226a(com.mbridge.msdk.splash.middle.a aVar, int i) {
            this.a = aVar;
            this.f5856b = i;
        }

        public void a() {
        }

        public void close() {
            this.a.a(2, this.f5856b);
        }

        public void a(String str) {
            this.a.a(2, this.f5856b);
        }
    }

    public void a(List<String> list, MBSplashView mBSplashView, c cVar, com.mbridge.msdk.splash.inter.a aVar) {
        throw null;
    }

    public void a(MBSplashView mBSplashView, c cVar, com.mbridge.msdk.splash.inter.a aVar) {
        String str;
        Context context = mBSplashView.getContext();
        if (context == null) {
            context = com.mbridge.msdk.foundation.controller.c.m().d();
        }
        if (cVar != null || aVar == null) {
            if (cVar == null || cVar.b() == null) {
                str = "";
            } else {
                str = x.a(cVar.b().getAdZip());
            }
            if (TextUtils.isEmpty(str)) {
                a(context, mBSplashView, cVar, aVar);
            } else if (cVar != null && cVar.b() != null) {
                if (!TextUtils.isEmpty(cVar.b().getAdZip())) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(str);
                        a((List<String>) arrayList, mBSplashView, cVar, aVar);
                    } catch (Exception unused) {
                        a(context, mBSplashView, cVar, aVar);
                    }
                } else {
                    a(context, mBSplashView, cVar, aVar);
                }
            }
        } else {
            aVar.onError("The render parameters is unavailable.");
        }
    }

    public void a(com.mbridge.msdk.splash.middle.a aVar, CampaignEx campaignEx, com.mbridge.msdk.dycreator.viewdata.base.a aVar2) {
        if (campaignEx != null) {
            String campaignUnitId = campaignEx.getCampaignUnitId();
            String requestId = campaignEx.getRequestId();
            int currentCountDown = aVar2 != null ? aVar2.getEffectData().getCurrentCountDown() : 0;
            aVar.a(1, currentCountDown);
            b b2 = b.b();
            com.mbridge.msdk.foundation.feedback.bean.a b3 = b2.b(campaignUnitId + "_" + requestId);
            if (b3 != null) {
                b3.a(campaignEx);
                b.b().a(C0810OooO0o.OooO0oo(campaignUnitId, "_", requestId), (com.mbridge.msdk.foundation.feedback.a) new C0226a(aVar, currentCountDown));
                b3.p();
            }
        }
    }

    public void a(com.mbridge.msdk.dycreator.viewdata.base.a aVar, com.mbridge.msdk.splash.middle.a aVar2, CampaignEx campaignEx) {
        int i;
        float f;
        float f2;
        if (aVar == null || !(aVar instanceof MBSplashData)) {
            f2 = 0.0f;
            i = 0;
            f = 0.0f;
        } else {
            MBSplashData mBSplashData = (MBSplashData) aVar;
            f2 = mBSplashData.getxInScreen();
            f = mBSplashData.getyInScreen();
            i = mBSplashData.getClickType();
        }
        if (aVar2 != null) {
            try {
                aVar2.a(com.mbridge.msdk.splash.common.util.a.a(com.mbridge.msdk.splash.common.util.a.a(i, f2, f), campaignEx));
            } catch (Throwable th) {
                th.printStackTrace();
                aVar2.a(campaignEx);
            }
        }
    }

    public void a(Context context, MBSplashView mBSplashView, c cVar, com.mbridge.msdk.splash.inter.a aVar) {
        try {
            MBSplashNativeView mBSplashNativeView = new MBSplashNativeView(context, mBSplashView, cVar);
            if (aVar != null) {
                aVar.a(mBSplashNativeView);
            }
        } catch (Throwable unused) {
            if (aVar != null) {
                aVar.onError("View render error.");
            }
        }
    }
}
