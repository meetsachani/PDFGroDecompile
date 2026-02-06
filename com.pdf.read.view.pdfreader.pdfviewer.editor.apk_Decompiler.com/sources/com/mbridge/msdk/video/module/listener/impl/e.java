package com.mbridge.msdk.video.module.listener.impl;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.d;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.m;
import com.mbridge.msdk.foundation.same.image.c;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class e implements c {
    protected ImageView a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public CampaignEx f6133b;
    /* access modifiers changed from: private */
    public String c;

    public class a implements Runnable {
        final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        public void run() {
            try {
                n a2 = n.a((f) g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
                if (e.this.f6133b == null) {
                    o0.a("ImageLoaderListener", "campaign is null");
                    return;
                }
                m mVar = new m();
                mVar.j("2000044");
                mVar.c(k0.s(com.mbridge.msdk.foundation.controller.c.m().d()));
                mVar.b(e.this.f6133b.getId());
                mVar.i(e.this.f6133b.getImageUrl());
                mVar.n(e.this.f6133b.getRequestId());
                mVar.o(e.this.f6133b.getRequestIdNotice());
                mVar.u(e.this.c);
                mVar.m(this.a);
                a2.a(mVar);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public e(ImageView imageView) {
        this.a = imageView;
    }

    public void onFailedLoad(String str, String str2) {
        a aVar = new a(str);
        if (d.a().e()) {
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(aVar);
        } else {
            aVar.run();
        }
        C5436HISPj7KHQ7.OooOOo("desc:", str, "ImageLoaderListener");
    }

    public void onSuccessLoad(Bitmap bitmap, String str) {
        if (bitmap == null) {
            try {
                o0.b("ImageLoaderListener", "bitmap=null");
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    th.printStackTrace();
                }
            }
        } else if (this.a != null && !bitmap.isRecycled()) {
            this.a.setImageBitmap(bitmap);
            this.a.setVisibility(0);
        }
    }

    public e(ImageView imageView, CampaignEx campaignEx, String str) {
        this.a = imageView;
        this.f6133b = campaignEx;
        this.c = str;
    }
}
