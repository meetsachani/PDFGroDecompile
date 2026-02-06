package com.grow.common.utilities.subscription_module.data;

import androidx.annotation.Keep;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class OneTimePurchaseOfferDetailsModel {
    @Nullable
    private String formattedPrice;
    @Nullable
    private final String oneTimePurchaseOfferDetails;
    @Nullable
    private Long priceAmountMicros;
    @Nullable
    private String priceCurrencyCode;

    public OneTimePurchaseOfferDetailsModel() {
        this((String) null, (String) null, (String) null, (Long) null, 15, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ OneTimePurchaseOfferDetailsModel copy$default(OneTimePurchaseOfferDetailsModel oneTimePurchaseOfferDetailsModel, String str, String str2, String str3, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            str = oneTimePurchaseOfferDetailsModel.oneTimePurchaseOfferDetails;
        }
        if ((i & 2) != 0) {
            str2 = oneTimePurchaseOfferDetailsModel.formattedPrice;
        }
        if ((i & 4) != 0) {
            str3 = oneTimePurchaseOfferDetailsModel.priceCurrencyCode;
        }
        if ((i & 8) != 0) {
            l = oneTimePurchaseOfferDetailsModel.priceAmountMicros;
        }
        return oneTimePurchaseOfferDetailsModel.copy(str, str2, str3, l);
    }

    @Nullable
    public final String component1() {
        return this.oneTimePurchaseOfferDetails;
    }

    @Nullable
    public final String component2() {
        return this.formattedPrice;
    }

    @Nullable
    public final String component3() {
        return this.priceCurrencyCode;
    }

    @Nullable
    public final Long component4() {
        return this.priceAmountMicros;
    }

    @NotNull
    public final OneTimePurchaseOfferDetailsModel copy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Long l) {
        return new OneTimePurchaseOfferDetailsModel(str, str2, str3, l);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OneTimePurchaseOfferDetailsModel)) {
            return false;
        }
        OneTimePurchaseOfferDetailsModel oneTimePurchaseOfferDetailsModel = (OneTimePurchaseOfferDetailsModel) obj;
        return C8255OooO0o0.OooO0o(this.oneTimePurchaseOfferDetails, oneTimePurchaseOfferDetailsModel.oneTimePurchaseOfferDetails) && C8255OooO0o0.OooO0o(this.formattedPrice, oneTimePurchaseOfferDetailsModel.formattedPrice) && C8255OooO0o0.OooO0o(this.priceCurrencyCode, oneTimePurchaseOfferDetailsModel.priceCurrencyCode) && C8255OooO0o0.OooO0o(this.priceAmountMicros, oneTimePurchaseOfferDetailsModel.priceAmountMicros);
    }

    @Nullable
    public final String getFormattedPrice() {
        return this.formattedPrice;
    }

    @Nullable
    public final String getOneTimePurchaseOfferDetails() {
        return this.oneTimePurchaseOfferDetails;
    }

    @Nullable
    public final Long getPriceAmountMicros() {
        return this.priceAmountMicros;
    }

    @Nullable
    public final String getPriceCurrencyCode() {
        return this.priceCurrencyCode;
    }

    public int hashCode() {
        String str = this.oneTimePurchaseOfferDetails;
        int i = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.formattedPrice;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.priceCurrencyCode;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.priceAmountMicros;
        if (l != null) {
            i = l.hashCode();
        }
        return hashCode3 + i;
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

    @NotNull
    public String toString() {
        return "OneTimePurchaseOfferDetailsModel(oneTimePurchaseOfferDetails=" + this.oneTimePurchaseOfferDetails + ", formattedPrice=" + this.formattedPrice + ", priceCurrencyCode=" + this.priceCurrencyCode + ", priceAmountMicros=" + this.priceAmountMicros + ')';
    }

    public OneTimePurchaseOfferDetailsModel(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Long l) {
        this.oneTimePurchaseOfferDetails = str;
        this.formattedPrice = str2;
        this.priceCurrencyCode = str3;
        this.priceAmountMicros = l;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OneTimePurchaseOfferDetailsModel(String str, String str2, String str3, Long l, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : l);
    }
}
