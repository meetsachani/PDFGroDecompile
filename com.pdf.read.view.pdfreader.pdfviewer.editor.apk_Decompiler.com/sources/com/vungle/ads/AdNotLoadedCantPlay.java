package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.Nullable;

public final class AdNotLoadedCantPlay extends VungleError {
    public AdNotLoadedCantPlay() {
        this((String) null, 1, (C8263OyIbF7L6XB) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AdNotLoadedCantPlay(String str, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? null : str);
    }

    public AdNotLoadedCantPlay(@Nullable String str) {
        super(Sdk$SDKError.Reason.AD_NOT_LOADED, C0810OooO0o.OooO0o("Failed to retrieve the ad object: ", str), (C8263OyIbF7L6XB) null);
    }
}
