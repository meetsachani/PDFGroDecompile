package com.grow.common.utilities.ads.all_ads.p000native;

import android.content.Context;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.grow.common.utilities.ads.CommonAdModelListener;
import com.grow.common.utilities.ads.NativeAdListener;
import com.grow.common.utilities.ads.model.AdDataModel;
import com.grow.common.utilities.debug.auto.AdAutoLogger;
import com.grow.common.utilities.debug.model.AdDebugInfo;
import java.util.Date;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0o0OO.C6261SJowARcXwM;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.grow.common.utilities.ads.all_ads.native.NativeAdsAllLoader$loadNativeAdInList$1", f = "NativeAdsAllLoader.kt", l = {}, m = "invokeSuspend")
/* renamed from: com.grow.common.utilities.ads.all_ads.native.NativeAdsAllLoader$loadNativeAdInList$1  reason: invalid package */
final class NativeAdsAllLoader$loadNativeAdInList$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ String $actName;
    final /* synthetic */ String $adId;
    final /* synthetic */ long $adLoadStartTime;
    final /* synthetic */ String $adsNative;
    final /* synthetic */ Function0<Unit> $cachedCallback;
    final /* synthetic */ String $click;
    final /* synthetic */ String $close;
    final /* synthetic */ CommonAdModelListener $commonAdModelListener;
    final /* synthetic */ Context $context;
    final /* synthetic */ AdDataModel $dataItem;
    final /* synthetic */ String $failToLoad;
    final /* synthetic */ String $impression;
    final /* synthetic */ String $keyForAdIDFromNativeAdIdModelMap;
    final /* synthetic */ String $load;
    final /* synthetic */ NativeAdListener $nativeAdListener;
    final /* synthetic */ String $open;
    final /* synthetic */ int $position;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NativeAdsAllLoader$loadNativeAdInList$1(AdDataModel adDataModel, Context context, String str, String str2, String str3, long j, CommonAdModelListener commonAdModelListener, int i, NativeAdListener nativeAdListener, String str4, String str5, Function0<Unit> function0, String str6, String str7, String str8, String str9, String str10, C9872eyd3OXAZgV<? super NativeAdsAllLoader$loadNativeAdInList$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$dataItem = adDataModel;
        this.$context = context;
        this.$adId = str;
        this.$keyForAdIDFromNativeAdIdModelMap = str2;
        this.$actName = str3;
        this.$adLoadStartTime = j;
        this.$commonAdModelListener = commonAdModelListener;
        this.$position = i;
        this.$nativeAdListener = nativeAdListener;
        this.$adsNative = str4;
        this.$failToLoad = str5;
        this.$cachedCallback = function0;
        this.$click = str6;
        this.$load = str7;
        this.$close = str8;
        this.$open = str9;
        this.$impression = str10;
    }

    /* access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(AdDataModel adDataModel, String str, String str2, String str3, long j, Context context, CommonAdModelListener commonAdModelListener, int i, NativeAdListener nativeAdListener, NativeAd nativeAd) {
        AdDataModel adDataModel2 = adDataModel;
        CommonAdModelListener commonAdModelListener2 = commonAdModelListener;
        if (adDataModel2 != null) {
            adDataModel.setMNativeAdId(str);
        }
        String str4 = str2;
        if (adDataModel2 != null) {
            adDataModel.setMAdUnitName(str2);
        }
        if (adDataModel2 != null) {
            adDataModel.setAdLoading(false);
        }
        if (adDataModel2 != null) {
            adDataModel.setMNativeAd(nativeAd);
        }
        if (adDataModel2 != null) {
            String str5 = str3;
            adDataModel.setOldActName(str3);
        }
        if (adDataModel2 != null) {
            adDataModel.setCurrentActName((String) null);
        }
        if (adDataModel2 != null) {
            adDataModel.setCallback((Function0<Unit>) null);
        }
        if (adDataModel2 != null) {
            adDataModel.setLoadedTime(new Date().getTime());
        }
        AdAutoLogger.INSTANCE.logAdLoadSuccess(context, AdDebugInfo.TYPE_NATIVE, str, str2, System.currentTimeMillis() - j);
        if (commonAdModelListener2 != null) {
            commonAdModelListener2.onLoadData(adDataModel, i);
        }
        if (nativeAdListener != null) {
            nativeAdListener.onAdLoad();
        }
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new NativeAdsAllLoader$loadNativeAdInList$1(this.$dataItem, this.$context, this.$adId, this.$keyForAdIDFromNativeAdIdModelMap, this.$actName, this.$adLoadStartTime, this.$commonAdModelListener, this.$position, this.$nativeAdListener, this.$adsNative, this.$failToLoad, this.$cachedCallback, this.$click, this.$load, this.$close, this.$open, this.$impression, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            AdDataModel adDataModel = this.$dataItem;
            if (adDataModel != null) {
                adDataModel.setAdLoading(true);
            }
            AdLoader.Builder forNativeAd = new AdLoader.Builder(this.$context, this.$adId).forNativeAd(new HISPj7KHQ7(this.$dataItem, this.$adId, this.$keyForAdIDFromNativeAdIdModelMap, this.$actName, this.$adLoadStartTime, this.$context, this.$commonAdModelListener, this.$position, this.$nativeAdListener));
            C6261SJowARcXwM sJowARcXwM = r3;
            C6261SJowARcXwM sJowARcXwM2 = new C6261SJowARcXwM(this.$adsNative, this.$failToLoad, this.$dataItem, this.$actName, this.$adId, this.$adLoadStartTime, this.$context, this.$keyForAdIDFromNativeAdIdModelMap, this.$commonAdModelListener, this.$position, this.$nativeAdListener, this.$cachedCallback, this.$click, this.$load, this.$close, this.$open, this.$impression);
            forNativeAd.withAdListener(sJowARcXwM).withNativeAdOptions(new NativeAdOptions.Builder().setAdChoicesPlacement(1).build()).build().loadAd(new AdRequest.Builder().build());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((NativeAdsAllLoader$loadNativeAdInList$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
