package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.LifecycleOwnerKt;
import com.grow.common.utilities.ads.AdModuleController;
import com.grow.common.utilities.caller.activity.CallerSettingActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.AdsLocalExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.activity.PaywallActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.permission.PermissionManager$PermissionsType;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.RCCommonDetailsModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.round_corner.RoundCornerConstraintLayout;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.Oooo000.C0600OooOoO0;
import oOOO0O0O.Oooo0O0.OyIbF7L6XB;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
import oOOO0O0O.o0oooOoO.C7053OooOOOO;
import oOOO0O0O.o0oooOoO.C7065OooOoo;
import oOOO0O0O.o0oooOoO.C7067OooOooO;
import oOOO0O0O.o0oooOoO.C7068OooOooo;
import oOOO0O0O.o0oooOoO.C7069Oooo00O;
import oOOO0O0O.o0ooooO0.C7139DxDJysLV5r;
import oOOO0O0O.oO0000oO.SJowARcXwM;
import oOOO0O0O.oO0000oO.cWbN6pumKk;
import oOOO0O0O.oO000Ooo.C7216OooO0o0;
import oOOO0O0O.oO000o0.DxDJysLV5r;
import oOOO0O0O.oO000o0.OooO00o;
import oOOO0O0O.oO0OO0OO.Wja3o2vx62;
import oOOO0O0O.oO0OOoo0.C7890Wja3o2vx62;
import oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SettingActivity extends ParentBaseActivity {
    @NotNull
    private static final String[] SUPPORTED_MIME_TYPES = {"application/pdf", "application/msword", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", "application/vnd.ms-powerpoint", "application/vnd.openxmlformats-officedocument.presentationml.presentation", "application/vnd.ms-excel", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", "text/plain"};
    public static final /* synthetic */ int o0000OOO = 0;
    @Nullable
    private C7216OooO0o0 _binding;
    @Nullable
    private DxDJysLV5r bottomSheet;
    @Nullable
    private Wja3o2vx62 callSettingPermissionDialog;
    @NotNull
    private C7890Wja3o2vx62 callSettingPermissionHelper = new C7890Wja3o2vx62(this, new C7068OooOooo(this, 0), new C7053OooOOOO(17));
    @Nullable
    private oOOO0O0O.Oooo0.DxDJysLV5r defaultSetLauncher;
    @Nullable
    private OooO00o installUninstallMonitoringPermissionDialog;
    @Nullable
    private oOOO0O0O.Oooo0.DxDJysLV5r overlayPermissionLauncher;
    @Nullable
    private oOOO0O0O.Oooo0.DxDJysLV5r paywallLauncher;
    @Nullable
    private cWbN6pumKk permissionManager;
    @NotNull
    private final oOOO0O0O.Oooo0.DxDJysLV5r pickDocument = registerForActivityResult(new OyIbF7L6XB(2), new cWbN6pumKk(this));
    private int selectedThemeMode = -1;

    public static Unit OooO(SettingActivity settingActivity, View view) {
        Wja3o2vx62 wja3o2vx62;
        Wja3o2vx62 wja3o2vx622;
        C8255OooO0o0.OooOOO0(view, "it");
        HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_key_set_call_setting, settingActivity));
        settingActivity.callSettingPermissionHelper.OyIbF7L6XB(R.string.screen_settings);
        if (settingActivity.callSettingPermissionHelper.DxDJysLV5r()) {
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7.OooO0oO(settingActivity, R.string.screen_settings, false, new C7068OooOooo(settingActivity, 1));
        } else {
            if (settingActivity.callSettingPermissionDialog == null) {
                String string = settingActivity.getString(R.string.SETTINGS_SCREEN_ACT_EVENT);
                C8255OooO0o0.OooOO0o(string, "getString(...)");
                settingActivity.callSettingPermissionDialog = new Wja3o2vx62(settingActivity, string, new C7065OooOoo(settingActivity, 10), new C7139DxDJysLV5r(17));
            }
            if (!settingActivity.isFinishing() && !settingActivity.isDestroyed() && (wja3o2vx62 = settingActivity.callSettingPermissionDialog) != null && !wja3o2vx62.isShowing() && (wja3o2vx622 = settingActivity.callSettingPermissionDialog) != null) {
                wja3o2vx622.show();
            }
        }
        return Unit.INSTANCE;
    }

    public static Unit OooO0o(SettingActivity settingActivity, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        if (PreferenceHolder.INSTANCE.isSubscribed(settingActivity)) {
            return Unit.INSTANCE;
        }
        HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_key_set_premium, settingActivity));
        HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_key_paywall_o_f_, settingActivity).concat(C3607eyd3OXAZgV.OooOo0o(R.string.screen_settings, settingActivity)));
        oOOO0O0O.Oooo0.DxDJysLV5r dxDJysLV5r = settingActivity.paywallLauncher;
        if (com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.HISPj7KHQ7.eyd3OXAZgV(settingActivity)) {
            Intent intent = new Intent(settingActivity, PaywallActivity.class);
            if (dxDJysLV5r != null) {
                dxDJysLV5r.Wja3o2vx62(intent);
            } else {
                settingActivity.startActivity(intent);
            }
        }
        return Unit.INSTANCE;
    }

    public static void OooO0o0(SettingActivity settingActivity, ActivityResult activityResult) {
        C8255OooO0o0.OooOOO0(activityResult, "activityResult");
        DxDJysLV5r dxDJysLV5r = settingActivity.bottomSheet;
        if (dxDJysLV5r != null) {
            dxDJysLV5r.OooOO0();
        }
    }

    public static Unit OooO0oO(SettingActivity settingActivity, boolean z) {
        if (z) {
            settingActivity.callSettingPermissionHelper.R7N8DF4OVS();
        }
        return Unit.INSTANCE;
    }

    public static Unit OooO0oo(SettingActivity settingActivity, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        settingActivity.getClass();
        int i = DxDJysLV5r.o0000OO;
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(settingActivity, settingActivity.defaultSetLauncher);
        settingActivity.bottomSheet = dxDJysLV5r;
        dxDJysLV5r.show();
        return Unit.INSTANCE;
    }

    public static Unit OooOO0(SettingActivity settingActivity) {
        ImageView imageView;
        settingActivity.getClass();
        settingActivity.startActivity(new Intent(settingActivity, CallerSettingActivity.class));
        RCCommonDetailsModel eyd3OXAZgV = eyd3OXAZgV.eyd3OXAZgV();
        if (eyd3OXAZgV == null || !eyd3OXAZgV.isAppMonitorServiceEnable() || !Settings.canDrawOverlays(settingActivity)) {
            C3595DxDJysLV5r.OoooOO0(settingActivity);
        } else {
            C3595DxDJysLV5r.OoooO(settingActivity);
        }
        C7216OooO0o0 oooO0o0 = settingActivity._binding;
        if (!(oooO0o0 == null || (imageView = oooO0o0.DxDJysLV5r) == null)) {
            imageView.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static Unit OooOO0O(SettingActivity settingActivity, View view) {
        OooO00o oooO00o;
        OooO00o oooO00o2;
        C8255OooO0o0.OooOOO0(view, "it");
        HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_key_set_install_uninstall_monit, settingActivity));
        if (Settings.canDrawOverlays(settingActivity)) {
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7.OooO0oO(settingActivity, R.string.screen_settings, false, new C7068OooOooo(settingActivity, 3));
        } else {
            if (settingActivity.installUninstallMonitoringPermissionDialog == null) {
                String string = settingActivity.getString(R.string.screen_settings);
                C8255OooO0o0.OooOO0o(string, "getString(...)");
                settingActivity.installUninstallMonitoringPermissionDialog = new OooO00o(settingActivity, string, new C7065OooOoo(settingActivity, 11));
            }
            if (!settingActivity.isFinishing() && !settingActivity.isDestroyed() && (oooO00o = settingActivity.installUninstallMonitoringPermissionDialog) != null && !oooO00o.isShowing() && (oooO00o2 = settingActivity.installUninstallMonitoringPermissionDialog) != null) {
                oooO00o2.show();
            }
        }
        return Unit.INSTANCE;
    }

    public static Unit OooOO0o(SettingActivity settingActivity, boolean z) {
        if (z) {
            settingActivity.getClass();
            AdModuleController.Companion.with().setControlOnPreventOpenAdForSystemDialogAndShare(true);
            SJowARcXwM sJowARcXwM = new SJowARcXwM(settingActivity, 1);
            String packageName = settingActivity.getPackageName();
            Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + packageName));
            oOOO0O0O.Oooo0.DxDJysLV5r dxDJysLV5r = settingActivity.overlayPermissionLauncher;
            if (dxDJysLV5r != null) {
                dxDJysLV5r.Wja3o2vx62(intent);
            }
            sJowARcXwM.HISPj7KHQ7(false);
        }
        return Unit.INSTANCE;
    }

    public static final void OooOOO(SettingActivity settingActivity) {
        int i = 0;
        boolean z = settingActivity.callSettingPermissionHelper.BsUTWEAMAI() == 0 && Settings.canDrawOverlays(settingActivity);
        boolean canDrawOverlays = Settings.canDrawOverlays(settingActivity);
        C7216OooO0o0 oooO0o0 = settingActivity._binding;
        C8255OooO0o0.OooOO0(oooO0o0);
        oooO0o0.DxDJysLV5r.setVisibility(z ? 8 : 0);
        C7216OooO0o0 oooO0o02 = settingActivity._binding;
        C8255OooO0o0.OooOO0(oooO0o02);
        if (canDrawOverlays) {
            i = 8;
        }
        oooO0o02.OooO0Oo.setVisibility(i);
    }

    public static Unit OooOOO0(SettingActivity settingActivity, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        if (settingActivity.permissionManager == null || !cWbN6pumKk.OooO00o(settingActivity, PermissionManager$PermissionsType.PERMISSION_FOR_DOCUMENTS)) {
            cWbN6pumKk cwbn6pumkk = settingActivity.permissionManager;
            if (cwbn6pumkk != null) {
                cwbn6pumkk.OooO0OO(settingActivity, new C3471R7N8DF4OVS(settingActivity, 6), true);
            }
        } else {
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7.OooO0oO(settingActivity, R.string.screen_settings, false, new C7068OooOooo(settingActivity, 2));
        }
        return Unit.INSTANCE;
    }

    public final void OooOOOO() {
        C7216OooO0o0 oooO0o0 = this._binding;
        C8255OooO0o0.OooOO0(oooO0o0);
        LinearLayout linearLayout = oooO0o0.HISPj7KHQ7;
        C8255OooO0o0.OooOO0o(linearLayout, "MangeSubscriptionLayout");
        PreferenceHolder preferenceHolder = PreferenceHolder.INSTANCE;
        com.grow.commondata.utils.HISPj7KHQ7.BsUTWEAMAI(linearLayout, preferenceHolder.isSubscribed(this));
        C7216OooO0o0 oooO0o02 = this._binding;
        C8255OooO0o0.OooOO0(oooO0o02);
        LinearLayout linearLayout2 = oooO0o02.eyd3OXAZgV;
        C8255OooO0o0.OooOO0o(linearLayout2, "callSettingLayout");
        com.grow.commondata.utils.HISPj7KHQ7.BsUTWEAMAI(linearLayout2, !preferenceHolder.isSubscribed(this));
        C7216OooO0o0 oooO0o03 = this._binding;
        C8255OooO0o0.OooOO0(oooO0o03);
        LinearLayout linearLayout3 = oooO0o03.OooO0OO;
        C8255OooO0o0.OooOO0o(linearLayout3, "installUninstallLayout");
        com.grow.commondata.utils.HISPj7KHQ7.BsUTWEAMAI(linearLayout3, !preferenceHolder.isSubscribed(this));
        C7216OooO0o0 oooO0o04 = this._binding;
        C8255OooO0o0.OooOO0(oooO0o04);
        boolean isSubscribed = preferenceHolder.isSubscribed(this);
        AppCompatImageView appCompatImageView = oooO0o04.OooO0o0;
        AppCompatTextView appCompatTextView = oooO0o04.OooOOo;
        AppCompatTextView appCompatTextView2 = oooO0o04.OooOOoo;
        AppCompatImageView appCompatImageView2 = oooO0o04.OooO0o;
        LinearLayoutCompat linearLayoutCompat = oooO0o04.OooOO0;
        if (isSubscribed) {
            FrameLayout frameLayout = oooO0o04.OooO00o;
            C8255OooO0o0.OooOO0o(frameLayout, "flNative");
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(frameLayout);
            linearLayoutCompat.setBackgroundResource(R.drawable.ic_setting_premium_bg2);
            appCompatImageView2.setImageResource(R.drawable.ic_setting_premium2);
            appCompatTextView2.setText(C3607eyd3OXAZgV.OooOo0o(R.string.premium_activited, this));
            appCompatTextView.setText(C3607eyd3OXAZgV.OooOo0o(R.string.enjoy_full_experience, this));
            C8255OooO0o0.OooOO0o(appCompatImageView, "ivPremiumArrow");
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(appCompatImageView);
            return;
        }
        linearLayoutCompat.setBackgroundResource(R.drawable.ic_setting_premium_bg);
        appCompatImageView2.setImageResource(R.drawable.ic_setting_premium);
        appCompatTextView2.setText(C3607eyd3OXAZgV.OooOo0o(R.string.get_premium_now, this));
        appCompatTextView.setText(C3607eyd3OXAZgV.OooOo0o(R.string.remove_all_ads, this));
        C8255OooO0o0.OooOO0o(appCompatImageView, "ivPremiumArrow");
        com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(appCompatImageView);
    }

    public final void OooOOOo() {
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        intent.putExtra("android.intent.extra.MIME_TYPES", SUPPORTED_MIME_TYPES);
        intent.setFlags(603979776);
        this.pickDocument.Wja3o2vx62(intent);
    }

    public final void OooOOo() {
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        int intValue = ((Number) C7893HISPj7KHQ7.Wja3o2vx62(-1, "themeMode")).intValue();
        this.selectedThemeMode = intValue;
        if (intValue == -1) {
            C7216OooO0o0 oooO0o0 = this._binding;
            C8255OooO0o0.OooOO0(oooO0o0);
            oooO0o0.OooOOOO.setText(getString(R.string.text_system_default));
        } else if (intValue == 1) {
            C7216OooO0o0 oooO0o02 = this._binding;
            C8255OooO0o0.OooOO0(oooO0o02);
            oooO0o02.OooOOOO.setText(getString(R.string.text_lightmode));
        } else if (intValue != 2) {
            C7216OooO0o0 oooO0o03 = this._binding;
            C8255OooO0o0.OooOO0(oooO0o03);
            oooO0o03.OooOOOO.setText(getString(R.string.text_system_default));
        } else {
            C7216OooO0o0 oooO0o04 = this._binding;
            C8255OooO0o0.OooOO0(oooO0o04);
            oooO0o04.OooOOOO.setText(getString(R.string.text_darkmode));
        }
    }

    public final void OooOOo0(boolean z, Function0 function0) {
        int i = com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7.HISPj7KHQ7;
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7.OooO0oO(this, R.string.screen_settings, z, function0);
    }

    /* JADX WARNING: type inference failed for: r1v8, types: [oOOO0O0O.oO0000oO.cWbN6pumKk, java.lang.Object] */
    public final void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        androidx.activity.eyd3OXAZgV.HISPj7KHQ7(this);
        HISPj7KHQ7.OooO0Oo(R.string.screen_settings, this);
        int i = 0;
        View inflate = getLayoutInflater().inflate(R.layout.activity_setting, (ViewGroup) null, false);
        int i2 = R.id.MangeSubscriptionLayout;
        LinearLayout linearLayout = (LinearLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.MangeSubscriptionLayout, inflate);
        if (linearLayout != null) {
            i2 = R.id.RevokeConsentLayout;
            LinearLayout linearLayout2 = (LinearLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.RevokeConsentLayout, inflate);
            if (linearLayout2 != null) {
                i2 = R.id.callSettingLayout;
                LinearLayout linearLayout3 = (LinearLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.callSettingLayout, inflate);
                if (linearLayout3 != null) {
                    i2 = R.id.callSettingsRedDot;
                    ImageView imageView = (ImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.callSettingsRedDot, inflate);
                    if (imageView != null) {
                        i2 = R.id.currentVersion;
                        AppCompatTextView appCompatTextView = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.currentVersion, inflate);
                        if (appCompatTextView != null) {
                            i2 = R.id.divider;
                            View OooOO0o = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.divider, inflate);
                            if (OooOO0o != null) {
                                i2 = R.id.familyAppLayout;
                                LinearLayout linearLayout4 = (LinearLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.familyAppLayout, inflate);
                                if (linearLayout4 != null) {
                                    i2 = R.id.feedbackLayout;
                                    LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.feedbackLayout, inflate);
                                    if (linearLayoutCompat != null) {
                                        i2 = R.id.fileManagerLayout;
                                        LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.fileManagerLayout, inflate);
                                        if (linearLayoutCompat2 != null) {
                                            i2 = R.id.flNative;
                                            FrameLayout frameLayout = (FrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.flNative, inflate);
                                            if (frameLayout != null) {
                                                i2 = R.id.gameLayout;
                                                LinearLayoutCompat linearLayoutCompat3 = (LinearLayoutCompat) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.gameLayout, inflate);
                                                if (linearLayoutCompat3 != null) {
                                                    i2 = R.id.installUninstallLayout;
                                                    LinearLayout linearLayout5 = (LinearLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.installUninstallLayout, inflate);
                                                    if (linearLayout5 != null) {
                                                        i2 = R.id.installUninstallSettingsRedDot;
                                                        ImageView imageView2 = (ImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.installUninstallSettingsRedDot, inflate);
                                                        if (imageView2 != null) {
                                                            i2 = R.id.ivPremiumArrow;
                                                            AppCompatImageView appCompatImageView = (AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.ivPremiumArrow, inflate);
                                                            if (appCompatImageView != null) {
                                                                i2 = R.id.ivPremiumIcon;
                                                                AppCompatImageView appCompatImageView2 = (AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.ivPremiumIcon, inflate);
                                                                if (appCompatImageView2 != null) {
                                                                    i2 = R.id.ivSlideEffect;
                                                                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.ivSlideEffect, inflate);
                                                                    if (appCompatImageView3 != null) {
                                                                        i2 = R.id.languageLayout;
                                                                        LinearLayoutCompat linearLayoutCompat4 = (LinearLayoutCompat) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.languageLayout, inflate);
                                                                        if (linearLayoutCompat4 != null) {
                                                                            i2 = R.id.llDefaultReader;
                                                                            LinearLayoutCompat linearLayoutCompat5 = (LinearLayoutCompat) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.llDefaultReader, inflate);
                                                                            if (linearLayoutCompat5 != null) {
                                                                                i2 = R.id.llPremiumBanner;
                                                                                LinearLayoutCompat linearLayoutCompat6 = (LinearLayoutCompat) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.llPremiumBanner, inflate);
                                                                                if (linearLayoutCompat6 != null) {
                                                                                    ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
                                                                                    i2 = R.id.privacyPolicyLayout;
                                                                                    LinearLayoutCompat linearLayoutCompat7 = (LinearLayoutCompat) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.privacyPolicyLayout, inflate);
                                                                                    if (linearLayoutCompat7 != null) {
                                                                                        i2 = R.id.rateUSLayout;
                                                                                        LinearLayoutCompat linearLayoutCompat8 = (LinearLayoutCompat) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.rateUSLayout, inflate);
                                                                                        if (linearLayoutCompat8 != null) {
                                                                                            i2 = R.id.removeadsMain;
                                                                                            RoundCornerConstraintLayout roundCornerConstraintLayout = (RoundCornerConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.removeadsMain, inflate);
                                                                                            if (roundCornerConstraintLayout != null) {
                                                                                                i2 = R.id.scroll_view;
                                                                                                if (((NestedScrollView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.scroll_view, inflate)) != null) {
                                                                                                    i2 = R.id.shareLayout;
                                                                                                    LinearLayout linearLayout6 = (LinearLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.shareLayout, inflate);
                                                                                                    if (linearLayout6 != null) {
                                                                                                        i2 = R.id.textMode;
                                                                                                        AppCompatTextView appCompatTextView2 = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.textMode, inflate);
                                                                                                        if (appCompatTextView2 != null) {
                                                                                                            i2 = R.id.themeLayout;
                                                                                                            LinearLayoutCompat linearLayoutCompat9 = (LinearLayoutCompat) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.themeLayout, inflate);
                                                                                                            if (linearLayoutCompat9 != null) {
                                                                                                                i2 = R.id.toolbar_back_icon;
                                                                                                                AppCompatImageView appCompatImageView4 = (AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.toolbar_back_icon, inflate);
                                                                                                                if (appCompatImageView4 != null) {
                                                                                                                    i2 = R.id.toolbar_settings;
                                                                                                                    if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.toolbar_settings, inflate)) != null) {
                                                                                                                        i2 = R.id.toolbar_title;
                                                                                                                        if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.toolbar_title, inflate)) != null) {
                                                                                                                            i2 = R.id.tvPremiumDisc;
                                                                                                                            AppCompatTextView appCompatTextView3 = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvPremiumDisc, inflate);
                                                                                                                            if (appCompatTextView3 != null) {
                                                                                                                                i2 = R.id.tvPremiumTitile;
                                                                                                                                AppCompatTextView appCompatTextView4 = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvPremiumTitile, inflate);
                                                                                                                                if (appCompatTextView4 != null) {
                                                                                                                                    i2 = R.id.tvSelectedLanguage;
                                                                                                                                    AppCompatTextView appCompatTextView5 = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvSelectedLanguage, inflate);
                                                                                                                                    if (appCompatTextView5 != null) {
                                                                                                                                        C7216OooO0o0 oooO0o0 = new C7216OooO0o0(constraintLayout, linearLayout, linearLayout2, linearLayout3, imageView, appCompatTextView, OooOO0o, linearLayout4, linearLayoutCompat, linearLayoutCompat2, frameLayout, linearLayoutCompat3, linearLayout5, imageView2, appCompatImageView, appCompatImageView2, appCompatImageView3, linearLayoutCompat4, linearLayoutCompat5, linearLayoutCompat6, linearLayoutCompat7, linearLayoutCompat8, roundCornerConstraintLayout, linearLayout6, appCompatTextView2, linearLayoutCompat9, appCompatImageView4, appCompatTextView3, appCompatTextView4, appCompatTextView5);
                                                                                                                                        this._binding = oooO0o0;
                                                                                                                                        setContentView((View) oooO0o0.HISPj7KHQ7());
                                                                                                                                        if (this.paywallLauncher == null) {
                                                                                                                                            this.paywallLauncher = registerForActivityResult(new OyIbF7L6XB(2), new C7067OooOooO(this, 1));
                                                                                                                                        }
                                                                                                                                        if (this.overlayPermissionLauncher == null) {
                                                                                                                                            this.overlayPermissionLauncher = registerForActivityResult(new OyIbF7L6XB(2), new C7067OooOooO(this, 2));
                                                                                                                                        }
                                                                                                                                        getOnBackPressedDispatcher().R7N8DF4OVS(this, new C0600OooOoO0((AppCompatActivity) this, 5));
                                                                                                                                        ? obj = new Object();
                                                                                                                                        obj.cWbN6pumKk(this);
                                                                                                                                        this.permissionManager = obj;
                                                                                                                                        if (this.defaultSetLauncher == null) {
                                                                                                                                            this.defaultSetLauncher = registerForActivityResult(new OyIbF7L6XB(2), new C7067OooOooO(this, 0));
                                                                                                                                        }
                                                                                                                                        C7216OooO0o0 oooO0o02 = this._binding;
                                                                                                                                        C8255OooO0o0.OooOO0(oooO0o02);
                                                                                                                                        C7216OooO0o0 oooO0o03 = this._binding;
                                                                                                                                        C8255OooO0o0.OooOO0(oooO0o03);
                                                                                                                                        LinearLayout linearLayout7 = oooO0o03.eyd3OXAZgV;
                                                                                                                                        C8255OooO0o0.OooOO0o(linearLayout7, "callSettingLayout");
                                                                                                                                        linearLayout7.setVisibility(DeviceExtKt.OyIbF7L6XB(this) ? 0 : 8);
                                                                                                                                        C7216OooO0o0 oooO0o04 = this._binding;
                                                                                                                                        C8255OooO0o0.OooOO0(oooO0o04);
                                                                                                                                        AppCompatImageView appCompatImageView5 = oooO0o04.OooO0oO;
                                                                                                                                        C8255OooO0o0.OooOO0o(appCompatImageView5, "ivSlideEffect");
                                                                                                                                        RoundCornerConstraintLayout roundCornerConstraintLayout2 = oooO0o02.OooOOO0;
                                                                                                                                        if (roundCornerConstraintLayout2 != null) {
                                                                                                                                            appCompatImageView5.post(new C7069Oooo00O(appCompatImageView5, roundCornerConstraintLayout2, 2000));
                                                                                                                                        }
                                                                                                                                        String selectedAppLanguageTranslatedName = PreferenceHolder.INSTANCE.getSelectedAppLanguageTranslatedName(this);
                                                                                                                                        if (!C3595DxDJysLV5r.OooOOO0(selectedAppLanguageTranslatedName)) {
                                                                                                                                            selectedAppLanguageTranslatedName = null;
                                                                                                                                        }
                                                                                                                                        if (selectedAppLanguageTranslatedName == null) {
                                                                                                                                            selectedAppLanguageTranslatedName = C3607eyd3OXAZgV.OooOo0o(R.string.default_app_language_name, this);
                                                                                                                                        }
                                                                                                                                        oooO0o02.OooOo00.setText(selectedAppLanguageTranslatedName);
                                                                                                                                        C7216OooO0o0 oooO0o05 = this._binding;
                                                                                                                                        C8255OooO0o0.OooOO0(oooO0o05);
                                                                                                                                        AppCompatImageView appCompatImageView6 = oooO0o05.OooOOo0;
                                                                                                                                        C8255OooO0o0.OooOO0o(appCompatImageView6, "toolbarBackIcon");
                                                                                                                                        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatImageView6, new C7065OooOoo(this, 0));
                                                                                                                                        oooO0o05.BsUTWEAMAI.setText(getString(R.string.current_version, new Object[]{"2.0.10"}));
                                                                                                                                        LinearLayout linearLayout8 = oooO0o05.HISPj7KHQ7;
                                                                                                                                        C8255OooO0o0.OooOO0o(linearLayout8, "MangeSubscriptionLayout");
                                                                                                                                        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(linearLayout8, new C7065OooOoo(this, 16));
                                                                                                                                        RoundCornerConstraintLayout roundCornerConstraintLayout3 = oooO0o05.OooOOO0;
                                                                                                                                        C8255OooO0o0.OooOO0o(roundCornerConstraintLayout3, "removeadsMain");
                                                                                                                                        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(roundCornerConstraintLayout3, new C7065OooOoo(this, 17));
                                                                                                                                        LinearLayoutCompat linearLayoutCompat10 = oooO0o05.OooO0oo;
                                                                                                                                        C8255OooO0o0.OooOO0o(linearLayoutCompat10, "languageLayout");
                                                                                                                                        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(linearLayoutCompat10, new C7065OooOoo(this, 18));
                                                                                                                                        LinearLayoutCompat linearLayoutCompat11 = oooO0o05.OyIbF7L6XB;
                                                                                                                                        C8255OooO0o0.OooOO0o(linearLayoutCompat11, "fileManagerLayout");
                                                                                                                                        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(linearLayoutCompat11, new C7065OooOoo(this, 1));
                                                                                                                                        LinearLayoutCompat linearLayoutCompat12 = oooO0o05.OooOOOo;
                                                                                                                                        C8255OooO0o0.OooOO0o(linearLayoutCompat12, "themeLayout");
                                                                                                                                        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(linearLayoutCompat12, new C7065OooOoo(this, 2));
                                                                                                                                        LinearLayoutCompat linearLayoutCompat13 = oooO0o05.OooO0O0;
                                                                                                                                        C8255OooO0o0.OooOO0o(linearLayoutCompat13, "gameLayout");
                                                                                                                                        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(linearLayoutCompat13, new C7065OooOoo(this, 3));
                                                                                                                                        LinearLayout linearLayout9 = oooO0o05.eyd3OXAZgV;
                                                                                                                                        C8255OooO0o0.OooOO0o(linearLayout9, "callSettingLayout");
                                                                                                                                        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(linearLayout9, new C7065OooOoo(this, 4));
                                                                                                                                        LinearLayout linearLayout10 = oooO0o05.cWbN6pumKk;
                                                                                                                                        C8255OooO0o0.OooOO0o(linearLayout10, "familyAppLayout");
                                                                                                                                        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(linearLayout10, new C7065OooOoo(this, 5));
                                                                                                                                        LinearLayout linearLayout11 = oooO0o05.OooOOO;
                                                                                                                                        C8255OooO0o0.OooOO0o(linearLayout11, "shareLayout");
                                                                                                                                        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(linearLayout11, new C7065OooOoo(this, 6));
                                                                                                                                        LinearLayoutCompat linearLayoutCompat14 = oooO0o05.OooOO0o;
                                                                                                                                        C8255OooO0o0.OooOO0o(linearLayoutCompat14, "rateUSLayout");
                                                                                                                                        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(linearLayoutCompat14, new C7065OooOoo(this, 7));
                                                                                                                                        LinearLayoutCompat linearLayoutCompat15 = oooO0o05.SJowARcXwM;
                                                                                                                                        C8255OooO0o0.OooOO0o(linearLayoutCompat15, "feedbackLayout");
                                                                                                                                        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(linearLayoutCompat15, new C7065OooOoo(this, 8));
                                                                                                                                        LinearLayoutCompat linearLayoutCompat16 = oooO0o05.OooOO0O;
                                                                                                                                        C8255OooO0o0.OooOO0o(linearLayoutCompat16, "privacyPolicyLayout");
                                                                                                                                        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(linearLayoutCompat16, new C7065OooOoo(this, 12));
                                                                                                                                        LinearLayoutCompat linearLayoutCompat17 = oooO0o05.OooO;
                                                                                                                                        C8255OooO0o0.OooOO0o(linearLayoutCompat17, "llDefaultReader");
                                                                                                                                        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(linearLayoutCompat17, new C7065OooOoo(this, 13));
                                                                                                                                        LinearLayout linearLayout12 = oooO0o05.OooO0OO;
                                                                                                                                        C8255OooO0o0.OooOO0o(linearLayout12, "installUninstallLayout");
                                                                                                                                        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(linearLayout12, new C7065OooOoo(this, 14));
                                                                                                                                        Object systemService = getSystemService("phone");
                                                                                                                                        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                                                                                                                                        TelephonyManager telephonyManager = (TelephonyManager) systemService;
                                                                                                                                        String simCountryIso = telephonyManager.getSimCountryIso();
                                                                                                                                        if (simCountryIso == null || simCountryIso.length() == 0) {
                                                                                                                                            String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                                                                                                                            if (networkCountryIso == null || networkCountryIso.length() == 0) {
                                                                                                                                                str = "";
                                                                                                                                            } else {
                                                                                                                                                Locale locale = Locale.US;
                                                                                                                                                C8255OooO0o0.OooOO0o(locale, "US");
                                                                                                                                                str = networkCountryIso.toUpperCase(locale);
                                                                                                                                                C8255OooO0o0.OooOO0o(str, "this as java.lang.String).toUpperCase(locale)");
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            Locale locale2 = Locale.US;
                                                                                                                                            C8255OooO0o0.OooOO0o(locale2, "US");
                                                                                                                                            str = simCountryIso.toUpperCase(locale2);
                                                                                                                                            C8255OooO0o0.OooOO0o(str, "this as java.lang.String).toUpperCase(locale)");
                                                                                                                                        }
                                                                                                                                        String lowerCase = str.toLowerCase(Locale.ROOT);
                                                                                                                                        C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
                                                                                                                                        boolean DxDJysLV5r = com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.HISPj7KHQ7.DxDJysLV5r(this, lowerCase);
                                                                                                                                        C7216OooO0o0 oooO0o06 = this._binding;
                                                                                                                                        C8255OooO0o0.OooOO0(oooO0o06);
                                                                                                                                        LinearLayout linearLayout13 = oooO0o06.Wja3o2vx62;
                                                                                                                                        C8255OooO0o0.OooOO0o(linearLayout13, "RevokeConsentLayout");
                                                                                                                                        if (!DxDJysLV5r) {
                                                                                                                                            i = 8;
                                                                                                                                        }
                                                                                                                                        linearLayout13.setVisibility(i);
                                                                                                                                        C7216OooO0o0 oooO0o07 = this._binding;
                                                                                                                                        C8255OooO0o0.OooOO0(oooO0o07);
                                                                                                                                        LinearLayout linearLayout14 = oooO0o07.Wja3o2vx62;
                                                                                                                                        C8255OooO0o0.OooOO0o(linearLayout14, "RevokeConsentLayout");
                                                                                                                                        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(linearLayout14, new C7065OooOoo(this, 15));
                                                                                                                                        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(LifecycleOwnerKt.getLifecycleScope(this), (C9869SJowARcXwM) null, (CoroutineStart) null, new SettingActivity$setupLifecycleObserver$1(this, (C9872eyd3OXAZgV<? super SettingActivity$setupLifecycleObserver$1>) null), 3);
                                                                                                                                        AdsControlModel HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7();
                                                                                                                                        String OooOo0o = C3607eyd3OXAZgV.OooOo0o(R.string.screen_settings, this);
                                                                                                                                        String settingAdType = HISPj7KHQ7.getType().getSettingAdType();
                                                                                                                                        boolean nativeBannerEnabled = HISPj7KHQ7.getControl().getSettingsScreen().getNativeBannerEnabled();
                                                                                                                                        ViewGroup Wja3o2vx62 = AdsLocalExtKt.Wja3o2vx62(this, HISPj7KHQ7.getType().getSettingAdType(), (String) null, 6);
                                                                                                                                        C7216OooO0o0 oooO0o08 = this._binding;
                                                                                                                                        C8255OooO0o0.OooOO0(oooO0o08);
                                                                                                                                        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooO(this, OooOo0o, settingAdType, nativeBannerEnabled, Wja3o2vx62, oooO0o08.OooO00o, HISPj7KHQ7.getControl().getSettingsScreen().getUseCollapsibleBanner(), new C7053OooOOOO(18), new C7053OooOOOO(19), 784);
                                                                                                                                        OooOOo();
                                                                                                                                        return;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i2)));
    }

    public final void onDestroy() {
        super.onDestroy();
        oOOO0O0O.Oooo0.DxDJysLV5r dxDJysLV5r = this.paywallLauncher;
        if (dxDJysLV5r != null) {
            dxDJysLV5r.eyd3OXAZgV();
        }
        this.paywallLauncher = null;
        oOOO0O0O.Oooo0.DxDJysLV5r dxDJysLV5r2 = this.overlayPermissionLauncher;
        if (dxDJysLV5r2 != null) {
            dxDJysLV5r2.eyd3OXAZgV();
        }
        this.overlayPermissionLauncher = null;
        Wja3o2vx62 wja3o2vx62 = this.callSettingPermissionDialog;
        if (wja3o2vx62 != null) {
            wja3o2vx62.dismiss();
        }
        this.callSettingPermissionDialog = null;
        OooO00o oooO00o = this.installUninstallMonitoringPermissionDialog;
        if (oooO00o != null) {
            oooO00o.dismiss();
        }
        this.installUninstallMonitoringPermissionDialog = null;
        this._binding = null;
    }

    public final void onResume() {
        super.onResume();
        OooOOOO();
        OooOOo();
    }
}
