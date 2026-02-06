package com.vungle.ads.internal;

import android.content.Context;
import com.vungle.ads.internal.model.BidPayload;
import java.util.List;
import oOOO0O0O.oO00oO0.o0000O00;
import oOOO0O0O.oO00oO0o.OooO0O0;
import oOOO0O0O.oO0OOO0O.C7808OooOO0o;
import oOOO0O0O.oO0OOOo0.C7848OoooOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HISPj7KHQ7 extends AdInternal implements OooO0O0 {
    @NotNull
    public static final C7808OooOO0o Companion = new C7808OooOO0o((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String TOKEN_APP_DESCRIPTION = "APP_DESCRIPTION";
    @NotNull
    public static final String TOKEN_APP_ICON = "APP_ICON";
    @NotNull
    public static final String TOKEN_APP_NAME = "APP_NAME";
    @NotNull
    public static final String TOKEN_APP_RATING_VALUE = "APP_RATING_VALUE";
    @NotNull
    public static final String TOKEN_CTA_BUTTON_TEXT = "CTA_BUTTON_TEXT";
    @NotNull
    public static final String TOKEN_CTA_BUTTON_URL = "CTA_BUTTON_URL";
    @NotNull
    public static final String TOKEN_MAIN_IMAGE = "MAIN_IMAGE";
    @NotNull
    public static final String TOKEN_OM_SDK_DATA = "OM_SDK_DATA";
    @NotNull
    public static final String TOKEN_SPONSORED_BY = "SPONSORED_BY";
    @NotNull
    public static final String TOKEN_VUNGLE_PRIVACY_ICON_URL = "VUNGLE_PRIVACY_ICON_URL";
    @NotNull
    public static final String TOKEN_VUNGLE_PRIVACY_URL = "VUNGLE_PRIVACY_URL";

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HISPj7KHQ7(@NotNull Context context) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
    }

    @Nullable
    public C7848OoooOOO getAdSizeForAdRequest() {
        return null;
    }

    @Nullable
    public List<String> getImpressionUrls() {
        BidPayload bidPayload = getBidPayload();
        if (bidPayload != null) {
            return bidPayload.getImpression();
        }
        return null;
    }

    @Nullable
    public String getPlacementRefId() {
        o0000O00 placement = getPlacement();
        if (placement != null) {
            return placement.getReferenceId();
        }
        return null;
    }

    public boolean isValidAdSize(@Nullable C7848OoooOOO ooooOOO) {
        return true;
    }

    public boolean isValidAdTypeForPlacement(@NotNull o0000O00 o0000o00) {
        C8255OooO0o0.OooOOO0(o0000o00, "placement");
        return o0000o00.isNative();
    }
}
