package com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.appcompat.app.AppCompatActivity;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.example.basemodule.ads.auto_interstitial.HISPj7KHQ7;
import com.grow.common.utilities.ads.AdModuleController;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o0oo00o.cWbN6pumKk;
import oOOO0O0O.o0oooo.C7098Wja3o2vx62;
import oOOO0O0O.o0ooooO0.C7139DxDJysLV5r;
import oOOO0O0O.o0ooooO0.C7140HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

@Keep
public final class SplashAdController {
    @NotNull
    public static final SplashAdController INSTANCE = new SplashAdController();
    @NotNull
    private static List<Integer> appOpenCounterList = EmptyList.INSTANCE;
    @NotNull
    private static final HISPj7KHQ7 autoIntAdHelper = new HISPj7KHQ7();
    private static int interstitialRepeatCount;
    private static int interstitialStartCount;
    private static boolean isSplashFullScreenAdShowed;

    private SplashAdController() {
    }

    private final String getActName(Activity activity) {
        String string = activity.getResources().getString(R.string.screen_splash);
        C8255OooO0o0.OooOO0o(string, "getString(...)");
        return string;
    }

    private final int getMSessionCount(Context context) {
        return (int) PreferenceHolder.INSTANCE.getSessionCount(context);
    }

    private final boolean getUseSecondSessionId(Activity activity) {
        return getMSessionCount(activity) > 1;
    }

    private final void initializeVariablesFromRemoteConfig(AppCompatActivity appCompatActivity) {
        try {
            JSONObject jSONObject = new JSONObject(C6887OooO0oo.Oooo0(eyd3OXAZgV.BsUTWEAMAI().OooO0oo("splash_int_ad_controller"), new C7139DxDJysLV5r(0)));
            interstitialStartCount = jSONObject.optInt("splash_int_start_count", 1);
            interstitialRepeatCount = jSONObject.optInt("splash_int_repeat_count", 4);
            JSONArray optJSONArray = jSONObject.optJSONArray("app_open_spl_counter");
            ListBuilder OooOo0o = C8368OooOo0o.OooOo0o();
            if (optJSONArray == null || optJSONArray.length() <= 0) {
                OooOo0o.add(0);
            } else {
                int length = optJSONArray.length();
                for (int i = 0; i < length; i++) {
                    OooOo0o.add(Integer.valueOf(optJSONArray.optInt(i, 0)));
                }
            }
            appOpenCounterList = OooOo0o.build();
        } catch (Exception e) {
            e.printStackTrace();
            interstitialStartCount = 1;
            interstitialRepeatCount = 4;
            appOpenCounterList = C8368OooOo0o.Oooo0o0(0);
        }
    }

    /* access modifiers changed from: private */
    public static final String initializeVariablesFromRemoteConfig$lambda$0() {
        return JsonUtils.EMPTY_JSON;
    }

    private final boolean isInterstitialCounterMatched(Activity activity) {
        return isShowAdOnTap(interstitialStartCount, interstitialRepeatCount, getMSessionCount(activity));
    }

    private final boolean isOpenAdCounterMatched(Activity activity) {
        return appOpenCounterList.contains(Integer.valueOf(getMSessionCount(activity)));
    }

    private final void preloadSplashAppOpenAd(Activity activity) {
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.HISPj7KHQ7.R7N8DF4OVS(activity, EventKeys.spl, true, new ArrayList());
    }

    private final void preloadSplashInterstitialAd(Activity activity) {
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.HISPj7KHQ7.SJowARcXwM(activity, getActName(activity), getUseSecondSessionId(activity) ? EventKeys.spl2 : EventKeys.spl, true, new C7098Wja3o2vx62(11));
    }

    /* access modifiers changed from: private */
    public static final Unit preloadSplashInterstitialAd$lambda$2(int i) {
        return Unit.INSTANCE;
    }

    /* access modifiers changed from: private */
    public static final Unit showInterstitialAdAtOtherScreen$lambda$5(Activity activity, Function0 function0) {
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV eyd3oxazgv = com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.HISPj7KHQ7;
        SplashAdController splashAdController = INSTANCE;
        if (eyd3oxazgv.Wja3o2vx62(splashAdController.getUseSecondSessionId(activity) ? EventKeys.spl2 : EventKeys.spl, true)) {
            showSplashInterstitialAd$default(splashAdController, activity, true, (String) null, function0, 4, (Object) null);
        } else {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* access modifiers changed from: private */
    public static final Unit showSplashAppOpenAd$lambda$4(Function0 function0, int i) {
        if (i == 1) {
            INSTANCE.setSplashFullScreenAdShowedOnce(true);
        }
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void showSplashInterstitialAd$default(SplashAdController splashAdController, Activity activity, boolean z, String str, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        splashAdController.showSplashInterstitialAd(activity, z, str, function0);
    }

    /* access modifiers changed from: private */
    public static final Unit showSplashInterstitialAd$lambda$3(Function0 function0, int i) {
        if (i == 1) {
            INSTANCE.setSplashFullScreenAdShowedOnce(true);
        }
        function0.invoke();
        return Unit.INSTANCE;
    }

    public final boolean isShowAdOnTap(int i, int i2, int i3) {
        autoIntAdHelper.getClass();
        if (i != 0 && i3 >= i) {
            if (i2 == -1 && i3 == i) {
                return true;
            }
            return i2 != -1 && (i3 - i) % (i2 + 1) == 0;
        }
    }

    public final boolean isSplashFullScreenAdShowed() {
        return isSplashFullScreenAdShowed;
    }

    public final void preloadSplashFullScreenAds(@NotNull AppCompatActivity appCompatActivity, boolean z) {
        C8255OooO0o0.OooOOO0(appCompatActivity, "activity");
        initializeVariablesFromRemoteConfig(appCompatActivity);
        C8255OooO0o0.OooOOO0("User reached at app language screen once? => " + z, "msg");
        C8255OooO0o0.OooOOO0("Interstitial ad counter => " + interstitialStartCount + ", " + interstitialRepeatCount, "msg");
        StringBuilder sb = new StringBuilder("App Open ad Counter list => ");
        sb.append(appOpenCounterList);
        C8255OooO0o0.OooOOO0(sb.toString(), "msg");
        C8255OooO0o0.OooOOO0("User Session Count => " + getMSessionCount(appCompatActivity), "msg");
        if (isInterstitialCounterMatched(appCompatActivity)) {
            preloadSplashInterstitialAd(appCompatActivity);
        } else if (isOpenAdCounterMatched(appCompatActivity)) {
            preloadSplashAppOpenAd(appCompatActivity);
        }
    }

    public final void setSplashFullScreenAdShowedOnce(boolean z) {
        isSplashFullScreenAdShowed = z;
    }

    @Nullable
    public final Dialog showInterstitialAdAtOtherScreen(@NotNull Activity activity, long j, @NotNull Function0<Unit> function0) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(function0, "adCallback");
        if (PreferenceHolder.INSTANCE.isSubscribed(activity) || !com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OyIbF7L6XB(activity) || isSplashFullScreenAdShowed || !isInterstitialCounterMatched(activity)) {
            function0.invoke();
            return null;
        }
        AdModuleController.Companion.with().setControlOnPreventOpenAdForSystemDialogAndShare(true);
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.dialogs.HISPj7KHQ7 hISPj7KHQ7 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.dialogs.HISPj7KHQ7(activity, j, new C7140HISPj7KHQ7(activity, function0, 1));
        hISPj7KHQ7.setCanceledOnTouchOutside(false);
        hISPj7KHQ7.setCancelable(false);
        if (com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.HISPj7KHQ7.eyd3OXAZgV(activity)) {
            hISPj7KHQ7.show();
        }
        return hISPj7KHQ7;
    }

    public final void showSplashAppOpenAd(@NotNull Activity activity, boolean z, @NotNull Function0<Unit> function0) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(function0, "adCallback");
        if (isOpenAdCounterMatched(activity)) {
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOOo0(activity, EventKeys.spl, z, new ArrayList(), new cWbN6pumKk(function0, 4));
        } else {
            function0.invoke();
        }
    }

    public final void showSplashInterstitialAd(@NotNull Activity activity, boolean z, @Nullable String str, @NotNull Function0<Unit> function0) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(function0, "adCallback");
        boolean Wja3o2vx62 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.HISPj7KHQ7.Wja3o2vx62(getUseSecondSessionId(activity) ? EventKeys.spl2 : EventKeys.spl, false);
        if (!isShowAdOnTap(interstitialStartCount, interstitialRepeatCount, getMSessionCount(activity)) || !Wja3o2vx62) {
            function0.invoke();
            return;
        }
        if (str == null) {
            str = getActName(activity);
        }
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOOoo(activity, str, getUseSecondSessionId(activity) ? EventKeys.spl2 : EventKeys.spl, z, false, new cWbN6pumKk(function0, 3), 96);
    }

    public final boolean wasOpenAdCountMatched(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        return isOpenAdCounterMatched(activity);
    }
}
