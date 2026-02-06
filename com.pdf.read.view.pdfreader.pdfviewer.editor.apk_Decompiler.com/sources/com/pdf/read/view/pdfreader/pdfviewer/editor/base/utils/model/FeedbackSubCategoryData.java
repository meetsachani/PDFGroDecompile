package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class FeedbackSubCategoryData {
    @SerializedName("_id")
    @Nullable
    private String id;
    @Nullable
    private String name;

    public FeedbackSubCategoryData() {
        this((String) null, (String) null, 3, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ FeedbackSubCategoryData copy$default(FeedbackSubCategoryData feedbackSubCategoryData, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = feedbackSubCategoryData.id;
        }
        if ((i & 2) != 0) {
            str2 = feedbackSubCategoryData.name;
        }
        return feedbackSubCategoryData.copy(str, str2);
    }

    @Nullable
    public final String component1() {
        return this.id;
    }

    @Nullable
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final FeedbackSubCategoryData copy(@Nullable String str, @Nullable String str2) {
        return new FeedbackSubCategoryData(str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedbackSubCategoryData)) {
            return false;
        }
        FeedbackSubCategoryData feedbackSubCategoryData = (FeedbackSubCategoryData) obj;
        return C8255OooO0o0.OooO0o(this.id, feedbackSubCategoryData.id) && C8255OooO0o0.OooO0o(this.name, feedbackSubCategoryData.name);
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        String str = this.id;
        int i = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    public final void setId(@Nullable String str) {
        this.id = str;
    }

    public final void setName(@Nullable String str) {
        this.name = str;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("FeedbackSubCategoryData(id=");
        sb.append(this.id);
        sb.append(", name=");
        return OooOOO0.OooO0OO(sb, this.name, ')');
    }

    public FeedbackSubCategoryData(@Nullable String str, @Nullable String str2) {
        this.id = str;
        this.name = str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FeedbackSubCategoryData(String str, String str2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
    }
}
