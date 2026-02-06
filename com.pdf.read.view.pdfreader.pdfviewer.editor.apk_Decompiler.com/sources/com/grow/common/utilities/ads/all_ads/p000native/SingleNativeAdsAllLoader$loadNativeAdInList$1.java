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
import kotlin.Pair;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0o0OO.C6258OooO0O0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.grow.common.utilities.ads.all_ads.native.SingleNativeAdsAllLoader$loadNativeAdInList$1", f = "SingleNativeAdsAllLoader.kt", l = {}, m = "invokeSuspend")
/* renamed from: com.grow.common.utilities.ads.all_ads.native.SingleNativeAdsAllLoader$loadNativeAdInList$1  reason: invalid package */
final class SingleNativeAdsAllLoader$loadNativeAdInList$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ String $actName;
    final /* synthetic */ String $adId;
    final /* synthetic */ long $adLoadStartTime;
    final /* synthetic */ Pair<String, String> $adUnitId;
    final /* synthetic */ String $adsNative;
    final /* synthetic */ String $click;
    final /* synthetic */ String $close;
    final /* synthetic */ CommonAdModelListener $commonAdModelListener;
    final /* synthetic */ Context $context;
    final /* synthetic */ AdDataModel $dataItem;
    final /* synthetic */ String $failToLoad;
    final /* synthetic */ String $impression;
    final /* synthetic */ boolean $isFirstTimeCalled;
    final /* synthetic */ String $keyForAdIDFromNativeAdIdModelMap;
    final /* synthetic */ String $load;
    final /* synthetic */ NativeAdListener $nativeAdListener;
    final /* synthetic */ String $open;
    final /* synthetic */ int $position;
    final /* synthetic */ boolean $wantToUseBackId;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SingleNativeAdsAllLoader$loadNativeAdInList$1(Context context, String str, AdDataModel adDataModel, String str2, String str3, CommonAdModelListener commonAdModelListener, int i, long j, NativeAdListener nativeAdListener, String str4, String str5, boolean z, boolean z2, Pair<String, String> pair, String str6, String str7, String str8, String str9, String str10, C9872eyd3OXAZgV<? super SingleNativeAdsAllLoader$loadNativeAdInList$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$context = context;
        this.$adId = str;
        this.$dataItem = adDataModel;
        this.$actName = str2;
        this.$keyForAdIDFromNativeAdIdModelMap = str3;
        this.$commonAdModelListener = commonAdModelListener;
        this.$position = i;
        this.$adLoadStartTime = j;
        this.$nativeAdListener = nativeAdListener;
        this.$adsNative = str4;
        this.$failToLoad = str5;
        this.$wantToUseBackId = z;
        this.$isFirstTimeCalled = z2;
        this.$adUnitId = pair;
        this.$click = str6;
        this.$load = str7;
        this.$close = str8;
        this.$open = str9;
        this.$impression = str10;
    }

    /* access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(AdDataModel adDataModel, String str, String str2, String str3, CommonAdModelListener commonAdModelListener, int i, long j, Context context, NativeAdListener nativeAdListener, NativeAd nativeAd) {
        AdDataModel adDataModel2 = adDataModel;
        String str4 = str3;
        CommonAdModelListener commonAdModelListener2 = commonAdModelListener;
        if (adDataModel2 != null) {
            adDataModel.setMNativeAd(nativeAd);
        }
        if (adDataModel2 != null) {
            adDataModel.setOldActName(str);
        }
        String str5 = str2;
        if (adDataModel2 != null) {
            adDataModel.setMNativeAdId(str2);
        }
        if (adDataModel2 != null) {
            adDataModel.setMAdUnitName(str3);
        }
        if (adDataModel2 != null) {
            adDataModel.setLoadedTime(new Date().getTime());
        }
        if (commonAdModelListener2 != null) {
            int i2 = i;
            commonAdModelListener.onLoadData(adDataModel, i);
        }
        AdAutoLogger.INSTANCE.logAdLoadSuccess(context, AdDebugInfo.TYPE_NATIVE, str2, str3, System.currentTimeMillis() - j);
        if (nativeAdListener != null) {
            nativeAdListener.onAdLoad();
        }
        eyd3OXAZgV.preloadedNativeAdMap.put(str3, adDataModel);
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new SingleNativeAdsAllLoader$loadNativeAdInList$1(this.$context, this.$adId, this.$dataItem, this.$actName, this.$keyForAdIDFromNativeAdIdModelMap, this.$commonAdModelListener, this.$position, this.$adLoadStartTime, this.$nativeAdListener, this.$adsNative, this.$failToLoad, this.$wantToUseBackId, this.$isFirstTimeCalled, this.$adUnitId, this.$click, this.$load, this.$close, this.$open, this.$impression, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C6258OooO0O0 oooO0O0 = r2;
            C6258OooO0O0 oooO0O02 = new C6258OooO0O0(this.$adsNative, this.$failToLoad, this.$actName, this.$adId, this.$dataItem, this.$adLoadStartTime, this.$context, this.$keyForAdIDFromNativeAdIdModelMap, this.$wantToUseBackId, this.$isFirstTimeCalled, this.$position, this.$adUnitId, this.$commonAdModelListener, this.$nativeAdListener, this.$click, this.$load, this.$close, this.$open, this.$impression);
            new AdLoader.Builder(this.$context, this.$adId).forNativeAd(new HISPj7KHQ7(this.$dataItem, this.$actName, this.$adId, this.$keyForAdIDFromNativeAdIdModelMap, this.$commonAdModelListener, this.$position, this.$adLoadStartTime, this.$context, this.$nativeAdListener)).withAdListener(oooO0O0).withNativeAdOptions(new NativeAdOptions.Builder().setAdChoicesPlacement(1).build()).build().loadAd(new AdRequest.Builder().build());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((SingleNativeAdsAllLoader$loadNativeAdInList$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
