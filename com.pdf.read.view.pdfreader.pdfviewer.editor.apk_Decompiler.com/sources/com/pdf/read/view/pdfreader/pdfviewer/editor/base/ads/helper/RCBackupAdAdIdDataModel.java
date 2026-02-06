package com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper;

import androidx.annotation.Keep;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class RCBackupAdAdIdDataModel {
    @NotNull
    private String adid;
    @NotNull
    private String keyFrom = "";
    private int volume;

    public RCBackupAdAdIdDataModel(@NotNull String str, int i) {
        C8255OooO0o0.OooOOO0(str, "adid");
        this.adid = str;
        this.volume = i;
    }

    public static /* synthetic */ RCBackupAdAdIdDataModel copy$default(RCBackupAdAdIdDataModel rCBackupAdAdIdDataModel, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = rCBackupAdAdIdDataModel.adid;
        }
        if ((i2 & 2) != 0) {
            i = rCBackupAdAdIdDataModel.volume;
        }
        return rCBackupAdAdIdDataModel.copy(str, i);
    }

    @NotNull
    public final String component1() {
        return this.adid;
    }

    public final int component2() {
        return this.volume;
    }

    @NotNull
    public final RCBackupAdAdIdDataModel copy(@NotNull String str, int i) {
        C8255OooO0o0.OooOOO0(str, "adid");
        return new RCBackupAdAdIdDataModel(str, i);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RCBackupAdAdIdDataModel)) {
            return false;
        }
        RCBackupAdAdIdDataModel rCBackupAdAdIdDataModel = (RCBackupAdAdIdDataModel) obj;
        return C8255OooO0o0.OooO0o(this.adid, rCBackupAdAdIdDataModel.adid) && this.volume == rCBackupAdAdIdDataModel.volume;
    }

    @NotNull
    public final String getAdid() {
        return this.adid;
    }

    @NotNull
    public final String getKeyFrom() {
        return this.keyFrom;
    }

    public final int getVolume() {
        return this.volume;
    }

    public int hashCode() {
        return Integer.hashCode(this.volume) + (this.adid.hashCode() * 31);
    }

    public final void setAdid(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.adid = str;
    }

    public final void setKeyFrom(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.keyFrom = str;
    }

    public final void setVolume(int i) {
        this.volume = i;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("RCBackupAdAdIdDataModel(adid=");
        sb.append(this.adid);
        sb.append(", volume=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.volume, ')');
    }
}
