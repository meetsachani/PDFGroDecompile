package com.grow.common.utilities.subscription_module.model;

import androidx.annotation.Keep;
import com.artifex.mupdf.fitz.PDFWidget;
import com.google.gson.annotations.SerializedName;
import com.grow.common.utilities.subscription_module.data.BillingDataModel;
import com.grow.common.utilities.subscription_module.data.IntroductoryDetails;
import com.grow.common.utilities.subscription_module.data.OneTimePurchaseOfferDetailsModel;
import com.grow.common.utilities.subscription_module.data.PaywallModel;
import com.grow.common.utilities.subscription_module.data.ProductDetailsModel;
import com.grow.common.utilities.subscription_module.data.SubscriptionOfferDetailsModel;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class PaywallAllDataModel {
    @NotNull
    private final PaywallModel paywallDataModel;
    @NotNull
    private final PaywallDetailsModel paywallDetailsModel;

    @Keep
    public static final class PaywallDetailsModel {
        @SerializedName("main_paywall")
        @NotNull
        private final MainPaywall mainPaywall;
        @SerializedName("onboarding_paywall")
        @NotNull
        private final OnboardingPaywall onboardingPaywall;
        @SerializedName("sub_paywall")
        @NotNull
        private final SubPaywall subPaywall;

        @Keep
        public static final class MainPaywall {
            @SerializedName("close_timeout")
            private final int closeTimeout;
            @SerializedName("paywall_plan_details")
            @NotNull
            private final PaywallPlanDetails paywallPlanDetails;
            @SerializedName("privacy_policy_url")
            @NotNull
            private final String privacyPolicyUrl;
            @SerializedName("terms_url")
            @NotNull
            private final String termsUrl;

            @Keep
            public static final class PaywallPlanDetails {
                @SerializedName("key")
                @NotNull
                private final String key;
                @SerializedName("paywall_offer")
                @NotNull
                private final PaywallOfferItem paywallOffer;

                @Keep
                public static final class PaywallOfferItem {
                    @SerializedName("base_plan")
                    @NotNull
                    private final String basePlan;
                    @SerializedName("paywall_desc")
                    @NotNull
                    private final String paywallDesc;
                    @SerializedName("paywall_trial_desc")
                    @NotNull
                    private final String paywallTrialDesc;

                    public PaywallOfferItem() {
                        this((String) null, (String) null, (String) null, 7, (C8263OyIbF7L6XB) null);
                    }

                    public static /* synthetic */ PaywallOfferItem copy$default(PaywallOfferItem paywallOfferItem, String str, String str2, String str3, int i, Object obj) {
                        if ((i & 1) != 0) {
                            str = paywallOfferItem.paywallDesc;
                        }
                        if ((i & 2) != 0) {
                            str2 = paywallOfferItem.paywallTrialDesc;
                        }
                        if ((i & 4) != 0) {
                            str3 = paywallOfferItem.basePlan;
                        }
                        return paywallOfferItem.copy(str, str2, str3);
                    }

                    @NotNull
                    public final String component1() {
                        return this.paywallDesc;
                    }

                    @NotNull
                    public final String component2() {
                        return this.paywallTrialDesc;
                    }

                    @NotNull
                    public final String component3() {
                        return this.basePlan;
                    }

                    @NotNull
                    public final PaywallOfferItem copy(@NotNull String str, @NotNull String str2, @NotNull String str3) {
                        C8255OooO0o0.OooOOO0(str, "paywallDesc");
                        C8255OooO0o0.OooOOO0(str2, "paywallTrialDesc");
                        C8255OooO0o0.OooOOO0(str3, "basePlan");
                        return new PaywallOfferItem(str, str2, str3);
                    }

                    public boolean equals(@Nullable Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof PaywallOfferItem)) {
                            return false;
                        }
                        PaywallOfferItem paywallOfferItem = (PaywallOfferItem) obj;
                        return C8255OooO0o0.OooO0o(this.paywallDesc, paywallOfferItem.paywallDesc) && C8255OooO0o0.OooO0o(this.paywallTrialDesc, paywallOfferItem.paywallTrialDesc) && C8255OooO0o0.OooO0o(this.basePlan, paywallOfferItem.basePlan);
                    }

                    @NotNull
                    public final String getBasePlan() {
                        return this.basePlan;
                    }

                    @NotNull
                    public final String getPaywallDesc() {
                        return this.paywallDesc;
                    }

                    @NotNull
                    public final String getPaywallTrialDesc() {
                        return this.paywallTrialDesc;
                    }

                    public int hashCode() {
                        return this.basePlan.hashCode() + OooOOO0.HISPj7KHQ7(this.paywallDesc.hashCode() * 31, 31, this.paywallTrialDesc);
                    }

                    @NotNull
                    public String toString() {
                        StringBuilder sb = new StringBuilder("PaywallOfferItem(paywallDesc=");
                        sb.append(this.paywallDesc);
                        sb.append(", paywallTrialDesc=");
                        sb.append(this.paywallTrialDesc);
                        sb.append(", basePlan=");
                        return OooOOO0.OooO0OO(sb, this.basePlan, ')');
                    }

                    public PaywallOfferItem(@NotNull String str, @NotNull String str2, @NotNull String str3) {
                        C8255OooO0o0.OooOOO0(str, "paywallDesc");
                        C8255OooO0o0.OooOOO0(str2, "paywallTrialDesc");
                        C8255OooO0o0.OooOOO0(str3, "basePlan");
                        this.paywallDesc = str;
                        this.paywallTrialDesc = str2;
                        this.basePlan = str3;
                    }

                    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
                    public /* synthetic */ PaywallOfferItem(String str, String str2, String str3, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
                        this((i & 1) != 0 ? "Continues at $" : str, (i & 2) != 0 ? "Free % trial, then $" : str2, (i & 4) != 0 ? "p1m" : str3);
                    }
                }

                public PaywallPlanDetails() {
                    this((PaywallOfferItem) null, (String) null, 3, (C8263OyIbF7L6XB) null);
                }

                public static /* synthetic */ PaywallPlanDetails copy$default(PaywallPlanDetails paywallPlanDetails, PaywallOfferItem paywallOfferItem, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        paywallOfferItem = paywallPlanDetails.paywallOffer;
                    }
                    if ((i & 2) != 0) {
                        str = paywallPlanDetails.key;
                    }
                    return paywallPlanDetails.copy(paywallOfferItem, str);
                }

                @NotNull
                public final PaywallOfferItem component1() {
                    return this.paywallOffer;
                }

                @NotNull
                public final String component2() {
                    return this.key;
                }

                @NotNull
                public final PaywallPlanDetails copy(@NotNull PaywallOfferItem paywallOfferItem, @NotNull String str) {
                    C8255OooO0o0.OooOOO0(paywallOfferItem, "paywallOffer");
                    C8255OooO0o0.OooOOO0(str, "key");
                    return new PaywallPlanDetails(paywallOfferItem, str);
                }

                public boolean equals(@Nullable Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof PaywallPlanDetails)) {
                        return false;
                    }
                    PaywallPlanDetails paywallPlanDetails = (PaywallPlanDetails) obj;
                    return C8255OooO0o0.OooO0o(this.paywallOffer, paywallPlanDetails.paywallOffer) && C8255OooO0o0.OooO0o(this.key, paywallPlanDetails.key);
                }

                @NotNull
                public final String getKey() {
                    return this.key;
                }

                @NotNull
                public final PaywallOfferItem getPaywallOffer() {
                    return this.paywallOffer;
                }

                public int hashCode() {
                    return this.key.hashCode() + (this.paywallOffer.hashCode() * 31);
                }

                @NotNull
                public String toString() {
                    StringBuilder sb = new StringBuilder("PaywallPlanDetails(paywallOffer=");
                    sb.append(this.paywallOffer);
                    sb.append(", key=");
                    return OooOOO0.OooO0OO(sb, this.key, ')');
                }

                public PaywallPlanDetails(@NotNull PaywallOfferItem paywallOfferItem, @NotNull String str) {
                    C8255OooO0o0.OooOOO0(paywallOfferItem, "paywallOffer");
                    C8255OooO0o0.OooOOO0(str, "key");
                    this.paywallOffer = paywallOfferItem;
                    this.key = str;
                }

                /* JADX INFO: this call moved to the top of the method (can break code semantics) */
                public /* synthetic */ PaywallPlanDetails(PaywallOfferItem paywallOfferItem, String str, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
                    this((i & 1) != 0 ? new PaywallOfferItem((String) null, (String) null, (String) null, 7, (C8263OyIbF7L6XB) null) : paywallOfferItem, (i & 2) != 0 ? "pdf_premium" : str);
                }
            }

            public MainPaywall() {
                this(0, (String) null, (String) null, (PaywallPlanDetails) null, 15, (C8263OyIbF7L6XB) null);
            }

            public static /* synthetic */ MainPaywall copy$default(MainPaywall mainPaywall, int i, String str, String str2, PaywallPlanDetails paywallPlanDetails2, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = mainPaywall.closeTimeout;
                }
                if ((i2 & 2) != 0) {
                    str = mainPaywall.privacyPolicyUrl;
                }
                if ((i2 & 4) != 0) {
                    str2 = mainPaywall.termsUrl;
                }
                if ((i2 & 8) != 0) {
                    paywallPlanDetails2 = mainPaywall.paywallPlanDetails;
                }
                return mainPaywall.copy(i, str, str2, paywallPlanDetails2);
            }

            public final int component1() {
                return this.closeTimeout;
            }

            @NotNull
            public final String component2() {
                return this.privacyPolicyUrl;
            }

            @NotNull
            public final String component3() {
                return this.termsUrl;
            }

            @NotNull
            public final PaywallPlanDetails component4() {
                return this.paywallPlanDetails;
            }

            @NotNull
            public final MainPaywall copy(int i, @NotNull String str, @NotNull String str2, @NotNull PaywallPlanDetails paywallPlanDetails2) {
                C8255OooO0o0.OooOOO0(str, "privacyPolicyUrl");
                C8255OooO0o0.OooOOO0(str2, "termsUrl");
                C8255OooO0o0.OooOOO0(paywallPlanDetails2, "paywallPlanDetails");
                return new MainPaywall(i, str, str2, paywallPlanDetails2);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof MainPaywall)) {
                    return false;
                }
                MainPaywall mainPaywall = (MainPaywall) obj;
                return this.closeTimeout == mainPaywall.closeTimeout && C8255OooO0o0.OooO0o(this.privacyPolicyUrl, mainPaywall.privacyPolicyUrl) && C8255OooO0o0.OooO0o(this.termsUrl, mainPaywall.termsUrl) && C8255OooO0o0.OooO0o(this.paywallPlanDetails, mainPaywall.paywallPlanDetails);
            }

            public final int getCloseTimeout() {
                return this.closeTimeout;
            }

            @NotNull
            public final PaywallPlanDetails getPaywallPlanDetails() {
                return this.paywallPlanDetails;
            }

            @NotNull
            public final String getPrivacyPolicyUrl() {
                return this.privacyPolicyUrl;
            }

            @NotNull
            public final String getTermsUrl() {
                return this.termsUrl;
            }

            public int hashCode() {
                return this.paywallPlanDetails.hashCode() + OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(Integer.hashCode(this.closeTimeout) * 31, 31, this.privacyPolicyUrl), 31, this.termsUrl);
            }

            @NotNull
            public String toString() {
                return "MainPaywall(closeTimeout=" + this.closeTimeout + ", privacyPolicyUrl=" + this.privacyPolicyUrl + ", termsUrl=" + this.termsUrl + ", paywallPlanDetails=" + this.paywallPlanDetails + ')';
            }

            public MainPaywall(int i, @NotNull String str, @NotNull String str2, @NotNull PaywallPlanDetails paywallPlanDetails2) {
                C8255OooO0o0.OooOOO0(str, "privacyPolicyUrl");
                C8255OooO0o0.OooOOO0(str2, "termsUrl");
                C8255OooO0o0.OooOOO0(paywallPlanDetails2, "paywallPlanDetails");
                this.closeTimeout = i;
                this.privacyPolicyUrl = str;
                this.termsUrl = str2;
                this.paywallPlanDetails = paywallPlanDetails2;
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ MainPaywall(int i, String str, String str2, PaywallPlanDetails paywallPlanDetails2, int i2, C8263OyIbF7L6XB oyIbF7L6XB) {
                this((i2 & 1) != 0 ? 1 : i, (i2 & 2) != 0 ? "https://appspecials.blogspot.com/2018/04/at-app-specials-we-recognize-that.html" : str, (i2 & 4) != 0 ? "https://appspecials.blogspot.com/2023/08/apps-specials-terms-conditions.html" : str2, (i2 & 8) != 0 ? new PaywallPlanDetails((PaywallPlanDetails.PaywallOfferItem) null, (String) null, 3, (C8263OyIbF7L6XB) null) : paywallPlanDetails2);
            }
        }

        @Keep
        public static final class OnboardingPaywall {
            @SerializedName("base_plan")
            @NotNull
            private final String basePlan;
            @SerializedName("key")
            @NotNull
            private final String key;

            public OnboardingPaywall() {
                this((String) null, (String) null, 3, (C8263OyIbF7L6XB) null);
            }

            public static /* synthetic */ OnboardingPaywall copy$default(OnboardingPaywall onboardingPaywall, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = onboardingPaywall.key;
                }
                if ((i & 2) != 0) {
                    str2 = onboardingPaywall.basePlan;
                }
                return onboardingPaywall.copy(str, str2);
            }

            @NotNull
            public final String component1() {
                return this.key;
            }

            @NotNull
            public final String component2() {
                return this.basePlan;
            }

            @NotNull
            public final OnboardingPaywall copy(@NotNull String str, @NotNull String str2) {
                C8255OooO0o0.OooOOO0(str, "key");
                C8255OooO0o0.OooOOO0(str2, "basePlan");
                return new OnboardingPaywall(str, str2);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof OnboardingPaywall)) {
                    return false;
                }
                OnboardingPaywall onboardingPaywall = (OnboardingPaywall) obj;
                return C8255OooO0o0.OooO0o(this.key, onboardingPaywall.key) && C8255OooO0o0.OooO0o(this.basePlan, onboardingPaywall.basePlan);
            }

            @NotNull
            public final String getBasePlan() {
                return this.basePlan;
            }

            @NotNull
            public final String getKey() {
                return this.key;
            }

            public int hashCode() {
                return this.basePlan.hashCode() + (this.key.hashCode() * 31);
            }

            @NotNull
            public String toString() {
                StringBuilder sb = new StringBuilder("OnboardingPaywall(key=");
                sb.append(this.key);
                sb.append(", basePlan=");
                return OooOOO0.OooO0OO(sb, this.basePlan, ')');
            }

            public OnboardingPaywall(@NotNull String str, @NotNull String str2) {
                C8255OooO0o0.OooOOO0(str, "key");
                C8255OooO0o0.OooOOO0(str2, "basePlan");
                this.key = str;
                this.basePlan = str2;
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ OnboardingPaywall(String str, String str2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
                this((i & 1) != 0 ? "pdf_premium" : str, (i & 2) != 0 ? "p1m" : str2);
            }
        }

        @Keep
        public static final class SubPaywall {
            @SerializedName("base_plan")
            @NotNull
            private final String basePlan;
            @SerializedName("close_timeout")
            private final int closeTimeout;
            @SerializedName("key")
            @NotNull
            private final String key;
            @SerializedName("lifetime_plan_text")
            @NotNull
            private final String lifetimePlanText;
            @SerializedName("main_bg")
            @NotNull
            private final String mainBg;
            @SerializedName("main_bg_color")
            @NotNull
            private final String mainBgColor;
            @SerializedName("off_text_color")
            @NotNull
            private final String offTextColor;
            @SerializedName("offer_percentage_text")
            @NotNull
            private final String offerPercentageText;
            @SerializedName("offer_text_color")
            @NotNull
            private final String offerTextColor;
            @SerializedName("paywall_button_color")
            @NotNull
            private final String paywallButtonColor;
            @SerializedName("paywall_button_txt")
            @NotNull
            private final String paywallButtonTxt;
            @SerializedName("paywall_button_txt_color")
            @NotNull
            private final String paywallButtonTxtColor;
            @SerializedName("price_text_color")
            @NotNull
            private final String priceTextColor;
            @SerializedName("sub_text")
            @NotNull
            private final String subText;
            @SerializedName("sub_text_color")
            @NotNull
            private final String subTextColor;
            @SerializedName("sub_text_visibility")
            @NotNull
            private final String subTextVisibility;
            @SerializedName("title_text")
            @NotNull
            private final String titleText;
            @SerializedName("title_text_color")
            @NotNull
            private final String titleTextColor;
            @SerializedName("title_text_visibility")
            @NotNull
            private final String titleTextVisibility;
            @SerializedName("want_to_show_sub_paywall")
            @NotNull
            private final String wantToShowSubPaywall;

            public SubPaywall() {
                this((String) null, (String) null, (String) null, (String) null, 0, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 1048575, (C8263OyIbF7L6XB) null);
            }

            public static /* synthetic */ SubPaywall copy$default(SubPaywall subPaywall, String str, String str2, String str3, String str4, int i, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, int i2, Object obj) {
                SubPaywall subPaywall2 = subPaywall;
                int i3 = i2;
                return subPaywall.copy((i3 & 1) != 0 ? subPaywall2.wantToShowSubPaywall : str, (i3 & 2) != 0 ? subPaywall2.key : str2, (i3 & 4) != 0 ? subPaywall2.basePlan : str3, (i3 & 8) != 0 ? subPaywall2.lifetimePlanText : str4, (i3 & 16) != 0 ? subPaywall2.closeTimeout : i, (i3 & 32) != 0 ? subPaywall2.mainBg : str5, (i3 & 64) != 0 ? subPaywall2.mainBgColor : str6, (i3 & 128) != 0 ? subPaywall2.titleText : str7, (i3 & 256) != 0 ? subPaywall2.titleTextColor : str8, (i3 & 512) != 0 ? subPaywall2.titleTextVisibility : str9, (i3 & 1024) != 0 ? subPaywall2.offerPercentageText : str10, (i3 & 2048) != 0 ? subPaywall2.offerTextColor : str11, (i3 & 4096) != 0 ? subPaywall2.subText : str12, (i3 & 8192) != 0 ? subPaywall2.subTextColor : str13, (i3 & 16384) != 0 ? subPaywall2.subTextVisibility : str14, (i3 & 32768) != 0 ? subPaywall2.offTextColor : str15, (i3 & 65536) != 0 ? subPaywall2.priceTextColor : str16, (i3 & 131072) != 0 ? subPaywall2.paywallButtonTxt : str17, (i3 & 262144) != 0 ? subPaywall2.paywallButtonColor : str18, (i3 & PDFWidget.PDF_CH_FIELD_IS_SORT) != 0 ? subPaywall2.paywallButtonTxtColor : str19);
            }

            @NotNull
            public final String component1() {
                return this.wantToShowSubPaywall;
            }

            @NotNull
            public final String component10() {
                return this.titleTextVisibility;
            }

            @NotNull
            public final String component11() {
                return this.offerPercentageText;
            }

            @NotNull
            public final String component12() {
                return this.offerTextColor;
            }

            @NotNull
            public final String component13() {
                return this.subText;
            }

            @NotNull
            public final String component14() {
                return this.subTextColor;
            }

            @NotNull
            public final String component15() {
                return this.subTextVisibility;
            }

            @NotNull
            public final String component16() {
                return this.offTextColor;
            }

            @NotNull
            public final String component17() {
                return this.priceTextColor;
            }

            @NotNull
            public final String component18() {
                return this.paywallButtonTxt;
            }

            @NotNull
            public final String component19() {
                return this.paywallButtonColor;
            }

            @NotNull
            public final String component2() {
                return this.key;
            }

            @NotNull
            public final String component20() {
                return this.paywallButtonTxtColor;
            }

            @NotNull
            public final String component3() {
                return this.basePlan;
            }

            @NotNull
            public final String component4() {
                return this.lifetimePlanText;
            }

            public final int component5() {
                return this.closeTimeout;
            }

            @NotNull
            public final String component6() {
                return this.mainBg;
            }

            @NotNull
            public final String component7() {
                return this.mainBgColor;
            }

            @NotNull
            public final String component8() {
                return this.titleText;
            }

            @NotNull
            public final String component9() {
                return this.titleTextColor;
            }

            @NotNull
            public final SubPaywall copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, @NotNull String str13, @NotNull String str14, @NotNull String str15, @NotNull String str16, @NotNull String str17, @NotNull String str18, @NotNull String str19) {
                String str20 = str;
                C8255OooO0o0.OooOOO0(str20, "wantToShowSubPaywall");
                C8255OooO0o0.OooOOO0(str2, "key");
                C8255OooO0o0.OooOOO0(str3, "basePlan");
                C8255OooO0o0.OooOOO0(str4, "lifetimePlanText");
                C8255OooO0o0.OooOOO0(str5, "mainBg");
                C8255OooO0o0.OooOOO0(str6, "mainBgColor");
                C8255OooO0o0.OooOOO0(str7, "titleText");
                C8255OooO0o0.OooOOO0(str8, "titleTextColor");
                C8255OooO0o0.OooOOO0(str9, "titleTextVisibility");
                C8255OooO0o0.OooOOO0(str10, "offerPercentageText");
                C8255OooO0o0.OooOOO0(str11, "offerTextColor");
                C8255OooO0o0.OooOOO0(str12, "subText");
                C8255OooO0o0.OooOOO0(str13, "subTextColor");
                C8255OooO0o0.OooOOO0(str14, "subTextVisibility");
                C8255OooO0o0.OooOOO0(str15, "offTextColor");
                C8255OooO0o0.OooOOO0(str16, "priceTextColor");
                C8255OooO0o0.OooOOO0(str17, "paywallButtonTxt");
                C8255OooO0o0.OooOOO0(str18, "paywallButtonColor");
                C8255OooO0o0.OooOOO0(str19, "paywallButtonTxtColor");
                return new SubPaywall(str20, str2, str3, str4, i, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SubPaywall)) {
                    return false;
                }
                SubPaywall subPaywall = (SubPaywall) obj;
                return C8255OooO0o0.OooO0o(this.wantToShowSubPaywall, subPaywall.wantToShowSubPaywall) && C8255OooO0o0.OooO0o(this.key, subPaywall.key) && C8255OooO0o0.OooO0o(this.basePlan, subPaywall.basePlan) && C8255OooO0o0.OooO0o(this.lifetimePlanText, subPaywall.lifetimePlanText) && this.closeTimeout == subPaywall.closeTimeout && C8255OooO0o0.OooO0o(this.mainBg, subPaywall.mainBg) && C8255OooO0o0.OooO0o(this.mainBgColor, subPaywall.mainBgColor) && C8255OooO0o0.OooO0o(this.titleText, subPaywall.titleText) && C8255OooO0o0.OooO0o(this.titleTextColor, subPaywall.titleTextColor) && C8255OooO0o0.OooO0o(this.titleTextVisibility, subPaywall.titleTextVisibility) && C8255OooO0o0.OooO0o(this.offerPercentageText, subPaywall.offerPercentageText) && C8255OooO0o0.OooO0o(this.offerTextColor, subPaywall.offerTextColor) && C8255OooO0o0.OooO0o(this.subText, subPaywall.subText) && C8255OooO0o0.OooO0o(this.subTextColor, subPaywall.subTextColor) && C8255OooO0o0.OooO0o(this.subTextVisibility, subPaywall.subTextVisibility) && C8255OooO0o0.OooO0o(this.offTextColor, subPaywall.offTextColor) && C8255OooO0o0.OooO0o(this.priceTextColor, subPaywall.priceTextColor) && C8255OooO0o0.OooO0o(this.paywallButtonTxt, subPaywall.paywallButtonTxt) && C8255OooO0o0.OooO0o(this.paywallButtonColor, subPaywall.paywallButtonColor) && C8255OooO0o0.OooO0o(this.paywallButtonTxtColor, subPaywall.paywallButtonTxtColor);
            }

            @NotNull
            public final String getBasePlan() {
                return this.basePlan;
            }

            public final int getCloseTimeout() {
                return this.closeTimeout;
            }

            @NotNull
            public final String getKey() {
                return this.key;
            }

            @NotNull
            public final String getLifetimePlanText() {
                return this.lifetimePlanText;
            }

            @NotNull
            public final String getMainBg() {
                return this.mainBg;
            }

            @NotNull
            public final String getMainBgColor() {
                return this.mainBgColor;
            }

            @NotNull
            public final String getOffTextColor() {
                return this.offTextColor;
            }

            @NotNull
            public final String getOfferPercentageText() {
                return this.offerPercentageText;
            }

            @NotNull
            public final String getOfferTextColor() {
                return this.offerTextColor;
            }

            @NotNull
            public final String getPaywallButtonColor() {
                return this.paywallButtonColor;
            }

            @NotNull
            public final String getPaywallButtonTxt() {
                return this.paywallButtonTxt;
            }

            @NotNull
            public final String getPaywallButtonTxtColor() {
                return this.paywallButtonTxtColor;
            }

            @NotNull
            public final String getPriceTextColor() {
                return this.priceTextColor;
            }

            @NotNull
            public final String getSubText() {
                return this.subText;
            }

            @NotNull
            public final String getSubTextColor() {
                return this.subTextColor;
            }

            @NotNull
            public final String getSubTextVisibility() {
                return this.subTextVisibility;
            }

            @NotNull
            public final String getTitleText() {
                return this.titleText;
            }

            @NotNull
            public final String getTitleTextColor() {
                return this.titleTextColor;
            }

            @NotNull
            public final String getTitleTextVisibility() {
                return this.titleTextVisibility;
            }

            @NotNull
            public final String getWantToShowSubPaywall() {
                return this.wantToShowSubPaywall;
            }

            public int hashCode() {
                return this.paywallButtonTxtColor.hashCode() + OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(C0810OooO0o.Wja3o2vx62(this.closeTimeout, OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(this.wantToShowSubPaywall.hashCode() * 31, 31, this.key), 31, this.basePlan), 31, this.lifetimePlanText), 31), 31, this.mainBg), 31, this.mainBgColor), 31, this.titleText), 31, this.titleTextColor), 31, this.titleTextVisibility), 31, this.offerPercentageText), 31, this.offerTextColor), 31, this.subText), 31, this.subTextColor), 31, this.subTextVisibility), 31, this.offTextColor), 31, this.priceTextColor), 31, this.paywallButtonTxt), 31, this.paywallButtonColor);
            }

            @NotNull
            public String toString() {
                StringBuilder sb = new StringBuilder("SubPaywall(wantToShowSubPaywall=");
                sb.append(this.wantToShowSubPaywall);
                sb.append(", key=");
                sb.append(this.key);
                sb.append(", basePlan=");
                sb.append(this.basePlan);
                sb.append(", lifetimePlanText=");
                sb.append(this.lifetimePlanText);
                sb.append(", closeTimeout=");
                sb.append(this.closeTimeout);
                sb.append(", mainBg=");
                sb.append(this.mainBg);
                sb.append(", mainBgColor=");
                sb.append(this.mainBgColor);
                sb.append(", titleText=");
                sb.append(this.titleText);
                sb.append(", titleTextColor=");
                sb.append(this.titleTextColor);
                sb.append(", titleTextVisibility=");
                sb.append(this.titleTextVisibility);
                sb.append(", offerPercentageText=");
                sb.append(this.offerPercentageText);
                sb.append(", offerTextColor=");
                sb.append(this.offerTextColor);
                sb.append(", subText=");
                sb.append(this.subText);
                sb.append(", subTextColor=");
                sb.append(this.subTextColor);
                sb.append(", subTextVisibility=");
                sb.append(this.subTextVisibility);
                sb.append(", offTextColor=");
                sb.append(this.offTextColor);
                sb.append(", priceTextColor=");
                sb.append(this.priceTextColor);
                sb.append(", paywallButtonTxt=");
                sb.append(this.paywallButtonTxt);
                sb.append(", paywallButtonColor=");
                sb.append(this.paywallButtonColor);
                sb.append(", paywallButtonTxtColor=");
                return OooOOO0.OooO0OO(sb, this.paywallButtonTxtColor, ')');
            }

            public SubPaywall(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, @NotNull String str13, @NotNull String str14, @NotNull String str15, @NotNull String str16, @NotNull String str17, @NotNull String str18, @NotNull String str19) {
                String str20 = str;
                String str21 = str2;
                String str22 = str3;
                String str23 = str4;
                String str24 = str5;
                String str25 = str6;
                String str26 = str7;
                String str27 = str8;
                String str28 = str9;
                String str29 = str10;
                String str30 = str11;
                String str31 = str12;
                String str32 = str13;
                String str33 = str14;
                String str34 = str16;
                C8255OooO0o0.OooOOO0(str20, "wantToShowSubPaywall");
                C8255OooO0o0.OooOOO0(str21, "key");
                C8255OooO0o0.OooOOO0(str22, "basePlan");
                C8255OooO0o0.OooOOO0(str23, "lifetimePlanText");
                C8255OooO0o0.OooOOO0(str24, "mainBg");
                C8255OooO0o0.OooOOO0(str25, "mainBgColor");
                C8255OooO0o0.OooOOO0(str26, "titleText");
                C8255OooO0o0.OooOOO0(str27, "titleTextColor");
                C8255OooO0o0.OooOOO0(str28, "titleTextVisibility");
                C8255OooO0o0.OooOOO0(str29, "offerPercentageText");
                C8255OooO0o0.OooOOO0(str30, "offerTextColor");
                C8255OooO0o0.OooOOO0(str31, "subText");
                C8255OooO0o0.OooOOO0(str32, "subTextColor");
                C8255OooO0o0.OooOOO0(str33, "subTextVisibility");
                C8255OooO0o0.OooOOO0(str15, "offTextColor");
                C8255OooO0o0.OooOOO0(str16, "priceTextColor");
                C8255OooO0o0.OooOOO0(str17, "paywallButtonTxt");
                C8255OooO0o0.OooOOO0(str18, "paywallButtonColor");
                C8255OooO0o0.OooOOO0(str19, "paywallButtonTxtColor");
                this.wantToShowSubPaywall = str20;
                this.key = str21;
                this.basePlan = str22;
                this.lifetimePlanText = str23;
                this.closeTimeout = i;
                this.mainBg = str24;
                this.mainBgColor = str25;
                this.titleText = str26;
                this.titleTextColor = str27;
                this.titleTextVisibility = str28;
                this.offerPercentageText = str29;
                this.offerTextColor = str30;
                this.subText = str31;
                this.subTextColor = str32;
                this.subTextVisibility = str33;
                this.offTextColor = str15;
                this.priceTextColor = str16;
                this.paywallButtonTxt = str17;
                this.paywallButtonColor = str18;
                this.paywallButtonTxtColor = str19;
            }

            /* JADX WARNING: Illegal instructions before constructor call */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public /* synthetic */ SubPaywall(java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, int r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, java.lang.String r39, java.lang.String r40, java.lang.String r41, int r42, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r43) {
                /*
                    r21 = this;
                    r0 = r42
                    r1 = r0 & 1
                    java.lang.String r2 = "true"
                    if (r1 == 0) goto L_0x000a
                    r1 = r2
                    goto L_0x000c
                L_0x000a:
                    r1 = r22
                L_0x000c:
                    r3 = r0 & 2
                    if (r3 == 0) goto L_0x0013
                    java.lang.String r3 = "pdf_premium"
                    goto L_0x0015
                L_0x0013:
                    r3 = r23
                L_0x0015:
                    r4 = r0 & 4
                    if (r4 == 0) goto L_0x001c
                    java.lang.String r4 = "pdf_lifetime"
                    goto L_0x001e
                L_0x001c:
                    r4 = r24
                L_0x001e:
                    r5 = r0 & 8
                    if (r5 == 0) goto L_0x0025
                    java.lang.String r5 = "once"
                    goto L_0x0027
                L_0x0025:
                    r5 = r25
                L_0x0027:
                    r6 = r0 & 16
                    if (r6 == 0) goto L_0x002d
                    r6 = 1
                    goto L_0x002f
                L_0x002d:
                    r6 = r26
                L_0x002f:
                    r7 = r0 & 32
                    java.lang.String r8 = ""
                    if (r7 == 0) goto L_0x0037
                    r7 = r8
                    goto L_0x0039
                L_0x0037:
                    r7 = r27
                L_0x0039:
                    r9 = r0 & 64
                    if (r9 == 0) goto L_0x003e
                    goto L_0x0040
                L_0x003e:
                    r8 = r28
                L_0x0040:
                    r9 = r0 & 128(0x80, float:1.794E-43)
                    if (r9 == 0) goto L_0x0047
                    java.lang.String r9 = "#1E1E1E"
                    goto L_0x0049
                L_0x0047:
                    r9 = r29
                L_0x0049:
                    r10 = r0 & 256(0x100, float:3.59E-43)
                    java.lang.String r11 = "#FFFFFF"
                    if (r10 == 0) goto L_0x0051
                    r10 = r11
                    goto L_0x0053
                L_0x0051:
                    r10 = r30
                L_0x0053:
                    r12 = r0 & 512(0x200, float:7.175E-43)
                    if (r12 == 0) goto L_0x0059
                    r12 = r2
                    goto L_0x005b
                L_0x0059:
                    r12 = r31
                L_0x005b:
                    r13 = r0 & 1024(0x400, float:1.435E-42)
                    if (r13 == 0) goto L_0x0062
                    java.lang.String r13 = "50%"
                    goto L_0x0064
                L_0x0062:
                    r13 = r32
                L_0x0064:
                    r14 = r0 & 2048(0x800, float:2.87E-42)
                    java.lang.String r15 = "#E3342C"
                    if (r14 == 0) goto L_0x006c
                    r14 = r15
                    goto L_0x006e
                L_0x006c:
                    r14 = r33
                L_0x006e:
                    r43 = r2
                    r2 = r0 & 4096(0x1000, float:5.74E-42)
                    if (r2 == 0) goto L_0x0077
                    java.lang.String r2 = "Offer expires soon. Grab it before it’s gone!"
                    goto L_0x0079
                L_0x0077:
                    r2 = r34
                L_0x0079:
                    r22 = r11
                    r11 = r0 & 8192(0x2000, float:1.14794E-41)
                    if (r11 == 0) goto L_0x0082
                    java.lang.String r11 = "#787878"
                    goto L_0x0084
                L_0x0082:
                    r11 = r35
                L_0x0084:
                    r23 = r15
                    r15 = r0 & 16384(0x4000, float:2.2959E-41)
                    if (r15 == 0) goto L_0x008d
                    r15 = r43
                    goto L_0x008f
                L_0x008d:
                    r15 = r36
                L_0x008f:
                    r16 = 32768(0x8000, float:4.5918E-41)
                    r16 = r0 & r16
                    if (r16 == 0) goto L_0x0099
                    r16 = r23
                    goto L_0x009b
                L_0x0099:
                    r16 = r37
                L_0x009b:
                    r17 = 65536(0x10000, float:9.18355E-41)
                    r17 = r0 & r17
                    if (r17 == 0) goto L_0x00a4
                    r17 = r22
                    goto L_0x00a6
                L_0x00a4:
                    r17 = r38
                L_0x00a6:
                    r18 = 131072(0x20000, float:1.83671E-40)
                    r18 = r0 & r18
                    if (r18 == 0) goto L_0x00af
                    java.lang.String r18 = "Unlock $"
                    goto L_0x00b1
                L_0x00af:
                    r18 = r39
                L_0x00b1:
                    r19 = 262144(0x40000, float:3.67342E-40)
                    r19 = r0 & r19
                    if (r19 == 0) goto L_0x00ba
                    r19 = r23
                    goto L_0x00bc
                L_0x00ba:
                    r19 = r40
                L_0x00bc:
                    r20 = 524288(0x80000, float:7.34684E-40)
                    r0 = r0 & r20
                    if (r0 == 0) goto L_0x00c5
                    r0 = r22
                    goto L_0x00c7
                L_0x00c5:
                    r0 = r41
                L_0x00c7:
                    r22 = r21
                    r23 = r1
                    r24 = r3
                    r25 = r4
                    r26 = r5
                    r27 = r6
                    r28 = r7
                    r29 = r8
                    r30 = r9
                    r31 = r10
                    r32 = r12
                    r33 = r13
                    r34 = r14
                    r35 = r2
                    r36 = r11
                    r37 = r15
                    r38 = r16
                    r39 = r17
                    r40 = r18
                    r41 = r19
                    r42 = r0
                    r22.<init>(r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.grow.common.utilities.subscription_module.model.PaywallAllDataModel.PaywallDetailsModel.SubPaywall.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
            }
        }

        public PaywallDetailsModel() {
            this((MainPaywall) null, (SubPaywall) null, (OnboardingPaywall) null, 7, (C8263OyIbF7L6XB) null);
        }

        public static /* synthetic */ PaywallDetailsModel copy$default(PaywallDetailsModel paywallDetailsModel, MainPaywall mainPaywall2, SubPaywall subPaywall2, OnboardingPaywall onboardingPaywall2, int i, Object obj) {
            if ((i & 1) != 0) {
                mainPaywall2 = paywallDetailsModel.mainPaywall;
            }
            if ((i & 2) != 0) {
                subPaywall2 = paywallDetailsModel.subPaywall;
            }
            if ((i & 4) != 0) {
                onboardingPaywall2 = paywallDetailsModel.onboardingPaywall;
            }
            return paywallDetailsModel.copy(mainPaywall2, subPaywall2, onboardingPaywall2);
        }

        @NotNull
        public final MainPaywall component1() {
            return this.mainPaywall;
        }

        @NotNull
        public final SubPaywall component2() {
            return this.subPaywall;
        }

        @NotNull
        public final OnboardingPaywall component3() {
            return this.onboardingPaywall;
        }

        @NotNull
        public final PaywallDetailsModel copy(@NotNull MainPaywall mainPaywall2, @NotNull SubPaywall subPaywall2, @NotNull OnboardingPaywall onboardingPaywall2) {
            C8255OooO0o0.OooOOO0(mainPaywall2, "mainPaywall");
            C8255OooO0o0.OooOOO0(subPaywall2, "subPaywall");
            C8255OooO0o0.OooOOO0(onboardingPaywall2, "onboardingPaywall");
            return new PaywallDetailsModel(mainPaywall2, subPaywall2, onboardingPaywall2);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PaywallDetailsModel)) {
                return false;
            }
            PaywallDetailsModel paywallDetailsModel = (PaywallDetailsModel) obj;
            return C8255OooO0o0.OooO0o(this.mainPaywall, paywallDetailsModel.mainPaywall) && C8255OooO0o0.OooO0o(this.subPaywall, paywallDetailsModel.subPaywall) && C8255OooO0o0.OooO0o(this.onboardingPaywall, paywallDetailsModel.onboardingPaywall);
        }

        @NotNull
        public final MainPaywall getMainPaywall() {
            return this.mainPaywall;
        }

        @NotNull
        public final OnboardingPaywall getOnboardingPaywall() {
            return this.onboardingPaywall;
        }

        @NotNull
        public final SubPaywall getSubPaywall() {
            return this.subPaywall;
        }

        public int hashCode() {
            int hashCode = this.subPaywall.hashCode();
            return this.onboardingPaywall.hashCode() + ((hashCode + (this.mainPaywall.hashCode() * 31)) * 31);
        }

        @NotNull
        public String toString() {
            return "PaywallDetailsModel(mainPaywall=" + this.mainPaywall + ", subPaywall=" + this.subPaywall + ", onboardingPaywall=" + this.onboardingPaywall + ')';
        }

        public PaywallDetailsModel(@NotNull MainPaywall mainPaywall2, @NotNull SubPaywall subPaywall2, @NotNull OnboardingPaywall onboardingPaywall2) {
            C8255OooO0o0.OooOOO0(mainPaywall2, "mainPaywall");
            C8255OooO0o0.OooOOO0(subPaywall2, "subPaywall");
            C8255OooO0o0.OooOOO0(onboardingPaywall2, "onboardingPaywall");
            this.mainPaywall = mainPaywall2;
            this.subPaywall = subPaywall2;
            this.onboardingPaywall = onboardingPaywall2;
        }

        public /* synthetic */ PaywallDetailsModel(MainPaywall mainPaywall2, SubPaywall subPaywall2, OnboardingPaywall onboardingPaywall2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
            PaywallDetailsModel paywallDetailsModel;
            OnboardingPaywall onboardingPaywall3;
            MainPaywall mainPaywall3 = (i & 1) != 0 ? new MainPaywall(0, (String) null, (String) null, (MainPaywall.PaywallPlanDetails) null, 15, (C8263OyIbF7L6XB) null) : mainPaywall2;
            SubPaywall subPaywall3 = (i & 2) != 0 ? new SubPaywall((String) null, (String) null, (String) null, (String) null, 0, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 1048575, (C8263OyIbF7L6XB) null) : subPaywall2;
            if ((i & 4) != 0) {
                onboardingPaywall3 = new OnboardingPaywall((String) null, (String) null, 3, (C8263OyIbF7L6XB) null);
                paywallDetailsModel = this;
            } else {
                paywallDetailsModel = this;
                onboardingPaywall3 = onboardingPaywall2;
            }
            new PaywallDetailsModel(mainPaywall3, subPaywall3, onboardingPaywall3);
        }
    }

    public PaywallAllDataModel() {
        this((PaywallDetailsModel) null, (PaywallModel) null, 3, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ PaywallAllDataModel copy$default(PaywallAllDataModel paywallAllDataModel, PaywallDetailsModel paywallDetailsModel2, PaywallModel paywallModel, int i, Object obj) {
        if ((i & 1) != 0) {
            paywallDetailsModel2 = paywallAllDataModel.paywallDetailsModel;
        }
        if ((i & 2) != 0) {
            paywallModel = paywallAllDataModel.paywallDataModel;
        }
        return paywallAllDataModel.copy(paywallDetailsModel2, paywallModel);
    }

    @NotNull
    public final PaywallDetailsModel component1() {
        return this.paywallDetailsModel;
    }

    @NotNull
    public final PaywallModel component2() {
        return this.paywallDataModel;
    }

    @NotNull
    public final PaywallAllDataModel copy(@NotNull PaywallDetailsModel paywallDetailsModel2, @NotNull PaywallModel paywallModel) {
        C8255OooO0o0.OooOOO0(paywallDetailsModel2, "paywallDetailsModel");
        C8255OooO0o0.OooOOO0(paywallModel, "paywallDataModel");
        return new PaywallAllDataModel(paywallDetailsModel2, paywallModel);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaywallAllDataModel)) {
            return false;
        }
        PaywallAllDataModel paywallAllDataModel = (PaywallAllDataModel) obj;
        return C8255OooO0o0.OooO0o(this.paywallDetailsModel, paywallAllDataModel.paywallDetailsModel) && C8255OooO0o0.OooO0o(this.paywallDataModel, paywallAllDataModel.paywallDataModel);
    }

    @NotNull
    public final PaywallModel getPaywallDataModel() {
        return this.paywallDataModel;
    }

    @NotNull
    public final PaywallDetailsModel getPaywallDetailsModel() {
        return this.paywallDetailsModel;
    }

    public int hashCode() {
        return this.paywallDataModel.hashCode() + (this.paywallDetailsModel.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "PaywallAllDataModel(paywallDetailsModel=" + this.paywallDetailsModel + ", paywallDataModel=" + this.paywallDataModel + ')';
    }

    public PaywallAllDataModel(@NotNull PaywallDetailsModel paywallDetailsModel2, @NotNull PaywallModel paywallModel) {
        C8255OooO0o0.OooOOO0(paywallDetailsModel2, "paywallDetailsModel");
        C8255OooO0o0.OooOOO0(paywallModel, "paywallDataModel");
        this.paywallDetailsModel = paywallDetailsModel2;
        this.paywallDataModel = paywallModel;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PaywallAllDataModel(PaywallDetailsModel paywallDetailsModel2, PaywallModel paywallModel, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? new PaywallDetailsModel((PaywallDetailsModel.MainPaywall) null, (PaywallDetailsModel.SubPaywall) null, (PaywallDetailsModel.OnboardingPaywall) null, 7, (C8263OyIbF7L6XB) null) : paywallDetailsModel2, (i & 2) != 0 ? new PaywallModel((ProductDetailsModel) null, (SubscriptionOfferDetailsModel) null, (OneTimePurchaseOfferDetailsModel) null, (BillingDataModel) null, (IntroductoryDetails) null, 31, (C8263OyIbF7L6XB) null) : paywallModel);
    }
}
