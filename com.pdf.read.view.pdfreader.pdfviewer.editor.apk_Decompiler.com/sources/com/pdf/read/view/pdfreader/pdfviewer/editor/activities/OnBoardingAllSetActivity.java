package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.grow.common.utilities.subscription_module.model.PaywallAllDataModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.AdsLocalExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.RCCommonDetailsModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import kotlin.Unit;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o000Oooo.C1545OoooO00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o00OoOO0.Oooo000;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0o0O.C6214OyIbF7L6XB;
import oOOO0O0O.o0oo0OoO.C6600OooOo00;
import oOOO0O0O.o0oooOoO.C7044OooO0o;
import oOOO0O0O.o0oooOoO.C7053OooOOOO;
import oOOO0O0O.o0oooOoO.C7056OooOOo0;
import oOOO0O0O.oO0000O.Wja3o2vx62;
import oOOO0O0O.oO0000oO.cWbN6pumKk;
import oOOO0O0O.oO000Ooo.OooO00o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OnBoardingAllSetActivity extends ParentBaseActivity {
    public static final /* synthetic */ int o0000OOO = 0;
    @NotNull
    private final Runnable btnLaterRunnable = new C6600OooOo00((Object) this, 10);
    @NotNull
    private final Handler handler = new Handler(Looper.getMainLooper());
    @Nullable
    private OooO00o mBinding;
    @Nullable
    private PaywallAllDataModel paywallAllDataModel;
    @Nullable
    private cWbN6pumKk permissionManager;

    public static Unit OooO0o(OnBoardingAllSetActivity onBoardingAllSetActivity, String str, String str2, Integer num, boolean z) {
        AppCompatTextView appCompatTextView;
        String str3;
        String string;
        OooO00o oooO00o = onBoardingAllSetActivity.mBinding;
        if (!(oooO00o == null || (appCompatTextView = oooO00o.R7N8DF4OVS) == null)) {
            Boolean valueOf = Boolean.valueOf(z);
            String str4 = "";
            if (str != null) {
                if (C8255OooO0o0.OooO0o(valueOf, Boolean.TRUE)) {
                    str3 = C0810OooO0o.OooO0oo(str, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, onBoardingAllSetActivity.getString(R.string.once));
                } else if (str2 != null) {
                    str3 = C0810OooO0o.OooO0oo(str, RemoteSettings.FORWARD_SLASH_STRING, str2);
                }
                String str5 = null;
                if (num != null) {
                    if (num.intValue() <= 0) {
                        num = null;
                    }
                    if (num != null) {
                        int intValue = num.intValue();
                        str5 = intValue + "-" + Wja3o2vx62.BsUTWEAMAI(onBoardingAllSetActivity, Integer.valueOf(intValue));
                    }
                }
                int i = str5 == null ? R.string.enjoy_unlimited_access_to_premium_features_for_only_x_cancel_anytime : R.string.enjoy_unlimited_access_to_premium_features_for_only_x_after_free_x_trial_cancel_anytime;
                if (str5 == null) {
                    string = onBoardingAllSetActivity.getString(i, new Object[]{str3});
                    C8255OooO0o0.OooOO0o(string, "getString(...)");
                } else {
                    string = onBoardingAllSetActivity.getString(i, new Object[]{str3, str5});
                    C8255OooO0o0.OooOO0o(string, "getString(...)");
                }
                str4 = string;
            }
            appCompatTextView.setText(str4);
        }
        return Unit.INSTANCE;
    }

    public static Unit OooO0o0(OnBoardingAllSetActivity onBoardingAllSetActivity, OooOo00 oooOo00) {
        AppCompatTextView appCompatTextView;
        C8255OooO0o0.OooOOO0(oooOo00, "$this$addCallback");
        OooO00o oooO00o = onBoardingAllSetActivity.mBinding;
        if (!(oooO00o == null || (appCompatTextView = oooO00o.Wja3o2vx62) == null || appCompatTextView.getVisibility() != 0)) {
            HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_key_ob_paywall_c_, onBoardingAllSetActivity).concat(C3607eyd3OXAZgV.OooOo0o(R.string.event_key_back, onBoardingAllSetActivity)));
            onBoardingAllSetActivity.OooO();
        }
        return Unit.INSTANCE;
    }

    public static void OooO0oO(OnBoardingAllSetActivity onBoardingAllSetActivity) {
        AppCompatTextView appCompatTextView;
        OooO00o oooO00o = onBoardingAllSetActivity.mBinding;
        if (oooO00o != null && (appCompatTextView = oooO00o.Wja3o2vx62) != null) {
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(appCompatTextView);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:51:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00d5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static kotlin.Unit OooO0oo(com.pdf.read.view.pdfreader.pdfviewer.editor.activities.OnBoardingAllSetActivity r8) {
        /*
            oOOO0O0O.oO0000O.HISPj7KHQ7 r0 = new oOOO0O0O.oO0000O.HISPj7KHQ7
            r0.<init>()
            com.grow.common.utilities.subscription_module.SubscriptionBuilder r0 = r0.DxDJysLV5r()
            java.util.ArrayList r0 = r0.getAllPurchaseDataList()
            if (r0 == 0) goto L_0x0112
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L_0x0017
            goto L_0x0112
        L_0x0017:
            r1 = 0
            if (r8 == 0) goto L_0x001f
            android.app.Application r2 = r8.getApplication()
            goto L_0x0020
        L_0x001f:
            r2 = r1
        L_0x0020:
            boolean r3 = r2 instanceof com.pdf.read.view.pdfreader.pdfviewer.editor.base.BaseApplication
            if (r3 == 0) goto L_0x0027
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.BaseApplication r2 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.BaseApplication) r2
            goto L_0x0028
        L_0x0027:
            r2 = r1
        L_0x0028:
            if (r2 == 0) goto L_0x002f
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel r2 = r2.getPayWallData()
            goto L_0x0030
        L_0x002f:
            r2 = r1
        L_0x0030:
            if (r2 != 0) goto L_0x0039
            OooOO0o(r8)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            goto L_0x0117
        L_0x0039:
            java.util.Iterator r0 = r0.iterator()
        L_0x003d:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0098
            java.lang.Object r3 = r0.next()
            com.grow.common.utilities.subscription_module.data.PaywallModel r3 = (com.grow.common.utilities.subscription_module.data.PaywallModel) r3
            if (r3 == 0) goto L_0x003d
            com.grow.common.utilities.subscription_module.data.ProductDetailsModel r4 = r3.getProductDetailsModel()
            if (r4 != 0) goto L_0x0052
            goto L_0x003d
        L_0x0052:
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$OnboardingPaywall r5 = r2.getOnboardingPaywall()
            java.lang.String r5 = r5.getBasePlan()
            java.lang.String r6 = r4.getSubscriptionPlanId()
            boolean r5 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r5, r6)
            if (r5 == 0) goto L_0x006c
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel r4 = new com.grow.common.utilities.subscription_module.model.PaywallAllDataModel
            r4.<init>(r2, r3)
            r8.paywallAllDataModel = r4
            goto L_0x003d
        L_0x006c:
            java.lang.String r5 = r4.getSubscriptionPlanId()
            if (r5 != 0) goto L_0x003d
            java.lang.String r5 = r4.getPurchaseType()
            java.lang.String r6 = "inapp"
            boolean r5 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r5, r6)
            if (r5 == 0) goto L_0x003d
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$OnboardingPaywall r5 = r2.getOnboardingPaywall()
            java.lang.String r5 = r5.getBasePlan()
            java.lang.String r4 = r4.getPurchaseProductId()
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r5, r4)
            if (r4 == 0) goto L_0x003d
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel r4 = new com.grow.common.utilities.subscription_module.model.PaywallAllDataModel
            r4.<init>(r2, r3)
            r8.paywallAllDataModel = r4
            goto L_0x003d
        L_0x0098:
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel r0 = r8.paywallAllDataModel
            if (r0 == 0) goto L_0x010f
            boolean r7 = oOOO0O0O.oO0000O.Wja3o2vx62.cWbN6pumKk(r0)
            if (r7 == 0) goto L_0x00ba
            com.grow.common.utilities.subscription_module.data.PaywallModel r2 = r0.getPaywallDataModel()
            com.grow.common.utilities.subscription_module.data.OneTimePurchaseOfferDetailsModel r2 = r2.getOneTimePurchaseOfferDetails()
            if (r2 == 0) goto L_0x00b8
            java.lang.String r2 = r2.getFormattedPrice()
            if (r2 == 0) goto L_0x00b8
            java.lang.String r2 = oOOO0O0O.oO0000O.Wja3o2vx62.DxDJysLV5r(r2)
        L_0x00b6:
            r4 = r2
            goto L_0x00cf
        L_0x00b8:
            r4 = r1
            goto L_0x00cf
        L_0x00ba:
            com.grow.common.utilities.subscription_module.data.PaywallModel r2 = r0.getPaywallDataModel()
            com.grow.common.utilities.subscription_module.data.SubscriptionOfferDetailsModel r2 = r2.getSubscriptionOfferDetailsModel()
            if (r2 == 0) goto L_0x00b8
            java.lang.String r2 = r2.getFormattedPrice()
            if (r2 == 0) goto L_0x00b8
            java.lang.String r2 = oOOO0O0O.oO0000O.Wja3o2vx62.DxDJysLV5r(r2)
            goto L_0x00b6
        L_0x00cf:
            if (r7 == 0) goto L_0x00d5
            java.lang.String r1 = ""
        L_0x00d3:
            r5 = r1
            goto L_0x00e8
        L_0x00d5:
            com.grow.common.utilities.subscription_module.data.PaywallModel r2 = r0.getPaywallDataModel()
            com.grow.common.utilities.subscription_module.data.BillingDataModel r2 = r2.getBillingDataModel()
            if (r2 == 0) goto L_0x00e3
            java.lang.String r1 = r2.getBillingPeriodPeriodType()
        L_0x00e3:
            java.lang.String r1 = oOOO0O0O.oO0000O.Wja3o2vx62.R7N8DF4OVS(r8, r1)
            goto L_0x00d3
        L_0x00e8:
            r1 = 0
            if (r7 == 0) goto L_0x00ec
            goto L_0x0101
        L_0x00ec:
            com.grow.common.utilities.subscription_module.data.PaywallModel r0 = r0.getPaywallDataModel()
            com.grow.common.utilities.subscription_module.data.IntroductoryDetails r0 = r0.getIntroductoryDetails()
            if (r0 == 0) goto L_0x0101
            java.lang.Float r0 = r0.getFreeTrialInDays()
            if (r0 == 0) goto L_0x0101
            float r0 = r0.floatValue()
            int r1 = (int) r0
        L_0x0101:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r1)
            oOOO0O0O.o0o0O.OyIbF7L6XB r0 = new oOOO0O0O.o0o0O.OyIbF7L6XB
            r2 = r0
            r3 = r8
            r2.<init>((com.pdf.read.view.pdfreader.pdfviewer.editor.activities.OnBoardingAllSetActivity) r3, (java.lang.String) r4, (java.lang.String) r5, (java.lang.Integer) r6, (boolean) r7)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.DxDJysLV5r(r0)
        L_0x010f:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            goto L_0x0117
        L_0x0112:
            OooOO0o(r8)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
        L_0x0117:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.activities.OnBoardingAllSetActivity.OooO0oo(com.pdf.read.view.pdfreader.pdfviewer.editor.activities.OnBoardingAllSetActivity):kotlin.Unit");
    }

    public static void OooOO0o(OnBoardingAllSetActivity onBoardingAllSetActivity) {
        onBoardingAllSetActivity.getClass();
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.DxDJysLV5r(new C6214OyIbF7L6XB(onBoardingAllSetActivity, (String) null, (String) null, (Integer) null, false));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0092, code lost:
        if (oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1 != null ? r1.getAction() : null, "android.intent.action.VIEW") != false) goto L_0x0094;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO() {
        /*
            r7 = this;
            oOOO0O0O.oO0000oO.cWbN6pumKk r0 = r7.permissionManager
            if (r0 == 0) goto L_0x0027
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.permission.PermissionManager$PermissionsType r0 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.permission.PermissionManager$PermissionsType.PERMISSION_FOR_DOCUMENTS
            boolean r0 = oOOO0O0O.oO0000oO.cWbN6pumKk.OooO00o(r7, r0)
            if (r0 != 0) goto L_0x0027
            boolean r0 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt.BsUTWEAMAI()
            if (r0 == 0) goto L_0x0027
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<com.pdf.read.view.pdfreader.pdfviewer.editor.activities.PermissionActivity> r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.activities.PermissionActivity.class
            r0.<init>(r7, r1)
            r1 = 268468224(0x10008000, float:2.5342157E-29)
            r0.addFlags(r1)
            r7.startActivity(r0)
            r7.finish()
            goto L_0x00d0
        L_0x0027:
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity> r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity.class
            r0.<init>(r7, r1)
            android.content.Intent r1 = r7.getIntent()
            if (r1 == 0) goto L_0x00ca
            android.content.Intent r1 = r7.getIntent()
            r2 = 2131952561(0x7f1303b1, float:1.9541568E38)
            java.lang.String r3 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r2, r7)
            java.lang.String r1 = r1.getStringExtra(r3)
            android.content.Intent r3 = r7.getIntent()
            r4 = 2131952560(0x7f1303b0, float:1.9541566E38)
            java.lang.String r5 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r4, r7)
            java.lang.String r3 = r3.getStringExtra(r5)
            r5 = 0
            java.lang.String r6 = "true"
            boolean r1 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00Oo0(r1, r6, r5)
            if (r1 == 0) goto L_0x006b
            if (r3 == 0) goto L_0x006b
            java.lang.String r1 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r2, r7)
            r0.putExtra(r1, r6)
            java.lang.String r1 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r4, r7)
            r0.putExtra(r1, r3)
        L_0x006b:
            android.content.Intent r1 = r7.getIntent()
            r2 = 0
            if (r1 == 0) goto L_0x0077
            java.lang.String r1 = r1.getAction()
            goto L_0x0078
        L_0x0077:
            r1 = r2
        L_0x0078:
            java.lang.String r3 = "android.intent.action.CREATE_SHORTCUT"
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r3)
            if (r1 != 0) goto L_0x0094
            android.content.Intent r1 = r7.getIntent()
            if (r1 == 0) goto L_0x008b
            java.lang.String r1 = r1.getAction()
            goto L_0x008c
        L_0x008b:
            r1 = r2
        L_0x008c:
            java.lang.String r3 = "android.intent.action.VIEW"
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r3)
            if (r1 == 0) goto L_0x00ca
        L_0x0094:
            android.content.Intent r1 = r7.getIntent()
            if (r1 == 0) goto L_0x009f
            java.lang.String r1 = r1.getAction()
            goto L_0x00a0
        L_0x009f:
            r1 = r2
        L_0x00a0:
            r0.setAction(r1)
            android.content.Intent r1 = r7.getIntent()
            if (r1 == 0) goto L_0x00ad
            android.net.Uri r2 = r1.getData()
        L_0x00ad:
            r0.setData(r2)
            android.content.Intent r1 = r7.getIntent()
            java.lang.String r2 = "KEY_SELECTED_FILE_URI"
            java.lang.String r1 = r1.getStringExtra(r2)
            r0.putExtra(r2, r1)
            android.content.Intent r1 = r7.getIntent()
            java.lang.String r2 = "KEY_SELECTED_FILE_NAME"
            java.lang.String r1 = r1.getStringExtra(r2)
            r0.putExtra(r2, r1)
        L_0x00ca:
            r7.startActivity(r0)
            r7.finish()
        L_0x00d0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.activities.OnBoardingAllSetActivity.OooO():void");
    }

    public final void OooOO0() {
        AdsControlModel HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7();
        String OooOo0o = C3607eyd3OXAZgV.OooOo0o(R.string.screen_onboarding_all_set, this);
        String onBoardingPaywall = HISPj7KHQ7.getType().getOnBoardingPaywall();
        boolean paywallNativeEnabled = HISPj7KHQ7.getControl().getOnBoarding().getPaywallNativeEnabled();
        ViewGroup Wja3o2vx62 = AdsLocalExtKt.Wja3o2vx62(this, HISPj7KHQ7.getType().getOnBoarding(), EventKeys.ob_paywall, 4);
        OooO00o oooO00o = this.mBinding;
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooO0oO(this, OooOo0o, onBoardingPaywall, paywallNativeEnabled, Wja3o2vx62, oooO00o != null ? oooO00o.eyd3OXAZgV : null, false, EventKeys.ob_paywall, EventKeys.ob_paywall, new C7053OooOOOO(3), new C7053OooOOOO(4), (C7053OooOOOO) null, (Oooo000) null, 819408);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000e, code lost:
        r10 = (r10 = r10.getPaywallDataModel()).getProductDetailsModel();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOO0O(java.lang.String r10) {
        /*
            r9 = this;
            r0 = 0
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o(r0, r10)
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel r10 = r9.paywallAllDataModel
            if (r10 == 0) goto L_0x0019
            com.grow.common.utilities.subscription_module.data.PaywallModel r10 = r10.getPaywallDataModel()
            if (r10 == 0) goto L_0x0019
            com.grow.common.utilities.subscription_module.data.ProductDetailsModel r10 = r10.getProductDetailsModel()
            if (r10 == 0) goto L_0x0019
            java.lang.String r10 = r10.getSubscriptionPlanId()
            goto L_0x001a
        L_0x0019:
            r10 = r0
        L_0x001a:
            boolean r10 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooOOO0(r10)
            if (r10 == 0) goto L_0x003d
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel r10 = r9.paywallAllDataModel
            if (r10 == 0) goto L_0x0035
            com.grow.common.utilities.subscription_module.data.PaywallModel r10 = r10.getPaywallDataModel()
            if (r10 == 0) goto L_0x0035
            com.grow.common.utilities.subscription_module.data.ProductDetailsModel r10 = r10.getProductDetailsModel()
            if (r10 == 0) goto L_0x0035
            java.lang.String r10 = r10.getSubscriptionPlanId()
            goto L_0x0036
        L_0x0035:
            r10 = r0
        L_0x0036:
            java.lang.String r1 = "_"
            java.lang.String r10 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0o(r1, r10)
            goto L_0x003f
        L_0x003d:
            java.lang.String r10 = ""
        L_0x003f:
            r1 = 2131952381(0x7f1302fd, float:1.9541203E38)
            java.lang.String r1 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r1, r9)
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel r2 = r9.paywallAllDataModel
            if (r2 == 0) goto L_0x005b
            com.grow.common.utilities.subscription_module.data.PaywallModel r2 = r2.getPaywallDataModel()
            if (r2 == 0) goto L_0x005b
            com.grow.common.utilities.subscription_module.data.ProductDetailsModel r2 = r2.getProductDetailsModel()
            if (r2 == 0) goto L_0x005b
            java.lang.String r2 = r2.getPurchaseProductId()
            goto L_0x005c
        L_0x005b:
            r2 = r0
        L_0x005c:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            r3.append(r2)
            r3.append(r10)
            java.lang.String r10 = r3.toString()
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o(r0, r10)
            boolean r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OyIbF7L6XB(r9)
            if (r10 == 0) goto L_0x0098
            com.grow.common.utilities.ads.AdModuleController$Companion r10 = com.grow.common.utilities.ads.AdModuleController.Companion
            com.grow.common.utilities.ads.AdModuleController r10 = r10.with()
            r1 = 1
            r10.setControlOnPreventOpenAdForSystemDialogAndShare(r1)
            oOOO0O0O.oO0000O.HISPj7KHQ7 r10 = new oOOO0O0O.oO0000O.HISPj7KHQ7
            r10.<init>()
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel r1 = r9.paywallAllDataModel
            if (r1 == 0) goto L_0x008e
            com.grow.common.utilities.subscription_module.data.PaywallModel r0 = r1.getPaywallDataModel()
        L_0x008e:
            com.pdf.read.view.pdfreader.pdfviewer.editor.activities.DxDJysLV5r r1 = new com.pdf.read.view.pdfreader.pdfviewer.editor.activities.DxDJysLV5r
            r2 = 2
            r1.<init>(r9, r2)
            r10.BsUTWEAMAI(r9, r0, r1)
            goto L_0x00a8
        L_0x0098:
            oOOO0O0O.oO000O0O.OooOO0 r10 = new oOOO0O0O.oO000O0O.OooOO0
            oOOO0O0O.oO0000oO.cWbN6pumKk r5 = r9.permissionManager
            r6 = 1
            r7 = 0
            r8 = 8
            r3 = r10
            r4 = r9
            r3.<init>(r4, r5, r6, r7, r8)
            r10.show()
        L_0x00a8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.activities.OnBoardingAllSetActivity.OooOO0O(java.lang.String):void");
    }

    public final void onBackPressedCallback(boolean z) {
    }

    /* JADX WARNING: type inference failed for: r15v9, types: [oOOO0O0O.oO0000oO.cWbN6pumKk, java.lang.Object] */
    public final void onCreate(Bundle bundle) {
        AppCompatTextView appCompatTextView;
        ConstraintLayout constraintLayout;
        AppCompatTextView appCompatTextView2;
        int i = 0;
        super.onCreate(bundle);
        androidx.activity.eyd3OXAZgV.HISPj7KHQ7(this);
        HISPj7KHQ7.OooO0Oo(R.string.screen_onboarding_all_set, this);
        View inflate = getLayoutInflater().inflate(R.layout.activity_on_boarding_all_set, (ViewGroup) null, false);
        int i2 = R.id.btnContinue;
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.btnContinue, inflate);
        if (appCompatTextView3 != null) {
            i2 = R.id.btnLater;
            AppCompatTextView appCompatTextView4 = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.btnLater, inflate);
            if (appCompatTextView4 != null) {
                i2 = R.id.fl_native;
                FrameLayout frameLayout = (FrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.fl_native, inflate);
                if (frameLayout != null) {
                    i2 = R.id.imageViewTop;
                    if (((AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imageViewTop, inflate)) != null) {
                        i2 = R.id.llMainContent;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.llMainContent, inflate);
                        if (constraintLayout2 != null) {
                            ConstraintLayout constraintLayout3 = (ConstraintLayout) inflate;
                            i2 = R.id.txtDescription;
                            AppCompatTextView appCompatTextView5 = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.txtDescription, inflate);
                            if (appCompatTextView5 != null) {
                                i2 = R.id.txtHeader;
                                if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.txtHeader, inflate)) != null) {
                                    OooO00o oooO00o = new OooO00o(constraintLayout3, appCompatTextView3, appCompatTextView4, frameLayout, constraintLayout2, constraintLayout3, appCompatTextView5);
                                    this.mBinding = oooO00o;
                                    setContentView((View) oooO00o.HISPj7KHQ7());
                                    ? obj = new Object();
                                    this.permissionManager = obj;
                                    obj.cWbN6pumKk(this);
                                    if (PreferenceHolder.INSTANCE.isSubscribed(this)) {
                                        OooO00o oooO00o2 = this.mBinding;
                                        if (!(oooO00o2 == null || (appCompatTextView2 = oooO00o2.R7N8DF4OVS) == null)) {
                                            appCompatTextView2.setText("");
                                        }
                                    } else {
                                        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.HISPj7KHQ7(new Oooo000(this, 10));
                                    }
                                    OooO00o oooO00o3 = this.mBinding;
                                    if (!(oooO00o3 == null || (constraintLayout = oooO00o3.BsUTWEAMAI) == null)) {
                                        C7044OooO0o oooO0o = new C7044OooO0o(1);
                                        int i3 = C1550OoooOo0.HISPj7KHQ7;
                                        C1545OoooO00.OooO0Oo(constraintLayout, oooO0o);
                                    }
                                    OooO00o oooO00o4 = this.mBinding;
                                    if (oooO00o4 != null) {
                                        C9591OooOO0o.SJowARcXwM(getOnBackPressedDispatcher(), (LifecycleOwner) null, new C7056OooOOo0(this, 0), 3);
                                        AppCompatTextView appCompatTextView6 = oooO00o4.HISPj7KHQ7;
                                        C8255OooO0o0.OooOO0o(appCompatTextView6, "btnContinue");
                                        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView6, new C7056OooOOo0(this, 1));
                                        ConstraintLayout constraintLayout4 = oooO00o4.DxDJysLV5r;
                                        C8255OooO0o0.OooOO0o(constraintLayout4, "llMainContent");
                                        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout4, new C7056OooOOo0(this, 2));
                                        OooO00o oooO00o5 = this.mBinding;
                                        if (!(oooO00o5 == null || (appCompatTextView = oooO00o5.Wja3o2vx62) == null)) {
                                            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(appCompatTextView);
                                        }
                                        RCCommonDetailsModel eyd3OXAZgV = eyd3OXAZgV.eyd3OXAZgV();
                                        if (eyd3OXAZgV != null) {
                                            i = eyd3OXAZgV.getObPaywallSkipBtnTimer();
                                        }
                                        this.handler.removeCallbacks(this.btnLaterRunnable);
                                        if (i > 0) {
                                            this.handler.postDelayed(this.btnLaterRunnable, ((long) i) * 1000);
                                        } else {
                                            this.btnLaterRunnable.run();
                                        }
                                        AppCompatTextView appCompatTextView7 = oooO00o4.Wja3o2vx62;
                                        C8255OooO0o0.OooOO0o(appCompatTextView7, "btnLater");
                                        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView7, new C7056OooOOo0(this, 3));
                                    }
                                    OooOO0();
                                    return;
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
        this.handler.removeCallbacks(this.btnLaterRunnable);
        this.mBinding = null;
    }

    public final void onNetworkAvailable() {
        FrameLayout frameLayout;
        super.onNetworkAvailable();
        OooO00o oooO00o = this.mBinding;
        if (oooO00o != null && (frameLayout = oooO00o.eyd3OXAZgV) != null && frameLayout.getVisibility() != 0) {
            OooOO0();
        }
    }

    public final void onResume() {
        OooO00o oooO00o;
        FrameLayout frameLayout;
        OooO00o oooO00o2;
        FrameLayout frameLayout2;
        super.onResume();
        if (PreferenceHolder.INSTANCE.isSubscribed(this) && (oooO00o = this.mBinding) != null && (frameLayout = oooO00o.eyd3OXAZgV) != null && frameLayout.getVisibility() == 0 && (oooO00o2 = this.mBinding) != null && (frameLayout2 = oooO00o2.eyd3OXAZgV) != null) {
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(frameLayout2);
        }
    }
}
