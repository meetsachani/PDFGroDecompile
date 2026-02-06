package com.facebook;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.hardware.SensorEventListener;
import android.os.Bundle;
import android.util.Log;
import android.util.Pair;
import androidx.fragment.app.OooOO0O;
import androidx.fragment.app.strictmode.Violation;
import androidx.lifecycle.DispatchQueue;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.work.impl.utils.futures.Wja3o2vx62;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.applovin.impl.b0;
import com.facebook.AccessToken;
import com.facebook.AccessTokenManager;
import com.facebook.GraphRequest;
import com.facebook.GraphRequestBatch;
import com.facebook.appevents.AccessTokenAppIdPair;
import com.facebook.appevents.AppEvent;
import com.facebook.appevents.AppEventQueue;
import com.facebook.appevents.AppEventStore;
import com.facebook.appevents.AppEventsLoggerImpl;
import com.facebook.appevents.SessionEventsState;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.bolts.TaskCompletionSource;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.internal.C3573OooOo0O;
import com.facebook.internal.FetchedAppSettings;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.WorkQueue;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.facebook.login.LoginLogger;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import com.moloco.sdk.internal.unity_bridge.MolocoUnityShowCallback;
import com.moloco.sdk.publisher.MolocoAdError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import oOOO0O0O.Oooo0o0.OooO0o;
import oOOO0O0O.o0000o0O.C1303OooOO0o;
import oOOO0O0O.o000OOoO.C1445OooO0Oo;
import oOOO0O0O.o000ooo0.C1858Wja3o2vx62;
import oOOO0O0O.o000ooo0.Oooo0;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O00O.OooOOO;
import oOOO0O0O.o00O00o0.C1974OooOoOO;
import oOOO0O0O.o00O00o0.C1978OooOooo;
import oOOO0O0O.o00O00o0.C2004Oooooo0;
import oOOO0O0O.o00O00oO.C2024OooOO0o;
import oOOO0O0O.o00O00oO.C2025OooOOO;
import oOOO0O0O.o00O00oO.C2051OoooO0;
import oOOO0O0O.o00O0OO0.C2109OoooO0O;
import oOOO0O0O.o00O0Oo0.C2150OooO0O0;
import oOOO0O0O.o00O0Oo0.C2161OyIbF7L6XB;
import oOOO0O0O.o00O0OoO.C2203Oooo0OO;
import oOOO0O0O.o00o0Oo.C2813OooOOOo;
import oOOO0O0O.o00o0o.C2873cWbN6pumKk;
import oOOO0O0O.o00o0oOO.C2929OooOO0o;
import oOOO0O0O.o00o0oOo.C2943HISPj7KHQ7;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ HISPj7KHQ7(int i, Object obj, Object obj2) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                AccessTokenManager.Companion companion = AccessTokenManager.Companion;
                AccessTokenManager accessTokenManager = (AccessTokenManager) this.o0000OO;
                C8255OooO0o0.OooOOO0(accessTokenManager, "this$0");
                accessTokenManager.Wja3o2vx62((AccessToken.AccessTokenRefreshCallback) this.o0000OOO);
                return;
            case 1:
                ArrayList arrayList = (ArrayList) this.o0000OO;
                C8255OooO0o0.OooOOO0(arrayList, "$callbacks");
                GraphRequestBatch graphRequestBatch = (GraphRequestBatch) this.o0000OOO;
                C8255OooO0o0.OooOOO0(graphRequestBatch, "$requests");
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Object obj = pair.second;
                    C8255OooO0o0.OooOO0o(obj, "pair.second");
                    ((GraphRequest.Callback) pair.first).onCompleted((GraphResponse) obj);
                }
                for (GraphRequestBatch.Callback onBatchCompleted : graphRequestBatch.getCallbacks()) {
                    onBatchCompleted.onBatchCompleted(graphRequestBatch);
                }
                return;
            case 2:
                ProgressOutputStream.Wja3o2vx62((GraphRequestBatch.OnProgressCallback) ((GraphRequestBatch.Callback) this.o0000OO), (ProgressOutputStream) this.o0000OOO);
                return;
            case 3:
                AppEventQueue.Wja3o2vx62((AccessTokenAppIdPair) this.o0000OO, (AppEvent) this.o0000OOO);
                return;
            case 4:
                AccessTokenAppIdPair accessTokenAppIdPair = (AccessTokenAppIdPair) this.o0000OO;
                SessionEventsState sessionEventsState = (SessionEventsState) this.o0000OOO;
                AppEventQueue appEventQueue = AppEventQueue.INSTANCE;
                Class<AppEventQueue> cls = AppEventQueue.class;
                if (!CrashShieldHandler.isObjectCrashing(cls)) {
                    try {
                        C8255OooO0o0.OooOOO0(accessTokenAppIdPair, "$accessTokenAppId");
                        C8255OooO0o0.OooOOO0(sessionEventsState, "$appEvents");
                        AppEventStore.persistEvents(accessTokenAppIdPair, sessionEventsState);
                        return;
                    } catch (Throwable th) {
                        CrashShieldHandler.handleThrowable(th, cls);
                        return;
                    }
                } else {
                    return;
                }
            case 5:
                Context context = (Context) this.o0000OO;
                C8255OooO0o0.OooOOO0(context, "$context");
                AppEventsLoggerImpl appEventsLoggerImpl = (AppEventsLoggerImpl) this.o0000OOO;
                C8255OooO0o0.OooOOO0(appEventsLoggerImpl, "$logger");
                Bundle bundle = new Bundle();
                String[] strArr = {"com.facebook.core.Core", "com.facebook.login.Login", "com.facebook.share.Share", "com.facebook.places.Places", "com.facebook.messenger.Messenger", "com.facebook.applinks.AppLinks", "com.facebook.marketing.Marketing", "com.facebook.gamingservices.GamingServices", "com.facebook.all.All", InAppPurchaseConstants.CLASSNAME_BILLING_CLIENT, "com.android.vending.billing.IInAppBillingService"};
                String[] strArr2 = {"core_lib_included", "login_lib_included", "share_lib_included", "places_lib_included", "messenger_lib_included", "applinks_lib_included", "marketing_lib_included", "gamingservices_lib_included", "all_lib_included", "billing_client_lib_included", "billing_service_lib_included"};
                int i = 0;
                for (int i2 = 0; i2 < 11; i2++) {
                    String str = strArr[i2];
                    String str2 = strArr2[i2];
                    try {
                        Class.forName(str);
                        bundle.putInt(str2, 1);
                        i |= 1 << i2;
                    } catch (ClassNotFoundException unused) {
                    }
                }
                SharedPreferences sharedPreferences = context.getSharedPreferences(FacebookSdk.APP_EVENT_PREFERENCES, 0);
                if (sharedPreferences.getInt("kitsBitmask", 0) != i) {
                    sharedPreferences.edit().putInt("kitsBitmask", i).apply();
                    appEventsLoggerImpl.logEventImplicitly(AnalyticsEvents.EVENT_SDK_INITIALIZE, (Double) null, bundle);
                    return;
                }
                return;
            case 6:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.o0000OOO;
                C8255OooO0o0.OooOOO0(taskCompletionSource, "$tcs");
                ((ScheduledFuture) this.o0000OO).cancel(true);
                taskCompletionSource.trySetCancelled();
                return;
            case 7:
                FetchedAppSettingsManager fetchedAppSettingsManager = FetchedAppSettingsManager.INSTANCE;
                ((FetchedAppSettingsManager.FetchedAppSettingsCallback) this.o0000OO).onSuccess((FetchedAppSettings) this.o0000OOO);
                return;
            case 8:
                WorkQueue.Companion companion2 = WorkQueue.Companion;
                C3573OooOo0O oooOo0O = (C3573OooOo0O) this.o0000OO;
                C8255OooO0o0.OooOOO0(oooOo0O, "$node");
                WorkQueue workQueue = (WorkQueue) this.o0000OOO;
                C8255OooO0o0.OooOOO0(workQueue, "this$0");
                try {
                    oooOo0O.Wja3o2vx62().run();
                    return;
                } finally {
                    workQueue.HISPj7KHQ7(oooOo0O);
                }
            case 9:
                LoginLogger.HISPj7KHQ7((LoginLogger) this.o0000OO, (Bundle) this.o0000OOO);
                return;
            case 10:
                MolocoUnityShowCallback molocoUnityShowCallback = (MolocoUnityShowCallback) this.o0000OO;
                C8255OooO0o0.OooOOO0(molocoUnityShowCallback, "$callback");
                String str3 = (String) this.o0000OOO;
                C8255OooO0o0.OooOOO0(str3, "$adUnitId");
                molocoUnityShowCallback.onAdShowFailed(str3, "Ad cannot be shown as it was not loaded");
                return;
            case 11:
                MolocoUnityShowCallback molocoUnityShowCallback2 = (MolocoUnityShowCallback) this.o0000OO;
                C8255OooO0o0.OooOOO0(molocoUnityShowCallback2, "$callback");
                MolocoAdError molocoAdError = (MolocoAdError) this.o0000OOO;
                C8255OooO0o0.OooOOO0(molocoAdError, "$molocoAdError");
                molocoUnityShowCallback2.onAdShowFailed(molocoAdError.getAdUnitId(), molocoAdError.toString());
                return;
            case 12:
                Runnable runnable = (Runnable) this.o0000OOO;
                OooO0o oooO0o = (OooO0o) this.o0000OO;
                oooO0o.getClass();
                try {
                    runnable.run();
                    oooO0o.HISPj7KHQ7();
                    return;
                } catch (Throwable th2) {
                    Throwable th3 = th2;
                    oooO0o.HISPj7KHQ7();
                    throw th3;
                }
            case 13:
                DispatchQueue.dispatchAndEnqueue$lambda$2$lambda$1((DispatchQueue) this.o0000OO, (Runnable) this.o0000OOO);
                return;
            case 14:
                ((C1445OooO0Oo) this.o0000OO).eyd3OXAZgV((Typeface) this.o0000OOO);
                return;
            case 15:
                Violation violation = (Violation) this.o0000OOO;
                C8255OooO0o0.OooOOO0(violation, "$violation");
                Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in " + ((String) this.o0000OO), violation);
                throw violation;
            case 16:
                C1858Wja3o2vx62 wja3o2vx62 = (C1858Wja3o2vx62) this.o0000OO;
                C8255OooO0o0.OooOOO0(wja3o2vx62, "$transitionInfo");
                Oooo0 oooo0 = (Oooo0) this.o0000OOO;
                C8255OooO0o0.OooOOO0(oooo0, "$operation");
                wja3o2vx62.HISPj7KHQ7();
                if (OooOO0O.OoooOo0(2)) {
                    Log.v("FragmentManager", "Transition for operation " + oooo0 + " has completed");
                    return;
                }
                return;
            case 17:
                C2150OooO0O0.HISPj7KHQ7(((C2161OyIbF7L6XB) this.o0000OOO).HISPj7KHQ7, ((OooOOO) this.o0000OO).eyd3OXAZgV());
                return;
            case 18:
                C1974OooOoOO.OooOo0((C1974OooOoOO) this.o0000OO, (C1978OooOooo) this.o0000OOO);
                return;
            case 19:
                C2004Oooooo0 oooooo0 = (C2004Oooooo0) this.o0000OOO;
                ((androidx.media3.exoplayer.HISPj7KHQ7) this.o0000OO).getClass();
                try {
                    androidx.media3.exoplayer.HISPj7KHQ7.OooO00o(oooooo0);
                    return;
                } catch (ExoPlaybackException e) {
                    ExoPlaybackException exoPlaybackException = e;
                    OooO.DxDJysLV5r("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", exoPlaybackException);
                    throw new RuntimeException(exoPlaybackException);
                }
            case 20:
                C2024OooOO0o.OooO0OO((C2024OooOO0o) this.o0000OO, (String) this.o0000OOO);
                return;
            case 21:
                ((C2051OoooO0) ((eyd3OXAZgV) ((C2025OooOOO) this.o0000OO)).o0000OO).eventDispatcher.OooO0oO((C1303OooOO0o) this.o0000OOO);
                return;
            case 22:
                C2109OoooO0O.OyIbF7L6XB((C2109OoooO0O) this.o0000OO, (C2203Oooo0OO) this.o0000OOO);
                return;
            case 23:
                Runnable runnable2 = (Runnable) this.o0000OO;
                oOOO0O0O.o00OoOO0.Oooo0 oooo02 = (oOOO0O0O.o00OoOO0.Oooo0) this.o0000OOO;
                try {
                    runnable2.run();
                    oooo02.HISPj7KHQ7();
                    return;
                } catch (Throwable th4) {
                    Throwable th5 = th4;
                    oooo02.HISPj7KHQ7();
                    throw th5;
                }
            case 24:
                oOOO0O0O.o00o0O0.OooO.HISPj7KHQ7((oOOO0O0O.o00o0O0.OooO) this.o0000OO, (ArrayList) ((List) this.o0000OOO));
                return;
            case 25:
                C5537OooOoOO oooOoOO = (C5537OooOoOO) this.o0000OOO;
                if (((C2813OooOOOo) this.o0000OO).o0000OoO.o0000OO0 instanceof C2943HISPj7KHQ7) {
                    oooOoOO.cancel(true);
                    return;
                }
                return;
            case 26:
                C2873cWbN6pumKk.HISPj7KHQ7((List) this.o0000OO, (C2873cWbN6pumKk) this.o0000OOO);
                return;
            case 27:
                C2929OooOO0o oooOO0o = (C2929OooOO0o) this.o0000OO;
                Wja3o2vx62 wja3o2vx622 = (Wja3o2vx62) this.o0000OOO;
                if (!(oooOO0o.o0000OO0.o0000OO0 instanceof C2943HISPj7KHQ7)) {
                    wja3o2vx622.OooO0OO(oooOO0o.o0000OOo.getForegroundInfoAsync());
                    return;
                } else {
                    wja3o2vx622.cancel(true);
                    return;
                }
            case 28:
                ConstraintTrackingWorker.eyd3OXAZgV((ConstraintTrackingWorker) this.o0000OO, (C5537OooOoOO) this.o0000OOO);
                return;
            default:
                ((b0) this.o0000OO).a((SensorEventListener) this.o0000OOO);
                return;
        }
    }
}
