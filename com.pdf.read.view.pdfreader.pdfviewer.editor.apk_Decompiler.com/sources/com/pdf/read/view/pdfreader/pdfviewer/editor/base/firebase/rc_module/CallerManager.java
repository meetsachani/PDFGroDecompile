package com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class CallerManager {
    @SerializedName("caller_sdk")
    private final boolean callerSdk;
    @SerializedName("is_call_end_screen_visible")
    private final boolean isCallEndScreenVisible;
    @SerializedName("open_call_end_screen_on_3_second")
    private final boolean openCallEndScreenOn3Second;

    public CallerManager() {
        this(false, false, false, 7, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ CallerManager copy$default(CallerManager callerManager, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = callerManager.isCallEndScreenVisible;
        }
        if ((i & 2) != 0) {
            z2 = callerManager.callerSdk;
        }
        if ((i & 4) != 0) {
            z3 = callerManager.openCallEndScreenOn3Second;
        }
        return callerManager.copy(z, z2, z3);
    }

    public final boolean component1() {
        return this.isCallEndScreenVisible;
    }

    public final boolean component2() {
        return this.callerSdk;
    }

    public final boolean component3() {
        return this.openCallEndScreenOn3Second;
    }

    @NotNull
    public final CallerManager copy(boolean z, boolean z2, boolean z3) {
        return new CallerManager(z, z2, z3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CallerManager)) {
            return false;
        }
        CallerManager callerManager = (CallerManager) obj;
        return this.isCallEndScreenVisible == callerManager.isCallEndScreenVisible && this.callerSdk == callerManager.callerSdk && this.openCallEndScreenOn3Second == callerManager.openCallEndScreenOn3Second;
    }

    public final boolean getCallerSdk() {
        return this.callerSdk;
    }

    public final boolean getOpenCallEndScreenOn3Second() {
        return this.openCallEndScreenOn3Second;
    }

    public int hashCode() {
        return Boolean.hashCode(this.openCallEndScreenOn3Second) + C0810OooO0o.R7N8DF4OVS(Boolean.hashCode(this.isCallEndScreenVisible) * 31, 31, this.callerSdk);
    }

    public final boolean isCallEndScreenVisible() {
        return this.isCallEndScreenVisible;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("CallerManager(isCallEndScreenVisible=");
        sb.append(this.isCallEndScreenVisible);
        sb.append(", callerSdk=");
        sb.append(this.callerSdk);
        sb.append(", openCallEndScreenOn3Second=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.openCallEndScreenOn3Second, ')');
    }

    public CallerManager(boolean z, boolean z2, boolean z3) {
        this.isCallEndScreenVisible = z;
        this.callerSdk = z2;
        this.openCallEndScreenOn3Second = z3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CallerManager(boolean z, boolean z2, boolean z3, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? true : z3);
    }
}
