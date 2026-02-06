package com.grow.common.utilities.ads.all_ads.p000native;

import android.content.Context;
import com.google.android.gms.ads.nativead.NativeAd;
import com.grow.common.utilities.ads.CommonAdModelListener;
import com.grow.common.utilities.ads.NativeAdListener;
import com.grow.common.utilities.ads.model.AdDataModel;

/* renamed from: com.grow.common.utilities.ads.all_ads.native.HISPj7KHQ7  reason: invalid package */
public final /* synthetic */ class HISPj7KHQ7 implements NativeAd.OnNativeAdLoadedListener {
    public final /* synthetic */ String BsUTWEAMAI;
    public final /* synthetic */ String DxDJysLV5r;
    public final /* synthetic */ int HISPj7KHQ7 = 0;
    public final /* synthetic */ NativeAdListener OooO00o;
    public final /* synthetic */ Context OyIbF7L6XB;
    public final /* synthetic */ CommonAdModelListener R7N8DF4OVS;
    public final /* synthetic */ long SJowARcXwM;
    public final /* synthetic */ AdDataModel Wja3o2vx62;
    public final /* synthetic */ int cWbN6pumKk;
    public final /* synthetic */ String eyd3OXAZgV;

    public /* synthetic */ HISPj7KHQ7(AdDataModel adDataModel, String str, String str2, String str3, long j, Context context, CommonAdModelListener commonAdModelListener, int i, NativeAdListener nativeAdListener) {
        this.Wja3o2vx62 = adDataModel;
        this.eyd3OXAZgV = str;
        this.DxDJysLV5r = str2;
        this.BsUTWEAMAI = str3;
        this.SJowARcXwM = j;
        this.OyIbF7L6XB = context;
        this.R7N8DF4OVS = commonAdModelListener;
        this.cWbN6pumKk = i;
        this.OooO00o = nativeAdListener;
    }

    public final void onNativeAdLoaded(NativeAd nativeAd) {
        switch (this.HISPj7KHQ7) {
            case 0:
                int i = this.cWbN6pumKk;
                NativeAdListener nativeAdListener = this.OooO00o;
                NativeAdsAllLoader$loadNativeAdInList$1.invokeSuspend$lambda$0(this.Wja3o2vx62, this.eyd3OXAZgV, this.DxDJysLV5r, this.BsUTWEAMAI, this.SJowARcXwM, this.OyIbF7L6XB, this.R7N8DF4OVS, i, nativeAdListener, nativeAd);
                return;
            default:
                Context context = this.OyIbF7L6XB;
                NativeAdListener nativeAdListener2 = this.OooO00o;
                SingleNativeAdsAllLoader$loadNativeAdInList$1.invokeSuspend$lambda$0(this.Wja3o2vx62, this.eyd3OXAZgV, this.DxDJysLV5r, this.BsUTWEAMAI, this.R7N8DF4OVS, this.cWbN6pumKk, this.SJowARcXwM, context, nativeAdListener2, nativeAd);
                return;
        }
    }

    public /* synthetic */ HISPj7KHQ7(AdDataModel adDataModel, String str, String str2, String str3, CommonAdModelListener commonAdModelListener, int i, long j, Context context, NativeAdListener nativeAdListener) {
        this.Wja3o2vx62 = adDataModel;
        this.eyd3OXAZgV = str;
        this.DxDJysLV5r = str2;
        this.BsUTWEAMAI = str3;
        this.R7N8DF4OVS = commonAdModelListener;
        this.cWbN6pumKk = i;
        this.SJowARcXwM = j;
        this.OyIbF7L6XB = context;
        this.OooO00o = nativeAdListener;
    }
}
