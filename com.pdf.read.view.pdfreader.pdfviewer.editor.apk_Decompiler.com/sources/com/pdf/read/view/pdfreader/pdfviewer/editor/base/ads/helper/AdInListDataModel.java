package com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper;

import androidx.annotation.Keep;
import com.grow.common.utilities.ads.model.AdDataModel;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class AdInListDataModel {
    @NotNull
    private transient AdDataModel adDataModel;

    public AdInListDataModel() {
        this((AdDataModel) null, 1, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ AdInListDataModel copy$default(AdInListDataModel adInListDataModel, AdDataModel adDataModel2, int i, Object obj) {
        if ((i & 1) != 0) {
            adDataModel2 = adInListDataModel.adDataModel;
        }
        return adInListDataModel.copy(adDataModel2);
    }

    @NotNull
    public final AdDataModel component1() {
        return this.adDataModel;
    }

    @NotNull
    public final AdInListDataModel copy(@NotNull AdDataModel adDataModel2) {
        C8255OooO0o0.OooOOO0(adDataModel2, "adDataModel");
        return new AdInListDataModel(adDataModel2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AdInListDataModel) && C8255OooO0o0.OooO0o(this.adDataModel, ((AdInListDataModel) obj).adDataModel);
    }

    @NotNull
    public final AdDataModel getAdDataModel() {
        return this.adDataModel;
    }

    public int hashCode() {
        return this.adDataModel.hashCode();
    }

    public final void setAdDataModel(@NotNull AdDataModel adDataModel2) {
        C8255OooO0o0.OooOOO0(adDataModel2, "<set-?>");
        this.adDataModel = adDataModel2;
    }

    @NotNull
    public String toString() {
        return "AdInListDataModel(adDataModel=" + this.adDataModel + ')';
    }

    public AdInListDataModel(@NotNull AdDataModel adDataModel2) {
        C8255OooO0o0.OooOOO0(adDataModel2, "adDataModel");
        this.adDataModel = adDataModel2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AdInListDataModel(AdDataModel adDataModel2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? new AdDataModel((String) null, (String) null, false, false, 0, false, (String) null, 0, 255, (C8263OyIbF7L6XB) null) : adDataModel2);
    }
}
