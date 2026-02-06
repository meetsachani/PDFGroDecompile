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
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.AdController$loadAdsData$builder$1$1", f = "AdController.kt", l = {}, m = "invokeSuspend")
final class AdController$loadAdsData$builder$1$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ String $errorCode;
    final /* synthetic */ String $eventName;
    final /* synthetic */ String $extraString;
    final /* synthetic */ String $oldActivityName;
    final /* synthetic */ String $paramName;
    final /* synthetic */ String $paramValue;
    final /* synthetic */ Context $this_loadAdsData;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AdController$loadAdsData$builder$1$1(String str, String str2, String str3, String str4, String str5, Context context, String str6, C9872eyd3OXAZgV<? super AdController$loadAdsData$builder$1$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$errorCode = str;
        this.$paramValue = str2;
        this.$eventName = str3;
        this.$paramName = str4;
        this.$extraString = str5;
        this.$this_loadAdsData = context;
        this.$oldActivityName = str6;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new AdController$loadAdsData$builder$1$1(this.$errorCode, this.$paramValue, this.$eventName, this.$paramName, this.$extraString, this.$this_loadAdsData, this.$oldActivityName, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            if (this.$errorCode == null) {
                str = "";
            } else {
                str = "_" + this.$errorCode;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(this.$paramValue);
            sb.append('_');
            sb.append(this.$eventName);
            sb.append('_');
            String OooO0oO = C2371HISPj7KHQ7.OooO0oO(sb, this.$paramName, str);
            Bundle bundle = new Bundle();
            String str2 = this.$extraString;
            if (!(str2 == null || str2.length() == 0)) {
                bundle.putString(this.$this_loadAdsData.getResources().getString(R.string.AD_ID_EVENT), this.$extraString);
            }
            String str3 = this.$oldActivityName;
            if (!(str3 == null || str3.length() == 0)) {
                bundle.putString(this.$this_loadAdsData.getResources().getString(R.string.OLD_ACT_NAME_EVENT), this.$oldActivityName);
            }
            HISPj7KHQ7.HISPj7KHQ7.DxDJysLV5r().BsUTWEAMAI(bundle, OooO0oO);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((AdController$loadAdsData$builder$1$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
