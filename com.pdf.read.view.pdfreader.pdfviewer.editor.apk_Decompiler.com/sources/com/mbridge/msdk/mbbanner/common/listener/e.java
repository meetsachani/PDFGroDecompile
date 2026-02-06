package com.mbridge.msdk.mbbanner.common.listener;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.error.b;
import com.mbridge.msdk.setting.l;
import java.util.List;

public class e implements c {
    private c a;

    /* renamed from: b  reason: collision with root package name */
    private l f5677b;

    public e(c cVar, l lVar) {
        this.f5677b = lVar;
        this.a = cVar;
    }

    public void a(List<CampaignEx> list) {
        c cVar = this.a;
        if (cVar != null) {
            cVar.a(list);
        }
    }

    public void b() {
        c cVar = this.a;
        if (cVar != null) {
            cVar.b();
        }
    }

    public void c() {
        c cVar = this.a;
        if (cVar != null) {
            cVar.c();
        }
    }

    public void d() {
        c cVar = this.a;
        if (cVar != null) {
            cVar.d();
        }
    }

    public void onLeaveApp() {
        c cVar = this.a;
        if (cVar != null) {
            cVar.onLeaveApp();
        }
    }

    public void a(b bVar) {
        c cVar = this.a;
        if (cVar != null) {
            cVar.a(bVar);
        }
    }

    public void a() {
        c cVar = this.a;
        if (cVar != null) {
            cVar.a();
        }
    }

    public void a(CampaignEx campaignEx) {
        c cVar = this.a;
        if (cVar != null) {
            cVar.a(campaignEx);
        }
    }
}
