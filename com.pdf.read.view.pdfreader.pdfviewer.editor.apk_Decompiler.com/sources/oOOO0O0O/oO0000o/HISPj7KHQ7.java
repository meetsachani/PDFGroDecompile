package oOOO0O0O.oO0000O;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.grow.common.utilities.subscription_module.SubscriptionBuilder;
import com.grow.common.utilities.subscription_module.data.PaywallModel;
import com.grow.common.utilities.subscription_module.model.PaywallAllDataModel;
import com.moloco.sdk.internal.publisher.C6889OooOOOo;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.o0o0OO.C6259OyIbF7L6XB;
import oOOO0O0O.o0oOoO.C6367DxDJysLV5r;
import oOOO0O0O.o0oOoO.C6371eyd3OXAZgV;
import oOOO0O0O.o0oooOoO.C7078cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HISPj7KHQ7 {
    @Nullable
    private PaywallAllDataModel paywallModel;
    @NotNull
    private final SubscriptionBuilder subscriptionBuilder = SubscriptionBuilder.Companion.getInstance();

    public static Unit HISPj7KHQ7(AppCompatActivity appCompatActivity, HISPj7KHQ7 hISPj7KHQ7, Function0 function0, AppCompatActivity appCompatActivity2, Function3 function3, boolean z) {
        if (!z || !com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OyIbF7L6XB(appCompatActivity)) {
            function0.invoke();
        } else {
            hISPj7KHQ7.subscriptionBuilder.checkUserHaveAlreadyPurchased(appCompatActivity, new C6889OooOOOo(appCompatActivity, hISPj7KHQ7, appCompatActivity2, function3, function0));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0015, code lost:
        r0 = r0.getPaywallDataModel();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static kotlin.Unit Wja3o2vx62(android.app.Activity r16, com.grow.common.utilities.subscription_module.data.PaywallModel r17, oOOO0O0O.oO0000O.HISPj7KHQ7 r18, kotlin.jvm.functions.Function1 r19, boolean r20) {
        /*
            r6 = r16
            r7 = r18
            r0 = 0
            if (r20 == 0) goto L_0x0053
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder.INSTANCE
            boolean r1 = r1.isSubscribed(r6)
            if (r1 != 0) goto L_0x0049
            if (r17 != 0) goto L_0x002d
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel r0 = r7.paywallModel
            if (r0 == 0) goto L_0x001e
            com.grow.common.utilities.subscription_module.data.PaywallModel r0 = r0.getPaywallDataModel()
            if (r0 != 0) goto L_0x001c
            goto L_0x001e
        L_0x001c:
            r8 = r0
            goto L_0x002f
        L_0x001e:
            com.grow.common.utilities.subscription_module.data.PaywallModel r0 = new com.grow.common.utilities.subscription_module.data.PaywallModel
            r14 = 31
            r15 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r8 = r0
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            goto L_0x002f
        L_0x002d:
            r8 = r17
        L_0x002f:
            com.grow.common.utilities.subscription_module.SubscriptionBuilder r9 = r7.subscriptionBuilder
            com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI r10 = new com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI
            r5 = 14
            r0 = r10
            r1 = r16
            r2 = r18
            r3 = r19
            r4 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r9.setProductPurchaseListener(r10)
            com.grow.common.utilities.subscription_module.SubscriptionBuilder r0 = r7.subscriptionBuilder
            r0.getPurchaseFromSelectItem(r6, r8)
            goto L_0x005c
        L_0x0049:
            r1 = 2131953962(0x7f13092a, float:1.954441E38)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooooO0(r6, r1, r0)
            r18.getClass()
            goto L_0x005c
        L_0x0053:
            r1 = 2131951812(0x7f1300c4, float:1.954005E38)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooooO0(r6, r1, r0)
            r18.getClass()
        L_0x005c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0000O.HISPj7KHQ7.Wja3o2vx62(android.app.Activity, com.grow.common.utilities.subscription_module.data.PaywallModel, oOOO0O0O.oO0000O.HISPj7KHQ7, kotlin.jvm.functions.Function1, boolean):kotlin.Unit");
    }

    public final void BsUTWEAMAI(Activity activity, PaywallModel paywallModel2, Function1 function1) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        if (!com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OyIbF7L6XB(activity)) {
            C8255OooO0o0.OooooO0(activity, R.string.error_network_connection, 0);
        } else if (this.subscriptionBuilder.checkPlayServices(activity, new C7078cWbN6pumKk(activity, 2))) {
            try {
                this.subscriptionBuilder.isSubscriptionAvailable(activity, new C6367DxDJysLV5r(new C6371eyd3OXAZgV(activity, paywallModel2, this, function1, 1), 4));
            } catch (Exception unused) {
            }
        } else {
            C8255OooO0o0.OooooO0(activity, R.string.play_service_not_available, 0);
        }
    }

    public final SubscriptionBuilder DxDJysLV5r() {
        return this.subscriptionBuilder;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0197, code lost:
        if (r7.equals("Free") != false) goto L_0x019b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void R7N8DF4OVS(android.app.Activity r13, kotlin.jvm.functions.Function3 r14) {
        /*
            r12 = this;
            java.lang.String r0 = "activity"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r0)
            com.grow.common.utilities.subscription_module.SubscriptionBuilder r0 = r12.subscriptionBuilder
            java.util.ArrayList r0 = r0.getAllPurchaseDataList()
            android.app.Application r1 = r13.getApplication()
            boolean r2 = r1 instanceof com.pdf.read.view.pdfreader.pdfviewer.editor.base.BaseApplication
            r3 = 0
            if (r2 == 0) goto L_0x0017
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.BaseApplication r1 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.BaseApplication) r1
            goto L_0x0018
        L_0x0017:
            r1 = r3
        L_0x0018:
            if (r1 == 0) goto L_0x001f
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel r1 = r1.getPayWallData()
            goto L_0x0020
        L_0x001f:
            r1 = r3
        L_0x0020:
            if (r1 == 0) goto L_0x0033
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$MainPaywall r2 = r1.getMainPaywall()
            if (r2 == 0) goto L_0x0033
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$MainPaywall$PaywallPlanDetails r2 = r2.getPaywallPlanDetails()
            if (r2 == 0) goto L_0x0033
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel$PaywallDetailsModel$MainPaywall$PaywallPlanDetails$PaywallOfferItem r2 = r2.getPaywallOffer()
            goto L_0x0034
        L_0x0033:
            r2 = r3
        L_0x0034:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            if (r0 == 0) goto L_0x0072
            java.util.Iterator r0 = r0.iterator()
        L_0x003f:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L_0x0072
            java.lang.Object r5 = r0.next()
            com.grow.common.utilities.subscription_module.data.PaywallModel r5 = (com.grow.common.utilities.subscription_module.data.PaywallModel) r5
            if (r1 == 0) goto L_0x003f
            if (r5 == 0) goto L_0x003f
            if (r2 == 0) goto L_0x0056
            java.lang.String r6 = r2.getBasePlan()
            goto L_0x0057
        L_0x0056:
            r6 = r3
        L_0x0057:
            com.grow.common.utilities.subscription_module.data.ProductDetailsModel r7 = r5.getProductDetailsModel()
            if (r7 == 0) goto L_0x0062
            java.lang.String r7 = r7.getSubscriptionPlanId()
            goto L_0x0063
        L_0x0062:
            r7 = r3
        L_0x0063:
            boolean r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r6, r7)
            if (r6 == 0) goto L_0x003f
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel r6 = new com.grow.common.utilities.subscription_module.model.PaywallAllDataModel
            r6.<init>(r1, r5)
            r4.add(r6)
            goto L_0x003f
        L_0x0072:
            boolean r0 = r4.isEmpty()
            r1 = 1
            r0 = r0 ^ r1
            r2 = 0
            if (r0 == 0) goto L_0x0083
            java.lang.Object r0 = r4.get(r2)
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel r0 = (com.grow.common.utilities.subscription_module.model.PaywallAllDataModel) r0
            r12.paywallModel = r0
        L_0x0083:
            com.grow.common.utilities.subscription_module.model.PaywallAllDataModel r0 = r12.paywallModel
            if (r0 == 0) goto L_0x0212
            com.grow.common.utilities.subscription_module.data.PaywallModel r4 = r0.getPaywallDataModel()
            java.lang.String r5 = ""
            if (r4 == 0) goto L_0x00be
            com.grow.common.utilities.subscription_module.data.IntroductoryDetails r6 = r4.getIntroductoryDetails()
            if (r6 == 0) goto L_0x00a0
            java.lang.Boolean r6 = r6.isIntroductoryOfferAvailable()
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            boolean r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r6, r7)
            goto L_0x00a1
        L_0x00a0:
            r6 = r2
        L_0x00a1:
            if (r6 == 0) goto L_0x00b1
            com.grow.common.utilities.subscription_module.data.IntroductoryDetails r4 = r4.getIntroductoryDetails()
            if (r4 == 0) goto L_0x00af
            java.lang.String r4 = r4.getFormattedPrice()
            if (r4 != 0) goto L_0x00bf
        L_0x00af:
            r4 = r5
            goto L_0x00bf
        L_0x00b1:
            com.grow.common.utilities.subscription_module.data.SubscriptionOfferDetailsModel r4 = r4.getSubscriptionOfferDetailsModel()
            if (r4 == 0) goto L_0x00af
            java.lang.String r4 = r4.getFormattedPrice()
            if (r4 != 0) goto L_0x00bf
            goto L_0x00af
        L_0x00be:
            r4 = r3
        L_0x00bf:
            java.lang.String r4 = java.lang.String.valueOf(r4)
            kotlin.Pair r4 = oOOO0O0O.oO0000O.Wja3o2vx62.OyIbF7L6XB(r4)
            java.lang.Object r6 = r4.component1()
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r4 = r4.component2()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r7 = oOOO0O0O.oO0000O.Wja3o2vx62.eyd3OXAZgV(r0)
            java.lang.String r7 = oOOO0O0O.oO0000O.Wja3o2vx62.R7N8DF4OVS(r13, r7)
            int r8 = oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7.HISPj7KHQ7
            r8 = 2131953019(0x7f13057b, float:1.9542497E38)
            java.lang.String r8 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r8, r13)
            oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7.eyd3OXAZgV(r7, r8)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            com.grow.common.utilities.subscription_module.data.PaywallModel r8 = r0.getPaywallDataModel()
            if (r8 == 0) goto L_0x00fd
            com.grow.common.utilities.subscription_module.data.IntroductoryDetails r8 = r8.getIntroductoryDetails()
            if (r8 == 0) goto L_0x00fd
            java.lang.String r8 = r8.getFreeTrialPeriod()
            goto L_0x00fe
        L_0x00fd:
            r8 = r3
        L_0x00fe:
            r7.append(r8)
            r8 = 32
            r7.append(r8)
            com.grow.common.utilities.subscription_module.data.PaywallModel r9 = r0.getPaywallDataModel()
            if (r9 == 0) goto L_0x0118
            com.grow.common.utilities.subscription_module.data.IntroductoryDetails r9 = r9.getIntroductoryDetails()
            if (r9 == 0) goto L_0x0118
            java.lang.String r9 = r9.getTrialPeriodType()
            if (r9 != 0) goto L_0x0119
        L_0x0118:
            r9 = r5
        L_0x0119:
            java.lang.String r9 = oOOO0O0O.oO0000O.Wja3o2vx62.R7N8DF4OVS(r13, r9)
            r7.append(r9)
            java.lang.String r7 = r7.toString()
            java.lang.String r9 = "value"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r9)
            r10 = 2131953021(0x7f13057d, float:1.9542501E38)
            java.lang.String r10 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r10, r13)
            oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7.eyd3OXAZgV(r7, r10)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r6)
            r7.append(r8)
            float r10 = java.lang.Float.parseFloat(r4)
            int r11 = oOOO0O0O.oO0000O.Wja3o2vx62.Wja3o2vx62(r0)
            float r11 = (float) r11
            float r10 = r10 / r11
            java.lang.String r10 = java.lang.String.valueOf(r10)
            java.lang.String r10 = oOOO0O0O.oO0000O.Wja3o2vx62.DxDJysLV5r(r10)
            r7.append(r10)
            java.lang.String r7 = r7.toString()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r9)
            r9 = 2131953020(0x7f13057c, float:1.95425E38)
            java.lang.String r9 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r9, r13)
            oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7.eyd3OXAZgV(r7, r9)
            com.grow.common.utilities.subscription_module.data.PaywallModel r7 = r0.getPaywallDataModel()
            if (r7 == 0) goto L_0x017b
            com.grow.common.utilities.subscription_module.data.IntroductoryDetails r7 = r7.getIntroductoryDetails()
            if (r7 == 0) goto L_0x017b
            java.lang.Boolean r7 = r7.isIntroductoryOfferAvailable()
            if (r7 == 0) goto L_0x017b
            boolean r7 = r7.booleanValue()
            goto L_0x017c
        L_0x017b:
            r7 = r2
        L_0x017c:
            if (r7 != 0) goto L_0x019a
            com.grow.common.utilities.subscription_module.data.PaywallModel r7 = r0.getPaywallDataModel()
            if (r7 == 0) goto L_0x0190
            com.grow.common.utilities.subscription_module.data.IntroductoryDetails r7 = r7.getIntroductoryDetails()
            if (r7 == 0) goto L_0x0190
            java.lang.String r7 = r7.getFormattedPrice()
            if (r7 != 0) goto L_0x0191
        L_0x0190:
            r7 = r5
        L_0x0191:
            java.lang.String r9 = "Free"
            boolean r7 = r7.equals(r9)
            if (r7 == 0) goto L_0x019a
            goto L_0x019b
        L_0x019a:
            r1 = r2
        L_0x019b:
            r2 = 2131953003(0x7f13056b, float:1.9542465E38)
            java.lang.String r2 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r2, r13)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7.eyd3OXAZgV(r1, r2)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r6)
            r1.append(r8)
            float r2 = java.lang.Float.parseFloat(r4)
            int r4 = oOOO0O0O.oO0000O.Wja3o2vx62.Wja3o2vx62(r0)
            float r4 = (float) r4
            float r2 = r2 / r4
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r2 = oOOO0O0O.oO0000O.Wja3o2vx62.DxDJysLV5r(r2)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = oOOO0O0O.oO0000O.Wja3o2vx62.eyd3OXAZgV(r0)
            java.lang.String r2 = oOOO0O0O.oO0000O.Wja3o2vx62.R7N8DF4OVS(r13, r2)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            com.grow.common.utilities.subscription_module.data.PaywallModel r6 = r0.getPaywallDataModel()
            if (r6 == 0) goto L_0x01ea
            com.grow.common.utilities.subscription_module.data.IntroductoryDetails r6 = r6.getIntroductoryDetails()
            if (r6 == 0) goto L_0x01ea
            java.lang.String r3 = r6.getFreeTrialPeriod()
        L_0x01ea:
            r4.append(r3)
            r4.append(r8)
            com.grow.common.utilities.subscription_module.data.PaywallModel r0 = r0.getPaywallDataModel()
            if (r0 == 0) goto L_0x0204
            com.grow.common.utilities.subscription_module.data.IntroductoryDetails r0 = r0.getIntroductoryDetails()
            if (r0 == 0) goto L_0x0204
            java.lang.String r0 = r0.getTrialPeriodType()
            if (r0 != 0) goto L_0x0203
            goto L_0x0204
        L_0x0203:
            r5 = r0
        L_0x0204:
            java.lang.String r13 = oOOO0O0O.oO0000O.Wja3o2vx62.R7N8DF4OVS(r13, r5)
            r4.append(r13)
            java.lang.String r13 = r4.toString()
            r14.invoke(r1, r2, r13)
        L_0x0212:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0000O.HISPj7KHQ7.R7N8DF4OVS(android.app.Activity, kotlin.jvm.functions.Function3):void");
    }

    public final void eyd3OXAZgV(AppCompatActivity appCompatActivity, Function3 function3, Function0 function0) {
        C8255OooO0o0.OooOOO0(appCompatActivity, "mActivity");
        try {
            this.subscriptionBuilder.isSubscriptionAvailable(appCompatActivity, new C6367DxDJysLV5r(new C6259OyIbF7L6XB(appCompatActivity, this, function0, appCompatActivity, function3, 2), 4));
        } catch (Exception unused) {
        }
    }
}
