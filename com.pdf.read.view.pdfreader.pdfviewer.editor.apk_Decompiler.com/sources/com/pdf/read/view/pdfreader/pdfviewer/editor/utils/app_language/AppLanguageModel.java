package com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.EmptyList;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class AppLanguageModel {
    @SerializedName("id")
    private int id;
    @SerializedName("code")
    @Nullable
    private String languageCode;
    @SerializedName("language")
    @Nullable
    private String languageName;
    @SerializedName("nativeName")
    @Nullable
    private String languageTranslatedName;
    @SerializedName("region")
    @NotNull
    private String region;
    @SerializedName("supportedCountry")
    @NotNull
    private List<String> supportedCountry;

    public AppLanguageModel(int i, @NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull List<String> list) {
        C8255OooO0o0.OooOOO0(str, TtmlNode.TAG_REGION);
        C8255OooO0o0.OooOOO0(list, "supportedCountry");
        this.id = i;
        this.region = str;
        this.languageName = str2;
        this.languageTranslatedName = str3;
        this.languageCode = str4;
        this.supportedCountry = list;
    }

    public static /* synthetic */ AppLanguageModel copy$default(AppLanguageModel appLanguageModel, int i, String str, String str2, String str3, String str4, List<String> list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = appLanguageModel.id;
        }
        if ((i2 & 2) != 0) {
            str = appLanguageModel.region;
        }
        String str5 = str;
        if ((i2 & 4) != 0) {
            str2 = appLanguageModel.languageName;
        }
        String str6 = str2;
        if ((i2 & 8) != 0) {
            str3 = appLanguageModel.languageTranslatedName;
        }
        String str7 = str3;
        if ((i2 & 16) != 0) {
            str4 = appLanguageModel.languageCode;
        }
        String str8 = str4;
        if ((i2 & 32) != 0) {
            list = appLanguageModel.supportedCountry;
        }
        return appLanguageModel.copy(i, str5, str6, str7, str8, list);
    }

    public final int component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.region;
    }

    @Nullable
    public final String component3() {
        return this.languageName;
    }

    @Nullable
    public final String component4() {
        return this.languageTranslatedName;
    }

    @Nullable
    public final String component5() {
        return this.languageCode;
    }

    @NotNull
    public final List<String> component6() {
        return this.supportedCountry;
    }

    @NotNull
    public final AppLanguageModel copy(int i, @NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull List<String> list) {
        C8255OooO0o0.OooOOO0(str, TtmlNode.TAG_REGION);
        C8255OooO0o0.OooOOO0(list, "supportedCountry");
        return new AppLanguageModel(i, str, str2, str3, str4, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppLanguageModel)) {
            return false;
        }
        AppLanguageModel appLanguageModel = (AppLanguageModel) obj;
        return this.id == appLanguageModel.id && C8255OooO0o0.OooO0o(this.region, appLanguageModel.region) && C8255OooO0o0.OooO0o(this.languageName, appLanguageModel.languageName) && C8255OooO0o0.OooO0o(this.languageTranslatedName, appLanguageModel.languageTranslatedName) && C8255OooO0o0.OooO0o(this.languageCode, appLanguageModel.languageCode) && C8255OooO0o0.OooO0o(this.supportedCountry, appLanguageModel.supportedCountry);
    }

    public final int getId() {
        return this.id;
    }

    @Nullable
    public final String getLanguageCode() {
        return this.languageCode;
    }

    @Nullable
    public final String getLanguageName() {
        return this.languageName;
    }

    @Nullable
    public final String getLanguageTranslatedName() {
        return this.languageTranslatedName;
    }

    @NotNull
    public final String getRegion() {
        return this.region;
    }

    @NotNull
    public final List<String> getSupportedCountry() {
        return this.supportedCountry;
    }

    public int hashCode() {
        int HISPj7KHQ7 = OooOOO0.HISPj7KHQ7(Integer.hashCode(this.id) * 31, 31, this.region);
        String str = this.languageName;
        int i = 0;
        int hashCode = (HISPj7KHQ7 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.languageTranslatedName;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.languageCode;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return this.supportedCountry.hashCode() + ((hashCode2 + i) * 31);
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setLanguageCode(@Nullable String str) {
        this.languageCode = str;
    }

    public final void setLanguageName(@Nullable String str) {
        this.languageName = str;
    }

    public final void setLanguageTranslatedName(@Nullable String str) {
        this.languageTranslatedName = str;
    }

    public final void setRegion(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.region = str;
    }

    public final void setSupportedCountry(@NotNull List<String> list) {
        C8255OooO0o0.OooOOO0(list, "<set-?>");
        this.supportedCountry = list;
    }

    @NotNull
    public String toString() {
        int i = this.id;
        String str = this.region;
        String str2 = this.languageName;
        String str3 = this.languageTranslatedName;
        String str4 = this.languageCode;
        List<String> list = this.supportedCountry;
        StringBuilder sb = new StringBuilder("AppLanguageModel(id=");
        sb.append(i);
        sb.append(", region=");
        sb.append(str);
        sb.append(", languageName=");
        C0810OooO0o.OooOo00(sb, str2, ", languageTranslatedName=", str3, ", languageCode=");
        sb.append(str4);
        sb.append(", supportedCountry=");
        sb.append(list);
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public AppLanguageModel(int i, String str, String str2, String str3, String str4, List list, int i2, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? "" : str, str2, str3, str4, (i2 & 32) != 0 ? EmptyList.INSTANCE : list);
    }
}
