package com.mbridge.msdk.click;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.click.retry.a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.task.b;

public class e extends f {

    /* renamed from: b  reason: collision with root package name */
    JumpLoaderResult f5436b = null;
    private int c = 0;
    private String d = null;
    private int e;
    private g f = null;
    private boolean g = true;
    private b h;
    private p i;
    private Handler j = new Handler(Looper.getMainLooper());

    public e(Context context) {
        this.h = new b(context);
        this.i = new p(context);
    }

    public void a(String str, CampaignEx campaignEx, g gVar, String str2, boolean z, boolean z2, int i2) {
        String str3;
        this.d = str2;
        this.f = gVar;
        this.f5436b = null;
        this.e = i2;
        boolean z3 = false;
        if (campaignEx != null) {
            if (CampaignEx.CLICKMODE_ON.equals(campaignEx.getClick_mode()) || "6".equals(campaignEx.getClick_mode())) {
                z3 = true;
            }
            str3 = campaignEx.getId();
        } else {
            str3 = "";
        }
        String str4 = str3;
        this.i.a(str2, gVar, z3, str4, str, campaignEx, z, z2, i2);
    }

    public void a(String str, CampaignEx campaignEx, g gVar) {
        this.d = new String(campaignEx.getClickURL());
        this.f = gVar;
        this.f5436b = null;
        this.i.a(campaignEx.getClickURL(), gVar, CampaignEx.CLICKMODE_ON.equals(campaignEx.getClick_mode()) || "6".equals(campaignEx.getClick_mode()), campaignEx.getId(), str, campaignEx, true, false, a.p);
    }

    public void a() {
        this.g = false;
    }
}
