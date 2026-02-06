package com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class RcAppUpdateModel {
    @SerializedName("enable_immediate_update_forcefully")
    private final boolean enableImmediateUpdateForcefully;
    @SerializedName("update_enable")
    private final boolean updateEnable;

    public RcAppUpdateModel() {
        this(false, false, 3, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ RcAppUpdateModel copy$default(RcAppUpdateModel rcAppUpdateModel, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = rcAppUpdateModel.enableImmediateUpdateForcefully;
        }
        if ((i & 2) != 0) {
            z2 = rcAppUpdateModel.updateEnable;
        }
        return rcAppUpdateModel.copy(z, z2);
    }

    public final boolean component1() {
        return this.enableImmediateUpdateForcefully;
    }

    public final boolean component2() {
        return this.updateEnable;
    }

    @NotNull
    public final RcAppUpdateModel copy(boolean z, boolean z2) {
        return new RcAppUpdateModel(z, z2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RcAppUpdateModel)) {
            return false;
        }
        RcAppUpdateModel rcAppUpdateModel = (RcAppUpdateModel) obj;
        return this.enableImmediateUpdateForcefully == rcAppUpdateModel.enableImmediateUpdateForcefully && this.updateEnable == rcAppUpdateModel.updateEnable;
    }

    public final boolean getEnableImmediateUpdateForcefully() {
        return this.enableImmediateUpdateForcefully;
    }

    public final boolean getUpdateEnable() {
        return this.updateEnable;
    }

    public int hashCode() {
        return Boolean.hashCode(this.updateEnable) + (Boolean.hashCode(this.enableImmediateUpdateForcefully) * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("RcAppUpdateModel(enableImmediateUpdateForcefully=");
        sb.append(this.enableImmediateUpdateForcefully);
        sb.append(", updateEnable=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.updateEnable, ')');
    }

    public RcAppUpdateModel(boolean z, boolean z2) {
        this.enableImmediateUpdateForcefully = z;
        this.updateEnable = z2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RcAppUpdateModel(boolean z, boolean z2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? true : z2);
    }
}
