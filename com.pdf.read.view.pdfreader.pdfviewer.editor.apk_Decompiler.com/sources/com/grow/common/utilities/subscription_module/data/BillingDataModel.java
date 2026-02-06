package com.grow.common.utilities.subscription_module.data;

import androidx.annotation.Keep;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class BillingDataModel {
    @Nullable
    private Integer billingCycleCount;
    @Nullable
    private String billingPeriod;
    @Nullable
    private Float billingPeriodInDays;
    @Nullable
    private String billingPeriodOriginal;
    @Nullable
    private String billingPeriodPeriodType;
    @Nullable
    private Float pricePerDay;

    public BillingDataModel() {
        this((Integer) null, (Float) null, (String) null, (String) null, (String) null, (Float) null, 63, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ BillingDataModel copy$default(BillingDataModel billingDataModel, Integer num, Float f, String str, String str2, String str3, Float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = billingDataModel.billingCycleCount;
        }
        if ((i & 2) != 0) {
            f = billingDataModel.billingPeriodInDays;
        }
        Float f3 = f;
        if ((i & 4) != 0) {
            str = billingDataModel.billingPeriodOriginal;
        }
        String str4 = str;
        if ((i & 8) != 0) {
            str2 = billingDataModel.billingPeriod;
        }
        String str5 = str2;
        if ((i & 16) != 0) {
            str3 = billingDataModel.billingPeriodPeriodType;
        }
        String str6 = str3;
        if ((i & 32) != 0) {
            f2 = billingDataModel.pricePerDay;
        }
        return billingDataModel.copy(num, f3, str4, str5, str6, f2);
    }

    @Nullable
    public final Integer component1() {
        return this.billingCycleCount;
    }

    @Nullable
    public final Float component2() {
        return this.billingPeriodInDays;
    }

    @Nullable
    public final String component3() {
        return this.billingPeriodOriginal;
    }

    @Nullable
    public final String component4() {
        return this.billingPeriod;
    }

    @Nullable
    public final String component5() {
        return this.billingPeriodPeriodType;
    }

    @Nullable
    public final Float component6() {
        return this.pricePerDay;
    }

    @NotNull
    public final BillingDataModel copy(@Nullable Integer num, @Nullable Float f, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Float f2) {
        return new BillingDataModel(num, f, str, str2, str3, f2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BillingDataModel)) {
            return false;
        }
        BillingDataModel billingDataModel = (BillingDataModel) obj;
        return C8255OooO0o0.OooO0o(this.billingCycleCount, billingDataModel.billingCycleCount) && C8255OooO0o0.OooO0o(this.billingPeriodInDays, billingDataModel.billingPeriodInDays) && C8255OooO0o0.OooO0o(this.billingPeriodOriginal, billingDataModel.billingPeriodOriginal) && C8255OooO0o0.OooO0o(this.billingPeriod, billingDataModel.billingPeriod) && C8255OooO0o0.OooO0o(this.billingPeriodPeriodType, billingDataModel.billingPeriodPeriodType) && C8255OooO0o0.OooO0o(this.pricePerDay, billingDataModel.pricePerDay);
    }

    @Nullable
    public final Integer getBillingCycleCount() {
        return this.billingCycleCount;
    }

    @Nullable
    public final String getBillingPeriod() {
        return this.billingPeriod;
    }

    @Nullable
    public final Float getBillingPeriodInDays() {
        return this.billingPeriodInDays;
    }

    @Nullable
    public final String getBillingPeriodOriginal() {
        return this.billingPeriodOriginal;
    }

    @Nullable
    public final String getBillingPeriodPeriodType() {
        return this.billingPeriodPeriodType;
    }

    @Nullable
    public final Float getPricePerDay() {
        return this.pricePerDay;
    }

    public int hashCode() {
        Integer num = this.billingCycleCount;
        int i = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Float f = this.billingPeriodInDays;
        int hashCode2 = (hashCode + (f == null ? 0 : f.hashCode())) * 31;
        String str = this.billingPeriodOriginal;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.billingPeriod;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.billingPeriodPeriodType;
        int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Float f2 = this.pricePerDay;
        if (f2 != null) {
            i = f2.hashCode();
        }
        return hashCode5 + i;
    }

    public final void setBillingCycleCount(@Nullable Integer num) {
        this.billingCycleCount = num;
    }

    public final void setBillingPeriod(@Nullable String str) {
        this.billingPeriod = str;
    }

    public final void setBillingPeriodInDays(@Nullable Float f) {
        this.billingPeriodInDays = f;
    }

    public final void setBillingPeriodOriginal(@Nullable String str) {
        this.billingPeriodOriginal = str;
    }

    public final void setBillingPeriodPeriodType(@Nullable String str) {
        this.billingPeriodPeriodType = str;
    }

    public final void setPricePerDay(@Nullable Float f) {
        this.pricePerDay = f;
    }

    @NotNull
    public String toString() {
        return "BillingDataModel(billingCycleCount=" + this.billingCycleCount + ", billingPeriodInDays=" + this.billingPeriodInDays + ", billingPeriodOriginal=" + this.billingPeriodOriginal + ", billingPeriod=" + this.billingPeriod + ", billingPeriodPeriodType=" + this.billingPeriodPeriodType + ", pricePerDay=" + this.pricePerDay + ')';
    }

    public BillingDataModel(@Nullable Integer num, @Nullable Float f, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Float f2) {
        this.billingCycleCount = num;
        this.billingPeriodInDays = f;
        this.billingPeriodOriginal = str;
        this.billingPeriod = str2;
        this.billingPeriodPeriodType = str3;
        this.pricePerDay = f2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ BillingDataModel(java.lang.Integer r6, java.lang.Float r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.Float r11, int r12, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r13) {
        /*
            r5 = this;
            r13 = r12 & 1
            r0 = 0
            if (r13 == 0) goto L_0x0007
            r13 = r0
            goto L_0x0008
        L_0x0007:
            r13 = r6
        L_0x0008:
            r6 = r12 & 2
            if (r6 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r7
        L_0x000f:
            r6 = r12 & 4
            if (r6 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r8
        L_0x0016:
            r6 = r12 & 8
            if (r6 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r9
        L_0x001d:
            r6 = r12 & 16
            if (r6 == 0) goto L_0x0023
            r4 = r0
            goto L_0x0024
        L_0x0023:
            r4 = r10
        L_0x0024:
            r6 = r12 & 32
            if (r6 == 0) goto L_0x002a
            r12 = r0
            goto L_0x002b
        L_0x002a:
            r12 = r11
        L_0x002b:
            r6 = r5
            r7 = r13
            r8 = r1
            r9 = r2
            r10 = r3
            r11 = r4
            r6.<init>(r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.common.utilities.subscription_module.data.BillingDataModel.<init>(java.lang.Integer, java.lang.Float, java.lang.String, java.lang.String, java.lang.String, java.lang.Float, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }
}
