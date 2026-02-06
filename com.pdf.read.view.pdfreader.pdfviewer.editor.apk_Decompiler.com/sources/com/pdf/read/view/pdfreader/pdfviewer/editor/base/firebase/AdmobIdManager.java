package com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase;

import androidx.annotation.Keep;
import com.artifex.mupdf.fitz.PDFWidget;
import com.google.gson.annotations.SerializedName;
import com.itextpdf.text.pdf.PdfFormField;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class AdmobIdManager {
    @SerializedName("adid_app_open")
    @NotNull
    private final String adidAppOpen;
    @SerializedName("adid_app_open_splash")
    @NotNull
    private final String adidAppOpenSplash;
    @SerializedName("adid_banner")
    @NotNull
    private final String adidBanner;
    @SerializedName("adid_caller_native")
    @NotNull
    private final String adidCallerNative;
    @SerializedName("adid_home_banner")
    @NotNull
    private final String adidHomeBanner;
    @SerializedName("adid_home_exit_interstitial")
    @NotNull
    private final String adidHomeExitInterstitial;
    @SerializedName("adid_home_exit_native")
    @NotNull
    private final String adidHomeExitNative;
    @SerializedName("adid_home_native")
    @NotNull
    private final String adidHomeNative;
    @SerializedName("adid_interstitial")
    @NotNull
    private final String adidInterstitial;
    @SerializedName("adid_interstitial_for_tap")
    @NotNull
    private final String adidInterstitialForTap;
    @SerializedName("adid_native")
    @NotNull
    private final String adidNative;
    @SerializedName("adid_onboard_banner")
    @NotNull
    private final String adidOnboardBanner;
    @SerializedName("adid_onboard_native")
    @NotNull
    private final String adidOnboardNative;
    @SerializedName("adid_splash_banner")
    @NotNull
    private final String adidSplashBanner;
    @SerializedName("adid_splash_interstitial")
    @NotNull
    private final String adidSplashInterstitial;
    @SerializedName("adid_splash_interstitial_02")
    @NotNull
    private final String adidSplashInterstitial02;
    @SerializedName("adid_splash_language_banner")
    @NotNull
    private final String adidSplashLanguageBanner;
    @SerializedName("adid_splash_language_native")
    @NotNull
    private final String adidSplashLanguageNative;
    @SerializedName("back_adid_app_open")
    @NotNull
    private final String backAdidAppOpen;
    @SerializedName("back_adid_banner")
    @NotNull
    private final String backAdidBanner;
    @SerializedName("back_adid_caller_native")
    @NotNull
    private final String backAdidCallerNative;
    @SerializedName("back_adid_interstitial")
    @NotNull
    private final String backAdidInterstitial;
    @SerializedName("back_adid_native")
    @NotNull
    private final String backAdidNative;
    @SerializedName("app_back_id_required")
    @NotNull
    private final String backIdRequired;

    public AdmobIdManager() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 16777215, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ AdmobIdManager copy$default(AdmobIdManager admobIdManager, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, int i, Object obj) {
        AdmobIdManager admobIdManager2 = admobIdManager;
        int i2 = i;
        return admobIdManager.copy((i2 & 1) != 0 ? admobIdManager2.backIdRequired : str, (i2 & 2) != 0 ? admobIdManager2.adidAppOpen : str2, (i2 & 4) != 0 ? admobIdManager2.backAdidAppOpen : str3, (i2 & 8) != 0 ? admobIdManager2.adidAppOpenSplash : str4, (i2 & 16) != 0 ? admobIdManager2.adidBanner : str5, (i2 & 32) != 0 ? admobIdManager2.backAdidBanner : str6, (i2 & 64) != 0 ? admobIdManager2.adidSplashBanner : str7, (i2 & 128) != 0 ? admobIdManager2.adidSplashLanguageBanner : str8, (i2 & 256) != 0 ? admobIdManager2.adidOnboardBanner : str9, (i2 & 512) != 0 ? admobIdManager2.adidHomeBanner : str10, (i2 & 1024) != 0 ? admobIdManager2.adidInterstitial : str11, (i2 & 2048) != 0 ? admobIdManager2.backAdidInterstitial : str12, (i2 & 4096) != 0 ? admobIdManager2.adidSplashInterstitial : str13, (i2 & 8192) != 0 ? admobIdManager2.adidSplashInterstitial02 : str14, (i2 & 16384) != 0 ? admobIdManager2.adidInterstitialForTap : str15, (i2 & 32768) != 0 ? admobIdManager2.adidHomeExitInterstitial : str16, (i2 & 65536) != 0 ? admobIdManager2.adidNative : str17, (i2 & 131072) != 0 ? admobIdManager2.backAdidNative : str18, (i2 & 262144) != 0 ? admobIdManager2.adidSplashLanguageNative : str19, (i2 & PDFWidget.PDF_CH_FIELD_IS_SORT) != 0 ? admobIdManager2.adidOnboardNative : str20, (i2 & 1048576) != 0 ? admobIdManager2.adidHomeNative : str21, (i2 & 2097152) != 0 ? admobIdManager2.adidHomeExitNative : str22, (i2 & PdfFormField.FF_DONOTSPELLCHECK) != 0 ? admobIdManager2.adidCallerNative : str23, (i2 & PdfFormField.FF_DONOTSCROLL) != 0 ? admobIdManager2.backAdidCallerNative : str24);
    }

    @NotNull
    public final String component1() {
        return this.backIdRequired;
    }

    @NotNull
    public final String component10() {
        return this.adidHomeBanner;
    }

    @NotNull
    public final String component11() {
        return this.adidInterstitial;
    }

    @NotNull
    public final String component12() {
        return this.backAdidInterstitial;
    }

    @NotNull
    public final String component13() {
        return this.adidSplashInterstitial;
    }

    @NotNull
    public final String component14() {
        return this.adidSplashInterstitial02;
    }

    @NotNull
    public final String component15() {
        return this.adidInterstitialForTap;
    }

    @NotNull
    public final String component16() {
        return this.adidHomeExitInterstitial;
    }

    @NotNull
    public final String component17() {
        return this.adidNative;
    }

    @NotNull
    public final String component18() {
        return this.backAdidNative;
    }

    @NotNull
    public final String component19() {
        return this.adidSplashLanguageNative;
    }

    @NotNull
    public final String component2() {
        return this.adidAppOpen;
    }

    @NotNull
    public final String component20() {
        return this.adidOnboardNative;
    }

    @NotNull
    public final String component21() {
        return this.adidHomeNative;
    }

    @NotNull
    public final String component22() {
        return this.adidHomeExitNative;
    }

    @NotNull
    public final String component23() {
        return this.adidCallerNative;
    }

    @NotNull
    public final String component24() {
        return this.backAdidCallerNative;
    }

    @NotNull
    public final String component3() {
        return this.backAdidAppOpen;
    }

    @NotNull
    public final String component4() {
        return this.adidAppOpenSplash;
    }

    @NotNull
    public final String component5() {
        return this.adidBanner;
    }

    @NotNull
    public final String component6() {
        return this.backAdidBanner;
    }

    @NotNull
    public final String component7() {
        return this.adidSplashBanner;
    }

    @NotNull
    public final String component8() {
        return this.adidSplashLanguageBanner;
    }

    @NotNull
    public final String component9() {
        return this.adidOnboardBanner;
    }

    @NotNull
    public final AdmobIdManager copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, @NotNull String str13, @NotNull String str14, @NotNull String str15, @NotNull String str16, @NotNull String str17, @NotNull String str18, @NotNull String str19, @NotNull String str20, @NotNull String str21, @NotNull String str22, @NotNull String str23, @NotNull String str24) {
        String str25 = str;
        C8255OooO0o0.OooOOO0(str25, "backIdRequired");
        C8255OooO0o0.OooOOO0(str2, "adidAppOpen");
        C8255OooO0o0.OooOOO0(str3, "backAdidAppOpen");
        C8255OooO0o0.OooOOO0(str4, "adidAppOpenSplash");
        C8255OooO0o0.OooOOO0(str5, "adidBanner");
        C8255OooO0o0.OooOOO0(str6, "backAdidBanner");
        C8255OooO0o0.OooOOO0(str7, "adidSplashBanner");
        C8255OooO0o0.OooOOO0(str8, "adidSplashLanguageBanner");
        C8255OooO0o0.OooOOO0(str9, "adidOnboardBanner");
        C8255OooO0o0.OooOOO0(str10, "adidHomeBanner");
        C8255OooO0o0.OooOOO0(str11, "adidInterstitial");
        C8255OooO0o0.OooOOO0(str12, "backAdidInterstitial");
        C8255OooO0o0.OooOOO0(str13, "adidSplashInterstitial");
        C8255OooO0o0.OooOOO0(str14, "adidSplashInterstitial02");
        C8255OooO0o0.OooOOO0(str15, "adidInterstitialForTap");
        C8255OooO0o0.OooOOO0(str16, "adidHomeExitInterstitial");
        C8255OooO0o0.OooOOO0(str17, "adidNative");
        C8255OooO0o0.OooOOO0(str18, "backAdidNative");
        C8255OooO0o0.OooOOO0(str19, "adidSplashLanguageNative");
        C8255OooO0o0.OooOOO0(str20, "adidOnboardNative");
        C8255OooO0o0.OooOOO0(str21, "adidHomeNative");
        C8255OooO0o0.OooOOO0(str22, "adidHomeExitNative");
        C8255OooO0o0.OooOOO0(str23, "adidCallerNative");
        C8255OooO0o0.OooOOO0(str24, "backAdidCallerNative");
        return new AdmobIdManager(str25, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20, str21, str22, str23, str24);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdmobIdManager)) {
            return false;
        }
        AdmobIdManager admobIdManager = (AdmobIdManager) obj;
        return C8255OooO0o0.OooO0o(this.backIdRequired, admobIdManager.backIdRequired) && C8255OooO0o0.OooO0o(this.adidAppOpen, admobIdManager.adidAppOpen) && C8255OooO0o0.OooO0o(this.backAdidAppOpen, admobIdManager.backAdidAppOpen) && C8255OooO0o0.OooO0o(this.adidAppOpenSplash, admobIdManager.adidAppOpenSplash) && C8255OooO0o0.OooO0o(this.adidBanner, admobIdManager.adidBanner) && C8255OooO0o0.OooO0o(this.backAdidBanner, admobIdManager.backAdidBanner) && C8255OooO0o0.OooO0o(this.adidSplashBanner, admobIdManager.adidSplashBanner) && C8255OooO0o0.OooO0o(this.adidSplashLanguageBanner, admobIdManager.adidSplashLanguageBanner) && C8255OooO0o0.OooO0o(this.adidOnboardBanner, admobIdManager.adidOnboardBanner) && C8255OooO0o0.OooO0o(this.adidHomeBanner, admobIdManager.adidHomeBanner) && C8255OooO0o0.OooO0o(this.adidInterstitial, admobIdManager.adidInterstitial) && C8255OooO0o0.OooO0o(this.backAdidInterstitial, admobIdManager.backAdidInterstitial) && C8255OooO0o0.OooO0o(this.adidSplashInterstitial, admobIdManager.adidSplashInterstitial) && C8255OooO0o0.OooO0o(this.adidSplashInterstitial02, admobIdManager.adidSplashInterstitial02) && C8255OooO0o0.OooO0o(this.adidInterstitialForTap, admobIdManager.adidInterstitialForTap) && C8255OooO0o0.OooO0o(this.adidHomeExitInterstitial, admobIdManager.adidHomeExitInterstitial) && C8255OooO0o0.OooO0o(this.adidNative, admobIdManager.adidNative) && C8255OooO0o0.OooO0o(this.backAdidNative, admobIdManager.backAdidNative) && C8255OooO0o0.OooO0o(this.adidSplashLanguageNative, admobIdManager.adidSplashLanguageNative) && C8255OooO0o0.OooO0o(this.adidOnboardNative, admobIdManager.adidOnboardNative) && C8255OooO0o0.OooO0o(this.adidHomeNative, admobIdManager.adidHomeNative) && C8255OooO0o0.OooO0o(this.adidHomeExitNative, admobIdManager.adidHomeExitNative) && C8255OooO0o0.OooO0o(this.adidCallerNative, admobIdManager.adidCallerNative) && C8255OooO0o0.OooO0o(this.backAdidCallerNative, admobIdManager.backAdidCallerNative);
    }

    @NotNull
    public final String getAdidAppOpen() {
        return this.adidAppOpen;
    }

    @NotNull
    public final String getAdidAppOpenSplash() {
        return this.adidAppOpenSplash;
    }

    @NotNull
    public final String getAdidBanner() {
        return this.adidBanner;
    }

    @NotNull
    public final String getAdidCallerNative() {
        return this.adidCallerNative;
    }

    @NotNull
    public final String getAdidHomeBanner() {
        return this.adidHomeBanner;
    }

    @NotNull
    public final String getAdidHomeExitInterstitial() {
        return this.adidHomeExitInterstitial;
    }

    @NotNull
    public final String getAdidHomeExitNative() {
        return this.adidHomeExitNative;
    }

    @NotNull
    public final String getAdidHomeNative() {
        return this.adidHomeNative;
    }

    @NotNull
    public final String getAdidInterstitial() {
        return this.adidInterstitial;
    }

    @NotNull
    public final String getAdidInterstitialForTap() {
        return this.adidInterstitialForTap;
    }

    @NotNull
    public final String getAdidNative() {
        return this.adidNative;
    }

    @NotNull
    public final String getAdidOnboardBanner() {
        return this.adidOnboardBanner;
    }

    @NotNull
    public final String getAdidOnboardNative() {
        return this.adidOnboardNative;
    }

    @NotNull
    public final String getAdidSplashBanner() {
        return this.adidSplashBanner;
    }

    @NotNull
    public final String getAdidSplashInterstitial() {
        return this.adidSplashInterstitial;
    }

    @NotNull
    public final String getAdidSplashInterstitial02() {
        return this.adidSplashInterstitial02;
    }

    @NotNull
    public final String getAdidSplashLanguageBanner() {
        return this.adidSplashLanguageBanner;
    }

    @NotNull
    public final String getAdidSplashLanguageNative() {
        return this.adidSplashLanguageNative;
    }

    @NotNull
    public final String getBackAdidAppOpen() {
        return this.backAdidAppOpen;
    }

    @NotNull
    public final String getBackAdidBanner() {
        return this.backAdidBanner;
    }

    @NotNull
    public final String getBackAdidCallerNative() {
        return this.backAdidCallerNative;
    }

    @NotNull
    public final String getBackAdidInterstitial() {
        return this.backAdidInterstitial;
    }

    @NotNull
    public final String getBackAdidNative() {
        return this.backAdidNative;
    }

    @NotNull
    public final String getBackIdRequired() {
        return this.backIdRequired;
    }

    public int hashCode() {
        return this.backAdidCallerNative.hashCode() + OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(this.backIdRequired.hashCode() * 31, 31, this.adidAppOpen), 31, this.backAdidAppOpen), 31, this.adidAppOpenSplash), 31, this.adidBanner), 31, this.backAdidBanner), 31, this.adidSplashBanner), 31, this.adidSplashLanguageBanner), 31, this.adidOnboardBanner), 31, this.adidHomeBanner), 31, this.adidInterstitial), 31, this.backAdidInterstitial), 31, this.adidSplashInterstitial), 31, this.adidSplashInterstitial02), 31, this.adidInterstitialForTap), 31, this.adidHomeExitInterstitial), 31, this.adidNative), 31, this.backAdidNative), 31, this.adidSplashLanguageNative), 31, this.adidOnboardNative), 31, this.adidHomeNative), 31, this.adidHomeExitNative), 31, this.adidCallerNative);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("AdmobIdManager(backIdRequired=");
        sb.append(this.backIdRequired);
        sb.append(", adidAppOpen=");
        sb.append(this.adidAppOpen);
        sb.append(", backAdidAppOpen=");
        sb.append(this.backAdidAppOpen);
        sb.append(", adidAppOpenSplash=");
        sb.append(this.adidAppOpenSplash);
        sb.append(", adidBanner=");
        sb.append(this.adidBanner);
        sb.append(", backAdidBanner=");
        sb.append(this.backAdidBanner);
        sb.append(", adidSplashBanner=");
        sb.append(this.adidSplashBanner);
        sb.append(", adidSplashLanguageBanner=");
        sb.append(this.adidSplashLanguageBanner);
        sb.append(", adidOnboardBanner=");
        sb.append(this.adidOnboardBanner);
        sb.append(", adidHomeBanner=");
        sb.append(this.adidHomeBanner);
        sb.append(", adidInterstitial=");
        sb.append(this.adidInterstitial);
        sb.append(", backAdidInterstitial=");
        sb.append(this.backAdidInterstitial);
        sb.append(", adidSplashInterstitial=");
        sb.append(this.adidSplashInterstitial);
        sb.append(", adidSplashInterstitial02=");
        sb.append(this.adidSplashInterstitial02);
        sb.append(", adidInterstitialForTap=");
        sb.append(this.adidInterstitialForTap);
        sb.append(", adidHomeExitInterstitial=");
        sb.append(this.adidHomeExitInterstitial);
        sb.append(", adidNative=");
        sb.append(this.adidNative);
        sb.append(", backAdidNative=");
        sb.append(this.backAdidNative);
        sb.append(", adidSplashLanguageNative=");
        sb.append(this.adidSplashLanguageNative);
        sb.append(", adidOnboardNative=");
        sb.append(this.adidOnboardNative);
        sb.append(", adidHomeNative=");
        sb.append(this.adidHomeNative);
        sb.append(", adidHomeExitNative=");
        sb.append(this.adidHomeExitNative);
        sb.append(", adidCallerNative=");
        sb.append(this.adidCallerNative);
        sb.append(", backAdidCallerNative=");
        return OooOOO0.OooO0OO(sb, this.backAdidCallerNative, ')');
    }

    public AdmobIdManager(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, @NotNull String str13, @NotNull String str14, @NotNull String str15, @NotNull String str16, @NotNull String str17, @NotNull String str18, @NotNull String str19, @NotNull String str20, @NotNull String str21, @NotNull String str22, @NotNull String str23, @NotNull String str24) {
        String str25 = str;
        String str26 = str2;
        String str27 = str3;
        String str28 = str4;
        String str29 = str5;
        String str30 = str6;
        String str31 = str7;
        String str32 = str8;
        String str33 = str9;
        String str34 = str10;
        String str35 = str11;
        String str36 = str12;
        String str37 = str13;
        String str38 = str14;
        String str39 = str16;
        C8255OooO0o0.OooOOO0(str25, "backIdRequired");
        C8255OooO0o0.OooOOO0(str26, "adidAppOpen");
        C8255OooO0o0.OooOOO0(str27, "backAdidAppOpen");
        C8255OooO0o0.OooOOO0(str28, "adidAppOpenSplash");
        C8255OooO0o0.OooOOO0(str29, "adidBanner");
        C8255OooO0o0.OooOOO0(str30, "backAdidBanner");
        C8255OooO0o0.OooOOO0(str31, "adidSplashBanner");
        C8255OooO0o0.OooOOO0(str32, "adidSplashLanguageBanner");
        C8255OooO0o0.OooOOO0(str33, "adidOnboardBanner");
        C8255OooO0o0.OooOOO0(str34, "adidHomeBanner");
        C8255OooO0o0.OooOOO0(str35, "adidInterstitial");
        C8255OooO0o0.OooOOO0(str36, "backAdidInterstitial");
        C8255OooO0o0.OooOOO0(str37, "adidSplashInterstitial");
        C8255OooO0o0.OooOOO0(str38, "adidSplashInterstitial02");
        C8255OooO0o0.OooOOO0(str15, "adidInterstitialForTap");
        C8255OooO0o0.OooOOO0(str16, "adidHomeExitInterstitial");
        C8255OooO0o0.OooOOO0(str17, "adidNative");
        C8255OooO0o0.OooOOO0(str18, "backAdidNative");
        C8255OooO0o0.OooOOO0(str19, "adidSplashLanguageNative");
        C8255OooO0o0.OooOOO0(str20, "adidOnboardNative");
        C8255OooO0o0.OooOOO0(str21, "adidHomeNative");
        C8255OooO0o0.OooOOO0(str22, "adidHomeExitNative");
        C8255OooO0o0.OooOOO0(str23, "adidCallerNative");
        C8255OooO0o0.OooOOO0(str24, "backAdidCallerNative");
        this.backIdRequired = str25;
        this.adidAppOpen = str26;
        this.backAdidAppOpen = str27;
        this.adidAppOpenSplash = str28;
        this.adidBanner = str29;
        this.backAdidBanner = str30;
        this.adidSplashBanner = str31;
        this.adidSplashLanguageBanner = str32;
        this.adidOnboardBanner = str33;
        this.adidHomeBanner = str34;
        this.adidInterstitial = str35;
        this.backAdidInterstitial = str36;
        this.adidSplashInterstitial = str37;
        this.adidSplashInterstitial02 = str38;
        this.adidInterstitialForTap = str15;
        this.adidHomeExitInterstitial = str16;
        this.adidNative = str17;
        this.backAdidNative = str18;
        this.adidSplashLanguageNative = str19;
        this.adidOnboardNative = str20;
        this.adidHomeNative = str21;
        this.adidHomeExitNative = str22;
        this.adidCallerNative = str23;
        this.backAdidCallerNative = str24;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ AdmobIdManager(java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, java.lang.String r39, java.lang.String r40, java.lang.String r41, java.lang.String r42, java.lang.String r43, java.lang.String r44, java.lang.String r45, java.lang.String r46, java.lang.String r47, java.lang.String r48, java.lang.String r49, int r50, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r51) {
        /*
            r25 = this;
            r0 = r50
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0009
            java.lang.String r1 = "true"
            goto L_0x000b
        L_0x0009:
            r1 = r26
        L_0x000b:
            r2 = r0 & 2
            java.lang.String r3 = ""
            if (r2 == 0) goto L_0x0013
            r2 = r3
            goto L_0x0015
        L_0x0013:
            r2 = r27
        L_0x0015:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x001b
            r4 = r3
            goto L_0x001d
        L_0x001b:
            r4 = r28
        L_0x001d:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0023
            r5 = r3
            goto L_0x0025
        L_0x0023:
            r5 = r29
        L_0x0025:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x002b
            r6 = r3
            goto L_0x002d
        L_0x002b:
            r6 = r30
        L_0x002d:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0033
            r7 = r3
            goto L_0x0035
        L_0x0033:
            r7 = r31
        L_0x0035:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x003b
            r8 = r3
            goto L_0x003d
        L_0x003b:
            r8 = r32
        L_0x003d:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x0043
            r9 = r3
            goto L_0x0045
        L_0x0043:
            r9 = r33
        L_0x0045:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x004b
            r10 = r3
            goto L_0x004d
        L_0x004b:
            r10 = r34
        L_0x004d:
            r11 = r0 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L_0x0053
            r11 = r3
            goto L_0x0055
        L_0x0053:
            r11 = r35
        L_0x0055:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x005b
            r12 = r3
            goto L_0x005d
        L_0x005b:
            r12 = r36
        L_0x005d:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0063
            r13 = r3
            goto L_0x0065
        L_0x0063:
            r13 = r37
        L_0x0065:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x006b
            r14 = r3
            goto L_0x006d
        L_0x006b:
            r14 = r38
        L_0x006d:
            r15 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r15 == 0) goto L_0x0073
            r15 = r3
            goto L_0x0075
        L_0x0073:
            r15 = r39
        L_0x0075:
            r26 = r3
            r3 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r3 == 0) goto L_0x007e
            r3 = r26
            goto L_0x0080
        L_0x007e:
            r3 = r40
        L_0x0080:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r0 & r16
            if (r16 == 0) goto L_0x008a
            r16 = r26
            goto L_0x008c
        L_0x008a:
            r16 = r41
        L_0x008c:
            r17 = 65536(0x10000, float:9.18355E-41)
            r17 = r0 & r17
            if (r17 == 0) goto L_0x0095
            r17 = r26
            goto L_0x0097
        L_0x0095:
            r17 = r42
        L_0x0097:
            r18 = 131072(0x20000, float:1.83671E-40)
            r18 = r0 & r18
            if (r18 == 0) goto L_0x00a0
            r18 = r26
            goto L_0x00a2
        L_0x00a0:
            r18 = r43
        L_0x00a2:
            r19 = 262144(0x40000, float:3.67342E-40)
            r19 = r0 & r19
            if (r19 == 0) goto L_0x00ab
            r19 = r26
            goto L_0x00ad
        L_0x00ab:
            r19 = r44
        L_0x00ad:
            r20 = 524288(0x80000, float:7.34684E-40)
            r20 = r0 & r20
            if (r20 == 0) goto L_0x00b6
            r20 = r26
            goto L_0x00b8
        L_0x00b6:
            r20 = r45
        L_0x00b8:
            r21 = 1048576(0x100000, float:1.469368E-39)
            r21 = r0 & r21
            if (r21 == 0) goto L_0x00c1
            r21 = r26
            goto L_0x00c3
        L_0x00c1:
            r21 = r46
        L_0x00c3:
            r22 = 2097152(0x200000, float:2.938736E-39)
            r22 = r0 & r22
            if (r22 == 0) goto L_0x00cc
            r22 = r26
            goto L_0x00ce
        L_0x00cc:
            r22 = r47
        L_0x00ce:
            r23 = 4194304(0x400000, float:5.877472E-39)
            r23 = r0 & r23
            if (r23 == 0) goto L_0x00d7
            r23 = r26
            goto L_0x00d9
        L_0x00d7:
            r23 = r48
        L_0x00d9:
            r24 = 8388608(0x800000, float:1.17549435E-38)
            r0 = r0 & r24
            if (r0 == 0) goto L_0x00e2
            r0 = r26
            goto L_0x00e4
        L_0x00e2:
            r0 = r49
        L_0x00e4:
            r26 = r25
            r27 = r1
            r28 = r2
            r29 = r4
            r30 = r5
            r31 = r6
            r32 = r7
            r33 = r8
            r34 = r9
            r35 = r10
            r36 = r11
            r37 = r12
            r38 = r13
            r39 = r14
            r40 = r15
            r41 = r3
            r42 = r16
            r43 = r17
            r44 = r18
            r45 = r19
            r46 = r20
            r47 = r21
            r48 = r22
            r49 = r23
            r50 = r0
            r26.<init>(r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.AdmobIdManager.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }
}
