package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0OO00O.C7753OooO0oO;
import oOOO0O0O.oO0OOOo0.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class VungleError extends Exception {
    private final int code;
    @NotNull
    private final String errorMessage;
    @Nullable
    private C7753OooO0oO logEntry;
    @NotNull
    private final Sdk$SDKError.Reason loggableReason;

    public /* synthetic */ VungleError(Sdk$SDKError.Reason reason, String str, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(reason, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!getClass().equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type com.vungle.ads.VungleError");
        VungleError vungleError = (VungleError) obj;
        return this.loggableReason == vungleError.loggableReason && C8255OooO0o0.OooO0o(this.errorMessage, vungleError.errorMessage) && C8255OooO0o0.OooO0o(this.logEntry, vungleError.logEntry);
    }

    public final int getCode() {
        return this.code;
    }

    @NotNull
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @Nullable
    public String getLocalizedMessage() {
        return this.errorMessage;
    }

    public int hashCode() {
        int HISPj7KHQ7 = OooOOO0.HISPj7KHQ7(this.loggableReason.hashCode() * 31, 31, this.errorMessage);
        C7753OooO0oO oooO0oO = this.logEntry;
        return HISPj7KHQ7 + (oooO0oO != null ? oooO0oO.hashCode() : 0);
    }

    @NotNull
    public final VungleError logError$vungle_ads_release() {
        logErrorNoReturnValue$vungle_ads_release();
        return this;
    }

    public final void logErrorNoReturnValue$vungle_ads_release() {
        SJowARcXwM.INSTANCE.logError$vungle_ads_release(this.loggableReason, this.errorMessage, this.logEntry);
    }

    @NotNull
    public final VungleError setLogEntry$vungle_ads_release(@Nullable C7753OooO0oO oooO0oO) {
        this.logEntry = oooO0oO;
        return this;
    }

    private VungleError(Sdk$SDKError.Reason reason, String str) {
        super(str);
        this.loggableReason = reason;
        this.errorMessage = str;
        this.code = reason.getNumber();
    }
}
