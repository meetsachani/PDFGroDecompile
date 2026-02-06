package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.Nullable;

public final class PlacementAdTypeMismatchError extends VungleError {
    public PlacementAdTypeMismatchError(@Nullable String str) {
        super(Sdk$SDKError.Reason.PLACEMENT_AD_TYPE_MISMATCH, C2371HISPj7KHQ7.OyIbF7L6XB(str, " Ad type does not match with placement type"), (C8263OyIbF7L6XB) null);
    }
}
