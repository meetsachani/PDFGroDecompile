package com.moloco.sdk.publisher.init;

import android.content.Context;
import com.moloco.sdk.publisher.MediationInfo;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MolocoInitParams {
    public static final int $stable = 8;
    @NotNull
    private final Context appContext;
    @NotNull
    private final String appKey;
    @NotNull
    private final MediationInfo mediationInfo;

    public MolocoInitParams(@NotNull Context context, @NotNull String str, @NotNull MediationInfo mediationInfo2) {
        C8255OooO0o0.OooOOO0(context, "appContext");
        C8255OooO0o0.OooOOO0(str, "appKey");
        C8255OooO0o0.OooOOO0(mediationInfo2, "mediationInfo");
        this.appContext = context;
        this.appKey = str;
        this.mediationInfo = mediationInfo2;
    }

    public static /* synthetic */ MolocoInitParams copy$default(MolocoInitParams molocoInitParams, Context context, String str, MediationInfo mediationInfo2, int i, Object obj) {
        if ((i & 1) != 0) {
            context = molocoInitParams.appContext;
        }
        if ((i & 2) != 0) {
            str = molocoInitParams.appKey;
        }
        if ((i & 4) != 0) {
            mediationInfo2 = molocoInitParams.mediationInfo;
        }
        return molocoInitParams.copy(context, str, mediationInfo2);
    }

    @NotNull
    public final Context component1() {
        return this.appContext;
    }

    @NotNull
    public final String component2() {
        return this.appKey;
    }

    @NotNull
    public final MediationInfo component3() {
        return this.mediationInfo;
    }

    @NotNull
    public final MolocoInitParams copy(@NotNull Context context, @NotNull String str, @NotNull MediationInfo mediationInfo2) {
        C8255OooO0o0.OooOOO0(context, "appContext");
        C8255OooO0o0.OooOOO0(str, "appKey");
        C8255OooO0o0.OooOOO0(mediationInfo2, "mediationInfo");
        return new MolocoInitParams(context, str, mediationInfo2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MolocoInitParams)) {
            return false;
        }
        MolocoInitParams molocoInitParams = (MolocoInitParams) obj;
        return C8255OooO0o0.OooO0o(this.appContext, molocoInitParams.appContext) && C8255OooO0o0.OooO0o(this.appKey, molocoInitParams.appKey) && C8255OooO0o0.OooO0o(this.mediationInfo, molocoInitParams.mediationInfo);
    }

    @NotNull
    public final Context getAppContext() {
        return this.appContext;
    }

    @NotNull
    public final String getAppKey() {
        return this.appKey;
    }

    @NotNull
    public final MediationInfo getMediationInfo() {
        return this.mediationInfo;
    }

    public int hashCode() {
        return this.mediationInfo.hashCode() + OooOOO0.HISPj7KHQ7(this.appContext.hashCode() * 31, 31, this.appKey);
    }

    @NotNull
    public String toString() {
        return "MolocoInitParams(appContext=" + this.appContext + ", appKey=" + this.appKey + ", mediationInfo=" + this.mediationInfo + ')';
    }
}
