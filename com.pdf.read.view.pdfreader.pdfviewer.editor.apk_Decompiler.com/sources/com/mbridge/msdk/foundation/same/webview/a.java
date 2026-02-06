package com.mbridge.msdk.foundation.same.webview;

import android.webkit.DownloadListener;
import com.mbridge.msdk.foundation.entity.CampaignEx;

public class a implements DownloadListener {
    private String a;

    /* renamed from: b  reason: collision with root package name */
    private CampaignEx f5614b;

    public a(CampaignEx campaignEx) {
        this.f5614b = campaignEx;
    }

    public void a(String str) {
        this.a = str;
    }

    public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
    }
}
