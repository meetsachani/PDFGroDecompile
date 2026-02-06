package com.mbridge.msdk.mbbanner.common.util;

import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.tools.o0;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class a {
    private static final String c = "a";
    private final Handler a = new Handler(Looper.getMainLooper());
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public boolean f5691b;

    /* renamed from: com.mbridge.msdk.mbbanner.common.util.a$a  reason: collision with other inner class name */
    public class C0191a implements Runnable {
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.listener.b a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f5692b;
        final /* synthetic */ CampaignUnit c;

        public C0191a(com.mbridge.msdk.mbbanner.common.listener.b bVar, String str, CampaignUnit campaignUnit) {
            this.a = bVar;
            this.f5692b = str;
            this.c = campaignUnit;
        }

        public void run() {
            com.mbridge.msdk.mbbanner.common.listener.b bVar = this.a;
            if (bVar != null) {
                bVar.a(this.f5692b, this.c, a.this.f5691b);
            }
        }
    }

    public class b implements Runnable {
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.listener.b a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.foundation.error.b f5693b;

        public b(com.mbridge.msdk.mbbanner.common.listener.b bVar, com.mbridge.msdk.foundation.error.b bVar2) {
            this.a = bVar;
            this.f5693b = bVar2;
        }

        public void run() {
            if (this.a != null) {
                this.f5693b.a(a.this.f5691b);
                this.a.a(this.f5693b);
            }
        }
    }

    public class c implements Runnable {
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.listener.b a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f5694b;
        final /* synthetic */ int c;

        public c(com.mbridge.msdk.mbbanner.common.listener.b bVar, String str, int i) {
            this.a = bVar;
            this.f5694b = str;
            this.c = i;
        }

        public void run() {
            com.mbridge.msdk.mbbanner.common.listener.b bVar = this.a;
            if (bVar != null) {
                bVar.a(this.f5694b, this.c, a.this.f5691b);
            }
        }
    }

    public class d implements Runnable {
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.listener.b a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.foundation.error.b f5695b;

        public d(com.mbridge.msdk.mbbanner.common.listener.b bVar, com.mbridge.msdk.foundation.error.b bVar2) {
            this.a = bVar;
            this.f5695b = bVar2;
        }

        public void run() {
            if (this.a != null) {
                this.f5695b.a(a.this.f5691b);
                this.a.b(this.f5695b);
            }
        }
    }

    public void b(com.mbridge.msdk.mbbanner.common.listener.b bVar, com.mbridge.msdk.foundation.error.b bVar2) {
        String str = c;
        o0.b(str, "postResourceFail unitId=" + bVar2);
        this.a.post(new d(bVar, bVar2));
    }

    public void a(boolean z) {
        this.f5691b = z;
    }

    public void a(com.mbridge.msdk.mbbanner.common.listener.b bVar, CampaignUnit campaignUnit, String str) {
        C5436HISPj7KHQ7.OooOOo("postCampaignSuccess unitId=", str, c);
        this.a.post(new C0191a(bVar, str, campaignUnit));
    }

    public void a(com.mbridge.msdk.mbbanner.common.listener.b bVar, com.mbridge.msdk.foundation.error.b bVar2) {
        this.a.post(new b(bVar, bVar2));
    }

    public void a(com.mbridge.msdk.mbbanner.common.listener.b bVar, String str, int i) {
        C5436HISPj7KHQ7.OooOOo("postResourceSuccess unitId=", str, c);
        this.a.post(new c(bVar, str, i));
    }
}
