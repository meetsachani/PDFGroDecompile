package com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.activity;

import android.animation.AnimatorSet;
import android.app.Application;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.OooO0OO;
import androidx.recyclerview.widget.RecyclerView;
import com.grow.common.utilities.subscription_module.SubscriptionBuilder;
import com.grow.common.utilities.subscription_module.data.PaywallModel;
import com.grow.common.utilities.subscription_module.data.ProductDetailsModel;
import com.grow.common.utilities.subscription_module.model.PaywallAllDataModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.BaseApplication;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.model.PaywallFeatureModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.RcDocumentFunctionManager;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.round_corner.RoundCornerConstraintLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o00OoOo.C2516DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0oOoO0.C6372HISPj7KHQ7;
import oOOO0O0O.o0oOoOo0.C6391HISPj7KHQ7;
import oOOO0O0O.o0oo00o.cWbN6pumKk;
import oOOO0O0O.o0oooOoO.C7075R7N8DF4OVS;
import oOOO0O0O.o0oooo.C7085OooO0O0;
import oOOO0O0O.o0oooooo.C7150HISPj7KHQ7;
import oOOO0O0O.oO0000O.HISPj7KHQ7;
import oOOO0O0O.oO0000o.C7190Wja3o2vx62;
import oOOO0O0O.oO0000o0.Wja3o2vx62;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PaywallActivity extends ParentBaseActivity {
    public static final /* synthetic */ int o0000OOO = 0;
    @Nullable
    private AnimatorSet animatorSet;
    @Nullable
    private C7150HISPj7KHQ7 binding;
    @Nullable
    private C7190Wja3o2vx62 dialogPremiumPurchaseConfirm;
    @Nullable
    private Wja3o2vx62 featureAdapter;
    /* access modifiers changed from: private */
    @Nullable
    public PaywallAllDataModel mainDataList = new PaywallAllDataModel((PaywallAllDataModel.PaywallDetailsModel) null, (PaywallModel) null, 3, (C8263OyIbF7L6XB) null);
    @Nullable
    private HISPj7KHQ7 paywallManager = new HISPj7KHQ7();
    @NotNull
    private String serviceNotAvailableText = "";

    public static Unit OooO(PaywallActivity paywallActivity, PaywallAllDataModel paywallAllDataModel, View view) {
        String str;
        C8255OooO0o0.OooOOO0(view, "it");
        if (!com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OyIbF7L6XB(paywallActivity)) {
            String string = paywallActivity.getString(R.string.paywall_no_internet);
            C8255OooO0o0.OooOO0o(string, "getString(...)");
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.OooO0Oo(paywallActivity, string);
            paywallActivity.OooOO0o(false);
            return Unit.INSTANCE;
        }
        ProductDetailsModel productDetailsModel = paywallAllDataModel.getPaywallDataModel().getProductDetailsModel();
        if (C3595DxDJysLV5r.OooOOO0(productDetailsModel != null ? productDetailsModel.getSubscriptionPlanId() : null)) {
            StringBuilder sb = new StringBuilder("_");
            ProductDetailsModel productDetailsModel2 = paywallAllDataModel.getPaywallDataModel().getProductDetailsModel();
            sb.append(productDetailsModel2 != null ? productDetailsModel2.getSubscriptionPlanId() : null);
            str = sb.toString();
        } else {
            str = "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C3607eyd3OXAZgV.OooOo0o(R.string.event_paywall_b_, paywallActivity));
        ProductDetailsModel productDetailsModel3 = paywallAllDataModel.getPaywallDataModel().getProductDetailsModel();
        sb2.append(productDetailsModel3 != null ? productDetailsModel3.getPurchaseProductId() : null);
        sb2.append(str);
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o((Bundle) null, sb2.toString());
        PaywallModel paywallDataModel = paywallAllDataModel.getPaywallDataModel();
        HISPj7KHQ7 hISPj7KHQ7 = paywallActivity.paywallManager;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.BsUTWEAMAI(paywallActivity, paywallDataModel, new HISPj7KHQ7(paywallActivity));
        }
        return Unit.INSTANCE;
    }

    public static void OooO0o(PaywallActivity paywallActivity) {
        AppCompatImageView appCompatImageView;
        C7150HISPj7KHQ7 hISPj7KHQ7 = paywallActivity.binding;
        if (hISPj7KHQ7 != null && (appCompatImageView = hISPj7KHQ7.R7N8DF4OVS) != null) {
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(appCompatImageView);
        }
    }

    public static Unit OooO0o0(PaywallActivity paywallActivity, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        if (paywallActivity.serviceNotAvailableText.length() != 0) {
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.OooO0Oo(paywallActivity, paywallActivity.serviceNotAvailableText);
        }
        paywallActivity.OooOO0o(false);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000d, code lost:
        r1 = (r1 = r1.DxDJysLV5r()).getAllPurchaseDataList();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.oO0oOoO0.o0ooOOo OooO0oO(com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.activity.PaywallActivity r5, com.grow.common.utilities.subscription_module.model.PaywallAllDataModel.PaywallDetailsModel r6, com.grow.common.utilities.subscription_module.model.PaywallAllDataModel.PaywallDetailsModel.MainPaywall.PaywallPlanDetails r7, oOOO0O0O.oO0000Oo.Wja3o2vx62 r8) {
        /*
            r0 = 0
            r5.mainDataList = r0
            oOOO0O0O.oO0000O.HISPj7KHQ7 r1 = r5.paywallManager
            if (r1 == 0) goto L_0x0018
            com.grow.common.utilities.subscription_module.SubscriptionBuilder r1 = r1.DxDJysLV5r()
            if (r1 == 0) goto L_0x0018
            java.util.ArrayList r1 = r1.getAllPurchaseDataList()
            if (r1 == 0) goto L_0x0018
            java.util.ArrayList r1 = oOOO0O0O.oO0oO0.OooOO0.o0000ooO(r1)
            goto L_0x0019
        L_0x0018:
            r1 = r0
        L_0x0019:
            if (r1 == 0) goto L_0x00ac
            java.util.Iterator r1 = r1.iterator()
        L_0x001f:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x00ac
            java.lang.Object r2 = r1.next()
            com.grow.common.utilities.subscription_module.data.PaywallModel r2 = (com.grow.common.utilities.subscription_module.data.PaywallModel) r2
            if (r6 == 0) goto L_0x005b
            if (r2 == 0) goto L_0x005b
            if (r7 == 0) goto L_0x003c
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$MainPaywall$PaywallPlanDetails$PaywallOfferItem r3 = r7.getPaywallOffer()
            if (r3 == 0) goto L_0x003c
            java.lang.String r3 = r3.getBasePlan()
            goto L_0x003d
        L_0x003c:
            r3 = r0
        L_0x003d:
            com.grow.common.utilities.subscription_module.data.ProductDetailsModel r4 = r2.getProductDetailsModel()
            if (r4 == 0) goto L_0x0048
            java.lang.String r4 = r4.getSubscriptionPlanId()
            goto L_0x0049
        L_0x0048:
            r4 = r0
        L_0x0049:
            java.lang.String r4 = java.lang.String.valueOf(r4)
            boolean r3 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r4)
            if (r3 == 0) goto L_0x005b
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel r3 = new com.grow.common.utilities.subscription_module.model.PaywallAllDataModel
            r3.<init>(r6, r2)
            r5.mainDataList = r3
            goto L_0x001f
        L_0x005b:
            if (r6 == 0) goto L_0x001f
            if (r2 == 0) goto L_0x006a
            com.grow.common.utilities.subscription_module.data.ProductDetailsModel r3 = r2.getProductDetailsModel()
            if (r3 == 0) goto L_0x006a
            java.lang.String r3 = r3.getSubscriptionPlanId()
            goto L_0x006b
        L_0x006a:
            r3 = r0
        L_0x006b:
            if (r3 != 0) goto L_0x001f
            if (r2 == 0) goto L_0x007a
            com.grow.common.utilities.subscription_module.data.ProductDetailsModel r3 = r2.getProductDetailsModel()
            if (r3 == 0) goto L_0x007a
            java.lang.String r3 = r3.getPurchaseType()
            goto L_0x007b
        L_0x007a:
            r3 = r0
        L_0x007b:
            java.lang.String r4 = "inapp"
            boolean r3 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r4)
            if (r3 == 0) goto L_0x001f
            if (r7 == 0) goto L_0x0090
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$MainPaywall$PaywallPlanDetails$PaywallOfferItem r3 = r7.getPaywallOffer()
            if (r3 == 0) goto L_0x0090
            java.lang.String r3 = r3.getBasePlan()
            goto L_0x0091
        L_0x0090:
            r3 = r0
        L_0x0091:
            com.grow.common.utilities.subscription_module.data.ProductDetailsModel r4 = r2.getProductDetailsModel()
            if (r4 == 0) goto L_0x009c
            java.lang.String r4 = r4.getPurchaseProductId()
            goto L_0x009d
        L_0x009c:
            r4 = r0
        L_0x009d:
            boolean r3 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r4)
            if (r3 == 0) goto L_0x001f
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel r3 = new com.grow.common.utilities.subscription_module.model.PaywallAllDataModel
            r3.<init>(r6, r2)
            r5.mainDataList = r3
            goto L_0x001f
        L_0x00ac:
            oOOO0O0O.oO0oOoO0.OooOo0 r6 = oOOO0O0O.o0oOoOO0.C6375HISPj7KHQ7.HISPj7KHQ7()
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.activity.PaywallActivity$doWhenUserUsedRefreshButton$newCallBack$1$2 r7 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.activity.PaywallActivity$doWhenUserUsedRefreshButton$newCallBack$1$2
            r7.<init>(r5, r8, r0)
            r5 = 3
            oOOO0O0O.oO0oOoO0.o0ooOOo r5 = kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(r6, r0, r0, r7, r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.activity.PaywallActivity.OooO0oO(com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.activity.PaywallActivity, com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel, com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$MainPaywall$PaywallPlanDetails, oOOO0O0O.oO0000Oo.Wja3o2vx62):oOOO0O0O.oO0oOoO0.o0ooOOo");
    }

    public static Unit OooO0oo(PaywallActivity paywallActivity, C7150HISPj7KHQ7 hISPj7KHQ7, String str) {
        C8255OooO0o0.OooOOO0(str, "errorMsg");
        if (str.length() != 0) {
            paywallActivity.serviceNotAvailableText = str;
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.OooO0Oo(paywallActivity, str);
            hISPj7KHQ7.OyIbF7L6XB.setText(paywallActivity.getString(R.string.paywall_service_not_available));
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_paywall_bnotsup_, paywallActivity).concat("t"));
        } else if (paywallActivity.mainDataList == null) {
            String OooOo0o = C3607eyd3OXAZgV.OooOo0o(R.string.paywall_play_store_installed_data_not_found, paywallActivity);
            paywallActivity.serviceNotAvailableText = OooOo0o;
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.OooO0Oo(paywallActivity, OooOo0o);
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_paywall_bnotsup_, paywallActivity).concat("t"));
        }
        return Unit.INSTANCE;
    }

    public static final void OooOO0O(PaywallActivity paywallActivity) {
        C7190Wja3o2vx62 wja3o2vx62;
        paywallActivity.dialogPremiumPurchaseConfirm = null;
        paywallActivity.dialogPremiumPurchaseConfirm = new C7190Wja3o2vx62(paywallActivity, new oOOO0O0O.oO0000Oo.Wja3o2vx62(paywallActivity, 3));
        if (!paywallActivity.isFinishing() && (wja3o2vx62 = paywallActivity.dialogPremiumPurchaseConfirm) != null) {
            wja3o2vx62.show();
        }
    }

    public final void OooOO0o(boolean z) {
        HISPj7KHQ7 hISPj7KHQ7;
        SubscriptionBuilder DxDJysLV5r;
        ArrayList<PaywallModel> allPurchaseDataList;
        SubscriptionBuilder DxDJysLV5r2;
        PaywallAllDataModel.PaywallDetailsModel.MainPaywall mainPaywall;
        if (com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OyIbF7L6XB(this)) {
            oOOO0O0O.oO0000Oo.Wja3o2vx62 wja3o2vx62 = new oOOO0O0O.oO0000Oo.Wja3o2vx62(this, 0);
            if (!z) {
                BaseApplication OooOOO0 = OooOOO0();
                PaywallAllDataModel.PaywallDetailsModel payWallData = OooOOO0 != null ? OooOOO0.getPayWallData() : null;
                PaywallAllDataModel.PaywallDetailsModel.MainPaywall.PaywallPlanDetails paywallPlanDetails = (payWallData == null || (mainPaywall = payWallData.getMainPaywall()) == null) ? null : mainPaywall.getPaywallPlanDetails();
                String key = paywallPlanDetails != null ? paywallPlanDetails.getKey() : null;
                C7075R7N8DF4OVS r7n8df4ovs = new C7075R7N8DF4OVS(this, payWallData, paywallPlanDetails, wja3o2vx62, 1);
                HISPj7KHQ7 hISPj7KHQ72 = this.paywallManager;
                if (((hISPj7KHQ72 == null || (DxDJysLV5r2 = hISPj7KHQ72.DxDJysLV5r()) == null) ? null : DxDJysLV5r2.getAllPurchaseDataList()) == null || !((hISPj7KHQ7 = this.paywallManager) == null || (DxDJysLV5r = hISPj7KHQ7.DxDJysLV5r()) == null || (allPurchaseDataList = DxDJysLV5r.getAllPurchaseDataList()) == null || !allPurchaseDataList.isEmpty())) {
                    C6391HISPj7KHQ7.HISPj7KHQ7(this, OooOO0O.ooOO(String.valueOf(key)), (List) null, new cWbN6pumKk(r7n8df4ovs, 5));
                } else {
                    r7n8df4ovs.invoke();
                }
            } else if (this.mainDataList != null) {
                wja3o2vx62.invoke();
            } else {
                OooOOo();
            }
        } else {
            OooOOo();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:101:0x013f  */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x0142  */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x0157  */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x0169  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x0187 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x019c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOOO(boolean r12) {
        /*
            r11 = this;
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.BaseApplication r0 = r11.OooOOO0()
            r1 = 0
            if (r0 == 0) goto L_0x000c
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel r0 = r0.getPaywallUIDummyModel()
            goto L_0x000d
        L_0x000c:
            r0 = r1
        L_0x000d:
            if (r12 == 0) goto L_0x0010
            goto L_0x0011
        L_0x0010:
            r0 = r1
        L_0x0011:
            if (r0 != 0) goto L_0x001f
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.BaseApplication r0 = r11.OooOOO0()
            if (r0 == 0) goto L_0x001e
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel r0 = r0.getPayWallData()
            goto L_0x001f
        L_0x001e:
            r0 = r1
        L_0x001f:
            if (r0 == 0) goto L_0x0276
            oOOO0O0O.o0oooooo.HISPj7KHQ7 r2 = r11.binding
            if (r2 == 0) goto L_0x0032
            androidx.appcompat.widget.AppCompatTextView r2 = r2.OooO0O0
            if (r2 == 0) goto L_0x0032
            oOOO0O0O.oO0000Oo.HISPj7KHQ7 r3 = new oOOO0O0O.oO0000Oo.HISPj7KHQ7
            r4 = 0
            r3.<init>(r0, r11, r4)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r2, r3)
        L_0x0032:
            oOOO0O0O.o0oooooo.HISPj7KHQ7 r2 = r11.binding
            if (r2 == 0) goto L_0x0043
            androidx.appcompat.widget.AppCompatTextView r2 = r2.OooO0Oo
            if (r2 == 0) goto L_0x0043
            oOOO0O0O.oO0000Oo.HISPj7KHQ7 r3 = new oOOO0O0O.oO0000Oo.HISPj7KHQ7
            r4 = 1
            r3.<init>(r0, r11, r4)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r2, r3)
        L_0x0043:
            if (r12 != 0) goto L_0x0276
            r11.mainDataList = r1
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.BaseApplication r12 = r11.OooOOO0()
            if (r12 == 0) goto L_0x0052
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel r12 = r12.getPayWallData()
            goto L_0x0053
        L_0x0052:
            r12 = r1
        L_0x0053:
            if (r12 == 0) goto L_0x0060
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$MainPaywall r0 = r12.getMainPaywall()
            if (r0 == 0) goto L_0x0060
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$MainPaywall$PaywallPlanDetails r0 = r0.getPaywallPlanDetails()
            goto L_0x0061
        L_0x0060:
            r0 = r1
        L_0x0061:
            oOOO0O0O.oO0000O.HISPj7KHQ7 r2 = r11.paywallManager
            if (r2 == 0) goto L_0x0070
            com.grow.common.utilities.subscription_module.SubscriptionBuilder r2 = r2.DxDJysLV5r()
            if (r2 == 0) goto L_0x0070
            java.util.ArrayList r2 = r2.getAllPurchaseDataList()
            goto L_0x0071
        L_0x0070:
            r2 = r1
        L_0x0071:
            if (r2 == 0) goto L_0x0104
            java.util.Iterator r2 = r2.iterator()
        L_0x0077:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0104
            java.lang.Object r3 = r2.next()
            com.grow.common.utilities.subscription_module.data.PaywallModel r3 = (com.grow.common.utilities.subscription_module.data.PaywallModel) r3
            if (r12 == 0) goto L_0x00b3
            if (r3 == 0) goto L_0x00b3
            if (r0 == 0) goto L_0x0094
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$MainPaywall$PaywallPlanDetails$PaywallOfferItem r4 = r0.getPaywallOffer()
            if (r4 == 0) goto L_0x0094
            java.lang.String r4 = r4.getBasePlan()
            goto L_0x0095
        L_0x0094:
            r4 = r1
        L_0x0095:
            com.grow.common.utilities.subscription_module.data.ProductDetailsModel r5 = r3.getProductDetailsModel()
            if (r5 == 0) goto L_0x00a0
            java.lang.String r5 = r5.getSubscriptionPlanId()
            goto L_0x00a1
        L_0x00a0:
            r5 = r1
        L_0x00a1:
            java.lang.String r5 = java.lang.String.valueOf(r5)
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r5)
            if (r4 == 0) goto L_0x00b3
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel r4 = new com.grow.common.utilities.subscription_module.model.PaywallAllDataModel
            r4.<init>(r12, r3)
            r11.mainDataList = r4
            goto L_0x0077
        L_0x00b3:
            if (r12 == 0) goto L_0x0077
            if (r3 == 0) goto L_0x00c2
            com.grow.common.utilities.subscription_module.data.ProductDetailsModel r4 = r3.getProductDetailsModel()
            if (r4 == 0) goto L_0x00c2
            java.lang.String r4 = r4.getSubscriptionPlanId()
            goto L_0x00c3
        L_0x00c2:
            r4 = r1
        L_0x00c3:
            if (r4 != 0) goto L_0x0077
            if (r3 == 0) goto L_0x00d2
            com.grow.common.utilities.subscription_module.data.ProductDetailsModel r4 = r3.getProductDetailsModel()
            if (r4 == 0) goto L_0x00d2
            java.lang.String r4 = r4.getPurchaseType()
            goto L_0x00d3
        L_0x00d2:
            r4 = r1
        L_0x00d3:
            java.lang.String r5 = "inapp"
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r5)
            if (r4 == 0) goto L_0x0077
            if (r0 == 0) goto L_0x00e8
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$MainPaywall$PaywallPlanDetails$PaywallOfferItem r4 = r0.getPaywallOffer()
            if (r4 == 0) goto L_0x00e8
            java.lang.String r4 = r4.getBasePlan()
            goto L_0x00e9
        L_0x00e8:
            r4 = r1
        L_0x00e9:
            com.grow.common.utilities.subscription_module.data.ProductDetailsModel r5 = r3.getProductDetailsModel()
            if (r5 == 0) goto L_0x00f4
            java.lang.String r5 = r5.getPurchaseProductId()
            goto L_0x00f5
        L_0x00f4:
            r5 = r1
        L_0x00f5:
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r5)
            if (r4 == 0) goto L_0x0077
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel r4 = new com.grow.common.utilities.subscription_module.model.PaywallAllDataModel
            r4.<init>(r12, r3)
            r11.mainDataList = r4
            goto L_0x0077
        L_0x0104:
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel r12 = r11.mainDataList
            if (r12 == 0) goto L_0x0273
            oOOO0O0O.o0oooooo.HISPj7KHQ7 r0 = r11.binding
            if (r0 == 0) goto L_0x0276
            boolean r2 = oOOO0O0O.oO0000O.Wja3o2vx62.SJowARcXwM(r12)
            if (r2 == 0) goto L_0x0129
            com.grow.common.utilities.subscription_module.data.PaywallModel r3 = r12.getPaywallDataModel()
            com.grow.common.utilities.subscription_module.data.OneTimePurchaseOfferDetailsModel r3 = r3.getOneTimePurchaseOfferDetails()
            if (r3 == 0) goto L_0x0127
            java.lang.String r3 = r3.getFormattedPrice()
            if (r3 == 0) goto L_0x0127
            java.lang.String r3 = oOOO0O0O.oO0000O.Wja3o2vx62.DxDJysLV5r(r3)
            goto L_0x013d
        L_0x0127:
            r3 = r1
            goto L_0x013d
        L_0x0129:
            com.grow.common.utilities.subscription_module.data.PaywallModel r3 = r12.getPaywallDataModel()
            com.grow.common.utilities.subscription_module.data.SubscriptionOfferDetailsModel r3 = r3.getSubscriptionOfferDetailsModel()
            if (r3 == 0) goto L_0x0127
            java.lang.String r3 = r3.getFormattedPrice()
            if (r3 == 0) goto L_0x0127
            java.lang.String r3 = oOOO0O0O.oO0000O.Wja3o2vx62.DxDJysLV5r(r3)
        L_0x013d:
            if (r2 == 0) goto L_0x0142
            java.lang.String r1 = ""
            goto L_0x0154
        L_0x0142:
            com.grow.common.utilities.subscription_module.data.PaywallModel r4 = r12.getPaywallDataModel()
            com.grow.common.utilities.subscription_module.data.BillingDataModel r4 = r4.getBillingDataModel()
            if (r4 == 0) goto L_0x0150
            java.lang.String r1 = r4.getBillingPeriodPeriodType()
        L_0x0150:
            java.lang.String r1 = oOOO0O0O.oO0000O.Wja3o2vx62.R7N8DF4OVS(r11, r1)
        L_0x0154:
            r4 = 0
            if (r2 == 0) goto L_0x0159
        L_0x0157:
            r2 = r4
            goto L_0x016e
        L_0x0159:
            com.grow.common.utilities.subscription_module.data.PaywallModel r2 = r12.getPaywallDataModel()
            com.grow.common.utilities.subscription_module.data.IntroductoryDetails r2 = r2.getIntroductoryDetails()
            if (r2 == 0) goto L_0x0157
            java.lang.Float r2 = r2.getFreeTrialInDays()
            if (r2 == 0) goto L_0x0157
            float r2 = r2.floatValue()
            int r2 = (int) r2
        L_0x016e:
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel r5 = r12.getPaywallDetailsModel()
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$MainPaywall r5 = r5.getMainPaywall()
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$MainPaywall$PaywallPlanDetails r5 = r5.getPaywallPlanDetails()
            androidx.appcompat.widget.AppCompatTextView r6 = r0.SJowARcXwM
            java.lang.String r7 = "tvFreeTrial"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r7)
            boolean r7 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OyIbF7L6XB(r11)
            if (r7 == 0) goto L_0x0192
            if (r3 == 0) goto L_0x0192
            int r7 = r3.length()
            if (r7 != 0) goto L_0x0190
            goto L_0x0192
        L_0x0190:
            r7 = 1
            goto L_0x0193
        L_0x0192:
            r7 = r4
        L_0x0193:
            com.grow.commondata.utils.HISPj7KHQ7.BsUTWEAMAI(r6, r7)
            boolean r7 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OyIbF7L6XB(r11)
            if (r7 == 0) goto L_0x0261
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r3)
            r8 = 47
            r7.append(r8)
            r7.append(r1)
            java.lang.String r7 = r7.toString()
            int r7 = r7.length()
            if (r7 <= 0) goto L_0x0261
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$MainPaywall$PaywallPlanDetails$PaywallOfferItem r7 = r5.getPaywallOffer()
            java.lang.String r7 = r7.getPaywallTrialDesc()
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$MainPaywall$PaywallPlanDetails$PaywallOfferItem r5 = r5.getPaywallOffer()
            java.lang.String r5 = r5.getPaywallDesc()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r2)
            java.lang.String r9 = oOOO0O0O.oO0000O.Wja3o2vx62.BsUTWEAMAI(r11, r9)
            boolean r10 = oOOO0O0O.oO0000O.Wja3o2vx62.SJowARcXwM(r12)
            if (r10 == 0) goto L_0x01d9
            java.lang.String r1 = java.lang.String.valueOf(r3)
            goto L_0x01eb
        L_0x01d9:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r3)
            r10.append(r8)
            r10.append(r1)
            java.lang.String r1 = r10.toString()
        L_0x01eb:
            java.lang.String r3 = "paywallPriceDesc"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r3)
            java.lang.String r3 = "paywallDesc"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r3)
            java.lang.String r3 = "pricePeriod"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r3)
            java.lang.String r3 = "$"
            java.lang.String r8 = "."
            if (r2 != 0) goto L_0x0209
            java.lang.String r2 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00oO0o(r5, r3, r1, r4)
            java.lang.String r2 = r2.concat(r8)
            goto L_0x022b
        L_0x0209:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r2)
            r2 = 45
            r5.append(r2)
            r5.append(r9)
            java.lang.String r2 = r5.toString()
            java.lang.String r5 = "%"
            java.lang.String r2 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00oO0o(r7, r5, r2, r4)
            java.lang.String r2 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00oO0o(r2, r3, r1, r4)
            java.lang.String r2 = r2.concat(r8)
        L_0x022b:
            android.text.SpannableString r3 = new android.text.SpannableString
            r3.<init>(r2)
            android.text.style.TextAppearanceSpan r5 = new android.text.style.TextAppearanceSpan
            r7 = 2132017597(0x7f1401bd, float:1.9673477E38)
            r5.<init>(r11, r7)
            int r7 = r3.length()
            r8 = 33
            r3.setSpan(r5, r4, r7, r8)
            r5 = 6
            int r4 = oOOO0O0O.oO0oOo00.OooOO0.o00000Oo(r2, r1, r4, r4, r5)
            int r1 = r1.length()
            int r1 = r1 + r4
            if (r4 < 0) goto L_0x025e
            int r2 = r2.length()
            if (r1 > r2) goto L_0x025e
            android.text.style.TextAppearanceSpan r2 = new android.text.style.TextAppearanceSpan
            r5 = 2132017491(0x7f140153, float:1.9673262E38)
            r2.<init>(r11, r5)
            r3.setSpan(r2, r4, r1, r8)
        L_0x025e:
            r6.setText(r3)
        L_0x0261:
            androidx.appcompat.widget.AppCompatTextView r0 = r0.OooO00o
            java.lang.String r1 = "tvPaywallContinue"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
            oOOO0O0O.o00OoOo.DxDJysLV5r r1 = new oOOO0O0O.o00OoOo.DxDJysLV5r
            r2 = 27
            r1.<init>(r2, r11, r12)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r0, r1)
            goto L_0x0276
        L_0x0273:
            r11.OooOOo()
        L_0x0276:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.activity.PaywallActivity.OooOOO(boolean):void");
    }

    public final BaseApplication OooOOO0() {
        Application application = getApplication();
        if (application instanceof BaseApplication) {
            return (BaseApplication) application;
        }
        return null;
    }

    public final void OooOOOO() {
        this.dialogPremiumPurchaseConfirm = new C7190Wja3o2vx62(this, new oOOO0O0O.oO0000Oo.Wja3o2vx62(this, 4));
        if (!isFinishing()) {
            C7190Wja3o2vx62 wja3o2vx62 = this.dialogPremiumPurchaseConfirm;
            if (wja3o2vx62 != null) {
                wja3o2vx62.show();
                return;
            }
            return;
        }
        setResult(-1);
        finish();
    }

    public final void OooOOOo(Function0 function0) {
        HISPj7KHQ7 hISPj7KHQ7 = this.paywallManager;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.eyd3OXAZgV(this, new C6372HISPj7KHQ7(3), new C7085OooO0O0(function0, 8));
        }
    }

    public final void OooOOo() {
        HISPj7KHQ7 hISPj7KHQ7;
        SubscriptionBuilder DxDJysLV5r;
        C7150HISPj7KHQ7 hISPj7KHQ72 = this.binding;
        if (hISPj7KHQ72 != null) {
            AppCompatTextView appCompatTextView = hISPj7KHQ72.OooO00o;
            C8255OooO0o0.OooOO0o(appCompatTextView, "tvPaywallContinue");
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(appCompatTextView);
            AppCompatTextView appCompatTextView2 = hISPj7KHQ72.SJowARcXwM;
            C8255OooO0o0.OooOO0o(appCompatTextView2, "tvFreeTrial");
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(appCompatTextView2);
            RoundCornerConstraintLayout roundCornerConstraintLayout = hISPj7KHQ72.eyd3OXAZgV;
            C8255OooO0o0.OooOO0o(roundCornerConstraintLayout, "conSlideEffect");
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(roundCornerConstraintLayout);
            ConstraintLayout constraintLayout = hISPj7KHQ72.HISPj7KHQ7;
            C8255OooO0o0.OooOO0o(constraintLayout, "conNoInternet");
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(constraintLayout);
            hISPj7KHQ72.OyIbF7L6XB.setText(getString(!com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OyIbF7L6XB(this) ? R.string.paywall_no_internet : R.string.paywall_no_data_found));
            if (com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OyIbF7L6XB(this) && (hISPj7KHQ7 = this.paywallManager) != null && (DxDJysLV5r = hISPj7KHQ7.DxDJysLV5r()) != null) {
                DxDJysLV5r.checkPlayServices(this, new C2516DxDJysLV5r(28, this, hISPj7KHQ72));
            }
        }
    }

    public final void OooOOo0() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PaywallFeatureModel(R.drawable.paywall_ic_no_ads, R.string.paywall_no_ads, true, false));
        arrayList.add(new PaywallFeatureModel(R.drawable.paywall_ic_unlock_all_features, R.string.paywall_unlock_all_features, true, false));
        RcDocumentFunctionManager OyIbF7L6XB = eyd3OXAZgV.BsUTWEAMAI().OyIbF7L6XB();
        if (OyIbF7L6XB != null && OyIbF7L6XB.getEnableEditForPdfDocuments()) {
            arrayList.add(new PaywallFeatureModel(R.drawable.paywall_ic_edit_pdf, R.string.paywall_edit_pdf, true, true));
        }
        arrayList.add(new PaywallFeatureModel(R.drawable.paywall_ic_pdf_smart_tools, R.string.paywall_pdf_smart_tools, true, true));
        arrayList.add(new PaywallFeatureModel(R.drawable.paywall_ic_vip_customer_support, R.string.paywall_vip_customer_support, true, false));
        this.featureAdapter = new Wja3o2vx62(this, arrayList);
        C7150HISPj7KHQ7 hISPj7KHQ7 = this.binding;
        if (!(hISPj7KHQ7 == null || (recyclerView2 = hISPj7KHQ7.cWbN6pumKk) == null)) {
            recyclerView2.setLayoutManager(new LinearLayoutManager());
        }
        C7150HISPj7KHQ7 hISPj7KHQ72 = this.binding;
        if (!(hISPj7KHQ72 == null || (recyclerView = hISPj7KHQ72.cWbN6pumKk) == null)) {
            recyclerView.setAdapter(this.featureAdapter);
        }
        OooOOoo();
    }

    public final void OooOOoo() {
        C7150HISPj7KHQ7 hISPj7KHQ7 = this.binding;
        if (hISPj7KHQ7 != null) {
            boolean OyIbF7L6XB = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OyIbF7L6XB(this);
            RoundCornerConstraintLayout roundCornerConstraintLayout = hISPj7KHQ7.eyd3OXAZgV;
            AppCompatTextView appCompatTextView = hISPj7KHQ7.SJowARcXwM;
            ConstraintLayout constraintLayout = hISPj7KHQ7.HISPj7KHQ7;
            AppCompatTextView appCompatTextView2 = hISPj7KHQ7.OooO00o;
            if (OyIbF7L6XB) {
                C8255OooO0o0.OooOO0o(constraintLayout, "conNoInternet");
                com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(constraintLayout);
                C8255OooO0o0.OooOO0o(appCompatTextView2, "tvPaywallContinue");
                com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(appCompatTextView2);
                C8255OooO0o0.OooOO0o(appCompatTextView, "tvFreeTrial");
                com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(appCompatTextView);
                C8255OooO0o0.OooOO0o(roundCornerConstraintLayout, "conSlideEffect");
                com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(roundCornerConstraintLayout);
                AnimatorSet animatorSet2 = this.animatorSet;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                this.animatorSet = null;
                C7150HISPj7KHQ7 hISPj7KHQ72 = this.binding;
                if (hISPj7KHQ72 != null) {
                    RoundCornerConstraintLayout roundCornerConstraintLayout2 = hISPj7KHQ72.eyd3OXAZgV;
                    C8255OooO0o0.OooOO0o(roundCornerConstraintLayout2, "conSlideEffect");
                    ConstraintLayout constraintLayout2 = hISPj7KHQ72.Wja3o2vx62;
                    C8255OooO0o0.OooOO0o(constraintLayout2, "conPaywallData");
                    this.animatorSet = oOOO0O0O.oO0000O.Wja3o2vx62.OooO00o(this, roundCornerConstraintLayout2, constraintLayout2);
                }
                appCompatTextView2.setText(C3607eyd3OXAZgV.OooOo0o(R.string.paywall_subscribe_now, this));
                return;
            }
            C8255OooO0o0.OooOO0o(appCompatTextView2, "tvPaywallContinue");
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(appCompatTextView2);
            C8255OooO0o0.OooOO0o(appCompatTextView, "tvFreeTrial");
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(appCompatTextView);
            C8255OooO0o0.OooOO0o(roundCornerConstraintLayout, "conSlideEffect");
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(roundCornerConstraintLayout);
            C8255OooO0o0.OooOO0o(constraintLayout, "conNoInternet");
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(constraintLayout);
            AnimatorSet animatorSet3 = this.animatorSet;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            this.animatorSet = null;
        }
    }

    /* JADX WARNING: type inference failed for: r1v24, types: [android.app.Application] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onCreate(android.os.Bundle r22) {
        /*
            r21 = this;
            r0 = r21
            super.onCreate(r22)
            android.view.LayoutInflater r1 = r21.getLayoutInflater()
            r2 = 2131558451(0x7f0d0033, float:1.8742218E38)
            r3 = 0
            r4 = 0
            android.view.View r1 = r1.inflate(r2, r3, r4)
            r2 = 2131362241(0x7f0a01c1, float:1.8344257E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            if (r5 == 0) goto L_0x027c
            r2 = 2131362249(0x7f0a01c9, float:1.8344273E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            r8 = r5
            androidx.constraintlayout.widget.ConstraintLayout r8 = (androidx.constraintlayout.widget.ConstraintLayout) r8
            if (r8 == 0) goto L_0x027c
            r2 = 2131362252(0x7f0a01cc, float:1.834428E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            if (r5 == 0) goto L_0x027c
            r2 = 2131362253(0x7f0a01cd, float:1.8344281E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            r9 = r5
            androidx.constraintlayout.widget.ConstraintLayout r9 = (androidx.constraintlayout.widget.ConstraintLayout) r9
            if (r9 == 0) goto L_0x027c
            r2 = 2131362255(0x7f0a01cf, float:1.8344285E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            if (r5 == 0) goto L_0x027c
            r2 = 2131362260(0x7f0a01d4, float:1.8344296E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            if (r5 == 0) goto L_0x027c
            r2 = 2131362261(0x7f0a01d5, float:1.8344298E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            if (r5 == 0) goto L_0x027c
            r2 = 2131362266(0x7f0a01da, float:1.8344308E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            r10 = r5
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.round_corner.RoundCornerConstraintLayout r10 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.round_corner.RoundCornerConstraintLayout) r10
            if (r10 == 0) goto L_0x027c
            r2 = 2131362355(0x7f0a0233, float:1.8344488E38)
            android.view.View r11 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            if (r11 == 0) goto L_0x027c
            r2 = 2131362356(0x7f0a0234, float:1.834449E38)
            android.view.View r12 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            if (r12 == 0) goto L_0x027c
            r2 = 2131362692(0x7f0a0384, float:1.8345172E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            r13 = r5
            androidx.appcompat.widget.AppCompatImageView r13 = (androidx.appcompat.widget.AppCompatImageView) r13
            if (r13 == 0) goto L_0x027c
            r2 = 2131362708(0x7f0a0394, float:1.8345204E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            androidx.appcompat.widget.AppCompatImageView r5 = (androidx.appcompat.widget.AppCompatImageView) r5
            if (r5 == 0) goto L_0x027c
            r2 = 2131362726(0x7f0a03a6, float:1.834524E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            androidx.appcompat.widget.AppCompatImageView r5 = (androidx.appcompat.widget.AppCompatImageView) r5
            if (r5 == 0) goto L_0x027c
            r2 = 2131363162(0x7f0a055a, float:1.8346125E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            androidx.core.widget.NestedScrollView r5 = (androidx.core.widget.NestedScrollView) r5
            if (r5 == 0) goto L_0x027c
            r2 = 2131363335(0x7f0a0607, float:1.8346476E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            r14 = r5
            androidx.recyclerview.widget.RecyclerView r14 = (androidx.recyclerview.widget.RecyclerView) r14
            if (r14 == 0) goto L_0x027c
            r2 = 2131363602(0x7f0a0712, float:1.8347017E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            r15 = r5
            androidx.appcompat.widget.AppCompatTextView r15 = (androidx.appcompat.widget.AppCompatTextView) r15
            if (r15 == 0) goto L_0x027c
            r2 = 2131363622(0x7f0a0726, float:1.8347058E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            r16 = r5
            androidx.appcompat.widget.AppCompatTextView r16 = (androidx.appcompat.widget.AppCompatTextView) r16
            if (r16 == 0) goto L_0x027c
            r2 = 2131363623(0x7f0a0727, float:1.834706E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            androidx.appcompat.widget.AppCompatTextView r5 = (androidx.appcompat.widget.AppCompatTextView) r5
            if (r5 == 0) goto L_0x027c
            r2 = 2131363638(0x7f0a0736, float:1.834709E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            r17 = r5
            androidx.appcompat.widget.AppCompatTextView r17 = (androidx.appcompat.widget.AppCompatTextView) r17
            if (r17 == 0) goto L_0x027c
            r2 = 2131363639(0x7f0a0737, float:1.8347093E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            androidx.appcompat.widget.AppCompatTextView r5 = (androidx.appcompat.widget.AppCompatTextView) r5
            if (r5 == 0) goto L_0x027c
            r2 = 2131363640(0x7f0a0738, float:1.8347095E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            r18 = r5
            androidx.appcompat.widget.AppCompatTextView r18 = (androidx.appcompat.widget.AppCompatTextView) r18
            if (r18 == 0) goto L_0x027c
            r2 = 2131363642(0x7f0a073a, float:1.8347099E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            androidx.appcompat.widget.AppCompatTextView r5 = (androidx.appcompat.widget.AppCompatTextView) r5
            if (r5 == 0) goto L_0x027c
            r2 = 2131363643(0x7f0a073b, float:1.83471E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            r19 = r5
            androidx.appcompat.widget.AppCompatTextView r19 = (androidx.appcompat.widget.AppCompatTextView) r19
            if (r19 == 0) goto L_0x027c
            r2 = 2131363644(0x7f0a073c, float:1.8347103E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            r20 = r5
            androidx.appcompat.widget.AppCompatTextView r20 = (androidx.appcompat.widget.AppCompatTextView) r20
            if (r20 == 0) goto L_0x027c
            r2 = 2131363645(0x7f0a073d, float:1.8347105E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            androidx.appcompat.widget.AppCompatTextView r5 = (androidx.appcompat.widget.AppCompatTextView) r5
            if (r5 == 0) goto L_0x027c
            r2 = 2131363659(0x7f0a074b, float:1.8347133E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            androidx.appcompat.widget.AppCompatTextView r5 = (androidx.appcompat.widget.AppCompatTextView) r5
            if (r5 == 0) goto L_0x027c
            r2 = 2131363660(0x7f0a074c, float:1.8347135E38)
            android.view.View r5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r2, r1)
            androidx.appcompat.widget.AppCompatTextView r5 = (androidx.appcompat.widget.AppCompatTextView) r5
            if (r5 == 0) goto L_0x027c
            oOOO0O0O.o0oooooo.HISPj7KHQ7 r2 = new oOOO0O0O.o0oooooo.HISPj7KHQ7
            r7 = r1
            androidx.constraintlayout.widget.ConstraintLayout r7 = (androidx.constraintlayout.widget.ConstraintLayout) r7
            r6 = r2
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r0.binding = r2
            androidx.constraintlayout.widget.ConstraintLayout r1 = r2.HISPj7KHQ7()
            r0.setContentView((android.view.View) r1)
            r1 = 2131099837(0x7f0600bd, float:1.7812038E38)
            int r1 = oOOO0O0O.o000OOo0.Wja3o2vx62.getColor(r0, r1)
            r0.StatusbarColorUpdate(r1)
            r1 = 2131100917(0x7f0604f5, float:1.7814229E38)
            int r1 = oOOO0O0O.o000OOo0.Wja3o2vx62.getColor(r0, r1)
            android.view.Window r2 = r21.getWindow()
            r2.setNavigationBarColor(r1)
            boolean r2 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt.SJowARcXwM()
            if (r2 == 0) goto L_0x01b5
            int r1 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OooOooO(r1)
            r2 = -13421773(0xffffffffff333333, float:-2.3819765E38)
            if (r1 != r2) goto L_0x019a
            android.view.Window r1 = r21.getWindow()
            android.view.View r1 = r1.getDecorView()
            android.view.Window r2 = r21.getWindow()
            android.view.View r2 = r2.getDecorView()
            int r2 = r2.getSystemUiVisibility()
            r2 = r2 | 16
            r1.setSystemUiVisibility(r2)
            goto L_0x01b5
        L_0x019a:
            android.view.Window r1 = r21.getWindow()
            android.view.View r1 = r1.getDecorView()
            android.view.Window r2 = r21.getWindow()
            android.view.View r2 = r2.getDecorView()
            int r2 = r2.getSystemUiVisibility()
            r2 = r2 | 16
            int r2 = r2 + -16
            r1.setSystemUiVisibility(r2)
        L_0x01b5:
            r1 = 2131953163(0x7f13060b, float:1.954279E38)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0Oo(r1, r0)
            r21.OooOOo0()
            androidx.activity.DxDJysLV5r r1 = r21.getOnBackPressedDispatcher()
            oOOO0O0O.oO0000Oo.eyd3OXAZgV r2 = new oOOO0O0O.oO0000Oo.eyd3OXAZgV
            r5 = 0
            r2.<init>(r0, r5)
            r5 = 3
            oOOO0O0O.oOOoOoOO.C9591OooOO0o.SJowARcXwM(r1, r3, r2, r5)
            oOOO0O0O.o0oooooo.HISPj7KHQ7 r1 = r0.binding
            if (r1 == 0) goto L_0x01dd
            androidx.appcompat.widget.AppCompatImageView r1 = r1.R7N8DF4OVS
            if (r1 == 0) goto L_0x01dd
            oOOO0O0O.oO0000Oo.eyd3OXAZgV r2 = new oOOO0O0O.oO0000Oo.eyd3OXAZgV
            r5 = 1
            r2.<init>(r0, r5)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r1, r2)
        L_0x01dd:
            oOOO0O0O.o0oooooo.HISPj7KHQ7 r1 = r0.binding
            if (r1 == 0) goto L_0x01ee
            androidx.constraintlayout.widget.ConstraintLayout r1 = r1.HISPj7KHQ7
            if (r1 == 0) goto L_0x01ee
            oOOO0O0O.oO0000Oo.eyd3OXAZgV r2 = new oOOO0O0O.oO0000Oo.eyd3OXAZgV
            r5 = 2
            r2.<init>(r0, r5)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r1, r2)
        L_0x01ee:
            oOOO0O0O.o0oooooo.HISPj7KHQ7 r1 = r0.binding
            if (r1 == 0) goto L_0x01ff
            androidx.appcompat.widget.AppCompatTextView r1 = r1.OooO0OO
            if (r1 == 0) goto L_0x01ff
            oOOO0O0O.oO0000Oo.eyd3OXAZgV r2 = new oOOO0O0O.oO0000Oo.eyd3OXAZgV
            r5 = 3
            r2.<init>(r0, r5)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r1, r2)
        L_0x01ff:
            r1 = 1
            r0.OooOO0o(r1)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.BaseApplication r2 = r21.OooOOO0()
            if (r2 == 0) goto L_0x020e
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel r2 = r2.getPayWallData()
            goto L_0x020f
        L_0x020e:
            r2 = r3
        L_0x020f:
            if (r2 == 0) goto L_0x022c
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.BaseApplication r2 = r21.OooOOO0()
            if (r2 == 0) goto L_0x021e
            boolean r2 = r2.isSubsListInitComplete()
            if (r2 != 0) goto L_0x021e
            goto L_0x022c
        L_0x021e:
            oOOO0O0O.o0ooooO0.DxDJysLV5r r1 = new oOOO0O0O.o0ooooO0.DxDJysLV5r
            r2 = 8
            r1.<init>(r2)
            r0.OooOOOo(r1)
            r0.OooOOO(r4)
            goto L_0x0244
        L_0x022c:
            r0.OooOOO(r1)
            android.app.Application r1 = r21.getApplication()
            boolean r2 = r1 instanceof com.pdf.read.view.pdfreader.pdfviewer.editor.base.BaseApplication
            if (r2 == 0) goto L_0x023a
            r3 = r1
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.BaseApplication r3 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.BaseApplication) r3
        L_0x023a:
            if (r3 == 0) goto L_0x0244
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.activity.Wja3o2vx62 r1 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.activity.Wja3o2vx62
            r1.<init>(r0)
            r3.initializePaywallFromRc(r1)
        L_0x0244:
            oOOO0O0O.o0oooooo.HISPj7KHQ7 r1 = r0.binding
            if (r1 == 0) goto L_0x024f
            androidx.appcompat.widget.AppCompatImageView r1 = r1.R7N8DF4OVS
            if (r1 == 0) goto L_0x024f
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(r1)
        L_0x024f:
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel r1 = r0.mainDataList
            if (r1 == 0) goto L_0x027b
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel r1 = r1.getPaywallDetailsModel()
            if (r1 == 0) goto L_0x027b
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$MainPaywall r1 = r1.getMainPaywall()
            if (r1 == 0) goto L_0x027b
            int r1 = r1.getCloseTimeout()
            long r1 = (long) r1
            android.os.Handler r3 = new android.os.Handler
            android.os.Looper r4 = android.os.Looper.getMainLooper()
            r3.<init>(r4)
            oOOO0O0O.o0oo0OoO.OooOo00 r4 = new oOOO0O0O.o0oo0OoO.OooOo00
            r5 = 12
            r4.<init>((java.lang.Object) r0, (int) r5)
            r5 = 1000(0x3e8, float:1.401E-42)
            long r5 = (long) r5
            long r1 = r1 * r5
            r3.postDelayed(r4, r1)
        L_0x027b:
            return
        L_0x027c:
            android.content.res.Resources r1 = r1.getResources()
            java.lang.String r1 = r1.getResourceName(r2)
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r3 = "Missing required view with ID: "
            java.lang.String r1 = r3.concat(r1)
            r2.<init>(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.activity.PaywallActivity.onCreate(android.os.Bundle):void");
    }

    public final void onDestroy() {
        C7190Wja3o2vx62 wja3o2vx62;
        RecyclerView recyclerView;
        super.onDestroy();
        AnimatorSet animatorSet2 = this.animatorSet;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.animatorSet = null;
        C7150HISPj7KHQ7 hISPj7KHQ7 = this.binding;
        if (!(hISPj7KHQ7 == null || (recyclerView = hISPj7KHQ7.cWbN6pumKk) == null)) {
            recyclerView.setAdapter((OooO0OO) null);
        }
        this.featureAdapter = null;
        C7190Wja3o2vx62 wja3o2vx622 = this.dialogPremiumPurchaseConfirm;
        if (!(wja3o2vx622 == null || !wja3o2vx622.isShowing() || (wja3o2vx62 = this.dialogPremiumPurchaseConfirm) == null)) {
            wja3o2vx62.dismiss();
        }
        this.dialogPremiumPurchaseConfirm = null;
        this.paywallManager = null;
    }

    public final void onPause() {
        AnimatorSet animatorSet2 = this.animatorSet;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.animatorSet = null;
        super.onPause();
    }

    public final void onResume() {
        RoundCornerConstraintLayout roundCornerConstraintLayout;
        super.onResume();
        if (PreferenceHolder.INSTANCE.isSubscribed(this)) {
            OooOOOO();
            return;
        }
        C7150HISPj7KHQ7 hISPj7KHQ7 = this.binding;
        if (hISPj7KHQ7 != null && (roundCornerConstraintLayout = hISPj7KHQ7.eyd3OXAZgV) != null && roundCornerConstraintLayout.getVisibility() == 0) {
            AnimatorSet animatorSet2 = this.animatorSet;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            this.animatorSet = null;
            C7150HISPj7KHQ7 hISPj7KHQ72 = this.binding;
            if (hISPj7KHQ72 != null) {
                RoundCornerConstraintLayout roundCornerConstraintLayout2 = hISPj7KHQ72.eyd3OXAZgV;
                C8255OooO0o0.OooOO0o(roundCornerConstraintLayout2, "conSlideEffect");
                ConstraintLayout constraintLayout = hISPj7KHQ72.Wja3o2vx62;
                C8255OooO0o0.OooOO0o(constraintLayout, "conPaywallData");
                this.animatorSet = oOOO0O0O.oO0000O.Wja3o2vx62.OooO00o(this, roundCornerConstraintLayout2, constraintLayout);
            }
        }
    }
}
