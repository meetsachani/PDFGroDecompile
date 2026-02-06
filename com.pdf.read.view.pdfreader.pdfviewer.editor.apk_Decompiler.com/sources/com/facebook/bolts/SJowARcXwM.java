package com.facebook.bolts;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import androidx.fragment.app.DxDJysLV5r;
import androidx.fragment.app.R7N8DF4OVS;
import androidx.media3.common.Wja3o2vx62;
import com.applovin.impl.a1;
import com.applovin.impl.adview.a;
import com.applovin.impl.d5;
import com.applovin.impl.g4;
import com.applovin.impl.l2;
import com.applovin.impl.mediation.ads.MaxAdViewImpl;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.mediation.h;
import com.applovin.impl.q0;
import com.applovin.impl.q2;
import com.applovin.impl.q4;
import com.applovin.impl.r1;
import com.applovin.impl.r4;
import com.applovin.impl.s3;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.network.e;
import com.applovin.impl.u0;
import com.applovin.impl.x6;
import com.applovin.impl.y1;
import com.applovin.impl.y7;
import com.applovin.impl.z1;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.mediation.MaxError;
import com.applovin.sdk.AppLovinPostbackListener;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.login.CustomTabLoginMethodHandler;
import com.facebook.login.LoginClient;
import com.facebook.login.NativeAppLoginMethodHandler;
import com.moloco.sdk.internal.unity_bridge.MolocoUnityLoadCallback;
import com.moloco.sdk.internal.unity_bridge.internal.a$a;
import com.moloco.sdk.publisher.MolocoAdError;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import oOOO0O0O.o000oOoO.C1662OooOO0o;
import oOOO0O0O.o000oo0o.OooOO0O;
import oOOO0O0O.o000ooo0.C1847OooOoo;
import oOOO0O0O.o00O00o.C1942OooO0Oo;
import oOOO0O0O.o00O00o0.C1991OoooO0O;
import oOOO0O0O.o00O00o0.C1995OoooOo0;
import oOOO0O0O.o00O00o0.OooO00o;
import oOOO0O0O.o00O00oO.C2024OooOO0o;
import oOOO0O0O.o00O0OO0.C2087OooOo0;
import oOOO0O0O.o00O0OO0.C2091OooOoO0;
import oOOO0O0O.o00O0OO0.C2095OooOooO;
import oOOO0O0O.o00O0OO0.C2096OooOooo;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo.o00O0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class SJowARcXwM implements Runnable {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ Object o0000OOo;

    public /* synthetic */ SJowARcXwM(Object obj, int i, Object obj2, Object obj3) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
        this.o0000OOo = obj3;
    }

    public final void run() {
        Object obj = this.o0000OO;
        Object obj2 = this.o0000OOo;
        Object obj3 = this.o0000OOO;
        switch (this.o0000OO0) {
            case 0:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj3;
                C8255OooO0o0.OooOOO0(taskCompletionSource, "$tcs");
                Callable callable = (Callable) obj2;
                C8255OooO0o0.OooOOO0(callable, "$callable");
                CancellationToken cancellationToken = (CancellationToken) obj;
                if (cancellationToken == null || !cancellationToken.isCancellationRequested()) {
                    try {
                        taskCompletionSource.setResult(callable.call());
                        return;
                    } catch (CancellationException unused) {
                        taskCompletionSource.setCancelled();
                        return;
                    } catch (Exception e) {
                        taskCompletionSource.setError(e);
                        return;
                    }
                } else {
                    taskCompletionSource.setCancelled();
                    return;
                }
            case 1:
                CustomTabLoginMethodHandler.Companion companion = CustomTabLoginMethodHandler.Companion;
                CustomTabLoginMethodHandler customTabLoginMethodHandler = (CustomTabLoginMethodHandler) obj;
                C8255OooO0o0.OooOOO0(customTabLoginMethodHandler, "this$0");
                LoginClient.Request request = (LoginClient.Request) obj3;
                C8255OooO0o0.OooOOO0(request, "$request");
                Bundle bundle = (Bundle) obj2;
                C8255OooO0o0.OooOOO0(bundle, "$values");
                try {
                    customTabLoginMethodHandler.cWbN6pumKk(request, bundle);
                    customTabLoginMethodHandler.onComplete(request, bundle, (FacebookException) null);
                    return;
                } catch (FacebookException e2) {
                    customTabLoginMethodHandler.onComplete(request, (Bundle) null, e2);
                    return;
                }
            case 2:
                int i = NativeAppLoginMethodHandler.o0000OO0;
                NativeAppLoginMethodHandler nativeAppLoginMethodHandler = (NativeAppLoginMethodHandler) obj;
                C8255OooO0o0.OooOOO0(nativeAppLoginMethodHandler, "this$0");
                LoginClient.Request request2 = (LoginClient.Request) obj3;
                C8255OooO0o0.OooOOO0(request2, "$request");
                Bundle bundle2 = (Bundle) obj2;
                C8255OooO0o0.OooOOO0(bundle2, "$extras");
                try {
                    nativeAppLoginMethodHandler.cWbN6pumKk(request2, bundle2);
                    nativeAppLoginMethodHandler.OooO00o(request2, bundle2);
                    return;
                } catch (FacebookServiceException e3) {
                    FacebookRequestError requestError = e3.getRequestError();
                    nativeAppLoginMethodHandler.OyIbF7L6XB(request2, requestError.getErrorType(), requestError.getErrorMessage(), String.valueOf(requestError.getErrorCode()));
                    return;
                } catch (FacebookException e4) {
                    nativeAppLoginMethodHandler.OyIbF7L6XB(request2, (String) null, e4.getMessage(), (String) null);
                    return;
                }
            case 3:
                a$a.a((MolocoUnityLoadCallback) obj, (String) obj3, (MolocoAdError.AdCreateError) obj2);
                return;
            case 4:
                MolocoUnityLoadCallback molocoUnityLoadCallback = (MolocoUnityLoadCallback) obj;
                C8255OooO0o0.OooOOO0(molocoUnityLoadCallback, "$unityLoadCallback");
                String str = (String) obj3;
                C8255OooO0o0.OooOOO0(str, "$adUnitId");
                MolocoAdError molocoAdError = (MolocoAdError) obj2;
                C8255OooO0o0.OooOOO0(molocoAdError, "$molocoAdError");
                molocoUnityLoadCallback.onAdLoadFailed(str, molocoAdError.toString());
                return;
            case 5:
                OooOO0O.Wja3o2vx62((OooOO0O) obj, (C4651Wja3o2vx62) obj3, (ThreadPoolExecutor) obj2);
                return;
            case 6:
                C8255OooO0o0.OooOOO0((C1847OooOoo) obj, "$impl");
                Rect rect = (Rect) obj2;
                C8255OooO0o0.OooOOO0(rect, "$lastInEpicenterRect");
                C1847OooOoo.cWbN6pumKk(rect, (View) obj3);
                return;
            case 7:
                R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) obj;
                C8255OooO0o0.OooOOO0(r7n8df4ovs, "this$0");
                DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) obj2;
                C8255OooO0o0.OooOOO0(dxDJysLV5r, "$animationInfo");
                r7n8df4ovs.OooO0o0().endViewTransition((View) obj3);
                dxDJysLV5r.HISPj7KHQ7();
                return;
            case 8:
                ((C1942OooO0Oo) ((C1991OoooO0O) obj).analyticsCollector).Oooo0OO(((o00O0O) obj3).OoooooO(), (C2091OooOoO0) obj2);
                return;
            case 9:
                Pair pair = (Pair) obj3;
                ((C1942OooO0Oo) ((C1995OoooOo0) obj).HISPj7KHQ7.eventListener).OooOOo0(((Integer) pair.first).intValue(), (C2091OooOoO0) pair.second, (Exception) obj2);
                return;
            case 10:
                Pair pair2 = (Pair) obj3;
                ((C1942OooO0Oo) ((C1995OoooOo0) obj).HISPj7KHQ7.eventListener).OooOOOo(((Integer) pair2.first).intValue(), (C2091OooOoO0) pair2.second, (C2087OooOo0) obj2);
                return;
            case 11:
                C2024OooOO0o.SJowARcXwM((C2024OooOO0o) obj, (Wja3o2vx62) obj3, (OooO00o) obj2);
                return;
            case 12:
                C2095OooOooO oooOooO = (C2095OooOooO) obj;
                ((C2096OooOooo) obj3).OooOOOo(oooOooO.HISPj7KHQ7, oooOooO.Wja3o2vx62, (C2087OooOo0) obj2);
                return;
            case 13:
                ((a1) obj).a((b) obj3, (C1662OooOO0o) obj2);
                return;
            case 14:
                ((a1) obj).a((List) obj3, (C1662OooOO0o) obj2);
                return;
            case 15:
                ((d5) obj).b((r4) obj3, (q4.a) obj2);
                return;
            case 16:
                ((g4) obj).b((Executor) obj3, (g4.b) obj2);
                return;
            case 17:
                l2.a((MaxAdReviewListener) obj, (String) obj3, (MaxAd) obj2);
                return;
            case 18:
                ((r1) obj).a((com.applovin.impl.b) obj3, (g4) obj2);
                return;
            case 19:
                ((s3) obj).a((String) obj3, (Runnable) obj2);
                return;
            case 20:
                ((s3) obj).a((View) obj3, (List) obj2);
                return;
            case 21:
                ((u0) obj).a((q0) obj3, (Activity) obj2);
                return;
            case 22:
                x6.a((k) obj, (String) obj3, (b) obj2);
                return;
            case 23:
                ((y7) obj).b((e) obj3, (AppLovinPostbackListener) obj2);
                return;
            case 24:
                ((z1) obj).b((y1) obj3, (List) obj2);
                return;
            case 25:
                ((a) obj).a((String) obj3, (String) obj2);
                return;
            case 26:
                ((h) obj).a((q2) obj3, (Runnable) obj2);
                return;
            case 27:
                ((h) obj).a((String) obj3, (Runnable) obj2);
                return;
            case 28:
                ((MaxAdViewImpl) obj).a((a.C0012a) obj3, (com.applovin.impl.h) obj2);
                return;
            default:
                ((MaxFullscreenAdImpl.b) obj).a((String) obj3, (MaxError) obj2);
                return;
        }
    }
}
