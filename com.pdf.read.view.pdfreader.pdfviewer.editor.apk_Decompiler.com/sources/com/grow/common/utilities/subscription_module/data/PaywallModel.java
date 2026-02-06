package com.grow.common.utilities.subscription_module.data;

import androidx.annotation.Keep;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class PaywallModel {
    @Nullable
    private final BillingDataModel billingDataModel;
    @Nullable
    private final IntroductoryDetails introductoryDetails;
    @Nullable
    private final OneTimePurchaseOfferDetailsModel oneTimePurchaseOfferDetails;
    @Nullable
    private final ProductDetailsModel productDetailsModel;
    @Nullable
    private final SubscriptionOfferDetailsModel subscriptionOfferDetailsModel;

    public PaywallModel() {
        this((ProductDetailsModel) null, (SubscriptionOfferDetailsModel) null, (OneTimePurchaseOfferDetailsModel) null, (BillingDataModel) null, (IntroductoryDetails) null, 31, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ PaywallModel copy$default(PaywallModel paywallModel, ProductDetailsModel productDetailsModel2, SubscriptionOfferDetailsModel subscriptionOfferDetailsModel2, OneTimePurchaseOfferDetailsModel oneTimePurchaseOfferDetailsModel, BillingDataModel billingDataModel2, IntroductoryDetails introductoryDetails2, int i, Object obj) {
        if ((i & 1) != 0) {
            productDetailsModel2 = paywallModel.productDetailsModel;
        }
        if ((i & 2) != 0) {
            subscriptionOfferDetailsModel2 = paywallModel.subscriptionOfferDetailsModel;
        }
        SubscriptionOfferDetailsModel subscriptionOfferDetailsModel3 = subscriptionOfferDetailsModel2;
        if ((i & 4) != 0) {
            oneTimePurchaseOfferDetailsModel = paywallModel.oneTimePurchaseOfferDetails;
        }
        OneTimePurchaseOfferDetailsModel oneTimePurchaseOfferDetailsModel2 = oneTimePurchaseOfferDetailsModel;
        if ((i & 8) != 0) {
            billingDataModel2 = paywallModel.billingDataModel;
        }
        BillingDataModel billingDataModel3 = billingDataModel2;
        if ((i & 16) != 0) {
            introductoryDetails2 = paywallModel.introductoryDetails;
        }
        return paywallModel.copy(productDetailsModel2, subscriptionOfferDetailsModel3, oneTimePurchaseOfferDetailsModel2, billingDataModel3, introductoryDetails2);
    }

    @Nullable
    public final ProductDetailsModel component1() {
        return this.productDetailsModel;
    }

    @Nullable
    public final SubscriptionOfferDetailsModel component2() {
        return this.subscriptionOfferDetailsModel;
    }

    @Nullable
    public final OneTimePurchaseOfferDetailsModel component3() {
        return this.oneTimePurchaseOfferDetails;
    }

    @Nullable
    public final BillingDataModel component4() {
        return this.billingDataModel;
    }

    @Nullable
    public final IntroductoryDetails component5() {
        return this.introductoryDetails;
    }

    @NotNull
    public final PaywallModel copy(@Nullable ProductDetailsModel productDetailsModel2, @Nullable SubscriptionOfferDetailsModel subscriptionOfferDetailsModel2, @Nullable OneTimePurchaseOfferDetailsModel oneTimePurchaseOfferDetailsModel, @Nullable BillingDataModel billingDataModel2, @Nullable IntroductoryDetails introductoryDetails2) {
        return new PaywallModel(productDetailsModel2, subscriptionOfferDetailsModel2, oneTimePurchaseOfferDetailsModel, billingDataModel2, introductoryDetails2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaywallModel)) {
            return false;
        }
        PaywallModel paywallModel = (PaywallModel) obj;
        return C8255OooO0o0.OooO0o(this.productDetailsModel, paywallModel.productDetailsModel) && C8255OooO0o0.OooO0o(this.subscriptionOfferDetailsModel, paywallModel.subscriptionOfferDetailsModel) && C8255OooO0o0.OooO0o(this.oneTimePurchaseOfferDetails, paywallModel.oneTimePurchaseOfferDetails) && C8255OooO0o0.OooO0o(this.billingDataModel, paywallModel.billingDataModel) && C8255OooO0o0.OooO0o(this.introductoryDetails, paywallModel.introductoryDetails);
    }

    @Nullable
    public final BillingDataModel getBillingDataModel() {
        return this.billingDataModel;
    }

    @Nullable
    public final IntroductoryDetails getIntroductoryDetails() {
        return this.introductoryDetails;
    }

    @Nullable
    public final OneTimePurchaseOfferDetailsModel getOneTimePurchaseOfferDetails() {
        return this.oneTimePurchaseOfferDetails;
    }

    @Nullable
    public final ProductDetailsModel getProductDetailsModel() {
        return this.productDetailsModel;
    }

    @Nullable
    public final SubscriptionOfferDetailsModel getSubscriptionOfferDetailsModel() {
        return this.subscriptionOfferDetailsModel;
    }

    public int hashCode() {
        ProductDetailsModel productDetailsModel2 = this.productDetailsModel;
        int i = 0;
        int hashCode = (productDetailsModel2 == null ? 0 : productDetailsModel2.hashCode()) * 31;
        SubscriptionOfferDetailsModel subscriptionOfferDetailsModel2 = this.subscriptionOfferDetailsModel;
        int hashCode2 = (hashCode + (subscriptionOfferDetailsModel2 == null ? 0 : subscriptionOfferDetailsModel2.hashCode())) * 31;
        OneTimePurchaseOfferDetailsModel oneTimePurchaseOfferDetailsModel = this.oneTimePurchaseOfferDetails;
        int hashCode3 = (hashCode2 + (oneTimePurchaseOfferDetailsModel == null ? 0 : oneTimePurchaseOfferDetailsModel.hashCode())) * 31;
        BillingDataModel billingDataModel2 = this.billingDataModel;
        int hashCode4 = (hashCode3 + (billingDataModel2 == null ? 0 : billingDataModel2.hashCode())) * 31;
        IntroductoryDetails introductoryDetails2 = this.introductoryDetails;
        if (introductoryDetails2 != null) {
            i = introductoryDetails2.hashCode();
        }
        return hashCode4 + i;
    }

    @NotNull
    public String toString() {
        return "PaywallModel(productDetailsModel=" + this.productDetailsModel + ", subscriptionOfferDetailsModel=" + this.subscriptionOfferDetailsModel + ", oneTimePurchaseOfferDetails=" + this.oneTimePurchaseOfferDetails + ", billingDataModel=" + this.billingDataModel + ", introductoryDetails=" + this.introductoryDetails + ')';
    }

    public PaywallModel(@Nullable ProductDetailsModel productDetailsModel2, @Nullable SubscriptionOfferDetailsModel subscriptionOfferDetailsModel2, @Nullable OneTimePurchaseOfferDetailsModel oneTimePurchaseOfferDetailsModel, @Nullable BillingDataModel billingDataModel2, @Nullable IntroductoryDetails introductoryDetails2) {
        this.productDetailsModel = productDetailsModel2;
        this.subscriptionOfferDetailsModel = subscriptionOfferDetailsModel2;
        this.oneTimePurchaseOfferDetails = oneTimePurchaseOfferDetailsModel;
        this.billingDataModel = billingDataModel2;
        this.introductoryDetails = introductoryDetails2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ PaywallModel(com.grow.common.utilities.subscription_module.data.ProductDetailsModel r5, com.grow.common.utilities.subscription_module.data.SubscriptionOfferDetailsModel r6, com.grow.common.utilities.subscription_module.data.OneTimePurchaseOfferDetailsModel r7, com.grow.common.utilities.subscription_module.data.BillingDataModel r8, com.grow.common.utilities.subscription_module.data.IntroductoryDetails r9, int r10, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r11) {
        /*
            r4 = this;
            r11 = r10 & 1
            r0 = 0
            if (r11 == 0) goto L_0x0007
            r11 = r0
            goto L_0x0008
        L_0x0007:
            r11 = r5
        L_0x0008:
            r5 = r10 & 2
            if (r5 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r6
        L_0x000f:
            r5 = r10 & 4
            if (r5 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r7
        L_0x0016:
            r5 = r10 & 8
            if (r5 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r8
        L_0x001d:
            r5 = r10 & 16
            if (r5 == 0) goto L_0x0023
            r10 = r0
            goto L_0x0024
        L_0x0023:
            r10 = r9
        L_0x0024:
            r5 = r4
            r6 = r11
            r7 = r1
            r8 = r2
            r9 = r3
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.common.utilities.subscription_module.data.PaywallModel.<init>(com.grow.common.utilities.subscription_module.data.ProductDetailsModel, com.grow.common.utilities.subscription_module.data.SubscriptionOfferDetailsModel, com.grow.common.utilities.subscription_module.data.OneTimePurchaseOfferDetailsModel, com.grow.common.utilities.subscription_module.data.BillingDataModel, com.grow.common.utilities.subscription_module.data.IntroductoryDetails, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }
}
