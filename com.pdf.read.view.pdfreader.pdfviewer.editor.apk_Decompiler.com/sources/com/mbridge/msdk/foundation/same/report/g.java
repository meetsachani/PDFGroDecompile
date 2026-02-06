package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.m;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.tools.f;
import com.mbridge.msdk.foundation.tools.k0;

public class g {
    private static Handler a = new Handler(Looper.getMainLooper());

    public static void a(String str, CampaignEx campaignEx, String str2, String str3, String str4) {
        if (campaignEx != null && campaignEx.isMraid()) {
            int i = 1;
            if (!(!TextUtils.isEmpty(campaignEx.getMraid()))) {
                i = 3;
            }
            m mVar = new m(str, i, "0", "", campaignEx.getId(), str3, str2, String.valueOf(campaignEx.getKeyIaRst()));
            mVar.b(campaignEx.getId());
            mVar.n(campaignEx.getRequestId());
            mVar.k(campaignEx.getCurrentLocalRid());
            mVar.o(campaignEx.getRequestIdNotice());
            mVar.a(campaignEx.getAdSpaceT());
            mVar.a(str4);
            mVar.e(7);
            mVar.c(k0.s(c.m().d()));
            mVar.b(campaignEx.isMraid() ? m.N : m.O);
            d.b().a(mVar, campaignEx);
        }
    }

    public static void b(m mVar, Context context, String str) {
        o.c(mVar);
    }

    public static void c(m mVar, Context context, String str) {
        o.d(mVar);
    }

    public static void d(m mVar, Context context, String str) {
        if (mVar != null) {
            mVar.j("2000060");
            mVar.u(str);
            mVar.c(k0.s(context));
            o.h(mVar);
        }
    }

    public static void b(m mVar, String str, CampaignEx campaignEx) {
        if (mVar != null) {
            mVar.j("2000059");
            mVar.u(str);
            mVar.c(k0.s(c.m().d()));
            mVar.d(f.d());
            o.g(mVar);
        }
    }

    public static void a(m mVar, String str, CampaignEx campaignEx) {
        int adType;
        if (mVar != null) {
            mVar.d(f.d());
            if (campaignEx == null || !((adType = campaignEx.getAdType()) == 94 || adType == 287)) {
                o.f(mVar);
            } else {
                d.b().a(mVar, campaignEx);
            }
        }
    }

    public static void a(m mVar, Context context, String str) {
        if (mVar != null) {
            mVar.j("2000063");
            mVar.u(str);
            mVar.c(k0.s(context));
            o.e(mVar);
        }
    }
}
