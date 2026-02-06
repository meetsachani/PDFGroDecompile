package com.mbridge.msdk.reward.adapter;

import android.text.TextUtils;
import com.ironsource.s;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.a;
import com.mbridge.msdk.foundation.same.buffer.b;
import com.mbridge.msdk.foundation.same.report.j;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.mbridge.msdk.videocommon.setting.c;

public class e {
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private final String f5814b;
    private final boolean c;
    private final c d;
    private final String e;

    public e(String str, String str2, boolean z, c cVar, String str3) {
        this.a = str;
        this.f5814b = str2;
        this.c = z;
        this.d = cVar;
        this.e = str3;
    }

    public com.mbridge.msdk.foundation.same.net.wrapper.e a(boolean z, String str, int i, String str2, String str3, String str4, String str5, boolean z2, int i2) {
        int i3;
        int i4;
        int i5 = i2;
        String b2 = com.mbridge.msdk.foundation.controller.c.m().b();
        String md5 = SameMD5.getMD5(com.mbridge.msdk.foundation.controller.c.m().b() + com.mbridge.msdk.foundation.controller.c.m().c());
        int i6 = z ? 2 : 3;
        c cVar = this.d;
        if (cVar != null) {
            i4 = cVar.e();
            i3 = this.d.b();
        } else {
            i4 = 0;
            i3 = 0;
        }
        String a2 = b.a(this.f5814b, s.j);
        int i7 = this.c ? MBSupportMuteAdType.INTERSTITIAL_VIDEO : 94;
        com.mbridge.msdk.foundation.same.net.wrapper.e eVar = new com.mbridge.msdk.foundation.same.net.wrapper.e();
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "app_id", b2);
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, MBridgeConstans.PROPERTIES_UNIT_ID, this.f5814b);
        if (!TextUtils.isEmpty(this.a)) {
            com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, MBridgeConstans.PLACEMENT_ID, this.a);
        }
        String str6 = "";
        if (com.mbridge.msdk.util.b.a()) {
            com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "ttc_ids", str4 == null ? str6 : str4);
            com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "install_ids", str3 == null ? str6 : str3);
        }
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "sign", md5);
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "req_type", String.valueOf(i6));
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "ad_num", String.valueOf(i4));
        if (this.c) {
            i3 = 1;
        }
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "tnum", String.valueOf(i3));
        String str7 = "1";
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "only_impression", str7);
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "ping_mode", str7);
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, com.mbridge.msdk.foundation.same.net.wrapper.e.g, a2);
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, com.mbridge.msdk.foundation.same.net.wrapper.e.h, str == null ? str6 : str);
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, CampaignEx.JSON_KEY_AD_SOURCE_ID, String.valueOf(1));
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, com.mbridge.msdk.foundation.same.net.wrapper.e.i, str2 == null ? str6 : str2);
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "ad_type", String.valueOf(i7));
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "offset", String.valueOf(i));
        if (!TextUtils.isEmpty(str5)) {
            com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "token", str5);
        }
        if (this.c) {
            if (i5 == a.I || i5 == a.H) {
                com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "ivrwd", str7);
            } else {
                com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "ivrwd", "0");
            }
        }
        c cVar2 = this.d;
        if (cVar2 != null && !TextUtils.isEmpty(cVar2.a())) {
            com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "u_stid", this.d.a());
        }
        com.mbridge.msdk.videocommon.setting.a c2 = com.mbridge.msdk.videocommon.setting.b.b().c();
        if (c2 != null && !TextUtils.isEmpty(c2.a())) {
            com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "r_stid", c2.a());
        }
        if (!z2) {
            str7 = "0";
        }
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, "rw_plus", str7);
        String d2 = t0.d(this.f5814b);
        if (!TextUtils.isEmpty(d2)) {
            com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, j.f5602b, d2);
        }
        String str8 = this.e;
        if (str8 != null) {
            str6 = str8;
        }
        com.mbridge.msdk.foundation.same.net.utils.b.a(eVar, CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, str6);
        return eVar;
    }
}
