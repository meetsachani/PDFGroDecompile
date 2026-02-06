package com.mbridge.msdk.reward.controller;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.directory.e;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.reward.report.a;
import com.mbridge.msdk.videocommon.setting.b;
import java.util.concurrent.CopyOnWriteArrayList;

public class c implements Runnable {
    private final Context a;

    /* renamed from: b  reason: collision with root package name */
    private final String f5825b;

    public c(Context context, String str) {
        this.a = context;
        this.f5825b = str;
    }

    public void run() {
        CopyOnWriteArrayList<CampaignEx> c;
        if (this.a != null && !TextUtils.isEmpty(this.f5825b)) {
            try {
                a.a(this.a, this.f5825b);
                m0.a();
                m0.a(e.b(com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_700_RES));
                m0.a(e.b(com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_700_HTML));
                b.b().b(this.f5825b);
                if (!q0.a().a("c_d_v_w_i", false) && !TextUtils.isEmpty(this.f5825b) && (c = com.mbridge.msdk.videocommon.cache.a.a().c(this.f5825b, 1)) != null && c.size() > 0) {
                    com.mbridge.msdk.videocommon.download.b.getInstance().createUnitCache(this.a, this.f5825b, c, 94, (com.mbridge.msdk.videocommon.listener.a) null);
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("RewardVideoControllerInitTask", "initRewardVideoController task ", e);
                }
            }
        }
    }
}
