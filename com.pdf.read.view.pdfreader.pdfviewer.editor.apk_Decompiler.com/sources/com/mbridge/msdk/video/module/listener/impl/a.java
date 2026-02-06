package com.mbridge.msdk.video.module.listener.impl;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.click.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.o0;

public class a extends f {
    private Activity a;

    /* renamed from: b  reason: collision with root package name */
    private CampaignEx f6132b;

    public a(Activity activity, CampaignEx campaignEx) {
        this.a = activity;
        this.f6132b = campaignEx;
    }

    public void a(int i, Object obj) {
        super.a(i, obj);
        if (i == 106 && this.a != null && this.f6132b != null) {
            try {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                String a2 = c.a(this.f6132b.getClickURL(), "-999", "-999");
                if (!TextUtils.isEmpty(a2)) {
                    intent.setData(Uri.parse(a2));
                    this.a.startActivity(intent);
                }
            } catch (Throwable th) {
                o0.b("NotifyListener", th.getMessage(), th);
            }
            this.a.finish();
        }
    }
}
