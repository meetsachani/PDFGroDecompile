package com.mbridge.msdk.advanced.manager;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.advanced.middle.d;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.s0;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.NativeListener;

public class c extends a {

    public class a implements NativeListener.TrackingExListener {
        final /* synthetic */ CampaignEx a;

        public a(CampaignEx campaignEx) {
            this.a = campaignEx;
        }

        public void onDismissLoading(Campaign campaign) {
        }

        public void onDownloadFinish(Campaign campaign) {
        }

        public void onDownloadProgress(int i) {
        }

        public void onDownloadStart(Campaign campaign) {
        }

        public void onFinishRedirection(Campaign campaign, String str) {
            if (campaign != null) {
                s0.a(campaign, c.this.c);
            }
        }

        public boolean onInterceptDefaultLoadingDialog() {
            return false;
        }

        public void onLeaveApp() {
            c cVar = c.this;
            d dVar = cVar.d;
            if (dVar != null) {
                dVar.d(cVar.l);
            }
        }

        public void onRedirectionFailed(Campaign campaign, String str) {
            if (campaign != null) {
                s0.a(campaign, c.this.c);
            }
        }

        public void onShowLoading(Campaign campaign) {
        }

        public void onStartRedirection(Campaign campaign, String str) {
            s0.b(this.a, c.this.c);
        }
    }

    public c(Context context, String str, String str2) {
        super(context, str, str2);
    }

    public void a(CampaignEx campaignEx, boolean z, String str) {
        if (this.e == null) {
            this.e = new com.mbridge.msdk.click.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.j);
        }
        this.e.a((NativeListener.NativeTrackingListener) new a(campaignEx));
        if (z && !TextUtils.isEmpty(str)) {
            com.mbridge.msdk.advanced.report.a.a(campaignEx, this.j, str);
        }
        campaignEx.setCampaignUnitId(this.j);
        this.e.a(campaignEx);
        if (!this.f5399b.isReportClick()) {
            this.f5399b.setReportClick(true);
            com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx);
        }
        d dVar = this.d;
        if (dVar != null) {
            dVar.b(this.l);
        }
    }
}
