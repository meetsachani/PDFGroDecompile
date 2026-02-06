package com.grow.common.utilities.subscription_module.data;

import androidx.annotation.Keep;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class IntroductoryDetails {
    @Nullable
    private Integer billingCycleCount;
    @Nullable
    private String billingPeriodOriginal;
    @Nullable
    private String formattedPrice;
    @Nullable
    private Float freeTrialInDays;
    @Nullable
    private String freeTrialPeriod;
    @Nullable
    private Boolean isIntroductoryOfferAvailable;
    @Nullable
    private Long priceAmountMicros;
    @Nullable
    private String priceCurrencyCode;
    @Nullable
    private Float pricePerDay;
    @Nullable
    private Integer recurrenceMode;
    @Nullable
    private String trialPeriodType;

    public IntroductoryDetails() {
        this((String) null, (Boolean) null, (String) null, (String) null, (Long) null, (Integer) null, (Integer) null, (String) null, (Float) null, (Float) null, (String) null, 2047, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ IntroductoryDetails copy$default(IntroductoryDetails introductoryDetails, String str, Boolean bool, String str2, String str3, Long l, Integer num, Integer num2, String str4, Float f, Float f2, String str5, int i, Object obj) {
        IntroductoryDetails introductoryDetails2 = introductoryDetails;
        int i2 = i;
        return introductoryDetails.copy((i2 & 1) != 0 ? introductoryDetails2.formattedPrice : str, (i2 & 2) != 0 ? introductoryDetails2.isIntroductoryOfferAvailable : bool, (i2 & 4) != 0 ? introductoryDetails2.priceCurrencyCode : str2, (i2 & 8) != 0 ? introductoryDetails2.billingPeriodOriginal : str3, (i2 & 16) != 0 ? introductoryDetails2.priceAmountMicros : l, (i2 & 32) != 0 ? introductoryDetails2.recurrenceMode : num, (i2 & 64) != 0 ? introductoryDetails2.billingCycleCount : num2, (i2 & 128) != 0 ? introductoryDetails2.freeTrialPeriod : str4, (i2 & 256) != 0 ? introductoryDetails2.freeTrialInDays : f, (i2 & 512) != 0 ? introductoryDetails2.pricePerDay : f2, (i2 & 1024) != 0 ? introductoryDetails2.trialPeriodType : str5);
    }

    @Nullable
    public final String component1() {
        return this.formattedPrice;
    }

    @Nullable
    public final Float component10() {
        return this.pricePerDay;
    }

    @Nullable
    public final String component11() {
        return this.trialPeriodType;
    }

    @Nullable
    public final Boolean component2() {
        return this.isIntroductoryOfferAvailable;
    }

    @Nullable
    public final String component3() {
        return this.priceCurrencyCode;
    }

    @Nullable
    public final String component4() {
        return this.billingPeriodOriginal;
    }

    @Nullable
    public final Long component5() {
        return this.priceAmountMicros;
    }

    @Nullable
    public final Integer component6() {
        return this.recurrenceMode;
    }

    @Nullable
    public final Integer component7() {
        return this.billingCycleCount;
    }

    @Nullable
    public final String component8() {
        return this.freeTrialPeriod;
    }

    @Nullable
    public final Float component9() {
        return this.freeTrialInDays;
    }

    @NotNull
    public final IntroductoryDetails copy(@Nullable String str, @Nullable Boolean bool, @Nullable String str2, @Nullable String str3, @Nullable Long l, @Nullable Integer num, @Nullable Integer num2, @Nullable String str4, @Nullable Float f, @Nullable Float f2, @Nullable String str5) {
        return new IntroductoryDetails(str, bool, str2, str3, l, num, num2, str4, f, f2, str5);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IntroductoryDetails)) {
            return false;
        }
        IntroductoryDetails introductoryDetails = (IntroductoryDetails) obj;
        return C8255OooO0o0.OooO0o(this.formattedPrice, introductoryDetails.formattedPrice) && C8255OooO0o0.OooO0o(this.isIntroductoryOfferAvailable, introductoryDetails.isIntroductoryOfferAvailable) && C8255OooO0o0.OooO0o(this.priceCurrencyCode, introductoryDetails.priceCurrencyCode) && C8255OooO0o0.OooO0o(this.billingPeriodOriginal, introductoryDetails.billingPeriodOriginal) && C8255OooO0o0.OooO0o(this.priceAmountMicros, introductoryDetails.priceAmountMicros) && C8255OooO0o0.OooO0o(this.recurrenceMode, introductoryDetails.recurrenceMode) && C8255OooO0o0.OooO0o(this.billingCycleCount, introductoryDetails.billingCycleCount) && C8255OooO0o0.OooO0o(this.freeTrialPeriod, introductoryDetails.freeTrialPeriod) && C8255OooO0o0.OooO0o(this.freeTrialInDays, introductoryDetails.freeTrialInDays) && C8255OooO0o0.OooO0o(this.pricePerDay, introductoryDetails.pricePerDay) && C8255OooO0o0.OooO0o(this.trialPeriodType, introductoryDetails.trialPeriodType);
    }

    @Nullable
    public final Integer getBillingCycleCount() {
        return this.billingCycleCount;
    }

    @Nullable
    public final String getBillingPeriodOriginal() {
        return this.billingPeriodOriginal;
    }

    @Nullable
    public final String getFormattedPrice() {
        return this.formattedPrice;
    }

    @Nullable
    public final Float getFreeTrialInDays() {
        return this.freeTrialInDays;
    }

    @Nullable
    public final String getFreeTrialPeriod() {
        return this.freeTrialPeriod;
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
    public final Float getPricePerDay() {
        return this.pricePerDay;
    }

    @Nullable
    public final Integer getRecurrenceMode() {
        return this.recurrenceMode;
    }

    @Nullable
    public final String getTrialPeriodType() {
        return this.trialPeriodType;
    }

    public int hashCode() {
        String str = this.formattedPrice;
        int i = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isIntroductoryOfferAvailable;
        int hashCode2 = (hashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.priceCurrencyCode;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.billingPeriodOriginal;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.priceAmountMicros;
        int hashCode5 = (hashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.recurrenceMode;
        int hashCode6 = (hashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.billingCycleCount;
        int hashCode7 = (hashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.freeTrialPeriod;
        int hashCode8 = (hashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Float f = this.freeTrialInDays;
        int hashCode9 = (hashCode8 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.pricePerDay;
        int hashCode10 = (hashCode9 + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str5 = this.trialPeriodType;
        if (str5 != null) {
            i = str5.hashCode();
        }
        return hashCode10 + i;
    }

    @Nullable
    public final Boolean isIntroductoryOfferAvailable() {
        return this.isIntroductoryOfferAvailable;
    }

    public final void setBillingCycleCount(@Nullable Integer num) {
        this.billingCycleCount = num;
    }

    public final void setBillingPeriodOriginal(@Nullable String str) {
        this.billingPeriodOriginal = str;
    }

    public final void setFormattedPrice(@Nullable String str) {
        this.formattedPrice = str;
    }

    public final void setFreeTrialInDays(@Nullable Float f) {
        this.freeTrialInDays = f;
    }

    public final void setFreeTrialPeriod(@Nullable String str) {
        this.freeTrialPeriod = str;
    }

    public final void setIntroductoryOfferAvailable(@Nullable Boolean bool) {
        this.isIntroductoryOfferAvailable = bool;
    }

    public final void setPriceAmountMicros(@Nullable Long l) {
        this.priceAmountMicros = l;
    }

    public final void setPriceCurrencyCode(@Nullable String str) {
        this.priceCurrencyCode = str;
    }

    public final void setPricePerDay(@Nullable Float f) {
        this.pricePerDay = f;
    }

    public final void setRecurrenceMode(@Nullable Integer num) {
        this.recurrenceMode = num;
    }

    public final void setTrialPeriodType(@Nullable String str) {
        this.trialPeriodType = str;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("IntroductoryDetails(formattedPrice=");
        sb.append(this.formattedPrice);
        sb.append(", isIntroductoryOfferAvailable=");
        sb.append(this.isIntroductoryOfferAvailable);
        sb.append(", priceCurrencyCode=");
        sb.append(this.priceCurrencyCode);
        sb.append(", billingPeriodOriginal=");
        sb.append(this.billingPeriodOriginal);
        sb.append(", priceAmountMicros=");
        sb.append(this.priceAmountMicros);
        sb.append(", recurrenceMode=");
        sb.append(this.recurrenceMode);
        sb.append(", billingCycleCount=");
        sb.append(this.billingCycleCount);
        sb.append(", freeTrialPeriod=");
        sb.append(this.freeTrialPeriod);
        sb.append(", freeTrialInDays=");
        sb.append(this.freeTrialInDays);
        sb.append(", pricePerDay=");
        sb.append(this.pricePerDay);
        sb.append(", trialPeriodType=");
        return OooOOO0.OooO0OO(sb, this.trialPeriodType, ')');
    }

    public IntroductoryDetails(@Nullable String str, @Nullable Boolean bool, @Nullable String str2, @Nullable String str3, @Nullable Long l, @Nullable Integer num, @Nullable Integer num2, @Nullable String str4, @Nullable Float f, @Nullable Float f2, @Nullable String str5) {
        this.formattedPrice = str;
        this.isIntroductoryOfferAvailable = bool;
        this.priceCurrencyCode = str2;
        this.billingPeriodOriginal = str3;
        this.priceAmountMicros = l;
        this.recurrenceMode = num;
        this.billingCycleCount = num2;
        this.freeTrialPeriod = str4;
        this.freeTrialInDays = f;
        this.pricePerDay = f2;
        this.trialPeriodType = str5;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ IntroductoryDetails(java.lang.String r13, java.lang.Boolean r14, java.lang.String r15, java.lang.String r16, java.lang.Long r17, java.lang.Integer r18, java.lang.Integer r19, java.lang.String r20, java.lang.Float r21, java.lang.Float r22, java.lang.String r23, int r24, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r25) {
        /*
            r12 = this;
            r0 = r24
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r13
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r14
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r15
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x0020
        L_0x001e:
            r5 = r16
        L_0x0020:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0026
            r6 = r2
            goto L_0x0028
        L_0x0026:
            r6 = r17
        L_0x0028:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002e
            r7 = r2
            goto L_0x0030
        L_0x002e:
            r7 = r18
        L_0x0030:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0036
            r8 = r2
            goto L_0x0038
        L_0x0036:
            r8 = r19
        L_0x0038:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x003e
            r9 = r2
            goto L_0x0040
        L_0x003e:
            r9 = r20
        L_0x0040:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0046
            r10 = r2
            goto L_0x0048
        L_0x0046:
            r10 = r21
        L_0x0048:
            r11 = r0 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L_0x004e
            r11 = r2
            goto L_0x0050
        L_0x004e:
            r11 = r22
        L_0x0050:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L_0x0055
            goto L_0x0057
        L_0x0055:
            r2 = r23
        L_0x0057:
            r13 = r12
            r14 = r1
            r15 = r3
            r16 = r4
            r17 = r5
            r18 = r6
            r19 = r7
            r20 = r8
            r21 = r9
            r22 = r10
            r23 = r11
            r24 = r2
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.common.utilities.subscription_module.data.IntroductoryDetails.<init>(java.lang.String, java.lang.Boolean, java.lang.String, java.lang.String, java.lang.Long, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.Float, java.lang.Float, java.lang.String, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }
}
