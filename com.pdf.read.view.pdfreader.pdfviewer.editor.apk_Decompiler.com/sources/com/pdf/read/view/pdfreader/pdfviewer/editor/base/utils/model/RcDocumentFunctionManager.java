package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class RcDocumentFunctionManager {
    @SerializedName("enable_edit_for_other_documents")
    private final boolean enableEditForOtherDocuments;
    @SerializedName("enable_edit_for_pdf_documents")
    private final boolean enableEditForPdfDocuments;

    public RcDocumentFunctionManager() {
        this(false, false, 3, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ RcDocumentFunctionManager copy$default(RcDocumentFunctionManager rcDocumentFunctionManager, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = rcDocumentFunctionManager.enableEditForPdfDocuments;
        }
        if ((i & 2) != 0) {
            z2 = rcDocumentFunctionManager.enableEditForOtherDocuments;
        }
        return rcDocumentFunctionManager.copy(z, z2);
    }

    public final boolean component1() {
        return this.enableEditForPdfDocuments;
    }

    public final boolean component2() {
        return this.enableEditForOtherDocuments;
    }

    @NotNull
    public final RcDocumentFunctionManager copy(boolean z, boolean z2) {
        return new RcDocumentFunctionManager(z, z2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RcDocumentFunctionManager)) {
            return false;
        }
        RcDocumentFunctionManager rcDocumentFunctionManager = (RcDocumentFunctionManager) obj;
        return this.enableEditForPdfDocuments == rcDocumentFunctionManager.enableEditForPdfDocuments && this.enableEditForOtherDocuments == rcDocumentFunctionManager.enableEditForOtherDocuments;
    }

    public final boolean getEnableEditForOtherDocuments() {
        return this.enableEditForOtherDocuments;
    }

    public final boolean getEnableEditForPdfDocuments() {
        return this.enableEditForPdfDocuments;
    }

    public int hashCode() {
        return Boolean.hashCode(this.enableEditForOtherDocuments) + (Boolean.hashCode(this.enableEditForPdfDocuments) * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("RcDocumentFunctionManager(enableEditForPdfDocuments=");
        sb.append(this.enableEditForPdfDocuments);
        sb.append(", enableEditForOtherDocuments=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.enableEditForOtherDocuments, ')');
    }

    public RcDocumentFunctionManager(boolean z, boolean z2) {
        this.enableEditForPdfDocuments = z;
        this.enableEditForOtherDocuments = z2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RcDocumentFunctionManager(boolean z, boolean z2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2);
    }
}
