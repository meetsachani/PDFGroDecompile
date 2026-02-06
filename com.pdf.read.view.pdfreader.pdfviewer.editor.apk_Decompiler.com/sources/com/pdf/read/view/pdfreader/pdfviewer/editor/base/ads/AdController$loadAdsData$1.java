package com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads;

import com.grow.common.utilities.ads.AdModuleController;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.AdsCacheController;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.AdController$loadAdsData$1", f = "AdController.kt", l = {}, m = "invokeSuspend")
final class AdController$loadAdsData$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ AdModuleController $builder;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AdController$loadAdsData$1(AdModuleController adModuleController, C9872eyd3OXAZgV<? super AdController$loadAdsData$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$builder = adModuleController;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new AdController$loadAdsData$1(this.$builder, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            Triple<Pair<Long, Long>, Pair<Long, Long>, Long> expireTime = new AdsCacheController().getExpireTime();
            long longValue = ((Number) expireTime.getFirst().getFirst()).longValue();
            long longValue2 = ((Number) expireTime.getFirst().getSecond()).longValue();
            long longValue3 = ((Number) expireTime.getSecond().getFirst()).longValue();
            this.$builder.setAdExpireTimes(longValue2, ((Number) expireTime.getSecond().getSecond()).longValue(), longValue3, longValue, expireTime.getThird().longValue());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((AdController$loadAdsData$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
