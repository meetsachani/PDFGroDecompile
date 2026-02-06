package com.grow.common.utilities.subscription_module.data;

import androidx.annotation.Keep;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class ProductDetailsModel {
    @Nullable
    private final String purchaseDetails;
    @Nullable
    private final String purchaseProductDescription;
    @NotNull
    private final String purchaseProductId;
    @Nullable
    private final String purchaseProductName;
    @Nullable
    private final String purchaseProductTitle;
    @NotNull
    private final String purchaseType;
    @Nullable
    private final String subscriptionPlanId;

    public ProductDetailsModel(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        C8255OooO0o0.OooOOO0(str, "purchaseProductId");
        C8255OooO0o0.OooOOO0(str2, "purchaseType");
        this.purchaseProductId = str;
        this.purchaseType = str2;
        this.subscriptionPlanId = str3;
        this.purchaseProductTitle = str4;
        this.purchaseProductDescription = str5;
        this.purchaseProductName = str6;
        this.purchaseDetails = str7;
    }

    public static /* synthetic */ ProductDetailsModel copy$default(ProductDetailsModel productDetailsModel, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = productDetailsModel.purchaseProductId;
        }
        if ((i & 2) != 0) {
            str2 = productDetailsModel.purchaseType;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            str3 = productDetailsModel.subscriptionPlanId;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            str4 = productDetailsModel.purchaseProductTitle;
        }
        String str10 = str4;
        if ((i & 16) != 0) {
            str5 = productDetailsModel.purchaseProductDescription;
        }
        String str11 = str5;
        if ((i & 32) != 0) {
            str6 = productDetailsModel.purchaseProductName;
        }
        String str12 = str6;
        if ((i & 64) != 0) {
            str7 = productDetailsModel.purchaseDetails;
        }
        return productDetailsModel.copy(str, str8, str9, str10, str11, str12, str7);
    }

    @NotNull
    public final String component1() {
        return this.purchaseProductId;
    }

    @NotNull
    public final String component2() {
        return this.purchaseType;
    }

    @Nullable
    public final String component3() {
        return this.subscriptionPlanId;
    }

    @Nullable
    public final String component4() {
        return this.purchaseProductTitle;
    }

    @Nullable
    public final String component5() {
        return this.purchaseProductDescription;
    }

    @Nullable
    public final String component6() {
        return this.purchaseProductName;
    }

    @Nullable
    public final String component7() {
        return this.purchaseDetails;
    }

    @NotNull
    public final ProductDetailsModel copy(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        C8255OooO0o0.OooOOO0(str, "purchaseProductId");
        C8255OooO0o0.OooOOO0(str2, "purchaseType");
        return new ProductDetailsModel(str, str2, str3, str4, str5, str6, str7);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductDetailsModel)) {
            return false;
        }
        ProductDetailsModel productDetailsModel = (ProductDetailsModel) obj;
        return C8255OooO0o0.OooO0o(this.purchaseProductId, productDetailsModel.purchaseProductId) && C8255OooO0o0.OooO0o(this.purchaseType, productDetailsModel.purchaseType) && C8255OooO0o0.OooO0o(this.subscriptionPlanId, productDetailsModel.subscriptionPlanId) && C8255OooO0o0.OooO0o(this.purchaseProductTitle, productDetailsModel.purchaseProductTitle) && C8255OooO0o0.OooO0o(this.purchaseProductDescription, productDetailsModel.purchaseProductDescription) && C8255OooO0o0.OooO0o(this.purchaseProductName, productDetailsModel.purchaseProductName) && C8255OooO0o0.OooO0o(this.purchaseDetails, productDetailsModel.purchaseDetails);
    }

    @Nullable
    public final String getPurchaseDetails() {
        return this.purchaseDetails;
    }

    @Nullable
    public final String getPurchaseProductDescription() {
        return this.purchaseProductDescription;
    }

    @NotNull
    public final String getPurchaseProductId() {
        return this.purchaseProductId;
    }

    @Nullable
    public final String getPurchaseProductName() {
        return this.purchaseProductName;
    }

    @Nullable
    public final String getPurchaseProductTitle() {
        return this.purchaseProductTitle;
    }

    @NotNull
    public final String getPurchaseType() {
        return this.purchaseType;
    }

    @Nullable
    public final String getSubscriptionPlanId() {
        return this.subscriptionPlanId;
    }

    public int hashCode() {
        int HISPj7KHQ7 = OooOOO0.HISPj7KHQ7(this.purchaseProductId.hashCode() * 31, 31, this.purchaseType);
        String str = this.subscriptionPlanId;
        int i = 0;
        int hashCode = (HISPj7KHQ7 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.purchaseProductTitle;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.purchaseProductDescription;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.purchaseProductName;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.purchaseDetails;
        if (str5 != null) {
            i = str5.hashCode();
        }
        return hashCode4 + i;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("ProductDetailsModel(purchaseProductId=");
        sb.append(this.purchaseProductId);
        sb.append(", purchaseType=");
        sb.append(this.purchaseType);
        sb.append(", subscriptionPlanId=");
        sb.append(this.subscriptionPlanId);
        sb.append(", purchaseProductTitle=");
        sb.append(this.purchaseProductTitle);
        sb.append(", purchaseProductDescription=");
        sb.append(this.purchaseProductDescription);
        sb.append(", purchaseProductName=");
        sb.append(this.purchaseProductName);
        sb.append(", purchaseDetails=");
        return OooOOO0.OooO0OO(sb, this.purchaseDetails, ')');
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ProductDetailsModel(java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, int r15, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r16) {
        /*
            r7 = this;
            r0 = r15 & 2
            if (r0 == 0) goto L_0x0007
            java.lang.String r0 = "subs"
            goto L_0x0008
        L_0x0007:
            r0 = r9
        L_0x0008:
            r1 = r15 & 4
            r2 = 0
            if (r1 == 0) goto L_0x000f
            r1 = r2
            goto L_0x0010
        L_0x000f:
            r1 = r10
        L_0x0010:
            r3 = r15 & 8
            if (r3 == 0) goto L_0x0016
            r3 = r2
            goto L_0x0017
        L_0x0016:
            r3 = r11
        L_0x0017:
            r4 = r15 & 16
            if (r4 == 0) goto L_0x001d
            r4 = r2
            goto L_0x001e
        L_0x001d:
            r4 = r12
        L_0x001e:
            r5 = r15 & 32
            if (r5 == 0) goto L_0x0024
            r5 = r2
            goto L_0x0025
        L_0x0024:
            r5 = r13
        L_0x0025:
            r6 = r15 & 64
            if (r6 == 0) goto L_0x002a
            goto L_0x002b
        L_0x002a:
            r2 = r14
        L_0x002b:
            r9 = r7
            r10 = r8
            r11 = r0
            r12 = r1
            r13 = r3
            r14 = r4
            r15 = r5
            r16 = r2
            r9.<init>(r10, r11, r12, r13, r14, r15, r16)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.common.utilities.subscription_module.data.ProductDetailsModel.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }
}
