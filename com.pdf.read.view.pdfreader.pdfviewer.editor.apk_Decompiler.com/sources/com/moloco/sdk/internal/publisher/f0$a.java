package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.publisher.MolocoAdKt;
import com.moloco.sdk.publisher.RewardedInterstitialAdShowListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

public final class f0$a extends Lambda implements Function1<Boolean, Unit> {
    public final /* synthetic */ RewardedInterstitialAdShowListener a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OooO00o f6316b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f0$a(RewardedInterstitialAdShowListener rewardedInterstitialAdShowListener, OooO00o oooO00o) {
        super(1);
        this.a = rewardedInterstitialAdShowListener;
        this.f6316b = oooO00o;
    }

    public final void a(boolean z) {
        this.a.onRewardedVideoCompleted(MolocoAdKt.createAdInfo$default(this.f6316b.o0000OO, (Float) null, 2, (Object) null));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a(((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }
}
