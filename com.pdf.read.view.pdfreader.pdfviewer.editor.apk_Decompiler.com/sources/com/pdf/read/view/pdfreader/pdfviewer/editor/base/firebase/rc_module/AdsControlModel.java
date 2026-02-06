package com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module;

import androidx.annotation.Keep;
import com.artifex.mupdf.fitz.PDFWidget;
import com.google.gson.annotations.SerializedName;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class AdsControlModel {
    @SerializedName("ad_controller")
    @NotNull
    private final Control control;
    @SerializedName("ads_type")
    @NotNull
    private final Type type;

    @Keep
    public static final class Control {
        @SerializedName("app_language")
        @NotNull
        private final AppLanguage appLanguage;
        @SerializedName("app_scan_screen")
        @NotNull
        private final AppScanScreen appScanScreen;
        @SerializedName("screen_caller")
        @NotNull
        private final Caller callerScreen;
        @SerializedName("common")
        @NotNull
        private final Common commonScreen;
        @SerializedName("congratulation_screen")
        @NotNull
        private final Congratulation congratulationScreen;
        @SerializedName("convert_pdf_screen")
        @NotNull
        private final ConvertPdf convertPdfScreen;
        @SerializedName("edit_document_screen")
        @NotNull
        private final EditDocument editDocumentScreen;
        @SerializedName("edit_pdf_screen")
        @NotNull
        private final EditPdf editPdfScreen;
        @SerializedName("home_screen")
        @NotNull
        private final Home homeScreen;
        @SerializedName("image_to_pdf_screen")
        @NotNull
        private final ImageToPdf imageToPdfScreen;
        @SerializedName("merge_pdf_reorder_screen")
        @NotNull
        private final MergePdfReorder mergePdfReorderScreen;
        @SerializedName("merge_pdf_screen")
        @NotNull
        private final MergePdf mergePdfScreen;
        @SerializedName("onboarding")
        @NotNull
        private final OnBoarding onBoarding;
        @SerializedName("search_screen")
        @NotNull
        private final Search searchScreen;
        @SerializedName("select_pdf_screen")
        @NotNull
        private final SelectPdf selectPdfScreen;
        @SerializedName("settings_screen")
        @NotNull
        private final Settings settingsScreen;
        @SerializedName("splash")
        @NotNull
        private final Splash splash;
        @SerializedName("split_pdf_screen")
        @NotNull
        private final SplitPdf splitPdfScreen;
        @SerializedName("theme_screen")
        @NotNull
        private final Theme themeScreen;
        @SerializedName("tools_screen")
        @NotNull
        private final Tools toolsScreen;

        @Keep
        public static final class AppLanguage {
            @SerializedName("inter_on_back_pressed")
            private final boolean interOnBackPressed;
            @SerializedName("is_collapsible_banner")
            private final boolean isCollapsible;
            @SerializedName("native_banner")
            private final boolean nativeBannerEnabled;

            public AppLanguage() {
                this(false, false, false, 7, (C8263OyIbF7L6XB) null);
            }

            public static /* synthetic */ AppLanguage copy$default(AppLanguage appLanguage, boolean z, boolean z2, boolean z3, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = appLanguage.isCollapsible;
                }
                if ((i & 2) != 0) {
                    z2 = appLanguage.interOnBackPressed;
                }
                if ((i & 4) != 0) {
                    z3 = appLanguage.nativeBannerEnabled;
                }
                return appLanguage.copy(z, z2, z3);
            }

            public final boolean component1() {
                return this.isCollapsible;
            }

            public final boolean component2() {
                return this.interOnBackPressed;
            }

            public final boolean component3() {
                return this.nativeBannerEnabled;
            }

            @NotNull
            public final AppLanguage copy(boolean z, boolean z2, boolean z3) {
                return new AppLanguage(z, z2, z3);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AppLanguage)) {
                    return false;
                }
                AppLanguage appLanguage = (AppLanguage) obj;
                return this.isCollapsible == appLanguage.isCollapsible && this.interOnBackPressed == appLanguage.interOnBackPressed && this.nativeBannerEnabled == appLanguage.nativeBannerEnabled;
            }

            public final boolean getInterOnBackPressed() {
                return this.interOnBackPressed;
            }

            public final boolean getNativeBannerEnabled() {
                return this.nativeBannerEnabled;
            }

            public int hashCode() {
                return Boolean.hashCode(this.nativeBannerEnabled) + C0810OooO0o.R7N8DF4OVS(Boolean.hashCode(this.isCollapsible) * 31, 31, this.interOnBackPressed);
            }

            public final boolean isCollapsible() {
                return this.isCollapsible;
            }

            @NotNull
            public String toString() {
                StringBuilder sb = new StringBuilder("AppLanguage(isCollapsible=");
                sb.append(this.isCollapsible);
                sb.append(", interOnBackPressed=");
                sb.append(this.interOnBackPressed);
                sb.append(", nativeBannerEnabled=");
                return C2371HISPj7KHQ7.OooO0oo(sb, this.nativeBannerEnabled, ')');
            }

            public AppLanguage(boolean z, boolean z2, boolean z3) {
                this.isCollapsible = z;
                this.interOnBackPressed = z2;
                this.nativeBannerEnabled = z3;
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ AppLanguage(boolean z, boolean z2, boolean z3, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
                this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? true : z3);
            }
        }

        @Keep
        public static final class AppScanScreen {
            @SerializedName("native_banner_enabled")
            private final boolean nativeBannerEnabled;

            public AppScanScreen() {
                this(false, 1, (C8263OyIbF7L6XB) null);
            }

            public static /* synthetic */ AppScanScreen copy$default(AppScanScreen appScanScreen, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = appScanScreen.nativeBannerEnabled;
                }
                return appScanScreen.copy(z);
            }

            public final boolean component1() {
                return this.nativeBannerEnabled;
            }

            @NotNull
            public final AppScanScreen copy(boolean z) {
                return new AppScanScreen(z);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof AppScanScreen) && this.nativeBannerEnabled == ((AppScanScreen) obj).nativeBannerEnabled;
            }

            public final boolean getNativeBannerEnabled() {
                return this.nativeBannerEnabled;
            }

            public int hashCode() {
                return Boolean.hashCode(this.nativeBannerEnabled);
            }

            @NotNull
            public String toString() {
                return C2371HISPj7KHQ7.OooO0oo(new StringBuilder("AppScanScreen(nativeBannerEnabled="), this.nativeBannerEnabled, ')');
            }

            public AppScanScreen(boolean z) {
                this.nativeBannerEnabled = z;
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ AppScanScreen(boolean z, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
                this((i & 1) != 0 ? true : z);
            }
        }

        @Keep
        public static final class Caller {
            @SerializedName("call_end_bottom_ad_type")
            @NotNull
            private final String callEndBottomAdType;
            @SerializedName("native_banner_enabled")
            private final boolean isCallEndBottomEnable;
            @SerializedName("is_call_end_top_enable")
            private final boolean isCallEndTopEnable;

            public Caller() {
                this(false, (String) null, false, 7, (C8263OyIbF7L6XB) null);
            }

            public static /* synthetic */ Caller copy$default(Caller caller, boolean z, String str, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = caller.isCallEndTopEnable;
                }
                if ((i & 2) != 0) {
                    str = caller.callEndBottomAdType;
                }
                if ((i & 4) != 0) {
                    z2 = caller.isCallEndBottomEnable;
                }
                return caller.copy(z, str, z2);
            }

            public final boolean component1() {
                return this.isCallEndTopEnable;
            }

            @NotNull
            public final String component2() {
                return this.callEndBottomAdType;
            }

            public final boolean component3() {
                return this.isCallEndBottomEnable;
            }

            @NotNull
            public final Caller copy(boolean z, @NotNull String str, boolean z2) {
                C8255OooO0o0.OooOOO0(str, "callEndBottomAdType");
                return new Caller(z, str, z2);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Caller)) {
                    return false;
                }
                Caller caller = (Caller) obj;
                return this.isCallEndTopEnable == caller.isCallEndTopEnable && C8255OooO0o0.OooO0o(this.callEndBottomAdType, caller.callEndBottomAdType) && this.isCallEndBottomEnable == caller.isCallEndBottomEnable;
            }

            @NotNull
            public final String getCallEndBottomAdType() {
                return this.callEndBottomAdType;
            }

            public int hashCode() {
                return Boolean.hashCode(this.isCallEndBottomEnable) + OooOOO0.HISPj7KHQ7(Boolean.hashCode(this.isCallEndTopEnable) * 31, 31, this.callEndBottomAdType);
            }

            public final boolean isCallEndBottomEnable() {
                return this.isCallEndBottomEnable;
            }

            public final boolean isCallEndTopEnable() {
                return this.isCallEndTopEnable;
            }

            @NotNull
            public String toString() {
                StringBuilder sb = new StringBuilder("Caller(isCallEndTopEnable=");
                sb.append(this.isCallEndTopEnable);
                sb.append(", callEndBottomAdType=");
                sb.append(this.callEndBottomAdType);
                sb.append(", isCallEndBottomEnable=");
                return C2371HISPj7KHQ7.OooO0oo(sb, this.isCallEndBottomEnable, ')');
            }

            public Caller(boolean z, @NotNull String str, boolean z2) {
                C8255OooO0o0.OooOOO0(str, "callEndBottomAdType");
                this.isCallEndTopEnable = z;
                this.callEndBottomAdType = str;
                this.isCallEndBottomEnable = z2;
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ Caller(boolean z, String str, boolean z2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
                this((i & 1) != 0 ? true : z, (i & 2) != 0 ? "banner" : str, (i & 4) != 0 ? true : z2);
            }
        }

        @Keep
        public static final class Common {
            @SerializedName("delete_interstitial_enabled")
            private final boolean deleteInterstitialEnabled;
            @SerializedName("shortcut_interstitial_enabled")
            private final boolean shortcutInterstitialEnabled;

            public Common() {
                this(false, false, 3, (C8263OyIbF7L6XB) null);
            }

            public static /* synthetic */ Common copy$default(Common common, boolean z, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = common.deleteInterstitialEnabled;
                }
                if ((i & 2) != 0) {
                    z2 = common.shortcutInterstitialEnabled;
                }
                return common.copy(z, z2);
            }

            public final boolean component1() {
                return this.deleteInterstitialEnabled;
            }

            public final boolean component2() {
                return this.shortcutInterstitialEnabled;
            }

            @NotNull
            public final Common copy(boolean z, boolean z2) {
                return new Common(z, z2);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Common)) {
                    return false;
                }
                Common common = (Common) obj;
                return this.deleteInterstitialEnabled == common.deleteInterstitialEnabled && this.shortcutInterstitialEnabled == common.shortcutInterstitialEnabled;
            }

            public final boolean getDeleteInterstitialEnabled() {
                return this.deleteInterstitialEnabled;
            }

            public final boolean getShortcutInterstitialEnabled() {
                return this.shortcutInterstitialEnabled;
            }

            public int hashCode() {
                return Boolean.hashCode(this.shortcutInterstitialEnabled) + (Boolean.hashCode(this.deleteInterstitialEnabled) * 31);
            }

            @NotNull
            public String toString() {
                StringBuilder sb = new StringBuilder("Common(deleteInterstitialEnabled=");
                sb.append(this.deleteInterstitialEnabled);
                sb.append(", shortcutInterstitialEnabled=");
                return C2371HISPj7KHQ7.OooO0oo(sb, this.shortcutInterstitialEnabled, ')');
            }

            public Common(boolean z, boolean z2) {
                this.deleteInterstitialEnabled = z;
                this.shortcutInterstitialEnabled = z2;
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ Common(boolean z, boolean z2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
                this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2);
            }
        }

        @Keep
        public static final class Congratulation {
            @SerializedName("native_banner_enabled")
            private final boolean nativeBannerEnabled;

            public Congratulation() {
                this(false, 1, (C8263OyIbF7L6XB) null);
            }

            public static /* synthetic */ Congratulation copy$default(Congratulation congratulation, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = congratulation.nativeBannerEnabled;
                }
                return congratulation.copy(z);
            }

            public final boolean component1() {
                return this.nativeBannerEnabled;
            }

            @NotNull
            public final Congratulation copy(boolean z) {
                return new Congratulation(z);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Congratulation) && this.nativeBannerEnabled == ((Congratulation) obj).nativeBannerEnabled;
            }

            public final boolean getNativeBannerEnabled() {
                return this.nativeBannerEnabled;
            }

            public int hashCode() {
                return Boolean.hashCode(this.nativeBannerEnabled);
            }

            @NotNull
            public String toString() {
                return C2371HISPj7KHQ7.OooO0oo(new StringBuilder("Congratulation(nativeBannerEnabled="), this.nativeBannerEnabled, ')');
            }

            public Congratulation(boolean z) {
                this.nativeBannerEnabled = z;
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ Congratulation(boolean z, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
                this((i & 1) != 0 ? true : z);
            }
        }

        @Keep
        public static final class ConvertPdf {
            @SerializedName("interstitial_enabled")
            private final boolean interstitialEnabled;
            @SerializedName("native_banner_enabled")
            private final boolean nativeBannerEnabled;

            public ConvertPdf() {
                this(false, false, 3, (C8263OyIbF7L6XB) null);
            }

            public static /* synthetic */ ConvertPdf copy$default(ConvertPdf convertPdf, boolean z, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = convertPdf.nativeBannerEnabled;
                }
                if ((i & 2) != 0) {
                    z2 = convertPdf.interstitialEnabled;
                }
                return convertPdf.copy(z, z2);
            }

            public final boolean component1() {
                return this.nativeBannerEnabled;
            }

            public final boolean component2() {
                return this.interstitialEnabled;
            }

            @NotNull
            public final ConvertPdf copy(boolean z, boolean z2) {
                return new ConvertPdf(z, z2);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ConvertPdf)) {
                    return false;
                }
                ConvertPdf convertPdf = (ConvertPdf) obj;
                return this.nativeBannerEnabled == convertPdf.nativeBannerEnabled && this.interstitialEnabled == convertPdf.interstitialEnabled;
            }

            public final boolean getInterstitialEnabled() {
                return this.interstitialEnabled;
            }

            public final boolean getNativeBannerEnabled() {
                return this.nativeBannerEnabled;
            }

            public int hashCode() {
                return Boolean.hashCode(this.interstitialEnabled) + (Boolean.hashCode(this.nativeBannerEnabled) * 31);
            }

            @NotNull
            public String toString() {
                StringBuilder sb = new StringBuilder("ConvertPdf(nativeBannerEnabled=");
                sb.append(this.nativeBannerEnabled);
                sb.append(", interstitialEnabled=");
                return C2371HISPj7KHQ7.OooO0oo(sb, this.interstitialEnabled, ')');
            }

            public ConvertPdf(boolean z, boolean z2) {
                this.nativeBannerEnabled = z;
                this.interstitialEnabled = z2;
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ ConvertPdf(boolean z, boolean z2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
                this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2);
            }
        }

        @Keep
        public static final class EditDocument {
            @SerializedName("interstitial_enabled")
            private final boolean interstitialEnabled;
            @SerializedName("interstitial_on_back_enabled")
            private final boolean interstitialOnBackEnabled;
            @SerializedName("native_banner_enabled")
            private final boolean nativeBannerEnabled;
            @SerializedName("reward_enabled")
            private final boolean rewardEnabled;

            public EditDocument() {
                this(false, false, false, false, 15, (C8263OyIbF7L6XB) null);
            }

            public static /* synthetic */ EditDocument copy$default(EditDocument editDocument, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = editDocument.nativeBannerEnabled;
                }
                if ((i & 2) != 0) {
                    z2 = editDocument.interstitialEnabled;
                }
                if ((i & 4) != 0) {
                    z3 = editDocument.interstitialOnBackEnabled;
                }
                if ((i & 8) != 0) {
                    z4 = editDocument.rewardEnabled;
                }
                return editDocument.copy(z, z2, z3, z4);
            }

            public final boolean component1() {
                return this.nativeBannerEnabled;
            }

            public final boolean component2() {
                return this.interstitialEnabled;
            }

            public final boolean component3() {
                return this.interstitialOnBackEnabled;
            }

            public final boolean component4() {
                return this.rewardEnabled;
            }

            @NotNull
            public final EditDocument copy(boolean z, boolean z2, boolean z3, boolean z4) {
                return new EditDocument(z, z2, z3, z4);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof EditDocument)) {
                    return false;
                }
                EditDocument editDocument = (EditDocument) obj;
                return this.nativeBannerEnabled == editDocument.nativeBannerEnabled && this.interstitialEnabled == editDocument.interstitialEnabled && this.interstitialOnBackEnabled == editDocument.interstitialOnBackEnabled && this.rewardEnabled == editDocument.rewardEnabled;
            }

            public final boolean getInterstitialEnabled() {
                return this.interstitialEnabled;
            }

            public final boolean getInterstitialOnBackEnabled() {
                return this.interstitialOnBackEnabled;
            }

            public final boolean getNativeBannerEnabled() {
                return this.nativeBannerEnabled;
            }

            public final boolean getRewardEnabled() {
                return this.rewardEnabled;
            }

            public int hashCode() {
                return Boolean.hashCode(this.rewardEnabled) + C0810OooO0o.R7N8DF4OVS(C0810OooO0o.R7N8DF4OVS(Boolean.hashCode(this.nativeBannerEnabled) * 31, 31, this.interstitialEnabled), 31, this.interstitialOnBackEnabled);
            }

            @NotNull
            public String toString() {
                StringBuilder sb = new StringBuilder("EditDocument(nativeBannerEnabled=");
                sb.append(this.nativeBannerEnabled);
                sb.append(", interstitialEnabled=");
                sb.append(this.interstitialEnabled);
                sb.append(", interstitialOnBackEnabled=");
                sb.append(this.interstitialOnBackEnabled);
                sb.append(", rewardEnabled=");
                return C2371HISPj7KHQ7.OooO0oo(sb, this.rewardEnabled, ')');
            }

            public EditDocument(boolean z, boolean z2, boolean z3, boolean z4) {
                this.nativeBannerEnabled = z;
                this.interstitialEnabled = z2;
                this.interstitialOnBackEnabled = z3;
                this.rewardEnabled = z4;
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ EditDocument(boolean z, boolean z2, boolean z3, boolean z4, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
                this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? true : z3, (i & 8) != 0 ? true : z4);
            }
        }

        @Keep
        public static final class EditPdf {
            @SerializedName("interstitial_enabled")
            private final boolean interstitialEnabled;
            @SerializedName("interstitial_on_back_enabled")
            private final boolean interstitialOnBackEnabled;
            @SerializedName("native_banner_enabled")
            private final boolean nativeBannerEnabled;
            @SerializedName("reward_enabled")
            private final boolean rewardEnabled;

            public EditPdf() {
                this(false, false, false, false, 15, (C8263OyIbF7L6XB) null);
            }

            public static /* synthetic */ EditPdf copy$default(EditPdf editPdf, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = editPdf.nativeBannerEnabled;
                }
                if ((i & 2) != 0) {
                    z2 = editPdf.interstitialEnabled;
                }
                if ((i & 4) != 0) {
                    z3 = editPdf.interstitialOnBackEnabled;
                }
                if ((i & 8) != 0) {
                    z4 = editPdf.rewardEnabled;
                }
                return editPdf.copy(z, z2, z3, z4);
            }

            public final boolean component1() {
                return this.nativeBannerEnabled;
            }

            public final boolean component2() {
                return this.interstitialEnabled;
            }

            public final boolean component3() {
                return this.interstitialOnBackEnabled;
            }

            public final boolean component4() {
                return this.rewardEnabled;
            }

            @NotNull
            public final EditPdf copy(boolean z, boolean z2, boolean z3, boolean z4) {
                return new EditPdf(z, z2, z3, z4);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof EditPdf)) {
                    return false;
                }
                EditPdf editPdf = (EditPdf) obj;
                return this.nativeBannerEnabled == editPdf.nativeBannerEnabled && this.interstitialEnabled == editPdf.interstitialEnabled && this.interstitialOnBackEnabled == editPdf.interstitialOnBackEnabled && this.rewardEnabled == editPdf.rewardEnabled;
            }

            public final boolean getInterstitialEnabled() {
                return this.interstitialEnabled;
            }

            public final boolean getInterstitialOnBackEnabled() {
                return this.interstitialOnBackEnabled;
            }

            public final boolean getNativeBannerEnabled() {
                return this.nativeBannerEnabled;
            }

            public final boolean getRewardEnabled() {
                return this.rewardEnabled;
            }

            public int hashCode() {
                return Boolean.hashCode(this.rewardEnabled) + C0810OooO0o.R7N8DF4OVS(C0810OooO0o.R7N8DF4OVS(Boolean.hashCode(this.nativeBannerEnabled) * 31, 31, this.interstitialEnabled), 31, this.interstitialOnBackEnabled);
            }

            @NotNull
            public String toString() {
                StringBuilder sb = new StringBuilder("EditPdf(nativeBannerEnabled=");
                sb.append(this.nativeBannerEnabled);
                sb.append(", interstitialEnabled=");
                sb.append(this.interstitialEnabled);
                sb.append(", interstitialOnBackEnabled=");
                sb.append(this.interstitialOnBackEnabled);
                sb.append(", rewardEnabled=");
                return C2371HISPj7KHQ7.OooO0oo(sb, this.rewardEnabled, ')');
            }

            public EditPdf(boolean z, boolean z2, boolean z3, boolean z4) {
                this.nativeBannerEnabled = z;
                this.interstitialEnabled = z2;
                this.interstitialOnBackEnabled = z3;
                this.rewardEnabled = z4;
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ EditPdf(boolean z, boolean z2, boolean z3, boolean z4, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
                this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? true : z3, (i & 8) != 0 ? true : z4);
            }
        }

        @Keep
        public static final class Home {
            @SerializedName("doc_back_int_enable")
            private final boolean docBackIntEnable;
            @SerializedName("exit_ad_enabled")
            private final boolean exitAdEnabled;
            @SerializedName("exit_native_ad_enabled")
            private final boolean exitNativeAdEnabled;
            @SerializedName("home_list_ad_interval")
            private final int homeListAdInterval;
            @SerializedName("is_collapsible_banner")
            private final boolean isCollapsible;
            @SerializedName("bottom_banner")
            private final boolean nativeBannerEnabled;
            @SerializedName("show_native_ad_in_list")
            private final boolean showNativeAdInList;
            @SerializedName("show_open_ad_after_permission")
            private final boolean showOpenAdAfterPermission;

            public Home() {
                this(false, false, false, false, false, false, false, 0, 255, (C8263OyIbF7L6XB) null);
            }

            public static /* synthetic */ Home copy$default(Home home, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i, int i2, Object obj) {
                Home home2 = home;
                int i3 = i2;
                return home.copy((i3 & 1) != 0 ? home2.exitAdEnabled : z, (i3 & 2) != 0 ? home2.exitNativeAdEnabled : z2, (i3 & 4) != 0 ? home2.nativeBannerEnabled : z3, (i3 & 8) != 0 ? home2.isCollapsible : z4, (i3 & 16) != 0 ? home2.docBackIntEnable : z5, (i3 & 32) != 0 ? home2.showOpenAdAfterPermission : z6, (i3 & 64) != 0 ? home2.showNativeAdInList : z7, (i3 & 128) != 0 ? home2.homeListAdInterval : i);
            }

            public final boolean component1() {
                return this.exitAdEnabled;
            }

            public final boolean component2() {
                return this.exitNativeAdEnabled;
            }

            public final boolean component3() {
                return this.nativeBannerEnabled;
            }

            public final boolean component4() {
                return this.isCollapsible;
            }

            public final boolean component5() {
                return this.docBackIntEnable;
            }

            public final boolean component6() {
                return this.showOpenAdAfterPermission;
            }

            public final boolean component7() {
                return this.showNativeAdInList;
            }

            public final int component8() {
                return this.homeListAdInterval;
            }

            @NotNull
            public final Home copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i) {
                return new Home(z, z2, z3, z4, z5, z6, z7, i);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Home)) {
                    return false;
                }
                Home home = (Home) obj;
                return this.exitAdEnabled == home.exitAdEnabled && this.exitNativeAdEnabled == home.exitNativeAdEnabled && this.nativeBannerEnabled == home.nativeBannerEnabled && this.isCollapsible == home.isCollapsible && this.docBackIntEnable == home.docBackIntEnable && this.showOpenAdAfterPermission == home.showOpenAdAfterPermission && this.showNativeAdInList == home.showNativeAdInList && this.homeListAdInterval == home.homeListAdInterval;
            }

            public final boolean getDocBackIntEnable() {
                return this.docBackIntEnable;
            }

            public final boolean getExitAdEnabled() {
                return this.exitAdEnabled;
            }

            public final boolean getExitNativeAdEnabled() {
                return this.exitNativeAdEnabled;
            }

            public final int getHomeListAdInterval() {
                return this.homeListAdInterval;
            }

            public final boolean getNativeBannerEnabled() {
                return this.nativeBannerEnabled;
            }

            public final boolean getShowNativeAdInList() {
                return this.showNativeAdInList;
            }

            public final boolean getShowOpenAdAfterPermission() {
                return this.showOpenAdAfterPermission;
            }

            public int hashCode() {
                return Integer.hashCode(this.homeListAdInterval) + C0810OooO0o.R7N8DF4OVS(C0810OooO0o.R7N8DF4OVS(C0810OooO0o.R7N8DF4OVS(C0810OooO0o.R7N8DF4OVS(C0810OooO0o.R7N8DF4OVS(C0810OooO0o.R7N8DF4OVS(Boolean.hashCode(this.exitAdEnabled) * 31, 31, this.exitNativeAdEnabled), 31, this.nativeBannerEnabled), 31, this.isCollapsible), 31, this.docBackIntEnable), 31, this.showOpenAdAfterPermission), 31, this.showNativeAdInList);
            }

            public final boolean isCollapsible() {
                return this.isCollapsible;
            }

            @NotNull
            public String toString() {
                StringBuilder sb = new StringBuilder("Home(exitAdEnabled=");
                sb.append(this.exitAdEnabled);
                sb.append(", exitNativeAdEnabled=");
                sb.append(this.exitNativeAdEnabled);
                sb.append(", nativeBannerEnabled=");
                sb.append(this.nativeBannerEnabled);
                sb.append(", isCollapsible=");
                sb.append(this.isCollapsible);
                sb.append(", docBackIntEnable=");
                sb.append(this.docBackIntEnable);
                sb.append(", showOpenAdAfterPermission=");
                sb.append(this.showOpenAdAfterPermission);
                sb.append(", showNativeAdInList=");
                sb.append(this.showNativeAdInList);
                sb.append(", homeListAdInterval=");
                return C2371HISPj7KHQ7.OooO0Oo(sb, this.homeListAdInterval, ')');
            }

            public Home(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i) {
                this.exitAdEnabled = z;
                this.exitNativeAdEnabled = z2;
                this.nativeBannerEnabled = z3;
                this.isCollapsible = z4;
                this.docBackIntEnable = z5;
                this.showOpenAdAfterPermission = z6;
                this.showNativeAdInList = z7;
                this.homeListAdInterval = i;
            }

            /* JADX WARNING: Illegal instructions before constructor call */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public /* synthetic */ Home(boolean r10, boolean r11, boolean r12, boolean r13, boolean r14, boolean r15, boolean r16, int r17, int r18, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r19) {
                /*
                    r9 = this;
                    r0 = r18
                    r1 = r0 & 1
                    r2 = 1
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
                    if (r8 == 0) goto L_0x0032
                    goto L_0x0034
                L_0x0032:
                    r2 = r16
                L_0x0034:
                    r0 = r0 & 128(0x80, float:1.794E-43)
                    if (r0 == 0) goto L_0x003a
                    r0 = 3
                    goto L_0x003c
                L_0x003a:
                    r0 = r17
                L_0x003c:
                    r10 = r9
                    r11 = r1
                    r12 = r3
                    r13 = r4
                    r14 = r5
                    r15 = r6
                    r16 = r7
                    r17 = r2
                    r18 = r0
                    r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel.Control.Home.<init>(boolean, boolean, boolean, boolean, boolean, boolean, boolean, int, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
            }
        }

        @Keep
        public static final class ImageToPdf {
            @SerializedName("native_banner_enabled")
            private final boolean nativeBannerEnabled;
            @SerializedName("preview_native_banner_enabled")
            private final boolean previewNativeBannerEnabled;

            public ImageToPdf() {
                this(false, false, 3, (C8263OyIbF7L6XB) null);
            }

            public static /* synthetic */ ImageToPdf copy$default(ImageToPdf imageToPdf, boolean z, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = imageToPdf.nativeBannerEnabled;
                }
                if ((i & 2) != 0) {
                    z2 = imageToPdf.previewNativeBannerEnabled;
                }
                return imageToPdf.copy(z, z2);
            }

            public final boolean component1() {
                return this.nativeBannerEnabled;
            }

            public final boolean component2() {
                return this.previewNativeBannerEnabled;
            }

            @NotNull
            public final ImageToPdf copy(boolean z, boolean z2) {
                return new ImageToPdf(z, z2);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ImageToPdf)) {
                    return false;
                }
                ImageToPdf imageToPdf = (ImageToPdf) obj;
                return this.nativeBannerEnabled == imageToPdf.nativeBannerEnabled && this.previewNativeBannerEnabled == imageToPdf.previewNativeBannerEnabled;
            }

            public final boolean getNativeBannerEnabled() {
                return this.nativeBannerEnabled;
            }

            public final boolean getPreviewNativeBannerEnabled() {
                return this.previewNativeBannerEnabled;
            }

            public int hashCode() {
                return Boolean.hashCode(this.previewNativeBannerEnabled) + (Boolean.hashCode(this.nativeBannerEnabled) * 31);
            }

            @NotNull
            public String toString() {
                StringBuilder sb = new StringBuilder("ImageToPdf(nativeBannerEnabled=");
                sb.append(this.nativeBannerEnabled);
                sb.append(", previewNativeBannerEnabled=");
                return C2371HISPj7KHQ7.OooO0oo(sb, this.previewNativeBannerEnabled, ')');
            }

            public ImageToPdf(boolean z, boolean z2) {
                this.nativeBannerEnabled = z;
                this.previewNativeBannerEnabled = z2;
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ ImageToPdf(boolean z, boolean z2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
                this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2);
            }
        }

        @Keep
        public static final class MergePdf {
            @SerializedName("native_banner_enabled")
            private final boolean nativeBannerEnabled;

            public MergePdf() {
                this(false, 1, (C8263OyIbF7L6XB) null);
            }

            public static /* synthetic */ MergePdf copy$default(MergePdf mergePdf, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = mergePdf.nativeBannerEnabled;
                }
                return mergePdf.copy(z);
            }

            public final boolean component1() {
                return this.nativeBannerEnabled;
            }

            @NotNull
            public final MergePdf copy(boolean z) {
                return new MergePdf(z);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof MergePdf) && this.nativeBannerEnabled == ((MergePdf) obj).nativeBannerEnabled;
            }

            public final boolean getNativeBannerEnabled() {
                return this.nativeBannerEnabled;
            }

            public int hashCode() {
                return Boolean.hashCode(this.nativeBannerEnabled);
            }

            @NotNull
            public String toString() {
                return C2371HISPj7KHQ7.OooO0oo(new StringBuilder("MergePdf(nativeBannerEnabled="), this.nativeBannerEnabled, ')');
            }

            public MergePdf(boolean z) {
                this.nativeBannerEnabled = z;
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ MergePdf(boolean z, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
                this((i & 1) != 0 ? true : z);
            }
        }

        @Keep
        public static final class MergePdfReorder {
            @SerializedName("interstitial_enabled")
            private final boolean interstitialEnabled;
            @SerializedName("native_banner_enabled")
            private final boolean nativeBannerEnabled;

            public MergePdfReorder() {
                this(false, false, 3, (C8263OyIbF7L6XB) null);
            }

            public static /* synthetic */ MergePdfReorder copy$default(MergePdfReorder mergePdfReorder, boolean z, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = mergePdfReorder.nativeBannerEnabled;
                }
                if ((i & 2) != 0) {
                    z2 = mergePdfReorder.interstitialEnabled;
                }
                return mergePdfReorder.copy(z, z2);
            }

            public final boolean component1() {
                return this.nativeBannerEnabled;
            }

            public final boolean component2() {
                return this.interstitialEnabled;
            }

            @NotNull
            public final MergePdfReorder copy(boolean z, boolean z2) {
                return new MergePdfReorder(z, z2);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof MergePdfReorder)) {
                    return false;
                }
                MergePdfReorder mergePdfReorder = (MergePdfReorder) obj;
                return this.nativeBannerEnabled == mergePdfReorder.nativeBannerEnabled && this.interstitialEnabled == mergePdfReorder.interstitialEnabled;
            }

            public final boolean getInterstitialEnabled() {
                return this.interstitialEnabled;
            }

            public final boolean getNativeBannerEnabled() {
                return this.nativeBannerEnabled;
            }

            public int hashCode() {
                return Boolean.hashCode(this.interstitialEnabled) + (Boolean.hashCode(this.nativeBannerEnabled) * 31);
            }

            @NotNull
            public String toString() {
                StringBuilder sb = new StringBuilder("MergePdfReorder(nativeBannerEnabled=");
                sb.append(this.nativeBannerEnabled);
                sb.append(", interstitialEnabled=");
                return C2371HISPj7KHQ7.OooO0oo(sb, this.interstitialEnabled, ')');
            }

            public MergePdfReorder(boolean z, boolean z2) {
                this.nativeBannerEnabled = z;
                this.interstitialEnabled = z2;
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ MergePdfReorder(boolean z, boolean z2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
                this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2);
            }
        }

        @Keep
        public static final class OnBoarding {
            @SerializedName("full_screen_native")
            private final boolean fullScreenNativeEnabled;
            @SerializedName("full_screen_session_2_native")
            private final boolean fullScreenNativeEnabledSession02;
            @SerializedName("native_banner_one")
            private final boolean nativeBanner01Enabled;
            @SerializedName("native_banner_two")
            private final boolean nativeBanner02Enabled;
            @SerializedName("native_banner_three")
            private final boolean nativeBanner03Enabled;
            @SerializedName("onboarding_paywall_native")
            private final boolean paywallNativeEnabled;
            @SerializedName("onboarding_permission_native")
            private final boolean permissionNativeEnabled;

            public OnBoarding() {
                this(false, false, false, false, false, false, false, 127, (C8263OyIbF7L6XB) null);
            }

            public static /* synthetic */ OnBoarding copy$default(OnBoarding onBoarding, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = onBoarding.nativeBanner01Enabled;
                }
                if ((i & 2) != 0) {
                    z2 = onBoarding.nativeBanner02Enabled;
                }
                boolean z8 = z2;
                if ((i & 4) != 0) {
                    z3 = onBoarding.nativeBanner03Enabled;
                }
                boolean z9 = z3;
                if ((i & 8) != 0) {
                    z4 = onBoarding.fullScreenNativeEnabled;
                }
                boolean z10 = z4;
                if ((i & 16) != 0) {
                    z5 = onBoarding.paywallNativeEnabled;
                }
                boolean z11 = z5;
                if ((i & 32) != 0) {
                    z6 = onBoarding.permissionNativeEnabled;
                }
                boolean z12 = z6;
                if ((i & 64) != 0) {
                    z7 = onBoarding.fullScreenNativeEnabledSession02;
                }
                return onBoarding.copy(z, z8, z9, z10, z11, z12, z7);
            }

            public final boolean component1() {
                return this.nativeBanner01Enabled;
            }

            public final boolean component2() {
                return this.nativeBanner02Enabled;
            }

            public final boolean component3() {
                return this.nativeBanner03Enabled;
            }

            public final boolean component4() {
                return this.fullScreenNativeEnabled;
            }

            public final boolean component5() {
                return this.paywallNativeEnabled;
            }

            public final boolean component6() {
                return this.permissionNativeEnabled;
            }

            public final boolean component7() {
                return this.fullScreenNativeEnabledSession02;
            }

            @NotNull
            public final OnBoarding copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
                return new OnBoarding(z, z2, z3, z4, z5, z6, z7);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof OnBoarding)) {
                    return false;
                }
                OnBoarding onBoarding = (OnBoarding) obj;
                return this.nativeBanner01Enabled == onBoarding.nativeBanner01Enabled && this.nativeBanner02Enabled == onBoarding.nativeBanner02Enabled && this.nativeBanner03Enabled == onBoarding.nativeBanner03Enabled && this.fullScreenNativeEnabled == onBoarding.fullScreenNativeEnabled && this.paywallNativeEnabled == onBoarding.paywallNativeEnabled && this.permissionNativeEnabled == onBoarding.permissionNativeEnabled && this.fullScreenNativeEnabledSession02 == onBoarding.fullScreenNativeEnabledSession02;
            }

            public final boolean getFullScreenNativeEnabled() {
                return this.fullScreenNativeEnabled;
            }

            public final boolean getFullScreenNativeEnabledSession02() {
                return this.fullScreenNativeEnabledSession02;
            }

            public final boolean getNativeBanner01Enabled() {
                return this.nativeBanner01Enabled;
            }

            public final boolean getNativeBanner02Enabled() {
                return this.nativeBanner02Enabled;
            }

            public final boolean getNativeBanner03Enabled() {
                return this.nativeBanner03Enabled;
            }

            public final boolean getPaywallNativeEnabled() {
                return this.paywallNativeEnabled;
            }

            public final boolean getPermissionNativeEnabled() {
                return this.permissionNativeEnabled;
            }

            public int hashCode() {
                return Boolean.hashCode(this.fullScreenNativeEnabledSession02) + C0810OooO0o.R7N8DF4OVS(C0810OooO0o.R7N8DF4OVS(C0810OooO0o.R7N8DF4OVS(C0810OooO0o.R7N8DF4OVS(C0810OooO0o.R7N8DF4OVS(Boolean.hashCode(this.nativeBanner01Enabled) * 31, 31, this.nativeBanner02Enabled), 31, this.nativeBanner03Enabled), 31, this.fullScreenNativeEnabled), 31, this.paywallNativeEnabled), 31, this.permissionNativeEnabled);
            }

            @NotNull
            public String toString() {
                StringBuilder sb = new StringBuilder("OnBoarding(nativeBanner01Enabled=");
                sb.append(this.nativeBanner01Enabled);
                sb.append(", nativeBanner02Enabled=");
                sb.append(this.nativeBanner02Enabled);
                sb.append(", nativeBanner03Enabled=");
                sb.append(this.nativeBanner03Enabled);
                sb.append(", fullScreenNativeEnabled=");
                sb.append(this.fullScreenNativeEnabled);
                sb.append(", paywallNativeEnabled=");
                sb.append(this.paywallNativeEnabled);
                sb.append(", permissionNativeEnabled=");
                sb.append(this.permissionNativeEnabled);
                sb.append(", fullScreenNativeEnabledSession02=");
                return C2371HISPj7KHQ7.OooO0oo(sb, this.fullScreenNativeEnabledSession02, ')');
            }

            public OnBoarding(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
                this.nativeBanner01Enabled = z;
                this.nativeBanner02Enabled = z2;
                this.nativeBanner03Enabled = z3;
                this.fullScreenNativeEnabled = z4;
                this.paywallNativeEnabled = z5;
                this.permissionNativeEnabled = z6;
                this.fullScreenNativeEnabledSession02 = z7;
            }

            /* JADX WARNING: Illegal instructions before constructor call */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public /* synthetic */ OnBoarding(boolean r6, boolean r7, boolean r8, boolean r9, boolean r10, boolean r11, boolean r12, int r13, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r14) {
                /*
                    r5 = this;
                    r14 = r13 & 1
                    r0 = 1
                    if (r14 == 0) goto L_0x0007
                    r14 = r0
                    goto L_0x0008
                L_0x0007:
                    r14 = r6
                L_0x0008:
                    r6 = r13 & 2
                    if (r6 == 0) goto L_0x000e
                    r1 = r0
                    goto L_0x000f
                L_0x000e:
                    r1 = r7
                L_0x000f:
                    r6 = r13 & 4
                    if (r6 == 0) goto L_0x0015
                    r2 = r0
                    goto L_0x0016
                L_0x0015:
                    r2 = r8
                L_0x0016:
                    r6 = r13 & 8
                    if (r6 == 0) goto L_0x001c
                    r3 = r0
                    goto L_0x001d
                L_0x001c:
                    r3 = r9
                L_0x001d:
                    r6 = r13 & 16
                    if (r6 == 0) goto L_0x0023
                    r4 = r0
                    goto L_0x0024
                L_0x0023:
                    r4 = r10
                L_0x0024:
                    r6 = r13 & 32
                    if (r6 == 0) goto L_0x0029
                    goto L_0x002a
                L_0x0029:
                    r0 = r11
                L_0x002a:
                    r6 = r13 & 64
                    if (r6 == 0) goto L_0x002f
                    r12 = 0
                L_0x002f:
                    r13 = r12
                    r6 = r5
                    r7 = r14
                    r8 = r1
                    r9 = r2
                    r10 = r3
                    r11 = r4
                    r12 = r0
                    r6.<init>(r7, r8, r9, r10, r11, r12, r13)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel.Control.OnBoarding.<init>(boolean, boolean, boolean, boolean, boolean, boolean, boolean, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
            }
        }

        @Keep
        public static final class Search {
            @SerializedName("native_banner_enabled")
            private final boolean nativeBannerEnabled;

            public Search() {
                this(false, 1, (C8263OyIbF7L6XB) null);
            }

            public static /* synthetic */ Search copy$default(Search search, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = search.nativeBannerEnabled;
                }
                return search.copy(z);
            }

            public final boolean component1() {
                return this.nativeBannerEnabled;
            }

            @NotNull
            public final Search copy(boolean z) {
                return new Search(z);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Search) && this.nativeBannerEnabled == ((Search) obj).nativeBannerEnabled;
            }

            public final boolean getNativeBannerEnabled() {
                return this.nativeBannerEnabled;
            }

            public int hashCode() {
                return Boolean.hashCode(this.nativeBannerEnabled);
            }

            @NotNull
            public String toString() {
                return C2371HISPj7KHQ7.OooO0oo(new StringBuilder("Search(nativeBannerEnabled="), this.nativeBannerEnabled, ')');
            }

            public Search(boolean z) {
                this.nativeBannerEnabled = z;
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ Search(boolean z, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
                this((i & 1) != 0 ? true : z);
            }
        }

        @Keep
        public static final class SelectPdf {
            @SerializedName("interstitial_enabled")
            private final boolean interstitialEnabled;
            @SerializedName("native_banner_enabled")
            private final boolean nativeBannerEnabled;

            public SelectPdf() {
                this(false, false, 3, (C8263OyIbF7L6XB) null);
            }

            public static /* synthetic */ SelectPdf copy$default(SelectPdf selectPdf, boolean z, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = selectPdf.nativeBannerEnabled;
                }
                if ((i & 2) != 0) {
                    z2 = selectPdf.interstitialEnabled;
                }
                return selectPdf.copy(z, z2);
            }

            public final boolean component1() {
                return this.nativeBannerEnabled;
            }

            public final boolean component2() {
                return this.interstitialEnabled;
            }

            @NotNull
            public final SelectPdf copy(boolean z, boolean z2) {
                return new SelectPdf(z, z2);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SelectPdf)) {
                    return false;
                }
                SelectPdf selectPdf = (SelectPdf) obj;
                return this.nativeBannerEnabled == selectPdf.nativeBannerEnabled && this.interstitialEnabled == selectPdf.interstitialEnabled;
            }

            public final boolean getInterstitialEnabled() {
                return this.interstitialEnabled;
            }

            public final boolean getNativeBannerEnabled() {
                return this.nativeBannerEnabled;
            }

            public int hashCode() {
                return Boolean.hashCode(this.interstitialEnabled) + (Boolean.hashCode(this.nativeBannerEnabled) * 31);
            }

            @NotNull
            public String toString() {
                StringBuilder sb = new StringBuilder("SelectPdf(nativeBannerEnabled=");
                sb.append(this.nativeBannerEnabled);
                sb.append(", interstitialEnabled=");
                return C2371HISPj7KHQ7.OooO0oo(sb, this.interstitialEnabled, ')');
            }

            public SelectPdf(boolean z, boolean z2) {
                this.nativeBannerEnabled = z;
                this.interstitialEnabled = z2;
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ SelectPdf(boolean z, boolean z2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
                this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2);
            }
        }

        @Keep
        public static final class Settings {
            @SerializedName("native_banner_enabled")
            private final boolean nativeBannerEnabled;
            @SerializedName("use_collapsible_banner")
            private final boolean useCollapsibleBanner;

            public Settings() {
                this(false, false, 3, (C8263OyIbF7L6XB) null);
            }

            public static /* synthetic */ Settings copy$default(Settings settings, boolean z, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = settings.nativeBannerEnabled;
                }
                if ((i & 2) != 0) {
                    z2 = settings.useCollapsibleBanner;
                }
                return settings.copy(z, z2);
            }

            public final boolean component1() {
                return this.nativeBannerEnabled;
            }

            public final boolean component2() {
                return this.useCollapsibleBanner;
            }

            @NotNull
            public final Settings copy(boolean z, boolean z2) {
                return new Settings(z, z2);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Settings)) {
                    return false;
                }
                Settings settings = (Settings) obj;
                return this.nativeBannerEnabled == settings.nativeBannerEnabled && this.useCollapsibleBanner == settings.useCollapsibleBanner;
            }

            public final boolean getNativeBannerEnabled() {
                return this.nativeBannerEnabled;
            }

            public final boolean getUseCollapsibleBanner() {
                return this.useCollapsibleBanner;
            }

            public int hashCode() {
                return Boolean.hashCode(this.useCollapsibleBanner) + (Boolean.hashCode(this.nativeBannerEnabled) * 31);
            }

            @NotNull
            public String toString() {
                StringBuilder sb = new StringBuilder("Settings(nativeBannerEnabled=");
                sb.append(this.nativeBannerEnabled);
                sb.append(", useCollapsibleBanner=");
                return C2371HISPj7KHQ7.OooO0oo(sb, this.useCollapsibleBanner, ')');
            }

            public Settings(boolean z, boolean z2) {
                this.nativeBannerEnabled = z;
                this.useCollapsibleBanner = z2;
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ Settings(boolean z, boolean z2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
                this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2);
            }
        }

        @Keep
        public static final class Splash {
            @SerializedName("banner")
            private final boolean bannerEnabled;
            @SerializedName("interstitial")
            private final boolean interstitialEnabled;

            public Splash() {
                this(false, false, 3, (C8263OyIbF7L6XB) null);
            }

            public static /* synthetic */ Splash copy$default(Splash splash, boolean z, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = splash.interstitialEnabled;
                }
                if ((i & 2) != 0) {
                    z2 = splash.bannerEnabled;
                }
                return splash.copy(z, z2);
            }

            public final boolean component1() {
                return this.interstitialEnabled;
            }

            public final boolean component2() {
                return this.bannerEnabled;
            }

            @NotNull
            public final Splash copy(boolean z, boolean z2) {
                return new Splash(z, z2);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Splash)) {
                    return false;
                }
                Splash splash = (Splash) obj;
                return this.interstitialEnabled == splash.interstitialEnabled && this.bannerEnabled == splash.bannerEnabled;
            }

            public final boolean getBannerEnabled() {
                return this.bannerEnabled;
            }

            public final boolean getInterstitialEnabled() {
                return this.interstitialEnabled;
            }

            public int hashCode() {
                return Boolean.hashCode(this.bannerEnabled) + (Boolean.hashCode(this.interstitialEnabled) * 31);
            }

            @NotNull
            public String toString() {
                StringBuilder sb = new StringBuilder("Splash(interstitialEnabled=");
                sb.append(this.interstitialEnabled);
                sb.append(", bannerEnabled=");
                return C2371HISPj7KHQ7.OooO0oo(sb, this.bannerEnabled, ')');
            }

            public Splash(boolean z, boolean z2) {
                this.interstitialEnabled = z;
                this.bannerEnabled = z2;
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ Splash(boolean z, boolean z2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
                this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2);
            }
        }

        @Keep
        public static final class SplitPdf {
            @SerializedName("interstitial_enabled")
            private final boolean interstitialEnabled;
            @SerializedName("native_banner_enabled")
            private final boolean nativeBannerEnabled;

            public SplitPdf() {
                this(false, false, 3, (C8263OyIbF7L6XB) null);
            }

            public static /* synthetic */ SplitPdf copy$default(SplitPdf splitPdf, boolean z, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = splitPdf.nativeBannerEnabled;
                }
                if ((i & 2) != 0) {
                    z2 = splitPdf.interstitialEnabled;
                }
                return splitPdf.copy(z, z2);
            }

            public final boolean component1() {
                return this.nativeBannerEnabled;
            }

            public final boolean component2() {
                return this.interstitialEnabled;
            }

            @NotNull
            public final SplitPdf copy(boolean z, boolean z2) {
                return new SplitPdf(z, z2);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SplitPdf)) {
                    return false;
                }
                SplitPdf splitPdf = (SplitPdf) obj;
                return this.nativeBannerEnabled == splitPdf.nativeBannerEnabled && this.interstitialEnabled == splitPdf.interstitialEnabled;
            }

            public final boolean getInterstitialEnabled() {
                return this.interstitialEnabled;
            }

            public final boolean getNativeBannerEnabled() {
                return this.nativeBannerEnabled;
            }

            public int hashCode() {
                return Boolean.hashCode(this.interstitialEnabled) + (Boolean.hashCode(this.nativeBannerEnabled) * 31);
            }

            @NotNull
            public String toString() {
                StringBuilder sb = new StringBuilder("SplitPdf(nativeBannerEnabled=");
                sb.append(this.nativeBannerEnabled);
                sb.append(", interstitialEnabled=");
                return C2371HISPj7KHQ7.OooO0oo(sb, this.interstitialEnabled, ')');
            }

            public SplitPdf(boolean z, boolean z2) {
                this.nativeBannerEnabled = z;
                this.interstitialEnabled = z2;
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ SplitPdf(boolean z, boolean z2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
                this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2);
            }
        }

        @Keep
        public static final class Theme {
            @SerializedName("native_banner_enabled")
            private final boolean nativeBannerEnabled;

            public Theme() {
                this(false, 1, (C8263OyIbF7L6XB) null);
            }

            public static /* synthetic */ Theme copy$default(Theme theme, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = theme.nativeBannerEnabled;
                }
                return theme.copy(z);
            }

            public final boolean component1() {
                return this.nativeBannerEnabled;
            }

            @NotNull
            public final Theme copy(boolean z) {
                return new Theme(z);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Theme) && this.nativeBannerEnabled == ((Theme) obj).nativeBannerEnabled;
            }

            public final boolean getNativeBannerEnabled() {
                return this.nativeBannerEnabled;
            }

            public int hashCode() {
                return Boolean.hashCode(this.nativeBannerEnabled);
            }

            @NotNull
            public String toString() {
                return C2371HISPj7KHQ7.OooO0oo(new StringBuilder("Theme(nativeBannerEnabled="), this.nativeBannerEnabled, ')');
            }

            public Theme(boolean z) {
                this.nativeBannerEnabled = z;
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ Theme(boolean z, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
                this((i & 1) != 0 ? true : z);
            }
        }

        @Keep
        public static final class Tools {
            @SerializedName("interstitial_enabled")
            private final boolean interstitialEnabled;
            @SerializedName("native_banner_enabled")
            private final boolean nativeBannerEnabled;

            public Tools() {
                this(false, false, 3, (C8263OyIbF7L6XB) null);
            }

            public static /* synthetic */ Tools copy$default(Tools tools, boolean z, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = tools.nativeBannerEnabled;
                }
                if ((i & 2) != 0) {
                    z2 = tools.interstitialEnabled;
                }
                return tools.copy(z, z2);
            }

            public final boolean component1() {
                return this.nativeBannerEnabled;
            }

            public final boolean component2() {
                return this.interstitialEnabled;
            }

            @NotNull
            public final Tools copy(boolean z, boolean z2) {
                return new Tools(z, z2);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Tools)) {
                    return false;
                }
                Tools tools = (Tools) obj;
                return this.nativeBannerEnabled == tools.nativeBannerEnabled && this.interstitialEnabled == tools.interstitialEnabled;
            }

            public final boolean getInterstitialEnabled() {
                return this.interstitialEnabled;
            }

            public final boolean getNativeBannerEnabled() {
                return this.nativeBannerEnabled;
            }

            public int hashCode() {
                return Boolean.hashCode(this.interstitialEnabled) + (Boolean.hashCode(this.nativeBannerEnabled) * 31);
            }

            @NotNull
            public String toString() {
                StringBuilder sb = new StringBuilder("Tools(nativeBannerEnabled=");
                sb.append(this.nativeBannerEnabled);
                sb.append(", interstitialEnabled=");
                return C2371HISPj7KHQ7.OooO0oo(sb, this.interstitialEnabled, ')');
            }

            public Tools(boolean z, boolean z2) {
                this.nativeBannerEnabled = z;
                this.interstitialEnabled = z2;
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ Tools(boolean z, boolean z2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
                this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2);
            }
        }

        public Control() {
            this((Splash) null, (AppLanguage) null, (OnBoarding) null, (Home) null, (Search) null, (Tools) null, (Settings) null, (Theme) null, (ImageToPdf) null, (ConvertPdf) null, (Congratulation) null, (SplitPdf) null, (SelectPdf) null, (EditPdf) null, (EditDocument) null, (MergePdf) null, (MergePdfReorder) null, (Caller) null, (AppScanScreen) null, (Common) null, 1048575, (C8263OyIbF7L6XB) null);
        }

        public static /* synthetic */ Control copy$default(Control control, Splash splash2, AppLanguage appLanguage2, OnBoarding onBoarding2, Home home, Search search, Tools tools, Settings settings, Theme theme, ImageToPdf imageToPdf, ConvertPdf convertPdf, Congratulation congratulation, SplitPdf splitPdf, SelectPdf selectPdf, EditPdf editPdf, EditDocument editDocument, MergePdf mergePdf, MergePdfReorder mergePdfReorder, Caller caller, AppScanScreen appScanScreen2, Common common, int i, Object obj) {
            Control control2 = control;
            int i2 = i;
            return control.copy((i2 & 1) != 0 ? control2.splash : splash2, (i2 & 2) != 0 ? control2.appLanguage : appLanguage2, (i2 & 4) != 0 ? control2.onBoarding : onBoarding2, (i2 & 8) != 0 ? control2.homeScreen : home, (i2 & 16) != 0 ? control2.searchScreen : search, (i2 & 32) != 0 ? control2.toolsScreen : tools, (i2 & 64) != 0 ? control2.settingsScreen : settings, (i2 & 128) != 0 ? control2.themeScreen : theme, (i2 & 256) != 0 ? control2.imageToPdfScreen : imageToPdf, (i2 & 512) != 0 ? control2.convertPdfScreen : convertPdf, (i2 & 1024) != 0 ? control2.congratulationScreen : congratulation, (i2 & 2048) != 0 ? control2.splitPdfScreen : splitPdf, (i2 & 4096) != 0 ? control2.selectPdfScreen : selectPdf, (i2 & 8192) != 0 ? control2.editPdfScreen : editPdf, (i2 & 16384) != 0 ? control2.editDocumentScreen : editDocument, (i2 & 32768) != 0 ? control2.mergePdfScreen : mergePdf, (i2 & 65536) != 0 ? control2.mergePdfReorderScreen : mergePdfReorder, (i2 & 131072) != 0 ? control2.callerScreen : caller, (i2 & 262144) != 0 ? control2.appScanScreen : appScanScreen2, (i2 & PDFWidget.PDF_CH_FIELD_IS_SORT) != 0 ? control2.commonScreen : common);
        }

        @NotNull
        public final Splash component1() {
            return this.splash;
        }

        @NotNull
        public final ConvertPdf component10() {
            return this.convertPdfScreen;
        }

        @NotNull
        public final Congratulation component11() {
            return this.congratulationScreen;
        }

        @NotNull
        public final SplitPdf component12() {
            return this.splitPdfScreen;
        }

        @NotNull
        public final SelectPdf component13() {
            return this.selectPdfScreen;
        }

        @NotNull
        public final EditPdf component14() {
            return this.editPdfScreen;
        }

        @NotNull
        public final EditDocument component15() {
            return this.editDocumentScreen;
        }

        @NotNull
        public final MergePdf component16() {
            return this.mergePdfScreen;
        }

        @NotNull
        public final MergePdfReorder component17() {
            return this.mergePdfReorderScreen;
        }

        @NotNull
        public final Caller component18() {
            return this.callerScreen;
        }

        @NotNull
        public final AppScanScreen component19() {
            return this.appScanScreen;
        }

        @NotNull
        public final AppLanguage component2() {
            return this.appLanguage;
        }

        @NotNull
        public final Common component20() {
            return this.commonScreen;
        }

        @NotNull
        public final OnBoarding component3() {
            return this.onBoarding;
        }

        @NotNull
        public final Home component4() {
            return this.homeScreen;
        }

        @NotNull
        public final Search component5() {
            return this.searchScreen;
        }

        @NotNull
        public final Tools component6() {
            return this.toolsScreen;
        }

        @NotNull
        public final Settings component7() {
            return this.settingsScreen;
        }

        @NotNull
        public final Theme component8() {
            return this.themeScreen;
        }

        @NotNull
        public final ImageToPdf component9() {
            return this.imageToPdfScreen;
        }

        @NotNull
        public final Control copy(@NotNull Splash splash2, @NotNull AppLanguage appLanguage2, @NotNull OnBoarding onBoarding2, @NotNull Home home, @NotNull Search search, @NotNull Tools tools, @NotNull Settings settings, @NotNull Theme theme, @NotNull ImageToPdf imageToPdf, @NotNull ConvertPdf convertPdf, @NotNull Congratulation congratulation, @NotNull SplitPdf splitPdf, @NotNull SelectPdf selectPdf, @NotNull EditPdf editPdf, @NotNull EditDocument editDocument, @NotNull MergePdf mergePdf, @NotNull MergePdfReorder mergePdfReorder, @NotNull Caller caller, @NotNull AppScanScreen appScanScreen2, @NotNull Common common) {
            Splash splash3 = splash2;
            C8255OooO0o0.OooOOO0(splash3, "splash");
            C8255OooO0o0.OooOOO0(appLanguage2, "appLanguage");
            C8255OooO0o0.OooOOO0(onBoarding2, "onBoarding");
            C8255OooO0o0.OooOOO0(home, "homeScreen");
            C8255OooO0o0.OooOOO0(search, "searchScreen");
            C8255OooO0o0.OooOOO0(tools, "toolsScreen");
            C8255OooO0o0.OooOOO0(settings, "settingsScreen");
            C8255OooO0o0.OooOOO0(theme, "themeScreen");
            C8255OooO0o0.OooOOO0(imageToPdf, "imageToPdfScreen");
            C8255OooO0o0.OooOOO0(convertPdf, "convertPdfScreen");
            C8255OooO0o0.OooOOO0(congratulation, "congratulationScreen");
            C8255OooO0o0.OooOOO0(splitPdf, "splitPdfScreen");
            C8255OooO0o0.OooOOO0(selectPdf, "selectPdfScreen");
            C8255OooO0o0.OooOOO0(editPdf, "editPdfScreen");
            C8255OooO0o0.OooOOO0(editDocument, "editDocumentScreen");
            C8255OooO0o0.OooOOO0(mergePdf, "mergePdfScreen");
            C8255OooO0o0.OooOOO0(mergePdfReorder, "mergePdfReorderScreen");
            C8255OooO0o0.OooOOO0(caller, "callerScreen");
            C8255OooO0o0.OooOOO0(appScanScreen2, "appScanScreen");
            C8255OooO0o0.OooOOO0(common, "commonScreen");
            return new Control(splash3, appLanguage2, onBoarding2, home, search, tools, settings, theme, imageToPdf, convertPdf, congratulation, splitPdf, selectPdf, editPdf, editDocument, mergePdf, mergePdfReorder, caller, appScanScreen2, common);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Control)) {
                return false;
            }
            Control control = (Control) obj;
            return C8255OooO0o0.OooO0o(this.splash, control.splash) && C8255OooO0o0.OooO0o(this.appLanguage, control.appLanguage) && C8255OooO0o0.OooO0o(this.onBoarding, control.onBoarding) && C8255OooO0o0.OooO0o(this.homeScreen, control.homeScreen) && C8255OooO0o0.OooO0o(this.searchScreen, control.searchScreen) && C8255OooO0o0.OooO0o(this.toolsScreen, control.toolsScreen) && C8255OooO0o0.OooO0o(this.settingsScreen, control.settingsScreen) && C8255OooO0o0.OooO0o(this.themeScreen, control.themeScreen) && C8255OooO0o0.OooO0o(this.imageToPdfScreen, control.imageToPdfScreen) && C8255OooO0o0.OooO0o(this.convertPdfScreen, control.convertPdfScreen) && C8255OooO0o0.OooO0o(this.congratulationScreen, control.congratulationScreen) && C8255OooO0o0.OooO0o(this.splitPdfScreen, control.splitPdfScreen) && C8255OooO0o0.OooO0o(this.selectPdfScreen, control.selectPdfScreen) && C8255OooO0o0.OooO0o(this.editPdfScreen, control.editPdfScreen) && C8255OooO0o0.OooO0o(this.editDocumentScreen, control.editDocumentScreen) && C8255OooO0o0.OooO0o(this.mergePdfScreen, control.mergePdfScreen) && C8255OooO0o0.OooO0o(this.mergePdfReorderScreen, control.mergePdfReorderScreen) && C8255OooO0o0.OooO0o(this.callerScreen, control.callerScreen) && C8255OooO0o0.OooO0o(this.appScanScreen, control.appScanScreen) && C8255OooO0o0.OooO0o(this.commonScreen, control.commonScreen);
        }

        @NotNull
        public final AppLanguage getAppLanguage() {
            return this.appLanguage;
        }

        @NotNull
        public final AppScanScreen getAppScanScreen() {
            return this.appScanScreen;
        }

        @NotNull
        public final Caller getCallerScreen() {
            return this.callerScreen;
        }

        @NotNull
        public final Common getCommonScreen() {
            return this.commonScreen;
        }

        @NotNull
        public final Congratulation getCongratulationScreen() {
            return this.congratulationScreen;
        }

        @NotNull
        public final ConvertPdf getConvertPdfScreen() {
            return this.convertPdfScreen;
        }

        @NotNull
        public final EditDocument getEditDocumentScreen() {
            return this.editDocumentScreen;
        }

        @NotNull
        public final EditPdf getEditPdfScreen() {
            return this.editPdfScreen;
        }

        @NotNull
        public final Home getHomeScreen() {
            return this.homeScreen;
        }

        @NotNull
        public final ImageToPdf getImageToPdfScreen() {
            return this.imageToPdfScreen;
        }

        @NotNull
        public final MergePdfReorder getMergePdfReorderScreen() {
            return this.mergePdfReorderScreen;
        }

        @NotNull
        public final MergePdf getMergePdfScreen() {
            return this.mergePdfScreen;
        }

        @NotNull
        public final OnBoarding getOnBoarding() {
            return this.onBoarding;
        }

        @NotNull
        public final Search getSearchScreen() {
            return this.searchScreen;
        }

        @NotNull
        public final SelectPdf getSelectPdfScreen() {
            return this.selectPdfScreen;
        }

        @NotNull
        public final Settings getSettingsScreen() {
            return this.settingsScreen;
        }

        @NotNull
        public final Splash getSplash() {
            return this.splash;
        }

        @NotNull
        public final SplitPdf getSplitPdfScreen() {
            return this.splitPdfScreen;
        }

        @NotNull
        public final Theme getThemeScreen() {
            return this.themeScreen;
        }

        @NotNull
        public final Tools getToolsScreen() {
            return this.toolsScreen;
        }

        public int hashCode() {
            int hashCode = this.appLanguage.hashCode();
            int hashCode2 = this.onBoarding.hashCode();
            int hashCode3 = this.homeScreen.hashCode();
            int hashCode4 = this.searchScreen.hashCode();
            int hashCode5 = this.toolsScreen.hashCode();
            int hashCode6 = this.settingsScreen.hashCode();
            int hashCode7 = this.themeScreen.hashCode();
            int hashCode8 = this.imageToPdfScreen.hashCode();
            int hashCode9 = this.convertPdfScreen.hashCode();
            int hashCode10 = this.congratulationScreen.hashCode();
            int hashCode11 = this.splitPdfScreen.hashCode();
            int hashCode12 = this.selectPdfScreen.hashCode();
            int hashCode13 = this.editPdfScreen.hashCode();
            int hashCode14 = this.editDocumentScreen.hashCode();
            int hashCode15 = this.mergePdfScreen.hashCode();
            int hashCode16 = this.mergePdfReorderScreen.hashCode();
            int hashCode17 = this.callerScreen.hashCode();
            int hashCode18 = this.appScanScreen.hashCode();
            return this.commonScreen.hashCode() + ((hashCode18 + ((hashCode17 + ((hashCode16 + ((hashCode15 + ((hashCode14 + ((hashCode13 + ((hashCode12 + ((hashCode11 + ((hashCode10 + ((hashCode9 + ((hashCode8 + ((hashCode7 + ((hashCode6 + ((hashCode5 + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + (this.splash.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        }

        @NotNull
        public String toString() {
            return "Control(splash=" + this.splash + ", appLanguage=" + this.appLanguage + ", onBoarding=" + this.onBoarding + ", homeScreen=" + this.homeScreen + ", searchScreen=" + this.searchScreen + ", toolsScreen=" + this.toolsScreen + ", settingsScreen=" + this.settingsScreen + ", themeScreen=" + this.themeScreen + ", imageToPdfScreen=" + this.imageToPdfScreen + ", convertPdfScreen=" + this.convertPdfScreen + ", congratulationScreen=" + this.congratulationScreen + ", splitPdfScreen=" + this.splitPdfScreen + ", selectPdfScreen=" + this.selectPdfScreen + ", editPdfScreen=" + this.editPdfScreen + ", editDocumentScreen=" + this.editDocumentScreen + ", mergePdfScreen=" + this.mergePdfScreen + ", mergePdfReorderScreen=" + this.mergePdfReorderScreen + ", callerScreen=" + this.callerScreen + ", appScanScreen=" + this.appScanScreen + ", commonScreen=" + this.commonScreen + ')';
        }

        public Control(@NotNull Splash splash2, @NotNull AppLanguage appLanguage2, @NotNull OnBoarding onBoarding2, @NotNull Home home, @NotNull Search search, @NotNull Tools tools, @NotNull Settings settings, @NotNull Theme theme, @NotNull ImageToPdf imageToPdf, @NotNull ConvertPdf convertPdf, @NotNull Congratulation congratulation, @NotNull SplitPdf splitPdf, @NotNull SelectPdf selectPdf, @NotNull EditPdf editPdf, @NotNull EditDocument editDocument, @NotNull MergePdf mergePdf, @NotNull MergePdfReorder mergePdfReorder, @NotNull Caller caller, @NotNull AppScanScreen appScanScreen2, @NotNull Common common) {
            Splash splash3 = splash2;
            AppLanguage appLanguage3 = appLanguage2;
            OnBoarding onBoarding3 = onBoarding2;
            Home home2 = home;
            Search search2 = search;
            Tools tools2 = tools;
            Settings settings2 = settings;
            Theme theme2 = theme;
            ImageToPdf imageToPdf2 = imageToPdf;
            ConvertPdf convertPdf2 = convertPdf;
            Congratulation congratulation2 = congratulation;
            SplitPdf splitPdf2 = splitPdf;
            SelectPdf selectPdf2 = selectPdf;
            EditPdf editPdf2 = editPdf;
            MergePdf mergePdf2 = mergePdf;
            C8255OooO0o0.OooOOO0(splash3, "splash");
            C8255OooO0o0.OooOOO0(appLanguage3, "appLanguage");
            C8255OooO0o0.OooOOO0(onBoarding3, "onBoarding");
            C8255OooO0o0.OooOOO0(home2, "homeScreen");
            C8255OooO0o0.OooOOO0(search2, "searchScreen");
            C8255OooO0o0.OooOOO0(tools2, "toolsScreen");
            C8255OooO0o0.OooOOO0(settings2, "settingsScreen");
            C8255OooO0o0.OooOOO0(theme2, "themeScreen");
            C8255OooO0o0.OooOOO0(imageToPdf2, "imageToPdfScreen");
            C8255OooO0o0.OooOOO0(convertPdf2, "convertPdfScreen");
            C8255OooO0o0.OooOOO0(congratulation2, "congratulationScreen");
            C8255OooO0o0.OooOOO0(splitPdf2, "splitPdfScreen");
            C8255OooO0o0.OooOOO0(selectPdf2, "selectPdfScreen");
            C8255OooO0o0.OooOOO0(editPdf2, "editPdfScreen");
            C8255OooO0o0.OooOOO0(editDocument, "editDocumentScreen");
            C8255OooO0o0.OooOOO0(mergePdf, "mergePdfScreen");
            C8255OooO0o0.OooOOO0(mergePdfReorder, "mergePdfReorderScreen");
            C8255OooO0o0.OooOOO0(caller, "callerScreen");
            C8255OooO0o0.OooOOO0(appScanScreen2, "appScanScreen");
            C8255OooO0o0.OooOOO0(common, "commonScreen");
            this.splash = splash3;
            this.appLanguage = appLanguage3;
            this.onBoarding = onBoarding3;
            this.homeScreen = home2;
            this.searchScreen = search2;
            this.toolsScreen = tools2;
            this.settingsScreen = settings2;
            this.themeScreen = theme2;
            this.imageToPdfScreen = imageToPdf2;
            this.convertPdfScreen = convertPdf2;
            this.congratulationScreen = congratulation2;
            this.splitPdfScreen = splitPdf2;
            this.selectPdfScreen = selectPdf2;
            this.editPdfScreen = editPdf2;
            this.editDocumentScreen = editDocument;
            this.mergePdfScreen = mergePdf;
            this.mergePdfReorderScreen = mergePdfReorder;
            this.callerScreen = caller;
            this.appScanScreen = appScanScreen2;
            this.commonScreen = common;
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ Control(com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel.Control.Splash r27, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel.Control.AppLanguage r28, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel.Control.OnBoarding r29, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel.Control.Home r30, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel.Control.Search r31, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel.Control.Tools r32, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel.Control.Settings r33, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel.Control.Theme r34, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel.Control.ImageToPdf r35, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel.Control.ConvertPdf r36, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel.Control.Congratulation r37, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel.Control.SplitPdf r38, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel.Control.SelectPdf r39, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel.Control.EditPdf r40, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel.Control.EditDocument r41, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel.Control.MergePdf r42, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel.Control.MergePdfReorder r43, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel.Control.Caller r44, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel.Control.AppScanScreen r45, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel.Control.Common r46, int r47, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r48) {
            /*
                r26 = this;
                r0 = r47
                r1 = r0 & 1
                r2 = 3
                r3 = 0
                r4 = 0
                if (r1 == 0) goto L_0x000f
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Splash r1 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Splash
                r1.<init>(r4, r4, r2, r3)
                goto L_0x0011
            L_0x000f:
                r1 = r27
            L_0x0011:
                r5 = r0 & 2
                if (r5 == 0) goto L_0x0021
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$AppLanguage r5 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$AppLanguage
                r10 = 7
                r11 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r6 = r5
                r6.<init>(r7, r8, r9, r10, r11)
                goto L_0x0023
            L_0x0021:
                r5 = r28
            L_0x0023:
                r6 = r0 & 4
                if (r6 == 0) goto L_0x0039
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$OnBoarding r6 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$OnBoarding
                r15 = 127(0x7f, float:1.78E-43)
                r16 = 0
                r8 = 0
                r9 = 0
                r10 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r14 = 0
                r7 = r6
                r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16)
                goto L_0x003b
            L_0x0039:
                r6 = r29
            L_0x003b:
                r7 = r0 & 8
                if (r7 == 0) goto L_0x0053
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Home r7 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Home
                r17 = 255(0xff, float:3.57E-43)
                r18 = 0
                r9 = 0
                r10 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r14 = 0
                r15 = 0
                r16 = 0
                r8 = r7
                r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
                goto L_0x0055
            L_0x0053:
                r7 = r30
            L_0x0055:
                r8 = r0 & 16
                r9 = 1
                if (r8 == 0) goto L_0x0060
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Search r8 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Search
                r8.<init>(r4, r9, r3)
                goto L_0x0062
            L_0x0060:
                r8 = r31
            L_0x0062:
                r10 = r0 & 32
                if (r10 == 0) goto L_0x006c
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Tools r10 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Tools
                r10.<init>(r4, r4, r2, r3)
                goto L_0x006e
            L_0x006c:
                r10 = r32
            L_0x006e:
                r11 = r0 & 64
                if (r11 == 0) goto L_0x0078
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Settings r11 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Settings
                r11.<init>(r4, r4, r2, r3)
                goto L_0x007a
            L_0x0078:
                r11 = r33
            L_0x007a:
                r12 = r0 & 128(0x80, float:1.794E-43)
                if (r12 == 0) goto L_0x0084
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Theme r12 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Theme
                r12.<init>(r4, r9, r3)
                goto L_0x0086
            L_0x0084:
                r12 = r34
            L_0x0086:
                r13 = r0 & 256(0x100, float:3.59E-43)
                if (r13 == 0) goto L_0x0090
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$ImageToPdf r13 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$ImageToPdf
                r13.<init>(r4, r4, r2, r3)
                goto L_0x0092
            L_0x0090:
                r13 = r35
            L_0x0092:
                r14 = r0 & 512(0x200, float:7.175E-43)
                if (r14 == 0) goto L_0x009c
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$ConvertPdf r14 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$ConvertPdf
                r14.<init>(r4, r4, r2, r3)
                goto L_0x009e
            L_0x009c:
                r14 = r36
            L_0x009e:
                r15 = r0 & 1024(0x400, float:1.435E-42)
                if (r15 == 0) goto L_0x00a8
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Congratulation r15 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Congratulation
                r15.<init>(r4, r9, r3)
                goto L_0x00aa
            L_0x00a8:
                r15 = r37
            L_0x00aa:
                r9 = r0 & 2048(0x800, float:2.87E-42)
                if (r9 == 0) goto L_0x00b4
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$SplitPdf r9 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$SplitPdf
                r9.<init>(r4, r4, r2, r3)
                goto L_0x00b6
            L_0x00b4:
                r9 = r38
            L_0x00b6:
                r2 = r0 & 4096(0x1000, float:5.74E-42)
                if (r2 == 0) goto L_0x00c3
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$SelectPdf r2 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$SelectPdf
                r16 = r9
                r9 = 3
                r2.<init>(r4, r4, r9, r3)
                goto L_0x00c7
            L_0x00c3:
                r16 = r9
                r2 = r39
            L_0x00c7:
                r9 = r0 & 8192(0x2000, float:1.14794E-41)
                if (r9 == 0) goto L_0x00eb
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$EditPdf r9 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$EditPdf
                r17 = 15
                r18 = 0
                r19 = 0
                r20 = 0
                r21 = 0
                r22 = 0
                r28 = r9
                r29 = r19
                r30 = r20
                r31 = r21
                r32 = r22
                r33 = r17
                r34 = r18
                r28.<init>(r29, r30, r31, r32, r33, r34)
                goto L_0x00ed
            L_0x00eb:
                r9 = r40
            L_0x00ed:
                r3 = r0 & 16384(0x4000, float:2.2959E-41)
                if (r3 == 0) goto L_0x0111
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$EditDocument r3 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$EditDocument
                r18 = 15
                r19 = 0
                r20 = 0
                r21 = 0
                r22 = 0
                r23 = 0
                r28 = r3
                r29 = r20
                r30 = r21
                r31 = r22
                r32 = r23
                r33 = r18
                r34 = r19
                r28.<init>(r29, r30, r31, r32, r33, r34)
                goto L_0x0113
            L_0x0111:
                r3 = r41
            L_0x0113:
                r18 = 32768(0x8000, float:4.5918E-41)
                r18 = r0 & r18
                if (r18 == 0) goto L_0x0128
                r18 = r3
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$MergePdf r3 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$MergePdf
                r20 = r2
                r19 = r9
                r2 = 1
                r9 = 0
                r3.<init>(r4, r2, r9)
                goto L_0x0131
            L_0x0128:
                r20 = r2
                r18 = r3
                r19 = r9
                r9 = 0
                r3 = r42
            L_0x0131:
                r2 = 65536(0x10000, float:9.18355E-41)
                r2 = r2 & r0
                if (r2 == 0) goto L_0x013f
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$MergePdfReorder r2 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$MergePdfReorder
                r21 = r3
                r3 = 3
                r2.<init>(r4, r4, r3, r9)
                goto L_0x0143
            L_0x013f:
                r21 = r3
                r2 = r43
            L_0x0143:
                r3 = 131072(0x20000, float:1.83671E-40)
                r3 = r3 & r0
                if (r3 == 0) goto L_0x0163
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Caller r3 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Caller
                r9 = 7
                r22 = 0
                r23 = 0
                r24 = 0
                r25 = 0
                r28 = r3
                r29 = r23
                r30 = r24
                r31 = r25
                r32 = r9
                r33 = r22
                r28.<init>(r29, r30, r31, r32, r33)
                goto L_0x0165
            L_0x0163:
                r3 = r44
            L_0x0165:
                r9 = 262144(0x40000, float:3.67342E-40)
                r9 = r9 & r0
                if (r9 == 0) goto L_0x0176
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$AppScanScreen r9 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$AppScanScreen
                r17 = r2
                r22 = r3
                r2 = 1
                r3 = 0
                r9.<init>(r4, r2, r3)
                goto L_0x017d
            L_0x0176:
                r17 = r2
                r22 = r3
                r3 = 0
                r9 = r45
            L_0x017d:
                r2 = 524288(0x80000, float:7.34684E-40)
                r0 = r0 & r2
                if (r0 == 0) goto L_0x0189
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Common r0 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Common
                r2 = 3
                r0.<init>(r4, r4, r2, r3)
                goto L_0x018b
            L_0x0189:
                r0 = r46
            L_0x018b:
                r27 = r26
                r28 = r1
                r29 = r5
                r30 = r6
                r31 = r7
                r32 = r8
                r33 = r10
                r34 = r11
                r35 = r12
                r36 = r13
                r37 = r14
                r38 = r15
                r39 = r16
                r40 = r20
                r41 = r19
                r42 = r18
                r43 = r21
                r44 = r17
                r45 = r22
                r46 = r9
                r47 = r0
                r27.<init>(r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel.Control.<init>(com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Splash, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$AppLanguage, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$OnBoarding, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Home, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Search, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Tools, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Settings, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Theme, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$ImageToPdf, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$ConvertPdf, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Congratulation, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$SplitPdf, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$SelectPdf, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$EditPdf, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$EditDocument, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$MergePdf, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$MergePdfReorder, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Caller, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$AppScanScreen, com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Common, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
        }
    }

    @Keep
    public static final class Type {
        @SerializedName("app_language_ad_type")
        @NotNull
        private final String appLanguage;
        @SerializedName("big_screen_type")
        @NotNull
        private final String bigType;
        @SerializedName("home_exit_ad_type")
        @NotNull
        private final String homeExitAdType;
        @SerializedName("home_screen_ad_type")
        @NotNull
        private final String homeScreen;
        @SerializedName("onboard_screen_ad_type")
        @NotNull
        private final String onBoarding;
        @SerializedName("onboard_paywall_ad_type")
        @NotNull
        private final String onBoardingPaywall;
        @SerializedName("onboard_permission_ad_type")
        @NotNull
        private final String onBoardingPermission;
        @SerializedName("setting_screen_ad_type")
        @NotNull
        private final String settingAdType;
        @SerializedName("small_screen_type")
        @NotNull
        private final String smallType;

        public Type() {
            this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 511, (C8263OyIbF7L6XB) null);
        }

        public static /* synthetic */ Type copy$default(Type type, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, Object obj) {
            Type type2 = type;
            int i2 = i;
            return type.copy((i2 & 1) != 0 ? type2.appLanguage : str, (i2 & 2) != 0 ? type2.onBoarding : str2, (i2 & 4) != 0 ? type2.onBoardingPaywall : str3, (i2 & 8) != 0 ? type2.onBoardingPermission : str4, (i2 & 16) != 0 ? type2.homeScreen : str5, (i2 & 32) != 0 ? type2.bigType : str6, (i2 & 64) != 0 ? type2.smallType : str7, (i2 & 128) != 0 ? type2.homeExitAdType : str8, (i2 & 256) != 0 ? type2.settingAdType : str9);
        }

        @NotNull
        public final String component1() {
            return this.appLanguage;
        }

        @NotNull
        public final String component2() {
            return this.onBoarding;
        }

        @NotNull
        public final String component3() {
            return this.onBoardingPaywall;
        }

        @NotNull
        public final String component4() {
            return this.onBoardingPermission;
        }

        @NotNull
        public final String component5() {
            return this.homeScreen;
        }

        @NotNull
        public final String component6() {
            return this.bigType;
        }

        @NotNull
        public final String component7() {
            return this.smallType;
        }

        @NotNull
        public final String component8() {
            return this.homeExitAdType;
        }

        @NotNull
        public final String component9() {
            return this.settingAdType;
        }

        @NotNull
        public final Type copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9) {
            C8255OooO0o0.OooOOO0(str, "appLanguage");
            C8255OooO0o0.OooOOO0(str2, "onBoarding");
            C8255OooO0o0.OooOOO0(str3, "onBoardingPaywall");
            C8255OooO0o0.OooOOO0(str4, "onBoardingPermission");
            String str10 = str5;
            C8255OooO0o0.OooOOO0(str10, "homeScreen");
            String str11 = str6;
            C8255OooO0o0.OooOOO0(str11, "bigType");
            String str12 = str7;
            C8255OooO0o0.OooOOO0(str12, "smallType");
            String str13 = str8;
            C8255OooO0o0.OooOOO0(str13, "homeExitAdType");
            String str14 = str9;
            C8255OooO0o0.OooOOO0(str14, "settingAdType");
            return new Type(str, str2, str3, str4, str10, str11, str12, str13, str14);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Type)) {
                return false;
            }
            Type type = (Type) obj;
            return C8255OooO0o0.OooO0o(this.appLanguage, type.appLanguage) && C8255OooO0o0.OooO0o(this.onBoarding, type.onBoarding) && C8255OooO0o0.OooO0o(this.onBoardingPaywall, type.onBoardingPaywall) && C8255OooO0o0.OooO0o(this.onBoardingPermission, type.onBoardingPermission) && C8255OooO0o0.OooO0o(this.homeScreen, type.homeScreen) && C8255OooO0o0.OooO0o(this.bigType, type.bigType) && C8255OooO0o0.OooO0o(this.smallType, type.smallType) && C8255OooO0o0.OooO0o(this.homeExitAdType, type.homeExitAdType) && C8255OooO0o0.OooO0o(this.settingAdType, type.settingAdType);
        }

        @NotNull
        public final String getAppLanguage() {
            return this.appLanguage;
        }

        @NotNull
        public final String getBigType() {
            return this.bigType;
        }

        @NotNull
        public final String getHomeExitAdType() {
            return this.homeExitAdType;
        }

        @NotNull
        public final String getHomeScreen() {
            return this.homeScreen;
        }

        @NotNull
        public final String getOnBoarding() {
            return this.onBoarding;
        }

        @NotNull
        public final String getOnBoardingPaywall() {
            return this.onBoardingPaywall;
        }

        @NotNull
        public final String getOnBoardingPermission() {
            return this.onBoardingPermission;
        }

        @NotNull
        public final String getSettingAdType() {
            return this.settingAdType;
        }

        @NotNull
        public final String getSmallType() {
            return this.smallType;
        }

        public int hashCode() {
            return this.settingAdType.hashCode() + OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(this.appLanguage.hashCode() * 31, 31, this.onBoarding), 31, this.onBoardingPaywall), 31, this.onBoardingPermission), 31, this.homeScreen), 31, this.bigType), 31, this.smallType), 31, this.homeExitAdType);
        }

        @NotNull
        public String toString() {
            StringBuilder sb = new StringBuilder("Type(appLanguage=");
            sb.append(this.appLanguage);
            sb.append(", onBoarding=");
            sb.append(this.onBoarding);
            sb.append(", onBoardingPaywall=");
            sb.append(this.onBoardingPaywall);
            sb.append(", onBoardingPermission=");
            sb.append(this.onBoardingPermission);
            sb.append(", homeScreen=");
            sb.append(this.homeScreen);
            sb.append(", bigType=");
            sb.append(this.bigType);
            sb.append(", smallType=");
            sb.append(this.smallType);
            sb.append(", homeExitAdType=");
            sb.append(this.homeExitAdType);
            sb.append(", settingAdType=");
            return OooOOO0.OooO0OO(sb, this.settingAdType, ')');
        }

        public Type(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9) {
            C8255OooO0o0.OooOOO0(str, "appLanguage");
            C8255OooO0o0.OooOOO0(str2, "onBoarding");
            C8255OooO0o0.OooOOO0(str3, "onBoardingPaywall");
            C8255OooO0o0.OooOOO0(str4, "onBoardingPermission");
            C8255OooO0o0.OooOOO0(str5, "homeScreen");
            C8255OooO0o0.OooOOO0(str6, "bigType");
            C8255OooO0o0.OooOOO0(str7, "smallType");
            C8255OooO0o0.OooOOO0(str8, "homeExitAdType");
            C8255OooO0o0.OooOOO0(str9, "settingAdType");
            this.appLanguage = str;
            this.onBoarding = str2;
            this.onBoardingPaywall = str3;
            this.onBoardingPermission = str4;
            this.homeScreen = str5;
            this.bigType = str6;
            this.smallType = str7;
            this.homeExitAdType = str8;
            this.settingAdType = str9;
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ Type(java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, int r20, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r21) {
            /*
                r10 = this;
                r0 = r20
                r1 = r0 & 1
                java.lang.String r2 = "big_native"
                if (r1 == 0) goto L_0x000a
                r1 = r2
                goto L_0x000b
            L_0x000a:
                r1 = r11
            L_0x000b:
                r3 = r0 & 2
                if (r3 == 0) goto L_0x0010
                goto L_0x0011
            L_0x0010:
                r2 = r12
            L_0x0011:
                r3 = r0 & 4
                java.lang.String r4 = "small_native"
                if (r3 == 0) goto L_0x0019
                r3 = r4
                goto L_0x001a
            L_0x0019:
                r3 = r13
            L_0x001a:
                r5 = r0 & 8
                java.lang.String r6 = "medium_native"
                if (r5 == 0) goto L_0x0022
                r5 = r6
                goto L_0x0023
            L_0x0022:
                r5 = r14
            L_0x0023:
                r7 = r0 & 16
                java.lang.String r8 = "adaptive_banner"
                if (r7 == 0) goto L_0x002b
                r7 = r8
                goto L_0x002c
            L_0x002b:
                r7 = r15
            L_0x002c:
                r9 = r0 & 32
                if (r9 == 0) goto L_0x0031
                goto L_0x0033
            L_0x0031:
                r6 = r16
            L_0x0033:
                r9 = r0 & 64
                if (r9 == 0) goto L_0x0038
                goto L_0x003a
            L_0x0038:
                r4 = r17
            L_0x003a:
                r9 = r0 & 128(0x80, float:1.794E-43)
                if (r9 == 0) goto L_0x0041
                java.lang.String r9 = "interstitial"
                goto L_0x0043
            L_0x0041:
                r9 = r18
            L_0x0043:
                r0 = r0 & 256(0x100, float:3.59E-43)
                if (r0 == 0) goto L_0x0048
                goto L_0x004a
            L_0x0048:
                r8 = r19
            L_0x004a:
                r11 = r10
                r12 = r1
                r13 = r2
                r14 = r3
                r15 = r5
                r16 = r7
                r17 = r6
                r18 = r4
                r19 = r9
                r20 = r8
                r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel.Type.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
        }
    }

    public AdsControlModel() {
        this((Type) null, (Control) null, 3, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ AdsControlModel copy$default(AdsControlModel adsControlModel, Type type2, Control control2, int i, Object obj) {
        if ((i & 1) != 0) {
            type2 = adsControlModel.type;
        }
        if ((i & 2) != 0) {
            control2 = adsControlModel.control;
        }
        return adsControlModel.copy(type2, control2);
    }

    @NotNull
    public final Type component1() {
        return this.type;
    }

    @NotNull
    public final Control component2() {
        return this.control;
    }

    @NotNull
    public final AdsControlModel copy(@NotNull Type type2, @NotNull Control control2) {
        C8255OooO0o0.OooOOO0(type2, "type");
        C8255OooO0o0.OooOOO0(control2, "control");
        return new AdsControlModel(type2, control2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdsControlModel)) {
            return false;
        }
        AdsControlModel adsControlModel = (AdsControlModel) obj;
        return C8255OooO0o0.OooO0o(this.type, adsControlModel.type) && C8255OooO0o0.OooO0o(this.control, adsControlModel.control);
    }

    @NotNull
    public final Control getControl() {
        return this.control;
    }

    @NotNull
    public final Type getType() {
        return this.type;
    }

    public int hashCode() {
        return this.control.hashCode() + (this.type.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "AdsControlModel(type=" + this.type + ", control=" + this.control + ')';
    }

    public AdsControlModel(@NotNull Type type2, @NotNull Control control2) {
        C8255OooO0o0.OooOOO0(type2, "type");
        C8255OooO0o0.OooOOO0(control2, "control");
        this.type = type2;
        this.control = control2;
    }

    public /* synthetic */ AdsControlModel(Type type2, Control control2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        AdsControlModel adsControlModel;
        Control control3;
        Type type3 = (i & 1) != 0 ? new Type((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 511, (C8263OyIbF7L6XB) null) : type2;
        if ((i & 2) != 0) {
            control3 = new Control((Control.Splash) null, (Control.AppLanguage) null, (Control.OnBoarding) null, (Control.Home) null, (Control.Search) null, (Control.Tools) null, (Control.Settings) null, (Control.Theme) null, (Control.ImageToPdf) null, (Control.ConvertPdf) null, (Control.Congratulation) null, (Control.SplitPdf) null, (Control.SelectPdf) null, (Control.EditPdf) null, (Control.EditDocument) null, (Control.MergePdf) null, (Control.MergePdfReorder) null, (Control.Caller) null, (Control.AppScanScreen) null, (Control.Common) null, 1048575, (C8263OyIbF7L6XB) null);
            adsControlModel = this;
        } else {
            adsControlModel = this;
            control3 = control2;
        }
        new AdsControlModel(type3, control3);
    }
}
