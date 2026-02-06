package com.artifex.sonui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.LifecycleOwner;
import com.artifex.solib.ConfigOptions;
import com.facebook.FacebookSdk;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.AppEventsLogger;
import com.google.firebase.FirebaseApp;
import com.grow.common.utilities.caller.activity.CallEndActivity;
import com.grow.common.utilities.debug.SessionTracker;
import com.grow.common.utilities.debug.auto.AdAutoLogger;
import com.moloco.sdk.acm.db.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.AppScanningActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ChooseFileActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ObFullScreenAdSession02Activity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.OnBoardingAllSetActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.OnBoardingFullScreenAdActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.OnBoardingOneActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.OnBoardingThreeActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.OnBoardingTwoActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.OverlayPermissionActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.PermissionActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.SplashActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.enums.ScreenDetector;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.activity.PaywallActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.permission.activity.GuideActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageActivity;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oOoOOo.C6384eyd3OXAZgV;
import oOOO0O0O.oO000.R7N8DF4OVS;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oOOOO00.C9240HISPj7KHQ7;
import oOOO0O0O.oOOOO0O.C9244HISPj7KHQ7;
import oOOO0O0O.oOOOO0OO.Wja3o2vx62;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.android.ext.koin.HISPj7KHQ7;

public final class MainApp extends C6384eyd3OXAZgV {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    /* access modifiers changed from: private */
    @Nullable
    public static MainApp instance;

    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final Context getAppContext() {
            MainApp access$getInstance$cp;
            MainApp access$getInstance$cp2 = MainApp.instance;
            if (access$getInstance$cp2 != null) {
                return access$getInstance$cp2;
            }
            synchronized (this) {
                access$getInstance$cp = MainApp.instance;
                if (access$getInstance$cp == null) {
                    access$getInstance$cp = new MainApp();
                    MainApp.instance = access$getInstance$cp;
                }
            }
            Context applicationContext = access$getInstance$cp.getApplicationContext();
            C8255OooO0o0.OooOO0o(applicationContext, "getApplicationContext(...)");
            return applicationContext;
        }

        @NotNull
        public final MainApp getInstance() {
            MainApp access$getInstance$cp = MainApp.instance;
            if (access$getInstance$cp == null) {
                synchronized (this) {
                    access$getInstance$cp = MainApp.instance;
                    if (access$getInstance$cp == null) {
                        access$getInstance$cp = new MainApp();
                        MainApp.instance = access$getInstance$cp;
                    }
                }
            }
            return access$getInstance$cp;
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ScreenDetector.values().length];
            try {
                iArr[ScreenDetector.CHOOSE_FILE_ACTIVITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void a() {
        ConfigOptions a = ConfigOptions.a();
        a.a(true);
        a.n(true);
        a.b(true);
        a.c(true);
        a.o(false);
        a.d(true);
        a.e(true);
        a.f(true);
        a.g(true);
        a.h(true);
        a.i(true);
        a.j(true);
        a.k(true);
        a.l(false);
        a.m(true);
        a.r(true);
        a.p(true);
        a.q(true);
        a.t(false);
    }

    @NotNull
    public static final Context getAppContext() {
        return Companion.getAppContext();
    }

    @NotNull
    public static final MainApp getInstance() {
        return Companion.getInstance();
    }

    private final void initExecutingSuccessCallback() {
        setExecutingSuccessCallback(new MainApp$initExecutingSuccessCallback$1(this));
    }

    private final void initialiseKoin() {
        C9240HISPj7KHQ7.HISPj7KHQ7.Wja3o2vx62(new eyd3OXAZgV(this, 4));
    }

    /* access modifiers changed from: private */
    public static final Unit initialiseKoin$lambda$2(MainApp mainApp, Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "$this$startKoin");
        HISPj7KHQ7.HISPj7KHQ7(wja3o2vx62, mainApp);
        wja3o2vx62.DxDJysLV5r(C8179OooO0oO.o000000(new C9244HISPj7KHQ7[]{R7N8DF4OVS.eyd3OXAZgV(), oOOO0O0O.oO000o00.Wja3o2vx62.HISPj7KHQ7(), oOOO0O0O.oO000o00.HISPj7KHQ7.HISPj7KHQ7()}));
        return Unit.INSTANCE;
    }

    private final void initializeDummyFilesAsync() {
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.BsUTWEAMAI(), (C9869SJowARcXwM) null, (CoroutineStart) null, new MainApp$initializeDummyFilesAsync$1(this, (C9872eyd3OXAZgV<? super MainApp$initializeDummyFilesAsync$1>) null), 3);
    }

    /* access modifiers changed from: private */
    public final void loadFaceBookLibrary() {
        try {
            FacebookSdk.setApplicationId(C3607eyd3OXAZgV.OooOo0o(R.string.facebook_application_id, this));
            FacebookSdk.setClientToken(C3607eyd3OXAZgV.OooOo0o(R.string.facebook_client_token, this));
            FacebookSdk.fullyInitialize();
            AppEventsLogger.Companion.activateApp(this);
            FacebookSdk.setAutoLogAppEventsEnabled(true);
            FacebookSdk.setAdvertiserIDCollectionEnabled(true);
            FacebookSdk.addLoggingBehavior(LoggingBehavior.APP_EVENTS);
            FacebookSdk.setIsDebugEnabled(false);
        } catch (Exception unused) {
        }
    }

    private final void setupBaseCallback() {
        setSubscriptionCallback(new MainApp$setupBaseCallback$1());
    }

    /* access modifiers changed from: private */
    public static final Unit showAppOpenAdInOnResume$lambda$0(int i) {
        return Unit.INSTANCE;
    }

    /* access modifiers changed from: private */
    public final void startChooseFileActivity(int i) {
        Intent intent = new Intent(this, ChooseFileActivity.class);
        intent.putExtra(C6378HISPj7KHQ7.OooOOO(), i);
        intent.setFlags(268435456);
        startActivity(intent);
    }

    public void codeWithNeedToExecuteFirst() {
    }

    @Nullable
    public Class<?> getClassByName(@NotNull ScreenDetector screenDetector) {
        C8255OooO0o0.OooOOO0(screenDetector, "which");
        if (WhenMappings.$EnumSwitchMapping$0[screenDetector.ordinal()] == 1) {
            return ChooseFileActivity.class;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public String getClassNameInShortForm(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        String lowerCase = context.getClass().getSimpleName().toLowerCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
        return C8337OooOOo0.o00oO0o(C8337OooOOo0.o00oO0o(lowerCase, "activity", "", false), "screen", "", false);
    }

    @Nullable
    public ArrayList<Class<?>> getPreventedAppOpenClassList() {
        ArrayList<Class<?>> arrayList = new ArrayList<>();
        arrayList.add(SplashActivity.class);
        arrayList.add(PaywallActivity.class);
        arrayList.add(GuideActivity.class);
        arrayList.add(CallEndActivity.class);
        arrayList.add(AppScanningActivity.class);
        arrayList.add(OnBoardingOneActivity.class);
        arrayList.add(OnBoardingTwoActivity.class);
        arrayList.add(OnBoardingThreeActivity.class);
        arrayList.add(ObFullScreenAdSession02Activity.class);
        arrayList.add(OnBoardingFullScreenAdActivity.class);
        arrayList.add(OnBoardingAllSetActivity.class);
        arrayList.add(PermissionActivity.class);
        arrayList.add(OverlayPermissionActivity.class);
        if (!C3595DxDJysLV5r.OooOOO0(PreferenceHolder.INSTANCE.getSelectedAppLanguageCode(this))) {
            arrayList.add(AppLanguageActivity.class);
        }
        return arrayList;
    }

    public void loadAppOpenAdInOnPause(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV eyd3oxazgv = com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.HISPj7KHQ7;
        ArrayList<Class<?>> preventedAppOpenClassList = getPreventedAppOpenClassList();
        if (preventedAppOpenClassList == null) {
            preventedAppOpenClassList = new ArrayList<>();
        }
        eyd3oxazgv.R7N8DF4OVS(activity, "gen", true, preventedAppOpenClassList);
    }

    public void onCreate() {
        a();
        super.onCreate();
        instance = this;
        oOOO0O0O.o00OOOOo.HISPj7KHQ7.DxDJysLV5r(this);
        if (isAppRunInProductionDebug()) {
            AdAutoLogger.INSTANCE.initialize(this, PreferenceHolder.INSTANCE.getSessionCount(this));
            SessionTracker.INSTANCE.start();
        }
        FirebaseApp.initializeApp(this);
        initializeDummyFilesAsync();
        initialiseKoin();
        initExecutingSuccessCallback();
        setupBaseCallback();
    }

    public void onResume(@NotNull LifecycleOwner lifecycleOwner) {
        C8255OooO0o0.OooOOO0(lifecycleOwner, "owner");
        super.onResume(lifecycleOwner);
    }

    public void showAppOpenAdInOnResume(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        ArrayList<Class<?>> preventedAppOpenClassList = getPreventedAppOpenClassList();
        if (preventedAppOpenClassList == null) {
            preventedAppOpenClassList = new ArrayList<>();
        }
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOOo0(activity, "gen", true, preventedAppOpenClassList, new oOOO0O0O.o.HISPj7KHQ7(7));
    }
}
