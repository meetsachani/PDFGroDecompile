package com.mbridge.msdk.advanced.middle;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.j;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.NativeAdvancedAdListener;
import java.util.ArrayList;
import java.util.List;

public class b {
    private NativeAdvancedAdListener a;

    /* renamed from: b  reason: collision with root package name */
    private c f5420b;
    private MBridgeIds c;
    private String d;
    private String e;

    public b(c cVar, MBridgeIds mBridgeIds) {
        this.f5420b = cVar;
        this.c = mBridgeIds;
        this.d = mBridgeIds.getUnitId();
    }

    public void a(NativeAdvancedAdListener nativeAdvancedAdListener) {
        this.a = nativeAdvancedAdListener;
    }

    public void a(String str) {
        this.e = str;
    }

    public void a(CampaignEx campaignEx, int i) {
        c cVar;
        o0.b("NativeAdvancedLoadManager", "onLoadSuccessed: " + i);
        c cVar2 = this.f5420b;
        if (cVar2 != null && cVar2.g() && campaignEx != null) {
            NativeAdvancedAdListener nativeAdvancedAdListener = this.a;
            if (!(nativeAdvancedAdListener == null || this.f5420b == null)) {
                nativeAdvancedAdListener.onLoadSuccessed(this.c);
            }
            this.f5420b.a(false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(campaignEx);
            j.a(c.m().d(), (List<CampaignEx>) arrayList, this.d, campaignEx.isBidCampaign());
            if (i == 2 && (cVar = this.f5420b) != null) {
                cVar.a(campaignEx, true);
            }
        }
    }

    public void a(com.mbridge.msdk.foundation.error.b bVar, int i) {
        c cVar = this.f5420b;
        if (cVar != null && cVar.g()) {
            String str = "";
            if (bVar != null) {
                String g = bVar.g();
                if (!TextUtils.isEmpty(g)) {
                    str = g;
                }
            }
            NativeAdvancedAdListener nativeAdvancedAdListener = this.a;
            if (nativeAdvancedAdListener != null) {
                nativeAdvancedAdListener.onLoadFailed(this.c, str);
            }
            this.f5420b.a(false);
            j.a(c.m().d(), str, this.d, !TextUtils.isEmpty(this.e), bVar != null ? bVar.a() : null);
        }
    }
}
