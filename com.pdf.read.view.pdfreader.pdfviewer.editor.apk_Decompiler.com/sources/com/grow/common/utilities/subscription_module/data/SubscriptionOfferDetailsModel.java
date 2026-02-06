package com.grow.common.utilities.subscription_module.data;

import androidx.annotation.Keep;
import java.util.ArrayList;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class SubscriptionOfferDetailsModel {
    @Nullable
    private String formattedPrice;
    @Nullable
    private Long priceAmountMicros;
    @Nullable
    private String priceCurrencyCode;
    @Nullable
    private Integer recurrenceMode;
    @Nullable
    private final String subOfferId;
    @Nullable
    private final ArrayList<String> subOfferTags;
    @Nullable
    private final String subOfferToken;
    @Nullable
    private final String subscriptionOfferDetails;

    public SubscriptionOfferDetailsModel() {
        this((String) null, (String) null, (String) null, (ArrayList) null, (String) null, (String) null, (Long) null, (Integer) null, 255, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ SubscriptionOfferDetailsModel copy$default(SubscriptionOfferDetailsModel subscriptionOfferDetailsModel, String str, String str2, String str3, ArrayList arrayList, String str4, String str5, Long l, Integer num, int i, Object obj) {
        SubscriptionOfferDetailsModel subscriptionOfferDetailsModel2 = subscriptionOfferDetailsModel;
        int i2 = i;
        return subscriptionOfferDetailsModel.copy((i2 & 1) != 0 ? subscriptionOfferDetailsModel2.subscriptionOfferDetails : str, (i2 & 2) != 0 ? subscriptionOfferDetailsModel2.subOfferToken : str2, (i2 & 4) != 0 ? subscriptionOfferDetailsModel2.subOfferId : str3, (i2 & 8) != 0 ? subscriptionOfferDetailsModel2.subOfferTags : arrayList, (i2 & 16) != 0 ? subscriptionOfferDetailsModel2.formattedPrice : str4, (i2 & 32) != 0 ? subscriptionOfferDetailsModel2.priceCurrencyCode : str5, (i2 & 64) != 0 ? subscriptionOfferDetailsModel2.priceAmountMicros : l, (i2 & 128) != 0 ? subscriptionOfferDetailsModel2.recurrenceMode : num);
    }

    @Nullable
    public final String component1() {
        return this.subscriptionOfferDetails;
    }

    @Nullable
    public final String component2() {
        return this.subOfferToken;
    }

    @Nullable
    public final String component3() {
        return this.subOfferId;
    }

    @Nullable
    public final ArrayList<String> component4() {
        return this.subOfferTags;
    }

    @Nullable
    public final String component5() {
        return this.formattedPrice;
    }

    @Nullable
    public final String component6() {
        return this.priceCurrencyCode;
    }

    @Nullable
    public final Long component7() {
        return this.priceAmountMicros;
    }

    @Nullable
    public final Integer component8() {
        return this.recurrenceMode;
    }

    @NotNull
    public final SubscriptionOfferDetailsModel copy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable ArrayList<String> arrayList, @Nullable String str4, @Nullable String str5, @Nullable Long l, @Nullable Integer num) {
        return new SubscriptionOfferDetailsModel(str, str2, str3, arrayList, str4, str5, l, num);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubscriptionOfferDetailsModel)) {
            return false;
        }
        SubscriptionOfferDetailsModel subscriptionOfferDetailsModel = (SubscriptionOfferDetailsModel) obj;
        return C8255OooO0o0.OooO0o(this.subscriptionOfferDetails, subscriptionOfferDetailsModel.subscriptionOfferDetails) && C8255OooO0o0.OooO0o(this.subOfferToken, subscriptionOfferDetailsModel.subOfferToken) && C8255OooO0o0.OooO0o(this.subOfferId, subscriptionOfferDetailsModel.subOfferId) && C8255OooO0o0.OooO0o(this.subOfferTags, subscriptionOfferDetailsModel.subOfferTags) && C8255OooO0o0.OooO0o(this.formattedPrice, subscriptionOfferDetailsModel.formattedPrice) && C8255OooO0o0.OooO0o(this.priceCurrencyCode, subscriptionOfferDetailsModel.priceCurrencyCode) && C8255OooO0o0.OooO0o(this.priceAmountMicros, subscriptionOfferDetailsModel.priceAmountMicros) && C8255OooO0o0.OooO0o(this.recurrenceMode, subscriptionOfferDetailsModel.recurrenceMode);
    }

    @Nullable
    public final String getFormattedPrice() {
        return this.formattedPrice;
    }

    @Nullable
    public final Long getPriceAmountMicros() {
        return this.priceAmountMicros;
    }

    @Nullable
    public final String getPriceCurrencyCode() {
        return this.priceCurrencyCode;
    }

    @Nullable
    public final Integer getRecurrenceMode() {
        return this.recurrenceMode;
    }

    @Nullable
    public final String getSubOfferId() {
        return this.subOfferId;
    }

    @Nullable
    public final ArrayList<String> getSubOfferTags() {
        return this.subOfferTags;
    }

    @Nullable
    public final String getSubOfferToken() {
        return this.subOfferToken;
    }

    @Nullable
    public final String getSubscriptionOfferDetails() {
        return this.subscriptionOfferDetails;
    }

    public int hashCode() {
        String str = this.subscriptionOfferDetails;
        int i = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subOfferToken;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subOfferId;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ArrayList<String> arrayList = this.subOfferTags;
        int hashCode4 = (hashCode3 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        String str4 = this.formattedPrice;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.priceCurrencyCode;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l = this.priceAmountMicros;
        int hashCode7 = (hashCode6 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.recurrenceMode;
        if (num != null) {
            i = num.hashCode();
        }
        return hashCode7 + i;
    }

    public final void setFormattedPrice(@Nullable String str) {
        this.formattedPrice = str;
    }

    public final void setPriceAmountMicros(@Nullable Long l) {
        this.priceAmountMicros = l;
    }

    public final void setPriceCurrencyCode(@Nullable String str) {
        this.priceCurrencyCode = str;
    }

    public final void setRecurrenceMode(@Nullable Integer num) {
        this.recurrenceMode = num;
    }

    @NotNull
    public String toString() {
        return "SubscriptionOfferDetailsModel(subscriptionOfferDetails=" + this.subscriptionOfferDetails + ", subOfferToken=" + this.subOfferToken + ", subOfferId=" + this.subOfferId + ", subOfferTags=" + this.subOfferTags + ", formattedPrice=" + this.formattedPrice + ", priceCurrencyCode=" + this.priceCurrencyCode + ", priceAmountMicros=" + this.priceAmountMicros + ", recurrenceMode=" + this.recurrenceMode + ')';
    }

    public SubscriptionOfferDetailsModel(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable ArrayList<String> arrayList, @Nullable String str4, @Nullable String str5, @Nullable Long l, @Nullable Integer num) {
        this.subscriptionOfferDetails = str;
        this.subOfferToken = str2;
        this.subOfferId = str3;
        this.subOfferTags = arrayList;
        this.formattedPrice = str4;
        this.priceCurrencyCode = str5;
        this.priceAmountMicros = l;
        this.recurrenceMode = num;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ SubscriptionOfferDetailsModel(java.lang.String r10, java.lang.String r11, java.lang.String r12, java.util.ArrayList r13, java.lang.String r14, java.lang.String r15, java.lang.Long r16, java.lang.Integer r17, int r18, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r19) {
        /*
            r9 = this;
            r0 = r18
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r10
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r11
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r12
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r13
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0026
        L_0x0025:
            r6 = r14
        L_0x0026:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002c
            r7 = r2
            goto L_0x002d
        L_0x002c:
            r7 = r15
        L_0x002d:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0033
            r8 = r2
            goto L_0x0035
        L_0x0033:
            r8 = r16
        L_0x0035:
            r0 = r0 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L_0x003a
            goto L_0x003c
        L_0x003a:
            r2 = r17
        L_0x003c:
            r10 = r9
            r11 = r1
            r12 = r3
            r13 = r4
            r14 = r5
            r15 = r6
            r16 = r7
            r17 = r8
            r18 = r2
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.common.utilities.subscription_module.data.SubscriptionOfferDetailsModel.<init>(java.lang.String, java.lang.String, java.lang.String, java.util.ArrayList, java.lang.String, java.lang.String, java.lang.Long, java.lang.Integer, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }
}
