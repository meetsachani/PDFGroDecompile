package com.mbridge.msdk.video.module.listener.impl;

import android.net.Uri;
import android.text.TextUtils;
import com.ironsource.d9;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.module.report.b;
import com.mbridge.msdk.videocommon.download.a;
import com.mbridge.msdk.videocommon.entity.c;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class d extends k {
    public d(CampaignEx campaignEx, a aVar, c cVar, String str, String str2, com.mbridge.msdk.video.module.listener.a aVar2, int i, boolean z) {
        super(campaignEx, aVar, cVar, str, str2, aVar2, i, z);
    }

    public void a(int i, Object obj) {
        super.a(i, obj);
        if (this.a) {
            try {
                CampaignEx campaignEx = this.f6136b;
                if (campaignEx != null && campaignEx.getDynamicTempCode() == 5) {
                    a(obj.toString());
                }
            } catch (Exception unused) {
            }
            if (i == 105 || i == 106 || i == 113) {
                b.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f6136b);
                if (i != 105) {
                    String noticeUrl = this.f6136b.getNoticeUrl();
                    if (!TextUtils.isEmpty(noticeUrl)) {
                        if (!noticeUrl.contains(com.mbridge.msdk.foundation.same.a.m)) {
                            noticeUrl = C2371HISPj7KHQ7.OooO0oO(C2371HISPj7KHQ7.OooOO0o(noticeUrl, d9.i.c), com.mbridge.msdk.foundation.same.a.m, "=2");
                        } else {
                            String OooOO0O = C0810OooO0o.OooOO0O(new StringBuilder(), com.mbridge.msdk.foundation.same.a.m, d9.i.f4696b, Uri.parse(noticeUrl).getQueryParameter(com.mbridge.msdk.foundation.same.a.m));
                            noticeUrl = noticeUrl.replace(OooOO0O, com.mbridge.msdk.foundation.same.a.m + "=2");
                        }
                    }
                    com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f6136b, this.g, noticeUrl, true, false, com.mbridge.msdk.click.retry.a.o);
                }
            } else if (i != 122) {
                switch (i) {
                    case 109:
                        a(2);
                        b(2);
                        return;
                    case 110:
                        a(1);
                        b(1);
                        return;
                    case 111:
                        b(1);
                        return;
                    default:
                        return;
                }
            } else {
                g();
            }
        }
    }
}
