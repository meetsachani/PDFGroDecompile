package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import android.app.Application;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.telephony.TelephonyManager;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.ump.FormError;
import com.grow.common.utilities.ads.AdModuleController;
import com.grow.common.utilities.debug.collector.AdDataCollector;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.BaseApplication;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.SplashAdController;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.activity.PaywallActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.permission.PermissionManager$PermissionsType;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageActivity;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.Oooo0.DxDJysLV5r;
import oOOO0O0O.Oooo0O0.OyIbF7L6XB;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0o00OOO.C4784OyIbF7L6XB;
import oOOO0O0O.o0oOOooO.C6333HISPj7KHQ7;
import oOOO0O0O.o0oOoO0.C6372HISPj7KHQ7;
import oOOO0O0O.o0ooO00O.C6668Wja3o2vx62;
import oOOO0O0O.o0oooOo.C7033HISPj7KHQ7;
import oOOO0O0O.o0oooOoO.C7053OooOOOO;
import oOOO0O0O.o0oooOoO.C7070Oooo00o;
import oOOO0O0O.o0oooOoO.C7071Oooo0O0;
import oOOO0O0O.o0oooOoO.C7072Oooo0OO;
import oOOO0O0O.o0oooOoO.Oooo0;
import oOOO0O0O.o0ooooO0.C7139DxDJysLV5r;
import oOOO0O0O.oO0000O.HISPj7KHQ7;
import oOOO0O0O.oO0000oO.cWbN6pumKk;
import oOOO0O0O.oO000Ooo.OooO0o;
import oOOO0O0O.oO000oOo.C7249eyd3OXAZgV;
import oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7;
import oOOO0O0O.oO0Ooooo.C8064SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SplashActivity extends ParentBaseActivity {
    public static final /* synthetic */ int o0000OOO = 0;
    /* access modifiers changed from: private */
    public int currentProgress;
    @Nullable
    private DxDJysLV5r fullScreenAdSession02Launcher;
    @Nullable
    private C7249eyd3OXAZgV googleMobileAdsConsentManager;
    /* access modifiers changed from: private */
    @NotNull
    public final Handler handler = new Handler(Looper.getMainLooper());
    private boolean isPermissionRequired = true;
    @Nullable
    private OooO0o mBinding;
    @NotNull
    private final C7072Oooo0OO mRunnable = new C7072Oooo0OO(this);
    @Nullable
    private C8395OoooOoO parallelJob;
    @Nullable
    private DxDJysLV5r paywallLauncher;
    @Nullable
    private HISPj7KHQ7 paywallManager;
    /* access modifiers changed from: private */
    @Nullable
    public cWbN6pumKk permissionManager;
    /* access modifiers changed from: private */
    public float progressUpdateInterval;
    private int selectedThemeMode = -1;

    public static Unit OooO0o(SplashActivity splashActivity) {
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7();
        splashActivity.paywallManager = hISPj7KHQ7;
        hISPj7KHQ7.eyd3OXAZgV(splashActivity, new C6372HISPj7KHQ7(2), new C7053OooOOOO(20));
        return Unit.INSTANCE;
    }

    public static void OooO0o0(SplashActivity splashActivity, Function1 function1, FormError formError) {
        if (formError != null) {
            C8255OooO0o0.OooOOO0("error => " + formError.getErrorCode() + ": " + formError.getMessage(), "msg");
        }
        C7249eyd3OXAZgV eyd3oxazgv = splashActivity.googleMobileAdsConsentManager;
        C8255OooO0o0.OooOOO0("canRequestAds => " + (eyd3oxazgv != null ? Boolean.valueOf(eyd3oxazgv.DxDJysLV5r()) : null), "msg");
        C7249eyd3OXAZgV eyd3oxazgv2 = splashActivity.googleMobileAdsConsentManager;
        boolean z = false;
        if (eyd3oxazgv2 != null && eyd3oxazgv2.DxDJysLV5r()) {
            z = true;
        }
        function1.invoke(Boolean.valueOf(z));
    }

    public static Unit OooO0oO(SplashActivity splashActivity) {
        AdsControlModel.Control control;
        AdsControlModel.Control.OnBoarding onBoarding;
        splashActivity.getClass();
        PreferenceHolder preferenceHolder = PreferenceHolder.INSTANCE;
        if (!C3595DxDJysLV5r.OooOOO0(preferenceHolder.getSelectedAppLanguageCode(splashActivity))) {
            C7033HISPj7KHQ7.BsUTWEAMAI(false);
            Intent intent = new Intent(splashActivity, AppLanguageActivity.class);
            intent.putExtra("isFromSplash", true);
            splashActivity.startActivity(intent);
            splashActivity.finish();
        } else if (!preferenceHolder.isOnboardingProcessDone(splashActivity)) {
            Intent intent2 = new Intent(splashActivity, OnBoardingOneActivity.class);
            Unit unit = Unit.INSTANCE;
            splashActivity.startActivity(intent2, (Bundle) null);
            splashActivity.finish();
        } else {
            AdModuleController.Companion companion = AdModuleController.Companion;
            boolean isNativeAdLoaded = companion.with().isNativeAdLoaded(EventKeys.onboarding_session_02);
            if (!com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OyIbF7L6XB(splashActivity) || preferenceHolder.isSubscribed(splashActivity) || preferenceHolder.getSessionCount(splashActivity) != 2 || preferenceHolder.getAppOpenDayCount(splashActivity) != 1 || (control = eyd3OXAZgV.HISPj7KHQ7().getControl()) == null || (onBoarding = control.getOnBoarding()) == null || !onBoarding.getFullScreenNativeEnabledSession02() || (!isNativeAdLoaded && !companion.with().isNativeAdLoaded(EventKeys.backUpID))) {
                splashActivity.OooOOOO();
            } else {
                DxDJysLV5r dxDJysLV5r = splashActivity.fullScreenAdSession02Launcher;
                if (dxDJysLV5r != null) {
                    dxDJysLV5r.Wja3o2vx62(new Intent(splashActivity, ObFullScreenAdSession02Activity.class));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static Unit OooO0oo(SplashActivity splashActivity) {
        SplashActivity splashActivity2 = splashActivity;
        Application application = splashActivity.getApplication();
        BaseApplication baseApplication = application instanceof BaseApplication ? (BaseApplication) application : null;
        if (baseApplication != null) {
            baseApplication.initializeMobileAdsInBackground(new oOOO0O0O.o.HISPj7KHQ7(28));
        }
        String string = splashActivity.getResources().getString(R.string.screen_splash);
        C8255OooO0o0.OooOO0o(string, "getString(...)");
        SplashAdController splashAdController = SplashAdController.INSTANCE;
        splashAdController.setSplashFullScreenAdShowedOnce(false);
        PreferenceHolder preferenceHolder = PreferenceHolder.INSTANCE;
        splashAdController.preloadSplashFullScreenAds(splashActivity2, C3595DxDJysLV5r.OooOOO0(preferenceHolder.getSelectedAppLanguageCode(splashActivity2)));
        AdsControlModel HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7();
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV eyd3oxazgv = com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.HISPj7KHQ7;
        boolean z = !splashAdController.wasOpenAdCountMatched(splashActivity2) && HISPj7KHQ7.getControl().getSplash().getBannerEnabled();
        OooO0o oooO0o = splashActivity2.mBinding;
        PreferenceHolder preferenceHolder2 = preferenceHolder;
        boolean z2 = z;
        String str = string;
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooO0o0(eyd3oxazgv, splashActivity, string, "adaptive_banner", z2, false, false, (ViewGroup) null, oooO0o != null ? oooO0o.Wja3o2vx62 : null, false, false, EventKeys.spl, EventKeys.spl, false, false, new C7053OooOOOO(21), new C7053OooOOOO(22), 789712);
        SplashActivity splashActivity3 = splashActivity;
        PreferenceHolder preferenceHolder3 = preferenceHolder2;
        if (!C3595DxDJysLV5r.OooOOO0(preferenceHolder3.getSelectedAppLanguageCode(splashActivity3))) {
            String str2 = str;
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOOOO(splashActivity, str2, EventKeys.app_lang, HISPj7KHQ7.getType().getAppLanguage(), false, HISPj7KHQ7.getControl().getAppLanguage().getNativeBannerEnabled(), PsExtractor.AUDIO_STREAM);
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOOOO(splashActivity, str2, EventKeys.app_lang2, HISPj7KHQ7.getType().getAppLanguage(), false, HISPj7KHQ7.getControl().getAppLanguage().getNativeBannerEnabled(), PsExtractor.AUDIO_STREAM);
        }
        if (!preferenceHolder3.isOnboardingProcessDone(splashActivity3)) {
            String str3 = str;
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOOOO(splashActivity, str3, EventKeys.ob1, HISPj7KHQ7.getType().getOnBoarding(), false, HISPj7KHQ7.getControl().getOnBoarding().getNativeBanner01Enabled(), PsExtractor.AUDIO_STREAM);
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOOOO(splashActivity, str3, EventKeys.ob2, HISPj7KHQ7.getType().getOnBoarding(), false, HISPj7KHQ7.getControl().getOnBoarding().getNativeBanner02Enabled(), PsExtractor.AUDIO_STREAM);
        } else {
            String str4 = str;
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOOOO(splashActivity, str4, EventKeys.home, HISPj7KHQ7.getType().getHomeScreen(), false, HISPj7KHQ7.getControl().getHomeScreen().getNativeBannerEnabled(), PsExtractor.AUDIO_STREAM);
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOOOO(splashActivity, str4, EventKeys.homeList, "small_native", true, HISPj7KHQ7.getControl().getHomeScreen().getShowNativeAdInList(), PsExtractor.AUDIO_STREAM);
        }
        if (C3595DxDJysLV5r.OooOOO0(preferenceHolder3.getSelectedAppLanguageCode(splashActivity3)) && preferenceHolder3.isOnboardingProcessDone(splashActivity3) && preferenceHolder3.getSessionCount(splashActivity3) == 2 && preferenceHolder3.getAppOpenDayCount(splashActivity3) == 1) {
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOOOO(splashActivity, str, EventKeys.onboarding_session_02, "big_native", false, HISPj7KHQ7.getControl().getOnBoarding().getFullScreenNativeEnabledSession02(), PsExtractor.AUDIO_STREAM);
        }
        splashActivity3.handler.postDelayed(splashActivity3.mRunnable, (long) splashActivity3.progressUpdateInterval);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x005a, code lost:
        if (oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1 != null ? r1.getAction() : null, "android.intent.action.VIEW") != false) goto L_0x005c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOOO() {
        /*
            r4 = this;
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity> r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity.class
            r0.<init>(r4, r1)
            r1 = 2131952561(0x7f1303b1, float:1.9541568E38)
            java.lang.String r2 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r1, r4)
            android.content.Intent r3 = r4.getIntent()
            java.lang.String r1 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r1, r4)
            java.lang.String r1 = r3.getStringExtra(r1)
            r0.putExtra(r2, r1)
            r1 = 2131952560(0x7f1303b0, float:1.9541566E38)
            java.lang.String r2 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r1, r4)
            android.content.Intent r3 = r4.getIntent()
            java.lang.String r1 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r1, r4)
            java.lang.String r1 = r3.getStringExtra(r1)
            r0.putExtra(r2, r1)
            android.content.Intent r1 = r4.getIntent()
            r2 = 0
            if (r1 == 0) goto L_0x003f
            java.lang.String r1 = r1.getAction()
            goto L_0x0040
        L_0x003f:
            r1 = r2
        L_0x0040:
            java.lang.String r3 = "android.intent.action.CREATE_SHORTCUT"
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r3)
            if (r1 != 0) goto L_0x005c
            android.content.Intent r1 = r4.getIntent()
            if (r1 == 0) goto L_0x0053
            java.lang.String r1 = r1.getAction()
            goto L_0x0054
        L_0x0053:
            r1 = r2
        L_0x0054:
            java.lang.String r3 = "android.intent.action.VIEW"
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r3)
            if (r1 == 0) goto L_0x0092
        L_0x005c:
            android.content.Intent r1 = r4.getIntent()
            if (r1 == 0) goto L_0x0067
            java.lang.String r1 = r1.getAction()
            goto L_0x0068
        L_0x0067:
            r1 = r2
        L_0x0068:
            r0.setAction(r1)
            android.content.Intent r1 = r4.getIntent()
            if (r1 == 0) goto L_0x0075
            android.net.Uri r2 = r1.getData()
        L_0x0075:
            r0.setData(r2)
            android.content.Intent r1 = r4.getIntent()
            java.lang.String r2 = "KEY_SELECTED_FILE_URI"
            java.lang.String r1 = r1.getStringExtra(r2)
            r0.putExtra(r2, r1)
            android.content.Intent r1 = r4.getIntent()
            java.lang.String r2 = "KEY_SELECTED_FILE_NAME"
            java.lang.String r1 = r1.getStringExtra(r2)
            r0.putExtra(r2, r1)
        L_0x0092:
            r1 = 268468224(0x10008000, float:2.5342157E-29)
            r0.setFlags(r1)
            r4.startActivity(r0)
            r4.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.activities.SplashActivity.OooOOO():void");
    }

    public final void OooOOOO() {
        PreferenceHolder preferenceHolder = PreferenceHolder.INSTANCE;
        if (preferenceHolder.isSubscribed(this) || !com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OyIbF7L6XB(this) || !eyd3OXAZgV.BsUTWEAMAI().OooO(Integer.valueOf((int) preferenceHolder.getSessionCount(this)))) {
            SplashAdController.showSplashInterstitialAd$default(SplashAdController.INSTANCE, this, true, (String) null, new Oooo0(this, 0), 4, (Object) null);
            return;
        }
        DxDJysLV5r dxDJysLV5r = this.paywallLauncher;
        if (com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.HISPj7KHQ7.eyd3OXAZgV(this)) {
            Intent intent = new Intent(this, PaywallActivity.class);
            if (dxDJysLV5r != null) {
                dxDJysLV5r.Wja3o2vx62(intent);
            } else {
                startActivity(intent);
            }
        }
    }

    public final void onBackPressedCallback(boolean z) {
    }

    /* JADX WARNING: type inference failed for: r11v28, types: [oOOO0O0O.oO0000oO.cWbN6pumKk, java.lang.Object] */
    public final void onCreate(Bundle bundle) {
        LottieAnimationView lottieAnimationView;
        TextView textView;
        View decorView;
        super.onCreate(bundle);
        this.progressUpdateInterval = !com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OyIbF7L6XB(this) ? 5.0f : 60.0f;
        AdModuleController.Companion.with().clearAdsCacheMap();
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.OooO00o(false);
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.OooO0O0(false);
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0Oo(R.string.screen_splash, this);
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0oo(this, new SplashActivity$onCreate$1((C9872eyd3OXAZgV<? super SplashActivity$onCreate$1>) null));
        AdDataCollector.Companion.getClass();
        AdDataCollector HISPj7KHQ7 = C6333HISPj7KHQ7.HISPj7KHQ7();
        PreferenceHolder preferenceHolder = PreferenceHolder.INSTANCE;
        HISPj7KHQ7.setSessionId(preferenceHolder.getSessionCount(this));
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.eyd3OXAZgV(this, new C7070Oooo00o(this, 0));
        StatusbarColorUpdate(R.color.white);
        Window window = getWindow();
        if (!(window == null || (decorView = window.getDecorView()) == null)) {
            decorView.setSystemUiVisibility(1280);
        }
        getWindow().setStatusBarColor(0);
        getWindow().setFlags(512, 256);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            WindowInsetsController OooO00o = getWindow().getInsetsController();
            if (OooO00o != null) {
                OooO00o.hide(WindowInsets.Type.navigationBars());
                OooO00o.setSystemBarsBehavior(2);
            }
        } else {
            getWindow().getDecorView().setSystemUiVisibility(4866);
        }
        if (i >= 30) {
            WindowInsetsController OooO00o2 = getWindow().getInsetsController();
            if (OooO00o2 != null) {
                if ((getResources().getConfiguration().uiMode & 48) == 32) {
                    OooO00o2.setSystemBarsAppearance(0, 8);
                } else {
                    OooO00o2.setSystemBarsAppearance(8, 8);
                }
            }
        } else {
            View decorView2 = getWindow().getDecorView();
            C8255OooO0o0.OooOO0o(decorView2, "getDecorView(...)");
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 8192);
        }
        int i2 = C7893HISPj7KHQ7.HISPj7KHQ7;
        int intValue = ((Number) C7893HISPj7KHQ7.Wja3o2vx62(-1, "themeMode")).intValue();
        this.selectedThemeMode = intValue;
        if (intValue == -1) {
            this.selectedThemeMode = intValue;
            C7893HISPj7KHQ7.eyd3OXAZgV(Integer.valueOf(intValue), "themeMode");
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.HISPj7KHQ7(intValue);
        } else if (intValue == 1) {
            this.selectedThemeMode = intValue;
            C7893HISPj7KHQ7.eyd3OXAZgV(Integer.valueOf(intValue), "themeMode");
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.HISPj7KHQ7(intValue);
        } else if (intValue == 2) {
            this.selectedThemeMode = intValue;
            C7893HISPj7KHQ7.eyd3OXAZgV(Integer.valueOf(intValue), "themeMode");
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.HISPj7KHQ7(intValue);
        }
        View inflate = getLayoutInflater().inflate(R.layout.activity_splash, (ViewGroup) null, false);
        int i3 = R.id.adstext;
        TextView textView2 = (TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.adstext, inflate);
        if (textView2 != null) {
            i3 = R.id.bg_;
            if (((ImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.bg_, inflate)) != null) {
                i3 = R.id.fl_native;
                FrameLayout frameLayout = (FrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.fl_native, inflate);
                if (frameLayout != null) {
                    i3 = R.id.llLottieView;
                    LottieAnimationView lottieAnimationView2 = (LottieAnimationView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.llLottieView, inflate);
                    if (lottieAnimationView2 != null) {
                        i3 = R.id.pdfIcon;
                        if (((ImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.pdfIcon, inflate)) != null) {
                            i3 = R.id.txtPdfReader;
                            if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.txtPdfReader, inflate)) != null) {
                                OooO0o oooO0o = new OooO0o((ConstraintLayout) inflate, textView2, frameLayout, lottieAnimationView2);
                                this.mBinding = oooO0o;
                                setContentView((View) oooO0o.HISPj7KHQ7());
                                OooO0o oooO0o2 = this.mBinding;
                                if (!(oooO0o2 == null || (textView = oooO0o2.HISPj7KHQ7) == null)) {
                                    textView.setVisibility(preferenceHolder.isSubscribed(this) ? 4 : 0);
                                }
                                ? obj = new Object();
                                this.permissionManager = obj;
                                obj.cWbN6pumKk(this);
                                this.isPermissionRequired = this.permissionManager != null && (cWbN6pumKk.OooO00o(this, PermissionManager$PermissionsType.PERMISSION_FOR_DOCUMENTS) ^ true) && DeviceExtKt.BsUTWEAMAI();
                                Application application = getApplication();
                                BaseApplication baseApplication = application instanceof BaseApplication ? (BaseApplication) application : null;
                                if (baseApplication != null) {
                                    baseApplication.initializePaywallFromRc(new Oooo0(this, 1));
                                }
                                this.paywallLauncher = registerForActivityResult(new OyIbF7L6XB(2), new C7071Oooo0O0(this, 0));
                                this.fullScreenAdSession02Launcher = registerForActivityResult(new OyIbF7L6XB(2), new C7071Oooo0O0(this, 1));
                                TelephonyManager telephonyManager = (TelephonyManager) Wja3o2vx62.getSystemService(this, TelephonyManager.class);
                                String lowerCase = C6887OooO0oo.Oooo0(telephonyManager != null ? telephonyManager.getNetworkCountryIso() : null, new C7139DxDJysLV5r(23)).toLowerCase(Locale.ROOT);
                                C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
                                preferenceHolder.setCountryCode(this, lowerCase);
                                C7070Oooo00o oooo00o = new C7070Oooo00o(this, 1);
                                if (this.googleMobileAdsConsentManager == null) {
                                    C6668Wja3o2vx62 wja3o2vx62 = C7249eyd3OXAZgV.HISPj7KHQ7;
                                    C7249eyd3OXAZgV HISPj7KHQ72 = C7249eyd3OXAZgV.instance;
                                    if (HISPj7KHQ72 == null) {
                                        synchronized (wja3o2vx62) {
                                            HISPj7KHQ72 = C7249eyd3OXAZgV.instance;
                                            if (HISPj7KHQ72 == null) {
                                                HISPj7KHQ72 = new C7249eyd3OXAZgV(this);
                                                C7249eyd3OXAZgV.instance = HISPj7KHQ72;
                                            }
                                        }
                                    }
                                    this.googleMobileAdsConsentManager = HISPj7KHQ72;
                                    HISPj7KHQ72.eyd3OXAZgV(this, new C4784OyIbF7L6XB(13, this, oooo00o));
                                }
                                int i4 = DeviceExtKt.HISPj7KHQ7;
                                OooO0o oooO0o3 = this.mBinding;
                                if (!(oooO0o3 == null || (lottieAnimationView = oooO0o3.eyd3OXAZgV) == null)) {
                                    lottieAnimationView.setVisibility(0);
                                }
                                OooO0o oooO0o4 = this.mBinding;
                                C8064SJowARcXwM.Wja3o2vx62(oooO0o4 != null ? oooO0o4.eyd3OXAZgV : null, this, "splash", 0, true);
                                String stringExtra = getIntent().getStringExtra("utm_source");
                                String stringExtra2 = getIntent().getStringExtra("utm_medium");
                                String stringExtra3 = getIntent().getStringExtra("utm_campaign");
                                if (!(stringExtra == null || stringExtra.length() == 0)) {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putString("utm_source", stringExtra);
                                    bundle2.putString("utm_medium", stringExtra2);
                                    bundle2.putString("utm_campaign", stringExtra3);
                                    com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.HISPj7KHQ7.HISPj7KHQ7.DxDJysLV5r().BsUTWEAMAI(bundle2, "push_notification_open");
                                }
                                C8395OoooOoO ooooOoO = this.parallelJob;
                                if (ooooOoO == null || !ooooOoO.isActive()) {
                                    this.parallelJob = kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.Wja3o2vx62.Wja3o2vx62(), OooO0O0.HISPj7KHQ7(), (CoroutineStart) null, new SplashActivity$doParallelWorkWithBackgrounds$1(this, this, (C9872eyd3OXAZgV<? super SplashActivity$doParallelWorkWithBackgrounds$1>) null), 2);
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i3)));
    }

    public final void onDestroy() {
        super.onDestroy();
        C8395OoooOoO ooooOoO = this.parallelJob;
        if (ooooOoO != null) {
            ooooOoO.Wja3o2vx62((CancellationException) null);
        }
        this.parallelJob = null;
        DxDJysLV5r dxDJysLV5r = this.paywallLauncher;
        if (dxDJysLV5r != null) {
            dxDJysLV5r.eyd3OXAZgV();
        }
        this.paywallLauncher = null;
        DxDJysLV5r dxDJysLV5r2 = this.fullScreenAdSession02Launcher;
        if (dxDJysLV5r2 != null) {
            dxDJysLV5r2.eyd3OXAZgV();
        }
        this.fullScreenAdSession02Launcher = null;
        this.handler.removeCallbacks(this.mRunnable);
    }
}
