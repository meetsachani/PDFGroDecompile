package com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads;

import android.content.Context;
import android.os.Bundle;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.AdController$loadAdsData$builder$2$1", f = "AdController.kt", l = {}, m = "invokeSuspend")
final class AdController$loadAdsData$builder$2$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ String $adUnitId;
    final /* synthetic */ String $currencyCode;
    final /* synthetic */ String $impression;
    final /* synthetic */ int $precisionType;
    final /* synthetic */ Context $this_loadAdsData;
    final /* synthetic */ long $valueMicros;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AdController$loadAdsData$builder$2$1(Context context, long j, String str, int i, String str2, String str3, C9872eyd3OXAZgV<? super AdController$loadAdsData$builder$2$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_loadAdsData = context;
        this.$valueMicros = j;
        this.$currencyCode = str;
        this.$precisionType = i;
        this.$adUnitId = str2;
        this.$impression = str3;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new AdController$loadAdsData$builder$2$1(this.$this_loadAdsData, this.$valueMicros, this.$currencyCode, this.$precisionType, this.$adUnitId, this.$impression, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            Bundle bundle = new Bundle();
            bundle.putLong(this.$this_loadAdsData.getString(R.string.EVENT_VALUE_MICROS), this.$valueMicros);
            bundle.putString(this.$this_loadAdsData.getString(R.string.EVENT_CURRENCY_MODE), this.$currencyCode);
            bundle.putInt(this.$this_loadAdsData.getString(R.string.EVENT_PRECISION), this.$precisionType);
            bundle.putString(this.$this_loadAdsData.getString(R.string.EVENT_AD_UNIT_ID), this.$adUnitId);
            HISPj7KHQ7.HISPj7KHQ7.DxDJysLV5r().BsUTWEAMAI(bundle, this.$impression);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((AdController$loadAdsData$builder$2$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
