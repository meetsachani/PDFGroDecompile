package com.mbridge.msdk.mbnative.listener;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.out.NativeListener;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class a implements NativeListener.NativeAdListener {
    private NativeListener.NativeAdListener a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f5730b = false;
    private String c;
    private Context d;
    private boolean e;

    public a() {
    }

    public void a(boolean z) {
        this.e = z;
    }

    public void b() {
        this.f5730b = true;
    }

    public void onAdClick(Campaign campaign) {
        NativeListener.NativeAdListener nativeAdListener = this.a;
        if (nativeAdListener != null) {
            nativeAdListener.onAdClick(campaign);
        }
    }

    public void onAdFramesLoaded(List<Frame> list) {
        NativeListener.NativeAdListener nativeAdListener = this.a;
        if (nativeAdListener != null) {
            nativeAdListener.onAdFramesLoaded(list);
        }
    }

    public void onAdLoadError(String str) {
        this.f5730b = false;
        NativeListener.NativeAdListener nativeAdListener = this.a;
        if (nativeAdListener != null) {
            nativeAdListener.onAdLoadError(str);
            if (this.d == null) {
                this.d = c.m().d();
            }
            if (!TextUtils.isEmpty(this.c)) {
                com.mbridge.msdk.mbnative.report.a.a(this.d, str, this.c, this.e, (CampaignEx) null);
            }
        }
    }

    public void onAdLoaded(List<Campaign> list, int i) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        try {
            this.f5730b = false;
            synchronized (list) {
                copyOnWriteArrayList = new CopyOnWriteArrayList(list);
            }
            if (this.a == null) {
                return;
            }
            if (copyOnWriteArrayList.size() > 0) {
                this.a.onAdLoaded(copyOnWriteArrayList, i);
            } else {
                this.a.onAdLoaded(list, i);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void onLoggingImpression(int i) {
        NativeListener.NativeAdListener nativeAdListener = this.a;
        if (nativeAdListener != null) {
            nativeAdListener.onLoggingImpression(i);
        }
    }

    public void a(String str) {
        this.c = str;
    }

    public a(NativeListener.NativeAdListener nativeAdListener) {
        this.a = nativeAdListener;
    }

    public boolean a() {
        return this.f5730b;
    }

    public void a(CampaignEx campaignEx, String str) {
        this.f5730b = false;
        NativeListener.NativeAdListener nativeAdListener = this.a;
        if (nativeAdListener != null) {
            nativeAdListener.onAdLoadError(str);
            if (this.d == null) {
                this.d = c.m().d();
            }
            if (!TextUtils.isEmpty(this.c)) {
                com.mbridge.msdk.mbnative.report.a.a(this.d, str, this.c, this.e, campaignEx);
            }
        }
    }
}
