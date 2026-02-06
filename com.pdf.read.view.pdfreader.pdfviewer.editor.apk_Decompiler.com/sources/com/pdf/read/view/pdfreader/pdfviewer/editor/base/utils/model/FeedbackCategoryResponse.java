package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model;

import androidx.annotation.Keep;
import java.util.ArrayList;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class FeedbackCategoryResponse {
    @Nullable
    private ArrayList<FeedbackCategoryData> data;
    @Nullable
    private String message;
    @Nullable
    private Boolean status;

    public FeedbackCategoryResponse() {
        this((Boolean) null, (String) null, (ArrayList) null, 7, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ FeedbackCategoryResponse copy$default(FeedbackCategoryResponse feedbackCategoryResponse, Boolean bool, String str, ArrayList<FeedbackCategoryData> arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = feedbackCategoryResponse.status;
        }
        if ((i & 2) != 0) {
            str = feedbackCategoryResponse.message;
        }
        if ((i & 4) != 0) {
            arrayList = feedbackCategoryResponse.data;
        }
        return feedbackCategoryResponse.copy(bool, str, arrayList);
    }

    @Nullable
    public final Boolean component1() {
        return this.status;
    }

    @Nullable
    public final String component2() {
        return this.message;
    }

    @Nullable
    public final ArrayList<FeedbackCategoryData> component3() {
        return this.data;
    }

    @NotNull
    public final FeedbackCategoryResponse copy(@Nullable Boolean bool, @Nullable String str, @Nullable ArrayList<FeedbackCategoryData> arrayList) {
        return new FeedbackCategoryResponse(bool, str, arrayList);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedbackCategoryResponse)) {
            return false;
        }
        FeedbackCategoryResponse feedbackCategoryResponse = (FeedbackCategoryResponse) obj;
        return C8255OooO0o0.OooO0o(this.status, feedbackCategoryResponse.status) && C8255OooO0o0.OooO0o(this.message, feedbackCategoryResponse.message) && C8255OooO0o0.OooO0o(this.data, feedbackCategoryResponse.data);
    }

    @Nullable
    public final ArrayList<FeedbackCategoryData> getData() {
        return this.data;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final Boolean getStatus() {
        return this.status;
    }

    public int hashCode() {
        Boolean bool = this.status;
        int i = 0;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.message;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        ArrayList<FeedbackCategoryData> arrayList = this.data;
        if (arrayList != null) {
            i = arrayList.hashCode();
        }
        return hashCode2 + i;
    }

    public final void setData(@Nullable ArrayList<FeedbackCategoryData> arrayList) {
        this.data = arrayList;
    }

    public final void setMessage(@Nullable String str) {
        this.message = str;
    }

    public final void setStatus(@Nullable Boolean bool) {
        this.status = bool;
    }

    @NotNull
    public String toString() {
        return "FeedbackCategoryResponse(status=" + this.status + ", message=" + this.message + ", data=" + this.data + ')';
    }

    public FeedbackCategoryResponse(@Nullable Boolean bool, @Nullable String str, @Nullable ArrayList<FeedbackCategoryData> arrayList) {
        this.status = bool;
        this.message = str;
        this.data = arrayList;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FeedbackCategoryResponse(Boolean bool, String str, ArrayList arrayList, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? Boolean.FALSE : bool, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? new ArrayList() : arrayList);
    }
}
