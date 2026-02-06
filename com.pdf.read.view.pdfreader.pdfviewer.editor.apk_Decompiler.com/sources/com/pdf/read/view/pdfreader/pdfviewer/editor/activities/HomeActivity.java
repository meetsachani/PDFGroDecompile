package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.OooOO0O;
import androidx.lifecycle.LifecycleOwnerKt;
import com.airbnb.lottie.LottieAnimationView;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.grow.common.utilities.ads.AdModuleController;
import com.grow.common.utilities.caller.activity.CallerSettingActivity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.eventbus.EventBusCommand;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.eventbus.LoadAutoIntClickEvent;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.eventbus.ReloadDocumentEvent;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.AdsLocalExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.features.redirection.RedirectionUtilsKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.RcAppUpdateModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.activity.PaywallActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.permission.PermissionManager$PermissionsType;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.OperationTypes;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.inappupdate.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.RCCommonDetailsModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.Oooo0.DxDJysLV5r;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o000OOoO.OooO0OO;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Ooo00.OooO;
import oOOO0O0O.o0Ooo00.OooO0o;
import oOOO0O0O.o0oOoO.C6368HISPj7KHQ7;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oooOoO.C7043OooO0Oo;
import oOOO0O0O.o0oooOoO.C7046OooO0oO;
import oOOO0O0O.o0ooooO0.C7139DxDJysLV5r;
import oOOO0O0O.oO0000oO.cWbN6pumKk;
import oOOO0O0O.oO000O.C7195DxDJysLV5r;
import oOOO0O0O.oO000O.C7198eyd3OXAZgV;
import oOOO0O0O.oO000O0O.OooOO0;
import oOOO0O0O.oO000Ooo.C7228OooOoO0;
import oOOO0O0O.oO000Ooo.C7230OooOoo0;
import oOOO0O0O.oO000o.C7231BsUTWEAMAI;
import oOOO0O0O.oO000o.C7234Wja3o2vx62;
import oOOO0O0O.oO000o.C7235eyd3OXAZgV;
import oOOO0O0O.oO000o0.BsUTWEAMAI;
import oOOO0O0O.oO000oOo.C7241BsUTWEAMAI;
import oOOO0O0O.oO0OO0OO.Wja3o2vx62;
import oOOO0O0O.oO0OOoo0.C7890Wja3o2vx62;
import oOOO0O0O.oO0Ooooo.C8064SJowARcXwM;
import oOOO0O0O.oO0Ooooo.C8065Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO0OO.C9203BsUTWEAMAI;
import oOOO0O0O.oOOO0OO.C9210OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HomeActivity extends ParentBaseActivity implements C7198eyd3OXAZgV {
    public static final /* synthetic */ int o0000OOO = 0;
    /* access modifiers changed from: private */
    public final int REQ_CODE_VERSION_UPDATE = IronSourceError.ERROR_AD_UNIT_CAPPED;
    private int activeTabNumber = -1;
    @NotNull
    private final C7234Wja3o2vx62 allDataFileFragment = new C7234Wja3o2vx62();
    @Nullable
    private C7241BsUTWEAMAI bottomNavCallback;
    /* access modifiers changed from: private */
    @Nullable
    public Wja3o2vx62 callSettingPermissionDialog;
    /* access modifiers changed from: private */
    @NotNull
    public final C7890Wja3o2vx62 callSettingPermissionHelper = new C7890Wja3o2vx62(this, new C7043OooO0Oo(this, 1), new C7043OooO0Oo(this, 2));
    @Nullable
    private Fragment currentMultiSelectFragment;
    @Nullable
    private BsUTWEAMAI exitDialog;
    private long inAppUpdateLastClick;
    /* access modifiers changed from: private */
    @Nullable
    public HISPj7KHQ7 inAppUpdateManager;
    private boolean isFirstTime = true;
    private boolean isInMultiSelectMode;
    private long lastRedirectionTime;
    @Nullable
    private oOOO0O0O.oO000Ooo.BsUTWEAMAI mBinding;
    @Nullable
    private OooOO0 noInternetDialog;
    @Nullable
    private DxDJysLV5r notificationPermissionLauncher;
    @Nullable
    private DxDJysLV5r paywallLauncher;
    @Nullable
    private cWbN6pumKk permissionManager;
    /* access modifiers changed from: private */
    @Nullable
    public DxDJysLV5r rateUsLauncher;
    /* access modifiers changed from: private */
    @Nullable
    public RcAppUpdateModel rcInAppUpdate;
    @Nullable
    private Function0<Unit> session2CallerPermissionCallback;
    private int tabDefaultColor;
    private int tabSelectedColor;
    @NotNull
    private final C7231BsUTWEAMAI toolsFragment = new C7231BsUTWEAMAI();

    public static Unit OooO(HomeActivity homeActivity, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        C9203BsUTWEAMAI.Wja3o2vx62().R7N8DF4OVS(new LoadAutoIntClickEvent());
        Fragment fragment = homeActivity.currentMultiSelectFragment;
        if (fragment != null) {
            ((MasterDocsFragment) fragment).OooO0o();
            homeActivity.Oooo0o0((Fragment) null, 0);
        }
        return Unit.INSTANCE;
    }

    public static Unit OooO0o(HomeActivity homeActivity, OooOo00 oooOo00) {
        C7230OooOoo0 oooOoo0;
        ConstraintLayout constraintLayout;
        C8255OooO0o0.OooOOO0(oooOo00, "$this$addCallback");
        oOOO0O0O.oO000Ooo.BsUTWEAMAI bsUTWEAMAI = homeActivity.mBinding;
        if (bsUTWEAMAI != null && (oooOoo0 = bsUTWEAMAI.OyIbF7L6XB) != null && (constraintLayout = oooOoo0.DxDJysLV5r) != null && constraintLayout.getVisibility() == 0) {
            Fragment fragment = homeActivity.currentMultiSelectFragment;
            if (fragment != null) {
                ((MasterDocsFragment) fragment).OooO0o();
            }
        } else if (C6378HISPj7KHQ7.HISPj7KHQ7() != 0) {
            homeActivity.Oooo0OO(0);
        } else {
            homeActivity.onBackPressedCallback(true);
            homeActivity.onBackPressedCallback(true);
        }
        return Unit.INSTANCE;
    }

    public static Unit OooO0o0(HomeActivity homeActivity) {
        ImageView imageView;
        Oooo0oo(homeActivity);
        RCCommonDetailsModel eyd3OXAZgV = eyd3OXAZgV.eyd3OXAZgV();
        if (eyd3OXAZgV == null || !eyd3OXAZgV.isAppMonitorServiceEnable()) {
            C3595DxDJysLV5r.OoooOO0(homeActivity);
        } else {
            C3595DxDJysLV5r.OoooO(homeActivity);
        }
        oOOO0O0O.oO000Ooo.BsUTWEAMAI bsUTWEAMAI = homeActivity.mBinding;
        if (!(bsUTWEAMAI == null || (imageView = bsUTWEAMAI.BsUTWEAMAI) == null)) {
            imageView.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static Unit OooO0oO(HomeActivity homeActivity, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        C9203BsUTWEAMAI.Wja3o2vx62().R7N8DF4OVS(new LoadAutoIntClickEvent());
        int i = C8065Wja3o2vx62.HISPj7KHQ7;
        C8065Wja3o2vx62.DxDJysLV5r(view);
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_key_home_paywall, homeActivity));
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_key_paywall_o_f_, homeActivity).concat(C3607eyd3OXAZgV.OooOo0o(R.string.screen_home, homeActivity)));
        DxDJysLV5r dxDJysLV5r = homeActivity.paywallLauncher;
        if (com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.HISPj7KHQ7.eyd3OXAZgV(homeActivity)) {
            Intent intent = new Intent(homeActivity, PaywallActivity.class);
            if (dxDJysLV5r != null) {
                dxDJysLV5r.Wja3o2vx62(intent);
            } else {
                homeActivity.startActivity(intent);
            }
        }
        return Unit.INSTANCE;
    }

    public static Unit OooO0oo(HomeActivity homeActivity, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        C9203BsUTWEAMAI.Wja3o2vx62().R7N8DF4OVS(new LoadAutoIntClickEvent());
        Fragment fragment = homeActivity.currentMultiSelectFragment;
        if (fragment != null) {
            ((MasterDocsFragment) fragment).OooO0o0();
        }
        return Unit.INSTANCE;
    }

    public static Unit OooOO0(HomeActivity homeActivity, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        C9203BsUTWEAMAI.Wja3o2vx62().R7N8DF4OVS(new LoadAutoIntClickEvent());
        Fragment fragment = homeActivity.currentMultiSelectFragment;
        if (fragment != null) {
            ((MasterDocsFragment) fragment).OooOo0();
        }
        return Unit.INSTANCE;
    }

    public static void OooOO0O(HomeActivity homeActivity) {
        if (SystemClock.elapsedRealtime() - homeActivity.inAppUpdateLastClick >= 700) {
            homeActivity.inAppUpdateLastClick = SystemClock.elapsedRealtime();
            HISPj7KHQ7 hISPj7KHQ7 = homeActivity.inAppUpdateManager;
            if (hISPj7KHQ7 != null) {
                hISPj7KHQ7.cWbN6pumKk();
            }
        }
    }

    public static Unit OooOO0o(HomeActivity homeActivity, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        C9203BsUTWEAMAI.Wja3o2vx62().R7N8DF4OVS(new LoadAutoIntClickEvent());
        Fragment fragment = homeActivity.currentMultiSelectFragment;
        if (fragment != null) {
            ((MasterDocsFragment) fragment).OooO();
        }
        return Unit.INSTANCE;
    }

    public static Unit OooOOO(HomeActivity homeActivity, View view) {
        Wja3o2vx62 wja3o2vx62;
        Wja3o2vx62 wja3o2vx622;
        C8255OooO0o0.OooOOO0(view, "it");
        C9203BsUTWEAMAI.Wja3o2vx62().R7N8DF4OVS(new LoadAutoIntClickEvent());
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_key_home_btn_caller, homeActivity));
        int i = C8065Wja3o2vx62.HISPj7KHQ7;
        C8065Wja3o2vx62.DxDJysLV5r(view);
        if (homeActivity.callSettingPermissionHelper.DxDJysLV5r()) {
            homeActivity.startActivity(new Intent(homeActivity, CallerSettingActivity.class));
        } else {
            if (homeActivity.callSettingPermissionDialog == null) {
                String string = homeActivity.getResources().getString(R.string.SETTINGS_SCREEN_ACT_EVENT);
                C8255OooO0o0.OooOO0o(string, "getString(...)");
                homeActivity.callSettingPermissionDialog = new Wja3o2vx62(homeActivity, string, new C7046OooO0oO(homeActivity, 14), new C7139DxDJysLV5r(17));
            }
            if (!homeActivity.isFinishing() && !homeActivity.isDestroyed() && (wja3o2vx62 = homeActivity.callSettingPermissionDialog) != null && !wja3o2vx62.isShowing() && (wja3o2vx622 = homeActivity.callSettingPermissionDialog) != null) {
                wja3o2vx622.show();
            }
        }
        return Unit.INSTANCE;
    }

    public static Unit OooOOO0(HomeActivity homeActivity, boolean z) {
        if (z) {
            homeActivity.callSettingPermissionHelper.R7N8DF4OVS();
        }
        return Unit.INSTANCE;
    }

    public static Unit OooOOOO(HomeActivity homeActivity, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        C9203BsUTWEAMAI.Wja3o2vx62().R7N8DF4OVS(new LoadAutoIntClickEvent());
        Fragment fragment = homeActivity.currentMultiSelectFragment;
        if (fragment != null) {
            ((MasterDocsFragment) fragment).OooO();
        }
        return Unit.INSTANCE;
    }

    public static final void OooOo0O(HomeActivity homeActivity) {
        homeActivity.getClass();
        ArrayList arrayList = new ArrayList();
        boolean checkRuntimePermission = homeActivity.checkRuntimePermission("android.permission.READ_PHONE_STATE");
        boolean checkRuntimePermission2 = homeActivity.checkRuntimePermission("android.permission.CALL_PHONE");
        if (eyd3OXAZgV.Wja3o2vx62().getCallerSdk() && (!checkRuntimePermission || !checkRuntimePermission2)) {
            arrayList.add("android.permission.READ_PHONE_STATE");
            arrayList.add("android.permission.CALL_PHONE");
        }
        if ((!arrayList.isEmpty()) || !Settings.canDrawOverlays(homeActivity)) {
            AdModuleController.Companion companion = AdModuleController.Companion;
            companion.with().setControlOnPreventOpenAdForSystemDialogAndShare(true);
            companion.with().setCanShowOpenAd(false);
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(LifecycleOwnerKt.getLifecycleScope(homeActivity), (C9869SJowARcXwM) null, (CoroutineStart) null, new HomeActivity$checkAndShowOverlayPermissionDialog$1(homeActivity, (C9872eyd3OXAZgV<? super HomeActivity$checkAndShowOverlayPermissionDialog$1>) null), 3);
        }
    }

    public static void Oooo0oo(HomeActivity homeActivity) {
        if (!homeActivity.OooOoo0()) {
            Log.e("@@@", "checkAndShowSession2Permissions:111 ");
            PreferenceHolder preferenceHolder = PreferenceHolder.INSTANCE;
            if (!preferenceHolder.getIsRated(homeActivity) && eyd3OXAZgV.BsUTWEAMAI().OooOO0(Integer.valueOf((int) preferenceHolder.getSessionCount(homeActivity)))) {
                kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(LifecycleOwnerKt.getLifecycleScope(homeActivity), (C9869SJowARcXwM) null, (CoroutineStart) null, new HomeActivity$showRateUsDialog$1(homeActivity, (C9872eyd3OXAZgV<? super HomeActivity$showRateUsDialog$1>) null), 3);
            }
        }
    }

    public final void OooOoO() {
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.BsUTWEAMAI(), (C9869SJowARcXwM) null, (CoroutineStart) null, new HomeActivity$checkForApplicationUpdate$1(this, (C9872eyd3OXAZgV<? super HomeActivity$checkForApplicationUpdate$1>) null), 3);
    }

    /* JADX WARNING: type inference failed for: r0v15, types: [oOOO0O0O.oO00000.Wja3o2vx62, java.lang.Object] */
    public final void OooOoO0() {
        Log.e("@@@", "checkAndShowSession2Permissions: ");
        if (PreferenceHolder.INSTANCE.getSessionCount(this) != 2) {
            Oooo0oo(this);
            return;
        }
        if (oOOO0O0O.oO00000.Wja3o2vx62.instance == null) {
            oOOO0O0O.oO00000.Wja3o2vx62.instance = new Object();
        }
        oOOO0O0O.oO00000.Wja3o2vx62 HISPj7KHQ7 = oOOO0O0O.oO00000.Wja3o2vx62.instance;
        C8255OooO0o0.OooOO0(HISPj7KHQ7);
        RCCommonDetailsModel OooO0O0 = HISPj7KHQ7.OooO0O0();
        if (OooO0O0 == null || !OooO0O0.getSession2CallerPermissionEnabled()) {
            Oooo0oo(this);
            return;
        }
        if (!(!(this.callSettingPermissionHelper.BsUTWEAMAI() == 0))) {
            Oooo0oo(this);
        } else {
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(LifecycleOwnerKt.getLifecycleScope(this), (C9869SJowARcXwM) null, (CoroutineStart) null, new HomeActivity$checkAndShowSession2Permissions$1(this, (C9872eyd3OXAZgV<? super HomeActivity$checkAndShowSession2Permissions$1>) null), 3);
        }
    }

    public final void OooOoOO() {
        ImageView imageView;
        FrameLayout frameLayout;
        if (PreferenceHolder.INSTANCE.isSubscribed(this)) {
            oOOO0O0O.oO000Ooo.BsUTWEAMAI bsUTWEAMAI = this.mBinding;
            if (!(bsUTWEAMAI == null || (frameLayout = bsUTWEAMAI.Wja3o2vx62) == null)) {
                com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(frameLayout);
            }
            oOOO0O0O.oO000Ooo.BsUTWEAMAI bsUTWEAMAI2 = this.mBinding;
            if (bsUTWEAMAI2 != null && (imageView = bsUTWEAMAI2.R7N8DF4OVS) != null) {
                com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(imageView);
            }
        }
    }

    public final void OooOoo(boolean z) {
        Fragment fragment = z ? this.toolsFragment : this.allDataFileFragment;
        OooOO0O supportFragmentManager = getSupportFragmentManager();
        C8255OooO0o0.OooOO0o(supportFragmentManager, "getSupportFragmentManager(...)");
        androidx.fragment.app.HISPj7KHQ7 hISPj7KHQ7 = new androidx.fragment.app.HISPj7KHQ7(supportFragmentManager);
        Fragment fragment2 = supportFragmentManager.eyd3OXAZgV;
        if (fragment2 != null) {
            hISPj7KHQ7.OyIbF7L6XB(fragment2);
        }
        Fragment Oooo00O = supportFragmentManager.Oooo00O(fragment.getClass().getSimpleName());
        if (Oooo00O == null) {
            hISPj7KHQ7.eyd3OXAZgV(R.id.fragment_container, fragment, fragment.getClass().getSimpleName(), 1);
        } else {
            hISPj7KHQ7.OooO0OO(Oooo00O);
            fragment = Oooo00O;
        }
        hISPj7KHQ7.OooO0O0(fragment);
        hISPj7KHQ7.OooO0oO = true;
        if (!hISPj7KHQ7.cWbN6pumKk) {
            hISPj7KHQ7.SJowARcXwM = false;
            hISPj7KHQ7.OooO0oo.OooOoo0(hISPj7KHQ7, true);
            return;
        }
        throw new IllegalStateException("This transaction is already being added to the back stack");
    }

    public final boolean OooOoo0() {
        return C8255OooO0o0.OooO0o(getIntent().getAction(), "android.intent.action.CREATE_SHORTCUT") || C8255OooO0o0.OooO0o(getIntent().getAction(), "android.intent.action.VIEW");
    }

    public final void OooOooO(AdsControlModel adsControlModel, oOOO0O0O.oO000Ooo.BsUTWEAMAI bsUTWEAMAI) {
        oOOO0O0O.oO000Ooo.BsUTWEAMAI bsUTWEAMAI2 = bsUTWEAMAI;
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV eyd3oxazgv = com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.HISPj7KHQ7;
        String OooOo0o = C3607eyd3OXAZgV.OooOo0o(R.string.activity_home, this);
        String homeScreen = adsControlModel.getType().getHomeScreen();
        boolean nativeBannerEnabled = adsControlModel.getControl().getHomeScreen().getNativeBannerEnabled();
        ViewGroup Wja3o2vx62 = AdsLocalExtKt.Wja3o2vx62(this, adsControlModel.getType().getHomeScreen(), (String) null, 6);
        FrameLayout frameLayout = bsUTWEAMAI2 != null ? bsUTWEAMAI2.Wja3o2vx62 : null;
        boolean isCollapsible = adsControlModel.getControl().getHomeScreen().isCollapsible();
        C6368HISPj7KHQ7 hISPj7KHQ7 = new C6368HISPj7KHQ7(25);
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooO0o0(eyd3oxazgv, this, OooOo0o, homeScreen, nativeBannerEnabled, false, true, Wja3o2vx62, frameLayout, false, false, EventKeys.home, EventKeys.home, true, isCollapsible, hISPj7KHQ7, new C6368HISPj7KHQ7(26), 789712);
    }

    public final void OooOooo(C7195DxDJysLV5r dxDJysLV5r) {
        RcAppUpdateModel rcAppUpdateModel;
        if (dxDJysLV5r == null) {
            try {
                Log.e("InAppUpdate", "onInAppUpdateStatus status was null object reference");
            } catch (Exception e) {
                String message = e.getMessage();
                Log.e("InAppUpdate", "onInAppUpdateStatus: error => " + message + "}");
            }
        } else {
            int Wja3o2vx62 = dxDJysLV5r.Wja3o2vx62();
            Log.e("InAppUpdate", "onInAppUpdateStatus installState: " + Wja3o2vx62 + "}");
            int HISPj7KHQ7 = dxDJysLV5r.HISPj7KHQ7();
            Log.e("InAppUpdate", "onInAppUpdateStatus availableVersionCode: " + HISPj7KHQ7 + "}");
            boolean BsUTWEAMAI = dxDJysLV5r.BsUTWEAMAI();
            Log.e("InAppUpdate", "onInAppUpdateStatus isUpdateAvailable: " + BsUTWEAMAI + "}");
            if (dxDJysLV5r.DxDJysLV5r()) {
                OooO0o OooOOOo = OooO0o.OooOOOo(findViewById(16908290), C3607eyd3OXAZgV.OooOo0o(R.string.UPDATE_DOWNLOADED, this), -2);
                OooOOOo.OooOOo0(getResources().getString(R.string.RESTART), new com.facebook.cWbN6pumKk(this, 27));
                OooO.eyd3OXAZgV().OooO0OO(OooOOOo.OooO0o(), OooOOOo.Wja3o2vx62);
            } else if (dxDJysLV5r.eyd3OXAZgV() && (rcAppUpdateModel = this.rcInAppUpdate) != null && rcAppUpdateModel.getEnableImmediateUpdateForcefully()) {
                OooOoO();
            }
        }
    }

    public final void Oooo(int i) {
        runOnUiThread(new OooO0OO(this, i, 13));
    }

    public final void Oooo0(int i, AppCompatTextView appCompatTextView, View view, LottieAnimationView lottieAnimationView) {
        if (!this.isFirstTime || i != 0) {
            view.setVisibility(4);
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(lottieAnimationView);
        } else {
            this.isFirstTime = false;
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(view);
            AppCompatImageView appCompatImageView = view instanceof AppCompatImageView ? (AppCompatImageView) view : null;
            if (appCompatImageView != null) {
                OooO0O0.OooOoOO(appCompatImageView, R.drawable.ic_home_app_color);
            }
            lottieAnimationView.setVisibility(4);
        }
        appCompatTextView.setTextColor(this.tabSelectedColor);
        appCompatTextView.setTextAppearance(R.style.BoldBodyXMedium);
        C8064SJowARcXwM.Wja3o2vx62(lottieAnimationView, this, new String[]{"all_file_home", "recent_home", "favorite_home", "tools_home"}[i], 0, false);
    }

    public final void Oooo000(Context context, Intent intent, C7043OooO0Oo oooO0Oo) {
        if (SystemClock.elapsedRealtime() - this.lastRedirectionTime >= 1000) {
            this.lastRedirectionTime = SystemClock.elapsedRealtime();
            Log.e("Redirections", "---------- BEGIN ----------");
            Log.e("Redirections", "Code Execute for redirection.");
            if (RedirectionUtilsKt.checkRedirection(intent, context)) {
                Log.e("Redirections", "Yes it's an part of redirection");
                String isFrom = RedirectionUtilsKt.isFrom(intent, context);
                boolean isInternalRedirection = RedirectionUtilsKt.isInternalRedirection(intent, context);
                String internalExternalValue = RedirectionUtilsKt.getInternalExternalValue(intent, context);
                String extraId = RedirectionUtilsKt.getExtraId(intent, context);
                if (C8255OooO0o0.OooO0o(isFrom, getResources().getString(R.string.key_open_from_caller)) && isInternalRedirection) {
                    PreferenceHolder preferenceHolder = PreferenceHolder.INSTANCE;
                    preferenceHolder.setCallerRedirectionCount(this, preferenceHolder.getCallerRedirectionCount(this) + 1);
                    Bundle bundle = new Bundle();
                    bundle.putString(getResources().getString(R.string.event_key_action), "caller");
                    bundle.putInt(getResources().getString(R.string.event_key_value), preferenceHolder.getCallerRedirectionCount(this));
                    com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o(bundle, getResources().getString(R.string.event_session_start_from));
                }
                if (!isInternalRedirection) {
                    oOOO0O0O.oO000.OooO0O0.eyd3OXAZgV(this, internalExternalValue);
                    if (oooO0Oo != null) {
                        oooO0Oo.invoke();
                    }
                } else if (C8255OooO0o0.OooO0o(internalExternalValue, getResources().getString(R.string.key_redirect_home))) {
                    OooOoo(false);
                    Oooo0OO(0);
                } else if (C8255OooO0o0.OooO0o(internalExternalValue, getResources().getString(R.string.key_redirect_recent))) {
                    OooOoo(false);
                    Oooo0OO(1);
                } else if (C8255OooO0o0.OooO0o(internalExternalValue, getResources().getString(R.string.key_redirect_favorites))) {
                    OooOoo(false);
                    Oooo0OO(2);
                } else if (C8255OooO0o0.OooO0o(internalExternalValue, getResources().getString(R.string.key_redirect_tool))) {
                    OooOoo(true);
                    Oooo0OO(3);
                } else if (C8255OooO0o0.OooO0o(internalExternalValue, getResources().getString(R.string.key_redirect_image_to_pdf))) {
                    OooOoo(true);
                    Oooo0OO(3);
                    Oooo00O(false, true, new C7043OooO0Oo(this, 0));
                } else if (C8255OooO0o0.OooO0o(internalExternalValue, getResources().getString(R.string.key_redirect_pdf_to_image))) {
                    OooOoo(true);
                    Oooo0OO(3);
                    Oooo00O(false, true, new C7043OooO0Oo(this, 5));
                } else if (C8255OooO0o0.OooO0o(internalExternalValue, getResources().getString(R.string.key_redirect_split_pdf))) {
                    OooOoo(true);
                    Oooo0OO(3);
                    Oooo00O(false, true, new C7043OooO0Oo(this, 6));
                } else if (C8255OooO0o0.OooO0o(internalExternalValue, getResources().getString(R.string.key_redirect_merge_pdf))) {
                    OooOoo(true);
                    Oooo0OO(3);
                    Oooo00O(false, true, new C7043OooO0Oo(this, 10));
                } else if (C8255OooO0o0.OooO0o(internalExternalValue, getResources().getString(R.string.key_redirect_compress_pdf))) {
                    OooOoo(true);
                    Oooo0OO(3);
                    Oooo00O(false, true, new C7043OooO0Oo(this, 11));
                } else if (C8255OooO0o0.OooO0o(internalExternalValue, getResources().getString(R.string.key_redirect_lock_pdf))) {
                    OooOoo(true);
                    Oooo0OO(3);
                    Oooo00O(false, true, new C7043OooO0Oo(this, 12));
                } else if (C8255OooO0o0.OooO0o(internalExternalValue, getResources().getString(R.string.key_redirect_unlock_pdf))) {
                    OooOoo(true);
                    Oooo0OO(3);
                    Oooo00O(false, true, new C7043OooO0Oo(this, 13));
                } else if (C8255OooO0o0.OooO0o(internalExternalValue, getResources().getString(R.string.key_redirect_edit_pdf))) {
                    OooOoo(true);
                    Oooo0OO(3);
                    Oooo00O(false, true, new C7043OooO0Oo(this, 14));
                } else if (C8255OooO0o0.OooO0o(internalExternalValue, getResources().getString(R.string.key_redirect_subscription))) {
                    OooOoo(false);
                    DxDJysLV5r dxDJysLV5r = this.paywallLauncher;
                    if (com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.HISPj7KHQ7.eyd3OXAZgV(this)) {
                        Intent intent2 = new Intent(this, PaywallActivity.class);
                        if (dxDJysLV5r != null) {
                            dxDJysLV5r.Wja3o2vx62(intent2);
                        } else {
                            startActivity(intent2);
                        }
                    }
                    Oooo0OO(0);
                } else if (C8255OooO0o0.OooO0o(internalExternalValue, getResources().getString(R.string.key_redirect_setting))) {
                    OooOoo(false);
                    Oooo0OO(0);
                    Intent intent3 = new Intent(this, SettingActivity.class);
                    Unit unit = Unit.INSTANCE;
                    startActivity(intent3, (Bundle) null);
                } else if (C8255OooO0o0.OooO0o(internalExternalValue, getResources().getString(R.string.key_redirect_doc_view))) {
                    OooOoo(false);
                    Oooo0OO(0);
                    kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.BsUTWEAMAI(), (C9869SJowARcXwM) null, (CoroutineStart) null, new HomeActivity$redirectIntoApplication$10(new Ref$ObjectRef(), this, extraId, (C9872eyd3OXAZgV<? super HomeActivity$redirectIntoApplication$10>) null), 3);
                } else if (oooO0Oo != null) {
                    oooO0Oo.invoke();
                }
            } else {
                Log.e("Redirections", "This is not part of Redirection");
                if (oooO0Oo != null) {
                    oooO0Oo.invoke();
                }
            }
        }
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, oOOO0O0O.oO0000oO.BsUTWEAMAI, oOOO0O0O.o0OOOOOo.Wja3o2vx62] */
    public final void Oooo00O(boolean z, boolean z2, Function0 function0) {
        AdModuleController.Companion.with().setControlOnPreventOpenAdForSystemDialogAndShare(true);
        cWbN6pumKk cwbn6pumkk = this.permissionManager;
        if (cwbn6pumkk != null) {
            ? obj = new Object();
            obj.o0000OO = this;
            obj.o0000OOO = function0;
            obj.o0000OO0 = z;
            cwbn6pumkk.OooO0OO(this, obj, z2);
        }
    }

    public final void Oooo00o(AppCompatTextView appCompatTextView, View view, LottieAnimationView lottieAnimationView) {
        appCompatTextView.setTextColor(this.tabDefaultColor);
        appCompatTextView.setTextAppearance(R.style.MediumBodyXMedium);
        view.setVisibility(0);
        lottieAnimationView.setVisibility(4);
        lottieAnimationView.OyIbF7L6XB();
        lottieAnimationView.setProgress(0.0f);
    }

    public final void Oooo0O0(C7241BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "callback");
        this.bottomNavCallback = bsUTWEAMAI;
    }

    public final void Oooo0OO(int i) {
        String str;
        String str2;
        int i2;
        boolean z;
        int i3 = i;
        int i4 = this.activeTabNumber;
        if (i4 == i3) {
            C6378HISPj7KHQ7.OooOo00(i4);
            int i5 = this.activeTabNumber;
            C6378HISPj7KHQ7.OooOo0O(i5 != 1 ? i5 != 2 ? OperationTypes.ALL : OperationTypes.FAVORITE : OperationTypes.RECENT);
            if (this.activeTabNumber != 3) {
                OooOO0O supportFragmentManager = getSupportFragmentManager();
                C8255OooO0o0.OooOO0o(supportFragmentManager, "getSupportFragmentManager(...)");
                Fragment Oooo00O = supportFragmentManager.Oooo00O("all_file_fragment");
                C7234Wja3o2vx62 wja3o2vx62 = Oooo00O instanceof C7234Wja3o2vx62 ? (C7234Wja3o2vx62) Oooo00O : null;
                if (wja3o2vx62 != null) {
                    wja3o2vx62.OooOO0O();
                    return;
                }
                return;
            }
            return;
        }
        this.activeTabNumber = i3;
        C6378HISPj7KHQ7.OooOo00(i);
        C6378HISPj7KHQ7.OooOo0O(i3 != 1 ? i3 != 2 ? OperationTypes.ALL : OperationTypes.FAVORITE : OperationTypes.RECENT);
        oOOO0O0O.oO000Ooo.BsUTWEAMAI bsUTWEAMAI = this.mBinding;
        if (bsUTWEAMAI != null && i3 >= 0 && i3 < 4) {
            C7228OooOoO0 oooOoO0 = bsUTWEAMAI.DxDJysLV5r;
            if (oooOoO0 != null) {
                AppCompatTextView appCompatTextView = oooOoO0.OooO0oo;
                C8255OooO0o0.OooOO0o(appCompatTextView, "txtMenuAllFile");
                str2 = "txtMenuAllFile";
                AppCompatImageView appCompatImageView = oooOoO0.cWbN6pumKk;
                C8255OooO0o0.OooOO0o(appCompatImageView, "icMenuAllFile");
                str = "icMenuAllFile";
                LottieAnimationView lottieAnimationView = oooOoO0.SJowARcXwM;
                C8255OooO0o0.OooOO0o(lottieAnimationView, "icMenuAllFileAnimated");
                Oooo00o(appCompatTextView, appCompatImageView, lottieAnimationView);
                AppCompatTextView appCompatTextView2 = oooOoO0.OooO;
                C8255OooO0o0.OooOO0o(appCompatTextView2, "txtMenuAllRecent");
                AppCompatImageView appCompatImageView2 = oooOoO0.OyIbF7L6XB;
                C8255OooO0o0.OooOO0o(appCompatImageView2, "icMenuAllRecent");
                LottieAnimationView lottieAnimationView2 = oooOoO0.OooO00o;
                C8255OooO0o0.OooOO0o(lottieAnimationView2, "icMenuAllRecentAnimated");
                Oooo00o(appCompatTextView2, appCompatImageView2, lottieAnimationView2);
                AppCompatTextView appCompatTextView3 = oooOoO0.OooOO0;
                C8255OooO0o0.OooOO0o(appCompatTextView3, "txtMenuFavorites");
                AppCompatImageView appCompatImageView3 = oooOoO0.OooO0O0;
                C8255OooO0o0.OooOO0o(appCompatImageView3, "icMenuFavorites");
                LottieAnimationView lottieAnimationView3 = oooOoO0.OooO0OO;
                C8255OooO0o0.OooOO0o(lottieAnimationView3, "icMenuFavoritesAnimated");
                Oooo00o(appCompatTextView3, appCompatImageView3, lottieAnimationView3);
                AppCompatTextView appCompatTextView4 = oooOoO0.OooOO0O;
                C8255OooO0o0.OooOO0o(appCompatTextView4, "txtMenuTools");
                AppCompatImageView appCompatImageView4 = oooOoO0.OooO0Oo;
                C8255OooO0o0.OooOO0o(appCompatImageView4, "icMenuTools");
                LottieAnimationView lottieAnimationView4 = oooOoO0.OooO0o0;
                C8255OooO0o0.OooOO0o(lottieAnimationView4, "icMenuToolsAnimated");
                Oooo00o(appCompatTextView4, appCompatImageView4, lottieAnimationView4);
                i2 = 3;
            } else {
                str2 = "txtMenuAllFile";
                str = "icMenuAllFile";
                i2 = 3;
            }
            C7235eyd3OXAZgV eyd3oxazgv = i3 == i2 ? this.toolsFragment : this.allDataFileFragment;
            AppCompatImageView appCompatImageView5 = oooOoO0.cWbN6pumKk;
            String str3 = str;
            C8255OooO0o0.OooOO0o(appCompatImageView5, str3);
            OooO0O0.OooOoOO(appCompatImageView5, R.drawable.ic_home);
            int i6 = this.activeTabNumber;
            if (i6 != 0) {
                if (i6 == 1) {
                    AppCompatTextView appCompatTextView5 = oooOoO0.OooO;
                    C8255OooO0o0.OooOO0o(appCompatTextView5, "txtMenuAllRecent");
                    AppCompatImageView appCompatImageView6 = oooOoO0.OyIbF7L6XB;
                    C8255OooO0o0.OooOO0o(appCompatImageView6, "icMenuAllRecent");
                    LottieAnimationView lottieAnimationView5 = oooOoO0.OooO00o;
                    C8255OooO0o0.OooOO0o(lottieAnimationView5, "icMenuAllRecentAnimated");
                    Oooo0(1, appCompatTextView5, appCompatImageView6, lottieAnimationView5);
                } else if (i6 == 2) {
                    AppCompatTextView appCompatTextView6 = oooOoO0.OooOO0;
                    C8255OooO0o0.OooOO0o(appCompatTextView6, "txtMenuFavorites");
                    AppCompatImageView appCompatImageView7 = oooOoO0.OooO0O0;
                    C8255OooO0o0.OooOO0o(appCompatImageView7, "icMenuFavorites");
                    LottieAnimationView lottieAnimationView6 = oooOoO0.OooO0OO;
                    C8255OooO0o0.OooOO0o(lottieAnimationView6, "icMenuFavoritesAnimated");
                    Oooo0(2, appCompatTextView6, appCompatImageView7, lottieAnimationView6);
                } else if (i6 == 3) {
                    AppCompatTextView appCompatTextView7 = oooOoO0.OooOO0O;
                    C8255OooO0o0.OooOO0o(appCompatTextView7, "txtMenuTools");
                    AppCompatImageView appCompatImageView8 = oooOoO0.OooO0Oo;
                    C8255OooO0o0.OooOO0o(appCompatImageView8, "icMenuTools");
                    LottieAnimationView lottieAnimationView7 = oooOoO0.OooO0o0;
                    C8255OooO0o0.OooOO0o(lottieAnimationView7, "icMenuToolsAnimated");
                    Oooo0(3, appCompatTextView7, appCompatImageView8, lottieAnimationView7);
                }
                z = false;
            } else {
                AppCompatTextView appCompatTextView8 = oooOoO0.OooO0oo;
                C8255OooO0o0.OooOO0o(appCompatTextView8, str2);
                AppCompatImageView appCompatImageView9 = oooOoO0.cWbN6pumKk;
                C8255OooO0o0.OooOO0o(appCompatImageView9, str3);
                LottieAnimationView lottieAnimationView8 = oooOoO0.SJowARcXwM;
                C8255OooO0o0.OooOO0o(lottieAnimationView8, "icMenuAllFileAnimated");
                z = false;
                Oooo0(0, appCompatTextView8, appCompatImageView9, lottieAnimationView8);
            }
            if (eyd3oxazgv instanceof C7234Wja3o2vx62) {
                C9203BsUTWEAMAI.Wja3o2vx62().R7N8DF4OVS(new ReloadDocumentEvent());
            }
            OooOoo(i == 3 ? true : z);
            if (this.permissionManager != null && cWbN6pumKk.OooO00o(this, PermissionManager$PermissionsType.PERMISSION_FOR_DOCUMENTS) && eyd3oxazgv != null) {
                eyd3oxazgv.eyd3OXAZgV();
            }
        }
    }

    public final void Oooo0o(OooOO0 oooOO0) {
        this.noInternetDialog = oooOO0;
    }

    public final void Oooo0o0(Fragment fragment, int i) {
        C7228OooOoO0 oooOoO0;
        LinearLayout linearLayout;
        C7230OooOoo0 oooOoo0;
        ConstraintLayout constraintLayout;
        C7228OooOoO0 oooOoO02;
        LinearLayout linearLayout2;
        ConstraintLayout constraintLayout2;
        C7234Wja3o2vx62.OooOOO(this.allDataFileFragment);
        this.isInMultiSelectMode = false;
        this.currentMultiSelectFragment = fragment;
        oOOO0O0O.oO000Ooo.BsUTWEAMAI bsUTWEAMAI = this.mBinding;
        if (!(bsUTWEAMAI == null || (constraintLayout2 = bsUTWEAMAI.HISPj7KHQ7) == null)) {
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(constraintLayout2);
        }
        oOOO0O0O.oO000Ooo.BsUTWEAMAI bsUTWEAMAI2 = this.mBinding;
        if (!(bsUTWEAMAI2 == null || (oooOoO02 = bsUTWEAMAI2.DxDJysLV5r) == null || (linearLayout2 = oooOoO02.OooO0o) == null)) {
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(linearLayout2);
        }
        oOOO0O0O.oO000Ooo.BsUTWEAMAI bsUTWEAMAI3 = this.mBinding;
        if (!(bsUTWEAMAI3 == null || (oooOoo0 = bsUTWEAMAI3.OyIbF7L6XB) == null || (constraintLayout = oooOoo0.DxDJysLV5r) == null)) {
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(constraintLayout);
        }
        oOOO0O0O.oO000Ooo.BsUTWEAMAI bsUTWEAMAI4 = this.mBinding;
        if (bsUTWEAMAI4 != null && (oooOoO0 = bsUTWEAMAI4.DxDJysLV5r) != null && (linearLayout = oooOoO0.OooO0oO) != null) {
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(linearLayout);
        }
    }

    public final void Oooo0oO(int i, int i2) {
        TextView textView;
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        ImageView imageView4;
        ImageView imageView5;
        ImageView imageView6;
        ImageView imageView7;
        ImageView imageView8;
        ImageView imageView9;
        ConstraintLayout constraintLayout;
        oOOO0O0O.oO000Ooo.BsUTWEAMAI bsUTWEAMAI = this.mBinding;
        if (!(bsUTWEAMAI == null || (constraintLayout = bsUTWEAMAI.HISPj7KHQ7) == null)) {
            constraintLayout.setBackgroundColor(i);
        }
        oOOO0O0O.oO000Ooo.BsUTWEAMAI bsUTWEAMAI2 = this.mBinding;
        if (bsUTWEAMAI2 != null && (textView = bsUTWEAMAI2.OooO00o) != null) {
            String valueOf = String.valueOf(textView.getText());
            List o0000OO = oOOO0O0O.oO0oOo00.OooOO0.o0000OO(valueOf, new String[]{MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR}, 0, 6);
            if (o0000OO.size() >= 2 && i2 == 0) {
                String str = (String) o0000OO.get(0);
                SpannableString spannableString = new SpannableString(valueOf);
                spannableString.setSpan(new ForegroundColorSpan(-65536), 0, str.length(), 33);
                int length = str.length() + 1;
                spannableString.setSpan(new ForegroundColorSpan(getColor(R.color.app_text_color)), length, ((String) o0000OO.get(1)).length() + length, 33);
                textView.setText(spannableString);
                oOOO0O0O.oO000Ooo.BsUTWEAMAI bsUTWEAMAI3 = this.mBinding;
                if (!(bsUTWEAMAI3 == null || (imageView9 = bsUTWEAMAI3.cWbN6pumKk) == null)) {
                    imageView9.setImageResource(R.drawable.ic_search_all);
                }
                oOOO0O0O.oO000Ooo.BsUTWEAMAI bsUTWEAMAI4 = this.mBinding;
                if (!(bsUTWEAMAI4 == null || (imageView8 = bsUTWEAMAI4.SJowARcXwM) == null)) {
                    imageView8.setImageResource(R.drawable.ic_black_setting_all);
                }
                oOOO0O0O.oO000Ooo.BsUTWEAMAI bsUTWEAMAI5 = this.mBinding;
                if (bsUTWEAMAI5 != null && (imageView7 = bsUTWEAMAI5.BsUTWEAMAI) != null) {
                    imageView7.setImageResource(R.drawable.ic_black_info_all);
                }
            } else if (i2 == 1) {
                textView.setTextColor(oOOO0O0O.o000OOo0.Wja3o2vx62.getColor(this, R.color.white));
                textView.setText(valueOf);
                oOOO0O0O.oO000Ooo.BsUTWEAMAI bsUTWEAMAI6 = this.mBinding;
                if (!(bsUTWEAMAI6 == null || (imageView6 = bsUTWEAMAI6.cWbN6pumKk) == null)) {
                    imageView6.setImageResource(R.drawable.ic_search_home);
                }
                oOOO0O0O.oO000Ooo.BsUTWEAMAI bsUTWEAMAI7 = this.mBinding;
                if (!(bsUTWEAMAI7 == null || (imageView5 = bsUTWEAMAI7.SJowARcXwM) == null)) {
                    imageView5.setImageResource(R.drawable.ic_setting);
                }
                oOOO0O0O.oO000Ooo.BsUTWEAMAI bsUTWEAMAI8 = this.mBinding;
                if (bsUTWEAMAI8 != null && (imageView4 = bsUTWEAMAI8.BsUTWEAMAI) != null) {
                    imageView4.setImageResource(R.drawable.ic_red_tab_info);
                }
            } else {
                textView.setTextColor(oOOO0O0O.o000OOo0.Wja3o2vx62.getColor(this, R.color.white));
                textView.setText(valueOf);
                oOOO0O0O.oO000Ooo.BsUTWEAMAI bsUTWEAMAI9 = this.mBinding;
                if (!(bsUTWEAMAI9 == null || (imageView3 = bsUTWEAMAI9.cWbN6pumKk) == null)) {
                    imageView3.setImageResource(R.drawable.ic_search_home);
                }
                oOOO0O0O.oO000Ooo.BsUTWEAMAI bsUTWEAMAI10 = this.mBinding;
                if (!(bsUTWEAMAI10 == null || (imageView2 = bsUTWEAMAI10.SJowARcXwM) == null)) {
                    imageView2.setImageResource(R.drawable.ic_setting);
                }
                oOOO0O0O.oO000Ooo.BsUTWEAMAI bsUTWEAMAI11 = this.mBinding;
                if (bsUTWEAMAI11 != null && (imageView = bsUTWEAMAI11.BsUTWEAMAI) != null) {
                    imageView.setImageResource(R.drawable.ic_info);
                }
            }
        }
    }

    public final void OoooO00(int i, boolean z) {
        C7230OooOoo0 oooOoo0;
        TextView textView;
        C7230OooOoo0 oooOoo02;
        AppCompatCheckBox appCompatCheckBox;
        oOOO0O0O.oO000Ooo.BsUTWEAMAI bsUTWEAMAI = this.mBinding;
        if (!(bsUTWEAMAI == null || (oooOoo02 = bsUTWEAMAI.OyIbF7L6XB) == null || (appCompatCheckBox = oooOoo02.Wja3o2vx62) == null)) {
            appCompatCheckBox.setChecked(z);
        }
        oOOO0O0O.oO000Ooo.BsUTWEAMAI bsUTWEAMAI2 = this.mBinding;
        if (bsUTWEAMAI2 != null && (oooOoo0 = bsUTWEAMAI2.OyIbF7L6XB) != null && (textView = oooOoo0.BsUTWEAMAI) != null) {
            String string = getString(R.string.selected);
            textView.setText(i + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + string);
        }
    }

    @C9210OooO0o0(sticky = true, threadMode = ThreadMode.MAIN)
    public final void handleEvents(@NotNull EventBusCommand eventBusCommand) {
        C8255OooO0o0.OooOOO0(eventBusCommand, NotificationCompat.CATEGORY_EVENT);
        if ((eventBusCommand instanceof LoadAutoIntClickEvent) && !com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.cWbN6pumKk()) {
            loadAutoInterstitialAds();
        }
    }

    public final void onBackPressedCallback(boolean z) {
        AdsControlModel.Control.Home homeScreen;
        if (!(getSupportFragmentManager().Oooo000(R.id.fragment_container) instanceof C7234Wja3o2vx62) || this.activeTabNumber == 0) {
            AdsControlModel.Control control = eyd3OXAZgV.HISPj7KHQ7().getControl();
            if (control == null || (homeScreen = control.getHomeScreen()) == null || !homeScreen.getExitAdEnabled() || PreferenceHolder.INSTANCE.isSubscribed(this)) {
                finishAffinity();
                return;
            }
            AdsControlModel.Type type = eyd3OXAZgV.HISPj7KHQ7().getType();
            if (C8255OooO0o0.OooO0o(type != null ? type.getHomeExitAdType() : null, "interstitial")) {
                Intent intent = new Intent(this, ExitScreenActivity.class);
                Unit unit = Unit.INSTANCE;
                startActivity(intent, (Bundle) null);
                finish();
            } else if (!isFinishing() && !isDestroyed()) {
                BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI(this, new oOOO0O0O.o.HISPj7KHQ7(25), new C7043OooO0Oo(this, 3));
                this.exitDialog = bsUTWEAMAI;
                bsUTWEAMAI.show();
            }
        } else {
            Oooo0OO(0);
            this.activeTabNumber = 0;
        }
    }

    /* JADX WARNING: type inference failed for: r1v12, types: [oOOO0O0O.oO0000oO.cWbN6pumKk, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v74, types: [com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.eyd3OXAZgV, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v80, types: [oOOO0O0O.oO00000.Wja3o2vx62, java.lang.Object] */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onCreate(android.os.Bundle r45) {
        /*
            r44 = this;
            r8 = r44
            r0 = 4
            r7 = 3
            r10 = 2
            r11 = 0
            super.onCreate(r45)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder r12 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder.INSTANCE
            boolean r1 = r12.isOnboardingProcessDone(r8)
            r13 = 1
            if (r1 == 0) goto L_0x0015
            r12.setUserReachedAtHome(r8, r13)
        L_0x0015:
            r14 = 2131953144(0x7f1305f8, float:1.954275E38)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0Oo(r14, r8)
            oOOO0O0O.oO0OOoo0.Wja3o2vx62 r1 = r8.callSettingPermissionHelper
            r1.OyIbF7L6XB(r14)
            android.view.LayoutInflater r1 = r44.getLayoutInflater()
            r2 = 2131558437(0x7f0d0025, float:1.874219E38)
            r15 = 0
            android.view.View r1 = r1.inflate(r2, r15, r11)
            r2 = 2131361938(0x7f0a0092, float:1.8343642E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            r18 = r3
            androidx.constraintlayout.widget.ConstraintLayout r18 = (androidx.constraintlayout.widget.ConstraintLayout) r18
            java.lang.String r3 = "Missing required view with ID: "
            if (r18 == 0) goto L_0x0647
            r2 = 2131362491(0x7f0a02bb, float:1.8344764E38)
            android.view.View r4 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            r19 = r4
            android.widget.FrameLayout r19 = (android.widget.FrameLayout) r19
            if (r19 == 0) goto L_0x0647
            r2 = 2131362506(0x7f0a02ca, float:1.8344795E38)
            android.view.View r4 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            r20 = r4
            android.widget.FrameLayout r20 = (android.widget.FrameLayout) r20
            if (r20 == 0) goto L_0x0647
            r2 = 2131362655(0x7f0a035f, float:1.8345097E38)
            android.view.View r4 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            if (r4 == 0) goto L_0x0647
            r2 = 2131362026(0x7f0a00ea, float:1.834382E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r4)
            r23 = r5
            android.widget.LinearLayout r23 = (android.widget.LinearLayout) r23
            if (r23 == 0) goto L_0x0635
            r2 = 2131362027(0x7f0a00eb, float:1.8343823E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r4)
            r24 = r5
            android.widget.LinearLayout r24 = (android.widget.LinearLayout) r24
            if (r24 == 0) goto L_0x0635
            r2 = 2131362028(0x7f0a00ec, float:1.8343825E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r4)
            r25 = r5
            android.widget.LinearLayout r25 = (android.widget.LinearLayout) r25
            if (r25 == 0) goto L_0x0635
            r2 = 2131362029(0x7f0a00ed, float:1.8343827E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r4)
            r26 = r5
            android.widget.LinearLayout r26 = (android.widget.LinearLayout) r26
            if (r26 == 0) goto L_0x0635
            r2 = 2131362030(0x7f0a00ee, float:1.834383E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r4)
            r27 = r5
            android.widget.LinearLayout r27 = (android.widget.LinearLayout) r27
            if (r27 == 0) goto L_0x0635
            r2 = 2131362031(0x7f0a00ef, float:1.8343831E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r4)
            r28 = r5
            android.widget.LinearLayout r28 = (android.widget.LinearLayout) r28
            if (r28 == 0) goto L_0x0635
            r2 = 2131362569(0x7f0a0309, float:1.8344922E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r4)
            r29 = r5
            androidx.appcompat.widget.AppCompatImageView r29 = (androidx.appcompat.widget.AppCompatImageView) r29
            if (r29 == 0) goto L_0x0635
            r2 = 2131362570(0x7f0a030a, float:1.8344924E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r4)
            r30 = r5
            com.airbnb.lottie.LottieAnimationView r30 = (com.airbnb.lottie.LottieAnimationView) r30
            if (r30 == 0) goto L_0x0635
            r2 = 2131362571(0x7f0a030b, float:1.8344926E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r4)
            r31 = r5
            androidx.appcompat.widget.AppCompatImageView r31 = (androidx.appcompat.widget.AppCompatImageView) r31
            if (r31 == 0) goto L_0x0635
            r2 = 2131362572(0x7f0a030c, float:1.8344928E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r4)
            r32 = r5
            com.airbnb.lottie.LottieAnimationView r32 = (com.airbnb.lottie.LottieAnimationView) r32
            if (r32 == 0) goto L_0x0635
            r2 = 2131362573(0x7f0a030d, float:1.834493E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r4)
            r33 = r5
            androidx.appcompat.widget.AppCompatImageView r33 = (androidx.appcompat.widget.AppCompatImageView) r33
            if (r33 == 0) goto L_0x0635
            r2 = 2131362574(0x7f0a030e, float:1.8344932E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r4)
            r34 = r5
            com.airbnb.lottie.LottieAnimationView r34 = (com.airbnb.lottie.LottieAnimationView) r34
            if (r34 == 0) goto L_0x0635
            r2 = 2131362575(0x7f0a030f, float:1.8344934E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r4)
            r35 = r5
            androidx.appcompat.widget.AppCompatImageView r35 = (androidx.appcompat.widget.AppCompatImageView) r35
            if (r35 == 0) goto L_0x0635
            r2 = 2131362576(0x7f0a0310, float:1.8344936E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r4)
            r36 = r5
            com.airbnb.lottie.LottieAnimationView r36 = (com.airbnb.lottie.LottieAnimationView) r36
            if (r36 == 0) goto L_0x0635
            r2 = 2131362817(0x7f0a0401, float:1.8345425E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r4)
            r37 = r5
            android.widget.LinearLayout r37 = (android.widget.LinearLayout) r37
            if (r37 == 0) goto L_0x0635
            r2 = 2131362837(0x7f0a0415, float:1.8345466E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r4)
            r38 = r5
            android.widget.LinearLayout r38 = (android.widget.LinearLayout) r38
            if (r38 == 0) goto L_0x0635
            r22 = r4
            androidx.constraintlayout.widget.ConstraintLayout r22 = (androidx.constraintlayout.widget.ConstraintLayout) r22
            r2 = 2131363753(0x7f0a07a9, float:1.8347324E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r4)
            r39 = r5
            androidx.appcompat.widget.AppCompatTextView r39 = (androidx.appcompat.widget.AppCompatTextView) r39
            if (r39 == 0) goto L_0x0635
            r2 = 2131363754(0x7f0a07aa, float:1.8347326E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r4)
            r40 = r5
            androidx.appcompat.widget.AppCompatTextView r40 = (androidx.appcompat.widget.AppCompatTextView) r40
            if (r40 == 0) goto L_0x0635
            r2 = 2131363755(0x7f0a07ab, float:1.8347328E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r4)
            r41 = r5
            androidx.appcompat.widget.AppCompatTextView r41 = (androidx.appcompat.widget.AppCompatTextView) r41
            if (r41 == 0) goto L_0x0635
            r2 = 2131363756(0x7f0a07ac, float:1.834733E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r4)
            r42 = r5
            androidx.appcompat.widget.AppCompatTextView r42 = (androidx.appcompat.widget.AppCompatTextView) r42
            if (r42 == 0) goto L_0x0635
            r2 = 2131363798(0x7f0a07d6, float:1.8347415E38)
            android.view.View r43 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r4)
            if (r43 == 0) goto L_0x0635
            oOOO0O0O.oO000Ooo.OooOoO0 r2 = new oOOO0O0O.oO000Ooo.OooOoO0
            r21 = r2
            r21.<init>(r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43)
            r4 = 2131362701(0x7f0a038d, float:1.834519E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r4, r1)
            r22 = r5
            android.widget.ImageView r22 = (android.widget.ImageView) r22
            if (r22 == 0) goto L_0x0633
            r4 = 2131362712(0x7f0a0398, float:1.8345212E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r4, r1)
            r23 = r5
            android.widget.ImageView r23 = (android.widget.ImageView) r23
            if (r23 == 0) goto L_0x0633
            r4 = 2131362722(0x7f0a03a2, float:1.8345233E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r4, r1)
            r24 = r5
            android.widget.ImageView r24 = (android.widget.ImageView) r24
            if (r24 == 0) goto L_0x0633
            r4 = 2131362725(0x7f0a03a5, float:1.8345239E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r4, r1)
            r25 = r5
            android.widget.ImageView r25 = (android.widget.ImageView) r25
            if (r25 == 0) goto L_0x0633
            r4 = 2131363125(0x7f0a0535, float:1.834605E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r4, r1)
            if (r5 == 0) goto L_0x0633
            r4 = 2131361793(0x7f0a0001, float:1.8343348E38)
            android.view.View r6 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r4, r5)
            android.widget.TextView r6 = (android.widget.TextView) r6
            if (r6 == 0) goto L_0x0621
            r4 = 2131362039(0x7f0a00f7, float:1.8343847E38)
            android.view.View r6 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r4, r5)
            r28 = r6
            androidx.appcompat.widget.AppCompatImageView r28 = (androidx.appcompat.widget.AppCompatImageView) r28
            if (r28 == 0) goto L_0x0621
            r4 = 2131362156(0x7f0a016c, float:1.8344085E38)
            android.view.View r6 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r4, r5)
            r29 = r6
            androidx.appcompat.widget.AppCompatCheckBox r29 = (androidx.appcompat.widget.AppCompatCheckBox) r29
            if (r29 == 0) goto L_0x0621
            r4 = 2131362808(0x7f0a03f8, float:1.8345407E38)
            android.view.View r6 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r4, r5)
            r30 = r6
            android.widget.LinearLayout r30 = (android.widget.LinearLayout) r30
            if (r30 == 0) goto L_0x0621
            r31 = r5
            androidx.constraintlayout.widget.ConstraintLayout r31 = (androidx.constraintlayout.widget.ConstraintLayout) r31
            r4 = 2131363665(0x7f0a0751, float:1.8347145E38)
            android.view.View r6 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r4, r5)
            r32 = r6
            android.widget.TextView r32 = (android.widget.TextView) r32
            if (r32 == 0) goto L_0x0621
            oOOO0O0O.oO000Ooo.OooOoo0 r4 = new oOOO0O0O.oO000Ooo.OooOoo0
            r26 = r4
            r27 = r31
            r26.<init>(r27, r28, r29, r30, r31, r32)
            r5 = 2131363577(0x7f0a06f9, float:1.8346967E38)
            android.view.View r6 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r5, r1)
            r27 = r6
            android.widget.TextView r27 = (android.widget.TextView) r27
            if (r27 == 0) goto L_0x061f
            oOOO0O0O.oO000Ooo.BsUTWEAMAI r3 = new oOOO0O0O.oO000Ooo.BsUTWEAMAI
            r17 = r1
            androidx.constraintlayout.widget.ConstraintLayout r17 = (androidx.constraintlayout.widget.ConstraintLayout) r17
            r16 = r3
            r21 = r2
            r26 = r4
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r8.mBinding = r3
            androidx.constraintlayout.widget.ConstraintLayout r1 = r3.HISPj7KHQ7()
            r8.setContentView((android.view.View) r1)
            oOOO0O0O.oOOO0OO.BsUTWEAMAI r1 = oOOO0O0O.oOOO0OO.C9203BsUTWEAMAI.Wja3o2vx62()
            r1.OooO00o(r8)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.RCCommonDetailsModel r1 = oOOO0O0O.o.eyd3OXAZgV.eyd3OXAZgV()
            if (r1 == 0) goto L_0x0236
            int r1 = r1.getSet_default_dialog_counter()
            goto L_0x0237
        L_0x0236:
            r1 = r7
        L_0x0237:
            oOOO0O0O.oO000O0o.C7213Wja3o2vx62.eyd3OXAZgV(r1)
            kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
            r1.<init>()
            boolean r2 = r44.OooOoo0()
            if (r2 == 0) goto L_0x027d
            android.content.Intent r2 = r44.getIntent()
            java.lang.String r3 = "KEY_SELECTED_FILE_URI"
            java.lang.String r2 = r2.getStringExtra(r3)
            boolean r3 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooOOO0(r2)
            if (r3 == 0) goto L_0x027d
            oOOO0O0O.oO0oOoO0.OooOo0 r3 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.BsUTWEAMAI()
            com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity$handleShortcut$1 r4 = new com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity$handleShortcut$1
            r4.<init>(r1, r8, r2, r15)
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(r3, r15, r15, r4, r7)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel r1 = oOOO0O0O.o.eyd3OXAZgV.HISPj7KHQ7()
            r2 = 2131951708(0x7f13005c, float:1.9539838E38)
            java.lang.String r2 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r2, r8)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control r1 = r1.getControl()
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Home r1 = r1.getHomeScreen()
            boolean r1 = r1.getDocBackIntEnable()
            r3 = 20
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OyIbF7L6XB(r8, r2, r15, r1, r3)
        L_0x027d:
            oOOO0O0O.oO0000oO.cWbN6pumKk r1 = new oOOO0O0O.oO0000oO.cWbN6pumKk
            r1.<init>()
            r8.permissionManager = r1
            r1.cWbN6pumKk(r8)
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0oO(r44)
            r16 = 1
            if (r1 == 0) goto L_0x02bf
            long r1 = r12.getSessionCount(r8)
            int r1 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            if (r1 == 0) goto L_0x02bf
            oOOO0O0O.oO0000oO.cWbN6pumKk r1 = r8.permissionManager
            if (r1 == 0) goto L_0x02bf
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.permission.PermissionManager$PermissionsType r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.permission.PermissionManager$PermissionsType.PERMISSION_FOR_DOCUMENTS
            boolean r1 = oOOO0O0O.oO0000oO.cWbN6pumKk.OooO00o(r8, r1)
            if (r1 != r13) goto L_0x02bf
            oOOO0O0O.oO000O0O.OooOO0 r6 = new oOOO0O0O.oO000O0O.OooOO0
            oOOO0O0O.oO0000oO.cWbN6pumKk r3 = r8.permissionManager
            oOOO0O0O.o0oOoO.HISPj7KHQ7 r5 = new oOOO0O0O.o0oOoO.HISPj7KHQ7
            r1 = 23
            r5.<init>(r1)
            r18 = 4
            r4 = 0
            r1 = r6
            r2 = r44
            r9 = r6
            r6 = r18
            r1.<init>(r2, r3, r4, r5, r6)
            r8.noInternetDialog = r9
            r9.show()
        L_0x02bf:
            oOOO0O0O.Oooo0.DxDJysLV5r r1 = r8.paywallLauncher
            if (r1 != 0) goto L_0x02d3
            oOOO0O0O.Oooo0O0.OyIbF7L6XB r1 = new oOOO0O0O.Oooo0O0.OyIbF7L6XB
            r1.<init>(r10)
            oOOO0O0O.o0oooOoO.OooO0o0 r2 = new oOOO0O0O.o0oooOoO.OooO0o0
            r2.<init>(r8, r11)
            oOOO0O0O.Oooo0.DxDJysLV5r r1 = r8.registerForActivityResult(r1, r2)
            r8.paywallLauncher = r1
        L_0x02d3:
            oOOO0O0O.Oooo0.DxDJysLV5r r1 = r8.rateUsLauncher
            if (r1 != 0) goto L_0x02e7
            oOOO0O0O.Oooo0O0.OyIbF7L6XB r1 = new oOOO0O0O.Oooo0O0.OyIbF7L6XB
            r1.<init>(r10)
            oOOO0O0O.o0oooOoO.OooO0o r2 = new oOOO0O0O.o0oooOoO.OooO0o
            r2.<init>(r11)
            oOOO0O0O.Oooo0.DxDJysLV5r r1 = r8.registerForActivityResult(r1, r2)
            r8.rateUsLauncher = r1
        L_0x02e7:
            oOOO0O0O.Oooo0O0.OyIbF7L6XB r1 = new oOOO0O0O.Oooo0O0.OyIbF7L6XB
            r1.<init>(r13)
            oOOO0O0O.o0oooOoO.OooO0o0 r2 = new oOOO0O0O.o0oooOoO.OooO0o0
            r2.<init>(r8, r13)
            oOOO0O0O.Oooo0.DxDJysLV5r r1 = r8.registerForActivityResult(r1, r2)
            r8.notificationPermissionLauncher = r1
            oOOO0O0O.oO000Ooo.BsUTWEAMAI r1 = r8.mBinding
            if (r1 == 0) goto L_0x030c
            android.widget.ImageView r1 = r1.BsUTWEAMAI
            if (r1 == 0) goto L_0x030c
            boolean r2 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt.OyIbF7L6XB(r44)
            if (r2 == 0) goto L_0x0307
            r2 = r11
            goto L_0x0309
        L_0x0307:
            r2 = 8
        L_0x0309:
            r1.setVisibility(r2)
        L_0x030c:
            oOOO0O0O.oO00000.Wja3o2vx62 r1 = oOOO0O0O.oO00000.Wja3o2vx62.instance
            if (r1 != 0) goto L_0x031a
            oOOO0O0O.oO00000.Wja3o2vx62 r1 = new oOOO0O0O.oO00000.Wja3o2vx62
            r1.<init>()
            oOOO0O0O.oO00000.Wja3o2vx62.instance = r1
        L_0x031a:
            oOOO0O0O.oO00000.Wja3o2vx62 r1 = oOOO0O0O.oO00000.Wja3o2vx62.instance
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r1)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.RcAppUpdateModel r1 = r1.OooO0Oo(r8)
            r8.rcInAppUpdate = r1
            r44.OooOoO()
            oOOO0O0O.oO0O00o.HISPj7KHQ7 r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.eyd3OXAZgV.HISPj7KHQ7
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.eyd3OXAZgV r2 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.eyd3OXAZgV.instance
            if (r2 != 0) goto L_0x0348
            monitor-enter(r1)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.eyd3OXAZgV r2 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.eyd3OXAZgV.instance     // Catch:{ all -> 0x0342 }
            if (r2 != 0) goto L_0x0344
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.eyd3OXAZgV r2 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.eyd3OXAZgV     // Catch:{ all -> 0x0342 }
            r2.<init>()     // Catch:{ all -> 0x0342 }
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.eyd3OXAZgV.instance = r2     // Catch:{ all -> 0x0342 }
            goto L_0x0344
        L_0x0342:
            r0 = move-exception
            goto L_0x0346
        L_0x0344:
            monitor-exit(r1)
            goto L_0x0348
        L_0x0346:
            monitor-exit(r1)
            throw r0
        L_0x0348:
            r2.DxDJysLV5r(r8)
            r44.OooOoO()
            androidx.activity.DxDJysLV5r r1 = r44.getOnBackPressedDispatcher()
            oOOO0O0O.o0oooOoO.OooO0oO r2 = new oOOO0O0O.o0oooOoO.OooO0oO
            r3 = 9
            r2.<init>(r8, r3)
            oOOO0O0O.oOOoOoOO.C9591OooOO0o.SJowARcXwM(r1, r15, r2, r7)
            oOOO0O0O.oO000Ooo.BsUTWEAMAI r1 = r8.mBinding
            if (r1 == 0) goto L_0x036e
            android.widget.ImageView r1 = r1.R7N8DF4OVS
            if (r1 == 0) goto L_0x036e
            oOOO0O0O.o0oooOoO.OooO0oO r2 = new oOOO0O0O.o0oooOoO.OooO0oO
            r3 = 10
            r2.<init>(r8, r3)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r1, r2)
        L_0x036e:
            oOOO0O0O.oO000Ooo.BsUTWEAMAI r1 = r8.mBinding
            if (r1 == 0) goto L_0x0380
            android.widget.ImageView r1 = r1.cWbN6pumKk
            if (r1 == 0) goto L_0x0380
            oOOO0O0O.o0oooOoO.OooO0oO r2 = new oOOO0O0O.o0oooOoO.OooO0oO
            r3 = 11
            r2.<init>(r8, r3)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r1, r2)
        L_0x0380:
            oOOO0O0O.oO000Ooo.BsUTWEAMAI r1 = r8.mBinding
            if (r1 == 0) goto L_0x0392
            android.widget.ImageView r1 = r1.SJowARcXwM
            if (r1 == 0) goto L_0x0392
            oOOO0O0O.o0oooOoO.OooO0oO r2 = new oOOO0O0O.o0oooOoO.OooO0oO
            r3 = 12
            r2.<init>(r8, r3)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r1, r2)
        L_0x0392:
            oOOO0O0O.oO000Ooo.BsUTWEAMAI r1 = r8.mBinding
            if (r1 == 0) goto L_0x03a4
            android.widget.ImageView r1 = r1.BsUTWEAMAI
            if (r1 == 0) goto L_0x03a4
            oOOO0O0O.o0oooOoO.OooO0oO r2 = new oOOO0O0O.o0oooOoO.OooO0oO
            r3 = 13
            r2.<init>(r8, r3)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r1, r2)
        L_0x03a4:
            r1 = 2131099723(0x7f06004b, float:1.7811807E38)
            int r2 = oOOO0O0O.o000OOo0.Wja3o2vx62.getColor(r8, r1)
            r8.tabDefaultColor = r2
            r2 = 2131099706(0x7f06003a, float:1.7811773E38)
            int r3 = oOOO0O0O.o000OOo0.Wja3o2vx62.getColor(r8, r2)
            r8.tabSelectedColor = r3
            int r1 = oOOO0O0O.o000OOo0.Wja3o2vx62.getColor(r8, r1)
            r8.tabDefaultColor = r1
            int r1 = oOOO0O0O.o000OOo0.Wja3o2vx62.getColor(r8, r2)
            r8.tabSelectedColor = r1
            oOOO0O0O.oO000Ooo.BsUTWEAMAI r1 = r8.mBinding
            if (r1 == 0) goto L_0x0406
            oOOO0O0O.oO000Ooo.OooOoO0 r1 = r1.DxDJysLV5r
            if (r1 == 0) goto L_0x0406
            java.lang.String r2 = "btmMenuAllFiles"
            android.widget.LinearLayout r3 = r1.HISPj7KHQ7
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r2)
            oOOO0O0O.o0oooOoO.OooO0oO r2 = new oOOO0O0O.o0oooOoO.OooO0oO
            r2.<init>(r8, r11)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r3, r2)
            java.lang.String r2 = "btmMenuRecent"
            android.widget.LinearLayout r3 = r1.eyd3OXAZgV
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r2)
            oOOO0O0O.o0oooOoO.OooO0oO r2 = new oOOO0O0O.o0oooOoO.OooO0oO
            r2.<init>(r8, r13)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r3, r2)
            java.lang.String r2 = "btmMenuFavorites"
            android.widget.LinearLayout r3 = r1.Wja3o2vx62
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r2)
            oOOO0O0O.o0oooOoO.OooO0oO r2 = new oOOO0O0O.o0oooOoO.OooO0oO
            r2.<init>(r8, r10)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r3, r2)
            java.lang.String r2 = "btmMenuTools"
            android.widget.LinearLayout r1 = r1.DxDJysLV5r
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)
            oOOO0O0O.o0oooOoO.OooO0oO r2 = new oOOO0O0O.o0oooOoO.OooO0oO
            r2.<init>(r8, r7)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r1, r2)
        L_0x0406:
            android.content.res.Resources r1 = r44.getResources()
            java.lang.String r9 = r1.getString(r14)
            java.lang.String r1 = "getString(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r9, r1)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel r10 = oOOO0O0O.o.eyd3OXAZgV.HISPj7KHQ7()
            oOOO0O0O.oO000Ooo.BsUTWEAMAI r1 = r8.mBinding
            r8.OooOooO(r10, r1)
            kotlin.Pair r1 = new kotlin.Pair
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Type r2 = r10.getType()
            java.lang.String r2 = r2.getSmallType()
            java.lang.String r14 = "gen"
            r1.<init>(r14, r2)
            java.lang.Object r2 = r1.getFirst()
            r3 = r2
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r1 = r1.getSecond()
            r4 = r1
            java.lang.String r4 = (java.lang.String) r4
            r6 = 1
            r7 = 208(0xd0, float:2.91E-43)
            r5 = 0
            r1 = r44
            r2 = r9
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOOOO(r1, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            kotlin.Pair r1 = new kotlin.Pair
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Type r2 = r10.getType()
            java.lang.String r2 = r2.getBigType()
            r1.<init>(r14, r2)
            java.lang.Object r2 = r1.getFirst()
            r3 = r2
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r1 = r1.getSecond()
            r4 = r1
            java.lang.String r4 = (java.lang.String) r4
            r6 = 1
            r7 = 208(0xd0, float:2.91E-43)
            r5 = 0
            r1 = r44
            r2 = r9
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOOOO(r1, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control r1 = r10.getControl()
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Home r1 = r1.getHomeScreen()
            boolean r1 = r1.getExitAdEnabled()
            if (r1 == 0) goto L_0x04ac
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Type r1 = r10.getType()
            java.lang.String r1 = r1.getHomeExitAdType()
            java.lang.String r2 = "interstitial"
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r2)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV r2 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.HISPj7KHQ7
            if (r1 == 0) goto L_0x049e
            oOOO0O0O.o.HISPj7KHQ7 r6 = new oOOO0O0O.o.HISPj7KHQ7
            r1 = 26
            r6.<init>(r1)
            java.lang.String r4 = "homeExit"
            r5 = 1
            r1 = r2
            r2 = r44
            r3 = r9
            r1.SJowARcXwM(r2, r3, r4, r5, r6)
            goto L_0x04ac
        L_0x049e:
            java.lang.String r3 = "homeExit"
            java.lang.String r4 = "big_native"
            r6 = 1
            r7 = 192(0xc0, float:2.69E-43)
            r5 = 0
            r1 = r44
            r2 = r9
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOOOO(r1, r2, r3, r4, r5, r6, r7)
        L_0x04ac:
            if (r45 != 0) goto L_0x04bb
            android.content.Intent r1 = r44.getIntent()
            oOOO0O0O.o0oooOoO.OooO0Oo r2 = new oOOO0O0O.o0oooOoO.OooO0Oo
            r2.<init>(r8, r0)
            r8.Oooo000(r8, r1, r2)
            goto L_0x04c1
        L_0x04bb:
            r8.Oooo0OO(r11)
            r8.OooOoo(r11)
        L_0x04c1:
            oOOO0O0O.oO000Ooo.BsUTWEAMAI r1 = r8.mBinding
            if (r1 == 0) goto L_0x04d5
            oOOO0O0O.oO000Ooo.OooOoo0 r1 = r1.OyIbF7L6XB
            if (r1 == 0) goto L_0x04d5
            androidx.appcompat.widget.AppCompatImageView r1 = r1.HISPj7KHQ7
            if (r1 == 0) goto L_0x04d5
            oOOO0O0O.o0oooOoO.OooO0oO r2 = new oOOO0O0O.o0oooOoO.OooO0oO
            r2.<init>(r8, r0)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r1, r2)
        L_0x04d5:
            oOOO0O0O.oO000Ooo.BsUTWEAMAI r0 = r8.mBinding
            if (r0 == 0) goto L_0x04ea
            oOOO0O0O.oO000Ooo.OooOoo0 r0 = r0.OyIbF7L6XB
            if (r0 == 0) goto L_0x04ea
            android.widget.LinearLayout r0 = r0.eyd3OXAZgV
            if (r0 == 0) goto L_0x04ea
            oOOO0O0O.o0oooOoO.OooO0oO r1 = new oOOO0O0O.o0oooOoO.OooO0oO
            r2 = 5
            r1.<init>(r8, r2)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r0, r1)
        L_0x04ea:
            oOOO0O0O.oO000Ooo.BsUTWEAMAI r0 = r8.mBinding
            if (r0 == 0) goto L_0x04ff
            oOOO0O0O.oO000Ooo.OooOoo0 r0 = r0.OyIbF7L6XB
            if (r0 == 0) goto L_0x04ff
            androidx.appcompat.widget.AppCompatCheckBox r0 = r0.Wja3o2vx62
            if (r0 == 0) goto L_0x04ff
            oOOO0O0O.o0oooOoO.OooO0oO r1 = new oOOO0O0O.o0oooOoO.OooO0oO
            r2 = 6
            r1.<init>(r8, r2)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r0, r1)
        L_0x04ff:
            oOOO0O0O.oO000Ooo.BsUTWEAMAI r0 = r8.mBinding
            if (r0 == 0) goto L_0x0514
            oOOO0O0O.oO000Ooo.OooOoO0 r0 = r0.DxDJysLV5r
            if (r0 == 0) goto L_0x0514
            android.widget.LinearLayout r0 = r0.BsUTWEAMAI
            if (r0 == 0) goto L_0x0514
            oOOO0O0O.o0oooOoO.OooO0oO r1 = new oOOO0O0O.o0oooOoO.OooO0oO
            r2 = 7
            r1.<init>(r8, r2)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r0, r1)
        L_0x0514:
            oOOO0O0O.oO000Ooo.BsUTWEAMAI r0 = r8.mBinding
            if (r0 == 0) goto L_0x052a
            oOOO0O0O.oO000Ooo.OooOoO0 r0 = r0.DxDJysLV5r
            if (r0 == 0) goto L_0x052a
            android.widget.LinearLayout r0 = r0.R7N8DF4OVS
            if (r0 == 0) goto L_0x052a
            oOOO0O0O.o0oooOoO.OooO0oO r1 = new oOOO0O0O.o0oooOoO.OooO0oO
            r2 = 8
            r1.<init>(r8, r2)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r0, r1)
        L_0x052a:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.RCCommonDetailsModel r0 = oOOO0O0O.o.eyd3OXAZgV.eyd3OXAZgV()
            if (r0 == 0) goto L_0x053a
            boolean r0 = r0.isAppMonitorServiceEnable()
            if (r0 != r13) goto L_0x053a
            oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OoooO(r44)
            goto L_0x053d
        L_0x053a:
            oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OoooOO0(r44)
        L_0x053d:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.SplashAdController r0 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.SplashAdController.INSTANCE
            oOOO0O0O.o0oOoO.HISPj7KHQ7 r1 = new oOOO0O0O.o0oOoO.HISPj7KHQ7
            r2 = 24
            r1.<init>(r2)
            r2 = 2000(0x7d0, double:9.88E-321)
            android.app.Dialog r0 = r0.showInterstitialAdAtOtherScreen(r8, r2, r1)
            boolean r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.HISPj7KHQ7.eyd3OXAZgV(r44)
            if (r1 == 0) goto L_0x0557
            java.lang.String r1 = "spl"
            r8.addDialogToAutoCloseable(r8, r1, r0)
        L_0x0557:
            long r0 = r12.getSessionCount(r8)
            int r0 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
            if (r0 == 0) goto L_0x0561
            r0 = r13
            goto L_0x0562
        L_0x0561:
            r0 = r11
        L_0x0562:
            java.lang.String r1 = "@@@"
            java.lang.String r2 = "onCreate:shouldRequestPermission "
            android.util.Log.e(r1, r2)
            if (r0 == 0) goto L_0x061b
            java.lang.String r0 = "@@@"
            java.lang.String r1 = "onCreate: "
            android.util.Log.e(r0, r1)
            boolean r0 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt.cWbN6pumKk()
            java.lang.String r1 = "getActiveNotifications(...)"
            r2 = 2131953236(0x7f130654, float:1.9542937E38)
            r3 = 2131427423(0x7f0b005f, float:1.8476462E38)
            if (r0 != 0) goto L_0x05ba
            boolean r0 = oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOOoo(r44)
            if (r0 == 0) goto L_0x05b6
            android.content.res.Resources r0 = r44.getResources()
            int r0 = r0.getInteger(r3)
            android.app.NotificationManager r3 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.Oooo00o(r44)
            android.service.notification.StatusBarNotification[] r3 = r3.getActiveNotifications()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r1)
            int r1 = r3.length
        L_0x059a:
            if (r11 >= r1) goto L_0x05a7
            r4 = r3[r11]
            int r4 = r4.getId()
            if (r4 != r0) goto L_0x05a5
            goto L_0x05b6
        L_0x05a5:
            int r11 = r11 + r13
            goto L_0x059a
        L_0x05a7:
            oOOO0O0O.oO000o0o.HISPj7KHQ7 r0 = new oOOO0O0O.oO000o0o.HISPj7KHQ7
            java.lang.String r1 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r2, r8)
            r0.<init>(r8, r1)
            r0.eyd3OXAZgV()
            r0.BsUTWEAMAI()
        L_0x05b6:
            r44.OooOoO0()
            goto L_0x061e
        L_0x05ba:
            java.lang.String r0 = "android.permission.POST_NOTIFICATIONS"
            boolean r4 = r8.checkRuntimePermission(r0)
            if (r4 == 0) goto L_0x05fc
            boolean r0 = oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOOoo(r44)
            if (r0 == 0) goto L_0x05f8
            android.content.res.Resources r0 = r44.getResources()
            int r0 = r0.getInteger(r3)
            android.app.NotificationManager r3 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.Oooo00o(r44)
            android.service.notification.StatusBarNotification[] r3 = r3.getActiveNotifications()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r1)
            int r1 = r3.length
        L_0x05dc:
            if (r11 >= r1) goto L_0x05e9
            r4 = r3[r11]
            int r4 = r4.getId()
            if (r4 != r0) goto L_0x05e7
            goto L_0x05f8
        L_0x05e7:
            int r11 = r11 + r13
            goto L_0x05dc
        L_0x05e9:
            oOOO0O0O.oO000o0o.HISPj7KHQ7 r0 = new oOOO0O0O.oO000o0o.HISPj7KHQ7
            java.lang.String r1 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r2, r8)
            r0.<init>(r8, r1)
            r0.eyd3OXAZgV()
            r0.BsUTWEAMAI()
        L_0x05f8:
            r44.OooOoO0()
            goto L_0x061e
        L_0x05fc:
            boolean r1 = r8.shouldRationalPermission(r0)
            if (r1 == 0) goto L_0x0617
            com.grow.common.utilities.ads.AdModuleController$Companion r1 = com.grow.common.utilities.ads.AdModuleController.Companion
            com.grow.common.utilities.ads.AdModuleController r1 = r1.with()
            r1.setControlOnPreventOpenAdForSystemDialogAndShare(r13)
            oOOO0O0O.Oooo0.DxDJysLV5r r1 = r8.notificationPermissionLauncher
            if (r1 == 0) goto L_0x061e
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r1.Wja3o2vx62(r0)
            goto L_0x061e
        L_0x0617:
            r44.OooOoO0()
            goto L_0x061e
        L_0x061b:
            r44.OooOoO0()
        L_0x061e:
            return
        L_0x061f:
            r2 = r5
            goto L_0x0647
        L_0x0621:
            android.content.res.Resources r0 = r5.getResources()
            java.lang.String r0 = r0.getResourceName(r4)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = r3.concat(r0)
            r1.<init>(r0)
            throw r1
        L_0x0633:
            r2 = r4
            goto L_0x0647
        L_0x0635:
            android.content.res.Resources r0 = r4.getResources()
            java.lang.String r0 = r0.getResourceName(r2)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = r3.concat(r0)
            r1.<init>(r0)
            throw r1
        L_0x0647:
            android.content.res.Resources r0 = r1.getResources()
            java.lang.String r0 = r0.getResourceName(r2)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = r3.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity.onCreate(android.os.Bundle):void");
    }

    public final void onDestroy() {
        super.onDestroy();
        C9203BsUTWEAMAI.Wja3o2vx62().OooO0OO(this);
        DxDJysLV5r dxDJysLV5r = this.paywallLauncher;
        if (dxDJysLV5r != null) {
            dxDJysLV5r.eyd3OXAZgV();
        }
        this.paywallLauncher = null;
        DxDJysLV5r dxDJysLV5r2 = this.notificationPermissionLauncher;
        if (dxDJysLV5r2 != null) {
            dxDJysLV5r2.eyd3OXAZgV();
        }
        this.notificationPermissionLauncher = null;
        this.inAppUpdateManager = null;
        this.rcInAppUpdate = null;
        this.permissionManager = null;
        this.mBinding = null;
    }

    public final void onNetworkAvailable() {
        FrameLayout frameLayout;
        super.onNetworkAvailable();
        AdsControlModel HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7();
        oOOO0O0O.oO000Ooo.BsUTWEAMAI bsUTWEAMAI = this.mBinding;
        if (bsUTWEAMAI != null && (frameLayout = bsUTWEAMAI.Wja3o2vx62) != null && frameLayout.getVisibility() != 0) {
            OooOooO(HISPj7KHQ7, this.mBinding);
        }
    }

    public final void onNewIntent(Intent intent) {
        C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
        super.onNewIntent(intent);
        Oooo000(this, intent, (C7043OooO0Oo) null);
    }

    public final void onRestart() {
        C9203BsUTWEAMAI.Wja3o2vx62().R7N8DF4OVS(new ReloadDocumentEvent());
        super.onRestart();
    }

    public final void onResume() {
        ImageView imageView;
        super.onResume();
        com.pdf.read.view.pdfreader.pdfviewer.editor.utils.eyd3OXAZgV.OooO0OO();
        oOOO0O0O.oO000Ooo.BsUTWEAMAI bsUTWEAMAI = this.mBinding;
        if (!(bsUTWEAMAI == null || (imageView = bsUTWEAMAI.BsUTWEAMAI) == null)) {
            imageView.setVisibility((this.callSettingPermissionHelper.BsUTWEAMAI() != 0 || !Settings.canDrawOverlays(this)) ? 0 : 8);
        }
        OooOoOO();
    }

    public final boolean wantToLoadAutoInterstitial() {
        return true;
    }
}
