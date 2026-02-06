package com.moloco.sdk.internal.unity_bridge.internal;

import android.os.Handler;
import com.facebook.bolts.SJowARcXwM;
import com.moloco.sdk.internal.unity_bridge.MolocoUnityLoadCallback;
import com.moloco.sdk.publisher.InterstitialAd;
import com.moloco.sdk.publisher.MolocoAdError;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.Nullable;

public final class a$a extends Lambda implements Function2<InterstitialAd, MolocoAdError.AdCreateError, Unit> {
    public final /* synthetic */ Handler a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BsUTWEAMAI f6413b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ MolocoUnityLoadCallback e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a$a(Handler handler, BsUTWEAMAI bsUTWEAMAI, String str, String str2, MolocoUnityLoadCallback molocoUnityLoadCallback) {
        super(2);
        this.a = handler;
        this.f6413b = bsUTWEAMAI;
        this.c = str;
        this.d = str2;
        this.e = molocoUnityLoadCallback;
    }

    public final void a(@Nullable InterstitialAd interstitialAd, @Nullable MolocoAdError.AdCreateError adCreateError) {
        if (adCreateError != null) {
            this.a.post(new SJowARcXwM(this.e, 3, this.c, adCreateError));
            return;
        }
        BsUTWEAMAI bsUTWEAMAI = this.f6413b;
        C8255OooO0o0.OooOO0O(interstitialAd, "null cannot be cast to non-null type com.moloco.sdk.publisher.InterstitialAd");
        String str = this.c;
        String str2 = this.d;
        Handler handler = this.a;
        MolocoUnityLoadCallback molocoUnityLoadCallback = this.e;
        InterstitialAd interstitialAd2 = (InterstitialAd) bsUTWEAMAI.HISPj7KHQ7.get(str);
        if (interstitialAd2 != null) {
            if (interstitialAd2.isLoaded()) {
                handler.post(new HISPj7KHQ7(molocoUnityLoadCallback, str, 0));
                return;
            }
            interstitialAd2.destroy();
        }
        interstitialAd.load(str2, new Wja3o2vx62(bsUTWEAMAI, str, interstitialAd, handler, molocoUnityLoadCallback));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        a((InterstitialAd) obj, (MolocoAdError.AdCreateError) obj2);
        return Unit.INSTANCE;
    }

    public static final void a(MolocoUnityLoadCallback molocoUnityLoadCallback, String str, MolocoAdError.AdCreateError adCreateError) {
        C8255OooO0o0.OooOOO0(molocoUnityLoadCallback, "$unityLoadCallback");
        C8255OooO0o0.OooOOO0(str, "$adUnitId");
        molocoUnityLoadCallback.onAdLoadFailed(str, adCreateError.toString());
    }
}
