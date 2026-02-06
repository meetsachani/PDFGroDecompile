package com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class RcInAppRedirector {
    @SerializedName("check_live_in_play_store")
    private final boolean checkLiveInPlayStore;
    @SerializedName("enable_redirect_forcefully")
    private final boolean enableRedirectForcefully;
    @SerializedName("redirection_package")
    @NotNull
    private final String redirectionPackage;

    public RcInAppRedirector() {
        this(false, false, (String) null, 7, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ RcInAppRedirector copy$default(RcInAppRedirector rcInAppRedirector, boolean z, boolean z2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = rcInAppRedirector.enableRedirectForcefully;
        }
        if ((i & 2) != 0) {
            z2 = rcInAppRedirector.checkLiveInPlayStore;
        }
        if ((i & 4) != 0) {
            str = rcInAppRedirector.redirectionPackage;
        }
        return rcInAppRedirector.copy(z, z2, str);
    }

    public final boolean component1() {
        return this.enableRedirectForcefully;
    }

    public final boolean component2() {
        return this.checkLiveInPlayStore;
    }

    @NotNull
    public final String component3() {
        return this.redirectionPackage;
    }

    @NotNull
    public final RcInAppRedirector copy(boolean z, boolean z2, @NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "redirectionPackage");
        return new RcInAppRedirector(z, z2, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RcInAppRedirector)) {
            return false;
        }
        RcInAppRedirector rcInAppRedirector = (RcInAppRedirector) obj;
        return this.enableRedirectForcefully == rcInAppRedirector.enableRedirectForcefully && this.checkLiveInPlayStore == rcInAppRedirector.checkLiveInPlayStore && C8255OooO0o0.OooO0o(this.redirectionPackage, rcInAppRedirector.redirectionPackage);
    }

    public final boolean getCheckLiveInPlayStore() {
        return this.checkLiveInPlayStore;
    }

    public final boolean getEnableRedirectForcefully() {
        return this.enableRedirectForcefully;
    }

    @NotNull
    public final String getRedirectionPackage() {
        return this.redirectionPackage;
    }

    public int hashCode() {
        return this.redirectionPackage.hashCode() + C0810OooO0o.R7N8DF4OVS(Boolean.hashCode(this.enableRedirectForcefully) * 31, 31, this.checkLiveInPlayStore);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("RcInAppRedirector(enableRedirectForcefully=");
        sb.append(this.enableRedirectForcefully);
        sb.append(", checkLiveInPlayStore=");
        sb.append(this.checkLiveInPlayStore);
        sb.append(", redirectionPackage=");
        return OooOOO0.OooO0OO(sb, this.redirectionPackage, ')');
    }

    public RcInAppRedirector(boolean z, boolean z2, @NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "redirectionPackage");
        this.enableRedirectForcefully = z;
        this.checkLiveInPlayStore = z2;
        this.redirectionPackage = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RcInAppRedirector(boolean z, boolean z2, String str, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? "" : str);
    }
}
