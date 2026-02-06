package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model;

import androidx.annotation.Keep;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class FeedbackResponse {
    @Nullable
    private String message;
    @Nullable
    private Boolean status;

    public FeedbackResponse() {
        this((Boolean) null, (String) null, 3, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ FeedbackResponse copy$default(FeedbackResponse feedbackResponse, Boolean bool, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = feedbackResponse.status;
        }
        if ((i & 2) != 0) {
            str = feedbackResponse.message;
        }
        return feedbackResponse.copy(bool, str);
    }

    @Nullable
    public final Boolean component1() {
        return this.status;
    }

    @Nullable
    public final String component2() {
        return this.message;
    }

    @NotNull
    public final FeedbackResponse copy(@Nullable Boolean bool, @Nullable String str) {
        return new FeedbackResponse(bool, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedbackResponse)) {
            return false;
        }
        FeedbackResponse feedbackResponse = (FeedbackResponse) obj;
        return C8255OooO0o0.OooO0o(this.status, feedbackResponse.status) && C8255OooO0o0.OooO0o(this.message, feedbackResponse.message);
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
        if (str != null) {
            i = str.hashCode();
        }
        return hashCode + i;
    }

    public final void setMessage(@Nullable String str) {
        this.message = str;
    }

    public final void setStatus(@Nullable Boolean bool) {
        this.status = bool;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("FeedbackResponse(status=");
        sb.append(this.status);
        sb.append(", message=");
        return OooOOO0.OooO0OO(sb, this.message, ')');
    }

    public FeedbackResponse(@Nullable Boolean bool, @Nullable String str) {
        this.status = bool;
        this.message = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FeedbackResponse(Boolean bool, String str, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? Boolean.FALSE : bool, (i & 2) != 0 ? "" : str);
    }
}
