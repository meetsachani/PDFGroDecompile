package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class FeedbackCategoryData {
    @SerializedName("_id")
    @Nullable
    private String id;
    @Nullable
    private String name;
    @Nullable
    private ArrayList<FeedbackSubCategoryData> subCategories;

    public FeedbackCategoryData() {
        this((String) null, (String) null, (ArrayList) null, 7, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ FeedbackCategoryData copy$default(FeedbackCategoryData feedbackCategoryData, String str, String str2, ArrayList<FeedbackSubCategoryData> arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            str = feedbackCategoryData.id;
        }
        if ((i & 2) != 0) {
            str2 = feedbackCategoryData.name;
        }
        if ((i & 4) != 0) {
            arrayList = feedbackCategoryData.subCategories;
        }
        return feedbackCategoryData.copy(str, str2, arrayList);
    }

    @Nullable
    public final String component1() {
        return this.id;
    }

    @Nullable
    public final String component2() {
        return this.name;
    }

    @Nullable
    public final ArrayList<FeedbackSubCategoryData> component3() {
        return this.subCategories;
    }

    @NotNull
    public final FeedbackCategoryData copy(@Nullable String str, @Nullable String str2, @Nullable ArrayList<FeedbackSubCategoryData> arrayList) {
        return new FeedbackCategoryData(str, str2, arrayList);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedbackCategoryData)) {
            return false;
        }
        FeedbackCategoryData feedbackCategoryData = (FeedbackCategoryData) obj;
        return C8255OooO0o0.OooO0o(this.id, feedbackCategoryData.id) && C8255OooO0o0.OooO0o(this.name, feedbackCategoryData.name) && C8255OooO0o0.OooO0o(this.subCategories, feedbackCategoryData.subCategories);
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final ArrayList<FeedbackSubCategoryData> getSubCategories() {
        return this.subCategories;
    }

    public int hashCode() {
        String str = this.id;
        int i = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ArrayList<FeedbackSubCategoryData> arrayList = this.subCategories;
        if (arrayList != null) {
            i = arrayList.hashCode();
        }
        return hashCode2 + i;
    }

    public final void setId(@Nullable String str) {
        this.id = str;
    }

    public final void setName(@Nullable String str) {
        this.name = str;
    }

    public final void setSubCategories(@Nullable ArrayList<FeedbackSubCategoryData> arrayList) {
        this.subCategories = arrayList;
    }

    @NotNull
    public String toString() {
        return "FeedbackCategoryData(id=" + this.id + ", name=" + this.name + ", subCategories=" + this.subCategories + ')';
    }

    public FeedbackCategoryData(@Nullable String str, @Nullable String str2, @Nullable ArrayList<FeedbackSubCategoryData> arrayList) {
        this.id = str;
        this.name = str2;
        this.subCategories = arrayList;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FeedbackCategoryData(String str, String str2, ArrayList arrayList, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? new ArrayList() : arrayList);
    }
}
