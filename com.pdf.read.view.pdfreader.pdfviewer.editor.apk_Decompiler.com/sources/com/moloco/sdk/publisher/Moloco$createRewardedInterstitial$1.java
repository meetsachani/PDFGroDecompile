package com.moloco.sdk.publisher;

import com.moloco.sdk.internal.C6861OooOO0o;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.OooOO0O;
import com.moloco.sdk.internal.OooOOO0;
import com.moloco.sdk.internal.publisher.b$j;
import com.moloco.sdk.internal.publisher.eyd3OXAZgV;
import com.moloco.sdk.publisher.MolocoAdError;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.publisher.Moloco$createRewardedInterstitial$1", f = "Moloco.kt", l = {336}, m = "invokeSuspend")
public final class Moloco$createRewardedInterstitial$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ String $adUnitId;
    final /* synthetic */ Function2<RewardedInterstitialAd, MolocoAdError.AdCreateError, Unit> $callback;
    final /* synthetic */ String $watermarkString;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Moloco$createRewardedInterstitial$1(String str, String str2, Function2<? super RewardedInterstitialAd, ? super MolocoAdError.AdCreateError, Unit> function2, C9872eyd3OXAZgV<? super Moloco$createRewardedInterstitial$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$adUnitId = str;
        this.$watermarkString = str2;
        this.$callback = function2;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new Moloco$createRewardedInterstitial$1(this.$adUnitId, this.$watermarkString, this.$callback, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Pair pair;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        boolean z = true;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            eyd3OXAZgV access$getAdCreator = Moloco.INSTANCE.getAdCreator();
            String str = this.$adUnitId;
            String str2 = this.$watermarkString;
            this.label = 1;
            obj = HISPj7KHQ7.OooO0Oo(access$getAdCreator.BsUTWEAMAI, new b$j(access$getAdCreator, str, str2, (C9872eyd3OXAZgV<? super b$j>) null), this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        OooOOO0 oooOOO0 = (OooOOO0) obj;
        if (oooOOO0 instanceof C6861OooOO0o) {
            pair = new Pair(((C6861OooOO0o) oooOOO0).HISPj7KHQ7, null);
        } else if (oooOOO0 instanceof OooOO0O) {
            pair = new Pair(null, ((OooOO0O) oooOOO0).HISPj7KHQ7);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        RewardedInterstitialAd rewardedInterstitialAd = (RewardedInterstitialAd) pair.component1();
        MolocoAdError.AdCreateError adCreateError = (MolocoAdError.AdCreateError) pair.component2();
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        StringBuilder sb = new StringBuilder("Rewarded for adUnitId: ");
        sb.append(this.$adUnitId);
        sb.append(" has error: ");
        if (rewardedInterstitialAd != null) {
            z = false;
        }
        sb.append(z);
        MolocoLogger.info$default(molocoLogger, "Moloco", sb.toString(), (Throwable) null, false, 12, (Object) null);
        this.$callback.invoke(rewardedInterstitialAd, adCreateError);
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((Moloco$createRewardedInterstitial$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
